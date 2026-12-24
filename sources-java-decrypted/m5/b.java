package m5;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import java.util.WeakHashMap;
import r2.h0;
import r2.i0;
import r2.y0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public CharSequence A;
    public CharSequence B;
    public boolean C;
    public Bitmap E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public int K;
    public int[] L;
    public boolean M;
    public final TextPaint N;
    public final TextPaint O;
    public TimeInterpolator P;
    public TimeInterpolator Q;
    public float R;
    public float S;
    public float T;
    public ColorStateList U;
    public float V;
    public float W;
    public float X;
    public StaticLayout Y;
    public float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6470a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f6471a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6472b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f6473b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f6474c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public CharSequence f6475c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f6476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f6478e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f6485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f6486k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f6487l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f6488m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f6489n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f6490o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f6491p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f6492q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Typeface f6493r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Typeface f6494s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Typeface f6495t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f6496u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Typeface f6497v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Typeface f6498w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Typeface f6499x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p5.a f6500y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6480f = 16;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6482g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6483h = 15.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f6484i = 15.0f;
    public final TextUtils.TruncateAt z = TextUtils.TruncateAt.END;
    public final boolean D = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f6477d0 = 1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final float f6479e0 = 1.0f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f6481f0 = g.f6503m;

    public b(View view) {
        this.f6470a = view;
        TextPaint textPaint = new TextPaint(129);
        this.N = textPaint;
        this.O = new TextPaint(textPaint);
        this.f6476d = new Rect();
        this.f6474c = new Rect();
        this.f6478e = new RectF();
        g(view.getContext().getResources().getConfiguration());
    }

    public static int a(float f9, int i9, int i10) {
        float f10 = 1.0f - f9;
        return Color.argb(Math.round((Color.alpha(i10) * f9) + (Color.alpha(i9) * f10)), Math.round((Color.red(i10) * f9) + (Color.red(i9) * f10)), Math.round((Color.green(i10) * f9) + (Color.green(i9) * f10)), Math.round((Color.blue(i10) * f9) + (Color.blue(i9) * f10)));
    }

    public static float f(float f9, float f10, float f11, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f11 = timeInterpolator.getInterpolation(f11);
        }
        return z4.a.a(f9, f10, f11);
    }

    public final boolean b(CharSequence charSequence) {
        WeakHashMap weakHashMap = y0.f7923a;
        boolean z = i0.d(this.f6470a) == 1;
        if (this.D) {
            return (z ? p2.i.f7067d : p2.i.f7066c).i(charSequence, charSequence.length());
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00ff A[Catch: f -> 0x00ec, TryCatch #0 {f -> 0x00ec, blocks: (B:66:0x00e9, B:81:0x010c, B:69:0x00ee, B:73:0x00fb, B:75:0x00ff, B:76:0x0102, B:77:0x0105, B:80:0x010a), top: B:86:0x00e7 }] */
    public final void c(float f9, boolean z) {
        float f10;
        float f11;
        Typeface typeface;
        boolean z8;
        StaticLayout staticLayoutA;
        Layout.Alignment alignment;
        if (this.A == null) {
            return;
        }
        float fWidth = this.f6476d.width();
        float fWidth2 = this.f6474c.width();
        if (Math.abs(f9 - 1.0f) < 1.0E-5f) {
            f10 = this.f6484i;
            f11 = this.V;
            this.F = 1.0f;
            typeface = this.f6493r;
        } else {
            float f12 = this.f6483h;
            float f13 = this.W;
            Typeface typeface2 = this.f6496u;
            if (Math.abs(f9 - 0.0f) < 1.0E-5f) {
                this.F = 1.0f;
            } else {
                this.F = f(this.f6483h, this.f6484i, f9, this.Q) / this.f6483h;
            }
            float f14 = this.f6484i / this.f6483h;
            fWidth = (!z && fWidth2 * f14 > fWidth) ? Math.min(fWidth / f14, fWidth2) : fWidth2;
            f10 = f12;
            f11 = f13;
            typeface = typeface2;
        }
        TextPaint textPaint = this.N;
        if (fWidth > 0.0f) {
            boolean z9 = this.G != f10;
            boolean z10 = this.X != f11;
            boolean z11 = this.f6499x != typeface;
            StaticLayout staticLayout = this.Y;
            z8 = z9 || z10 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z11 || this.M;
            this.G = f10;
            this.X = f11;
            this.f6499x = typeface;
            this.M = false;
            textPaint.setLinearText(this.F != 1.0f);
        } else {
            z8 = false;
        }
        if (this.B == null || z8) {
            textPaint.setTextSize(this.G);
            textPaint.setTypeface(this.f6499x);
            textPaint.setLetterSpacing(this.X);
            boolean zB = b(this.A);
            this.C = zB;
            int i9 = this.f6477d0;
            if (i9 <= 1 || zB) {
                i9 = 1;
            }
            try {
                if (i9 == 1) {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                } else {
                    int absoluteGravity = Gravity.getAbsoluteGravity(this.f6480f, zB ? 1 : 0) & 7;
                    if (absoluteGravity == 1) {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    } else if (absoluteGravity != 5) {
                        if (this.C) {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        } else {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        }
                    } else if (this.C) {
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                    } else {
                        alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    }
                }
                g gVar = new g(this.A, textPaint, (int) fWidth);
                gVar.f6518l = this.z;
                gVar.f6517k = zB;
                gVar.f6511e = alignment;
                gVar.f6516j = false;
                gVar.f6512f = i9;
                float f15 = this.f6479e0;
                gVar.f6513g = 0.0f;
                gVar.f6514h = f15;
                gVar.f6515i = this.f6481f0;
                staticLayoutA = gVar.a();
            } catch (f e9) {
                Log.e("CollapsingTextHelper", e9.getCause().getMessage(), e9);
                staticLayoutA = null;
            }
            staticLayoutA.getClass();
            this.Y = staticLayoutA;
            this.B = staticLayoutA.getText();
        }
    }

    public final float d() {
        TextPaint textPaint = this.O;
        textPaint.setTextSize(this.f6484i);
        textPaint.setTypeface(this.f6493r);
        textPaint.setLetterSpacing(this.V);
        return -textPaint.ascent();
    }

    public final int e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.L;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void g(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f6495t;
            if (typeface != null) {
                this.f6494s = c6.t(configuration, typeface);
            }
            Typeface typeface2 = this.f6498w;
            if (typeface2 != null) {
                this.f6497v = c6.t(configuration, typeface2);
            }
            Typeface typeface3 = this.f6494s;
            if (typeface3 == null) {
                typeface3 = this.f6495t;
            }
            this.f6493r = typeface3;
            Typeface typeface4 = this.f6497v;
            if (typeface4 == null) {
                typeface4 = this.f6498w;
            }
            this.f6496u = typeface4;
            h(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:59:0x0101  */
    /* JADX WARN: Code duplicated, block: B:61:0x0106  */
    /* JADX WARN: Code duplicated, block: B:64:0x0112  */
    /* JADX WARN: Code duplicated, block: B:67:0x0192  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b1  */
    public final void h(boolean z) {
        float fCenterX;
        float f9;
        float f10;
        StaticLayout staticLayout;
        float height;
        StaticLayout staticLayout2;
        CharSequence charSequence;
        float fMeasureText;
        StaticLayout staticLayout3;
        int i9;
        Rect rect;
        float fDescent;
        int i10;
        float fCenterX2;
        float f11;
        Bitmap bitmap;
        float f12;
        f3.b bVar;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        int iE;
        float f13;
        float f14;
        StaticLayout staticLayout4;
        View view = this.f6470a;
        if ((view.getHeight() <= 0 || view.getWidth() <= 0) && !z) {
            return;
        }
        c(1.0f, z);
        CharSequence charSequence2 = this.B;
        TextPaint textPaint = this.N;
        if (charSequence2 != null && (staticLayout4 = this.Y) != null) {
            this.f6475c0 = TextUtils.ellipsize(charSequence2, textPaint, staticLayout4.getWidth(), this.z);
        }
        CharSequence charSequence3 = this.f6475c0;
        if (charSequence3 != null) {
            this.Z = textPaint.measureText(charSequence3, 0, charSequence3.length());
        } else {
            this.Z = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f6482g, this.C ? 1 : 0);
        int i11 = absoluteGravity & 112;
        Rect rect2 = this.f6476d;
        if (i11 != 48) {
            this.f6488m = i11 != 80 ? rect2.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f) : textPaint.ascent() + rect2.bottom;
        } else {
            this.f6488m = rect2.top;
        }
        int i12 = absoluteGravity & 8388615;
        if (i12 != 1) {
            if (i12 != 5) {
                f10 = rect2.left;
            } else {
                fCenterX = rect2.right;
                f9 = this.Z;
            }
            this.f6490o = f10;
            c(0.0f, z);
            staticLayout = this.Y;
            if (staticLayout != null) {
                height = staticLayout.getHeight();
            } else {
                height = 0.0f;
            }
            staticLayout2 = this.Y;
            if (staticLayout2 != null || this.f6477d0 <= 1) {
                charSequence = this.B;
                if (charSequence != null) {
                    fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
                } else {
                    fMeasureText = 0.0f;
                }
            } else {
                fMeasureText = staticLayout2.getWidth();
            }
            staticLayout3 = this.Y;
            if (staticLayout3 != null) {
                staticLayout3.getLineCount();
            }
            int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f6480f, this.C ? 1 : 0);
            i9 = absoluteGravity2 & 112;
            rect = this.f6474c;
            if (i9 != 48) {
                if (i9 != 80) {
                    this.f6487l = rect.centerY() - (height / 2.0f);
                } else {
                    fDescent = textPaint.descent() + (rect.bottom - height);
                }
                i10 = absoluteGravity2 & 8388615;
                if (i10 != 1) {
                    if (i10 != 5) {
                        f11 = rect.left;
                    } else {
                        fCenterX2 = rect.right;
                    }
                    this.f6489n = f11;
                    bitmap = this.E;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.E = null;
                    }
                    l(this.f6472b);
                    f12 = this.f6472b;
                    float f15 = f(rect.left, rect2.left, f12, this.P);
                    RectF rectF = this.f6478e;
                    rectF.left = f15;
                    rectF.top = f(this.f6487l, this.f6488m, f12, this.P);
                    rectF.right = f(rect.right, rect2.right, f12, this.P);
                    rectF.bottom = f(rect.bottom, rect2.bottom, f12, this.P);
                    this.f6491p = f(this.f6489n, this.f6490o, f12, this.P);
                    this.f6492q = f(this.f6487l, this.f6488m, f12, this.P);
                    l(f12);
                    bVar = z4.a.f11080b;
                    this.f6471a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f12, bVar);
                    WeakHashMap weakHashMap = y0.f7923a;
                    h0.k(view);
                    this.f6473b0 = f(1.0f, 0.0f, f12, bVar);
                    h0.k(view);
                    colorStateList = this.f6486k;
                    colorStateList2 = this.f6485j;
                    if (colorStateList != colorStateList2) {
                        iE = a(f12, e(colorStateList2), e(this.f6486k));
                    } else {
                        iE = e(colorStateList);
                    }
                    textPaint.setColor(iE);
                    f13 = this.V;
                    f14 = this.W;
                    if (f13 != f14) {
                        f13 = f(f14, f13, f12, bVar);
                    }
                    textPaint.setLetterSpacing(f13);
                    this.H = f(0.0f, this.R, f12, null);
                    this.I = f(0.0f, this.S, f12, null);
                    this.J = f(0.0f, this.T, f12, null);
                    int iA = a(f12, e(null), e(this.U));
                    this.K = iA;
                    textPaint.setShadowLayer(this.H, this.I, this.J, iA);
                    h0.k(view);
                }
                fCenterX2 = rect.centerX();
                fMeasureText /= 2.0f;
                f11 = fCenterX2 - fMeasureText;
                this.f6489n = f11;
                bitmap = this.E;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.E = null;
                }
                l(this.f6472b);
                f12 = this.f6472b;
                float f16 = f(rect.left, rect2.left, f12, this.P);
                RectF rectF2 = this.f6478e;
                rectF2.left = f16;
                rectF2.top = f(this.f6487l, this.f6488m, f12, this.P);
                rectF2.right = f(rect.right, rect2.right, f12, this.P);
                rectF2.bottom = f(rect.bottom, rect2.bottom, f12, this.P);
                this.f6491p = f(this.f6489n, this.f6490o, f12, this.P);
                this.f6492q = f(this.f6487l, this.f6488m, f12, this.P);
                l(f12);
                bVar = z4.a.f11080b;
                this.f6471a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f12, bVar);
                WeakHashMap weakHashMap2 = y0.f7923a;
                h0.k(view);
                this.f6473b0 = f(1.0f, 0.0f, f12, bVar);
                h0.k(view);
                colorStateList = this.f6486k;
                colorStateList2 = this.f6485j;
                if (colorStateList != colorStateList2) {
                    iE = a(f12, e(colorStateList2), e(this.f6486k));
                } else {
                    iE = e(colorStateList);
                }
                textPaint.setColor(iE);
                f13 = this.V;
                f14 = this.W;
                if (f13 != f14) {
                    f13 = f(f14, f13, f12, bVar);
                }
                textPaint.setLetterSpacing(f13);
                this.H = f(0.0f, this.R, f12, null);
                this.I = f(0.0f, this.S, f12, null);
                this.J = f(0.0f, this.T, f12, null);
                int iA2 = a(f12, e(null), e(this.U));
                this.K = iA2;
                textPaint.setShadowLayer(this.H, this.I, this.J, iA2);
                h0.k(view);
            }
            fDescent = rect.top;
            this.f6487l = fDescent;
            i10 = absoluteGravity2 & 8388615;
            if (i10 != 1) {
                if (i10 != 5) {
                    f11 = rect.left;
                } else {
                    fCenterX2 = rect.right;
                }
                this.f6489n = f11;
                bitmap = this.E;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.E = null;
                }
                l(this.f6472b);
                f12 = this.f6472b;
                float f17 = f(rect.left, rect2.left, f12, this.P);
                RectF rectF3 = this.f6478e;
                rectF3.left = f17;
                rectF3.top = f(this.f6487l, this.f6488m, f12, this.P);
                rectF3.right = f(rect.right, rect2.right, f12, this.P);
                rectF3.bottom = f(rect.bottom, rect2.bottom, f12, this.P);
                this.f6491p = f(this.f6489n, this.f6490o, f12, this.P);
                this.f6492q = f(this.f6487l, this.f6488m, f12, this.P);
                l(f12);
                bVar = z4.a.f11080b;
                this.f6471a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f12, bVar);
                WeakHashMap weakHashMap3 = y0.f7923a;
                h0.k(view);
                this.f6473b0 = f(1.0f, 0.0f, f12, bVar);
                h0.k(view);
                colorStateList = this.f6486k;
                colorStateList2 = this.f6485j;
                if (colorStateList != colorStateList2) {
                    iE = a(f12, e(colorStateList2), e(this.f6486k));
                } else {
                    iE = e(colorStateList);
                }
                textPaint.setColor(iE);
                f13 = this.V;
                f14 = this.W;
                if (f13 != f14) {
                    f13 = f(f14, f13, f12, bVar);
                }
                textPaint.setLetterSpacing(f13);
                this.H = f(0.0f, this.R, f12, null);
                this.I = f(0.0f, this.S, f12, null);
                this.J = f(0.0f, this.T, f12, null);
                int iA3 = a(f12, e(null), e(this.U));
                this.K = iA3;
                textPaint.setShadowLayer(this.H, this.I, this.J, iA3);
                h0.k(view);
            }
            fCenterX2 = rect.centerX();
            fMeasureText /= 2.0f;
            f11 = fCenterX2 - fMeasureText;
            this.f6489n = f11;
            bitmap = this.E;
            if (bitmap != null) {
                bitmap.recycle();
                this.E = null;
            }
            l(this.f6472b);
            f12 = this.f6472b;
            float f18 = f(rect.left, rect2.left, f12, this.P);
            RectF rectF4 = this.f6478e;
            rectF4.left = f18;
            rectF4.top = f(this.f6487l, this.f6488m, f12, this.P);
            rectF4.right = f(rect.right, rect2.right, f12, this.P);
            rectF4.bottom = f(rect.bottom, rect2.bottom, f12, this.P);
            this.f6491p = f(this.f6489n, this.f6490o, f12, this.P);
            this.f6492q = f(this.f6487l, this.f6488m, f12, this.P);
            l(f12);
            bVar = z4.a.f11080b;
            this.f6471a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f12, bVar);
            WeakHashMap weakHashMap4 = y0.f7923a;
            h0.k(view);
            this.f6473b0 = f(1.0f, 0.0f, f12, bVar);
            h0.k(view);
            colorStateList = this.f6486k;
            colorStateList2 = this.f6485j;
            if (colorStateList != colorStateList2) {
                iE = a(f12, e(colorStateList2), e(this.f6486k));
            } else {
                iE = e(colorStateList);
            }
            textPaint.setColor(iE);
            f13 = this.V;
            f14 = this.W;
            if (f13 != f14) {
                f13 = f(f14, f13, f12, bVar);
            }
            textPaint.setLetterSpacing(f13);
            this.H = f(0.0f, this.R, f12, null);
            this.I = f(0.0f, this.S, f12, null);
            this.J = f(0.0f, this.T, f12, null);
            int iA4 = a(f12, e(null), e(this.U));
            this.K = iA4;
            textPaint.setShadowLayer(this.H, this.I, this.J, iA4);
            h0.k(view);
        }
        fCenterX = rect2.centerX();
        f9 = this.Z / 2.0f;
        f10 = fCenterX - f9;
        this.f6490o = f10;
        c(0.0f, z);
        staticLayout = this.Y;
        if (staticLayout != null) {
            height = staticLayout.getHeight();
        } else {
            height = 0.0f;
        }
        staticLayout2 = this.Y;
        if (staticLayout2 != null) {
            charSequence = this.B;
            if (charSequence != null) {
                fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
            } else {
                fMeasureText = 0.0f;
            }
        } else {
            charSequence = this.B;
            if (charSequence != null) {
                fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
            } else {
                fMeasureText = 0.0f;
            }
        }
        staticLayout3 = this.Y;
        if (staticLayout3 != null) {
            staticLayout3.getLineCount();
        }
        int absoluteGravity3 = Gravity.getAbsoluteGravity(this.f6480f, this.C ? 1 : 0);
        i9 = absoluteGravity3 & 112;
        rect = this.f6474c;
        if (i9 != 48) {
            if (i9 != 80) {
                this.f6487l = rect.centerY() - (height / 2.0f);
            } else {
                fDescent = textPaint.descent() + (rect.bottom - height);
            }
            i10 = absoluteGravity3 & 8388615;
            if (i10 != 1) {
                if (i10 != 5) {
                    f11 = rect.left;
                } else {
                    fCenterX2 = rect.right;
                }
                this.f6489n = f11;
                bitmap = this.E;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.E = null;
                }
                l(this.f6472b);
                f12 = this.f6472b;
                float f19 = f(rect.left, rect2.left, f12, this.P);
                RectF rectF5 = this.f6478e;
                rectF5.left = f19;
                rectF5.top = f(this.f6487l, this.f6488m, f12, this.P);
                rectF5.right = f(rect.right, rect2.right, f12, this.P);
                rectF5.bottom = f(rect.bottom, rect2.bottom, f12, this.P);
                this.f6491p = f(this.f6489n, this.f6490o, f12, this.P);
                this.f6492q = f(this.f6487l, this.f6488m, f12, this.P);
                l(f12);
                bVar = z4.a.f11080b;
                this.f6471a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f12, bVar);
                WeakHashMap weakHashMap5 = y0.f7923a;
                h0.k(view);
                this.f6473b0 = f(1.0f, 0.0f, f12, bVar);
                h0.k(view);
                colorStateList = this.f6486k;
                colorStateList2 = this.f6485j;
                if (colorStateList != colorStateList2) {
                    iE = a(f12, e(colorStateList2), e(this.f6486k));
                } else {
                    iE = e(colorStateList);
                }
                textPaint.setColor(iE);
                f13 = this.V;
                f14 = this.W;
                if (f13 != f14) {
                    f13 = f(f14, f13, f12, bVar);
                }
                textPaint.setLetterSpacing(f13);
                this.H = f(0.0f, this.R, f12, null);
                this.I = f(0.0f, this.S, f12, null);
                this.J = f(0.0f, this.T, f12, null);
                int iA5 = a(f12, e(null), e(this.U));
                this.K = iA5;
                textPaint.setShadowLayer(this.H, this.I, this.J, iA5);
                h0.k(view);
            }
            fCenterX2 = rect.centerX();
            fMeasureText /= 2.0f;
            f11 = fCenterX2 - fMeasureText;
            this.f6489n = f11;
            bitmap = this.E;
            if (bitmap != null) {
                bitmap.recycle();
                this.E = null;
            }
            l(this.f6472b);
            f12 = this.f6472b;
            float f110 = f(rect.left, rect2.left, f12, this.P);
            RectF rectF6 = this.f6478e;
            rectF6.left = f110;
            rectF6.top = f(this.f6487l, this.f6488m, f12, this.P);
            rectF6.right = f(rect.right, rect2.right, f12, this.P);
            rectF6.bottom = f(rect.bottom, rect2.bottom, f12, this.P);
            this.f6491p = f(this.f6489n, this.f6490o, f12, this.P);
            this.f6492q = f(this.f6487l, this.f6488m, f12, this.P);
            l(f12);
            bVar = z4.a.f11080b;
            this.f6471a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f12, bVar);
            WeakHashMap weakHashMap6 = y0.f7923a;
            h0.k(view);
            this.f6473b0 = f(1.0f, 0.0f, f12, bVar);
            h0.k(view);
            colorStateList = this.f6486k;
            colorStateList2 = this.f6485j;
            if (colorStateList != colorStateList2) {
                iE = a(f12, e(colorStateList2), e(this.f6486k));
            } else {
                iE = e(colorStateList);
            }
            textPaint.setColor(iE);
            f13 = this.V;
            f14 = this.W;
            if (f13 != f14) {
                f13 = f(f14, f13, f12, bVar);
            }
            textPaint.setLetterSpacing(f13);
            this.H = f(0.0f, this.R, f12, null);
            this.I = f(0.0f, this.S, f12, null);
            this.J = f(0.0f, this.T, f12, null);
            int iA6 = a(f12, e(null), e(this.U));
            this.K = iA6;
            textPaint.setShadowLayer(this.H, this.I, this.J, iA6);
            h0.k(view);
        }
        fDescent = rect.top;
        this.f6487l = fDescent;
        i10 = absoluteGravity3 & 8388615;
        if (i10 != 1) {
            if (i10 != 5) {
                f11 = rect.left;
            } else {
                fCenterX2 = rect.right;
            }
            this.f6489n = f11;
            bitmap = this.E;
            if (bitmap != null) {
                bitmap.recycle();
                this.E = null;
            }
            l(this.f6472b);
            f12 = this.f6472b;
            float f111 = f(rect.left, rect2.left, f12, this.P);
            RectF rectF7 = this.f6478e;
            rectF7.left = f111;
            rectF7.top = f(this.f6487l, this.f6488m, f12, this.P);
            rectF7.right = f(rect.right, rect2.right, f12, this.P);
            rectF7.bottom = f(rect.bottom, rect2.bottom, f12, this.P);
            this.f6491p = f(this.f6489n, this.f6490o, f12, this.P);
            this.f6492q = f(this.f6487l, this.f6488m, f12, this.P);
            l(f12);
            bVar = z4.a.f11080b;
            this.f6471a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f12, bVar);
            WeakHashMap weakHashMap7 = y0.f7923a;
            h0.k(view);
            this.f6473b0 = f(1.0f, 0.0f, f12, bVar);
            h0.k(view);
            colorStateList = this.f6486k;
            colorStateList2 = this.f6485j;
            if (colorStateList != colorStateList2) {
                iE = a(f12, e(colorStateList2), e(this.f6486k));
            } else {
                iE = e(colorStateList);
            }
            textPaint.setColor(iE);
            f13 = this.V;
            f14 = this.W;
            if (f13 != f14) {
                f13 = f(f14, f13, f12, bVar);
            }
            textPaint.setLetterSpacing(f13);
            this.H = f(0.0f, this.R, f12, null);
            this.I = f(0.0f, this.S, f12, null);
            this.J = f(0.0f, this.T, f12, null);
            int iA7 = a(f12, e(null), e(this.U));
            this.K = iA7;
            textPaint.setShadowLayer(this.H, this.I, this.J, iA7);
            h0.k(view);
        }
        fCenterX2 = rect.centerX();
        fMeasureText /= 2.0f;
        f11 = fCenterX2 - fMeasureText;
        this.f6489n = f11;
        bitmap = this.E;
        if (bitmap != null) {
            bitmap.recycle();
            this.E = null;
        }
        l(this.f6472b);
        f12 = this.f6472b;
        float f112 = f(rect.left, rect2.left, f12, this.P);
        RectF rectF8 = this.f6478e;
        rectF8.left = f112;
        rectF8.top = f(this.f6487l, this.f6488m, f12, this.P);
        rectF8.right = f(rect.right, rect2.right, f12, this.P);
        rectF8.bottom = f(rect.bottom, rect2.bottom, f12, this.P);
        this.f6491p = f(this.f6489n, this.f6490o, f12, this.P);
        this.f6492q = f(this.f6487l, this.f6488m, f12, this.P);
        l(f12);
        bVar = z4.a.f11080b;
        this.f6471a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f12, bVar);
        WeakHashMap weakHashMap8 = y0.f7923a;
        h0.k(view);
        this.f6473b0 = f(1.0f, 0.0f, f12, bVar);
        h0.k(view);
        colorStateList = this.f6486k;
        colorStateList2 = this.f6485j;
        if (colorStateList != colorStateList2) {
            iE = a(f12, e(colorStateList2), e(this.f6486k));
        } else {
            iE = e(colorStateList);
        }
        textPaint.setColor(iE);
        f13 = this.V;
        f14 = this.W;
        if (f13 != f14) {
            f13 = f(f14, f13, f12, bVar);
        }
        textPaint.setLetterSpacing(f13);
        this.H = f(0.0f, this.R, f12, null);
        this.I = f(0.0f, this.S, f12, null);
        this.J = f(0.0f, this.T, f12, null);
        int iA8 = a(f12, e(null), e(this.U));
        this.K = iA8;
        textPaint.setShadowLayer(this.H, this.I, this.J, iA8);
        h0.k(view);
    }

    public final void i(ColorStateList colorStateList) {
        if (this.f6486k == colorStateList && this.f6485j == colorStateList) {
            return;
        }
        this.f6486k = colorStateList;
        this.f6485j = colorStateList;
        h(false);
    }

    public final boolean j(Typeface typeface) {
        p5.a aVar = this.f6500y;
        if (aVar != null) {
            aVar.B = true;
        }
        if (this.f6495t == typeface) {
            return false;
        }
        this.f6495t = typeface;
        Typeface typefaceT = c6.t(this.f6470a.getContext().getResources().getConfiguration(), typeface);
        this.f6494s = typefaceT;
        if (typefaceT == null) {
            typefaceT = this.f6495t;
        }
        this.f6493r = typefaceT;
        return true;
    }

    public final void k(float f9) {
        if (f9 < 0.0f) {
            f9 = 0.0f;
        } else if (f9 > 1.0f) {
            f9 = 1.0f;
        }
        if (f9 != this.f6472b) {
            this.f6472b = f9;
            Rect rect = this.f6474c;
            float f10 = rect.left;
            Rect rect2 = this.f6476d;
            float f11 = f(f10, rect2.left, f9, this.P);
            RectF rectF = this.f6478e;
            rectF.left = f11;
            rectF.top = f(this.f6487l, this.f6488m, f9, this.P);
            rectF.right = f(rect.right, rect2.right, f9, this.P);
            rectF.bottom = f(rect.bottom, rect2.bottom, f9, this.P);
            this.f6491p = f(this.f6489n, this.f6490o, f9, this.P);
            this.f6492q = f(this.f6487l, this.f6488m, f9, this.P);
            l(f9);
            f3.b bVar = z4.a.f11080b;
            this.f6471a0 = 1.0f - f(0.0f, 1.0f, 1.0f - f9, bVar);
            WeakHashMap weakHashMap = y0.f7923a;
            View view = this.f6470a;
            h0.k(view);
            this.f6473b0 = f(1.0f, 0.0f, f9, bVar);
            h0.k(view);
            ColorStateList colorStateList = this.f6486k;
            ColorStateList colorStateList2 = this.f6485j;
            TextPaint textPaint = this.N;
            textPaint.setColor(colorStateList != colorStateList2 ? a(f9, e(colorStateList2), e(this.f6486k)) : e(colorStateList));
            float f12 = this.V;
            float f13 = this.W;
            if (f12 != f13) {
                f12 = f(f13, f12, f9, bVar);
            }
            textPaint.setLetterSpacing(f12);
            this.H = f(0.0f, this.R, f9, null);
            this.I = f(0.0f, this.S, f9, null);
            this.J = f(0.0f, this.T, f9, null);
            int iA = a(f9, e(null), e(this.U));
            this.K = iA;
            textPaint.setShadowLayer(this.H, this.I, this.J, iA);
            h0.k(view);
        }
    }

    public final void l(float f9) {
        c(f9, false);
        WeakHashMap weakHashMap = y0.f7923a;
        h0.k(this.f6470a);
    }

    public final void m(Typeface typeface) {
        boolean z;
        boolean zJ = j(typeface);
        if (this.f6498w != typeface) {
            this.f6498w = typeface;
            Typeface typefaceT = c6.t(this.f6470a.getContext().getResources().getConfiguration(), typeface);
            this.f6497v = typefaceT;
            if (typefaceT == null) {
                typefaceT = this.f6498w;
            }
            this.f6496u = typefaceT;
            z = true;
        } else {
            z = false;
        }
        if (zJ || z) {
            h(false);
        }
    }
}
