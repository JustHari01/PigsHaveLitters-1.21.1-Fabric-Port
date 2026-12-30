package pepjebs.pigs_have_litters.mixin;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.PigEntity;
import pepjebs.pigs_have_litters.LitterSizes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import pepjebs.pigs_have_litters.PigsHaveLittersMod;



@Mixin(PigEntity.class)
public abstract class PigsHaveLittersMixin extends AnimalEntity {

    @Override
    public void breed(ServerWorld world, AnimalEntity other) {
        super.breed(world, other);
        int total = LitterSizes.pick(PigsHaveLittersMod.chances(), world.random.nextInt(100));
        for (int i = 1; i < total; i++) {
            PassiveEntity passiveEntity = this.createChild(world, other);
            if (passiveEntity == null) return;
            passiveEntity.setBaby(true);
            passiveEntity.refreshPositionAndAngles(this.getX(), this.getY(), this.getZ(), 0.0F, 0.0F);
            world.spawnEntityAndPassengers(passiveEntity);
        }
    }

    @Shadow @Nullable @Override
    public PigEntity createChild(ServerWorld world, PassiveEntity entity) { return null; }

    protected PigsHaveLittersMixin(EntityType<? extends AnimalEntity> entityType, World world) {
        super(entityType, world);
    }

}
