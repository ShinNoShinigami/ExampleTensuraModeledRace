package RaceModelAddon.exampletensuramodeledrace.models;// Made with Blockbench 4.12.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import RaceModelAddon.exampletensuramodeledrace.ExampleTensuraModeledRace;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.shin.shinstensuraracemodeladdon.CustomTensuraModelFormat;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class LizardmenModel<T extends LivingEntity> extends HierarchicalModel<T> implements CustomTensuraModelFormat<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(ExampleTensuraModeledRace.MODID, "lizardmenmodel"), "main");
	public ModelPart root;
    private final ModelPart LIZARDMAN;
	private final ModelPart BODY;
	private final ModelPart HEAD;
	private final ModelPart LEFTARM;
	private final ModelPart RIGHTARM;
	private final ModelPart LEFTLEG;
	private final ModelPart RIGHTLEG;
	private final ModelPart TAIL;
	private final ModelPart tail1;
	private final ModelPart tail2;
	private final ModelPart tail3;
	private final ModelPart tail4;
	private final ModelPart LEFTWING;
	private final ModelPart RIGHTWING;

	public LizardmenModel(ModelPart root) {
        this.root = root;
        this.LIZARDMAN = root.getChild("LIZARDMAN");
        this.BODY = this.LIZARDMAN.getChild("BODY");
        this.TAIL = this.BODY.getChild("TAIL");
        this.tail1 = this.TAIL.getChild("tail1");
        this.tail2 = this.tail1.getChild("tail2");
        this.tail3 = this.tail2.getChild("tail3");
        this.tail4 = this.tail3.getChild("tail4");
        this.RIGHTWING = this.BODY.getChild("RIGHTWING");
        this.LEFTWING = this.BODY.getChild("LEFTWING");
        this.HEAD = this.LIZARDMAN.getChild("HEAD");
        this.LEFTARM = this.LIZARDMAN.getChild("LEFTARM");
        this.RIGHTARM = this.LIZARDMAN.getChild("RIGHTARM");
        this.LEFTLEG = this.LIZARDMAN.getChild("LEFTLEG");
        this.RIGHTLEG = this.LIZARDMAN.getChild("RIGHTLEG");
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = HumanoidModel.createMesh(new CubeDeformation(0.0f), 0f);
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition LIZARDMAN = partdefinition.addOrReplaceChild("LIZARDMAN", CubeListBuilder.create(), PartPose.offset(0.0F, 13.0F, -1.0F));

        PartDefinition BODY = LIZARDMAN.addOrReplaceChild("BODY", CubeListBuilder.create().texOffs(0, 15).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 13.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -15.0F, 1.0F));

        PartDefinition TAIL = BODY.addOrReplaceChild("TAIL", CubeListBuilder.create().texOffs(24, 15).addBox(-2.0F, -1.0F, 0.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.0F, 1.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition tail1 = TAIL.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(17, 26).addBox(-1.5F, -1.0F, -1.0F, 4.0F, 4.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.2618F, 0.0F, 0.0F));

        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(32, 0).addBox(-1.0F, -1.0F, 0.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.2618F, 0.0F, 0.0F));

        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(16, 37).addBox(-0.5F, -1.0F, -1.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, 0.5236F, 0.0F, 0.0F));

        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(20, 15).addBox(0.0F, -1.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.7854F, 0.0F, 0.0F));

        PartDefinition RIGHTWING = BODY.addOrReplaceChild("RIGHTWING", CubeListBuilder.create(), PartPose.offset(-2.0F, 9.0F, 2.0F));

        PartDefinition cube_r1 = RIGHTWING.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(40, 33).mirror().addBox(-12.0F, -15.0F, 0.0F, 12.0F, 25.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

        PartDefinition LEFTWING = BODY.addOrReplaceChild("LEFTWING", CubeListBuilder.create(), PartPose.offset(2.0F, 9.0F, 2.0F));

        PartDefinition cube_r2 = LEFTWING.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(40, 33).addBox(0.0F, -15.0F, 0.0F, 12.0F, 25.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

        PartDefinition HEAD = LIZARDMAN.addOrReplaceChild("HEAD", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -7.0F, -3.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(24, 0).addBox(-2.5F, -3.0F, -10.0F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(46, 17).addBox(-3.5F, -7.0F, -5.0F, 7.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(32, 26).addBox(-3.0F, -4.0F, -8.0F, 6.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -15.0F, 1.0F));

        PartDefinition cube_r3 = HEAD.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1.0F, -4.25F, -0.75F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 15).mirror().addBox(-0.5F, -7.25F, -0.75F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 15).addBox(5.7F, -7.25F, -0.75F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(5.2F, -4.25F, -0.75F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1F, -6.25F, 0.75F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r4 = HEAD.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(32, 9).addBox(-2.5F, -18.0F, 8.5F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 15.0F, -1.0F, 0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r5 = HEAD.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(20, 55).addBox(-2.5F, -14.0F, 12.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 15.0F, -1.0F, 0.5236F, 0.0F, 0.0F));

        PartDefinition cube_r6 = HEAD.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 51).addBox(-2.0F, -23.0F, 3.5F, 4.0F, 7.0F, 6.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 15.0F, -1.2F, 0.1309F, 0.0F, 0.0F));

        PartDefinition LEFTARM = LIZARDMAN.addOrReplaceChild("LEFTARM", CubeListBuilder.create().texOffs(50, 0).mirror().addBox(0.0F, -2.0F, -2.0F, 3.0F, 13.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(4.0F, -13.0F, 1.0F));

        PartDefinition RIGHTARM = LIZARDMAN.addOrReplaceChild("RIGHTARM", CubeListBuilder.create().texOffs(50, 0).addBox(-3.0F, -2.0F, -4.0F, 3.0F, 13.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, -13.0F, 3.0F));

        PartDefinition LEFTLEG = LIZARDMAN.addOrReplaceChild("LEFTLEG", CubeListBuilder.create().texOffs(0, 32).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.0F, -2.0F, 1.0F));

        PartDefinition RIGHTLEG = LIZARDMAN.addOrReplaceChild("RIGHTLEG", CubeListBuilder.create().texOffs(0, 32).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -2.0F, 1.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		LIZARDMAN.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override
    public @NotNull ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T t, float v, float v1, float v2, float v3, float v4, Model model) {
        if(model instanceof PlayerModel<?> model1){
            this.HEAD.copyFrom(model1.head);
            this.BODY.copyFrom(model1.body);
            this.LEFTARM.copyFrom(model1.leftArm);
            this.RIGHTARM.copyFrom(model1.rightArm);
            this.LEFTLEG.copyFrom(model1.leftLeg);
            this.RIGHTLEG.copyFrom(model1.rightLeg);
        }
    }

    @Override
    public void setupAnim(T t, float v, float v1, float v2, float v3, float v4) {

    }
}