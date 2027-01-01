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

public class Modelbus13 extends EntityModel<LivingEntityRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("mod_ilx", "modelbus_13"), "main");
	public final ModelPart rengas4;
	public final ModelPart rengas3;
	public final ModelPart rengas2;
	public final ModelPart rengas1;
	public final ModelPart bb_main;

	public Modelbus13(ModelPart root) {
		super(root);
		this.rengas4 = root.getChild("rengas4");
		this.rengas3 = root.getChild("rengas3");
		this.rengas2 = root.getChild("rengas2");
		this.rengas1 = root.getChild("rengas1");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition rengas4 = partdefinition.addOrReplaceChild("rengas4", CubeListBuilder.create().texOffs(30, 48).addBox(18.0F, -10.0F, 50.0F, 7.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition rengas3 = partdefinition.addOrReplaceChild("rengas3", CubeListBuilder.create().texOffs(0, 32).addBox(18.0F, -10.0F, -60.0F, 7.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition rengas2 = partdefinition.addOrReplaceChild("rengas2", CubeListBuilder.create().texOffs(30, 16).addBox(-25.0F, -10.0F, -60.0F, 7.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition rengas1 = partdefinition.addOrReplaceChild("rengas1", CubeListBuilder.create().texOffs(0, 0).addBox(-25.0F, -10.0F, 51.0F, 7.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 0).addBox(-24.0F, -47.0F, -68.0F, 48.0F, 47.0F, 143.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 512, 512);
	}

	public void setupAnim(LivingEntityRenderState state) {
		float limbSwing = state.walkAnimationPos;
		float limbSwingAmount = state.walkAnimationSpeed;
		float ageInTicks = state.ageInTicks;
		float netHeadYaw = state.yRot;
		float headPitch = state.xRot;

	}
}