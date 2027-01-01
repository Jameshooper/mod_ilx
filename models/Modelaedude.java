// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.15 - 1.16 with MCP mappings
// Paste this class into your mod and generate all required imports

public static class Modelaedude extends EntityModel<Entity> {
	private final ModelRenderer e;
	private final ModelRenderer a;

	public Modelaedude() {
		textureWidth = 64;
		textureHeight = 64;

		e = new ModelRenderer(this);
		e.setRotationPoint(0.0F, 24.0F, 0.0F);
		e.setTextureOffset(0, 28).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 11.0F, 0.0F, false);
		e.setTextureOffset(8, 41).addBox(-1.0F, -4.0F, -7.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
		e.setTextureOffset(16, 41).addBox(-1.0F, -14.0F, -7.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
		e.setTextureOffset(28, 0).addBox(-1.0F, -16.0F, -5.0F, 2.0F, 2.0F, 10.0F, 0.0F, false);
		e.setTextureOffset(34, 36).addBox(-1.0F, -14.0F, 5.0F, 2.0F, 5.0F, 2.0F, 0.0F, false);
		e.setTextureOffset(0, 0).addBox(-1.0F, -9.0F, -7.0F, 2.0F, 2.0F, 12.0F, 0.0F, false);

		a = new ModelRenderer(this);
		a.setRotationPoint(0.0F, 8.0F, -16.0F);
		setRotationAngle(a, 3.1416F, 0.0F, 0.0F);
		a.setTextureOffset(28, 12).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 10.0F, 0.0F, false);
		a.setTextureOffset(34, 43).addBox(-1.0F, -4.0F, 5.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
		a.setTextureOffset(42, 36).addBox(-1.0F, -4.0F, -7.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
		a.setTextureOffset(26, 36).addBox(-1.0F, -12.0F, -9.0F, 2.0F, 8.0F, 2.0F, 0.0F, false);
		a.setTextureOffset(42, 40).addBox(-1.0F, -14.0F, -7.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
		a.setTextureOffset(28, 24).addBox(-1.0F, -16.0F, -5.0F, 2.0F, 2.0F, 10.0F, 0.0F, false);
		a.setTextureOffset(0, 41).addBox(-1.0F, -14.0F, 5.0F, 2.0F, 5.0F, 2.0F, 0.0F, false);
		a.setTextureOffset(0, 14).addBox(-1.0F, -9.0F, -7.0F, 2.0F, 2.0F, 12.0F, 0.0F, false);
	}

	@Override
	public void setRotationAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks,
			float netHeadYaw, float headPitch) {
		// previously the render function, render code was moved to a method below
	}

	@Override
	public void render(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay, float red,
			float green, float blue, float alpha) {
		e.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
		a.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}
}