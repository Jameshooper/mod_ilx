// Made with Blockbench 4.5.2
// Exported for Minecraft version 1.15 - 1.16 with MCP mappings
// Paste this class into your mod and generate all required imports

public static class Modeloofies extends EntityModel<Entity> {
	private final ModelRenderer head;

	public Modeloofies() {
		textureWidth = 16;
		textureHeight = 16;

		head = new ModelRenderer(this);
		head.setRotationPoint(0.0F, 23.0F, 0.0F);
		head.setTextureOffset(28, 43).addBox(-4.0F, -12.0F, -5.0F, 9.0F, 12.0F, 9.0F, 0.0F, false);
		head.setTextureOffset(0, 0).addBox(-3.0F, -11.0F, -6.0F, 7.0F, 10.0F, 1.0F, 0.0F, false);
		head.setTextureOffset(16, 0).addBox(-5.0F, -11.0F, -4.0F, 1.0F, 10.0F, 7.0F, 0.0F, false);
		head.setTextureOffset(0, 0).addBox(-3.0F, -11.0F, 4.0F, 7.0F, 10.0F, 1.0F, 0.0F, false);
		head.setTextureOffset(48, 47).addBox(5.0F, -11.0F, -4.0F, 1.0F, 10.0F, 7.0F, 0.0F, false);
		head.setTextureOffset(0, 8).addBox(-3.0F, 0.0F, -4.0F, 7.0F, 1.0F, 7.0F, 0.0F, false);
		head.setTextureOffset(32, 56).addBox(-3.0F, -13.0F, -4.0F, 7.0F, 1.0F, 7.0F, 0.0F, false);
	}

	@Override
	public void render(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay, float red,
			float green, float blue, float alpha) {
		head.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}

	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity e) {
		super.setRotationAngles(f, f1, f2, f3, f4, f5, e);
	}
}