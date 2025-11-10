package xiaojin.popcrack.core;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = PopCrack.ID, value = Dist.CLIENT)
public final class PopCrackClient {
	@SubscribeEvent
	public static void onClientSetup(FMLClientSetupEvent event) {
	}
}