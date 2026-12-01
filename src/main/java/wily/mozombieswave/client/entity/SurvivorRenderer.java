package wily.mozombieswave.client.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
//? if <1.21.5 {
import net.minecraft.client.model.PlayerModel;
//?}
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
//? if <26.2 {
import net.minecraft.client.renderer.MultiBufferSource;
//?}
//? if >=1.21.5 {
/*import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.data.AtlasIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import wily.mozombieswave.MoZombiesWaveClient;
import wily.mozombieswave.mixin.base.AgeableMobRendererAccessor;
//? if <26.1 {
import net.minecraft.client.renderer.state.CameraRenderState;
//?} else {
/^import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo;
^///?}
*///?}
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import wily.mozombieswave.MoZombiesWave;
import wily.mozombieswave.entity.Survivor;

//? if <1.21.5 {
public class SurvivorRenderer extends HumanoidMobRenderer<Survivor, PlayerModel<Survivor>> {
    public static final net.minecraft.resources.ResourceLocation TEXTURE = MoZombiesWave.identifier("textures/entity/survivor_male.png");
    public static final net.minecraft.resources.ResourceLocation TEXTURE_FEMALE = MoZombiesWave.identifier("textures/entity/survivor_female.png");
    public static final net.minecraft.resources.ResourceLocation TEXTURE_WILY = MoZombiesWave.identifier("textures/entity/survivor_wily.png");

    private final PlayerModel<Survivor> slimModel;
    private final PlayerModel<Survivor> originalModel;

    public SurvivorRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new PlayerModel<>(ctx.bakeLayer(ModelLayers.PLAYER),false), 0.5F);
        this.originalModel = model;
        this.slimModel = new PlayerModel<>(ctx.bakeLayer(ModelLayers.PLAYER_SLIM), true);
        var layer = new HumanoidArmorLayer<>(this, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), ctx.getModelManager());
        var slimLayer = new HumanoidArmorLayer<>(this, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER_SLIM_INNER_ARMOR)), new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER_SLIM_OUTER_ARMOR)), ctx.getModelManager());
        this.addLayer(new RenderLayer<>(this) {
            @Override
            public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int i, Survivor entity, float f, float g, float h, float j, float k, float l) {
                (entity.getVariant().isSlim() ? slimLayer : layer).render(poseStack, multiBufferSource, i, entity, f, g, h, j, k, l);
            }
        });
    }

    @Override
    public void render(Survivor survivor, float p_225623_2_, float p_225623_3_, PoseStack p_225623_4_, MultiBufferSource p_225623_5_, int p_225623_6_) {
        model = survivor.getVariant().isSlim() ? slimModel : originalModel;
        super.render(survivor, p_225623_2_, p_225623_3_, p_225623_4_, p_225623_5_, p_225623_6_);
    }

    @Override
    protected void scale(Survivor survivor, PoseStack poseStack, float f) {
        final float scale = 0.9375f;
        poseStack.scale(scale, scale, scale);
    }

    @Override
    public net.minecraft.resources.ResourceLocation getTextureLocation(Survivor entity) {
        return switch (entity.getVariant()) {
            case MALE -> TEXTURE;
            case FEMALE -> TEXTURE_FEMALE;
            case EASTER_EGG -> TEXTURE_WILY;
        };
    }
}
//?} else {

