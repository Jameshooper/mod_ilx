// Made with Blockbench 4.8.1
// Exported for Minecraft version 1.15 - 1.16 with Mojang mappings
// Paste this class into your mod and generate all required imports

public static class Modeltripmine2 extends EntityModel<Entity> {
	private final ModelRenderer bone;
	private final ModelRenderer bone2;
	private final ModelRenderer bone3;
	private final ModelRenderer bone4;
	private final ModelRenderer bb_main;

	public Modeltripmine2() {
		texWidth = 64;
		texHeight = 64;

		bone = new ModelRenderer(this);
		bone.setPos(0.0F, 24.0F, 0.0F);
		bone.texOffs(20, 10).addBox(-6.0F, -2.0F, -6.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
		bone.texOffs(0, 13).addBox(4.0F, -2.0F, -6.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
		bone.texOffs(10, 10).addBox(4.0F, -2.0F, 4.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
		bone.texOffs(10, 4).addBox(-6.0F, -2.0F, 4.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);

		bone2 = new ModelRenderer(this);
		bone2.setPos(0.0F, 14.0F, 0.0F);
		bone2.texOffs(10, 0).addBox(-6.0F, -2.0F, -6.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
		bone2.texOffs(0, 9).addBox(4.0F, -2.0F, -6.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
		bone2.texOffs(0, 4).addBox(4.0F, -2.0F, 4.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
		bone2.texOffs(0, 0).addBox(-6.0F, -2.0F, 4.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);

		bone3 = new ModelRenderer(this);
		bone3.setPos(-5.0F, 17.0F, 5.0F);
		bone3.texOffs(0, 27).addBox(0.0F, -3.0F, -10.0F, 1.0F, 8.0F, 1.0F, 0.0F, false);
		bone3.texOffs(24, 21).addBox(0.0F, -3.0F, -1.0F, 1.0F, 8.0F, 1.0F, 0.0F, false);
		bone3.texOffs(20, 4).addBox(1.0F, -4.0F, -1.0F, 8.0F, 1.0F, 1.0F, 0.0F, false);
		bone3.texOffs(20, 2).addBox(1.0F, 5.0F, -1.0F, 8.0F, 1.0F, 1.0F, 0.0F, false);
		bone3.texOffs(20, 0).addBox(1.0F, 5.0F, -10.0F, 8.0F, 1.0F, 1.0F, 0.0F, false);
		bone3.texOffs(12, 19).addBox(1.0F, -4.0F, -10.0F, 8.0F, 1.0F, 1.0F, 0.0F, false);
		bone3.texOffs(10, 10).addBox(0.0F, -4.0F, -9.0F, 1.0F, 1.0F, 8.0F, 0.0F, false);
		bone3.texOffs(10, 1).addBox(0.0F, 5.0F, -9.0F, 1.0F, 1.0F, 8.0F, 0.0F, false);

		bone4 = new ModelRenderer(this);
		bone4.setPos(4.0F, 17.0F, 5.0F);
		bone4.texOffs(20, 21).addBox(0.0F, -3.0F, -10.0F, 1.0F, 8.0F, 1.0F, 0.0F, false);
		bone4.texOffs(16, 21).addBox(0.0F, -3.0F, -1.0F, 1.0F, 8.0F, 1.0F, 0.0F, false);
		bone4.texOffs(0, 9).addBox(0.0F, -4.0F, -9.0F, 1.0F, 1.0F, 8.0F, 0.0F, false);
		bone4.texOffs(0, 0).addBox(0.0F, 5.0F, -9.0F, 1.0F, 1.0F, 8.0F, 0.0F, false);

		bb_main = new ModelRenderer(this);
		bb_main.setPos(0.0F, 24.0F, 0.0F);
		bb_main.texOffs(0, 19).addBox(-2.0F, -8.0F, -2.0F, 4.0F, 4.0F, 4.0F, 0.0F, false);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
		// previously the render function, render code was moved to a method below
	}

	@Override
	public void renderToBuffer(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		bone.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
		bone2.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
		bone3.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
		bone4.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
		bb_main.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.xRot = x;
		modelRenderer.yRot = y;
		modelRenderer.zRot = z;
	}

	public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity e) {
		super.setRotationAngles(f, f1, f2, f3, f4, f5, e);
	}
}