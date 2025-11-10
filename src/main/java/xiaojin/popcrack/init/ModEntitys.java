package xiaojin.popcrack.init;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.DeferredRegister;
import xiaojin.popcrack.core.PopCrack;
import xiaojin.popcrack.init.util.EntityRegisterUtil;

public final class ModEntitys extends EntityRegisterUtil {
	public static final DeferredRegister<EntityType<?>> REGISTRY = PopCrack.modRegister(BuiltInRegistries.ENTITY_TYPE);
}
