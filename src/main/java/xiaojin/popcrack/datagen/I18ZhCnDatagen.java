package xiaojin.popcrack.datagen;

import net.minecraft.client.KeyMapping;
import net.minecraft.data.PackOutput;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.neoforged.neoforge.common.data.LanguageProvider;
import xiaojin.popcrack.core.PopCrack;

public class I18ZhCnDatagen extends LanguageProvider {
	public I18ZhCnDatagen(PackOutput output) {
		super(output, PopCrack.ID, "zh_cn");
	}

	public static String translationKey(String string) {
		return PopCrack.ID + ".configgui." + string;
	}

	public static String commentKey(String string) {
		return PopCrack.ID + ".configgui." + string + ".tooltip";
	}

	@Override
	protected void addTranslations() {
	}

	private void add(Attribute attribute, String value) {
		add(attribute.getDescriptionId(), value);
	}

	private void add(KeyMapping keyMapping, String value) {
		add(keyMapping.getName(), value);
	}
}
