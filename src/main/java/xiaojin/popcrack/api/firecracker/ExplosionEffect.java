package xiaojin.popcrack.api.firecracker;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

@FunctionalInterface
public interface ExplosionEffect {
	void trigger(Level level, Vec3 pos, Entity source);

	/**
	 * 默认的爆炸效果
	 *
	 * @param radius 半径
	 */
	static ExplosionEffect defaultExplosion(float radius) {
		return (level, pos, source) ->
				level.explode(source, pos.x, pos.y, pos.z, radius, false, Level.ExplosionInteraction.MOB);
	}
}
