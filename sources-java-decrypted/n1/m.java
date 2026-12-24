package n1;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
public final class m extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f6677a;

    public m(Typeface typeface) {
        v4.d.m(typeface, "typeface");
        this.f6677a = typeface;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        v4.d.m(textPaint, "ds");
        textPaint.setTypeface(this.f6677a);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        v4.d.m(textPaint, "paint");
        textPaint.setTypeface(this.f6677a);
    }
}
