// Made with Blockbench 4.8.1
// Exported for Minecraft version 1.15 - 1.16 with MCP mappings
// Paste this class into your mod and generate all required imports

public static class Modeluoltraaaa extends EntityModel<Entity> {
	private final ModelRenderer main;
	private final ModelRenderer wheels;

	public Modeluoltraaaa() {
		textureWidth = 256;
		textureHeight = 256;

		main = new ModelRenderer(this);
		main.setRotationPoint(0.0F, 24.0F, 0.0F);
		main.setTextureOffset(0, 0).addBox(-8.0F, -16.0F, -29.0F, 16.0F, 14.0F, 51.0F, 0.0F, false);
		main.setTextureOffset(0, 65).addBox(-9.0F, -28.0F, -16.0F, 17.0F, 13.0F, 20.0F, 0.0F, false);
		main.setTextureOffset(20, 24).addBox(2.0F, -14.0F, -30.0F, 4.0F, 4.0F, 2.0F, 0.0F, false);
		main.setTextureOffset(12, 0).addBox(-8.0F, -14.0F, -30.0F, 4.0F, 4.0F, 2.0F, 0.0F, false);

		wheels = new ModelRenderer(this);
		wheels.setRotationPoint(0.0F, 24.0F, 0.0F);
		wheels.setTextureOffset(24, 0).addBox(8.0F, -8.0F, 10.0F, 2.0F, 8.0F, 8.0F, 0.0F, false);
		wheels.setTextureOffset(0, 16).addBox(8.0F, -8.0F, -22.0F, 2.0F, 8.0F, 8.0F, 0.0F, false);
		wheels.setTextureOffset(12, 8).addBox(-10.0F, -8.0F, -22.0F, 2.0F, 8.0F, 8.0F, 0.0F, false);
		wheels.setTextureOffset(0, 0).addBox(-10.0F, -8.0F, 7.0F, 2.0F, 8.0F, 8.0F, 0.0F, false);
	}

	@Override
	public void render(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay, float red,
			float green, float blue, float alpha) {
		main.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
		wheels.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}

	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity e) {
		super.setRotationAngles(f, f1, f2, f3, f4, f5, e);
		this.wheels.rotateAngleX = f2;
	}
}