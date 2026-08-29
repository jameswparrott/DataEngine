package Engine.Rendering;

import java.util.HashMap;

public class TextureCache {

    public static final String DEFAULT_TEXTURE = "rsc/textures/default_texture.png";

    private HashMap<String, Texture> textureMap;

    public TextureCache() {
        textureMap = new HashMap<>();
        textureMap.put(DEFAULT_TEXTURE, new Texture(DEFAULT_TEXTURE));
    }

    public Texture createTexture(String texturePath) {
        return textureMap.computeIfAbsent(texturePath, Texture::new);
    }

    public Texture getTexture(String texturePath) {
        if (texturePath != null) {
            return textureMap.get(texturePath);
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
