package RaceModelAddon.exampletensuramodeledrace.mixin;

import RaceModelAddon.exampletensuramodeledrace.ExampleTensuraModeledRace;
import RaceModelAddon.exampletensuramodeledrace.models.LizardmenModel;
import com.github.manasmods.tensura.race.lizardman.LizardmanRace;
import com.mojang.math.Vector3d;
import com.shin.shinstensuraracemodeladdon.IModeledRaces;
import com.shin.shinstensuraracemodeladdon.Shinstensuraracemodeladdon;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(LizardmanRace.class)
public class LizardmenMixin implements IModeledRaces {
    @Override
    public float ShadowSize() {
        return 1;
    }

    @Override
    public float eyeHeight() {
        return 1;
    }

    @Override
    public float StepHeight() {
        return 0;
    }

    @Override
    public float ReachDistance() {
        return 0;
    }

    @Override
    public ResourceLocation getTexture() {
        return ResourceLocation.fromNamespaceAndPath(ExampleTensuraModeledRace.MODID, "textures/lizardman_blue.png");
    }

    @Override
    public ResourceLocation serverTexture() {
        return ResourceLocation.fromNamespaceAndPath(ExampleTensuraModeledRace.MODID, "textures/lizardman_blue.png");
    }

    @Override
    public ResourceLocation eyeTexture() {
        return null;
    }

    @Override
    public Class<?> getModel() {
        return LizardmenModel.class;
    }

    @Override
    public Vector3d getPosition() {
        return new Vector3d(0.0, 0.0, 0.0);
    }

    @Override
    public Vector3d getScale() {
        return new Vector3d(1.0, 1.0, 1.0);
    }

    @Override
    public float getHitboxWidthModifier() {
        return 1;
    }

    @Override
    public float getHitboxHeightModifier() {
        return 1;
    }
}
