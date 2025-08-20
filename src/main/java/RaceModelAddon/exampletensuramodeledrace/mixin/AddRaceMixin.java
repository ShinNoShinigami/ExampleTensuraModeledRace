package RaceModelAddon.exampletensuramodeledrace.mixin;

import RaceModelAddon.exampletensuramodeledrace.models.ExampleModel;
import RaceModelAddon.exampletensuramodeledrace.models.LizardmenModel;
import com.shin.shinstensuraracemodeladdon.renderer.TensuraRacesRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(TensuraRacesRenderer.class)
public abstract class AddRaceMixin<T extends LivingEntity, M extends EntityModel<T>> {

    @Shadow(remap = false)
    @Final
    @Mutable
    private List<HierarchicalModel<T>> models;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void onInit(RenderLayerParent parent, CallbackInfo ci) {
        List<HierarchicalModel<T>> newModels = new ArrayList<>(this.models);

        EntityModelSet modelSet = Minecraft.getInstance().getEntityModels();
        newModels.add(new ExampleModel<>(modelSet.bakeLayer(ExampleModel.LAYER_LOCATION)));
        newModels.add(new LizardmenModel<>(modelSet.bakeLayer(LizardmenModel.LAYER_LOCATION)));

        this.models = List.copyOf(newModels);
    }
}