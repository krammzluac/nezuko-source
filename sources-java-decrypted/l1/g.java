package l1;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f6268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f6269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BoringLayout.Metrics f6273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6274g;

    public g(CharSequence charSequence, s1.d dVar, int i9) {
        v4.d.m(charSequence, "charSequence");
        v4.d.m(dVar, "textPaint");
        this.f6268a = charSequence;
        this.f6269b = dVar;
        this.f6270c = i9;
        this.f6271d = Float.NaN;
        this.f6272e = Float.NaN;
    }

    public final BoringLayout.Metrics a() {
        if (!this.f6274g) {
            TextDirectionHeuristic textDirectionHeuristicA = t.a(this.f6270c);
            CharSequence charSequence = this.f6268a;
            v4.d.m(charSequence, "text");
            TextPaint textPaint = this.f6269b;
            v4.d.m(textPaint, "paint");
            this.f6273f = q4.a.b0() ? a.b(charSequence, textPaint, textDirectionHeuristicA) : b.b(charSequence, textPaint, textDirectionHeuristicA);
            this.f6274g = true;
        }
        return this.f6273f;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    public final float b() {
        if (!Float.isNaN(this.f6271d)) {
            return this.f6271d;
        }
        BoringLayout.Metrics metricsA = a();
        Float fValueOf = metricsA != null ? Float.valueOf(metricsA.width) : null;
        TextPaint textPaint = this.f6269b;
        CharSequence charSequence = this.f6268a;
        if (fValueOf == null) {
            fValueOf = Float.valueOf((float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), textPaint)));
        }
        if (fValueOf.floatValue() != 0.0f) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                v4.d.m(spanned, "<this>");
                if (spanned.nextSpanTransition(-1, spanned.length(), n1.f.class) != spanned.length() || spanned.nextSpanTransition(-1, spanned.length(), n1.e.class) != spanned.length()) {
                    fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
                } else if (textPaint.getLetterSpacing() != 0.0f) {
                    fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
                }
            } else if (textPaint.getLetterSpacing() != 0.0f) {
                fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
            }
        }
        float fFloatValue = fValueOf.floatValue();
        this.f6271d = fFloatValue;
        return fFloatValue;
    }
}
