package j;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f5333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t3 f5334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t3 f5335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t3 f5336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t3 f5337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t3 f5338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t3 f5339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t3 f5340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m1 f5341i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5342j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5343k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f5344l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5345m;

    public e1(TextView textView) {
        this.f5333a = textView;
        this.f5341i = new m1(textView);
    }

    public static t3 c(Context context, x xVar, int i9) {
        ColorStateList colorStateListI;
        synchronized (xVar) {
            colorStateListI = xVar.f5562a.i(context, i9);
        }
        if (colorStateListI == null) {
            return null;
        }
        t3 t3Var = new t3();
        t3Var.f5504b = true;
        t3Var.f5505c = colorStateListI;
        return t3Var;
    }

    public final void a(Drawable drawable, t3 t3Var) {
        if (drawable == null || t3Var == null) {
            return;
        }
        x.e(drawable, t3Var, this.f5333a.getDrawableState());
    }

    public final void b() {
        t3 t3Var = this.f5334b;
        TextView textView = this.f5333a;
        if (t3Var != null || this.f5335c != null || this.f5336d != null || this.f5337e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f5334b);
            a(compoundDrawables[1], this.f5335c);
            a(compoundDrawables[2], this.f5336d);
            a(compoundDrawables[3], this.f5337e);
        }
        if (this.f5338f == null && this.f5339g == null) {
            return;
        }
        Drawable[] drawableArrA = z0.a(textView);
        a(drawableArrA[0], this.f5338f);
        a(drawableArrA[2], this.f5339g);
    }

    public final ColorStateList d() {
        t3 t3Var = this.f5340h;
        if (t3Var != null) {
            return (ColorStateList) t3Var.f5505c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        t3 t3Var = this.f5340h;
        if (t3Var != null) {
            return (PorterDuff.Mode) t3Var.f5506d;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x0106  */
    /* JADX WARN: Code duplicated, block: B:51:0x0118  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f(AttributeSet attributeSet, int i9) {
        boolean zI;
        String strT;
        boolean z;
        ColorStateList colorStateListJ;
        ColorStateList colorStateListJ2;
        ColorStateList colorStateListJ3;
        String strT2;
        int i10;
        float fApplyDimension;
        Paint.FontMetricsInt fontMetricsInt;
        int i11;
        int resourceId;
        int i12;
        int i13;
        int i14;
        TextView textView = this.f5333a;
        Context context = textView.getContext();
        x xVarA = x.a();
        int[] iArr = c.a.f2360h;
        d.e eVarY = d.e.y(context, attributeSet, iArr, i9);
        r2.y0.o(textView, textView.getContext(), iArr, attributeSet, (TypedArray) eVarY.f3640u, i9);
        int iS = eVarY.s(0, -1);
        if (eVarY.v(3)) {
            this.f5334b = c(context, xVarA, eVarY.s(3, 0));
        }
        if (eVarY.v(1)) {
            this.f5335c = c(context, xVarA, eVarY.s(1, 0));
        }
        if (eVarY.v(4)) {
            this.f5336d = c(context, xVarA, eVarY.s(4, 0));
        }
        if (eVarY.v(2)) {
            this.f5337e = c(context, xVarA, eVarY.s(2, 0));
        }
        int i15 = Build.VERSION.SDK_INT;
        if (eVarY.v(5)) {
            this.f5338f = c(context, xVarA, eVarY.s(5, 0));
        }
        if (eVarY.v(6)) {
            this.f5339g = c(context, xVarA, eVarY.s(6, 0));
        }
        eVarY.z();
        boolean z8 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = c.a.f2376x;
        if (iS != -1) {
            d.e eVar = new d.e(context, context.obtainStyledAttributes(iS, iArr2));
            if (z8 || !eVar.v(14)) {
                zI = false;
                z = false;
            } else {
                zI = eVar.i(14, false);
                z = true;
            }
            m(context, eVar);
            if (i15 < 23) {
                if (eVar.v(3)) {
                    colorStateListJ = eVar.j(3);
                    i13 = 4;
                } else {
                    i13 = 4;
                    colorStateListJ = null;
                }
                if (eVar.v(i13)) {
                    colorStateListJ2 = eVar.j(i13);
                    i14 = 5;
                } else {
                    i14 = 5;
                    colorStateListJ2 = null;
                }
                colorStateListJ3 = eVar.v(i14) ? eVar.j(i14) : null;
                if (eVar.v(15)) {
                    strT = eVar.t(15);
                    i12 = 26;
                } else {
                    i12 = 26;
                    strT = null;
                }
                if (i15 >= i12 || !eVar.v(13)) {
                    strT2 = null;
                } else {
                    strT2 = eVar.t(13);
                }
                eVar.z();
            } else {
                colorStateListJ = null;
                colorStateListJ2 = null;
            }
            if (eVar.v(15)) {
                strT = eVar.t(15);
                i12 = 26;
            } else {
                i12 = 26;
                strT = null;
            }
            if (i15 >= i12) {
                strT2 = null;
            } else {
                strT2 = null;
            }
            eVar.z();
        } else {
            zI = false;
            strT = null;
            z = false;
            colorStateListJ = null;
            colorStateListJ2 = null;
            colorStateListJ3 = null;
            strT2 = null;
        }
        d.e eVar2 = new d.e(context, context.obtainStyledAttributes(attributeSet, iArr2, i9, 0));
        if (!z8 && eVar2.v(14)) {
            zI = eVar2.i(14, false);
            z = true;
        }
        if (i15 < 23) {
            if (eVar2.v(3)) {
                colorStateListJ = eVar2.j(3);
            }
            if (eVar2.v(4)) {
                colorStateListJ2 = eVar2.j(4);
            }
            if (eVar2.v(5)) {
                colorStateListJ3 = eVar2.j(5);
            }
        }
        ColorStateList colorStateList = colorStateListJ;
        ColorStateList colorStateList2 = colorStateListJ2;
        ColorStateList colorStateList3 = colorStateListJ3;
        if (eVar2.v(15)) {
            strT = eVar2.t(15);
        }
        if (i15 >= 26 && eVar2.v(13)) {
            strT2 = eVar2.t(13);
        }
        String str = strT2;
        if (i15 >= 28 && eVar2.v(0) && eVar2.l(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m(context, eVar2);
        eVar2.z();
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        if (colorStateList2 != null) {
            textView.setHintTextColor(colorStateList2);
        }
        if (colorStateList3 != null) {
            textView.setLinkTextColor(colorStateList3);
        }
        if (!z8 && z) {
            textView.setAllCaps(zI);
        }
        Typeface typeface = this.f5344l;
        if (typeface != null) {
            if (this.f5343k == -1) {
                textView.setTypeface(typeface, this.f5342j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str != null) {
            c1.d(textView, str);
        }
        if (strT != null) {
            if (i15 >= 24) {
                b1.b(textView, b1.a(strT));
            } else {
                z0.c(textView, a1.a(strT.split(",")[0]));
            }
        }
        int[] iArr3 = c.a.f2361i;
        m1 m1Var = this.f5341i;
        Context context2 = m1Var.f5423j;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr3, i9, 0);
        TextView textView2 = m1Var.f5422i;
        r2.y0.o(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes, i9);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            m1Var.f5414a = typedArrayObtainStyledAttributes.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(4) ? typedArrayObtainStyledAttributes.getDimension(4, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            fApplyDimension = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
            i10 = 1;
        } else {
            i10 = 1;
            fApplyDimension = -1.0f;
        }
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(i10) ? typedArrayObtainStyledAttributes.getDimension(i10, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i16 = 0; i16 < length; i16++) {
                    iArr4[i16] = typedArrayObtainTypedArray.getDimensionPixelSize(i16, -1);
                }
                m1Var.f5419f = m1.b(iArr4);
                m1Var.i();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!m1Var.j()) {
            m1Var.f5414a = 0;
        } else if (m1Var.f5414a == 1) {
            if (!m1Var.f5420g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (fApplyDimension == -1.0f) {
                    i11 = 2;
                    fApplyDimension = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i11 = 2;
                }
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(i11, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m1Var.k(fApplyDimension, dimension2, dimension);
            }
            m1Var.h();
        }
        if (v2.b.f9140r && m1Var.f5414a != 0) {
            int[] iArr5 = m1Var.f5419f;
            if (iArr5.length > 0) {
                if (c1.a(textView) != -1.0f) {
                    c1.b(textView, Math.round(m1Var.f5417d), Math.round(m1Var.f5418e), Math.round(m1Var.f5416c), 0);
                } else {
                    c1.c(textView, iArr5, 0);
                }
            }
        }
        d.e eVar3 = new d.e(context, context.obtainStyledAttributes(attributeSet, iArr3));
        int iS2 = eVar3.s(8, -1);
        Drawable drawableB = iS2 != -1 ? xVarA.b(context, iS2) : null;
        int iS3 = eVar3.s(13, -1);
        Drawable drawableB2 = iS3 != -1 ? xVarA.b(context, iS3) : null;
        int iS4 = eVar3.s(9, -1);
        Drawable drawableB3 = iS4 != -1 ? xVarA.b(context, iS4) : null;
        int iS5 = eVar3.s(6, -1);
        Drawable drawableB4 = iS5 != -1 ? xVarA.b(context, iS5) : null;
        int iS6 = eVar3.s(10, -1);
        Drawable drawableB5 = iS6 != -1 ? xVarA.b(context, iS6) : null;
        int iS7 = eVar3.s(7, -1);
        Drawable drawableB6 = iS7 != -1 ? xVarA.b(context, iS7) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] drawableArrA = z0.a(textView);
            if (drawableB5 == null) {
                drawableB5 = drawableArrA[0];
            }
            if (drawableB2 == null) {
                drawableB2 = drawableArrA[1];
            }
            if (drawableB6 == null) {
                drawableB6 = drawableArrA[2];
            }
            if (drawableB4 == null) {
                drawableB4 = drawableArrA[3];
            }
            z0.b(textView, drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] drawableArrA2 = z0.a(textView);
            Drawable drawable = drawableArrA2[0];
            if (drawable == null && drawableArrA2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = drawableArrA2[1];
                }
                Drawable drawable2 = drawableArrA2[2];
                if (drawableB4 == null) {
                    drawableB4 = drawableArrA2[3];
                }
                z0.b(textView, drawable, drawableB2, drawable2, drawableB4);
            }
        }
        if (eVar3.v(11)) {
            ColorStateList colorStateListJ4 = eVar3.j(11);
            if (Build.VERSION.SDK_INT >= 24) {
                v2.r.f(textView, colorStateListJ4);
            } else if (textView instanceof v2.x) {
                ((v2.x) textView).setSupportCompoundDrawablesTintList(colorStateListJ4);
            }
        }
        if (eVar3.v(12)) {
            fontMetricsInt = null;
            PorterDuff.Mode modeC = t1.c(eVar3.q(12, -1), null);
            if (Build.VERSION.SDK_INT >= 24) {
                v2.r.g(textView, modeC);
            } else if (textView instanceof v2.x) {
                ((v2.x) textView).setSupportCompoundDrawablesTintMode(modeC);
            }
        } else {
            fontMetricsInt = null;
        }
        int iL = eVar3.l(15, -1);
        int iL2 = eVar3.l(18, -1);
        int iL3 = eVar3.l(19, -1);
        eVar3.z();
        if (iL != -1) {
            q4.a.x0(textView, iL);
        }
        if (iL2 != -1) {
            q4.a.y0(textView, iL2);
        }
        if (iL3 != -1) {
            s4.h.m(iL3);
            int fontMetricsInt2 = textView.getPaint().getFontMetricsInt(fontMetricsInt);
            if (iL3 != fontMetricsInt2) {
                textView.setLineSpacing(iL3 - fontMetricsInt2, 1.0f);
            }
        }
    }

    public final void g(Context context, int i9) {
        String strT;
        ColorStateList colorStateListJ;
        ColorStateList colorStateListJ2;
        ColorStateList colorStateListJ3;
        d.e eVar = new d.e(context, context.obtainStyledAttributes(i9, c.a.f2376x));
        boolean zV = eVar.v(14);
        TextView textView = this.f5333a;
        if (zV) {
            textView.setAllCaps(eVar.i(14, false));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 23) {
            if (eVar.v(3) && (colorStateListJ3 = eVar.j(3)) != null) {
                textView.setTextColor(colorStateListJ3);
            }
            if (eVar.v(5) && (colorStateListJ2 = eVar.j(5)) != null) {
                textView.setLinkTextColor(colorStateListJ2);
            }
            if (eVar.v(4) && (colorStateListJ = eVar.j(4)) != null) {
                textView.setHintTextColor(colorStateListJ);
            }
        }
        if (eVar.v(0) && eVar.l(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m(context, eVar);
        if (i10 >= 26 && eVar.v(13) && (strT = eVar.t(13)) != null) {
            c1.d(textView, strT);
        }
        eVar.z();
        Typeface typeface = this.f5344l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f5342j);
        }
    }

    public final void h(int i9, int i10, int i11, int i12) {
        m1 m1Var = this.f5341i;
        if (m1Var.j()) {
            DisplayMetrics displayMetrics = m1Var.f5423j.getResources().getDisplayMetrics();
            m1Var.k(TypedValue.applyDimension(i12, i9, displayMetrics), TypedValue.applyDimension(i12, i10, displayMetrics), TypedValue.applyDimension(i12, i11, displayMetrics));
            if (m1Var.h()) {
                m1Var.a();
            }
        }
    }

    public final void i(int[] iArr, int i9) {
        m1 m1Var = this.f5341i;
        if (m1Var.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i9 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = m1Var.f5423j.getResources().getDisplayMetrics();
                    for (int i10 = 0; i10 < length; i10++) {
                        iArrCopyOf[i10] = Math.round(TypedValue.applyDimension(i9, iArr[i10], displayMetrics));
                    }
                }
                m1Var.f5419f = m1.b(iArrCopyOf);
                if (!m1Var.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                m1Var.f5420g = false;
            }
            if (m1Var.h()) {
                m1Var.a();
            }
        }
    }

    public final void j(int i9) {
        m1 m1Var = this.f5341i;
        if (m1Var.j()) {
            if (i9 == 0) {
                m1Var.f5414a = 0;
                m1Var.f5417d = -1.0f;
                m1Var.f5418e = -1.0f;
                m1Var.f5416c = -1.0f;
                m1Var.f5419f = new int[0];
                m1Var.f5415b = false;
                return;
            }
            if (i9 != 1) {
                throw new IllegalArgumentException(a2.a.k("Unknown auto-size text type: ", i9));
            }
            DisplayMetrics displayMetrics = m1Var.f5423j.getResources().getDisplayMetrics();
            m1Var.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (m1Var.h()) {
                m1Var.a();
            }
        }
    }

    public final void k(ColorStateList colorStateList) {
        if (this.f5340h == null) {
            this.f5340h = new t3();
        }
        t3 t3Var = this.f5340h;
        t3Var.f5505c = colorStateList;
        t3Var.f5504b = colorStateList != null;
        this.f5334b = t3Var;
        this.f5335c = t3Var;
        this.f5336d = t3Var;
        this.f5337e = t3Var;
        this.f5338f = t3Var;
        this.f5339g = t3Var;
    }

    public final void l(PorterDuff.Mode mode) {
        if (this.f5340h == null) {
            this.f5340h = new t3();
        }
        t3 t3Var = this.f5340h;
        t3Var.f5506d = mode;
        t3Var.f5503a = mode != null;
        this.f5334b = t3Var;
        this.f5335c = t3Var;
        this.f5336d = t3Var;
        this.f5337e = t3Var;
        this.f5338f = t3Var;
        this.f5339g = t3Var;
    }

    public final void m(Context context, d.e eVar) {
        String strT;
        Typeface typefaceCreate;
        Typeface typeface;
        this.f5342j = eVar.q(2, this.f5342j);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            int iQ = eVar.q(11, -1);
            this.f5343k = iQ;
            if (iQ != -1) {
                this.f5342j &= 2;
            }
        }
        if (!eVar.v(10) && !eVar.v(12)) {
            if (eVar.v(1)) {
                this.f5345m = false;
                int iQ2 = eVar.q(1, 1);
                if (iQ2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (iQ2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (iQ2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.f5344l = typeface;
                return;
            }
            return;
        }
        this.f5344l = null;
        int i10 = eVar.v(12) ? 12 : 10;
        int i11 = this.f5343k;
        int i12 = this.f5342j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceP = eVar.p(i10, this.f5342j, new x0(this, i11, i12, new WeakReference(this.f5333a)));
                if (typefaceP != null) {
                    if (i9 >= 28 && this.f5343k != -1) {
                        typefaceP = d1.a(Typeface.create(typefaceP, 0), this.f5343k, (this.f5342j & 2) != 0);
                    }
                    this.f5344l = typefaceP;
                }
                this.f5345m = this.f5344l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f5344l != null || (strT = eVar.t(i10)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f5343k == -1) {
            typefaceCreate = Typeface.create(strT, this.f5342j);
        } else {
            typefaceCreate = d1.a(Typeface.create(strT, 0), this.f5343k, (this.f5342j & 2) != 0);
        }
        this.f5344l = typefaceCreate;
    }
}
