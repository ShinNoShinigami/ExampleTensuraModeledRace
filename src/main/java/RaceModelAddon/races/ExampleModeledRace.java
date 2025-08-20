package RaceModelAddon.races;

import RaceModelAddon.exampletensuramodeledrace.models.ExampleModel;
import com.github.manasmods.tensura.race.Race;
import com.github.manasmods.tensura.util.JumpPowerHelper;
import com.mojang.datafixers.util.Pair;
import com.mojang.math.Vector3d;
import com.shin.shinstensuraracemodeladdon.IModeledRaces;
import com.shin.shinstensuraracemodeladdon.Shinstensuraracemodeladdon;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class ExampleModeledRace extends Race implements IModeledRaces {
    public ExampleModeledRace() {
        super(Difficulty.INTERMEDIATE);
    }

    public ExampleModeledRace(Difficulty difficulty) {
        super(difficulty);
    }

    public double getBaseHealth() {
        return 20.0;
    }

    public float getPlayerSize() {
        return 2.0F;
    }

    public double getBaseAttackDamage() {
        return 1.0;
    }

    public double getBaseAttackSpeed() {
        return 4.1;
    }

    public double getKnockbackResistance() {
        return 0.0;
    }

    public double getJumpHeight() {
        return JumpPowerHelper.defaultPlayer();
    }

    public double getMovementSpeed() {
        return 0.12;
    }

    public double getSprintSpeed() {
        return 0.156;
    }

    public @NotNull Pair<Double, Double> getBaseAuraRange() {
        return Pair.of(600.0, 800.0);
    }

    public @NotNull Pair<Double, Double> getBaseMagiculeRange() {
        return Pair.of(300.0, 600.0);
    }

    @Override
    public float ShadowSize() {
        return 2.65f;
    }

    @Override
    public float eyeHeight() {
        return 1.2f;
    }

    @Override
    public float StepHeight() {
        return 0;
    }

    @Override
    public float ReachDistance() {
        return 5.5f;
    }

    @Override
    public Vector3d getPosition() {
        return new Vector3d(0.0F, 0.0F, 0.0F);
    }

    @Override
    public Vector3d getScale() {
        return new Vector3d(1.0F, 1.0F, 1.0F);
    }

    @Override
    public float getHitboxWidthModifier() {
        return 1.0f;
    }

    @Override
    public float getHitboxHeightModifier() {
        return 1.0f;
    }

    @Override
    public Class<?> getModel() {
        return ExampleModel.class;
    }

    @Override
    public ResourceLocation getTexture() {
        return ResourceLocation.fromNamespaceAndPath(Shinstensuraracemodeladdon.MODID, "textures/example.png");
    }

    @Override
    public ResourceLocation serverTexture() {
        return ResourceLocation.fromNamespaceAndPath(Shinstensuraracemodeladdon.MODID, "textures/example.png");
    }

    @Override
    public ResourceLocation eyeTexture() {
        //return ResourceLocation.fromNamespaceAndPath(Shinstensuraracemodeladdon.MODID, "textures/example.png");
        return null;
    }
}
