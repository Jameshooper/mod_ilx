package net.mcreator.modilx.client.model;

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

public class Modelkarhunrautaclose extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("mod_ilx", "modelkarhunrautaclose"), "main");
	public final ModelPart bottom;
	public final ModelPart hammas1;
	public final ModelPart hammas2;

	public Modelkarhunrautaclose(ModelPart root) {
		super(root);
		this.bottom = root.getChild("bottom");
		this.hammas1 = this.bottom.getChild("hammas1");
		this.hammas2 = this.bottom.getChild("hammas2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bottom = partdefinition.addOrReplaceChild("bottom",
				CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -1.0F, -1.0F, 16.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(26, 4).addBox(-8.0F, -1.0F, -6.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(23, 22)
						.addBox(-8.0F, -1.0F, 1.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(23, 16).addBox(6.0F, -1.0F, 1.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(23, 10)
						.addBox(6.0F, -1.0F, -6.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(0, 12).addBox(-6.0F, -1.0F, -8.0F, 12.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 9)
						.addBox(-6.0F, -1.0F, 6.0F, 12.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(23, 24).addBox(6.0F, -1.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(23, 22)
						.addBox(6.0F, -1.0F, 6.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(23, 18).addBox(-7.0F, -1.0F, 6.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(23, 16)
						.addBox(-7.0F, -1.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition hammas1 = bottom.addOrReplaceChild("hammas1",
				CubeListBuilder.create().texOffs(14, 21).addBox(6.0F, -1.0F, -5.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(0, 6).addBox(-6.0F, -1.0F, -7.0F, 12.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(13, 17)
						.addBox(5.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(9, 17).addBox(3.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 17)
						.addBox(1.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(13, 15).addBox(-1.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(9, 15)
						.addBox(-3.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 15).addBox(-5.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 21)
						.addBox(-8.0F, -1.0F, -5.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -1.0F, -1.0F, -1.1345F, 0.0F, 0.0F));
		PartDefinition hammas2 = bottom.addOrReplaceChild("hammas2",
				CubeListBuilder.create().texOffs(14, 15).addBox(6.0F, -1.0F, -5.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(0, 3).addBox(-6.0F, -1.0F, -7.0F, 12.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 23)
						.addBox(-2.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(13, 21).addBox(0.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(9, 21)
						.addBox(2.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 21).addBox(4.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(9, 23)
						.addBox(-6.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 15).addBox(-8.0F, -1.0F, -5.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(13, 23)
						.addBox(-4.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -1.0F, 1.0F, 2.0071F, 0.0F, 3.1416F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

	}
}