package dev.hephaestus.atmosfera.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.hephaestus.atmosfera.util.duck.Identifiable;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.client.sounds.SoundManager$Preparations")
public abstract class SoundManagerMixin {
    @ModifyExpressionValue(method = "handleRegistration", at = @At(value = "NEW", target = "(Lnet/minecraft/network/chat/Component;)Lnet/minecraft/client/sounds/WeighedSoundEvents;"))
    public WeighedSoundEvents atmosfera$setId(WeighedSoundEvents original, @Local(argsOnly = true) Identifier eventLocation) {
        ((Identifiable) original).atmosfera$setId(eventLocation);
        return original;
    }
}
