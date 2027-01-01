public class Modeltaple<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "modeltaple"), "main");
	private final ModelPart legs;
	private final ModelPart body;

	public Modeltaple(ModelPart root) {
		this.legs = root.getChild("legs");
		this.body = root.getChild("body");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition legs = partdefinition.addOrReplaceChild("legs", CubeListBuilder.create().texOffs(4, 0).addBox(-11.0F, -14.0F, -8.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(12, 0).addBox(10.0F, -14.0F, 7.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(8, 0).addBox(10.0F, -14.0F, -8.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-11.0F, -14.0F, 7.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-13.0F, -15.0F, -9.0F, 26.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
}
