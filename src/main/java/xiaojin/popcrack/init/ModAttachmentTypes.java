package xiaojin.popcrack.init;

import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import xiaojin.popcrack.core.PopCrack;
import xiaojin.popcrack.init.util.AttachmentTypeRegisterUtil;

public final class ModAttachmentTypes extends AttachmentTypeRegisterUtil {
	public static final DeferredRegister<AttachmentType<?>> REGISTRY = PopCrack.modRegister(NeoForgeRegistries.ATTACHMENT_TYPES);

}
