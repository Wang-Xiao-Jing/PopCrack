package xiaojin.popcrack.init;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.neoforged.neoforge.registries.DeferredRegister;
import xiaojin.popcrack.core.PopCrack;
import xiaojin.popcrack.init.util.AttributeRegisterUtil;

public final class ModAttributes extends AttributeRegisterUtil {
	public static final DeferredRegister<Attribute> REGISTRY = PopCrack.modRegister(BuiltInRegistries.ATTRIBUTE);

}
