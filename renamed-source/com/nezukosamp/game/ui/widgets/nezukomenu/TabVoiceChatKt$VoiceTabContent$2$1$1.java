// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class TabVoiceChatKt$VoiceTabContent$2$1$1 extends i implements c {
    final /* synthetic */ s2 $currentState$delegate;
    final /* synthetic */ c $onSave;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabVoiceChatKt$VoiceTabContent$2$1$1(c cVar, s2 s2Var) {
        super(1);
        this.$onSave = cVar;
        this.$currentState$delegate = s2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).floatValue());
        return l.f10897a;
    }

    public final void invoke(float f9) {
        c cVar = this.$onSave;
        NezukoSettingsState nezukoSettingsStateVoiceTabContent$lambda$0 = TabVoiceChatKt.VoiceTabContent$lambda$0(this.$currentState$delegate);
        cVar.invoke(nezukoSettingsStateVoiceTabContent$lambda$0.copy((4094 & 1) != 0 ? nezukoSettingsStateVoiceTabContent$lambda$0.aspectRatio : 0, (4094 & 2) != 0 ? nezukoSettingsStateVoiceTabContent$lambda$0.chatVisible : false, (4094 & 4) != 0 ? nezukoSettingsStateVoiceTabContent$lambda$0.deathWindowVisible : false, (4094 & 8) != 0 ? nezukoSettingsStateVoiceTabContent$lambda$0.playerTagsVisible : false, (4094 & 16) != 0 ? nezukoSettingsStateVoiceTabContent$lambda$0.fastJigglePC : false, (4094 & 32) != 0 ? nezukoSettingsStateVoiceTabContent$lambda$0.buttonPanelVisible : false, (4094 & 64) != 0 ? nezukoSettingsStateVoiceTabContent$lambda$0.chatPosX : 0.0f, (4094 & 128) != 0 ? nezukoSettingsStateVoiceTabContent$lambda$0.chatPosY : 0.0f, (4094 & 256) != 0 ? nezukoSettingsStateVoiceTabContent$lambda$0.voicePosX : f9, (4094 & 512) != 0 ? nezukoSettingsStateVoiceTabContent$lambda$0.voicePosY : 0.0f, (4094 & 1024) != 0 ? nezukoSettingsStateVoiceTabContent$lambda$0.voiceScale : 0.0f, (4094 & 2048) != 0 ? nezukoSettingsStateVoiceTabContent$lambda$0.voiceMode : 0));
    }
}
