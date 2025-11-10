package xiaojin.popcrack.common.item;

import net.minecraft.client.particle.Particle;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.NeoForgeMod;
import xiaojin.popcrack.api.firecracker.ExplosionEffect;
import xiaojin.popcrack.common.block.FirecrackerBlock;
import xiaojin.popcrack.common.data_component.Firecracker;
import xiaojin.popcrack.init.ModDataComponentTypes;
import xiaojin.popcrack.init.ModTags;

public class FirecrackerItem extends BlockItem {
	public final ExplosionEffect defaultExplosionEffect;
	public final Particle explosiveParticles;

	public FirecrackerItem(final FirecrackerBlock block, final Properties properties, final ExplosionEffect defaultExplosionEffect, final Builder builder) {
		super(block, properties.component(ModDataComponentTypes.FIRECRACKER,
				new Firecracker(builder.residueLead, builder.maxLeadLength, builder.ignite, builder.radius)));
		this.defaultExplosionEffect = defaultExplosionEffect;
		this.explosiveParticles = builder.explosiveParticles;
	}

	@Override
	public FirecrackerBlock getBlock() {
		return (FirecrackerBlock) super.getBlock();
	}

	@Override
	public InteractionResult useOn(final UseOnContext context) {
		var player = context.getPlayer();
		if (player == null || player.isShiftKeyDown()) {
			return super.useOn(context);
		}
		return InteractionResult.sidedSuccess(player.level().isClientSide());
	}

	@Override
	public InteractionResultHolder<ItemStack> use(final Level level, final Player player, final InteractionHand usedHand) {
		ItemStack itemStack = player.getItemInHand(usedHand);
		if (itemStack.isEmpty() || !itemStack.is(ModTags.Items.IGNITION)) {
			return super.use(level, player, usedHand);
		}

		ItemStack itemStack1;
		for (final InteractionHand used : InteractionHand.values()) {
			if (used == usedHand) {
				continue;
			}
			itemStack1 = player.getItemInHand(used);
			if (itemStack1.isEmpty() || !itemStack.is(ModTags.Items.IGNITION)) {

				return super.use(level, player, usedHand);
			}
		}


//		player.startUsingItem(context.getHand());
		return super.use(level, player, usedHand);
	}

	@Override
	public void inventoryTick(final ItemStack stack, final Level level, final Entity entity, final int slotId, final boolean isSelected) {
		var firecracker = stack.get(ModDataComponentTypes.FIRECRACKER);
		if (!entity.isInFluidType() || firecracker == null) {
			return;
		}
		if (firecracker.ignite() && entity.isInFluidType(NeoForgeMod.WATER_TYPE.value())) {
			firecracker.setIgnite(stack, false);
		} else if (!firecracker.ignite() && entity.isInFluidType(NeoForgeMod.LAVA_TYPE.value())) {
			firecracker.setIgnite(stack, true);
		}
		if (!firecracker.ignite() || firecracker.residueLead() <= 0) {
			return;
		}
		firecracker.setResidueLead(stack, firecracker.residueLead() - 1);
	}

	@Override
	public void onUseTick(final Level level, final LivingEntity livingEntity, final ItemStack stack, final int remainingUseDuration) {
		super.onUseTick(level, livingEntity, stack, remainingUseDuration);
	}

	public static class Builder {
		/**
		 * 剩余引线
		 */
		protected int residueLead = 5 * 20;
		/**
		 * 最大引线长度
		 */
		protected int maxLeadLength = 5 * 20;
		/**
		 * 是否引燃
		 */
		protected boolean ignite = false;
		/**
		 * 爆炸范围
		 */
		protected float radius = 2;
		/**
		 * 爆炸粒子
		 */
		protected Particle explosiveParticles = null;

		public Builder residue(final int residue) {
			this.residueLead = residue;
			this.maxLeadLength = residue;
			return this;
		}

		public Builder residueLead(final int residueLead) {
			this.residueLead = residueLead;
			return this;
		}

		public Builder maxLeadLength(final int maxLeadLength) {
			this.maxLeadLength = maxLeadLength;
			return this;
		}

		public Builder ignite(final boolean ignite) {
			this.ignite = ignite;
			return this;
		}

		public Builder radius(final float radius) {
			this.radius = radius;
			return this;
		}

		public Builder particle(final Particle particle) {
			this.explosiveParticles = particle;
			return this;
		}

		public FirecrackerItem build(final FirecrackerBlock block, final Properties properties, final ExplosionEffect defaultExplosionEffect) {
			return new FirecrackerItem(block, properties, defaultExplosionEffect, this);
		}
	}
}
