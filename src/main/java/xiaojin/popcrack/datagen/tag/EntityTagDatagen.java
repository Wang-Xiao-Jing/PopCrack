package xiaojin.popcrack.datagen.tag;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import xiaojin.popcrack.core.PopCrack;
import xiaojin.popcrack.init.ModTags;

import java.util.concurrent.CompletableFuture;

public class EntityTagDatagen extends EntityTypeTagsProvider {

	public EntityTagDatagen(PackOutput output,
	                        CompletableFuture<HolderLookup.Provider> lookupProvider,
	                        ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, PopCrack.ID, existingFileHelper);
	}

	@Override
	protected void addTags(HolderLookup.Provider capability) {
		tag(ModTags.Entitys.FIRECRACKER);
	}
}
