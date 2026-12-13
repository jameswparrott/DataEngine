package Engine.Rendering;

import Engine.Math.Vector4f;
import org.lwjgl.PointerBuffer;
import org.lwjgl.assimp.*;
import org.lwjgl.system.MemoryStack;

import java.io.File;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;

import static org.lwjgl.assimp.Assimp.*;

public class ModelLoader {

    private ModelLoader() {

    }

    public static Model loadModel(String modelId, String modelPath, TextureCache textureCache) {
        return loadModel(modelId, modelPath, textureCache, aiProcess_GenSmoothNormals | aiProcess_JoinIdenticalVertices |
                                                           aiProcess_Triangulate | aiProcess_FixInfacingNormals |
                                                           aiProcess_CalcTangentSpace | aiProcess_LimitBoneWeights |
                                                           aiProcess_PreTransformVertices);
    }

    public static Model loadModel(String modelId, String modelPath, TextureCache textureCache, int flags) {
        File file = new File(modelPath);
        if (!file.exists()) {
            throw new RuntimeException("Model path does not exist: " + modelPath);
        }
        String modelDir = file.getParent();
        AIScene aiScene = aiImportFile(modelPath, flags);
        try {
            if (aiScene == null) {
                throw new RuntimeException("Error loading model: " + modelPath);
            }

            int numMaterials = aiScene.mNumMaterials();
            List<Material> materialList = new ArrayList<>();
            for (int i = 0; i < numMaterials; i++) {
                AIMaterial aiMaterial = AIMaterial.create(aiScene.mMaterials().get(i));
                materialList.add(processMaterial(aiMaterial, modelDir, textureCache));
            }

            int numMeshes = aiScene.mNumMeshes();
            PointerBuffer aiMeshes = aiScene.mMeshes();
            if (aiMeshes == null) {
                throw new RuntimeException("Error creating pointer buffer from model: " + modelPath);
            }

            Material defaultMaterial = new Material();
            for (int i = 0; i < numMeshes; i++) {
                AIMesh aiMesh = AIMesh.create(aiMeshes.get(i));
                Mesh mesh = processMesh(aiMesh);
                int materialIdx = aiMesh.mMaterialIndex();
                Material material;
                if (materialIdx >= 0 && materialIdx < materialList.size()) {
                    material = materialList.get(materialIdx);
                } else {
                    material = defaultMaterial;
                }
                material.addMesh(mesh);
            }

            if (!defaultMaterial.getMeshList().isEmpty()) {
                materialList.add(defaultMaterial);
            }
            return new Model(modelId, materialList);
        } finally {
            aiReleaseImport(aiScene);
        }
    }

    private static Material processMaterial(AIMaterial aiMaterial, String modelDir, TextureCache textureCache) {
        Material material = new Material();
        try (MemoryStack stack = MemoryStack.stackPush()) {
            AIColor4D color = AIColor4D.create();
            int result = aiGetMaterialColor(aiMaterial, AI_MATKEY_COLOR_DIFFUSE, aiTextureType_NONE, 0, color);
            if (result == aiReturn_SUCCESS) {
                material.setDiffuseColor(new Vector4f(color.r(), color.g(), color.b(), color.a()));
            }

            AIString aiTexturePath = AIString.calloc(stack);
            aiGetMaterialTexture(aiMaterial, aiTextureType_DIFFUSE, 0, aiTexturePath, (IntBuffer) null, null, null, null, null, null);
            String texturePath = aiTexturePath.dataString();
            if (texturePath != null && !texturePath.isBlank()) {
                material.setTexturePath(modelDir + File.separator + texturePath);
                textureCache.createTexture(material.getTexturePath());
            }
            return material;
        }
    }

    private static Mesh processMesh(AIMesh aiMesh) {
        MeshData meshData = new MeshData(processVertices(aiMesh), processTexCoords(aiMesh), processIndices(aiMesh));
        return new Mesh(meshData);
    }

    private static float[] processVertices(AIMesh aiMesh) {
        AIVector3D.Buffer buffer = aiMesh.mVertices();
        float[] data = new float[buffer.remaining() * 3];
        int pos = 0;
        while (buffer.hasRemaining()) {
            AIVector3D vertex = buffer.get();
            data[pos++] = vertex.x();
            data[pos++] = vertex.y();
            data[pos++] = vertex.z();
        }
        return data;
    }

    private static float[] processTexCoords(AIMesh aiMesh) {
        AIVector3D.Buffer buffer = aiMesh.mTextureCoords(0);
        if (buffer == null) {
            return new float[]{};
        }
        float[] data = new float[buffer.remaining() * 2];
        int pos = 0;
        while (buffer.hasRemaining()) {
            AIVector3D texCoord = buffer.get();
            data[pos++] = texCoord.x();
            data[pos++] = texCoord.y();
        }
        return data;
    }

    private static int[] processIndices(AIMesh aiMesh) {
        List<Integer> indices = new ArrayList<>();
        int numFaces = aiMesh.mNumFaces();
        AIFace.Buffer aiFaces = aiMesh.mFaces();
        for (int i = 0; i < numFaces; i++) {
            AIFace aiFace = aiFaces.get(i);
            IntBuffer buffer = aiFace.mIndices();
            while (buffer.hasRemaining()) {
                indices.add(buffer.get());
            }
        }
        return indices.stream().mapToInt(Integer::intValue).toArray();
    }

}
