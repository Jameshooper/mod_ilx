public class Modelgooooolmbutpro<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "modelgooooolmbutpro"), "main");
	private final ModelPart jalat2;
	private final ModelPart kaadet;
	private final ModelPart jalat1;
	private final ModelPart bb_main;

	public Modelgooooolmbutpro(ModelPart root) {
		this.jalat2 = root.getChild("jalat2");
		this.kaadet = root.getChild("kaadet");
		this.jalat1 = root.getChild("jalat1");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition jalat2 = partdefinition.addOrReplaceChild("jalat2", CubeListBuilder.create().texOffs(0, 56).addBox(-19.0F, -13.0F, -5.0F, 5.0F, 13.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition kaadet = partdefinition.addOrReplaceChild("kaadet", CubeListBuilder.create().texOffs(30, 30).addBox(-11.0F, -18.0F, -1.0F, 7.0F, 18.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 30).addBox(15.0F, -18.0F, -1.0F, 7.0F, 18.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition jalat1 = partdefinition.addOrReplaceChild("jalat1", CubeListBuilder.create().texOffs(54, 50).addBox(-3.0F, -13.0F, 0.0F, 5.0F, 13.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 0).addBox(-10.0F, -32.0F, -5.0F, 19.0F, 20.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-2.0F, -22.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.jalat2.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
		this.jalat1.xRot = Mth.cos(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
		this.kaadet.yRot = Mth.cos(limbSwing * 0.6662F) * limbSwingAmount;
		this.bb_main.yRot = ageInTicks / 20.f;
	}
}
