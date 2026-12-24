package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import d.e;
import g6.j;
import i8.d;
import i8.l;
import j.f1;
import j.t1;
import j.u2;
import j.y2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import m5.b;
import m5.c;
import r2.h0;
import r2.i0;
import r2.k0;
import r2.m;
import r2.p0;
import r2.y0;
import s5.f;
import s5.g;
import s5.k;
import v2.q;
import v5.i;
import v5.n;
import v5.o;
import v5.r;
import v5.s;
import v5.v;
import v5.w;
import v5.x;
import v5.y;
import v5.z;
import w4.c6;
import w5.a;
import y3.h;
import y3.u;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    public static final int[][] Q0 = {new int[]{R.attr.state_pressed}, new int[0]};
    public int A;
    public int A0;
    public final s B;
    public int B0;
    public boolean C;
    public int C0;
    public int D;
    public ColorStateList D0;
    public boolean E;
    public int E0;
    public y F;
    public int F0;
    public f1 G;
    public int G0;
    public int H;
    public int H0;
    public int I;
    public int I0;
    public CharSequence J;
    public boolean J0;
    public boolean K;
    public final b K0;
    public f1 L;
    public boolean L0;
    public ColorStateList M;
    public boolean M0;
    public int N;
    public ValueAnimator N0;
    public h O;
    public boolean O0;
    public h P;
    public boolean P0;
    public ColorStateList Q;
    public ColorStateList R;
    public boolean S;
    public CharSequence T;
    public boolean U;
    public g V;
    public g W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public StateListDrawable f3446a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f3447b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public g f3448c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public g f3449d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public k f3450e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f3451f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int f3452g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f3453h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f3454i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f3455j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f3456k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f3457l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f3458m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f3459n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final Rect f3460o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final Rect f3461p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final RectF f3462q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Typeface f3463r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final FrameLayout f3464s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public ColorDrawable f3465s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final v f3466t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f3467t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final o f3468u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final LinkedHashSet f3469u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public EditText f3470v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public ColorDrawable f3471v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f3472w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f3473w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f3474x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public Drawable f3475x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3476y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public ColorStateList f3477y0;
    public int z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public ColorStateList f3478z0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v30 */
    public TextInputLayout(Context context, AttributeSet attributeSet) {
        int colorForState;
        ?? r8;
        super(a.a(context, attributeSet, com.nezukosamp.game.R.attr.textInputStyle, com.nezukosamp.game.R.style.Widget_Design_TextInputLayout), attributeSet, com.nezukosamp.game.R.attr.textInputStyle);
        this.f3474x = -1;
        this.f3476y = -1;
        this.z = -1;
        this.A = -1;
        this.B = new s(this);
        this.F = new j(3);
        this.f3460o0 = new Rect();
        this.f3461p0 = new Rect();
        this.f3462q0 = new RectF();
        this.f3469u0 = new LinkedHashSet();
        b bVar = new b(this);
        this.K0 = bVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f3464s = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = z4.a.f11079a;
        bVar.Q = linearInterpolator;
        bVar.h(false);
        bVar.P = linearInterpolator;
        bVar.h(false);
        if (bVar.f6482g != 8388659) {
            bVar.f6482g = 8388659;
            bVar.h(false);
        }
        int[] iArr = y4.a.G;
        m5.k.a(context2, attributeSet, com.nezukosamp.game.R.attr.textInputStyle, com.nezukosamp.game.R.style.Widget_Design_TextInputLayout);
        m5.k.b(context2, attributeSet, iArr, com.nezukosamp.game.R.attr.textInputStyle, com.nezukosamp.game.R.style.Widget_Design_TextInputLayout, 22, 20, 38, 43, 47);
        e eVar = new e(context2, context2.obtainStyledAttributes(attributeSet, iArr, com.nezukosamp.game.R.attr.textInputStyle, com.nezukosamp.game.R.style.Widget_Design_TextInputLayout));
        v vVar = new v(this, eVar);
        this.f3466t = vVar;
        this.S = eVar.i(46, true);
        setHint(eVar.u(4));
        this.M0 = eVar.i(45, true);
        this.L0 = eVar.i(40, true);
        if (eVar.v(6)) {
            setMinEms(eVar.q(6, -1));
        } else if (eVar.v(3)) {
            setMinWidth(eVar.l(3, -1));
        }
        if (eVar.v(5)) {
            setMaxEms(eVar.q(5, -1));
        } else if (eVar.v(2)) {
            setMaxWidth(eVar.l(2, -1));
        }
        this.f3450e0 = k.b(context2, attributeSet, com.nezukosamp.game.R.attr.textInputStyle, com.nezukosamp.game.R.style.Widget_Design_TextInputLayout).a();
        this.f3452g0 = context2.getResources().getDimensionPixelOffset(com.nezukosamp.game.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f3454i0 = eVar.k(9, 0);
        this.f3456k0 = eVar.l(16, context2.getResources().getDimensionPixelSize(com.nezukosamp.game.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f3457l0 = eVar.l(17, context2.getResources().getDimensionPixelSize(com.nezukosamp.game.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f3455j0 = this.f3456k0;
        float dimension = ((TypedArray) eVar.f3640u).getDimension(13, -1.0f);
        float dimension2 = ((TypedArray) eVar.f3640u).getDimension(12, -1.0f);
        float dimension3 = ((TypedArray) eVar.f3640u).getDimension(10, -1.0f);
        float dimension4 = ((TypedArray) eVar.f3640u).getDimension(11, -1.0f);
        s5.j jVarE = this.f3450e0.e();
        if (dimension >= 0.0f) {
            jVarE.f8539e = new s5.a(dimension);
        }
        if (dimension2 >= 0.0f) {
            jVarE.f8540f = new s5.a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            jVarE.f8541g = new s5.a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            jVarE.f8542h = new s5.a(dimension4);
        }
        this.f3450e0 = jVarE.a();
        ColorStateList colorStateListM = c6.m(context2, eVar, 7);
        if (colorStateListM != null) {
            int defaultColor = colorStateListM.getDefaultColor();
            this.E0 = defaultColor;
            this.f3459n0 = defaultColor;
            if (colorStateListM.isStateful()) {
                this.F0 = colorStateListM.getColorForState(new int[]{-16842910}, -1);
                this.G0 = colorStateListM.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                colorForState = colorStateListM.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.G0 = this.E0;
                ColorStateList colorStateListC = i2.h.c(context2, com.nezukosamp.game.R.color.mtrl_filled_background_color);
                this.F0 = colorStateListC.getColorForState(new int[]{-16842910}, -1);
                colorForState = colorStateListC.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            colorForState = 0;
            this.f3459n0 = 0;
            this.E0 = 0;
            this.F0 = 0;
            this.G0 = 0;
        }
        this.H0 = colorForState;
        if (eVar.v(1)) {
            ColorStateList colorStateListJ = eVar.j(1);
            this.f3478z0 = colorStateListJ;
            this.f3477y0 = colorStateListJ;
        }
        ColorStateList colorStateListM2 = c6.m(context2, eVar, 14);
        this.C0 = ((TypedArray) eVar.f3640u).getColor(14, 0);
        this.A0 = i2.h.b(context2, com.nezukosamp.game.R.color.mtrl_textinput_default_box_stroke_color);
        this.I0 = i2.h.b(context2, com.nezukosamp.game.R.color.mtrl_textinput_disabled_color);
        this.B0 = i2.h.b(context2, com.nezukosamp.game.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListM2 != null) {
            setBoxStrokeColorStateList(colorStateListM2);
        }
        if (eVar.v(15)) {
            setBoxStrokeErrorColor(c6.m(context2, eVar, 15));
        }
        if (eVar.s(47, -1) != -1) {
            r8 = 0;
            setHintTextAppearance(eVar.s(47, 0));
        } else {
            r8 = 0;
        }
        int iS = eVar.s(38, r8);
        CharSequence charSequenceU = eVar.u(33);
        int iQ = eVar.q(32, 1);
        boolean zI = eVar.i(34, r8);
        int iS2 = eVar.s(43, r8);
        boolean zI2 = eVar.i(42, r8);
        CharSequence charSequenceU2 = eVar.u(41);
        int iS3 = eVar.s(55, r8);
        CharSequence charSequenceU3 = eVar.u(54);
        boolean zI3 = eVar.i(18, r8);
        setCounterMaxLength(eVar.q(19, -1));
        this.I = eVar.s(22, 0);
        this.H = eVar.s(20, 0);
        setBoxBackgroundMode(eVar.q(8, 0));
        setErrorContentDescription(charSequenceU);
        setErrorAccessibilityLiveRegion(iQ);
        setCounterOverflowTextAppearance(this.H);
        setHelperTextTextAppearance(iS2);
        setErrorTextAppearance(iS);
        setCounterTextAppearance(this.I);
        setPlaceholderText(charSequenceU3);
        setPlaceholderTextAppearance(iS3);
        if (eVar.v(39)) {
            setErrorTextColor(eVar.j(39));
        }
        if (eVar.v(44)) {
            setHelperTextColor(eVar.j(44));
        }
        if (eVar.v(48)) {
            setHintTextColor(eVar.j(48));
        }
        if (eVar.v(23)) {
            setCounterTextColor(eVar.j(23));
        }
        if (eVar.v(21)) {
            setCounterOverflowTextColor(eVar.j(21));
        }
        if (eVar.v(56)) {
            setPlaceholderTextColor(eVar.j(56));
        }
        o oVar = new o(this, eVar);
        this.f3468u = oVar;
        boolean zI4 = eVar.i(0, true);
        eVar.z();
        h0.s(this, 2);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26 && i9 >= 26) {
            p0.l(this, 1);
        }
        frameLayout.addView(vVar);
        frameLayout.addView(oVar);
        addView(frameLayout);
        setEnabled(zI4);
        setHelperTextEnabled(zI2);
        setErrorEnabled(zI);
        setCounterEnabled(zI3);
        setHelperText(charSequenceU2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f3470v;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.V;
        }
        int iA = d.A(this.f3470v, com.nezukosamp.game.R.attr.colorControlHighlight);
        int i9 = this.f3453h0;
        int[][] iArr = Q0;
        if (i9 != 2) {
            if (i9 != 1) {
                return null;
            }
            g gVar = this.V;
            int i10 = this.f3459n0;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{d.J(0.1f, iA, i10), i10}), gVar, gVar);
        }
        Context context = getContext();
        g gVar2 = this.V;
        TypedValue typedValueH0 = v4.d.h0(com.nezukosamp.game.R.attr.colorSurface, context, "TextInputLayout");
        int i11 = typedValueH0.resourceId;
        int iB = i11 != 0 ? i2.h.b(context, i11) : typedValueH0.data;
        g gVar3 = new g(gVar2.f8527s.f8506a);
        int iJ = d.J(0.1f, iA, iB);
        gVar3.m(new ColorStateList(iArr, new int[]{iJ, 0}));
        gVar3.setTint(iB);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iJ, iB});
        g gVar4 = new g(gVar2.f8527s.f8506a);
        gVar4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar3, gVar4), gVar2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f3446a0 == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f3446a0 = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f3446a0.addState(new int[0], f(false));
        }
        return this.f3446a0;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.W == null) {
            this.W = f(true);
        }
        return this.W;
    }

    public static void k(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = viewGroup.getChildAt(i9);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f3470v != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f3470v = editText;
        int i9 = this.f3474x;
        if (i9 != -1) {
            setMinEms(i9);
        } else {
            setMinWidth(this.z);
        }
        int i10 = this.f3476y;
        if (i10 != -1) {
            setMaxEms(i10);
        } else {
            setMaxWidth(this.A);
        }
        this.f3447b0 = false;
        i();
        setTextInputAccessibilityDelegate(new x(this));
        Typeface typeface = this.f3470v.getTypeface();
        b bVar = this.K0;
        bVar.m(typeface);
        float textSize = this.f3470v.getTextSize();
        if (bVar.f6483h != textSize) {
            bVar.f6483h = textSize;
            bVar.h(false);
        }
        float letterSpacing = this.f3470v.getLetterSpacing();
        if (bVar.W != letterSpacing) {
            bVar.W = letterSpacing;
            bVar.h(false);
        }
        int gravity = this.f3470v.getGravity();
        int i11 = (gravity & (-113)) | 48;
        if (bVar.f6482g != i11) {
            bVar.f6482g = i11;
            bVar.h(false);
        }
        if (bVar.f6480f != gravity) {
            bVar.f6480f = gravity;
            bVar.h(false);
        }
        this.f3470v.addTextChangedListener(new y2(this, 1));
        if (this.f3477y0 == null) {
            this.f3477y0 = this.f3470v.getHintTextColors();
        }
        if (this.S) {
            if (TextUtils.isEmpty(this.T)) {
                CharSequence hint = this.f3470v.getHint();
                this.f3472w = hint;
                setHint(hint);
                this.f3470v.setHint((CharSequence) null);
            }
            this.U = true;
        }
        if (this.G != null) {
            n(this.f3470v.getText());
        }
        q();
        this.B.b();
        this.f3466t.bringToFront();
        o oVar = this.f3468u;
        oVar.bringToFront();
        Iterator it = this.f3469u0.iterator();
        while (it.hasNext()) {
            ((n) it.next()).a(this);
        }
        oVar.l();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        t(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.T)) {
            return;
        }
        this.T = charSequence;
        b bVar = this.K0;
        if (charSequence == null || !TextUtils.equals(bVar.A, charSequence)) {
            bVar.A = charSequence;
            bVar.B = null;
            Bitmap bitmap = bVar.E;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.E = null;
            }
            bVar.h(false);
        }
        if (this.J0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.K == z) {
            return;
        }
        if (z) {
            f1 f1Var = this.L;
            if (f1Var != null) {
                this.f3464s.addView(f1Var);
                this.L.setVisibility(0);
            }
        } else {
            f1 f1Var2 = this.L;
            if (f1Var2 != null) {
                f1Var2.setVisibility(8);
            }
            this.L = null;
        }
        this.K = z;
    }

    public final void a(float f9) {
        b bVar = this.K0;
        if (bVar.f6472b == f9) {
            return;
        }
        int i9 = 1;
        if (this.N0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.N0 = valueAnimator;
            valueAnimator.setInterpolator(d.W(getContext(), com.nezukosamp.game.R.attr.motionEasingEmphasizedInterpolator, z4.a.f11080b));
            this.N0.setDuration(d.V(getContext(), com.nezukosamp.game.R.attr.motionDurationMedium4, 167));
            this.N0.addUpdateListener(new c5.a(i9, this));
        }
        this.N0.setFloatValues(bVar.f6472b, f9);
        this.N0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i9, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f3464s;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        s();
        setEditText((EditText) view);
    }

    public final void b() {
        int i9;
        int i10;
        g gVar = this.V;
        if (gVar == null) {
            return;
        }
        k kVar = gVar.f8527s.f8506a;
        k kVar2 = this.f3450e0;
        if (kVar != kVar2) {
            gVar.setShapeAppearanceModel(kVar2);
        }
        if (this.f3453h0 == 2 && (i9 = this.f3455j0) > -1 && (i10 = this.f3458m0) != 0) {
            g gVar2 = this.V;
            gVar2.f8527s.f8516k = i9;
            gVar2.invalidateSelf();
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i10);
            f fVar = gVar2.f8527s;
            if (fVar.f8509d != colorStateListValueOf) {
                fVar.f8509d = colorStateListValueOf;
                gVar2.onStateChange(gVar2.getState());
            }
        }
        int iC = this.f3459n0;
        if (this.f3453h0 == 1) {
            iC = k2.a.c(this.f3459n0, d.z(getContext(), com.nezukosamp.game.R.attr.colorSurface, 0));
        }
        this.f3459n0 = iC;
        this.V.m(ColorStateList.valueOf(iC));
        g gVar3 = this.f3448c0;
        if (gVar3 != null && this.f3449d0 != null) {
            if (this.f3455j0 > -1 && this.f3458m0 != 0) {
                gVar3.m(ColorStateList.valueOf(this.f3470v.isFocused() ? this.A0 : this.f3458m0));
                this.f3449d0.m(ColorStateList.valueOf(this.f3458m0));
            }
            invalidate();
        }
        r();
    }

    public final int c() {
        float fD;
        if (!this.S) {
            return 0;
        }
        int i9 = this.f3453h0;
        b bVar = this.K0;
        if (i9 == 0) {
            fD = bVar.d();
        } else {
            if (i9 != 2) {
                return 0;
            }
            fD = bVar.d() / 2.0f;
        }
        return (int) fD;
    }

    public final h d() {
        h hVar = new h();
        hVar.P = 3;
        hVar.f10800u = d.V(getContext(), com.nezukosamp.game.R.attr.motionDurationShort2, 87);
        hVar.f10801v = d.W(getContext(), com.nezukosamp.game.R.attr.motionEasingLinearInterpolator, z4.a.f11079a);
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i9) {
        EditText editText = this.f3470v;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i9);
            return;
        }
        if (this.f3472w != null) {
            boolean z = this.U;
            this.U = false;
            CharSequence hint = editText.getHint();
            this.f3470v.setHint(this.f3472w);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i9);
                return;
            } finally {
                this.f3470v.setHint(hint);
                this.U = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i9);
        onProvideAutofillVirtualStructure(viewStructure, i9);
        FrameLayout frameLayout = this.f3464s;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i10 = 0; i10 < frameLayout.getChildCount(); i10++) {
            View childAt = frameLayout.getChildAt(i10);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i10);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i9);
            if (childAt == this.f3470v) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.P0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.P0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        g gVar;
        int i9;
        super.draw(canvas);
        boolean z = this.S;
        b bVar = this.K0;
        if (z) {
            bVar.getClass();
            int iSave = canvas.save();
            if (bVar.B != null) {
                RectF rectF = bVar.f6478e;
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    TextPaint textPaint = bVar.N;
                    textPaint.setTextSize(bVar.G);
                    float f9 = bVar.f6491p;
                    float f10 = bVar.f6492q;
                    float f11 = bVar.F;
                    if (f11 != 1.0f) {
                        canvas.scale(f11, f11, f9, f10);
                    }
                    if (bVar.f6477d0 <= 1 || bVar.C) {
                        canvas.translate(f9, f10);
                        bVar.Y.draw(canvas);
                    } else {
                        float lineStart = bVar.f6491p - bVar.Y.getLineStart(0);
                        int alpha = textPaint.getAlpha();
                        canvas.translate(lineStart, f10);
                        float f12 = alpha;
                        textPaint.setAlpha((int) (bVar.f6473b0 * f12));
                        int i10 = Build.VERSION.SDK_INT;
                        if (i10 >= 31) {
                            textPaint.setShadowLayer(bVar.H, bVar.I, bVar.J, d.m(bVar.K, textPaint.getAlpha()));
                        }
                        bVar.Y.draw(canvas);
                        textPaint.setAlpha((int) (bVar.f6471a0 * f12));
                        if (i10 >= 31) {
                            textPaint.setShadowLayer(bVar.H, bVar.I, bVar.J, d.m(bVar.K, textPaint.getAlpha()));
                        }
                        int lineBaseline = bVar.Y.getLineBaseline(0);
                        CharSequence charSequence = bVar.f6475c0;
                        float f13 = lineBaseline;
                        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f13, textPaint);
                        if (i10 >= 31) {
                            textPaint.setShadowLayer(bVar.H, bVar.I, bVar.J, bVar.K);
                        }
                        String strTrim = bVar.f6475c0.toString().trim();
                        if (strTrim.endsWith("…")) {
                            i9 = 0;
                            strTrim = strTrim.substring(0, strTrim.length() - 1);
                        } else {
                            i9 = 0;
                        }
                        String str = strTrim;
                        textPaint.setAlpha(alpha);
                        canvas.drawText(str, 0, Math.min(bVar.Y.getLineEnd(i9), str.length()), 0.0f, f13, (Paint) textPaint);
                    }
                    canvas.restoreToCount(iSave);
                }
            }
        }
        if (this.f3449d0 == null || (gVar = this.f3448c0) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.f3470v.isFocused()) {
            Rect bounds = this.f3449d0.getBounds();
            Rect bounds2 = this.f3448c0.getBounds();
            float f14 = bVar.f6472b;
            int iCenterX = bounds2.centerX();
            bounds.left = z4.a.c(f14, iCenterX, bounds2.left);
            bounds.right = z4.a.c(f14, iCenterX, bounds2.right);
            this.f3449d0.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        if (this.O0) {
            return;
        }
        this.O0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        b bVar = this.K0;
        if (bVar != null) {
            bVar.L = drawableState;
            ColorStateList colorStateList2 = bVar.f6486k;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = bVar.f6485j) == null || !colorStateList.isStateful())) {
                z = false;
            } else {
                bVar.h(false);
                z = true;
            }
        } else {
            z = false;
        }
        if (this.f3470v != null) {
            WeakHashMap weakHashMap = y0.f7923a;
            t(k0.c(this) && isEnabled(), false);
        }
        q();
        w();
        if (z) {
            invalidate();
        }
        this.O0 = false;
    }

    public final boolean e() {
        return this.S && !TextUtils.isEmpty(this.T) && (this.V instanceof i);
    }

    public final g f(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.nezukosamp.game.R.dimen.mtrl_shape_corner_size_small_component);
        float f9 = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f3470v;
        float popupElevation = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.nezukosamp.game.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.nezukosamp.game.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        s5.i iVar = new s5.i();
        s5.i iVar2 = new s5.i();
        s5.i iVar3 = new s5.i();
        s5.i iVar4 = new s5.i();
        s5.e eVarH = c6.h();
        s5.e eVarH2 = c6.h();
        s5.e eVarH3 = c6.h();
        s5.e eVarH4 = c6.h();
        s5.a aVar = new s5.a(f9);
        s5.a aVar2 = new s5.a(f9);
        s5.a aVar3 = new s5.a(dimensionPixelOffset);
        s5.a aVar4 = new s5.a(dimensionPixelOffset);
        k kVar = new k();
        kVar.f8547a = iVar;
        kVar.f8548b = iVar2;
        kVar.f8549c = iVar3;
        kVar.f8550d = iVar4;
        kVar.f8551e = aVar;
        kVar.f8552f = aVar2;
        kVar.f8553g = aVar4;
        kVar.f8554h = aVar3;
        kVar.f8555i = eVarH;
        kVar.f8556j = eVarH2;
        kVar.f8557k = eVarH3;
        kVar.f8558l = eVarH4;
        Context context = getContext();
        Paint paint = g.O;
        TypedValue typedValueH0 = v4.d.h0(com.nezukosamp.game.R.attr.colorSurface, context, g.class.getSimpleName());
        int i9 = typedValueH0.resourceId;
        int iB = i9 != 0 ? i2.h.b(context, i9) : typedValueH0.data;
        g gVar = new g();
        gVar.j(context);
        gVar.m(ColorStateList.valueOf(iB));
        gVar.l(popupElevation);
        gVar.setShapeAppearanceModel(kVar);
        f fVar = gVar.f8527s;
        if (fVar.f8513h == null) {
            fVar.f8513h = new Rect();
        }
        gVar.f8527s.f8513h.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        gVar.invalidateSelf();
        return gVar;
    }

    public final int g(int i9, boolean z) {
        int compoundPaddingLeft = this.f3470v.getCompoundPaddingLeft() + i9;
        return (getPrefixText() == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth()) + getPrefixTextView().getPaddingLeft();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f3470v;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public g getBoxBackground() {
        int i9 = this.f3453h0;
        if (i9 == 1 || i9 == 2) {
            return this.V;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f3459n0;
    }

    public int getBoxBackgroundMode() {
        return this.f3453h0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f3454i0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zP = v4.d.P(this);
        return (zP ? this.f3450e0.f8554h : this.f3450e0.f8553g).a(this.f3462q0);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zP = v4.d.P(this);
        return (zP ? this.f3450e0.f8553g : this.f3450e0.f8554h).a(this.f3462q0);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zP = v4.d.P(this);
        return (zP ? this.f3450e0.f8551e : this.f3450e0.f8552f).a(this.f3462q0);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zP = v4.d.P(this);
        return (zP ? this.f3450e0.f8552f : this.f3450e0.f8551e).a(this.f3462q0);
    }

    public int getBoxStrokeColor() {
        return this.C0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.D0;
    }

    public int getBoxStrokeWidth() {
        return this.f3456k0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f3457l0;
    }

    public int getCounterMaxLength() {
        return this.D;
    }

    public CharSequence getCounterOverflowDescription() {
        f1 f1Var;
        if (this.C && this.E && (f1Var = this.G) != null) {
            return f1Var.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.R;
    }

    public ColorStateList getCounterTextColor() {
        return this.Q;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f3477y0;
    }

    public EditText getEditText() {
        return this.f3470v;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f3468u.f9204y.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f3468u.f9204y.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f3468u.E;
    }

    public int getEndIconMode() {
        return this.f3468u.A;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f3468u.F;
    }

    public CheckableImageButton getEndIconView() {
        return this.f3468u.f9204y;
    }

    public CharSequence getError() {
        s sVar = this.B;
        if (sVar.f9231q) {
            return sVar.f9230p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.B.f9234t;
    }

    public CharSequence getErrorContentDescription() {
        return this.B.f9233s;
    }

    public int getErrorCurrentTextColors() {
        f1 f1Var = this.B.f9232r;
        if (f1Var != null) {
            return f1Var.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f3468u.f9200u.getDrawable();
    }

    public CharSequence getHelperText() {
        s sVar = this.B;
        if (sVar.f9238x) {
            return sVar.f9237w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        f1 f1Var = this.B.f9239y;
        if (f1Var != null) {
            return f1Var.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.S) {
            return this.T;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.K0.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        b bVar = this.K0;
        return bVar.e(bVar.f6486k);
    }

    public ColorStateList getHintTextColor() {
        return this.f3478z0;
    }

    public y getLengthCounter() {
        return this.F;
    }

    public int getMaxEms() {
        return this.f3476y;
    }

    public int getMaxWidth() {
        return this.A;
    }

    public int getMinEms() {
        return this.f3474x;
    }

    public int getMinWidth() {
        return this.z;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f3468u.f9204y.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f3468u.f9204y.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.K) {
            return this.J;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.N;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.M;
    }

    public CharSequence getPrefixText() {
        return this.f3466t.f9248u;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f3466t.f9247t.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f3466t.f9247t;
    }

    public k getShapeAppearanceModel() {
        return this.f3450e0;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f3466t.f9249v.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f3466t.f9249v.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f3466t.f9252y;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f3466t.z;
    }

    public CharSequence getSuffixText() {
        return this.f3468u.H;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f3468u.I.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f3468u.I;
    }

    public Typeface getTypeface() {
        return this.f3463r0;
    }

    public final int h(int i9, boolean z) {
        int compoundPaddingRight = i9 - this.f3470v.getCompoundPaddingRight();
        return (getPrefixText() == null || !z) ? compoundPaddingRight : compoundPaddingRight + (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:45:0x0124  */
    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0136  */
    /* JADX WARN: Code duplicated, block: B:53:0x013a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0144  */
    /* JADX WARN: Code duplicated, block: B:57:0x0149 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public final void i() {
        EditText editText;
        AutoCompleteTextView autoCompleteTextView;
        int i9;
        Drawable orCreateFilledDropDownMenuBackground;
        EditText editText2;
        int iF;
        int dimensionPixelSize;
        int iE;
        Resources resources;
        int i10;
        Resources resources2;
        int i11;
        g gVar;
        int i12 = this.f3453h0;
        if (i12 != 0) {
            if (i12 == 1) {
                this.V = new g(this.f3450e0);
                this.f3448c0 = new g();
                this.f3449d0 = new g();
            } else {
                if (i12 != 2) {
                    throw new IllegalArgumentException(this.f3453h0 + " is illegal; only @BoxBackgroundMode constants are supported.");
                }
                if (!this.S || (this.V instanceof i)) {
                    gVar = new g(this.f3450e0);
                } else {
                    k kVar = this.f3450e0;
                    int i13 = i.Q;
                    if (kVar == null) {
                        kVar = new k();
                    }
                    gVar = new v5.h(new v5.g(kVar, new RectF()));
                }
                this.V = gVar;
            }
            r();
            w();
            if (this.f3453h0 == 1) {
                if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                    resources2 = getResources();
                    i11 = com.nezukosamp.game.R.dimen.material_font_2_0_box_collapsed_padding_top;
                } else if (c6.q(getContext())) {
                    resources2 = getResources();
                    i11 = com.nezukosamp.game.R.dimen.material_font_1_3_box_collapsed_padding_top;
                }
                this.f3454i0 = resources2.getDimensionPixelSize(i11);
            }
            if (this.f3470v != null && this.f3453h0 == 1) {
                if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                    editText2 = this.f3470v;
                    WeakHashMap weakHashMap = y0.f7923a;
                    iF = i0.f(editText2);
                    dimensionPixelSize = getResources().getDimensionPixelSize(com.nezukosamp.game.R.dimen.material_filled_edittext_font_2_0_padding_top);
                    iE = i0.e(this.f3470v);
                    resources = getResources();
                    i10 = com.nezukosamp.game.R.dimen.material_filled_edittext_font_2_0_padding_bottom;
                } else if (c6.q(getContext())) {
                    editText2 = this.f3470v;
                    WeakHashMap weakHashMap2 = y0.f7923a;
                    iF = i0.f(editText2);
                    dimensionPixelSize = getResources().getDimensionPixelSize(com.nezukosamp.game.R.dimen.material_filled_edittext_font_1_3_padding_top);
                    iE = i0.e(this.f3470v);
                    resources = getResources();
                    i10 = com.nezukosamp.game.R.dimen.material_filled_edittext_font_1_3_padding_bottom;
                }
                i0.k(editText2, iF, dimensionPixelSize, iE, resources.getDimensionPixelSize(i10));
            }
            if (this.f3453h0 != 0) {
                s();
            }
            editText = this.f3470v;
            if (editText instanceof AutoCompleteTextView) {
                autoCompleteTextView = (AutoCompleteTextView) editText;
                if (autoCompleteTextView.getDropDownBackground() == null) {
                    i9 = this.f3453h0;
                    if (i9 == 2) {
                        orCreateFilledDropDownMenuBackground = getOrCreateOutlinedDropDownMenuBackground();
                    } else if (i9 == 1) {
                        return;
                    } else {
                        orCreateFilledDropDownMenuBackground = getOrCreateFilledDropDownMenuBackground();
                    }
                    autoCompleteTextView.setDropDownBackgroundDrawable(orCreateFilledDropDownMenuBackground);
                }
            }
            return;
        }
        this.V = null;
        this.f3448c0 = null;
        this.f3449d0 = null;
        r();
        w();
        if (this.f3453h0 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                resources2 = getResources();
                i11 = com.nezukosamp.game.R.dimen.material_font_2_0_box_collapsed_padding_top;
            } else if (c6.q(getContext())) {
                resources2 = getResources();
                i11 = com.nezukosamp.game.R.dimen.material_font_1_3_box_collapsed_padding_top;
            }
            this.f3454i0 = resources2.getDimensionPixelSize(i11);
        }
        if (this.f3470v != null) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                editText2 = this.f3470v;
                WeakHashMap weakHashMap3 = y0.f7923a;
                iF = i0.f(editText2);
                dimensionPixelSize = getResources().getDimensionPixelSize(com.nezukosamp.game.R.dimen.material_filled_edittext_font_2_0_padding_top);
                iE = i0.e(this.f3470v);
                resources = getResources();
                i10 = com.nezukosamp.game.R.dimen.material_filled_edittext_font_2_0_padding_bottom;
            } else if (c6.q(getContext())) {
                editText2 = this.f3470v;
                WeakHashMap weakHashMap4 = y0.f7923a;
                iF = i0.f(editText2);
                dimensionPixelSize = getResources().getDimensionPixelSize(com.nezukosamp.game.R.dimen.material_filled_edittext_font_1_3_padding_top);
                iE = i0.e(this.f3470v);
                resources = getResources();
                i10 = com.nezukosamp.game.R.dimen.material_filled_edittext_font_1_3_padding_bottom;
            }
            i0.k(editText2, iF, dimensionPixelSize, iE, resources.getDimensionPixelSize(i10));
        }
        if (this.f3453h0 != 0) {
            s();
        }
        editText = this.f3470v;
        if (editText instanceof AutoCompleteTextView) {
            return;
        }
        autoCompleteTextView = (AutoCompleteTextView) editText;
        if (autoCompleteTextView.getDropDownBackground() == null) {
            i9 = this.f3453h0;
            if (i9 == 2) {
                orCreateFilledDropDownMenuBackground = getOrCreateOutlinedDropDownMenuBackground();
            } else if (i9 == 1) {
                return;
            } else {
                orCreateFilledDropDownMenuBackground = getOrCreateFilledDropDownMenuBackground();
            }
            autoCompleteTextView.setDropDownBackgroundDrawable(orCreateFilledDropDownMenuBackground);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    public final void j() {
        float f9;
        float f10;
        float f11;
        RectF rectF;
        float f12;
        if (e()) {
            int width = this.f3470v.getWidth();
            int gravity = this.f3470v.getGravity();
            b bVar = this.K0;
            boolean zB = bVar.b(bVar.A);
            bVar.C = zB;
            Rect rect = bVar.f6476d;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !zB : zB) {
                    f9 = rect.right;
                    f10 = bVar.Z;
                } else {
                    f11 = rect.left;
                }
                float fMax = Math.max(f11, rect.left);
                rectF = this.f3462q0;
                rectF.left = fMax;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f12 = (width / 2.0f) + (bVar.Z / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (bVar.C) {
                        f12 = fMax + bVar.Z;
                    } else {
                        f12 = rect.right;
                    }
                } else if (bVar.C) {
                    f12 = rect.right;
                } else {
                    f12 = bVar.Z + fMax;
                }
                rectF.right = Math.min(f12, rect.right);
                rectF.bottom = bVar.d() + rect.top;
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f13 = rectF.left;
                float f14 = this.f3452g0;
                rectF.left = f13 - f14;
                rectF.right += f14;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f3455j0);
                i iVar = (i) this.V;
                iVar.getClass();
                iVar.s(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f9 = width / 2.0f;
            f10 = bVar.Z / 2.0f;
            f11 = f9 - f10;
            float fMax2 = Math.max(f11, rect.left);
            rectF = this.f3462q0;
            rectF.left = fMax2;
            rectF.top = rect.top;
            if (gravity != 17) {
                f12 = (width / 2.0f) + (bVar.Z / 2.0f);
            } else {
                f12 = (width / 2.0f) + (bVar.Z / 2.0f);
            }
            rectF.right = Math.min(f12, rect.right);
            rectF.bottom = bVar.d() + rect.top;
            if (rectF.width() > 0.0f) {
            }
        }
    }

    public final void l(TextView textView, int i9) {
        try {
            q4.a.z0(textView, i9);
            if (Build.VERSION.SDK_INT < 23 || textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        q4.a.z0(textView, com.nezukosamp.game.R.style.TextAppearance_AppCompat_Caption);
        textView.setTextColor(i2.h.b(getContext(), com.nezukosamp.game.R.color.design_error));
    }

    public final boolean m() {
        s sVar = this.B;
        return (sVar.f9229o != 1 || sVar.f9232r == null || TextUtils.isEmpty(sVar.f9230p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((j) this.F).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z = this.E;
        int i9 = this.D;
        String string = null;
        if (i9 == -1) {
            this.G.setText(String.valueOf(length));
            this.G.setContentDescription(null);
            this.E = false;
        } else {
            this.E = length > i9;
            Context context = getContext();
            this.G.setContentDescription(context.getString(this.E ? com.nezukosamp.game.R.string.character_counter_overflowed_content_description : com.nezukosamp.game.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.D)));
            if (z != this.E) {
                o();
            }
            String str = p2.b.f7050d;
            Locale locale = Locale.getDefault();
            int i10 = p2.k.f7068a;
            p2.b bVar = p2.j.a(locale) == 1 ? p2.b.f7053g : p2.b.f7052f;
            f1 f1Var = this.G;
            String string2 = getContext().getString(com.nezukosamp.game.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.D));
            if (string2 == null) {
                bVar.getClass();
            } else {
                string = bVar.c(string2, bVar.f7056c).toString();
            }
            f1Var.setText(string);
        }
        if (this.f3470v == null || z == this.E) {
            return;
        }
        t(false, false);
        w();
        q();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        f1 f1Var = this.G;
        if (f1Var != null) {
            l(f1Var, this.E ? this.H : this.I);
            if (!this.E && (colorStateList2 = this.Q) != null) {
                this.G.setTextColor(colorStateList2);
            }
            if (!this.E || (colorStateList = this.R) == null) {
                return;
            }
            this.G.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.K0.g(configuration);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0126  */
    /* JADX WARN: Code duplicated, block: B:51:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0168  */
    /* JADX WARN: Code duplicated, block: B:62:0x0190  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ca  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        int paddingTop;
        int iH;
        int i13;
        int i14;
        int i15;
        int i16;
        Rect rect;
        int compoundPaddingTop;
        int compoundPaddingBottom;
        int i17;
        int i18;
        int i19;
        Rect rect2;
        super.onLayout(z, i9, i10, i11, i12);
        EditText editText = this.f3470v;
        if (editText != null) {
            ThreadLocal threadLocal = c.f6501a;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect3 = this.f3460o0;
            rect3.set(0, 0, width, height);
            ThreadLocal threadLocal2 = c.f6501a;
            Matrix matrix = (Matrix) threadLocal2.get();
            if (matrix == null) {
                matrix = new Matrix();
                threadLocal2.set(matrix);
            } else {
                matrix.reset();
            }
            c.a(this, editText, matrix);
            ThreadLocal threadLocal3 = c.f6502b;
            RectF rectF = (RectF) threadLocal3.get();
            if (rectF == null) {
                rectF = new RectF();
                threadLocal3.set(rectF);
            }
            rectF.set(rect3);
            matrix.mapRect(rectF);
            rect3.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
            g gVar = this.f3448c0;
            if (gVar != null) {
                int i20 = rect3.bottom;
                gVar.setBounds(rect3.left, i20 - this.f3456k0, rect3.right, i20);
            }
            g gVar2 = this.f3449d0;
            if (gVar2 != null) {
                int i21 = rect3.bottom;
                gVar2.setBounds(rect3.left, i21 - this.f3457l0, rect3.right, i21);
            }
            if (this.S) {
                float textSize = this.f3470v.getTextSize();
                b bVar = this.K0;
                if (bVar.f6483h != textSize) {
                    bVar.f6483h = textSize;
                    bVar.h(false);
                }
                int gravity = this.f3470v.getGravity();
                int i22 = (gravity & (-113)) | 48;
                if (bVar.f6482g != i22) {
                    bVar.f6482g = i22;
                    bVar.h(false);
                }
                if (bVar.f6480f != gravity) {
                    bVar.f6480f = gravity;
                    bVar.h(false);
                }
                if (this.f3470v == null) {
                    throw new IllegalStateException();
                }
                boolean zP = v4.d.P(this);
                int i23 = rect3.bottom;
                Rect rect4 = this.f3461p0;
                rect4.bottom = i23;
                int i24 = this.f3453h0;
                if (i24 != 1) {
                    if (i24 != 2) {
                        rect4.left = g(rect3.left, zP);
                        paddingTop = getPaddingTop();
                    } else {
                        rect4.left = this.f3470v.getPaddingLeft() + rect3.left;
                        rect4.top = rect3.top - c();
                        iH = rect3.right - this.f3470v.getPaddingRight();
                    }
                    rect4.right = iH;
                    i13 = rect4.left;
                    i14 = rect4.top;
                    i15 = rect4.right;
                    i16 = rect4.bottom;
                    rect = bVar.f6476d;
                    if (rect.left == i13 || rect.top != i14 || rect.right != i15 || rect.bottom != i16) {
                        rect.set(i13, i14, i15, i16);
                        bVar.M = true;
                    }
                    if (this.f3470v != null) {
                        throw new IllegalStateException();
                    }
                    TextPaint textPaint = bVar.O;
                    textPaint.setTextSize(bVar.f6483h);
                    textPaint.setTypeface(bVar.f6496u);
                    textPaint.setLetterSpacing(bVar.W);
                    float f9 = -textPaint.ascent();
                    rect4.left = this.f3470v.getCompoundPaddingLeft() + rect3.left;
                    if (this.f3453h0 == 1 || this.f3470v.getMinLines() > 1) {
                        compoundPaddingTop = rect3.top + this.f3470v.getCompoundPaddingTop();
                    } else {
                        compoundPaddingTop = (int) (rect3.centerY() - (f9 / 2.0f));
                    }
                    rect4.top = compoundPaddingTop;
                    rect4.right = rect3.right - this.f3470v.getCompoundPaddingRight();
                    if (this.f3453h0 == 1 || this.f3470v.getMinLines() > 1) {
                        compoundPaddingBottom = rect3.bottom - this.f3470v.getCompoundPaddingBottom();
                    } else {
                        compoundPaddingBottom = (int) (rect4.top + f9);
                    }
                    rect4.bottom = compoundPaddingBottom;
                    i17 = rect4.left;
                    i18 = rect4.top;
                    i19 = rect4.right;
                    rect2 = bVar.f6474c;
                    if (rect2.left == i17 || rect2.top != i18 || rect2.right != i19 || rect2.bottom != compoundPaddingBottom) {
                        rect2.set(i17, i18, i19, compoundPaddingBottom);
                        bVar.M = true;
                    }
                    bVar.h(false);
                    if (e() || this.J0) {
                    }
                    j();
                    return;
                }
                rect4.left = g(rect3.left, zP);
                paddingTop = rect3.top + this.f3454i0;
                rect4.top = paddingTop;
                iH = h(rect3.right, zP);
                rect4.right = iH;
                i13 = rect4.left;
                i14 = rect4.top;
                i15 = rect4.right;
                i16 = rect4.bottom;
                rect = bVar.f6476d;
                if (rect.left == i13) {
                    rect.set(i13, i14, i15, i16);
                    bVar.M = true;
                } else {
                    rect.set(i13, i14, i15, i16);
                    bVar.M = true;
                }
                if (this.f3470v != null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint2 = bVar.O;
                textPaint2.setTextSize(bVar.f6483h);
                textPaint2.setTypeface(bVar.f6496u);
                textPaint2.setLetterSpacing(bVar.W);
                float f10 = -textPaint2.ascent();
                rect4.left = this.f3470v.getCompoundPaddingLeft() + rect3.left;
                if (this.f3453h0 == 1) {
                    compoundPaddingTop = rect3.top + this.f3470v.getCompoundPaddingTop();
                } else {
                    compoundPaddingTop = rect3.top + this.f3470v.getCompoundPaddingTop();
                }
                rect4.top = compoundPaddingTop;
                rect4.right = rect3.right - this.f3470v.getCompoundPaddingRight();
                if (this.f3453h0 == 1) {
                    compoundPaddingBottom = rect3.bottom - this.f3470v.getCompoundPaddingBottom();
                } else {
                    compoundPaddingBottom = rect3.bottom - this.f3470v.getCompoundPaddingBottom();
                }
                rect4.bottom = compoundPaddingBottom;
                i17 = rect4.left;
                i18 = rect4.top;
                i19 = rect4.right;
                rect2 = bVar.f6474c;
                if (rect2.left == i17) {
                    rect2.set(i17, i18, i19, compoundPaddingBottom);
                    bVar.M = true;
                } else {
                    rect2.set(i17, i18, i19, compoundPaddingBottom);
                    bVar.M = true;
                }
                bVar.h(false);
                if (e()) {
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        EditText editText;
        int iMax;
        super.onMeasure(i9, i10);
        EditText editText2 = this.f3470v;
        int i11 = 1;
        o oVar = this.f3468u;
        boolean z = false;
        if (editText2 != null && this.f3470v.getMeasuredHeight() < (iMax = Math.max(oVar.getMeasuredHeight(), this.f3466t.getMeasuredHeight()))) {
            this.f3470v.setMinimumHeight(iMax);
            z = true;
        }
        boolean zP = p();
        if (z || zP) {
            this.f3470v.post(new w(this, i11));
        }
        if (this.L != null && (editText = this.f3470v) != null) {
            this.L.setGravity(editText.getGravity());
            this.L.setPadding(this.f3470v.getCompoundPaddingLeft(), this.f3470v.getCompoundPaddingTop(), this.f3470v.getCompoundPaddingRight(), this.f3470v.getCompoundPaddingBottom());
        }
        oVar.l();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof z)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        z zVar = (z) parcelable;
        super.onRestoreInstanceState(zVar.f10743s);
        setError(zVar.f9256u);
        if (zVar.f9257v) {
            post(new w(this, 0));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i9) {
        super.onRtlPropertiesChanged(i9);
        boolean z = i9 == 1;
        if (z != this.f3451f0) {
            s5.c cVar = this.f3450e0.f8551e;
            RectF rectF = this.f3462q0;
            float fA = cVar.a(rectF);
            float fA2 = this.f3450e0.f8552f.a(rectF);
            float fA3 = this.f3450e0.f8554h.a(rectF);
            float fA4 = this.f3450e0.f8553g.a(rectF);
            k kVar = this.f3450e0;
            l lVar = kVar.f8547a;
            l lVar2 = kVar.f8548b;
            l lVar3 = kVar.f8550d;
            l lVar4 = kVar.f8549c;
            s5.e eVarH = c6.h();
            s5.e eVarH2 = c6.h();
            s5.e eVarH3 = c6.h();
            s5.e eVarH4 = c6.h();
            s5.j.b(lVar2);
            s5.j.b(lVar);
            s5.j.b(lVar4);
            s5.j.b(lVar3);
            s5.a aVar = new s5.a(fA2);
            s5.a aVar2 = new s5.a(fA);
            s5.a aVar3 = new s5.a(fA4);
            s5.a aVar4 = new s5.a(fA3);
            k kVar2 = new k();
            kVar2.f8547a = lVar2;
            kVar2.f8548b = lVar;
            kVar2.f8549c = lVar3;
            kVar2.f8550d = lVar4;
            kVar2.f8551e = aVar;
            kVar2.f8552f = aVar2;
            kVar2.f8553g = aVar4;
            kVar2.f8554h = aVar3;
            kVar2.f8555i = eVarH;
            kVar2.f8556j = eVarH2;
            kVar2.f8557k = eVarH3;
            kVar2.f8558l = eVarH4;
            this.f3451f0 = z;
            setShapeAppearanceModel(kVar2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        z zVar = new z(super.onSaveInstanceState());
        if (m()) {
            zVar.f9256u = getError();
        }
        o oVar = this.f3468u;
        zVar.f9257v = oVar.A != 0 && oVar.f9204y.isChecked();
        return zVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public final boolean p() {
        boolean z;
        ColorDrawable colorDrawable;
        EditText editText;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        if (this.f3470v == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z8 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            v vVar = this.f3466t;
            if (vVar.getMeasuredWidth() > 0) {
                int measuredWidth = vVar.getMeasuredWidth() - this.f3470v.getPaddingLeft();
                if (this.f3465s0 == null || this.f3467t0 != measuredWidth) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f3465s0 = colorDrawable2;
                    this.f3467t0 = measuredWidth;
                    colorDrawable2.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] drawableArrA = q.a(this.f3470v);
                Drawable drawable4 = drawableArrA[0];
                ColorDrawable colorDrawable3 = this.f3465s0;
                if (drawable4 != colorDrawable3) {
                    q.e(this.f3470v, colorDrawable3, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                    z = true;
                } else {
                    z = false;
                }
            } else if (this.f3465s0 != null) {
                Drawable[] drawableArrA2 = q.a(this.f3470v);
                q.e(this.f3470v, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
                this.f3465s0 = null;
                z = true;
            } else {
                z = false;
            }
        } else if (this.f3465s0 != null) {
            Drawable[] drawableArrA3 = q.a(this.f3470v);
            q.e(this.f3470v, null, drawableArrA3[1], drawableArrA3[2], drawableArrA3[3]);
            this.f3465s0 = null;
            z = true;
        } else {
            z = false;
        }
        o oVar = this.f3468u;
        if ((oVar.d() || ((oVar.A != 0 && oVar.c()) || oVar.H != null)) && oVar.getMeasuredWidth() > 0) {
            int measuredWidth2 = oVar.I.getMeasuredWidth() - this.f3470v.getPaddingRight();
            if (oVar.d()) {
                checkableImageButton = oVar.f9200u;
            } else if (oVar.A != 0 && oVar.c()) {
                checkableImageButton = oVar.f9204y;
            }
            if (checkableImageButton != null) {
                measuredWidth2 = m.c((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()) + checkableImageButton.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] drawableArrA4 = q.a(this.f3470v);
            ColorDrawable colorDrawable4 = this.f3471v0;
            if (colorDrawable4 == null || this.f3473w0 == measuredWidth2) {
                if (colorDrawable4 == null) {
                    ColorDrawable colorDrawable5 = new ColorDrawable();
                    this.f3471v0 = colorDrawable5;
                    this.f3473w0 = measuredWidth2;
                    colorDrawable5.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable5 = drawableArrA4[2];
                colorDrawable = this.f3471v0;
                if (drawable5 != colorDrawable) {
                    this.f3475x0 = drawable5;
                    editText = this.f3470v;
                    drawable = drawableArrA4[0];
                    drawable2 = drawableArrA4[1];
                    drawable3 = drawableArrA4[3];
                } else {
                    z8 = z;
                }
            } else {
                this.f3473w0 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
                editText = this.f3470v;
                drawable = drawableArrA4[0];
                drawable2 = drawableArrA4[1];
                colorDrawable = this.f3471v0;
                drawable3 = drawableArrA4[3];
            }
            q.e(editText, drawable, drawable2, colorDrawable, drawable3);
        } else {
            if (this.f3471v0 == null) {
                return z;
            }
            Drawable[] drawableArrA5 = q.a(this.f3470v);
            if (drawableArrA5[2] == this.f3471v0) {
                q.e(this.f3470v, drawableArrA5[0], drawableArrA5[1], this.f3475x0, drawableArrA5[3]);
            } else {
                z8 = z;
            }
            this.f3471v0 = null;
        }
        return z8;
    }

    public final void q() {
        Drawable background;
        f1 f1Var;
        PorterDuffColorFilter porterDuffColorFilterC;
        EditText editText = this.f3470v;
        if (editText == null || this.f3453h0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = t1.f5500a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            int errorCurrentTextColors = getErrorCurrentTextColors();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            PorterDuff.Mode mode2 = j.x.f5560b;
            synchronized (j.x.class) {
                porterDuffColorFilterC = u2.h(errorCurrentTextColors, mode);
            }
        } else {
            if (!this.E || (f1Var = this.G) == null) {
                s4.h.q(drawableMutate);
                this.f3470v.refreshDrawableState();
                return;
            }
            porterDuffColorFilterC = j.x.c(f1Var.getCurrentTextColor(), PorterDuff.Mode.SRC_IN);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterC);
    }

    public final void r() {
        EditText editText = this.f3470v;
        if (editText == null || this.V == null) {
            return;
        }
        if ((this.f3447b0 || editText.getBackground() == null) && this.f3453h0 != 0) {
            EditText editText2 = this.f3470v;
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            WeakHashMap weakHashMap = y0.f7923a;
            h0.q(editText2, editTextBoxBackground);
            this.f3447b0 = true;
        }
    }

    public final void s() {
        if (this.f3453h0 != 1) {
            FrameLayout frameLayout = this.f3464s;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public void setBoxBackgroundColor(int i9) {
        if (this.f3459n0 != i9) {
            this.f3459n0 = i9;
            this.E0 = i9;
            this.G0 = i9;
            this.H0 = i9;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i9) {
        setBoxBackgroundColor(i2.h.b(getContext(), i9));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.E0 = defaultColor;
        this.f3459n0 = defaultColor;
        this.F0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.G0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.H0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i9) {
        if (i9 == this.f3453h0) {
            return;
        }
        this.f3453h0 = i9;
        if (this.f3470v != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i9) {
        this.f3454i0 = i9;
    }

    public void setBoxCornerFamily(int i9) {
        s5.j jVarE = this.f3450e0.e();
        s5.c cVar = this.f3450e0.f8551e;
        l lVarG = c6.g(i9);
        jVarE.f8535a = lVarG;
        s5.j.b(lVarG);
        jVarE.f8539e = cVar;
        s5.c cVar2 = this.f3450e0.f8552f;
        l lVarG2 = c6.g(i9);
        jVarE.f8536b = lVarG2;
        s5.j.b(lVarG2);
        jVarE.f8540f = cVar2;
        s5.c cVar3 = this.f3450e0.f8554h;
        l lVarG3 = c6.g(i9);
        jVarE.f8538d = lVarG3;
        s5.j.b(lVarG3);
        jVarE.f8542h = cVar3;
        s5.c cVar4 = this.f3450e0.f8553g;
        l lVarG4 = c6.g(i9);
        jVarE.f8537c = lVarG4;
        s5.j.b(lVarG4);
        jVarE.f8541g = cVar4;
        this.f3450e0 = jVarE.a();
        b();
    }

    public void setBoxStrokeColor(int i9) {
        if (this.C0 != i9) {
            this.C0 = i9;
            w();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.C0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            w();
        } else {
            this.A0 = colorStateList.getDefaultColor();
            this.I0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.B0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        }
        this.C0 = defaultColor;
        w();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.D0 != colorStateList) {
            this.D0 = colorStateList;
            w();
        }
    }

    public void setBoxStrokeWidth(int i9) {
        this.f3456k0 = i9;
        w();
    }

    public void setBoxStrokeWidthFocused(int i9) {
        this.f3457l0 = i9;
        w();
    }

    public void setBoxStrokeWidthFocusedResource(int i9) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i9));
    }

    public void setBoxStrokeWidthResource(int i9) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i9));
    }

    public void setCounterEnabled(boolean z) {
        if (this.C != z) {
            s sVar = this.B;
            if (z) {
                f1 f1Var = new f1(getContext(), null);
                this.G = f1Var;
                f1Var.setId(com.nezukosamp.game.R.id.textinput_counter);
                Typeface typeface = this.f3463r0;
                if (typeface != null) {
                    this.G.setTypeface(typeface);
                }
                this.G.setMaxLines(1);
                sVar.a(this.G, 2);
                m.h((ViewGroup.MarginLayoutParams) this.G.getLayoutParams(), getResources().getDimensionPixelOffset(com.nezukosamp.game.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.G != null) {
                    EditText editText = this.f3470v;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                sVar.g(this.G, 2);
                this.G = null;
            }
            this.C = z;
        }
    }

    public void setCounterMaxLength(int i9) {
        if (this.D != i9) {
            if (i9 <= 0) {
                i9 = -1;
            }
            this.D = i9;
            if (!this.C || this.G == null) {
                return;
            }
            EditText editText = this.f3470v;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i9) {
        if (this.H != i9) {
            this.H = i9;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.R != colorStateList) {
            this.R = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i9) {
        if (this.I != i9) {
            this.I = i9;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.Q != colorStateList) {
            this.Q = colorStateList;
            o();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f3477y0 = colorStateList;
        this.f3478z0 = colorStateList;
        if (this.f3470v != null) {
            t(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        k(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.f3468u.f9204y.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.f3468u.f9204y.setCheckable(z);
    }

    public void setEndIconContentDescription(int i9) {
        o oVar = this.f3468u;
        CharSequence text = i9 != 0 ? oVar.getResources().getText(i9) : null;
        CheckableImageButton checkableImageButton = oVar.f9204y;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i9) {
        o oVar = this.f3468u;
        Drawable drawableN = i9 != 0 ? j7.h.n(oVar.getContext(), i9) : null;
        CheckableImageButton checkableImageButton = oVar.f9204y;
        checkableImageButton.setImageDrawable(drawableN);
        if (drawableN != null) {
            ColorStateList colorStateList = oVar.C;
            PorterDuff.Mode mode = oVar.D;
            TextInputLayout textInputLayout = oVar.f9198s;
            v4.d.b(textInputLayout, checkableImageButton, colorStateList, mode);
            v4.d.c0(textInputLayout, checkableImageButton, oVar.C);
        }
    }

    public void setEndIconMinSize(int i9) {
        o oVar = this.f3468u;
        if (i9 < 0) {
            oVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i9 != oVar.E) {
            oVar.E = i9;
            CheckableImageButton checkableImageButton = oVar.f9204y;
            checkableImageButton.setMinimumWidth(i9);
            checkableImageButton.setMinimumHeight(i9);
            CheckableImageButton checkableImageButton2 = oVar.f9200u;
            checkableImageButton2.setMinimumWidth(i9);
            checkableImageButton2.setMinimumHeight(i9);
        }
    }

    public void setEndIconMode(int i9) {
        this.f3468u.f(i9);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        o oVar = this.f3468u;
        View.OnLongClickListener onLongClickListener = oVar.G;
        CheckableImageButton checkableImageButton = oVar.f9204y;
        checkableImageButton.setOnClickListener(onClickListener);
        v4.d.j0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        o oVar = this.f3468u;
        oVar.G = onLongClickListener;
        CheckableImageButton checkableImageButton = oVar.f9204y;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        v4.d.j0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        o oVar = this.f3468u;
        oVar.F = scaleType;
        oVar.f9204y.setScaleType(scaleType);
        oVar.f9200u.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        o oVar = this.f3468u;
        if (oVar.C != colorStateList) {
            oVar.C = colorStateList;
            v4.d.b(oVar.f9198s, oVar.f9204y, colorStateList, oVar.D);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        o oVar = this.f3468u;
        if (oVar.D != mode) {
            oVar.D = mode;
            v4.d.b(oVar.f9198s, oVar.f9204y, oVar.C, mode);
        }
    }

    public void setEndIconVisible(boolean z) {
        this.f3468u.g(z);
    }

    public void setError(CharSequence charSequence) {
        s sVar = this.B;
        if (!sVar.f9231q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            sVar.f();
            return;
        }
        sVar.c();
        sVar.f9230p = charSequence;
        sVar.f9232r.setText(charSequence);
        int i9 = sVar.f9228n;
        if (i9 != 1) {
            sVar.f9229o = 1;
        }
        sVar.i(i9, sVar.f9229o, sVar.h(sVar.f9232r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i9) {
        s sVar = this.B;
        sVar.f9234t = i9;
        f1 f1Var = sVar.f9232r;
        if (f1Var != null) {
            WeakHashMap weakHashMap = y0.f7923a;
            k0.f(f1Var, i9);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        s sVar = this.B;
        sVar.f9233s = charSequence;
        f1 f1Var = sVar.f9232r;
        if (f1Var != null) {
            f1Var.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        s sVar = this.B;
        if (sVar.f9231q == z) {
            return;
        }
        sVar.c();
        TextInputLayout textInputLayout = sVar.f9222h;
        if (z) {
            f1 f1Var = new f1(sVar.f9221g, null);
            sVar.f9232r = f1Var;
            f1Var.setId(com.nezukosamp.game.R.id.textinput_error);
            sVar.f9232r.setTextAlignment(5);
            Typeface typeface = sVar.B;
            if (typeface != null) {
                sVar.f9232r.setTypeface(typeface);
            }
            int i9 = sVar.f9235u;
            sVar.f9235u = i9;
            f1 f1Var2 = sVar.f9232r;
            if (f1Var2 != null) {
                textInputLayout.l(f1Var2, i9);
            }
            ColorStateList colorStateList = sVar.f9236v;
            sVar.f9236v = colorStateList;
            f1 f1Var3 = sVar.f9232r;
            if (f1Var3 != null && colorStateList != null) {
                f1Var3.setTextColor(colorStateList);
            }
            CharSequence charSequence = sVar.f9233s;
            sVar.f9233s = charSequence;
            f1 f1Var4 = sVar.f9232r;
            if (f1Var4 != null) {
                f1Var4.setContentDescription(charSequence);
            }
            int i10 = sVar.f9234t;
            sVar.f9234t = i10;
            f1 f1Var5 = sVar.f9232r;
            if (f1Var5 != null) {
                WeakHashMap weakHashMap = y0.f7923a;
                k0.f(f1Var5, i10);
            }
            sVar.f9232r.setVisibility(4);
            sVar.a(sVar.f9232r, 0);
        } else {
            sVar.f();
            sVar.g(sVar.f9232r, 0);
            sVar.f9232r = null;
            textInputLayout.q();
            textInputLayout.w();
        }
        sVar.f9231q = z;
    }

    public void setErrorIconDrawable(int i9) {
        o oVar = this.f3468u;
        oVar.h(i9 != 0 ? j7.h.n(oVar.getContext(), i9) : null);
        v4.d.c0(oVar.f9198s, oVar.f9200u, oVar.f9201v);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        o oVar = this.f3468u;
        CheckableImageButton checkableImageButton = oVar.f9200u;
        View.OnLongClickListener onLongClickListener = oVar.f9203x;
        checkableImageButton.setOnClickListener(onClickListener);
        v4.d.j0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        o oVar = this.f3468u;
        oVar.f9203x = onLongClickListener;
        CheckableImageButton checkableImageButton = oVar.f9200u;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        v4.d.j0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        o oVar = this.f3468u;
        if (oVar.f9201v != colorStateList) {
            oVar.f9201v = colorStateList;
            v4.d.b(oVar.f9198s, oVar.f9200u, colorStateList, oVar.f9202w);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        o oVar = this.f3468u;
        if (oVar.f9202w != mode) {
            oVar.f9202w = mode;
            v4.d.b(oVar.f9198s, oVar.f9200u, oVar.f9201v, mode);
        }
    }

    public void setErrorTextAppearance(int i9) {
        s sVar = this.B;
        sVar.f9235u = i9;
        f1 f1Var = sVar.f9232r;
        if (f1Var != null) {
            sVar.f9222h.l(f1Var, i9);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        s sVar = this.B;
        sVar.f9236v = colorStateList;
        f1 f1Var = sVar.f9232r;
        if (f1Var == null || colorStateList == null) {
            return;
        }
        f1Var.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.L0 != z) {
            this.L0 = z;
            t(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        s sVar = this.B;
        if (zIsEmpty) {
            if (sVar.f9238x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!sVar.f9238x) {
            setHelperTextEnabled(true);
        }
        sVar.c();
        sVar.f9237w = charSequence;
        sVar.f9239y.setText(charSequence);
        int i9 = sVar.f9228n;
        if (i9 != 2) {
            sVar.f9229o = 2;
        }
        sVar.i(i9, sVar.f9229o, sVar.h(sVar.f9239y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        s sVar = this.B;
        sVar.A = colorStateList;
        f1 f1Var = sVar.f9239y;
        if (f1Var == null || colorStateList == null) {
            return;
        }
        f1Var.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        s sVar = this.B;
        if (sVar.f9238x == z) {
            return;
        }
        sVar.c();
        if (z) {
            f1 f1Var = new f1(sVar.f9221g, null);
            sVar.f9239y = f1Var;
            f1Var.setId(com.nezukosamp.game.R.id.textinput_helper_text);
            sVar.f9239y.setTextAlignment(5);
            Typeface typeface = sVar.B;
            if (typeface != null) {
                sVar.f9239y.setTypeface(typeface);
            }
            sVar.f9239y.setVisibility(4);
            k0.f(sVar.f9239y, 1);
            int i9 = sVar.z;
            sVar.z = i9;
            f1 f1Var2 = sVar.f9239y;
            if (f1Var2 != null) {
                q4.a.z0(f1Var2, i9);
            }
            ColorStateList colorStateList = sVar.A;
            sVar.A = colorStateList;
            f1 f1Var3 = sVar.f9239y;
            if (f1Var3 != null && colorStateList != null) {
                f1Var3.setTextColor(colorStateList);
            }
            sVar.a(sVar.f9239y, 1);
            sVar.f9239y.setAccessibilityDelegate(new r(sVar));
        } else {
            sVar.c();
            int i10 = sVar.f9228n;
            if (i10 == 2) {
                sVar.f9229o = 0;
            }
            sVar.i(i10, sVar.f9229o, sVar.h(sVar.f9239y, ""));
            sVar.g(sVar.f9239y, 1);
            sVar.f9239y = null;
            TextInputLayout textInputLayout = sVar.f9222h;
            textInputLayout.q();
            textInputLayout.w();
        }
        sVar.f9238x = z;
    }

    public void setHelperTextTextAppearance(int i9) {
        s sVar = this.B;
        sVar.z = i9;
        f1 f1Var = sVar.f9239y;
        if (f1Var != null) {
            q4.a.z0(f1Var, i9);
        }
    }

    public void setHint(int i9) {
        setHint(i9 != 0 ? getResources().getText(i9) : null);
    }

    public void setHintAnimationEnabled(boolean z) {
        this.M0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.S) {
            this.S = z;
            if (z) {
                CharSequence hint = this.f3470v.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.T)) {
                        setHint(hint);
                    }
                    this.f3470v.setHint((CharSequence) null);
                }
                this.U = true;
            } else {
                this.U = false;
                if (!TextUtils.isEmpty(this.T) && TextUtils.isEmpty(this.f3470v.getHint())) {
                    this.f3470v.setHint(this.T);
                }
                setHintInternal(null);
            }
            if (this.f3470v != null) {
                s();
            }
        }
    }

    public void setHintTextAppearance(int i9) {
        b bVar = this.K0;
        View view = bVar.f6470a;
        p5.d dVar = new p5.d(view.getContext(), i9);
        ColorStateList colorStateList = dVar.f7096j;
        if (colorStateList != null) {
            bVar.f6486k = colorStateList;
        }
        float f9 = dVar.f7097k;
        if (f9 != 0.0f) {
            bVar.f6484i = f9;
        }
        ColorStateList colorStateList2 = dVar.f7087a;
        if (colorStateList2 != null) {
            bVar.U = colorStateList2;
        }
        bVar.S = dVar.f7091e;
        bVar.T = dVar.f7092f;
        bVar.R = dVar.f7093g;
        bVar.V = dVar.f7095i;
        p5.a aVar = bVar.f6500y;
        if (aVar != null) {
            aVar.B = true;
        }
        y3.z zVar = new y3.z(18, bVar);
        dVar.a();
        bVar.f6500y = new p5.a(zVar, dVar.f7100n);
        dVar.c(view.getContext(), bVar.f6500y);
        bVar.h(false);
        this.f3478z0 = bVar.f6486k;
        if (this.f3470v != null) {
            t(false, false);
            s();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f3478z0 != colorStateList) {
            if (this.f3477y0 == null) {
                b bVar = this.K0;
                if (bVar.f6486k != colorStateList) {
                    bVar.f6486k = colorStateList;
                    bVar.h(false);
                }
            }
            this.f3478z0 = colorStateList;
            if (this.f3470v != null) {
                t(false, false);
            }
        }
    }

    public void setLengthCounter(y yVar) {
        this.F = yVar;
    }

    public void setMaxEms(int i9) {
        this.f3476y = i9;
        EditText editText = this.f3470v;
        if (editText == null || i9 == -1) {
            return;
        }
        editText.setMaxEms(i9);
    }

    public void setMaxWidth(int i9) {
        this.A = i9;
        EditText editText = this.f3470v;
        if (editText == null || i9 == -1) {
            return;
        }
        editText.setMaxWidth(i9);
    }

    public void setMaxWidthResource(int i9) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i9));
    }

    public void setMinEms(int i9) {
        this.f3474x = i9;
        EditText editText = this.f3470v;
        if (editText == null || i9 == -1) {
            return;
        }
        editText.setMinEms(i9);
    }

    public void setMinWidth(int i9) {
        this.z = i9;
        EditText editText = this.f3470v;
        if (editText == null || i9 == -1) {
            return;
        }
        editText.setMinWidth(i9);
    }

    public void setMinWidthResource(int i9) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i9));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i9) {
        o oVar = this.f3468u;
        oVar.f9204y.setContentDescription(i9 != 0 ? oVar.getResources().getText(i9) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i9) {
        o oVar = this.f3468u;
        oVar.f9204y.setImageDrawable(i9 != 0 ? j7.h.n(oVar.getContext(), i9) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        o oVar = this.f3468u;
        if (z && oVar.A != 1) {
            oVar.f(1);
        } else if (z) {
            oVar.getClass();
        } else {
            oVar.f(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        o oVar = this.f3468u;
        oVar.C = colorStateList;
        v4.d.b(oVar.f9198s, oVar.f9204y, colorStateList, oVar.D);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        o oVar = this.f3468u;
        oVar.D = mode;
        v4.d.b(oVar.f9198s, oVar.f9204y, oVar.C, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.L == null) {
            f1 f1Var = new f1(getContext(), null);
            this.L = f1Var;
            f1Var.setId(com.nezukosamp.game.R.id.textinput_placeholder);
            h0.s(this.L, 2);
            h hVarD = d();
            this.O = hVarD;
            hVarD.f10799t = 67L;
            this.P = d();
            setPlaceholderTextAppearance(this.N);
            setPlaceholderTextColor(this.M);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.K) {
                setPlaceholderTextEnabled(true);
            }
            this.J = charSequence;
        }
        EditText editText = this.f3470v;
        u(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i9) {
        this.N = i9;
        f1 f1Var = this.L;
        if (f1Var != null) {
            q4.a.z0(f1Var, i9);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.M != colorStateList) {
            this.M = colorStateList;
            f1 f1Var = this.L;
            if (f1Var == null || colorStateList == null) {
                return;
            }
            f1Var.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        v vVar = this.f3466t;
        vVar.getClass();
        vVar.f9248u = TextUtils.isEmpty(charSequence) ? null : charSequence;
        vVar.f9247t.setText(charSequence);
        vVar.d();
    }

    public void setPrefixTextAppearance(int i9) {
        q4.a.z0(this.f3466t.f9247t, i9);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f3466t.f9247t.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(k kVar) {
        g gVar = this.V;
        if (gVar == null || gVar.f8527s.f8506a == kVar) {
            return;
        }
        this.f3450e0 = kVar;
        b();
    }

    public void setStartIconCheckable(boolean z) {
        this.f3466t.f9249v.setCheckable(z);
    }

    public void setStartIconContentDescription(int i9) {
        setStartIconContentDescription(i9 != 0 ? getResources().getText(i9) : null);
    }

    public void setStartIconDrawable(int i9) {
        setStartIconDrawable(i9 != 0 ? j7.h.n(getContext(), i9) : null);
    }

    public void setStartIconMinSize(int i9) {
        v vVar = this.f3466t;
        if (i9 < 0) {
            vVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i9 != vVar.f9252y) {
            vVar.f9252y = i9;
            CheckableImageButton checkableImageButton = vVar.f9249v;
            checkableImageButton.setMinimumWidth(i9);
            checkableImageButton.setMinimumHeight(i9);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        v vVar = this.f3466t;
        View.OnLongClickListener onLongClickListener = vVar.A;
        CheckableImageButton checkableImageButton = vVar.f9249v;
        checkableImageButton.setOnClickListener(onClickListener);
        v4.d.j0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        v vVar = this.f3466t;
        vVar.A = onLongClickListener;
        CheckableImageButton checkableImageButton = vVar.f9249v;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        v4.d.j0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        v vVar = this.f3466t;
        vVar.z = scaleType;
        vVar.f9249v.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        v vVar = this.f3466t;
        if (vVar.f9250w != colorStateList) {
            vVar.f9250w = colorStateList;
            v4.d.b(vVar.f9246s, vVar.f9249v, colorStateList, vVar.f9251x);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        v vVar = this.f3466t;
        if (vVar.f9251x != mode) {
            vVar.f9251x = mode;
            v4.d.b(vVar.f9246s, vVar.f9249v, vVar.f9250w, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.f3466t.b(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        o oVar = this.f3468u;
        oVar.getClass();
        oVar.H = TextUtils.isEmpty(charSequence) ? null : charSequence;
        oVar.I.setText(charSequence);
        oVar.m();
    }

    public void setSuffixTextAppearance(int i9) {
        q4.a.z0(this.f3468u.I, i9);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f3468u.I.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(x xVar) {
        EditText editText = this.f3470v;
        if (editText != null) {
            y0.p(editText, xVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f3463r0) {
            this.f3463r0 = typeface;
            this.K0.m(typeface);
            s sVar = this.B;
            if (typeface != sVar.B) {
                sVar.B = typeface;
                f1 f1Var = sVar.f9232r;
                if (f1Var != null) {
                    f1Var.setTypeface(typeface);
                }
                f1 f1Var2 = sVar.f9239y;
                if (f1Var2 != null) {
                    f1Var2.setTypeface(typeface);
                }
            }
            f1 f1Var3 = this.G;
            if (f1Var3 != null) {
                f1Var3.setTypeface(typeface);
            }
        }
    }

    public final void t(boolean z, boolean z8) {
        ColorStateList colorStateList;
        f1 f1Var;
        ColorStateList textColors;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f3470v;
        boolean z9 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f3470v;
        boolean z10 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f3477y0;
        b bVar = this.K0;
        if (colorStateList2 != null) {
            bVar.i(colorStateList2);
        }
        if (zIsEnabled) {
            if (m()) {
                f1 f1Var2 = this.B.f9232r;
                textColors = f1Var2 != null ? f1Var2.getTextColors() : null;
            } else if (this.E && (f1Var = this.G) != null) {
                textColors = f1Var.getTextColors();
            } else if (z10 && (colorStateList = this.f3478z0) != null && bVar.f6486k != colorStateList) {
                bVar.f6486k = colorStateList;
                bVar.h(false);
            }
            bVar.i(textColors);
        } else {
            ColorStateList colorStateList3 = this.f3477y0;
            bVar.i(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.I0) : this.I0));
        }
        o oVar = this.f3468u;
        v vVar = this.f3466t;
        if (z9 || !this.L0 || (isEnabled() && z10)) {
            if (z8 || this.J0) {
                ValueAnimator valueAnimator = this.N0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.N0.cancel();
                }
                if (z && this.M0) {
                    a(1.0f);
                } else {
                    bVar.k(1.0f);
                }
                this.J0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.f3470v;
                u(editText3 != null ? editText3.getText() : null);
                vVar.B = false;
                vVar.d();
                oVar.J = false;
                oVar.m();
                return;
            }
            return;
        }
        if (z8 || !this.J0) {
            ValueAnimator valueAnimator2 = this.N0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.N0.cancel();
            }
            if (z && this.M0) {
                a(0.0f);
            } else {
                bVar.k(0.0f);
            }
            if (e() && (!((i) this.V).P.f9179v.isEmpty()) && e()) {
                ((i) this.V).s(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.J0 = true;
            f1 f1Var3 = this.L;
            if (f1Var3 != null && this.K) {
                f1Var3.setText((CharSequence) null);
                u.a(this.f3464s, this.P);
                this.L.setVisibility(4);
            }
            vVar.B = true;
            vVar.d();
            oVar.J = true;
            oVar.m();
        }
    }

    public final void u(Editable editable) {
        ((j) this.F).getClass();
        FrameLayout frameLayout = this.f3464s;
        if ((editable != null && editable.length() != 0) || this.J0) {
            f1 f1Var = this.L;
            if (f1Var == null || !this.K) {
                return;
            }
            f1Var.setText((CharSequence) null);
            u.a(frameLayout, this.P);
            this.L.setVisibility(4);
            return;
        }
        if (this.L == null || !this.K || TextUtils.isEmpty(this.J)) {
            return;
        }
        this.L.setText(this.J);
        u.a(frameLayout, this.O);
        this.L.setVisibility(0);
        this.L.bringToFront();
        announceForAccessibility(this.J);
    }

    public final void v(boolean z, boolean z8) {
        int defaultColor = this.D0.getDefaultColor();
        int colorForState = this.D0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.D0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.f3458m0 = colorForState2;
        } else if (z8) {
            this.f3458m0 = colorForState;
        } else {
            this.f3458m0 = defaultColor;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0148  */
    /* JADX WARN: Code duplicated, block: B:108:0x0157  */
    /* JADX WARN: Code duplicated, block: B:110:0x015d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0162  */
    /* JADX WARN: Code duplicated, block: B:115:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x016b  */
    /* JADX WARN: Code duplicated, block: B:117:0x016e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0058  */
    /* JADX WARN: Code duplicated, block: B:57:0x0086  */
    /* JADX WARN: Code duplicated, block: B:60:0x0095  */
    /* JADX WARN: Code duplicated, block: B:62:0x0099  */
    /* JADX WARN: Code duplicated, block: B:63:0x009e  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:86:0x010b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0122  */
    /* JADX WARN: Code duplicated, block: B:95:0x0131  */
    public final void w() {
        int currentTextColor;
        f1 f1Var;
        o oVar;
        TextInputLayout textInputLayout;
        CheckableImageButton checkableImageButton;
        int i9;
        int i10;
        int i11;
        Context context;
        TypedValue typedValueF0;
        ColorStateList colorStateListValueOf;
        EditText editText;
        ColorStateList colorStateListValueOf2;
        int i12;
        int i13;
        EditText editText2;
        EditText editText3;
        if (this.V == null || this.f3453h0 == 0) {
            return;
        }
        boolean z = false;
        boolean z8 = isFocused() || ((editText3 = this.f3470v) != null && editText3.hasFocus());
        boolean z9 = isHovered() || ((editText2 = this.f3470v) != null && editText2.isHovered());
        if (m() || (this.G != null && this.E)) {
            z = true;
        }
        if (isEnabled()) {
            if (m()) {
                if (this.D0 != null) {
                    v(z8, z9);
                } else {
                    currentTextColor = getErrorCurrentTextColors();
                }
            } else if (!this.E || (f1Var = this.G) == null) {
                if (z8) {
                    currentTextColor = this.C0;
                } else {
                    currentTextColor = z9 ? this.B0 : this.A0;
                }
            } else if (this.D0 != null) {
                v(z8, z9);
            } else {
                currentTextColor = f1Var.getCurrentTextColor();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                context = getContext();
                typedValueF0 = v4.d.f0(context, com.nezukosamp.game.R.attr.colorControlActivated);
                colorStateListValueOf = null;
                if (typedValueF0 != null) {
                    i12 = typedValueF0.resourceId;
                    if (i12 != 0) {
                        colorStateListValueOf = i2.h.c(context, i12);
                    } else {
                        i13 = typedValueF0.data;
                        if (i13 != 0) {
                            colorStateListValueOf = ColorStateList.valueOf(i13);
                        }
                    }
                }
                editText = this.f3470v;
                if (editText != null && editText.getTextCursorDrawable() != null && colorStateListValueOf != null) {
                    Drawable textCursorDrawable = this.f3470v.getTextCursorDrawable();
                    if (z) {
                        colorStateListValueOf2 = this.D0;
                        if (colorStateListValueOf2 == null) {
                            colorStateListValueOf2 = ColorStateList.valueOf(this.f3458m0);
                        }
                        colorStateListValueOf = colorStateListValueOf2;
                    }
                    l2.b.h(textCursorDrawable, colorStateListValueOf);
                }
            }
            oVar = this.f3468u;
            oVar.k();
            CheckableImageButton checkableImageButton2 = oVar.f9200u;
            ColorStateList colorStateList = oVar.f9201v;
            textInputLayout = oVar.f9198s;
            v4.d.c0(textInputLayout, checkableImageButton2, colorStateList);
            ColorStateList colorStateList2 = oVar.C;
            checkableImageButton = oVar.f9204y;
            v4.d.c0(textInputLayout, checkableImageButton, colorStateList2);
            if (oVar.b() instanceof v5.l) {
                if (textInputLayout.m() || checkableImageButton.getDrawable() == null) {
                    v4.d.b(textInputLayout, checkableImageButton, oVar.C, oVar.D);
                } else {
                    Drawable drawableMutate = s4.h.s0(checkableImageButton.getDrawable()).mutate();
                    l2.b.g(drawableMutate, textInputLayout.getErrorCurrentTextColors());
                    checkableImageButton.setImageDrawable(drawableMutate);
                }
            }
            v vVar = this.f3466t;
            v4.d.c0(vVar.f9246s, vVar.f9249v, vVar.f9250w);
            if (this.f3453h0 == 2) {
                i10 = this.f3455j0;
                if (z8 || !isEnabled()) {
                    i11 = this.f3456k0;
                } else {
                    i11 = this.f3457l0;
                }
                this.f3455j0 = i11;
                if (this.f3455j0 != i10 && e() && !this.J0) {
                    if (e()) {
                        ((i) this.V).s(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    j();
                }
            }
            if (this.f3453h0 == 1) {
                if (!isEnabled()) {
                    i9 = this.F0;
                } else if (!z9 && !z8) {
                    i9 = this.H0;
                } else if (z8) {
                    i9 = this.G0;
                } else {
                    i9 = this.E0;
                }
                this.f3459n0 = i9;
            }
            b();
        }
        currentTextColor = this.I0;
        this.f3458m0 = currentTextColor;
        if (Build.VERSION.SDK_INT >= 29) {
            context = getContext();
            typedValueF0 = v4.d.f0(context, com.nezukosamp.game.R.attr.colorControlActivated);
            colorStateListValueOf = null;
            if (typedValueF0 != null) {
                i12 = typedValueF0.resourceId;
                if (i12 != 0) {
                    colorStateListValueOf = i2.h.c(context, i12);
                } else {
                    i13 = typedValueF0.data;
                    if (i13 != 0) {
                        colorStateListValueOf = ColorStateList.valueOf(i13);
                    }
                }
            }
            editText = this.f3470v;
            if (editText != null) {
                Drawable textCursorDrawable2 = this.f3470v.getTextCursorDrawable();
                if (z) {
                    colorStateListValueOf2 = this.D0;
                    if (colorStateListValueOf2 == null) {
                        colorStateListValueOf2 = ColorStateList.valueOf(this.f3458m0);
                    }
                    colorStateListValueOf = colorStateListValueOf2;
                }
                l2.b.h(textCursorDrawable2, colorStateListValueOf);
            }
        }
        oVar = this.f3468u;
        oVar.k();
        CheckableImageButton checkableImageButton3 = oVar.f9200u;
        ColorStateList colorStateList3 = oVar.f9201v;
        textInputLayout = oVar.f9198s;
        v4.d.c0(textInputLayout, checkableImageButton3, colorStateList3);
        ColorStateList colorStateList4 = oVar.C;
        checkableImageButton = oVar.f9204y;
        v4.d.c0(textInputLayout, checkableImageButton, colorStateList4);
        if (oVar.b() instanceof v5.l) {
            if (textInputLayout.m()) {
                v4.d.b(textInputLayout, checkableImageButton, oVar.C, oVar.D);
            } else {
                v4.d.b(textInputLayout, checkableImageButton, oVar.C, oVar.D);
            }
        }
        v vVar2 = this.f3466t;
        v4.d.c0(vVar2.f9246s, vVar2.f9249v, vVar2.f9250w);
        if (this.f3453h0 == 2) {
            i10 = this.f3455j0;
            if (z8) {
                i11 = this.f3456k0;
            } else {
                i11 = this.f3456k0;
            }
            this.f3455j0 = i11;
            if (this.f3455j0 != i10) {
                if (e()) {
                    ((i) this.V).s(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.f3453h0 == 1) {
            if (!isEnabled()) {
                i9 = this.F0;
            } else if (!z9) {
                if (z8) {
                    i9 = this.G0;
                } else {
                    i9 = this.E0;
                }
            } else if (z8) {
                i9 = this.G0;
            } else {
                i9 = this.E0;
            }
            this.f3459n0 = i9;
        }
        b();
    }

    public void setHint(CharSequence charSequence) {
        if (this.S) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f3466t.f9249v;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f3466t.a(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f3468u.f9204y.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f3468u.f9204y.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f3468u.h(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f3468u.f9204y;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        o oVar = this.f3468u;
        CheckableImageButton checkableImageButton = oVar.f9204y;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = oVar.C;
            PorterDuff.Mode mode = oVar.D;
            TextInputLayout textInputLayout = oVar.f9198s;
            v4.d.b(textInputLayout, checkableImageButton, colorStateList, mode);
            v4.d.c0(textInputLayout, checkableImageButton, oVar.C);
        }
    }
}
