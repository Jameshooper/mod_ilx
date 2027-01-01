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

public class Modelvessapytypuorii extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("mod_ilx", "modelvessapytypuorii"), "main");
	public final ModelPart body;

	public Modelvessapytypuorii(ModelPart root) {
		super(root);
		this.body = root.getChild("body");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition body = partdefinition.addOrReplaceChild("body",
				CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, -2.0F, 1.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-2.0F, -4.0F, -3.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(31, 16)
						.addBox(-6.0F, -20.0F, 6.0F, 11.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 8).addBox(-3.0F, -22.0F, 6.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(26, 31)
						.addBox(-2.0F, -4.0F, 2.0F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 21).addBox(-2.0F, -2.0F, 6.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-6.0F, -9.0F, -6.0F, 11.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(0, 31).addBox(-4.0F, -5.0F, -4.0F, 7.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(0, 16)
						.addBox(-5.0F, -7.0F, -5.0F, 9.0F, 2.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

		this.body.zRot = ageInTicks;
	}
}