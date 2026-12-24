package j;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class q3 extends CompoundButton {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final n3 f5447m0 = new n3(Float.class, "thumbPos", 0);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final int[] f5448n0 = {R.attr.state_checked};
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public int E;
    public boolean F;
    public CharSequence G;
    public CharSequence H;
    public CharSequence I;
    public CharSequence J;
    public boolean K;
    public int L;
    public final int M;
    public float N;
    public float O;
    public final VelocityTracker P;
    public final int Q;
    public float R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f5449a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f5450b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f5451c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final TextPaint f5452d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ColorStateList f5453e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public StaticLayout f5454f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public StaticLayout f5455g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final g.a f5456h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ObjectAnimator f5457i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public z f5458j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public p3 f5459k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final Rect f5460l0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Drawable f5461s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ColorStateList f5462t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PorterDuff.Mode f5463u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5464v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5465w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Drawable f5466x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f5467y;
    public PorterDuff.Mode z;

    public q3(Context context, AttributeSet attributeSet) {
        Typeface typeface;
        int resourceId;
        super(context, attributeSet, com.nezukosamp.game.R.attr.materialSwitchStyle);
        this.f5462t = null;
        this.f5463u = null;
        this.f5464v = false;
        this.f5465w = false;
        this.f5467y = null;
        this.z = null;
        this.A = false;
        this.B = false;
        this.P = VelocityTracker.obtain();
        this.f5451c0 = true;
        this.f5460l0 = new Rect();
        r3.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f5452d0 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = c.a.f2375w;
        d.e eVar = new d.e(context, context.obtainStyledAttributes(attributeSet, iArr, com.nezukosamp.game.R.attr.materialSwitchStyle, 0));
        r2.y0.o(this, context, iArr, attributeSet, (TypedArray) eVar.f3640u, com.nezukosamp.game.R.attr.materialSwitchStyle);
        Drawable drawableM = eVar.m(2);
        this.f5461s = drawableM;
        if (drawableM != null) {
            drawableM.setCallback(this);
        }
        Drawable drawableM2 = eVar.m(11);
        this.f5466x = drawableM2;
        if (drawableM2 != null) {
            drawableM2.setCallback(this);
        }
        setTextOnInternal(eVar.u(0));
        setTextOffInternal(eVar.u(1));
        this.K = eVar.i(3, true);
        this.C = eVar.l(8, 0);
        this.D = eVar.l(5, 0);
        this.E = eVar.l(6, 0);
        this.F = eVar.i(4, false);
        ColorStateList colorStateListJ = eVar.j(9);
        if (colorStateListJ != null) {
            this.f5462t = colorStateListJ;
            this.f5464v = true;
        }
        PorterDuff.Mode modeC = t1.c(eVar.q(10, -1), null);
        if (this.f5463u != modeC) {
            this.f5463u = modeC;
            this.f5465w = true;
        }
        if (this.f5464v || this.f5465w) {
            a();
        }
        ColorStateList colorStateListJ2 = eVar.j(12);
        if (colorStateListJ2 != null) {
            this.f5467y = colorStateListJ2;
            this.A = true;
        }
        PorterDuff.Mode modeC2 = t1.c(eVar.q(13, -1), null);
        if (this.z != modeC2) {
            this.z = modeC2;
            this.B = true;
        }
        if (this.A || this.B) {
            b();
        }
        int iS = eVar.s(7, 0);
        if (iS != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iS, c.a.f2376x);
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = i2.h.c(context, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(3) : colorStateList;
            this.f5453e0 = colorStateList == null ? getTextColors() : colorStateList;
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f9 = dimensionPixelSize;
                if (f9 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f9);
                    requestLayout();
                }
            }
            int i9 = typedArrayObtainStyledAttributes.getInt(1, -1);
            int i10 = typedArrayObtainStyledAttributes.getInt(2, -1);
            if (i9 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i9 != 2) {
                typeface = i9 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i10 > 0) {
                Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i10) : Typeface.create(typeface, i10);
                setSwitchTypeface(typefaceDefaultFromStyle);
                int i11 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i10;
                textPaint.setFakeBoldText((i11 & 1) != 0);
                textPaint.setTextSkewX((2 & i11) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                g.a aVar = new g.a();
                aVar.f4427a = context2.getResources().getConfiguration().locale;
                this.f5456h0 = aVar;
            } else {
                this.f5456h0 = null;
            }
            setTextOnInternal(this.G);
            setTextOffInternal(this.I);
            typedArrayObtainStyledAttributes.recycle();
        }
        new e1(this).f(attributeSet, com.nezukosamp.game.R.attr.materialSwitchStyle);
        eVar.z();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.M = viewConfiguration.getScaledTouchSlop();
        this.Q = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(attributeSet, com.nezukosamp.game.R.attr.materialSwitchStyle);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private z getEmojiTextViewHelper() {
        if (this.f5458j0 == null) {
            this.f5458j0 = new z(this);
        }
        return this.f5458j0;
    }

    private boolean getTargetCheckedState() {
        return this.R > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((g4.a(this) ? 1.0f - this.R : this.R) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f5466x;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f5460l0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f5461s;
        Rect rectB = drawable2 != null ? t1.b(drawable2) : t1.f5502c;
        return ((((this.S - this.U) - rect.left) - rect.right) - rectB.left) - rectB.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.I = charSequence;
        z emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodV = ((v1.s) emojiTextViewHelper.f5589b.f3661t).v(this.f5456h0);
        if (transformationMethodV != null) {
            charSequence = transformationMethodV.getTransformation(charSequence, this);
        }
        this.J = charSequence;
        this.f5455g0 = null;
        if (this.K) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.G = charSequence;
        z emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodV = ((v1.s) emojiTextViewHelper.f5589b.f3661t).v(this.f5456h0);
        if (transformationMethodV != null) {
            charSequence = transformationMethodV.getTransformation(charSequence, this);
        }
        this.H = charSequence;
        this.f5454f0 = null;
        if (this.K) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f5461s;
        if (drawable != null) {
            if (this.f5464v || this.f5465w) {
                Drawable drawableMutate = s4.h.s0(drawable).mutate();
                this.f5461s = drawableMutate;
                if (this.f5464v) {
                    l2.b.h(drawableMutate, this.f5462t);
                }
                if (this.f5465w) {
                    l2.b.i(this.f5461s, this.f5463u);
                }
                if (this.f5461s.isStateful()) {
                    this.f5461s.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f5466x;
        if (drawable != null) {
            if (this.A || this.B) {
                Drawable drawableMutate = s4.h.s0(drawable).mutate();
                this.f5466x = drawableMutate;
                if (this.A) {
                    l2.b.h(drawableMutate, this.f5467y);
                }
                if (this.B) {
                    l2.b.i(this.f5466x, this.z);
                }
                if (this.f5466x.isStateful()) {
                    this.f5466x.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.G);
        setTextOffInternal(this.I);
        requestLayout();
    }

    public final void d() {
        if (this.f5459k0 == null && ((v1.s) this.f5458j0.f5589b.f3661t).s() && androidx.emoji2.text.l.c()) {
            androidx.emoji2.text.l lVarA = androidx.emoji2.text.l.a();
            int iB = lVarA.b();
            if (iB == 3 || iB == 0) {
                p3 p3Var = new p3(this);
                this.f5459k0 = p3Var;
                lVarA.h(p3Var);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i9;
        int i10;
        int i11 = this.V;
        int i12 = this.W;
        int i13 = this.f5449a0;
        int i14 = this.f5450b0;
        int thumbOffset = getThumbOffset() + i11;
        Drawable drawable = this.f5461s;
        Rect rectB = drawable != null ? t1.b(drawable) : t1.f5502c;
        Drawable drawable2 = this.f5466x;
        Rect rect = this.f5460l0;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i15 = rect.left;
            thumbOffset += i15;
            if (rectB != null) {
                int i16 = rectB.left;
                if (i16 > i15) {
                    i11 += i16 - i15;
                }
                int i17 = rectB.top;
                int i18 = rect.top;
                i9 = i17 > i18 ? (i17 - i18) + i12 : i12;
                int i19 = rectB.right;
                int i20 = rect.right;
                if (i19 > i20) {
                    i13 -= i19 - i20;
                }
                int i21 = rectB.bottom;
                int i22 = rect.bottom;
                if (i21 > i22) {
                    i10 = i14 - (i21 - i22);
                }
                this.f5466x.setBounds(i11, i9, i13, i10);
            } else {
                i9 = i12;
            }
            i10 = i14;
            this.f5466x.setBounds(i11, i9, i13, i10);
        }
        Drawable drawable3 = this.f5461s;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i23 = thumbOffset - rect.left;
            int i24 = thumbOffset + this.U + rect.right;
            this.f5461s.setBounds(i23, i12, i24, i14);
            Drawable background = getBackground();
            if (background != null) {
                l2.b.f(background, i23, i12, i24, i14);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f9, float f10) {
        super.drawableHotspotChanged(f9, f10);
        Drawable drawable = this.f5461s;
        if (drawable != null) {
            l2.b.e(drawable, f9, f10);
        }
        Drawable drawable2 = this.f5466x;
        if (drawable2 != null) {
            l2.b.e(drawable2, f9, f10);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f5461s;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f5466x;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!g4.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.S;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.E : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (g4.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.S;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.E : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return q4.a.I0(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.K;
    }

    public boolean getSplitTrack() {
        return this.F;
    }

    public int getSwitchMinWidth() {
        return this.D;
    }

    public int getSwitchPadding() {
        return this.E;
    }

    public CharSequence getTextOff() {
        return this.I;
    }

    public CharSequence getTextOn() {
        return this.G;
    }

    public Drawable getThumbDrawable() {
        return this.f5461s;
    }

    public final float getThumbPosition() {
        return this.R;
    }

    public int getThumbTextPadding() {
        return this.C;
    }

    public ColorStateList getThumbTintList() {
        return this.f5462t;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f5463u;
    }

    public Drawable getTrackDrawable() {
        return this.f5466x;
    }

    public ColorStateList getTrackTintList() {
        return this.f5467y;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.z;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5461s;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f5466x;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f5457i0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f5457i0.end();
        this.f5457i0 = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f5448n0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f5466x;
        Rect rect = this.f5460l0;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i9 = this.W;
        int i10 = this.f5450b0;
        int i11 = i9 + rect.top;
        int i12 = i10 - rect.bottom;
        Drawable drawable2 = this.f5461s;
        if (drawable != null) {
            if (!this.F || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectB = t1.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectB.left;
                rect.right -= rectB.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.f5454f0 : this.f5455g0;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f5453e0;
            TextPaint textPaint = this.f5452d0;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i11 + i12) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.G : this.I;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z, i9, i10, i11, i12);
        int iMax2 = 0;
        if (this.f5461s != null) {
            Drawable drawable = this.f5466x;
            Rect rect = this.f5460l0;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectB = t1.b(this.f5461s);
            iMax = Math.max(0, rectB.left - rect.left);
            iMax2 = Math.max(0, rectB.right - rect.right);
        } else {
            iMax = 0;
        }
        if (g4.a(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.S + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.S) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i13 = this.T;
            int i14 = height2 - (i13 / 2);
            height = i13 + i14;
            paddingTop = i14;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.T + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.T;
        }
        this.V = paddingLeft;
        this.W = paddingTop;
        this.f5450b0 = height;
        this.f5449a0 = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i9, int i10) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int intrinsicHeight2 = 0;
        if (this.K) {
            StaticLayout staticLayout = this.f5454f0;
            TextPaint textPaint = this.f5452d0;
            if (staticLayout == null) {
                CharSequence charSequence = this.H;
                this.f5454f0 = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f5455g0 == null) {
                CharSequence charSequence2 = this.J;
                this.f5455g0 = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f5461s;
        Rect rect = this.f5460l0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f5461s.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f5461s.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.K) {
            iMax = (this.C * 2) + Math.max(this.f5454f0.getWidth(), this.f5455g0.getWidth());
        } else {
            iMax = 0;
        }
        this.U = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f5466x;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f5466x.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f5461s;
        if (drawable3 != null) {
            Rect rectB = t1.b(drawable3);
            iMax2 = Math.max(iMax2, rectB.left);
            iMax3 = Math.max(iMax3, rectB.right);
        }
        int iMax4 = this.f5451c0 ? Math.max(this.D, (this.U * 2) + iMax2 + iMax3) : this.D;
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.S = iMax4;
        this.T = iMax5;
        super.onMeasure(i9, i10);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.G : this.I;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Code duplicated, block: B:42:0x0095  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f9;
        VelocityTracker velocityTracker = this.P;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i9 = this.M;
        if (actionMasked != 0) {
            float f10 = 0.0f;
            if (actionMasked == 1) {
                if (this.L == 2) {
                    this.L = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    zIsChecked = isChecked();
                    if (z) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.Q) {
                            targetCheckedState = g4.a(this) ? xVelocity > 0.0f : xVelocity < 0.0f;
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.L = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i10 = this.L;
                if (i10 == 1) {
                    float x8 = motionEvent.getX();
                    float y8 = motionEvent.getY();
                    if (Math.abs(x8 - this.N) > i9 || Math.abs(y8 - this.O) > i9) {
                        this.L = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.N = x8;
                        this.O = y8;
                        return true;
                    }
                } else if (i10 == 2) {
                    float x9 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f11 = x9 - this.N;
                    if (thumbScrollRange != 0) {
                        f9 = f11 / thumbScrollRange;
                    } else {
                        f9 = f11 > 0.0f ? 1.0f : -1.0f;
                    }
                    if (g4.a(this)) {
                        f9 = -f9;
                    }
                    float f12 = this.R;
                    float f13 = f9 + f12;
                    if (f13 >= 0.0f) {
                        f10 = f13 > 1.0f ? 1.0f : f13;
                    }
                    if (f10 != f12) {
                        this.N = x9;
                        setThumbPosition(f10);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.L == 2) {
                    this.L = 0;
                    if (motionEvent.getAction() == 1) {
                        z = false;
                    } else {
                        z = false;
                    }
                    zIsChecked = isChecked();
                    if (z) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.Q) {
                            targetCheckedState = getTargetCheckedState();
                        } else if (g4.a(this)) {
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.L = 0;
                velocityTracker.clear();
            }
        } else {
            float x10 = motionEvent.getX();
            float y9 = motionEvent.getY();
            if (isEnabled() && this.f5461s != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f5461s;
                Rect rect = this.f5460l0;
                drawable.getPadding(rect);
                int i11 = this.W - i9;
                int i12 = (this.V + thumbOffset) - i9;
                int i13 = this.U + i12 + rect.left + rect.right + i9;
                int i14 = this.f5450b0 + i9;
                if (x10 > i12 && x10 < i13 && y9 > i11 && y9 < i14) {
                    this.L = 1;
                    this.N = x10;
                    this.O = y9;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object string = this.G;
                if (string == null) {
                    string = getResources().getString(com.nezukosamp.game.R.string.abc_capital_on);
                }
                WeakHashMap weakHashMap = r2.y0.f7923a;
                new r2.d0(com.nezukosamp.game.R.id.tag_state_description, 64, 30, 2).b(this, string);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object string2 = this.I;
            if (string2 == null) {
                string2 = getResources().getString(com.nezukosamp.game.R.string.abc_capital_off);
            }
            WeakHashMap weakHashMap2 = r2.y0.f7923a;
            new r2.d0(com.nezukosamp.game.R.id.tag_state_description, 64, 30, 2).b(this, string2);
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap3 = r2.y0.f7923a;
            if (r2.k0.c(this)) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f5447m0, zIsChecked ? 1.0f : 0.0f);
                this.f5457i0 = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                o3.a(this.f5457i0, true);
                this.f5457i0.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.f5457i0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setThumbPosition(zIsChecked ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(q4.a.K0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
        setTextOnInternal(this.G);
        setTextOffInternal(this.I);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z) {
        this.f5451c0 = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z) {
        if (this.K != z) {
            this.K = z;
            requestLayout();
            if (z) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.F = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i9) {
        this.D = i9;
        requestLayout();
    }

    public void setSwitchPadding(int i9) {
        this.E = i9;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f5452d0;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.I;
        if (string == null) {
            string = getResources().getString(com.nezukosamp.game.R.string.abc_capital_off);
        }
        WeakHashMap weakHashMap = r2.y0.f7923a;
        new r2.d0(com.nezukosamp.game.R.id.tag_state_description, 64, 30, 2).b(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.G;
        if (string == null) {
            string = getResources().getString(com.nezukosamp.game.R.string.abc_capital_on);
        }
        WeakHashMap weakHashMap = r2.y0.f7923a;
        new r2.d0(com.nezukosamp.game.R.id.tag_state_description, 64, 30, 2).b(this, string);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5461s;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5461s = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f9) {
        this.R = f9;
        invalidate();
    }

    public void setThumbResource(int i9) {
        setThumbDrawable(j7.h.n(getContext(), i9));
    }

    public void setThumbTextPadding(int i9) {
        this.C = i9;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f5462t = colorStateList;
        this.f5464v = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f5463u = mode;
        this.f5465w = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5466x;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5466x = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i9) {
        setTrackDrawable(j7.h.n(getContext(), i9));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f5467y = colorStateList;
        this.A = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.z = mode;
        this.B = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f5461s || drawable == this.f5466x;
    }
}
