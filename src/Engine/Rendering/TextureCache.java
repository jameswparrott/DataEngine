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
        if (texturePath == null || texturePath.isBlank()) {
            throw new IllegalArgumentException("Texture path must not be null or blank");
        }
        Path path = Path.of(texturePath);
        if (!Files.isRegularFile(path) || !Files.isReadable(path)) {
            throw new IllegalArgumentException("Texture file does not exist or is not readable: " + texturePath);
        }
        return textureMap.computeIfAbsent(texturePath, Texture::new);
    }

    public Texture getTexture(String texturePath) {
        if (texturePath != null) {
            Texture texture = textureMap.get(texturePath);
            if (texture == null) {
                throw new IllegalArgumentException("Texture has not been loaded into the cache: " + texturePath);
            }
            return texture;
        }
        return textureMap.get(DEFAULT_TEXTURE);
    }

    public String asList() {
        return textureMap.keySet().toString();
    }

    public void cleanup() {
        textureMap.values().forEach(Texture::cleanup);
    }

}
