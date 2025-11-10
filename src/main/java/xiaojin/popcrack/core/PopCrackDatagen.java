package xiaojin.popcrack.core;

import com.mojang.text2speech.Narrator;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.jetbrains.annotations.NotNull;
import xiaojin.popcrack.datagen.DatapackBuiltinEntriesDatagen;
import xiaojin.popcrack.datagen.I18ZhCnDatagen;
import xiaojin.popcrack.datagen.ItemModelDatagen;
import xiaojin.popcrack.datagen.ParticleDatagen;
import xiaojin.popcrack.datagen.loot.LootTableProviderDatagen;
import xiaojin.popcrack.datagen.tag.BlockTagDatagen;
import xiaojin.popcrack.datagen.tag.EntityTagDatagen;
import xiaojin.popcrack.datagen.tag.ItemTagDatagen;

/**
 * 数据生成主类
 */
@EventBusSubscriber
@SuppressWarnings("all")
public final class PopCrackDatagen {
	@SubscribeEvent
	public static void gatherData(GatherDataEvent event) {
		final var generator = event.getGenerator();
		final var output = generator.getPackOutput();
		final var exFileHelper = event.getExistingFileHelper();
		final var lookupProvider = event.getLookupProvider();

		// 服务端数据生成
		buildServer(event, generator, new DatapackBuiltinEntriesDatagen(output, lookupProvider));
		buildServer(event, generator, new LootTableProviderDatagen(output, lookupProvider));

		// 客户端数据生成
		BlockTagDatagen pmBlockTags = buildServer(event, generator, new BlockTagDatagen(output,
				lookupProvider, exFileHelper));
		buildServer(event, generator, new ItemTagDatagen(output, lookupProvider,
				pmBlockTags.contentsGetter(), exFileHelper));
		buildServer(event, generator, new EntityTagDatagen(output, lookupProvider, exFileHelper));
		buildClient(event, generator, new I18ZhCnDatagen(output));
		buildClient(event, generator, new ItemModelDatagen(output, exFileHelper));
		buildClient(event, generator, new ParticleDatagen(output, exFileHelper));

		Narrator.LOGGER.info("Gather data finish");
	}

	private static <T extends DataProvider> @NotNull T buildClient(GatherDataEvent event,
	                                                               DataGenerator generator,
	                                                               T provider) {
		return generator.addProvider(event.includeClient(), provider);
	}

	private static <T extends DataProvider> @NotNull T buildServer(GatherDataEvent event,
	                                                               DataGenerator generator,
	                                                               T provider) {
		return generator.addProvider(event.includeServer(), provider);
	}
}
