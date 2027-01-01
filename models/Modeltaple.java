// Made with Blockbench 4.1.3
// Exported for Minecraft version 1.15 - 1.16 with MCP mappings
// Paste this class into your mod and generate all required imports

public static class Modeltaple extends EntityModel<Entity> {
	private final ModelRenderer legs;
	private final ModelRenderer body;

	public Modeltaple() {
		textureWidth = 128;
		textureHeight = 128;

		legs = new ModelRenderer(this);
		legs.setRotationPoint(0.0F, 24.0F, 0.0F);
		legs.setTextureOffset(4, 0).addBox(-11.0F, -14.0F, -8.0F, 1.0F, 14.0F, 1.0F, 0.0F, false);
		legs.setTextureOffset(12, 0).addBox(10.0F, -14.0F, 7.0F, 1.0F, 14.0F, 1.0F, 0.0F, false);
		legs.setTextureOffset(8, 0).addBox(10.0F, -14.0F, -8.0F, 1.0F, 14.0F, 1.0F, 0.0F, false);
		legs.setTextureOffset(0, 0).addBox(-11.0F, -14.0F, 7.0F, 1.0F, 14.0F, 1.0F, 0.0F, false);

		body = new ModelRenderer(this);
		body.setRotationPoint(0.0F, 24.0F, 0.0F);
		body.setTextureOffset(0, 0).addBox(-13.0F, -15.0F, -9.0F, 26.0F, 1.0F, 18.0F, 0.0F, false);
	}

	@Override
	public void render(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay, float red,
			float green, float blue, float alpha) {
		legs.render(matrixStack, buffer, packedLight, packedOverlay);
		body.render(matrixStack, buffer, packedLight, packedOverlay);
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