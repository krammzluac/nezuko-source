package p2;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.compose.ui.platform.m2;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f7057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextDirectionHeuristic f7058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7060d;

    public c(PrecomputedText.Params params) {
        this.f7057a = params.getTextPaint();
        this.f7058b = params.getTextDirection();
        this.f7059c = params.getBreakStrategy();
        this.f7060d = params.getHyphenationFrequency();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    /* JADX WARN: Code duplicated, block: B:16:0x0022  */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    public final boolean equals(Object obj) {
        TextPaint textPaint;
        float textScaleX;
        TextPaint textPaint2;
        boolean z;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 23) {
            if (this.f7059c == cVar.f7059c && this.f7060d == cVar.f7060d) {
                textPaint = this.f7057a;
                if (textPaint.getTextSize() != cVar.f7057a.getTextSize()) {
                    z = false;
                } else {
                    textScaleX = textPaint.getTextScaleX();
                    textPaint2 = cVar.f7057a;
                    if (textScaleX != textPaint2.getTextScaleX() && textPaint.getTextSkewX() == textPaint2.getTextSkewX() && textPaint.getLetterSpacing() == textPaint2.getLetterSpacing() && TextUtils.equals(textPaint.getFontFeatureSettings(), textPaint2.getFontFeatureSettings()) && textPaint.getFlags() == textPaint2.getFlags() && (i9 < 24 ? textPaint.getTextLocale().equals(textPaint2.getTextLocale()) : textPaint.getTextLocales().equals(textPaint2.getTextLocales())) && (textPaint.getTypeface() != null ? textPaint.getTypeface().equals(textPaint2.getTypeface()) : textPaint2.getTypeface() == null)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            } else {
                z = false;
            }
        } else {
            textPaint = this.f7057a;
            if (textPaint.getTextSize() != cVar.f7057a.getTextSize()) {
                z = false;
            } else {
                textScaleX = textPaint.getTextScaleX();
                textPaint2 = cVar.f7057a;
                if (textScaleX != textPaint2.getTextScaleX()) {
                    z = false;
                } else {
                    z = true;
                }
            }
        }
        return z && this.f7058b == cVar.f7058b;
    }

    public final int hashCode() {
        int i9 = Build.VERSION.SDK_INT;
        int i10 = this.f7060d;
        int i11 = this.f7059c;
        TextDirectionHeuristic textDirectionHeuristic = this.f7058b;
        TextPaint textPaint = this.f7057a;
        return i9 >= 24 ? q2.b.b(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), textDirectionHeuristic, Integer.valueOf(i11), Integer.valueOf(i10)) : q2.b.b(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocale(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), textDirectionHeuristic, Integer.valueOf(i11), Integer.valueOf(i10));
    }

    public final String toString() {
        StringBuilder sb;
        Object textLocale;
        StringBuilder sb2 = new StringBuilder("{");
        StringBuilder sb3 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f7057a;
        sb3.append(textPaint.getTextSize());
        sb2.append(sb3.toString());
        sb2.append(", textScaleX=" + textPaint.getTextScaleX());
        sb2.append(", textSkewX=" + textPaint.getTextSkewX());
        int i9 = Build.VERSION.SDK_INT;
        sb2.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb2.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        if (i9 >= 24) {
            sb = new StringBuilder(", textLocale=");
            textLocale = textPaint.getTextLocales();
        } else {
            sb = new StringBuilder(", textLocale=");
            textLocale = textPaint.getTextLocale();
        }
        sb.append(textLocale);
        sb2.append(sb.toString());
        sb2.append(", typeface=" + textPaint.getTypeface());
        if (i9 >= 26) {
            sb2.append(", variationSettings=" + textPaint.getFontVariationSettings());
        }
        sb2.append(", textDir=" + this.f7058b);
        sb2.append(", breakStrategy=" + this.f7059c);
        sb2.append(", hyphenationFrequency=" + this.f7060d);
        sb2.append("}");
        return sb2.toString();
    }

    public c(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i9, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            m2.i(textPaint).setBreakStrategy(i9).setHyphenationFrequency(i10).setTextDirection(textDirectionHeuristic).build();
        }
        this.f7057a = textPaint;
        this.f7058b = textDirectionHeuristic;
        this.f7059c = i9;
        this.f7060d = i10;
    }
}
