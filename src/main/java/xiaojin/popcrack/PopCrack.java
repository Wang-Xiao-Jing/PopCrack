package xiaojin.popcrack;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

@Mod(PopCrack.ID)
public class PopCrack {
	public static final String ID = "popcrack";
	public static final Logger LOGGER = LogManager.getLogger(ID);

	public PopCrack(IEventBus modEventBus, ModContainer modContainer) {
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
