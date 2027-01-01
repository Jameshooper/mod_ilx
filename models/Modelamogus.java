// Made with Blockbench 4.1.3
// Exported for Minecraft version 1.15 - 1.16 with MCP mappings
// Paste this class into your mod and generate all required imports

public static class Modelamogus extends EntityModel<Entity> {
	private final ModelRenderer bodyandhead;

	public Modelamogus() {
		textureWidth = 64;
		textureHeight = 64;

		bodyandhead = new ModelRenderer(this);
		bodyandhead.setRotationPoint(0.0F, 24.0F, 0.0F);
		bodyandhead.setTextureOffset(0, 0).addBox(-1.0F, -28.0F, -14.0F, 0.0F, 28.0F, 29.0F, 0.0F, false);
	}

	@Override
	public void render(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay, float red,
			float green, float blue, float alpha) {
		bodyandhead.render(matrixStack, buffer, packedLight, packedOverlay);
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