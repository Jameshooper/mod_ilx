public class Modeluoltraaaa<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "modeluoltraaaa"), "main");
	private final ModelPart main;
	private final ModelPart wheels;

	public Modeluoltraaaa(ModelPart root) {
		this.main = root.getChild("main");
		this.wheels = root.getChild("wheels");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition main = partdefinition.addOrReplaceChild("main", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -16.0F, -29.0F, 16.0F, 14.0F, 51.0F, new CubeDeformation(0.0F)).texOffs(0, 65).addBox(-9.0F, -28.0F, -16.0F, 17.0F, 13.0F, 20.0F, new CubeDeformation(0.0F)).texOffs(20, 24).addBox(2.0F, -14.0F, -30.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(12, 0).addBox(-8.0F, -14.0F, -30.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition wheels = partdefinition.addOrReplaceChild("wheels", CubeListBuilder.create().texOffs(24, 0).addBox(8.0F, -8.0F, 10.0F, 2.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(8.0F, -8.0F, -22.0F, 2.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(12, 8).addBox(-10.0F, -8.0F, -22.0F, 2.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-10.0F, -8.0F, 7.0F, 2.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.wheels.xRot = ageInTicks;
	}
}
