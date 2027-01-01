public class Modelvessapytypuorii<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "modelvessapytypuorii"), "main");
	private final ModelPart body;

	public Modelvessapytypuorii(ModelPart root) {
		this.body = root.getChild("body");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, -2.0F, 1.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-2.0F, -4.0F, -3.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(31, 16).addBox(-6.0F, -20.0F, 6.0F, 11.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 8).addBox(-3.0F, -22.0F, 6.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(26, 31).addBox(-2.0F, -4.0F, 2.0F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 21).addBox(-2.0F, -2.0F, 6.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-6.0F, -9.0F, -6.0F, 11.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(0, 31).addBox(-4.0F, -5.0F, -4.0F, 7.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-5.0F, -7.0F, -5.0F, 9.0F, 2.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.body.zRot = ageInTicks;
	}
}
