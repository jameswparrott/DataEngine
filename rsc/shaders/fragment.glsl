#version 330

in vec2 outTexCoord;

struct Material {
    vec4 diffuse;
};

uniform sampler2D texSampler;
uniform Material material;

out vec4 fragColor;

void main()
{
    fragColor = texture(texSampler, outTexCoord) * material.diffuse;
}