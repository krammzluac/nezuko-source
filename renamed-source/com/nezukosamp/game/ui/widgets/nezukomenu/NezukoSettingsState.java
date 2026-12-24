// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoSettingsState {
    public static final int $stable = 0;
    private final int aspectRatio;
    private final boolean buttonPanelVisible;
    private final float chatPosX;
    private final float chatPosY;
    private final boolean chatVisible;
    private final boolean deathWindowVisible;
    private final boolean fastJigglePC;
    private final boolean playerTagsVisible;
    private final int voiceMode;
    private final float voicePosX;
    private final float voicePosY;
    private final float voiceScale;

    public NezukoSettingsState() {
        this(0, false, false, false, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 4095, null);
    }

    public final int component1() {
        return this.aspectRatio;
    }

    public final float component10() {
        return this.voicePosY;
    }

    public final float component11() {
        return this.voiceScale;
    }

    public final int component12() {
        return this.voiceMode;
    }

    public final boolean component2() {
        return this.chatVisible;
    }

    public final boolean component3() {
        return this.deathWindowVisible;
    }

    public final boolean component4() {
        return this.playerTagsVisible;
    }

    public final boolean component5() {
        return this.fastJigglePC;
    }

    public final boolean component6() {
        return this.buttonPanelVisible;
    }

    public final float component7() {
        return this.chatPosX;
    }

    public final float component8() {
        return this.chatPosY;
    }

    public final float component9() {
        return this.voicePosX;
    }

    public final NezukoSettingsState copy(int i9, boolean z, boolean z8, boolean z9, boolean z10, boolean z11, float f9, float f10, float f11, float f12, float f13, int i10) {
        return new NezukoSettingsState(i9, z, z8, z9, z10, z11, f9, f10, f11, f12, f13, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NezukoSettingsState)) {
            return false;
        }
        NezukoSettingsState nezukoSettingsState = (NezukoSettingsState) obj;
        return this.aspectRatio == nezukoSettingsState.aspectRatio && this.chatVisible == nezukoSettingsState.chatVisible && this.deathWindowVisible == nezukoSettingsState.deathWindowVisible && this.playerTagsVisible == nezukoSettingsState.playerTagsVisible && this.fastJigglePC == nezukoSettingsState.fastJigglePC && this.buttonPanelVisible == nezukoSettingsState.buttonPanelVisible && Float.compare(this.chatPosX, nezukoSettingsState.chatPosX) == 0 && Float.compare(this.chatPosY, nezukoSettingsState.chatPosY) == 0 && Float.compare(this.voicePosX, nezukoSettingsState.voicePosX) == 0 && Float.compare(this.voicePosY, nezukoSettingsState.voicePosY) == 0 && Float.compare(this.voiceScale, nezukoSettingsState.voiceScale) == 0 && this.voiceMode == nezukoSettingsState.voiceMode;
    }

    public final int getAspectRatio() {
        return this.aspectRatio;
    }

    public final boolean getButtonPanelVisible() {
        return this.buttonPanelVisible;
    }

    public final float getChatPosX() {
        return this.chatPosX;
    }

    public final float getChatPosY() {
        return this.chatPosY;
    }

    public final boolean getChatVisible() {
        return this.chatVisible;
    }

    public final boolean getDeathWindowVisible() {
        return this.deathWindowVisible;
    }

    public final boolean getFastJigglePC() {
        return this.fastJigglePC;
    }

    public final boolean getPlayerTagsVisible() {
        return this.playerTagsVisible;
    }

    public final int getVoiceMode() {
        return this.voiceMode;
    }

    public final float getVoicePosX() {
        return this.voicePosX;
    }

    public final float getVoicePosY() {
        return this.voicePosY;
    }

    public final float getVoiceScale() {
        return this.voiceScale;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int i9 = this.aspectRatio * 31;
        boolean z = this.chatVisible;
        ?? r8 = z;
        if (z) {
            r8 = 1;
        }
        int i10 = (i9 + r8) * 31;
        boolean z8 = this.deathWindowVisible;
        ?? r9 = z8;
        if (z8) {
            r9 = 1;
        }
        int i11 = (i10 + r9) * 31;
        boolean z9 = this.playerTagsVisible;
        ?? r10 = z9;
        if (z9) {
            r10 = 1;
        }
        int i12 = (i11 + r10) * 31;
        boolean z10 = this.fastJigglePC;
        ?? r11 = z10;
        if (z10) {
            r11 = 1;
        }
        int i13 = (i12 + r11) * 31;
        boolean z11 = this.buttonPanelVisible;
        return recovered.a2.StringBuilderConstraintLayoutCompose.i(this.voiceScale, recovered.a2.StringBuilderConstraintLayoutCompose.i(this.voicePosY, recovered.a2.StringBuilderConstraintLayoutCompose.i(this.voicePosX, recovered.a2.StringBuilderConstraintLayoutCompose.i(this.chatPosY, recovered.a2.StringBuilderConstraintLayoutCompose.i(this.chatPosX, (i13 + (z11 ? 1 : z11)) * 31, 31), 31), 31), 31), 31) + this.voiceMode;
    }

    public String toString() {
        return "NezukoSettingsState(aspectRatio=" + this.aspectRatio + ", chatVisible=" + this.chatVisible + ", deathWindowVisible=" + this.deathWindowVisible + ", playerTagsVisible=" + this.playerTagsVisible + ", fastJigglePC=" + this.fastJigglePC + ", buttonPanelVisible=" + this.buttonPanelVisible + ", chatPosX=" + this.chatPosX + ", chatPosY=" + this.chatPosY + ", voicePosX=" + this.voicePosX + ", voicePosY=" + this.voicePosY + ", voiceScale=" + this.voiceScale + ", voiceMode=" + this.voiceMode + ")";
    }

    public NezukoSettingsState(int i9, boolean z, boolean z8, boolean z9, boolean z10, boolean z11, float f9, float f10, float f11, float f12, float f13, int i10) {
        this.aspectRatio = i9;
        this.chatVisible = z;
        this.deathWindowVisible = z8;
        this.playerTagsVisible = z9;
        this.fastJigglePC = z10;
        this.buttonPanelVisible = z11;
        this.chatPosX = f9;
        this.chatPosY = f10;
        this.voicePosX = f11;
        this.voicePosY = f12;
        this.voiceScale = f13;
        this.voiceMode = i10;
    }

    public /* synthetic */ NezukoSettingsState(int i9, boolean z, boolean z8, boolean z9, boolean z10, boolean z11, float f9, float f10, float f11, float f12, float f13, int i10, int i11, e eVar) {
        this((i11 & 1) != 0 ? 4 : i9, (i11 & 2) != 0 ? true : z, (i11 & 4) != 0 ? true : z8, (i11 & 8) != 0 ? true : z9, (i11 & 16) != 0 ? false : z10, (i11 & 32) == 0 ? z11 : true, (i11 & 64) != 0 ? 350.0f : f9, (i11 & 128) != 0 ? 10.0f : f10, (i11 & 256) != 0 ? 1550.0f : f11, (i11 & 512) != 0 ? 700.0f : f12, (i11 & 1024) != 0 ? 1.0f : f13, (i11 & 2048) == 0 ? i10 : 0);
    }
}
