package RaceModelAddon.exampletensuramodeledrace.events;

import RaceModelAddon.exampletensuramodeledrace.models.ExampleModel;
import RaceModelAddon.exampletensuramodeledrace.models.LizardmenModel;
import com.github.manasmods.tensura.registry.entity.TensuraEntityTypes;
import com.shin.shinstensuraracemodeladdon.TensuraModelsRegistry;
import com.shin.shinstensuraracemodeladdon.renderer.TensuraRacesRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
public class LayerEvents {
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ExampleModel.LAYER_LOCATION, ExampleModel::createBodyLayer);
        event.registerLayerDefinition(LizardmenModel.LAYER_LOCATION, LizardmenModel::createBodyLayer);
    }
    @SubscribeEvent
    public static void construct(EntityRenderersEvent.AddLayers event) {

        EntityModelSet modelSet = Minecraft.getInstance().getEntityModels();
        TensuraModelsRegistry.register(new LizardmenModel<>(modelSet.bakeLayer(LizardmenModel.LAYER_LOCATION)));
        TensuraModelsRegistry.register(new ExampleModel<>(modelSet.bakeLayer(ExampleModel.LAYER_LOCATION)));
    }
}
