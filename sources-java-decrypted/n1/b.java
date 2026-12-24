package n1;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
public final class b extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6649a;

    public b(String str) {
        this.f6649a = str;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        v4.d.m(textPaint, "textPaint");
        textPaint.setFontFeatureSettings(this.f6649a);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        v4.d.m(textPaint, "textPaint");
        textPaint.setFontFeatureSettings(this.f6649a);
    }
}
