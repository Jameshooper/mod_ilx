public class Modelaedude<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "modelaedude"), "main");
	private final ModelPart e;
	private final ModelPart a;

	public Modelaedude(ModelPart root) {
		this.e = root.getChild("e");
		this.a = root.getChild("a");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition e = partdefinition.addOrReplaceChild("e", CubeListBuilder.create().texOffs(0, 28).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(8, 41).addBox(-1.0F, -4.0F, -7.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(16, 41).addBox(-1.0F, -14.0F, -7.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(28, 0).addBox(-1.0F, -16.0F, -5.0F, 2.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(34, 36).addBox(-1.0F, -14.0F, 5.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-1.0F, -9.0F, -7.0F, 2.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition a = partdefinition.addOrReplaceChild("a", CubeListBuilder.create().texOffs(28, 12).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(34, 43).addBox(-1.0F, -4.0F, 5.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(42, 36).addBox(-1.0F, -4.0F, -7.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(26, 36).addBox(-1.0F, -12.0F, -9.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(42, 40).addBox(-1.0F, -14.0F, -7.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(28, 24).addBox(-1.0F, -16.0F, -5.0F, 2.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(0, 41).addBox(-1.0F, -14.0F, 5.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 14).addBox(-1.0F, -9.0F, -7.0F, 2.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.0F, -16.0F, 3.1416F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
}
