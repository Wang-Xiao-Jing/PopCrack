package xiaojin.popcrack.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import xiaojin.popcrack.core.PopCrack;

public class ItemModelDatagen extends ItemModelProvider {
	public ItemModelDatagen(PackOutput output, ExistingFileHelper existingFileHelper) {
		super(output, PopCrack.ID, existingFileHelper);
	}

	@Override
	protected void registerModels() {
	}
}
