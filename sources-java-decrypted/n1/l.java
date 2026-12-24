package n1;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes.dex */
public final class l extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6676b;

    public l(boolean z, boolean z8) {
        this.f6675a = z;
        this.f6676b = z8;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        v4.d.m(textPaint, "textPaint");
        textPaint.setUnderlineText(this.f6675a);
        textPaint.setStrikeThruText(this.f6676b);
    }
}
