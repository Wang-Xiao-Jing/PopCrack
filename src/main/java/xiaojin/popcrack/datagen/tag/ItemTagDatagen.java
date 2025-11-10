package xiaojin.popcrack.datagen.tag;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import xiaojin.popcrack.core.PopCrack;
import xiaojin.popcrack.init.ModTags;

import java.util.concurrent.CompletableFuture;

public class ItemTagDatagen extends ItemTagsProvider {

	public ItemTagDatagen(PackOutput output,
	                      CompletableFuture<HolderLookup.Provider> lookupProvider,
	                      CompletableFuture<TagLookup<Block>> blockTags,
	                      ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, blockTags, PopCrack.ID, existingFileHelper);
	}

	@Override
	protected void addTags(HolderLookup.Provider capability) {
		tag(ModTags.Items.IGNITION).add(
				Items.TORCH,
				Items.SOUL_TORCH,
				Items.FLINT);
		tag(ModTags.Items.FIRECRACKER);
		copy(ModTags.Blocks.FIRECRACKER, ModTags.Items.FIRECRACKER);
	}
}
