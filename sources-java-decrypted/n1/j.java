package n1;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes.dex */
public final class j extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f6673d;

    public j(float f9, float f10, float f11, int i9) {
        this.f6670a = i9;
        this.f6671b = f9;
        this.f6672c = f10;
        this.f6673d = f11;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        v4.d.m(textPaint, "tp");
        textPaint.setShadowLayer(this.f6673d, this.f6671b, this.f6672c, this.f6670a);
    }
}
