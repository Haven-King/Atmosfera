/*
 * Copyright 2021 Haven King
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.hephaestus.atmosfera.mixin;

import dev.hephaestus.atmosfera.Atmosfera;
import dev.hephaestus.atmosfera.AtmosferaConfig;
import dev.hephaestus.atmosfera.util.duck.Identifiable;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WeighedSoundEvents.class)
public class WeighedSoundEventsMixin implements Identifiable {
    @Unique
    private Identifier id;

    @Override public void atmosfera$setId(Identifier id) {
        this.id = id;
    }

    @Override public Identifier atmosfera$getId() {
        return id;
    }

    @Inject(method = "getSubtitle", at = @At("HEAD"), cancellable = true)
    public void atmosfera$disableSubtitle(CallbackInfoReturnable<Component> cir) {
        if (Atmosfera.SOUND_DEFINITIONS.containsKey(id) && !AtmosferaConfig.showSubtitle(id)) {
            if (AtmosferaConfig.printDebugMessages()) {
                Atmosfera.log("Mixin disableSubtitle: {} - {}", id, AtmosferaConfig.showSubtitle(id));
            }

            cir.setReturnValue(null);
        }
    }
}
