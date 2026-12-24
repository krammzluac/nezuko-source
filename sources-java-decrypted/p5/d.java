package p5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import i8.l;
import j2.p;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f7087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f7093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f7095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f7096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f7098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7099m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f7100n;

    public d(Context context, int i9) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i9, y4.a.E);
        this.f7097k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f7096j = c6.l(context, typedArrayObtainStyledAttributes, 3);
        c6.l(context, typedArrayObtainStyledAttributes, 4);
        c6.l(context, typedArrayObtainStyledAttributes, 5);
        this.f7089c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f7090d = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i10 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f7098l = typedArrayObtainStyledAttributes.getResourceId(i10, 0);
        this.f7088b = typedArrayObtainStyledAttributes.getString(i10);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f7087a = c6.l(context, typedArrayObtainStyledAttributes, 6);
        this.f7091e = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f7092f = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f7093g = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i9, y4.a.f10840v);
        this.f7094h = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f7095i = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        Typeface typeface;
        String str;
        Typeface typeface2 = this.f7100n;
        int i9 = this.f7089c;
        if (typeface2 == null && (str = this.f7088b) != null) {
            this.f7100n = Typeface.create(str, i9);
        }
        if (this.f7100n == null) {
            int i10 = this.f7090d;
            if (i10 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i10 != 2) {
                typeface = i10 != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            this.f7100n = typeface;
            this.f7100n = Typeface.create(this.f7100n, i9);
        }
    }

    public final Typeface b(Context context) {
        if (this.f7099m) {
            return this.f7100n;
        }
        if (!context.isRestricted()) {
            try {
                int i9 = this.f7098l;
                ThreadLocal threadLocal = p.f5652a;
                Typeface typefaceB = context.isRestricted() ? null : p.b(context, i9, new TypedValue(), 0, null, false, false);
                this.f7100n = typefaceB;
                if (typefaceB != null) {
                    this.f7100n = Typeface.create(typefaceB, this.f7089c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e9) {
                Log.d("TextAppearance", "Error loading font " + this.f7088b, e9);
            }
        }
        a();
        this.f7099m = true;
        return this.f7100n;
    }

    public final void c(Context context, l lVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i9 = this.f7098l;
        if (i9 == 0) {
            this.f7099m = true;
        }
        if (this.f7099m) {
            lVar.s(this.f7100n, true);
            return;
        }
        try {
            b bVar = new b(this, lVar);
            ThreadLocal threadLocal = p.f5652a;
            if (context.isRestricted()) {
                bVar.g(-4);
            } else {
                p.b(context, i9, new TypedValue(), 0, bVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f7099m = true;
            lVar.r(1);
        } catch (Exception e9) {
            Log.d("TextAppearance", "Error loading font " + this.f7088b, e9);
            this.f7099m = true;
            lVar.r(-3);
        }
    }

    public final boolean d(Context context) {
        int i9 = this.f7098l;
        Typeface typefaceB = null;
        if (i9 != 0) {
            ThreadLocal threadLocal = p.f5652a;
            if (!context.isRestricted()) {
                typefaceB = p.b(context, i9, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceB != null;
    }

    public final void e(Context context, TextPaint textPaint, l lVar) {
        f(context, textPaint, lVar);
        ColorStateList colorStateList = this.f7096j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f7087a;
        textPaint.setShadowLayer(this.f7093g, this.f7091e, this.f7092f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(Context context, TextPaint textPaint, l lVar) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f7100n);
        c(context, new c(this, context, textPaint, lVar));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceT = c6.t(context.getResources().getConfiguration(), typeface);
        if (typefaceT != null) {
            typeface = typefaceT;
        }
        textPaint.setTypeface(typeface);
        int i9 = (~typeface.getStyle()) & this.f7089c;
        textPaint.setFakeBoldText((i9 & 1) != 0);
        textPaint.setTextSkewX((i9 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f7097k);
        if (this.f7094h) {
            textPaint.setLetterSpacing(this.f7095i);
        }
    }
}
