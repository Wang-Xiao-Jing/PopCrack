package xiaojin.popcrack.core;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import xiaojin.popcrack.init.*;

@Mod(PopCrack.ID)
public final class PopCrack {
	public static final String ID = "popcrack";
	public static final Logger LOGGER = LogManager.getLogger(ID);

	public PopCrack(IEventBus modEventBus, ModContainer modContainer) {
		ModAttributes.REGISTRY.register(modEventBus);
		ModAttachmentTypes.REGISTRY.register(modEventBus);
		ModDataComponentTypes.REGISTRY.register(modEventBus);
		ModItems.REGISTRY.register(modEventBus);
		ModBlocks.REGISTRY.register(modEventBus);

		ModCreativeModeTabs.REGISTRY.register(modEventBus);
	}

	public static ResourceLocation modRL(final String name) {
		return ResourceLocation.fromNamespaceAndPath(ID, name);
	}

	public static String modRLText(final String name) {
		return ID + ":" + name;
	}

	public static <T> @NotNull DeferredRegister<T> modRegister(Registry<T> registry) {
		return DeferredRegister.create(registry, ID);
	}
}
