public class Modelamogus<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "modelamogus"), "main");
	private final ModelPart bodyandhead;

	public Modelamogus(ModelPart root) {
		this.bodyandhead = root.getChild("bodyandhead");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bodyandhead = partdefinition.addOrReplaceChild("bodyandhead", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -28.0F, -14.0F, 0.0F, 28.0F, 29.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
}