/*public class SurvivorRenderer extends HumanoidMobRenderer<Survivor, SurvivorRenderState, HumanoidModel<SurvivorRenderState>> {
    public static final net.minecraft.resources.ResourceLocation TEXTURE = MoZombiesWave.identifier("textures/entity/survivor_male.png");
    public static final net.minecraft.resources.ResourceLocation TEXTURE_FEMALE = MoZombiesWave.identifier("textures/entity/survivor_female.png");
    public static final net.minecraft.resources.ResourceLocation TEXTURE_WILY = MoZombiesWave.identifier("textures/entity/survivor_wily.png");

    public static final ModelLayerLocation SURVIVOR_BABY = new ModelLayerLocation(MoZombiesWave.identifier("survivor_baby"), "main");;
    public static final ModelLayerLocation SURVIVOR_SLIM_BABY = new ModelLayerLocation(MoZombiesWave.identifier("survivor_slim_baby"), "main");
    //? if >=1.21.10 {
    /^public static final ArmorModelSet<ModelLayerLocation> SURVIVOR_BABY_ARMOR = MoZombiesWaveClient.createArmorModelSet(MoZombiesWave.identifier("survivor_baby_armor"));
    public static final ArmorModelSet<ModelLayerLocation> SURVIVOR_SLIM_BABY_ARMOR = MoZombiesWaveClient.createArmorModelSet(MoZombiesWave.identifier("survivor_slim_baby_armor"));
    ^///?}

    private final HumanoidModel<SurvivorRenderState> slimModel;
    private final HumanoidModel<SurvivorRenderState> originalModel;
    private final HumanoidModel<SurvivorRenderState> babySlimModel;
    private final HumanoidModel<SurvivorRenderState> babyOriginalModel;

    public SurvivorRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER)), 0.5f);
        this.originalModel = model;
        this.slimModel = new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER_SLIM));
        this.babySlimModel = new HumanoidModel<>(ctx.bakeLayer(SURVIVOR_SLIM_BABY));
        this.babyOriginalModel = new HumanoidModel<>(ctx.bakeLayer(SURVIVOR_BABY));
        //? if <1.21.10 {
        var layer = new HumanoidArmorLayer<>(this, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE_BABY_INNER_ARMOR)), new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE_BABY_OUTER_ARMOR)), ctx.getEquipmentRenderer());
        var slimLayer = new HumanoidArmorLayer<>(this, new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER_SLIM_INNER_ARMOR)), new HumanoidModel<>(ctx.bakeLayer(ModelLayers.PLAYER_SLIM_OUTER_ARMOR)), new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE_BABY_INNER_ARMOR)), new HumanoidModel<>(ctx.bakeLayer(ModelLayers.ZOMBIE_BABY_OUTER_ARMOR)), ctx.getEquipmentRenderer());
        this.addLayer(new RenderLayer<>(this) {
            @Override
            public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int i, SurvivorRenderState entityRenderState, float f, float g) {
                (entityRenderState.variant.isSlim() ? slimLayer : layer).render(poseStack, multiBufferSource, i, entityRenderState, f, g);
            }
        });
        //?} else {
        /^var layer = new HumanoidArmorLayer<>(this, ModelLayers.PLAYER_ARMOR.map((location) -> new HumanoidModel<>(ctx.bakeLayer(location))), SURVIVOR_BABY_ARMOR.map((location) -> new HumanoidModel<>(ctx.bakeLayer(location))), ctx.getEquipmentRenderer());
        var slimLayer = new HumanoidArmorLayer<>(this, ModelLayers.PLAYER_SLIM_ARMOR.map((location) -> new HumanoidModel<>(ctx.bakeLayer(location))), SURVIVOR_SLIM_BABY_ARMOR.map((location) -> new HumanoidModel<>(ctx.bakeLayer(location))), ctx.getEquipmentRenderer());
        this.addLayer(new RenderLayer<>(this) {
            @Override
            public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int i, SurvivorRenderState entityRenderState, float f, float g) {
                (entityRenderState.variant.isSlim() ? slimLayer : layer).submit(poseStack, submitNodeCollector, i, entityRenderState, f, g);
            }
        });
        ^///?}
        //? if >=26.1 {
        /^//I really hate doing workarounds like this, but baby textures for survivor mobs don't seem right for me
        ((MutableHumanoidArmorLayer)layer).setLayerTypeOverride(MutableHumanoidArmorLayer.ADULT_TO_BABY_ARMOR_LAYER);
        ((MutableHumanoidArmorLayer)slimLayer).setLayerTypeOverride(MutableHumanoidArmorLayer.ADULT_TO_BABY_ARMOR_LAYER);
        this.layers.replaceAll(renderLayer -> {
            if (renderLayer instanceof ItemInHandLayer<SurvivorRenderState, HumanoidModel<SurvivorRenderState>>) {
                return new RenderLayer<>(this) {
                    @Override
                    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, SurvivorRenderState state, float yRot, float xRot) {
                        boolean oldBabyState = state.isBaby;
                        state.isBaby = false;
                        renderLayer.submit(poseStack, submitNodeCollector, lightCoords, state, yRot, xRot);
                        state.isBaby = oldBabyState;
                    }
                };
            }
            return renderLayer;
        });
        ^///?}
    }
    //? if <1.21.10 {
    public void render(SurvivorRenderState livingEntityRenderState, PoseStack poseStack, MultiBufferSource multiBufferSource, int i) {
        updateSurvivorModel(livingEntityRenderState);

        super.render(livingEntityRenderState, poseStack, multiBufferSource, i);
    }
    //?} else {
    /^@Override
    public void submit(SurvivorRenderState livingEntityRenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        updateSurvivorModel(livingEntityRenderState);

        super.submit(livingEntityRenderState, poseStack, submitNodeCollector, cameraRenderState);
    }
    ^///?}

    protected void updateSurvivorModel(SurvivorRenderState survivorRenderState) {
        AgeableMobRendererAccessor accessor = (AgeableMobRendererAccessor) this;

        if (survivorRenderState.isBaby)
            accessor.setBabyModel(survivorRenderState.variant.isSlim() ? babySlimModel : babyOriginalModel);
        else
            accessor.setAdultModel(survivorRenderState.variant.isSlim() ? slimModel : originalModel);
    }

    @Override
    public SurvivorRenderState createRenderState() {
        return new SurvivorRenderState();
    }

    @Override
    public void extractRenderState(Survivor mob, SurvivorRenderState humanoidRenderState, float f) {
        super.extractRenderState(mob, humanoidRenderState, f);
        humanoidRenderState.variant = mob.getVariant();
    }

    @Override
    protected void scale(SurvivorRenderState survivorRenderState, PoseStack poseStack) {
        final float scale = 0.9375f;
        poseStack.scale(scale, scale, scale);
    }

    @Override
    public net.minecraft.resources.ResourceLocation getTextureLocation(SurvivorRenderState livingEntityRenderState) {
        return switch (livingEntityRenderState.variant) {
            case MALE -> TEXTURE;
            case FEMALE -> TEXTURE_FEMALE;
            case EASTER_EGG -> TEXTURE_WILY;
        };
    }
}
*///?}

