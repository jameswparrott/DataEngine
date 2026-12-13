package Engine.Rendering;

import Engine.Math.Matrix4f;
import Engine.Math.Vector4f;
import org.lwjgl.system.MemoryUtil;

import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;

import static org.lwjgl.opengl.GL20.*;

public class UniformMap {

    private final int programId;
    private final Map<String, Integer> uniforms;
    private final FloatBuffer matrixBuffer;
    private final FloatBuffer vectorBuffer;

    public UniformMap(int programId) {
        this.programId = programId;
        uniforms = new HashMap<>();
        matrixBuffer = MemoryUtil.memCallocFloat(Matrix4f.LENGTH);
        vectorBuffer = MemoryUtil.memCallocFloat(Vector4f.LENGTH);
    }

    public void createUniform(String uniformName) {
        int uniformLocation = glGetUniformLocation(programId, uniformName);
        if (uniformLocation < 0) {
            throw new RuntimeException("Could not find uniform [" + uniformName + "] in shader program [" + programId + "].");
        }
        uniforms.put(uniformName, uniformLocation);
    }

    public int getUniformLocation(String uniformName) {
        Integer location = uniforms.get(uniformName);
        if (location == null) {
            throw new RuntimeException("Could not find uniform [" + uniformName + "].");
        }
        return location;
    }

    public void setUniform(String uniformName, Matrix4f matrix) {
        matrixBuffer.clear();
        matrix.put(matrixBuffer);
        matrixBuffer.flip();
        glUniformMatrix4fv(getUniformLocation(uniformName), false, matrixBuffer);
    }

    public void setUniform(String uniformName, Vector4f vector) {
        vectorBuffer.clear();
        vector.put(vectorBuffer);
        vectorBuffer.flip();
        glUniform4fv(getUniformLocation(uniformName), vectorBuffer);
    }

    public void setUniform(String uniformName, int value) {
        glUniform1i(getUniformLocation(uniformName), value);
    }

    public void cleanup() {
        MemoryUtil.memFree(matrixBuffer);
        MemoryUtil.memFree(vectorBuffer);
    }

}
