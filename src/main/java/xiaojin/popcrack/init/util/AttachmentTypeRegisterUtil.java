package xiaojin.popcrack.init.util;

import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import xiaojin.popcrack.init.ModAttachmentTypes;

import java.util.function.Supplier;

public abstract class AttachmentTypeRegisterUtil {

	protected static <T> DeferredHolder<AttachmentType<?>, AttachmentType<T>> register
			(String name, AttachmentType.Builder<T> factory) {
		return register(name, factory::build);
	}

	private static <T> DeferredHolder<AttachmentType<?>, AttachmentType<T>> register
			(String name, Supplier<AttachmentType<T>> factory) {
		return ModAttachmentTypes.REGISTRY.register(name, factory);
	}
}
