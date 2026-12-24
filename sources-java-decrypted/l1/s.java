package l1;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.NoSuchElementException;
import r.j0;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Layout f6305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f6309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f6310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f6311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint.FontMetricsInt f6312k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6313l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n1.h[] f6314m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f6315n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final y6.c f6316o;

    /* JADX WARN: Code duplicated, block: B:117:0x032c  */
    /* JADX WARN: Code duplicated, block: B:11:0x004c  */
    /* JADX WARN: Code duplicated, block: B:46:0x012a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0163  */
    /* JADX WARN: Code duplicated, block: B:62:0x0166  */
    /* JADX WARN: Code duplicated, block: B:64:0x018d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0190  */
    /* JADX WARN: Code duplicated, block: B:69:0x0198  */
    /* JADX WARN: Code duplicated, block: B:72:0x01af  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:81:0x01df  */
    public s(CharSequence charSequence, float f9, s1.d dVar, int i9, TextUtils.TruncateAt truncateAt, int i10, boolean z, int i11, int i12, int i13, int i14, int i15, int i16, g gVar) {
        Layout.Alignment alignment;
        Layout layoutA;
        boolean z8;
        int i17;
        int i18;
        y6.e eVar;
        n1.h[] hVarArr;
        y6.e eVar2;
        boolean zA;
        TextPaint paint;
        CharSequence text;
        Rect rectU;
        int lineAscent;
        int i19;
        int topPadding;
        int lineDescent;
        int i20;
        int bottomPadding;
        v4.d.m(charSequence, "charSequence");
        v4.d.m(dVar, "textPaint");
        v4.d.m(gVar, "layoutIntrinsics");
        this.f6302a = z;
        this.f6303b = true;
        this.f6315n = new Rect();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicA = t.a(i10);
        Layout.Alignment alignment2 = q.f6299a;
        if (i9 == 0) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i9 == 1) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i9 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i9 == 3) {
            alignment = q.f6299a;
        } else if (i9 != 4) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else {
            alignment = q.f6300b;
        }
        Layout.Alignment alignment3 = alignment;
        boolean z9 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, n1.a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = gVar.a();
            double d9 = f9;
            int iCeil = (int) Math.ceil(d9);
            if (metricsA == null || gVar.b() > f9 || z9) {
                this.f6311j = false;
                o oVar = m.f6275a;
                layoutA = m.a(charSequence, 0, charSequence.length(), dVar, iCeil, textDirectionHeuristicA, alignment3, i11, truncateAt, (int) Math.ceil(d9), 1.0f, 0.0f, i16, z, true, i12, i13, i14, i15, null, null);
            } else {
                this.f6311j = true;
                v4.d.m(alignment3, "alignment");
                if (iCeil < 0) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (iCeil < 0) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                layoutA = q4.a.b0() ? a.a(charSequence, dVar, iCeil, alignment3, 1.0f, 0.0f, metricsA, z, true, truncateAt, iCeil) : b.a(charSequence, dVar, iCeil, alignment3, 1.0f, 0.0f, metricsA, z, truncateAt, iCeil);
            }
            this.f6305d = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i11);
            this.f6306e = iMin;
            if (iMin < i11) {
                z8 = false;
            } else {
                int i21 = iMin - 1;
                if (layoutA.getEllipsisCount(i21) > 0 || layoutA.getLineEnd(i21) != charSequence.length()) {
                    z8 = true;
                } else {
                    z8 = false;
                }
            }
            this.f6304c = z8;
            if (z) {
                i17 = 0;
                i18 = 1;
                eVar = new y6.e(0, 0);
            } else {
                if (this.f6311j) {
                    BoringLayout boringLayout = (BoringLayout) layoutA;
                    if (q4.a.b0()) {
                        zA = boringLayout.isFallbackLineSpacingEnabled();
                    } else {
                        paint = layoutA.getPaint();
                        text = layoutA.getText();
                        v4.d.l(paint, "paint");
                        v4.d.l(text, "text");
                        i17 = 0;
                        rectU = a6.b.u(paint, text, layoutA.getLineStart(0), layoutA.getLineEnd(0));
                        lineAscent = layoutA.getLineAscent(0);
                        i19 = rectU.top;
                        if (i19 < lineAscent) {
                            topPadding = lineAscent - i19;
                        } else {
                            topPadding = layoutA.getTopPadding();
                        }
                        i18 = 1;
                        if (iMin != 1) {
                            int i22 = iMin - 1;
                            rectU = a6.b.u(paint, text, layoutA.getLineStart(i22), layoutA.getLineEnd(i22));
                        }
                        lineDescent = layoutA.getLineDescent(iMin - 1);
                        i20 = rectU.bottom;
                        if (i20 > lineDescent) {
                            bottomPadding = i20 - lineDescent;
                        } else {
                            bottomPadding = layoutA.getBottomPadding();
                        }
                        if (topPadding == 0 || bottomPadding != 0) {
                            eVar = new y6.e(Integer.valueOf(topPadding), Integer.valueOf(bottomPadding));
                        } else {
                            eVar = t.f6318b;
                        }
                    }
                } else {
                    o oVar2 = m.f6275a;
                    zA = m.f6275a.a((StaticLayout) layoutA, true);
                }
                if (zA) {
                    i17 = 0;
                    i18 = 1;
                    eVar = new y6.e(0, 0);
                } else {
                    paint = layoutA.getPaint();
                    text = layoutA.getText();
                    v4.d.l(paint, "paint");
                    v4.d.l(text, "text");
                    i17 = 0;
                    rectU = a6.b.u(paint, text, layoutA.getLineStart(0), layoutA.getLineEnd(0));
                    lineAscent = layoutA.getLineAscent(0);
                    i19 = rectU.top;
                    if (i19 < lineAscent) {
                        topPadding = lineAscent - i19;
                    } else {
                        topPadding = layoutA.getTopPadding();
                    }
                    i18 = 1;
                    if (iMin != 1) {
                        int i23 = iMin - 1;
                        rectU = a6.b.u(paint, text, layoutA.getLineStart(i23), layoutA.getLineEnd(i23));
                    }
                    lineDescent = layoutA.getLineDescent(iMin - 1);
                    i20 = rectU.bottom;
                    if (i20 > lineDescent) {
                        bottomPadding = i20 - lineDescent;
                    } else {
                        bottomPadding = layoutA.getBottomPadding();
                    }
                    if (topPadding == 0) {
                        eVar = new y6.e(Integer.valueOf(topPadding), Integer.valueOf(bottomPadding));
                    } else {
                        eVar = new y6.e(Integer.valueOf(topPadding), Integer.valueOf(bottomPadding));
                    }
                }
            }
            if (h() instanceof Spanned) {
                hVarArr = (n1.h[]) ((Spanned) h()).getSpans(i17, h().length(), n1.h.class);
                v4.d.l(hVarArr, "lineHeightStyleSpans");
                hVarArr = hVarArr.length == 0 ? new n1.h[i17] : hVarArr;
            }
            this.f6314m = hVarArr;
            int iMax = 0;
            int iMax2 = 0;
            for (n1.h hVar : hVarArr) {
                int i24 = hVar.f6664k;
                iMax = i24 < 0 ? Math.max(iMax, Math.abs(i24)) : iMax;
                int i25 = hVar.f6665l;
                if (i25 < 0) {
                    iMax2 = Math.max(iMax, Math.abs(i25));
                }
            }
            y6.e eVar3 = (iMax == 0 && iMax2 == 0) ? t.f6318b : new y6.e(Integer.valueOf(iMax), Integer.valueOf(iMax2));
            this.f6307f = Math.max(((Number) eVar.f10885s).intValue(), ((Number) eVar3.f10885s).intValue());
            this.f6308g = Math.max(((Number) eVar.f10886t).intValue(), ((Number) eVar3.f10886t).intValue());
            n1.h[] hVarArr2 = this.f6314m;
            int i26 = this.f6306e - i18;
            Layout layout = this.f6305d;
            if (layout.getLineStart(i26) != layout.getLineEnd(i26)) {
                eVar2 = new y6.e(null, Integer.valueOf(i17));
            } else if (!(hVarArr2.length == 0)) {
                SpannableString spannableString = new SpannableString("\u200b");
                if (hVarArr2.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                n1.h hVar2 = hVarArr2[i17];
                spannableString.setSpan(new n1.h(hVar2.f6654a, spannableString.length(), (i26 == 0 || !hVar2.f6658e) ? hVar2.f6658e : false, hVar2.f6658e, hVar2.f6659f), i17, spannableString.length(), 33);
                o oVar3 = m.f6275a;
                StaticLayout staticLayoutA = m.a(spannableString, 0, spannableString.length(), dVar, Integer.MAX_VALUE, textDirectionHeuristicA, d.f6259a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 1.0f, 0.0f, 0, this.f6302a, this.f6303b, 0, 0, 0, 0, null, null);
                Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutA.getLineAscent(i17);
                fontMetricsInt.descent = staticLayoutA.getLineDescent(i17);
                fontMetricsInt.top = staticLayoutA.getLineTop(i17);
                int lineBottom = staticLayoutA.getLineBottom(i17);
                fontMetricsInt.bottom = lineBottom;
                eVar2 = new y6.e(fontMetricsInt, Integer.valueOf(lineBottom - ((int) (d(i26) - e(i26)))));
            } else {
                eVar2 = new y6.e(null, Integer.valueOf(i17));
            }
            this.f6312k = (Paint.FontMetricsInt) eVar2.f10885s;
            this.f6313l = ((Number) eVar2.f10886t).intValue();
            Layout layout2 = this.f6305d;
            int i27 = this.f6306e - i18;
            TextPaint paint2 = layout2.getPaint();
            v4.d.l(paint2, "this.paint");
            this.f6309h = s4.h.D(layout2, i27, paint2);
            Layout layout3 = this.f6305d;
            int i28 = this.f6306e - i18;
            TextPaint paint3 = layout3.getPaint();
            v4.d.l(paint3, "this.paint");
            this.f6310i = s4.h.E(layout3, i28, paint3);
            this.f6316o = v4.d.R(new j0(19, this));
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z = this.f6304c;
        Layout layout = this.f6305d;
        return (z ? layout.getLineBottom(this.f6306e - 1) : layout.getHeight()) + this.f6307f + this.f6308g + this.f6313l;
    }

    public final float b(int i9) {
        if (i9 == this.f6306e - 1) {
            return this.f6309h + this.f6310i;
        }
        return 0.0f;
    }

    public final float c(int i9) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f6307f + ((i9 != this.f6306e + (-1) || (fontMetricsInt = this.f6312k) == null) ? this.f6305d.getLineBaseline(i9) : e(i9) - fontMetricsInt.ascent);
    }

    public final float d(int i9) {
        Paint.FontMetricsInt fontMetricsInt;
        int i10 = this.f6306e;
        int i11 = i10 - 1;
        Layout layout = this.f6305d;
        if (i9 != i11 || (fontMetricsInt = this.f6312k) == null) {
            return this.f6307f + layout.getLineBottom(i9) + (i9 == i10 + (-1) ? this.f6308g : 0);
        }
        return layout.getLineBottom(i9 - 1) + fontMetricsInt.bottom;
    }

    public final float e(int i9) {
        return this.f6305d.getLineTop(i9) + (i9 == 0 ? 0 : this.f6307f);
    }

    public final float f(int i9, boolean z) {
        return b(this.f6305d.getLineForOffset(i9)) + ((f) this.f6316o.getValue()).a(i9, true, z);
    }

    public final float g(int i9, boolean z) {
        return b(this.f6305d.getLineForOffset(i9)) + ((f) this.f6316o.getValue()).a(i9, false, z);
    }

    public final CharSequence h() {
        CharSequence text = this.f6305d.getText();
        v4.d.l(text, "layout.text");
        return text;
    }
}
