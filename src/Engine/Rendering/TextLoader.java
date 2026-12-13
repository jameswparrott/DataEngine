package Engine.Rendering;

import Engine.Math.Vector4f;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TextLoader {

    private TextLoader() {

    }

    public static Model loadModel(String modelId, String fontPath, String text, int rows, int cols, TextureCache textureCache) {
        Material material = new Material();
        material.setTexturePath(fontPath);
        textureCache.createTexture(fontPath);
        material.addMesh(new Mesh(loadText(text, rows, cols)));
        material.setDiffuseColor(new Vector4f(1.0f, 1.0f, 1.0f, 1.0f));
        List<Material> materials = new ArrayList<>();
        materials.add(material);
        return new Model(modelId, materials);
    }

    private static MeshData loadText(String text, int rows, int cols) {
        byte[] chars = text.getBytes(StandardCharsets.US_ASCII);
        int glyphCount = chars.length;
        float cellWidth = 1.0f / cols;
        float cellHeight = 1.0f / rows;

        float[] positions = new float[glyphCount * 12];
        float[] texCoords = new float[glyphCount * 8];
        int[] indices = new int[glyphCount * 6];

        for (int i = 0; i < glyphCount; i++) {
            int glyph = chars[i];
            int col = glyph % cols;
            int row = glyph / cols;

            int vertex = i * 12;
            positions[vertex] = i * cellWidth;
            positions[vertex + 3] = i * cellWidth + cellWidth;
            positions[vertex + 6] = i * cellWidth + cellWidth;
            positions[vertex + 7] = cellHeight;
            positions[vertex + 9] = i * cellWidth;
            positions[vertex + 10] = cellHeight;

            float u0 = col * cellWidth;
            float u1 = u0 + cellWidth;
            float v0 = 1.0f - (row + 1) * cellHeight;
            float v1 = 1.0f - row * cellHeight;
            int uv = i * 8;

            texCoords[uv] = u0;
            texCoords[uv + 1] = v0;
            texCoords[uv + 2] = u1;
            texCoords[uv + 3] = v0;
            texCoords[uv + 4] = u1;
            texCoords[uv + 5] = v1;
            texCoords[uv + 6] = u0;
            texCoords[uv + 7] = v1;

            int first = i * 4;
            int index = i * 6;
            indices[index] = first;
            indices[index + 1] = first + 1;
            indices[index + 2] = first + 2;
            indices[index + 3] = first + 2;
            indices[index + 4] = first + 3;
            indices[index + 5] = first;
        }

        return new MeshData(positions, texCoords, indices);
    }

}
