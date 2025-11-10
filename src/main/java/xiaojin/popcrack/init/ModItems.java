package xiaojin.popcrack.init;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import xiaojin.popcrack.common.item.FirecrackerItem;
import xiaojin.popcrack.core.PopCrack;
import xiaojin.popcrack.init.util.ItemRegisterUtil;

public final class ModItems extends ItemRegisterUtil {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(PopCrack.ID);

	public static final DeferredItem<FirecrackerItem> BAMBOO_FIRECRACKER = register(
			"bamboo_firecracker",
			FirecrackerItem::new, new Item.Properties().stacksTo(1));
	public static final DeferredItem<FirecrackerItem> FIRECRACKER = register(
			"firecracker",
			FirecrackerItem::new, new Item.Properties().stacksTo(1));
}
