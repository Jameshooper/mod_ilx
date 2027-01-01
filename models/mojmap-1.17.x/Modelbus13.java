public class Modelbus13<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "modelbus13"), "main");
	private final ModelPart rengas4;
	private final ModelPart rengas3;
	private final ModelPart rengas2;
	private final ModelPart rengas1;
	private final ModelPart bb_main;

	public Modelbus13(ModelPart root) {
		this.rengas4 = root.getChild("rengas4");
		this.rengas3 = root.getChild("rengas3");
		this.rengas2 = root.getChild("rengas2");
		this.rengas1 = root.getChild("rengas1");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition rengas4 = partdefinition.addOrReplaceChild("rengas4", CubeListBuilder.create().texOffs(30, 48).addBox(18.0F, -10.0F, 50.0F, 7.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition rengas3 = partdefinition.addOrReplaceChild("rengas3", CubeListBuilder.create().texOffs(0, 32).addBox(18.0F, -10.0F, -60.0F, 7.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition rengas2 = partdefinition.addOrReplaceChild("rengas2", CubeListBuilder.create().texOffs(30, 16).addBox(-25.0F, -10.0F, -60.0F, 7.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition rengas1 = partdefinition.addOrReplaceChild("rengas1", CubeListBuilder.create().texOffs(0, 0).addBox(-25.0F, -10.0F, 51.0F, 7.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 0).addBox(-24.0F, -47.0F, -68.0F, 48.0F, 47.0F, 143.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 512, 512);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
}
