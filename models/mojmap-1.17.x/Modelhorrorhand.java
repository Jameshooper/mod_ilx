public class Modelhorrorhand<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "modelhorrorhand"), "main");
	private final ModelPart bb_main;
	private final ModelPart cube_r1;

	public Modelhorrorhand(ModelPart root) {
		this.bb_main = root.getChild("bb_main");
		this.cube_r1 = this.bb_main.getChild("cube_r1");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -14.0F, -1.0F, 12.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(-5.0F, -13.0F, -2.0F, 10.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(28, 0).addBox(0.0F, -24.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(28, 12).addBox(-4.0F, -23.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(28, 24).addBox(-8.0F, -20.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 32).addBox(4.0F, -23.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition cube_r1 = bb_main.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(8, 32).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -7.0F, 0.0F, 0.0F, 0.0F, 0.6981F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
}
