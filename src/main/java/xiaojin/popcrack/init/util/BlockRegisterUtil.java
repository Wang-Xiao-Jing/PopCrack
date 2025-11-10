package xiaojin.popcrack.init.util;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.jetbrains.annotations.NotNull;
import xiaojin.popcrack.init.ModBlocks;

import java.util.function.Function;


public abstract class BlockRegisterUtil {

	@NotNull
	protected static DeferredBlock<Block> register
			(String name, Block.Properties properties) {
		return register(name, Block::new, properties);
	}

	@NotNull
	protected static <B extends Block> DeferredBlock<B> register
			(String name, Function<BlockBehaviour.Properties, ? extends B> block, BlockBehaviour.Properties properties) {
		return ModBlocks.REGISTRY.registerBlock(name, block, properties);
	}
}
