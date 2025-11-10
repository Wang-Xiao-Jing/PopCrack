package xiaojin.popcrack.common.data_component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import xiaojin.popcrack.init.ModDataComponentTypes;

/**
 * @param residueLead   剩余引线
 * @param maxLeadLength 最大引线长度
 * @param ignite        是否引燃
 * @param radius        爆炸范围
 */
public record Firecracker(int residueLead, int maxLeadLength, boolean ignite, float radius) {
	public static final Firecracker DEFAULT = new Firecracker(5 * 20, 5 * 20, false, 2);

	public static final StreamCodec<ByteBuf, Firecracker> STREAM = StreamCodec.composite(
			ByteBufCodecs.VAR_INT, Firecracker::residueLead,
			ByteBufCodecs.VAR_INT, Firecracker::maxLeadLength,
			ByteBufCodecs.BOOL, Firecracker::ignite,
			ByteBufCodecs.FLOAT, Firecracker::radius,
			Firecracker::new);

	public static final Codec<Firecracker> CODEC = RecordCodecBuilder.create(instance ->
			instance.group(
							Codec.INT.fieldOf("residueLead").forGetter(Firecracker::residueLead),
							Codec.INT.fieldOf("maxLeadLength").forGetter(Firecracker::maxLeadLength),
							Codec.BOOL.fieldOf("ignite").forGetter(Firecracker::ignite),
							Codec.FLOAT.fieldOf("radius").forGetter(Firecracker::radius))
					.apply(instance, Firecracker::new));

	/**
	 * @param residueLead   剩余引线
	 * @param maxLeadLength 最大引线长度
	 * @param ignite        是否引燃
	 * @param radius        爆炸范围
	 */
	public Firecracker(int residueLead, int maxLeadLength, boolean ignite, float radius) {
		this.maxLeadLength = maxLeadLength;
		this.residueLead = Math.clamp(residueLead, 0, this.maxLeadLength);
		this.ignite = ignite;
		this.radius = radius;
	}

	public Firecracker(int maxLeadLength, float radius) {
		this(maxLeadLength, maxLeadLength, radius);
	}

	public Firecracker(int residueLead, int maxLeadLength, float radius) {
		this(residueLead, maxLeadLength, false, radius);
	}

	public void setResidueLead(ItemStack stack, int residueLead) {
		set(stack, residueLead, this.maxLeadLength, this.ignite, this.radius);
	}

	public void setMaxLead(ItemStack stack, int maxLead) {
		set(stack, this.residueLead, maxLead, this.ignite, this.radius);
	}

	public void setIgnite(ItemStack stack, boolean ignite) {
		set(stack, this.residueLead, this.maxLeadLength, ignite, this.radius);
	}

	public void setRadius(ItemStack stack, float radius) {
		set(stack, this.residueLead, this.maxLeadLength, this.ignite, radius);
	}

	public void set(ItemStack stack, int residueLead, int maxLeadLength, boolean ignite, float radius) {
		stack.set(ModDataComponentTypes.FIRECRACKER, new Firecracker(residueLead, maxLeadLength, ignite, radius));
	}


	@Override
	public String toString() {
		return "Firecracker[" +
				"residueLead=" + residueLead + ", " +
				"maxLeadLength=" + maxLeadLength + ", " +
				"ignite=" + ignite + ", " +
				"radius=" + radius + ']';
	}

}
