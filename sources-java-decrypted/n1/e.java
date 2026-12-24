package n1;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
public final class e extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6651a;

    public e(float f9) {
        this.f6651a = f9;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        v4.d.m(textPaint, "textPaint");
        textPaint.setLetterSpacing(this.f6651a);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        v4.d.m(textPaint, "textPaint");
        textPaint.setLetterSpacing(this.f6651a);
    }
}
