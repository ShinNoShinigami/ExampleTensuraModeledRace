package RaceModelAddon.exampletensuramodeledrace;

import RaceModelAddon.races.ExampleModeledRace;
import com.github.manasmods.tensura.registry.race.TensuraRaces;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegisterEvent;

@Mod.EventBusSubscriber(
        modid = ExampleTensuraModeledRace.MODID,
        bus = Mod.EventBusSubscriber.Bus.MOD
)
public class RaceRegistry {
    public static final ResourceLocation ExampleRace = ResourceLocation.fromNamespaceAndPath(ExampleTensuraModeledRace.MODID, "example_race");


    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(((IForgeRegistry) TensuraRaces.RACE_REGISTRY.get()).getRegistryKey(), (helper) -> {
            helper.register("example_race", new ExampleModeledRace());
        });
    }
}