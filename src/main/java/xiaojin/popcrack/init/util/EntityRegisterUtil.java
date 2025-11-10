package xiaojin.popcrack.init.util;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import xiaojin.popcrack.core.PopCrack;
import xiaojin.popcrack.init.ModEntitys;

import java.util.function.Supplier;

public abstract class EntityRegisterUtil {

	protected static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register
			(String name, EntityType.Builder<T> builder) {
		return register(name, () -> builder.build(PopCrack.modRLText(name)));
	}

	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register
			(String name, Supplier<EntityType<T>> entityType) {
		return ModEntitys.REGISTRY.register(name, entityType);
	}
}
