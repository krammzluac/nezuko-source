package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import h5.a;
import h5.c;
import h5.d;
import h5.e;
import j.t;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import l2.f;
import l2.g;
import m5.i;
import m5.k;
import p2.j;
import r2.h0;
import r2.i0;
import r2.n0;
import r2.y0;
import s4.h;
import s5.v;
import w4.c6;
import z4.b;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends t implements d, v, Checkable {
    public static final Rect O = new Rect();
    public static final int[] P = {R.attr.state_selected};
    public static final int[] Q = {R.attr.state_checkable};
    public CompoundButton.OnCheckedChangeListener A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public CharSequence I;
    public final c J;
    public boolean K;
    public final Rect L;
    public final RectF M;
    public final a N;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public e f3318w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public InsetDrawable f3319x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public RippleDrawable f3320y;
    public View.OnClickListener z;

    /* JADX WARN: Code duplicated, block: B:101:0x026a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0279  */
    /* JADX WARN: Code duplicated, block: B:107:0x029f  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:116:0x035d  */
    /* JADX WARN: Code duplicated, block: B:119:0x037a  */
    /* JADX WARN: Code duplicated, block: B:122:0x039a  */
    /* JADX WARN: Code duplicated, block: B:125:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:89:0x023a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0254  */
    public Chip(Context context, AttributeSet attributeSet) {
        TextUtils.TruncateAt truncateAt;
        b bVarA;
        b bVarA2;
        float dimension;
        float dimension2;
        float dimension3;
        float dimension4;
        TypedArray typedArrayObtainStyledAttributes;
        boolean zHasValue;
        int resourceId;
        int resourceId2;
        int resourceId3;
        super(w5.a.a(context, attributeSet, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, com.nezukosamp.game.R.attr.chipStyle);
        this.L = new Rect();
        this.M = new RectF();
        this.N = new a(0, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        e eVar = new e(context2, attributeSet);
        Context context3 = eVar.f4857w0;
        int[] iArr = y4.a.f10822d;
        TypedArray typedArrayE = k.e(context3, attributeSet, iArr, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        eVar.X0 = typedArrayE.hasValue(37);
        Context context4 = eVar.f4857w0;
        ColorStateList colorStateListL = c6.l(context4, typedArrayE, 24);
        if (eVar.P != colorStateListL) {
            eVar.P = colorStateListL;
            eVar.onStateChange(eVar.getState());
        }
        ColorStateList colorStateListL2 = c6.l(context4, typedArrayE, 11);
        if (eVar.Q != colorStateListL2) {
            eVar.Q = colorStateListL2;
            eVar.onStateChange(eVar.getState());
        }
        float dimension5 = typedArrayE.getDimension(19, 0.0f);
        if (eVar.R != dimension5) {
            eVar.R = dimension5;
            eVar.invalidateSelf();
            eVar.z();
        }
        if (typedArrayE.hasValue(12)) {
            eVar.F(typedArrayE.getDimension(12, 0.0f));
        }
        eVar.K(c6.l(context4, typedArrayE, 22));
        eVar.L(typedArrayE.getDimension(23, 0.0f));
        eVar.U(c6.l(context4, typedArrayE, 36));
        String text = typedArrayE.getText(5);
        text = text == null ? "" : text;
        if (!TextUtils.equals(eVar.W, text)) {
            eVar.W = text;
            eVar.C0.f6522d = true;
            eVar.invalidateSelf();
            eVar.z();
        }
        p5.d dVar = (!typedArrayE.hasValue(0) || (resourceId3 = typedArrayE.getResourceId(0, 0)) == 0) ? null : new p5.d(context4, resourceId3);
        dVar.f7097k = typedArrayE.getDimension(1, dVar.f7097k);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 23) {
            dVar.f7096j = c6.l(context4, typedArrayE, 2);
        }
        eVar.V(dVar);
        int i10 = typedArrayE.getInt(3, 0);
        if (i10 == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else {
            if (i10 != 2) {
                if (i10 == 3) {
                    truncateAt = TextUtils.TruncateAt.END;
                }
                eVar.J(typedArrayE.getBoolean(18, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                    eVar.J(typedArrayE.getBoolean(15, false));
                }
                eVar.G(c6.p(context4, typedArrayE, 14));
                if (typedArrayE.hasValue(17)) {
                    eVar.I(c6.l(context4, typedArrayE, 17));
                }
                eVar.H(typedArrayE.getDimension(16, -1.0f));
                eVar.R(typedArrayE.getBoolean(31, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                    eVar.R(typedArrayE.getBoolean(26, false));
                }
                eVar.M(c6.p(context4, typedArrayE, 25));
                eVar.Q(c6.l(context4, typedArrayE, 30));
                eVar.O(typedArrayE.getDimension(28, 0.0f));
                eVar.B(typedArrayE.getBoolean(6, false));
                eVar.E(typedArrayE.getBoolean(10, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                    eVar.E(typedArrayE.getBoolean(8, false));
                }
                eVar.C(c6.p(context4, typedArrayE, 7));
                if (typedArrayE.hasValue(9)) {
                    eVar.D(c6.l(context4, typedArrayE, 9));
                }
                if (typedArrayE.hasValue(39) || (resourceId2 = typedArrayE.getResourceId(39, 0)) == 0) {
                    bVarA = null;
                } else {
                    bVarA = b.a(context4, resourceId2);
                }
                eVar.f4847m0 = bVarA;
                if (typedArrayE.hasValue(33) || (resourceId = typedArrayE.getResourceId(33, 0)) == 0) {
                    bVarA2 = null;
                } else {
                    bVarA2 = b.a(context4, resourceId);
                }
                eVar.f4848n0 = bVarA2;
                dimension = typedArrayE.getDimension(21, 0.0f);
                if (eVar.f4849o0 != dimension) {
                    eVar.f4849o0 = dimension;
                    eVar.invalidateSelf();
                    eVar.z();
                }
                eVar.T(typedArrayE.getDimension(35, 0.0f));
                eVar.S(typedArrayE.getDimension(34, 0.0f));
                dimension2 = typedArrayE.getDimension(41, 0.0f);
                if (eVar.f4852r0 != dimension2) {
                    eVar.f4852r0 = dimension2;
                    eVar.invalidateSelf();
                    eVar.z();
                }
                dimension3 = typedArrayE.getDimension(40, 0.0f);
                if (eVar.f4853s0 != dimension3) {
                    eVar.f4853s0 = dimension3;
                    eVar.invalidateSelf();
                    eVar.z();
                }
                eVar.P(typedArrayE.getDimension(29, 0.0f));
                eVar.N(typedArrayE.getDimension(27, 0.0f));
                dimension4 = typedArrayE.getDimension(13, 0.0f);
                if (eVar.f4856v0 != dimension4) {
                    eVar.f4856v0 = dimension4;
                    eVar.invalidateSelf();
                    eVar.z();
                }
                eVar.W0 = typedArrayE.getDimensionPixelSize(4, Integer.MAX_VALUE);
                typedArrayE.recycle();
                k.a(context2, attributeSet, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action);
                k.b(context2, attributeSet, iArr, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action);
                this.F = typedArrayObtainStyledAttributes2.getBoolean(32, false);
                this.H = (int) Math.ceil(typedArrayObtainStyledAttributes2.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
                typedArrayObtainStyledAttributes2.recycle();
                setChipDrawable(eVar);
                eVar.l(n0.i(this));
                k.a(context2, attributeSet, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action);
                k.b(context2, attributeSet, iArr, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
                typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action);
                if (i9 < 23) {
                    setTextColor(c6.l(context2, typedArrayObtainStyledAttributes, 2));
                }
                zHasValue = typedArrayObtainStyledAttributes.hasValue(37);
                typedArrayObtainStyledAttributes.recycle();
                this.J = new c(this, this);
                e();
                if (!zHasValue) {
                    setOutlineProvider(new h5.b(this));
                }
                setChecked(this.B);
                setText(eVar.W);
                setEllipsize(eVar.U0);
                h();
                if (!this.f3318w.V0) {
                    setLines(1);
                    setHorizontallyScrolling(true);
                }
                setGravity(8388627);
                g();
                if (this.F) {
                    setMinHeight(this.H);
                }
                this.G = i0.d(this);
                super.setOnCheckedChangeListener(new w6.d(12, this));
            }
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        eVar.U0 = truncateAt;
        eVar.J(typedArrayE.getBoolean(18, false));
        if (attributeSet != null) {
            eVar.J(typedArrayE.getBoolean(15, false));
        }
        eVar.G(c6.p(context4, typedArrayE, 14));
        if (typedArrayE.hasValue(17)) {
            eVar.I(c6.l(context4, typedArrayE, 17));
        }
        eVar.H(typedArrayE.getDimension(16, -1.0f));
        eVar.R(typedArrayE.getBoolean(31, false));
        if (attributeSet != null) {
            eVar.R(typedArrayE.getBoolean(26, false));
        }
        eVar.M(c6.p(context4, typedArrayE, 25));
        eVar.Q(c6.l(context4, typedArrayE, 30));
        eVar.O(typedArrayE.getDimension(28, 0.0f));
        eVar.B(typedArrayE.getBoolean(6, false));
        eVar.E(typedArrayE.getBoolean(10, false));
        if (attributeSet != null) {
            eVar.E(typedArrayE.getBoolean(8, false));
        }
        eVar.C(c6.p(context4, typedArrayE, 7));
        if (typedArrayE.hasValue(9)) {
            eVar.D(c6.l(context4, typedArrayE, 9));
        }
        if (typedArrayE.hasValue(39)) {
            bVarA = null;
        } else {
            bVarA = null;
        }
        eVar.f4847m0 = bVarA;
        if (typedArrayE.hasValue(33)) {
            bVarA2 = null;
        } else {
            bVarA2 = null;
        }
        eVar.f4848n0 = bVarA2;
        dimension = typedArrayE.getDimension(21, 0.0f);
        if (eVar.f4849o0 != dimension) {
            eVar.f4849o0 = dimension;
            eVar.invalidateSelf();
            eVar.z();
        }
        eVar.T(typedArrayE.getDimension(35, 0.0f));
        eVar.S(typedArrayE.getDimension(34, 0.0f));
        dimension2 = typedArrayE.getDimension(41, 0.0f);
        if (eVar.f4852r0 != dimension2) {
            eVar.f4852r0 = dimension2;
            eVar.invalidateSelf();
            eVar.z();
        }
        dimension3 = typedArrayE.getDimension(40, 0.0f);
        if (eVar.f4853s0 != dimension3) {
            eVar.f4853s0 = dimension3;
            eVar.invalidateSelf();
            eVar.z();
        }
        eVar.P(typedArrayE.getDimension(29, 0.0f));
        eVar.N(typedArrayE.getDimension(27, 0.0f));
        dimension4 = typedArrayE.getDimension(13, 0.0f);
        if (eVar.f4856v0 != dimension4) {
            eVar.f4856v0 = dimension4;
            eVar.invalidateSelf();
            eVar.z();
        }
        eVar.W0 = typedArrayE.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayE.recycle();
        k.a(context2, attributeSet, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action);
        k.b(context2, attributeSet, iArr, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action);
        this.F = typedArrayObtainStyledAttributes3.getBoolean(32, false);
        this.H = (int) Math.ceil(typedArrayObtainStyledAttributes3.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
        typedArrayObtainStyledAttributes3.recycle();
        setChipDrawable(eVar);
        eVar.l(n0.i(this));
        k.a(context2, attributeSet, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action);
        k.b(context2, attributeSet, iArr, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action);
        if (i9 < 23) {
            setTextColor(c6.l(context2, typedArrayObtainStyledAttributes, 2));
        }
        zHasValue = typedArrayObtainStyledAttributes.hasValue(37);
        typedArrayObtainStyledAttributes.recycle();
        this.J = new c(this, this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new h5.b(this));
        }
        setChecked(this.B);
        setText(eVar.W);
        setEllipsize(eVar.U0);
        h();
        if (!this.f3318w.V0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.F) {
            setMinHeight(this.H);
        }
        this.G = i0.d(this);
        super.setOnCheckedChangeListener(new w6.d(12, this));
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.M;
        rectF.setEmpty();
        if (c() && this.z != null) {
            e eVar = this.f3318w;
            Rect bounds = eVar.getBounds();
            rectF.setEmpty();
            if (eVar.Y()) {
                float f9 = eVar.f4856v0 + eVar.f4855u0 + eVar.f4841g0 + eVar.f4854t0 + eVar.f4853s0;
                if (h.F(eVar) == 0) {
                    float f10 = bounds.right;
                    rectF.right = f10;
                    rectF.left = f10 - f9;
                } else {
                    float f11 = bounds.left;
                    rectF.left = f11;
                    rectF.right = f11 + f9;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i9 = (int) closeIconTouchBounds.left;
        int i10 = (int) closeIconTouchBounds.top;
        int i11 = (int) closeIconTouchBounds.right;
        int i12 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.L;
        rect.set(i9, i10, i11, i12);
        return rect;
    }

    private p5.d getTextAppearance() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.C0.f6524f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.D != z) {
            this.D = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.C != z) {
            this.C = z;
            refreshDrawableState();
        }
    }

    public final void b(int i9) {
        this.H = i9;
        if (!this.F) {
            InsetDrawable insetDrawable = this.f3319x;
            if (insetDrawable == null) {
                int[] iArr = q5.d.f7451a;
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f3319x = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = q5.d.f7451a;
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i9 - ((int) this.f3318w.R));
        int iMax2 = Math.max(0, i9 - this.f3318w.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f3319x;
            if (insetDrawable2 == null) {
                int[] iArr3 = q5.d.f7451a;
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f3319x = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = q5.d.f7451a;
                    f();
                    return;
                }
                return;
            }
        }
        int i10 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i11 = iMax > 0 ? iMax / 2 : 0;
        if (this.f3319x != null) {
            Rect rect = new Rect();
            this.f3319x.getPadding(rect);
            if (rect.top == i11 && rect.bottom == i11 && rect.left == i10 && rect.right == i10) {
                int[] iArr5 = q5.d.f7451a;
                f();
                return;
            }
        }
        if (getMinHeight() != i9) {
            setMinHeight(i9);
        }
        if (getMinWidth() != i9) {
            setMinWidth(i9);
        }
        this.f3319x = new InsetDrawable((Drawable) this.f3318w, i10, i11, i10, i11);
        int[] iArr6 = q5.d.f7451a;
        f();
    }

    public final boolean c() {
        e eVar = this.f3318w;
        if (eVar != null) {
            Object obj = eVar.f4838d0;
            if (obj == null) {
                obj = null;
            } else if (obj instanceof f) {
                obj = ((g) ((f) obj)).f6325x;
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean d() {
        e eVar = this.f3318w;
        return eVar != null && eVar.f4843i0;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i9;
        if (!this.K) {
            return super.dispatchHoverEvent(motionEvent);
        }
        c cVar = this.J;
        AccessibilityManager accessibilityManager = cVar.f10958h;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x8 = motionEvent.getX();
                float y8 = motionEvent.getY();
                Chip chip = cVar.f4834q;
                int i10 = (chip.c() && chip.getCloseIconTouchBounds().contains(x8, y8)) ? 1 : 0;
                int i11 = cVar.f10963m;
                if (i11 != i10) {
                    cVar.f10963m = i10;
                    cVar.q(i10, 128);
                    cVar.q(i11, 256);
                }
                if (i10 != Integer.MIN_VALUE) {
                    return true;
                }
            } else if (action == 10 && (i9 = cVar.f10963m) != Integer.MIN_VALUE) {
                if (i9 == Integer.MIN_VALUE) {
                    return true;
                }
                cVar.f10963m = Integer.MIN_VALUE;
                cVar.q(Integer.MIN_VALUE, 128);
                cVar.q(i9, 256);
                return true;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3 A[RETURN] */
    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zM;
        int i9;
        Chip chip;
        View.OnClickListener onClickListener;
        if (!this.K) {
            return super.dispatchKeyEvent(keyEvent);
        }
        c cVar = this.J;
        cVar.getClass();
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i10 = 0;
                int i11 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i11 = 33;
                                } else if (keyCode == 21) {
                                    i11 = 17;
                                } else if (keyCode != 22) {
                                    i11 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                zM = false;
                                while (i10 < repeatCount && cVar.m(i11, null)) {
                                    i10++;
                                    zM = true;
                                }
                                if (zM) {
                                    if (cVar.f10962l != Integer.MIN_VALUE) {
                                        return true;
                                    }
                                }
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i9 = cVar.f10962l;
                                if (i9 != Integer.MIN_VALUE) {
                                    chip = cVar.f4834q;
                                    if (i9 == 0) {
                                        chip.performClick();
                                    } else if (i9 == 1) {
                                        chip.playSoundEffect(0);
                                        onClickListener = chip.z;
                                        if (onClickListener != null) {
                                            onClickListener.onClick(chip);
                                            i10 = 1;
                                        }
                                        if (chip.K) {
                                            chip.J.q(1, 1);
                                        }
                                    }
                                }
                                if (cVar.f10962l != Integer.MIN_VALUE) {
                                    return true;
                                }
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i9 = cVar.f10962l;
                    if (i9 != Integer.MIN_VALUE) {
                        chip = cVar.f4834q;
                        if (i9 == 0) {
                            chip.performClick();
                        } else if (i9 == 1) {
                            chip.playSoundEffect(0);
                            onClickListener = chip.z;
                            if (onClickListener != null) {
                                onClickListener.onClick(chip);
                                i10 = 1;
                            }
                            if (chip.K) {
                                chip.J.q(1, 1);
                            }
                        }
                    }
                    if (cVar.f10962l != Integer.MIN_VALUE) {
                        return true;
                    }
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    zM = cVar.m(2, null);
                } else if (keyEvent.hasModifiers(1)) {
                    zM = cVar.m(1, null);
                }
                if (zM) {
                    if (cVar.f10962l != Integer.MIN_VALUE) {
                        return true;
                    }
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    @Override // j.t, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i9;
        super.drawableStateChanged();
        e eVar = this.f3318w;
        if (eVar == null || !e.y(eVar.f4838d0)) {
            return;
        }
        e eVar2 = this.f3318w;
        ?? IsEnabled = isEnabled();
        if (this.E) {
            i9 = IsEnabled;
            i9 = IsEnabled + 1;
        }
        i9 = IsEnabled;
        int i10 = i9;
        if (this.D) {
            i10 = i9 + 1;
        }
        int i11 = i10;
        if (this.C) {
            i11 = i10 + 1;
        }
        int i12 = i11;
        if (isChecked()) {
            i12 = i11 + 1;
        }
        int[] iArr = new int[i12];
        int i13 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i13 = 1;
        }
        if (this.E) {
            iArr[i13] = 16842908;
            i13++;
        }
        if (this.D) {
            iArr[i13] = 16843623;
            i13++;
        }
        if (this.C) {
            iArr[i13] = 16842919;
            i13++;
        }
        if (isChecked()) {
            iArr[i13] = 16842913;
        }
        if (Arrays.equals(eVar2.Q0, iArr)) {
            return;
        }
        eVar2.Q0 = iArr;
        if (eVar2.Y() && eVar2.A(eVar2.getState(), iArr)) {
            invalidate();
        }
    }

    public final void e() {
        boolean z;
        e eVar;
        if (!c() || (eVar = this.f3318w) == null || !eVar.f4837c0 || this.z == null) {
            y0.p(this, null);
            z = false;
        } else {
            y0.p(this, this.J);
            z = true;
        }
        this.K = z;
    }

    public final void f() {
        this.f3320y = new RippleDrawable(q5.d.a(this.f3318w.V), getBackgroundDrawable(), null);
        e eVar = this.f3318w;
        if (eVar.R0) {
            eVar.R0 = false;
            eVar.S0 = null;
            eVar.onStateChange(eVar.getState());
        }
        RippleDrawable rippleDrawable = this.f3320y;
        WeakHashMap weakHashMap = y0.f7923a;
        h0.q(this, rippleDrawable);
        g();
    }

    public final void g() {
        e eVar;
        if (TextUtils.isEmpty(getText()) || (eVar = this.f3318w) == null) {
            return;
        }
        int iV = (int) (eVar.v() + eVar.f4856v0 + eVar.f4853s0);
        e eVar2 = this.f3318w;
        int iU = (int) (eVar2.u() + eVar2.f4849o0 + eVar2.f4852r0);
        if (this.f3319x != null) {
            Rect rect = new Rect();
            this.f3319x.getPadding(rect);
            iU += rect.left;
            iV += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = y0.f7923a;
        i0.k(this, iU, paddingTop, iV, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.I)) {
            return this.I;
        }
        if (!d()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f3319x;
        return insetDrawable == null ? this.f3318w : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4845k0;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4846l0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.Q;
        }
        return null;
    }

    public float getChipCornerRadius() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return Math.max(0.0f, eVar.w());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f3318w;
    }

    public float getChipEndPadding() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4856v0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.graphics.drawable.Drawable] */
    public Drawable getChipIcon() {
        Object obj;
        e eVar = this.f3318w;
        if (eVar == null || (obj = eVar.Y) == null) {
            return null;
        }
        if (obj instanceof f) {
            obj = ((g) ((f) obj)).f6325x;
        }
        return obj;
    }

    public float getChipIconSize() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4835a0;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.Z;
        }
        return null;
    }

    public float getChipMinHeight() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.R;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4849o0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.T;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.U;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.graphics.drawable.Drawable] */
    public Drawable getCloseIcon() {
        Object obj;
        e eVar = this.f3318w;
        if (eVar == null || (obj = eVar.f4838d0) == null) {
            return null;
        }
        if (obj instanceof f) {
            obj = ((g) ((f) obj)).f6325x;
        }
        return obj;
    }

    public CharSequence getCloseIconContentDescription() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4842h0;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4855u0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4841g0;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4854t0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4840f0;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.U0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.K) {
            c cVar = this.J;
            if (cVar.f10962l == 1 || cVar.f10961k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public b getHideMotionSpec() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4848n0;
        }
        return null;
    }

    public float getIconEndPadding() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4851q0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4850p0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.V;
        }
        return null;
    }

    public s5.k getShapeAppearanceModel() {
        return this.f3318w.f8527s.f8506a;
    }

    public b getShowMotionSpec() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4847m0;
        }
        return null;
    }

    public float getTextEndPadding() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4853s0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        e eVar = this.f3318w;
        if (eVar != null) {
            return eVar.f4852r0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        e eVar = this.f3318w;
        if (eVar != null) {
            paint.drawableState = eVar.getState();
        }
        p5.d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.N);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c6.v(this, this.f3318w);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, P);
        }
        if (d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, Q);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i9, Rect rect) {
        super.onFocusChanged(z, i9, rect);
        if (this.K) {
            c cVar = this.J;
            int i10 = cVar.f10962l;
            if (i10 != Integer.MIN_VALUE) {
                cVar.j(i10);
            }
            if (z) {
                cVar.m(i9, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean zContains;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                zContains = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(zContains);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(d());
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i9) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i9) {
        super.onRtlPropertiesChanged(i9);
        if (this.G != i9) {
            this.G = i9;
            g();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.C) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                }
                if (super.onTouchEvent(motionEvent)) {
                    return false;
                }
            } else {
                if (this.C) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.z;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.K) {
                        this.J.q(1, 1);
                    }
                    z = true;
                }
                setCloseIconPressed(false);
                if (!z) {
                    if (super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                }
            }
            z = false;
            setCloseIconPressed(false);
            if (!z) {
                if (super.onTouchEvent(motionEvent)) {
                    return false;
                }
            }
        } else if (zContains) {
            setCloseIconPressed(true);
        } else if (super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.I = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f3320y) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i9) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // j.t, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f3320y) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // j.t, android.view.View
    public void setBackgroundResource(int i9) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.B(z);
        }
    }

    public void setCheckableResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.B(eVar.f4857w0.getResources().getBoolean(i9));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        e eVar = this.f3318w;
        if (eVar == null) {
            this.B = z;
        } else if (eVar.f4843i0) {
            super.setChecked(z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.C(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i9) {
        setCheckedIconVisible(i9);
    }

    public void setCheckedIconResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.C(j7.h.n(eVar.f4857w0, i9));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.D(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.D(i2.h.c(eVar.f4857w0, i9));
        }
    }

    public void setCheckedIconVisible(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.E(eVar.f4857w0.getResources().getBoolean(i9));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        e eVar = this.f3318w;
        if (eVar == null || eVar.Q == colorStateList) {
            return;
        }
        eVar.Q = colorStateList;
        eVar.onStateChange(eVar.getState());
    }

    public void setChipBackgroundColorResource(int i9) {
        ColorStateList colorStateListC;
        e eVar = this.f3318w;
        if (eVar == null || eVar.Q == (colorStateListC = i2.h.c(eVar.f4857w0, i9))) {
            return;
        }
        eVar.Q = colorStateListC;
        eVar.onStateChange(eVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.F(f9);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.F(eVar.f4857w0.getResources().getDimension(i9));
        }
    }

    public void setChipDrawable(e eVar) {
        e eVar2 = this.f3318w;
        if (eVar2 != eVar) {
            if (eVar2 != null) {
                eVar2.T0 = new WeakReference(null);
            }
            this.f3318w = eVar;
            eVar.V0 = false;
            eVar.T0 = new WeakReference(this);
            b(this.H);
        }
    }

    public void setChipEndPadding(float f9) {
        e eVar = this.f3318w;
        if (eVar == null || eVar.f4856v0 == f9) {
            return;
        }
        eVar.f4856v0 = f9;
        eVar.invalidateSelf();
        eVar.z();
    }

    public void setChipEndPaddingResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            float dimension = eVar.f4857w0.getResources().getDimension(i9);
            if (eVar.f4856v0 != dimension) {
                eVar.f4856v0 = dimension;
                eVar.invalidateSelf();
                eVar.z();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.G(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i9) {
        setChipIconVisible(i9);
    }

    public void setChipIconResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.G(j7.h.n(eVar.f4857w0, i9));
        }
    }

    public void setChipIconSize(float f9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.H(f9);
        }
    }

    public void setChipIconSizeResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.H(eVar.f4857w0.getResources().getDimension(i9));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.I(colorStateList);
        }
    }

    public void setChipIconTintResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.I(i2.h.c(eVar.f4857w0, i9));
        }
    }

    public void setChipIconVisible(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.J(eVar.f4857w0.getResources().getBoolean(i9));
        }
    }

    public void setChipMinHeight(float f9) {
        e eVar = this.f3318w;
        if (eVar == null || eVar.R == f9) {
            return;
        }
        eVar.R = f9;
        eVar.invalidateSelf();
        eVar.z();
    }

    public void setChipMinHeightResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            float dimension = eVar.f4857w0.getResources().getDimension(i9);
            if (eVar.R != dimension) {
                eVar.R = dimension;
                eVar.invalidateSelf();
                eVar.z();
            }
        }
    }

    public void setChipStartPadding(float f9) {
        e eVar = this.f3318w;
        if (eVar == null || eVar.f4849o0 == f9) {
            return;
        }
        eVar.f4849o0 = f9;
        eVar.invalidateSelf();
        eVar.z();
    }

    public void setChipStartPaddingResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            float dimension = eVar.f4857w0.getResources().getDimension(i9);
            if (eVar.f4849o0 != dimension) {
                eVar.f4849o0 = dimension;
                eVar.invalidateSelf();
                eVar.z();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.K(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.K(i2.h.c(eVar.f4857w0, i9));
        }
    }

    public void setChipStrokeWidth(float f9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.L(f9);
        }
    }

    public void setChipStrokeWidthResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.L(eVar.f4857w0.getResources().getDimension(i9));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i9) {
        setText(getResources().getString(i9));
    }

    public void setCloseIcon(Drawable drawable) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.M(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        e eVar = this.f3318w;
        if (eVar == null || eVar.f4842h0 == charSequence) {
            return;
        }
        String str = p2.b.f7050d;
        Locale locale = Locale.getDefault();
        int i9 = p2.k.f7068a;
        p2.b bVar = j.a(locale) == 1 ? p2.b.f7053g : p2.b.f7052f;
        eVar.f4842h0 = bVar.c(charSequence, bVar.f7056c);
        eVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i9) {
        setCloseIconVisible(i9);
    }

    public void setCloseIconEndPadding(float f9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.N(f9);
        }
    }

    public void setCloseIconEndPaddingResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.N(eVar.f4857w0.getResources().getDimension(i9));
        }
    }

    public void setCloseIconResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.M(j7.h.n(eVar.f4857w0, i9));
        }
        e();
    }

    public void setCloseIconSize(float f9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.O(f9);
        }
    }

    public void setCloseIconSizeResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.O(eVar.f4857w0.getResources().getDimension(i9));
        }
    }

    public void setCloseIconStartPadding(float f9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.P(f9);
        }
    }

    public void setCloseIconStartPaddingResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.P(eVar.f4857w0.getResources().getDimension(i9));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.Q(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.Q(i2.h.c(eVar.f4857w0, i9));
        }
    }

    public void setCloseIconVisible(int i9) {
        setCloseIconVisible(getResources().getBoolean(i9));
    }

    @Override // j.t, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // j.t, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i9, int i10, int i11, int i12) {
        if (i9 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i9, i10, i11, i12);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i9, int i10, int i11, int i12) {
        if (i9 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i9, i10, i11, i12);
    }

    @Override // android.view.View
    public void setElevation(float f9) {
        super.setElevation(f9);
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.l(f9);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f3318w == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.U0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.F = z;
        b(this.H);
    }

    @Override // android.widget.TextView
    public void setGravity(int i9) {
        if (i9 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i9);
        }
    }

    public void setHideMotionSpec(b bVar) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.f4848n0 = bVar;
        }
    }

    public void setHideMotionSpecResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.f4848n0 = b.a(eVar.f4857w0, i9);
        }
    }

    public void setIconEndPadding(float f9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.S(f9);
        }
    }

    public void setIconEndPaddingResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.S(eVar.f4857w0.getResources().getDimension(i9));
        }
    }

    public void setIconStartPadding(float f9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.T(f9);
        }
    }

    public void setIconStartPaddingResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.T(eVar.f4857w0.getResources().getDimension(i9));
        }
    }

    public void setInternalOnCheckedChangeListener(m5.e eVar) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i9) {
        if (this.f3318w == null) {
            return;
        }
        super.setLayoutDirection(i9);
    }

    @Override // android.widget.TextView
    public void setLines(int i9) {
        if (i9 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i9);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i9) {
        if (i9 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i9);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i9) {
        super.setMaxWidth(i9);
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.W0 = i9;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i9) {
        if (i9 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i9);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.A = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.z = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.U(colorStateList);
        }
        if (this.f3318w.R0) {
            return;
        }
        f();
    }

    public void setRippleColorResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.U(i2.h.c(eVar.f4857w0, i9));
            if (this.f3318w.R0) {
                return;
            }
            f();
        }
    }

    @Override // s5.v
    public void setShapeAppearanceModel(s5.k kVar) {
        this.f3318w.setShapeAppearanceModel(kVar);
    }

    public void setShowMotionSpec(b bVar) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.f4847m0 = bVar;
        }
    }

    public void setShowMotionSpecResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.f4847m0 = b.a(eVar.f4857w0, i9);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        e eVar = this.f3318w;
        if (eVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(eVar.V0 ? null : charSequence, bufferType);
        e eVar2 = this.f3318w;
        if (eVar2 == null || TextUtils.equals(eVar2.W, charSequence)) {
            return;
        }
        eVar2.W = charSequence;
        eVar2.C0.f6522d = true;
        eVar2.invalidateSelf();
        eVar2.z();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i9) {
        super.setTextAppearance(i9);
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.V(new p5.d(eVar.f4857w0, i9));
        }
        h();
    }

    public void setTextAppearanceResource(int i9) {
        setTextAppearance(getContext(), i9);
    }

    public void setTextEndPadding(float f9) {
        e eVar = this.f3318w;
        if (eVar == null || eVar.f4853s0 == f9) {
            return;
        }
        eVar.f4853s0 = f9;
        eVar.invalidateSelf();
        eVar.z();
    }

    public void setTextEndPaddingResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            float dimension = eVar.f4857w0.getResources().getDimension(i9);
            if (eVar.f4853s0 != dimension) {
                eVar.f4853s0 = dimension;
                eVar.invalidateSelf();
                eVar.z();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i9, float f9) {
        super.setTextSize(i9, f9);
        e eVar = this.f3318w;
        if (eVar != null) {
            float fApplyDimension = TypedValue.applyDimension(i9, f9, getResources().getDisplayMetrics());
            i iVar = eVar.C0;
            p5.d dVar = iVar.f6524f;
            if (dVar != null) {
                dVar.f7097k = fApplyDimension;
                iVar.f6519a.setTextSize(fApplyDimension);
                eVar.z();
                eVar.invalidateSelf();
            }
        }
        h();
    }

    public void setTextStartPadding(float f9) {
        e eVar = this.f3318w;
        if (eVar == null || eVar.f4852r0 == f9) {
            return;
        }
        eVar.f4852r0 = f9;
        eVar.invalidateSelf();
        eVar.z();
    }

    public void setTextStartPaddingResource(int i9) {
        e eVar = this.f3318w;
        if (eVar != null) {
            float dimension = eVar.f4857w0.getResources().getDimension(i9);
            if (eVar.f4852r0 != dimension) {
                eVar.f4852r0 = dimension;
                eVar.invalidateSelf();
                eVar.z();
            }
        }
    }

    public void setCloseIconVisible(boolean z) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.R(z);
        }
        e();
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public void setCheckedIconVisible(boolean z) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.E(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.J(z);
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i9) {
        super.setTextAppearance(context, i9);
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.V(new p5.d(eVar.f4857w0, i9));
        }
        h();
    }

    public void setTextAppearance(p5.d dVar) {
        e eVar = this.f3318w;
        if (eVar != null) {
            eVar.V(dVar);
        }
        h();
    }
}
