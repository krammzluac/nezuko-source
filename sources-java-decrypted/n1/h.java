package n1;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes.dex */
public final class h implements LineHeightSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6655b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f6659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6665l;

    public h(float f9, int i9, boolean z, boolean z8, float f10) {
        this.f6654a = f9;
        this.f6656c = i9;
        this.f6657d = z;
        this.f6658e = z8;
        this.f6659f = f10;
        if ((0.0f > f10 || f10 > 1.0f) && f10 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1".toString());
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i9, int i10, int i11, int i12, Paint.FontMetricsInt fontMetricsInt) {
        v4.d.m(charSequence, "text");
        v4.d.m(fontMetricsInt, "fontMetricsInt");
        if (fontMetricsInt.descent - fontMetricsInt.ascent <= 0) {
            return;
        }
        boolean z = i9 == this.f6655b;
        boolean z8 = i10 == this.f6656c;
        boolean z9 = this.f6658e;
        boolean z10 = this.f6657d;
        if (z && z8 && z10 && z9) {
            return;
        }
        if (z) {
            int i13 = fontMetricsInt.descent - fontMetricsInt.ascent;
            int iCeil = (int) Math.ceil(this.f6654a);
            int i14 = iCeil - i13;
            float fAbs = this.f6659f;
            if (fAbs == -1.0f) {
                fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            int iCeil2 = (int) Math.ceil(i14 <= 0 ? i14 * fAbs : (1.0f - fAbs) * i14);
            int i15 = fontMetricsInt.descent;
            int i16 = iCeil2 + i15;
            this.f6662i = i16;
            int i17 = i16 - iCeil;
            this.f6661h = i17;
            if (z10) {
                i17 = fontMetricsInt.ascent;
            }
            this.f6660g = i17;
            if (z9) {
                i16 = i15;
            }
            this.f6663j = i16;
            this.f6664k = fontMetricsInt.ascent - i17;
            this.f6665l = i16 - i15;
        }
        fontMetricsInt.ascent = z ? this.f6660g : this.f6661h;
        fontMetricsInt.descent = z8 ? this.f6663j : this.f6662i;
    }
}
