// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class TabDisplayKt$GeneralSubTabContent$2$2$1 extends i implements c {
    final /* synthetic */ c $onSave;
    final /* synthetic */ NezukoSettingsState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabDisplayKt$GeneralSubTabContent$2$2$1(c cVar, NezukoSettingsState nezukoSettingsState) {
        super(1);
        this.$onSave = cVar;
        this.$state = nezukoSettingsState;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return l.f10897a;
    }

    public final void invoke(boolean z) {
        c cVar = this.$onSave;
        NezukoSettingsState nezukoSettingsState = this.$state;
        cVar.invoke(nezukoSettingsState.copy((4094 & 1) != 0 ? nezukoSettingsState.aspectRatio : 0, (4094 & 2) != 0 ? nezukoSettingsState.chatVisible : false, (4094 & 4) != 0 ? nezukoSettingsState.deathWindowVisible : z, (4094 & 8) != 0 ? nezukoSettingsState.playerTagsVisible : false, (4094 & 16) != 0 ? nezukoSettingsState.fastJigglePC : false, (4094 & 32) != 0 ? nezukoSettingsState.buttonPanelVisible : false, (4094 & 64) != 0 ? nezukoSettingsState.chatPosX : 0.0f, (4094 & 128) != 0 ? nezukoSettingsState.chatPosY : 0.0f, (4094 & 256) != 0 ? nezukoSettingsState.voicePosX : 0.0f, (4094 & 512) != 0 ? nezukoSettingsState.voicePosY : 0.0f, (4094 & 1024) != 0 ? nezukoSettingsState.voiceScale : 0.0f, (4094 & 2048) != 0 ? nezukoSettingsState.voiceMode : 0));
    }
}
