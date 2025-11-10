package xiaojin.popcrack.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import xiaojin.popcrack.core.PopCrack;

public final class ModTags {
	public static final class Items {
		public static final TagKey<Item> IGNITION = createTag("ignition_firecracker");
		public static final TagKey<Item> FIRECRACKER = createTag("firecracker");

		private static TagKey<Item> createTag(String name) {
			return ItemTags.create(PopCrack.modRL(name));
		}

		private static TagKey<Item> createGeneralTag(String name) {
			return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", name));
		}
	}

	public static final class Blocks {
		public static final TagKey<Block> FIRECRACKER = createGeneralTag("firecracker");

		private static TagKey<Block> createTag(String name) {
			return BlockTags.create(PopCrack.modRL(name));
		}

		private static TagKey<Block> createGeneralTag(String name) {
			return BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", name));
		}
	}

	public static final class Entitys {
		public static final TagKey<EntityType<?>> FIRECRACKER = createTag("firecracker");

		private static TagKey<EntityType<?>> createTag(String name) {
			return TagKey.create(Registries.ENTITY_TYPE, PopCrack.modRL(name));
		}

		private static TagKey<EntityType<?>> createGeneralTag(String name) {
			return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("c", name));
		}
	}
}
