package xiaojin.popcrack.init;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xiaojin.popcrack.common.data_component.Firecracker;
import xiaojin.popcrack.core.PopCrack;
import xiaojin.popcrack.init.util.DataComponentTypeRegisterUtil;

public final class ModDataComponentTypes extends DataComponentTypeRegisterUtil {
	public static final DeferredRegister<DataComponentType<?>> REGISTRY = PopCrack.modRegister(BuiltInRegistries.DATA_COMPONENT_TYPE);

	public static final DeferredHolder<DataComponentType<?>, DataComponentType<Firecracker>> FIRECRACKER = register("firecracker", Firecracker.CODEC, Firecracker.STREAM);
}
