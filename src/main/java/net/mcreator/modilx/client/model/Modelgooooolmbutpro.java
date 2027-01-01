package net.mcreator.modilx.client.model;

import net.minecraft.util.Mth;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

public class Modelgooooolmbutpro extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("mod_ilx", "modelgooooolmbutpro"), "main");
	public final ModelPart jalat2;
	public final ModelPart kaadet;
	public final ModelPart jalat1;
	public final ModelPart bb_main;

	public Modelgooooolmbutpro(ModelPart root) {
		super(root);
		this.jalat2 = root.getChild("jalat2");
		this.kaadet = root.getChild("kaadet");
		this.jalat1 = root.getChild("jalat1");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition jalat2 = partdefinition.addOrReplaceChild("jalat2", CubeListBuilder.create().texOffs(0, 56).addBox(-19.0F, -13.0F, -5.0F, 5.0F, 13.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(8.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition kaadet = partdefinition.addOrReplaceChild("kaadet",
				CubeListBuilder.create().texOffs(30, 30).addBox(-11.0F, -18.0F, -1.0F, 7.0F, 18.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 30).addBox(15.0F, -18.0F, -1.0F, 7.0F, 18.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition jalat1 = partdefinition.addOrReplaceChild("jalat1", CubeListBuilder.create().texOffs(54, 50).addBox(-3.0F, -13.0F, 0.0F, 5.0F, 13.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(8.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(0, 0).addBox(-10.0F, -32.0F, -5.0F, 19.0F, 20.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-2.0F, -22.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

		this.jalat2.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
		this.jalat1.xRot = Mth.cos(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
		this.kaadet.yRot = Mth.cos(limbSwing * 0.6662F) * limbSwingAmount;
		this.bb_main.yRot = ageInTicks / 20.f;
	}
}