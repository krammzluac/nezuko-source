package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f1216b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextPaint f1219e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f1215a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short f1217c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1218d = 1.0f;

    public b0(a0 a0Var) {
        if (a0Var == null) {
            throw new NullPointerException("rasterizer cannot be null");
        }
        this.f1216b = a0Var;
    }

    @Override // android.text.style.ReplacementSpan
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int getSize(Paint paint, CharSequence charSequence, int i9, int i10, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f1215a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        a0 a0Var = this.f1216b;
        b3.a aVarC = a0Var.c();
        int iA = aVarC.a(14);
        this.f1218d = fAbs / (iA != 0 ? aVarC.f2311b.getShort(iA + aVarC.f2310a) : (short) 0);
        b3.a aVarC2 = a0Var.c();
        int iA2 = aVarC2.a(14);
        if (iA2 != 0) {
            aVarC2.f2311b.getShort(iA2 + aVarC2.f2310a);
        }
        b3.a aVarC3 = a0Var.c();
        int iA3 = aVarC3.a(12);
        short s6 = (short) ((iA3 != 0 ? aVarC3.f2311b.getShort(iA3 + aVarC3.f2310a) : (short) 0) * this.f1218d);
        this.f1217c = s6;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s6;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i9, int i10, float f9, int i11, int i12, int i13, Paint paint) {
        Paint paint2 = paint;
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i9, i10, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f1219e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f1219e = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint2);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                } else if (paint2 instanceof TextPaint) {
                    textPaint = (TextPaint) paint2;
                }
            } else if (paint2 instanceof TextPaint) {
                textPaint = (TextPaint) paint2;
            }
        } else if (paint2 instanceof TextPaint) {
            textPaint = (TextPaint) paint2;
        }
        if (textPaint != null && textPaint.bgColor != 0) {
            int color = textPaint.getColor();
            Paint.Style style = textPaint.getStyle();
            textPaint.setColor(textPaint.bgColor);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawRect(f9, i11, f9 + this.f1217c, i13, textPaint);
            textPaint.setStyle(style);
            textPaint.setColor(color);
        }
        l.a().getClass();
        float f10 = i12;
        if (textPaint != null) {
            paint2 = textPaint;
        }
        a0 a0Var = this.f1216b;
        h.h hVar = a0Var.f1213b;
        Typeface typeface = (Typeface) hVar.f4736d;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) hVar.f4734b, a0Var.f1212a * 2, 2, f9, f10, paint2);
        paint2.setTypeface(typeface2);
    }
}
