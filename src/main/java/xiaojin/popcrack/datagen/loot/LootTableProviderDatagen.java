package xiaojin.popcrack.datagen.loot;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class LootTableProviderDatagen extends LootTableProvider {
	public LootTableProviderDatagen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, Collections.emptySet(), new ArrayList<>(), registries);
		addLoot(getTables());
	}

	public void addLoot(List<SubProviderEntry> tables) {
	}
}
