package xiaojin.popcrack.datagen.tag;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import xiaojin.popcrack.core.PopCrack;
import xiaojin.popcrack.init.ModTags;

import java.util.concurrent.CompletableFuture;

public class BlockTagDatagen extends BlockTagsProvider {

	public BlockTagDatagen(PackOutput output,
	                       CompletableFuture<HolderLookup.Provider> lookupProvider,
	                       ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, PopCrack.ID, existingFileHelper);
	}

	@Override
	protected void addTags(HolderLookup.Provider capability) {
		tag(ModTags.Blocks.FIRECRACKER);
	}
}
