package net.mcreator.modilx.client.particle;

import net.minecraft.util.RandomSource;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.multiplayer.ClientLevel;

public class Killstreak250killsParticle extends SingleQuadParticle {
	public static Killstreak250killsParticleProvider provider(SpriteSet spriteSet) {
		return new Killstreak250killsParticleProvider(spriteSet);
	}

	public static class Killstreak250killsParticleProvider implements ParticleProvider<SimpleParticleType> {
		private final SpriteSet spriteSet;

		public Killstreak250killsParticleProvider(SpriteSet spriteSet) {
			this.spriteSet = spriteSet;
		}

		public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, RandomSource random) {
			return new Killstreak250killsParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, this.spriteSet);
		}
	}

	private final SpriteSet spriteSet;

	protected Killstreak250killsParticle(ClientLevel world, double x, double y, double z, double vx, double vy, double vz, SpriteSet spriteSet) {
		super(world, x, y, z, spriteSet.first());
		this.spriteSet = spriteSet;
		this.setSize(4f, 1f);
		this.quadSize *= 2.2f;
		this.lifetime = (int) Math.max(1, 80 + (this.random.nextInt(80) - 40));
		this.gravity = 0f;
		this.hasPhysics = true;
		this.xd = vx * 0.4;
		this.yd = vy * 0.4;
		this.zd = vz * 0.4;
		this.setSprite(spriteSet.get(this.random));
	}

	@Override
	public SingleQuadParticle.Layer getLayer() {
		return SingleQuadParticle.Layer.OPAQUE;
	}

	@Override
	public void tick() {
		super.tick();
	}
}