package Engine.Rendering;

import java.util.HashMap;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextureCache {

    public static final String DEFAULT_TEXTURE = "rsc/textures/default_texture.png";

    private HashMap<String, Texture> textureMap;

    public TextureCache() {
        textureMap = new HashMap<>();
        textureMap.put(DEFAULT_TEXTURE, new Texture(DEFAULT_TEXTURE));
    }

    public Texture createTexture(String texturePath) {
        validateTexturePath(texturePath);
        return textureMap.computeIfAbsent(texturePath, Texture::new);
    }

    public Texture getTexture(String texturePath) {
        String path = texturePath == null ? DEFAULT_TEXTURE : texturePath;
        if (path.isBlank()) {
            throw new IllegalArgumentException("Texture path must not be blank");
        }
        Texture texture = textureMap.get(path);
        if (texture == null) {
            throw new IllegalArgumentException("Texture has not been loaded into the cache: " + path);
        }
        return texture;
    }

    private static void validateTexturePath(String texturePath) {
        if (texturePath == null || texturePath.isBlank()) {
            throw new IllegalArgumentException("Texture path must not be null or blank");
        }
        Path path = Path.of(texturePath);
        if (!Files.isRegularFile(path) || !Files.isReadable(path)) {
            throw new IllegalArgumentException("Texture file does not exist or is not readable: " + texturePath);
        }
    }

    public String asList() {
        return textureMap.keySet().toString();
    }

    public void cleanup() {
        textureMap.values().forEach(Texture::cleanup);
    }

}
