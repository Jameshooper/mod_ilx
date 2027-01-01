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

public class Modeluoltraaaa extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("mod_ilx", "modeluoltraaaa"), "main");
	public final ModelPart main;
	public final ModelPart wheels;

	public Modeluoltraaaa(ModelPart root) {
		super(root);
		this.main = root.getChild("main");
		this.wheels = root.getChild("wheels");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition main = partdefinition.addOrReplaceChild("main",
				CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -16.0F, -29.0F, 16.0F, 14.0F, 51.0F, new CubeDeformation(0.0F)).texOffs(0, 65).addBox(-9.0F, -28.0F, -16.0F, 17.0F, 13.0F, 20.0F, new CubeDeformation(0.0F)).texOffs(20, 24)
						.addBox(2.0F, -14.0F, -30.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(12, 0).addBox(-8.0F, -14.0F, -30.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition wheels = partdefinition.addOrReplaceChild("wheels",
				CubeListBuilder.create().texOffs(24, 0).addBox(8.0F, -8.0F, 10.0F, 2.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(8.0F, -8.0F, -22.0F, 2.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(12, 8)
						.addBox(-10.0F, -8.0F, -22.0F, 2.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-10.0F, -8.0F, 7.0F, 2.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

		this.wheels.xRot = ageInTicks;
	}
}