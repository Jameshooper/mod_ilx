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

public class Modeloofies extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("mod_ilx", "modeloofies"), "main");
	public final ModelPart head;

	public Modeloofies(ModelPart root) {
		super(root);
		this.head = root.getChild("head");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition head = partdefinition.addOrReplaceChild("head",
				CubeListBuilder.create().texOffs(28, 43).addBox(-4.0F, -12.0F, -5.0F, 9.0F, 12.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-3.0F, -11.0F, -6.0F, 7.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(16, 0)
						.addBox(-5.0F, -11.0F, -4.0F, 1.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-3.0F, -11.0F, 4.0F, 7.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(48, 47)
						.addBox(5.0F, -11.0F, -4.0F, 1.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(0, 8).addBox(-3.0F, 0.0F, -4.0F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(32, 56)
						.addBox(-3.0F, -13.0F, -4.0F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 23.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 16, 16);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

	}
}