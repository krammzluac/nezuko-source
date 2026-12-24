package j;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class c2 extends ViewGroup {
    public int[] A;
    public int[] B;
    public Drawable C;
    public int D;
    public int E;
    public int F;
    public int G;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5299s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5300t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5301u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5302v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5303w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5304x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f5305y;
    public boolean z;

    public c2(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f5299s = true;
        this.f5300t = -1;
        this.f5301u = 0;
        this.f5303w = 8388659;
        int[] iArr = c.a.f2366n;
        d.e eVar = new d.e(context, context.obtainStyledAttributes(attributeSet, iArr, i9, 0));
        r2.y0.o(this, context, iArr, attributeSet, (TypedArray) eVar.f3640u, i9);
        int iQ = eVar.q(1, -1);
        if (iQ >= 0) {
            setOrientation(iQ);
        }
        int iQ2 = eVar.q(0, -1);
        if (iQ2 >= 0) {
            setGravity(iQ2);
        }
        boolean zI = eVar.i(2, true);
        if (!zI) {
            setBaselineAligned(zI);
        }
        this.f5305y = ((TypedArray) eVar.f3640u).getFloat(4, -1.0f);
        this.f5300t = eVar.q(3, -1);
        this.z = eVar.i(7, false);
        setDividerDrawable(eVar.m(5));
        this.F = eVar.q(8, 0);
        this.G = eVar.l(6, 0);
        eVar.z();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b2;
    }

    public final void f(Canvas canvas, int i9) {
        this.C.setBounds(getPaddingLeft() + this.G, i9, (getWidth() - getPaddingRight()) - this.G, this.E + i9);
        this.C.draw(canvas);
    }

    public final void g(Canvas canvas, int i9) {
        this.C.setBounds(i9, getPaddingTop() + this.G, this.D + i9, (getHeight() - getPaddingBottom()) - this.G);
        this.C.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i9;
        if (this.f5300t < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i10 = this.f5300t;
        if (childCount <= i10) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i10);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f5300t == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f5301u;
        if (this.f5302v == 1 && (i9 = this.f5303w & 112) != 48) {
            if (i9 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f5304x) / 2;
            } else if (i9 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f5304x;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((b2) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f5300t;
    }

    public Drawable getDividerDrawable() {
        return this.C;
    }

    public int getDividerPadding() {
        return this.G;
    }

    public int getDividerWidth() {
        return this.D;
    }

    public int getGravity() {
        return this.f5303w;
    }

    public int getOrientation() {
        return this.f5302v;
    }

    public int getShowDividers() {
        return this.F;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f5305y;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b2 generateDefaultLayoutParams() {
        int i9 = this.f5302v;
        if (i9 == 0) {
            return new b2(-2, -2);
        }
        if (i9 == 1) {
            return new b2(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public b2 generateLayoutParams(AttributeSet attributeSet) {
        return new b2(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public b2 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b2(layoutParams);
    }

    public final boolean k(int i9) {
        if (i9 == 0) {
            return (this.F & 1) != 0;
        }
        if (i9 == getChildCount()) {
            return (this.F & 4) != 0;
        }
        if ((this.F & 2) == 0) {
            return false;
        }
        for (int i10 = i9 - 1; i10 >= 0; i10--) {
            if (getChildAt(i10).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int paddingRight;
        int bottom;
        if (this.C == null) {
            return;
        }
        int i9 = 0;
        if (this.f5302v == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i9 < virtualChildCount) {
                View childAt = getChildAt(i9);
                if (childAt != null && childAt.getVisibility() != 8 && k(i9)) {
                    f(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((b2) childAt.getLayoutParams())).topMargin) - this.E);
                }
                i9++;
            }
            if (k(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                if (childAt2 == null) {
                    bottom = (getHeight() - getPaddingBottom()) - this.E;
                } else {
                    bottom = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((b2) childAt2.getLayoutParams())).bottomMargin;
                }
                f(canvas, bottom);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zA = g4.a(this);
        while (i9 < virtualChildCount2) {
            View childAt3 = getChildAt(i9);
            if (childAt3 != null && childAt3.getVisibility() != 8 && k(i9)) {
                b2 b2Var = (b2) childAt3.getLayoutParams();
                g(canvas, zA ? childAt3.getRight() + ((LinearLayout.LayoutParams) b2Var).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) b2Var).leftMargin) - this.D);
            }
            i9++;
        }
        if (k(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                b2 b2Var2 = (b2) childAt4.getLayoutParams();
                if (zA) {
                    left = childAt4.getLeft();
                    paddingRight = ((LinearLayout.LayoutParams) b2Var2).leftMargin;
                    right = (left - paddingRight) - this.D;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) b2Var2).rightMargin;
                }
            } else if (zA) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                paddingRight = getPaddingRight();
                right = (left - paddingRight) - this.D;
            }
            g(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x0153  */
    /* JADX WARN: Code duplicated, block: B:61:0x015c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0160  */
    /* JADX WARN: Code duplicated, block: B:65:0x0164  */
    /* JADX WARN: Code duplicated, block: B:67:0x0169  */
    /* JADX WARN: Code duplicated, block: B:69:0x0171  */
    /* JADX WARN: Code duplicated, block: B:70:0x017f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0185  */
    /* JADX WARN: Code duplicated, block: B:73:0x018e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a2  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        int paddingLeft;
        int i13;
        int i14;
        int i15;
        int i16;
        int baseline;
        int i17;
        int i18;
        int measuredHeight;
        int paddingTop;
        int i19;
        int i20;
        int i21 = 8;
        if (this.f5302v == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i22 = i11 - i9;
            int paddingRight = i22 - getPaddingRight();
            int paddingRight2 = (i22 - paddingLeft2) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i23 = this.f5303w;
            int i24 = i23 & 112;
            int i25 = 8388615 & i23;
            if (i24 != 16) {
                paddingTop = i24 != 80 ? getPaddingTop() : ((getPaddingTop() + i12) - i10) - this.f5304x;
            } else {
                paddingTop = getPaddingTop() + (((i12 - i10) - this.f5304x) / 2);
            }
            int i26 = 0;
            while (i26 < virtualChildCount) {
                View childAt = getChildAt(i26);
                if (childAt != null && childAt.getVisibility() != i21) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    b2 b2Var = (b2) childAt.getLayoutParams();
                    int i27 = ((LinearLayout.LayoutParams) b2Var).gravity;
                    if (i27 < 0) {
                        i27 = i25;
                    }
                    WeakHashMap weakHashMap = r2.y0.f7923a;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i27, r2.i0.d(this)) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            i20 = ((LinearLayout.LayoutParams) b2Var).leftMargin + paddingLeft2;
                        } else {
                            i19 = paddingRight - measuredWidth;
                        }
                        if (k(i26)) {
                            paddingTop += this.E;
                        }
                        int i28 = paddingTop + ((LinearLayout.LayoutParams) b2Var).topMargin;
                        childAt.layout(i20, i28, measuredWidth + i20, i28 + measuredHeight2);
                        paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) b2Var).bottomMargin + i28;
                    } else {
                        i19 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((LinearLayout.LayoutParams) b2Var).leftMargin;
                    }
                    i20 = i19 - ((LinearLayout.LayoutParams) b2Var).rightMargin;
                    if (k(i26)) {
                        paddingTop += this.E;
                    }
                    int i29 = paddingTop + ((LinearLayout.LayoutParams) b2Var).topMargin;
                    childAt.layout(i20, i29, measuredWidth + i20, i29 + measuredHeight2);
                    paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) b2Var).bottomMargin + i29;
                }
                i26++;
                i21 = 8;
            }
            return;
        }
        boolean zA = g4.a(this);
        int paddingTop2 = getPaddingTop();
        int i30 = i12 - i10;
        int paddingBottom = i30 - getPaddingBottom();
        int paddingBottom2 = (i30 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i31 = this.f5303w;
        int i32 = 8388615 & i31;
        int i33 = i31 & 112;
        boolean z8 = this.f5299s;
        int[] iArr = this.A;
        int[] iArr2 = this.B;
        WeakHashMap weakHashMap2 = r2.y0.f7923a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i32, r2.i0.d(this));
        if (absoluteGravity2 != 1) {
            paddingLeft = absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i11) - i9) - this.f5304x;
        } else {
            paddingLeft = getPaddingLeft() + (((i11 - i9) - this.f5304x) / 2);
        }
        if (zA) {
            i13 = virtualChildCount2 - 1;
            i14 = -1;
        } else {
            i13 = 0;
            i14 = 1;
        }
        int i34 = 0;
        while (i34 < virtualChildCount2) {
            int i35 = (i14 * i34) + i13;
            View childAt2 = getChildAt(i35);
            if (childAt2 == null) {
                i15 = i13;
            } else {
                i15 = i13;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight3 = childAt2.getMeasuredHeight();
                    b2 b2Var2 = (b2) childAt2.getLayoutParams();
                    if (z8) {
                        i16 = virtualChildCount2;
                        baseline = ((LinearLayout.LayoutParams) b2Var2).height != -1 ? childAt2.getBaseline() : -1;
                        i17 = ((LinearLayout.LayoutParams) b2Var2).gravity;
                        if (i17 < 0) {
                            i17 = i33;
                        }
                        i18 = i17 & 112;
                        if (i18 != 16) {
                            measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) b2Var2).topMargin) - ((LinearLayout.LayoutParams) b2Var2).bottomMargin;
                        } else if (i18 != 48) {
                            measuredHeight = ((LinearLayout.LayoutParams) b2Var2).topMargin + paddingTop2;
                            if (baseline != -1) {
                                measuredHeight = (iArr[1] - baseline) + measuredHeight;
                            }
                        } else if (i18 != 80) {
                            measuredHeight = paddingTop2;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) b2Var2).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                            }
                        }
                        if (k(i35)) {
                            paddingLeft += this.D;
                        }
                        int i36 = paddingLeft + ((LinearLayout.LayoutParams) b2Var2).leftMargin;
                        childAt2.layout(i36, measuredHeight, i36 + measuredWidth2, measuredHeight + measuredHeight3);
                        paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) b2Var2).rightMargin + i36;
                    } else {
                        i16 = virtualChildCount2;
                    }
                    i17 = ((LinearLayout.LayoutParams) b2Var2).gravity;
                    if (i17 < 0) {
                        i17 = i33;
                    }
                    i18 = i17 & 112;
                    if (i18 != 16) {
                        measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) b2Var2).topMargin) - ((LinearLayout.LayoutParams) b2Var2).bottomMargin;
                    } else if (i18 != 48) {
                        measuredHeight = ((LinearLayout.LayoutParams) b2Var2).topMargin + paddingTop2;
                        if (baseline != -1) {
                            measuredHeight = (iArr[1] - baseline) + measuredHeight;
                        }
                    } else if (i18 != 80) {
                        measuredHeight = paddingTop2;
                    } else {
                        measuredHeight = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) b2Var2).bottomMargin;
                        if (baseline != -1) {
                            measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                        }
                    }
                    if (k(i35)) {
                        paddingLeft += this.D;
                    }
                    int i37 = paddingLeft + ((LinearLayout.LayoutParams) b2Var2).leftMargin;
                    childAt2.layout(i37, measuredHeight, i37 + measuredWidth2, measuredHeight + measuredHeight3);
                    paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) b2Var2).rightMargin + i37;
                }
                i34++;
                i13 = i15;
                i14 = i14;
                virtualChildCount2 = i16;
                i33 = i33;
            }
            i16 = virtualChildCount2;
            i34++;
            i13 = i15;
            i14 = i14;
            virtualChildCount2 = i16;
            i33 = i33;
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x029f A[PHI: r14
      0x029f: PHI (r14v19 int) = (r14v17 int), (r14v20 int) binds: [B:137:0x02b0, B:131:0x029c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:152:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:212:0x047c  */
    /* JADX WARN: Code duplicated, block: B:213:0x0481  */
    /* JADX WARN: Code duplicated, block: B:216:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:217:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:220:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:221:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:223:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:229:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:239:0x052a  */
    /* JADX WARN: Code duplicated, block: B:245:0x053a  */
    /* JADX WARN: Code duplicated, block: B:248:0x0542 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:249:0x0544  */
    /* JADX WARN: Code duplicated, block: B:251:0x054d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x054f  */
    /* JADX WARN: Code duplicated, block: B:279:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:281:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:283:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:286:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:288:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:289:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:313:0x0680  */
    /* JADX WARN: Code duplicated, block: B:315:0x0687  */
    /* JADX WARN: Code duplicated, block: B:318:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:320:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:322:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:332:0x06ff A[PHI: r7
      0x06ff: PHI (r7v46 int) = (r7v42 int), (r7v47 int) binds: [B:336:0x0710, B:330:0x06fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:367:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:372:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:380:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:387:0x0824  */
    /* JADX WARN: Code duplicated, block: B:390:0x0847  */
    /* JADX WARN: Code duplicated, block: B:392:0x0855  */
    /* JADX WARN: Code duplicated, block: B:394:0x0861  */
    /* JADX WARN: Code duplicated, block: B:396:0x086d  */
    /* JADX WARN: Code duplicated, block: B:397:0x0882  */
    /* JADX WARN: Code duplicated, block: B:427:0x060b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x0883 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        char c9;
        int iMax;
        int i11;
        float f9;
        int i12;
        int i13;
        int i14;
        char c10;
        int i15;
        View childAt;
        int i16;
        int i17;
        int i18;
        int baseline;
        int i19;
        int iMakeMeasureSpec;
        int i20;
        View childAt2;
        b2 b2Var;
        int i21;
        View childAt3;
        b2 b2Var2;
        int i22;
        int iMax2;
        float f10;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        boolean z;
        boolean z8;
        b2 b2Var3;
        int measuredWidth;
        int i29;
        boolean z9;
        int i30;
        boolean z10;
        int i31;
        int measuredHeight;
        boolean z11;
        int baseline2;
        int i32;
        int i33;
        boolean z12;
        int i34;
        int i35;
        b2 b2Var4;
        boolean z13;
        int i36;
        boolean z14;
        int iMax3;
        int i37 = -2;
        int i38 = 1073741824;
        int i39 = 8;
        int i40 = Integer.MIN_VALUE;
        float f11 = 0.0f;
        if (this.f5302v == 1) {
            this.f5304x = 0;
            int virtualChildCount = getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i9);
            int mode2 = View.MeasureSpec.getMode(i10);
            int i41 = this.f5300t;
            boolean z15 = this.z;
            int i42 = 0;
            float f12 = 0.0f;
            int iMax4 = 0;
            int iMax5 = 0;
            boolean z16 = false;
            int iMax6 = 0;
            int i43 = 0;
            int i44 = 0;
            boolean z17 = true;
            boolean z18 = false;
            while (i42 < virtualChildCount) {
                View childAt4 = getChildAt(i42);
                if (childAt4 == null) {
                    this.f5304x = this.f5304x;
                } else {
                    if (childAt4.getVisibility() != i39) {
                        if (k(i42)) {
                            this.f5304x += this.E;
                        }
                        b2 b2Var5 = (b2) childAt4.getLayoutParams();
                        float f13 = ((LinearLayout.LayoutParams) b2Var5).weight;
                        f12 += f13;
                        if (mode2 == i38 && ((LinearLayout.LayoutParams) b2Var5).height == 0 && f13 > f11) {
                            int i45 = this.f5304x;
                            this.f5304x = Math.max(i45, ((LinearLayout.LayoutParams) b2Var5).topMargin + i45 + ((LinearLayout.LayoutParams) b2Var5).bottomMargin);
                            i41 = i41;
                            b2Var4 = b2Var5;
                            z13 = true;
                        } else {
                            if (((LinearLayout.LayoutParams) b2Var5).height != 0 || f13 <= f11) {
                                i35 = Integer.MIN_VALUE;
                            } else {
                                ((LinearLayout.LayoutParams) b2Var5).height = i37;
                                i35 = 0;
                            }
                            int i46 = f12 == f11 ? this.f5304x : 0;
                            b2Var4 = b2Var5;
                            measureChildWithMargins(childAt4, i9, 0, i10, i46);
                            if (i35 != i40) {
                                ((LinearLayout.LayoutParams) b2Var4).height = i35;
                            }
                            int measuredHeight2 = childAt4.getMeasuredHeight();
                            int i47 = this.f5304x;
                            this.f5304x = Math.max(i47, i47 + measuredHeight2 + ((LinearLayout.LayoutParams) b2Var4).topMargin + ((LinearLayout.LayoutParams) b2Var4).bottomMargin);
                            int i48 = iMax6;
                            if (z15) {
                                iMax6 = Math.max(measuredHeight2, i48);
                            }
                            z13 = z16;
                        }
                        if (i41 >= 0 && i41 == i42 + 1) {
                            this.f5301u = this.f5304x;
                        }
                        if (i42 < i41 && ((LinearLayout.LayoutParams) b2Var4).weight > 0.0f) {
                            throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        }
                        i36 = mode;
                        if (i36 == 1073741824 || ((LinearLayout.LayoutParams) b2Var4).width != -1) {
                            z14 = false;
                        } else {
                            z14 = true;
                            z18 = true;
                        }
                        int i49 = ((LinearLayout.LayoutParams) b2Var4).leftMargin + ((LinearLayout.LayoutParams) b2Var4).rightMargin;
                        int measuredWidth2 = childAt4.getMeasuredWidth() + i49;
                        iMax3 = Math.max(i43, measuredWidth2);
                        int iCombineMeasuredStates = View.combineMeasuredStates(i44, childAt4.getMeasuredState());
                        boolean z19 = z17 && ((LinearLayout.LayoutParams) b2Var4).width == -1;
                        if (((LinearLayout.LayoutParams) b2Var4).weight > 0.0f) {
                            if (!z14) {
                                i49 = measuredWidth2;
                            }
                            iMax5 = Math.max(iMax5, i49);
                        } else {
                            int i50 = iMax5;
                            if (!z14) {
                                i49 = measuredWidth2;
                            }
                            iMax4 = Math.max(iMax4, i49);
                            iMax5 = i50;
                        }
                        z16 = z13;
                        i44 = iCombineMeasuredStates;
                        z17 = z19;
                    }
                    i42++;
                    mode = i36;
                    i43 = iMax3;
                    i41 = i41;
                    mode2 = mode2;
                    virtualChildCount = virtualChildCount;
                    i37 = -2;
                    i38 = 1073741824;
                    i39 = 8;
                    i40 = Integer.MIN_VALUE;
                    f11 = 0.0f;
                }
                i41 = i41;
                mode2 = mode2;
                i36 = mode;
                virtualChildCount = virtualChildCount;
                iMax3 = i43;
                i42++;
                mode = i36;
                i43 = iMax3;
                i41 = i41;
                mode2 = mode2;
                virtualChildCount = virtualChildCount;
                i37 = -2;
                i38 = 1073741824;
                i39 = 8;
                i40 = Integer.MIN_VALUE;
                f11 = 0.0f;
            }
            int i51 = mode2;
            int i52 = mode;
            int i53 = virtualChildCount;
            int iMax7 = iMax4;
            int i54 = iMax5;
            int i55 = iMax6;
            int i56 = i43;
            int iCombineMeasuredStates2 = i44;
            if (this.f5304x > 0 && k(i53)) {
                this.f5304x += this.E;
            }
            int i57 = i51;
            if (z15 && (i57 == Integer.MIN_VALUE || i57 == 0)) {
                this.f5304x = 0;
                for (int i58 = 0; i58 < i53; i58++) {
                    View childAt5 = getChildAt(i58);
                    if (childAt5 == null) {
                        this.f5304x = this.f5304x;
                    } else if (childAt5.getVisibility() != 8) {
                        b2 b2Var6 = (b2) childAt5.getLayoutParams();
                        int i59 = this.f5304x;
                        this.f5304x = Math.max(i59, i59 + i55 + ((LinearLayout.LayoutParams) b2Var6).topMargin + ((LinearLayout.LayoutParams) b2Var6).bottomMargin);
                    }
                }
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop() + this.f5304x;
            this.f5304x = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i10, 0);
            int i60 = (16777215 & iResolveSizeAndState) - this.f5304x;
            if (z16 || (i60 != 0 && f12 > 0.0f)) {
                float f14 = this.f5305y;
                if (f14 > 0.0f) {
                    f12 = f14;
                }
                this.f5304x = 0;
                int i61 = 0;
                while (i61 < i53) {
                    View childAt6 = getChildAt(i61);
                    if (childAt6.getVisibility() == 8) {
                        i32 = i57;
                    } else {
                        b2 b2Var7 = (b2) childAt6.getLayoutParams();
                        float f15 = ((LinearLayout.LayoutParams) b2Var7).weight;
                        if (f15 > 0.0f) {
                            int measuredHeight3 = (int) ((i60 * f15) / f12);
                            f12 -= f15;
                            int i62 = i60 - measuredHeight3;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + ((LinearLayout.LayoutParams) b2Var7).leftMargin + ((LinearLayout.LayoutParams) b2Var7).rightMargin, ((LinearLayout.LayoutParams) b2Var7).width);
                            if (((LinearLayout.LayoutParams) b2Var7).height == 0) {
                                i34 = 1073741824;
                                if (i57 == 1073741824) {
                                    if (measuredHeight3 <= 0) {
                                        measuredHeight3 = 0;
                                    }
                                }
                                childAt6.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight3, i34));
                                iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt6.getMeasuredState() & (-256));
                                i60 = i62;
                            } else {
                                i34 = 1073741824;
                            }
                            measuredHeight3 = childAt6.getMeasuredHeight() + measuredHeight3;
                            if (measuredHeight3 < 0) {
                                measuredHeight3 = 0;
                            }
                            childAt6.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight3, i34));
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt6.getMeasuredState() & (-256));
                            i60 = i62;
                        }
                        int i63 = ((LinearLayout.LayoutParams) b2Var7).leftMargin + ((LinearLayout.LayoutParams) b2Var7).rightMargin;
                        int measuredWidth3 = childAt6.getMeasuredWidth() + i63;
                        int iMax8 = Math.max(i56, measuredWidth3);
                        if (i52 != 1073741824) {
                            i32 = i57;
                            i33 = -1;
                            if (((LinearLayout.LayoutParams) b2Var7).width != -1) {
                            }
                            iMax7 = Math.max(iMax7, i63);
                            if (z17 || ((LinearLayout.LayoutParams) b2Var7).width != i33) {
                                z12 = false;
                            } else {
                                z12 = true;
                            }
                            int i64 = this.f5304x;
                            this.f5304x = Math.max(i64, childAt6.getMeasuredHeight() + i64 + ((LinearLayout.LayoutParams) b2Var7).topMargin + ((LinearLayout.LayoutParams) b2Var7).bottomMargin);
                            z17 = z12;
                            i56 = iMax8;
                        } else {
                            i32 = i57;
                            i33 = -1;
                        }
                        i63 = measuredWidth3;
                        iMax7 = Math.max(iMax7, i63);
                        if (z17) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        int i65 = this.f5304x;
                        this.f5304x = Math.max(i65, childAt6.getMeasuredHeight() + i65 + ((LinearLayout.LayoutParams) b2Var7).topMargin + ((LinearLayout.LayoutParams) b2Var7).bottomMargin);
                        z17 = z12;
                        i56 = iMax8;
                    }
                    i61++;
                    i57 = i32;
                }
                this.f5304x = getPaddingBottom() + getPaddingTop() + this.f5304x;
            } else {
                iMax7 = Math.max(iMax7, i54);
                if (z15 && i57 != 1073741824) {
                    for (int i66 = 0; i66 < i53; i66++) {
                        View childAt7 = getChildAt(i66);
                        if (childAt7 != null && childAt7.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((b2) childAt7.getLayoutParams())).weight > 0.0f) {
                            childAt7.measure(View.MeasureSpec.makeMeasureSpec(childAt7.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i55, 1073741824));
                        }
                    }
                }
            }
            int i67 = i56;
            if (z17 || i52 == 1073741824) {
                iMax7 = i67;
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax7, getSuggestedMinimumWidth()), i9, iCombineMeasuredStates2), iResolveSizeAndState);
            if (z18) {
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                for (int i68 = 0; i68 < i53; i68++) {
                    View childAt8 = getChildAt(i68);
                    if (childAt8.getVisibility() != 8) {
                        b2 b2Var8 = (b2) childAt8.getLayoutParams();
                        if (((LinearLayout.LayoutParams) b2Var8).width == -1) {
                            int i69 = ((LinearLayout.LayoutParams) b2Var8).height;
                            ((LinearLayout.LayoutParams) b2Var8).height = childAt8.getMeasuredHeight();
                            measureChildWithMargins(childAt8, iMakeMeasureSpec2, 0, i10, 0);
                            ((LinearLayout.LayoutParams) b2Var8).height = i69;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.f5304x = 0;
        int virtualChildCount2 = getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i9);
        int mode4 = View.MeasureSpec.getMode(i10);
        if (this.A == null || this.B == null) {
            this.A = new int[4];
            this.B = new int[4];
        }
        int[] iArr = this.A;
        int[] iArr2 = this.B;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z20 = this.f5299s;
        boolean z21 = this.z;
        boolean z22 = mode3 == 1073741824;
        int iMax9 = 0;
        float f16 = 0.0f;
        int i70 = 0;
        int i71 = 0;
        int i72 = 0;
        int iMax10 = 0;
        int iMax11 = 0;
        boolean z23 = true;
        boolean z24 = false;
        boolean z25 = false;
        while (i71 < virtualChildCount2) {
            View childAt9 = getChildAt(i71);
            if (childAt9 == null) {
                this.f5304x = this.f5304x;
                i28 = i71;
                z = z21;
                z8 = z20;
            } else {
                int i73 = iMax9;
                int i74 = i70;
                if (childAt9.getVisibility() == 8) {
                    z8 = z20;
                    iMax9 = i73;
                    i70 = i74;
                    i28 = i71;
                    z = z21;
                } else {
                    if (k(i71)) {
                        this.f5304x += this.D;
                    }
                    b2 b2Var9 = (b2) childAt9.getLayoutParams();
                    float f17 = ((LinearLayout.LayoutParams) b2Var9).weight;
                    float f18 = f16 + f17;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) b2Var9).width == 0 && f17 > 0.0f) {
                        if (z22) {
                            this.f5304x = ((LinearLayout.LayoutParams) b2Var9).leftMargin + ((LinearLayout.LayoutParams) b2Var9).rightMargin + this.f5304x;
                        } else {
                            int i75 = this.f5304x;
                            this.f5304x = Math.max(i75, ((LinearLayout.LayoutParams) b2Var9).leftMargin + i75 + ((LinearLayout.LayoutParams) b2Var9).rightMargin);
                        }
                        if (z20) {
                            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt9.measure(iMakeMeasureSpec3, iMakeMeasureSpec3);
                            b2Var3 = b2Var9;
                            i25 = i73;
                            i26 = i74;
                            i28 = i71;
                            z = z21;
                            z8 = z20;
                        } else {
                            b2Var3 = b2Var9;
                            i25 = i73;
                            i26 = i74;
                            i28 = i71;
                            i30 = 1073741824;
                            z = z21;
                            z8 = z20;
                            z9 = true;
                        }
                        if (mode4 == i30 && ((LinearLayout.LayoutParams) b2Var3).height == -1) {
                            z10 = true;
                            z25 = true;
                        } else {
                            z10 = false;
                        }
                        i31 = ((LinearLayout.LayoutParams) b2Var3).topMargin + ((LinearLayout.LayoutParams) b2Var3).bottomMargin;
                        measuredHeight = childAt9.getMeasuredHeight() + i31;
                        int iCombineMeasuredStates3 = View.combineMeasuredStates(i72, childAt9.getMeasuredState());
                        if (!z8 && (baseline2 = childAt9.getBaseline()) != -1) {
                            int i76 = ((LinearLayout.LayoutParams) b2Var3).gravity;
                            if (i76 < 0) {
                                i76 = this.f5303w;
                            }
                            int i77 = (((i76 & 112) >> 4) & (-2)) >> 1;
                            iArr[i77] = Math.max(iArr[i77], baseline2);
                            iArr2[i77] = Math.max(iArr2[i77], measuredHeight - baseline2);
                        }
                        int iMax12 = Math.max(i26, measuredHeight);
                        if (z23 || ((LinearLayout.LayoutParams) b2Var3).height != -1) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (((LinearLayout.LayoutParams) b2Var3).weight > 0.0f) {
                            if (z10) {
                                measuredHeight = i31;
                            }
                            iMax11 = Math.max(iMax11, measuredHeight);
                            iMax9 = i25;
                        } else {
                            if (z10) {
                                measuredHeight = i31;
                            }
                            iMax9 = Math.max(i25, measuredHeight);
                        }
                        i70 = iMax12;
                        i72 = iCombineMeasuredStates3;
                        z24 = z9;
                        z23 = z11;
                        f16 = f18;
                    } else {
                        int i78 = i71;
                        if (((LinearLayout.LayoutParams) b2Var9).width == 0) {
                            f10 = 0.0f;
                            if (f17 > 0.0f) {
                                ((LinearLayout.LayoutParams) b2Var9).width = -2;
                                i23 = 0;
                            }
                            if (f18 == f10) {
                                i24 = this.f5304x;
                            } else {
                                i24 = 0;
                            }
                            i25 = i73;
                            i26 = i74;
                            i27 = i23;
                            i28 = i78;
                            z = z21;
                            z8 = z20;
                            measureChildWithMargins(childAt9, i9, i24, i10, 0);
                            if (i27 != Integer.MIN_VALUE) {
                                b2Var3 = b2Var9;
                                ((LinearLayout.LayoutParams) b2Var3).width = i27;
                            } else {
                                b2Var3 = b2Var9;
                            }
                            measuredWidth = childAt9.getMeasuredWidth();
                            i29 = this.f5304x;
                            if (z22) {
                                this.f5304x = ((LinearLayout.LayoutParams) b2Var3).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) b2Var3).rightMargin + i29;
                            } else {
                                this.f5304x = Math.max(i29, i29 + measuredWidth + ((LinearLayout.LayoutParams) b2Var3).leftMargin + ((LinearLayout.LayoutParams) b2Var3).rightMargin);
                            }
                            if (z) {
                                iMax10 = Math.max(measuredWidth, iMax10);
                            }
                        } else {
                            f10 = 0.0f;
                        }
                        i23 = Integer.MIN_VALUE;
                        if (f18 == f10) {
                            i24 = this.f5304x;
                        } else {
                            i24 = 0;
                        }
                        i25 = i73;
                        i26 = i74;
                        i27 = i23;
                        i28 = i78;
                        z = z21;
                        z8 = z20;
                        measureChildWithMargins(childAt9, i9, i24, i10, 0);
                        if (i27 != Integer.MIN_VALUE) {
                            b2Var3 = b2Var9;
                            ((LinearLayout.LayoutParams) b2Var3).width = i27;
                        } else {
                            b2Var3 = b2Var9;
                        }
                        measuredWidth = childAt9.getMeasuredWidth();
                        i29 = this.f5304x;
                        if (z22) {
                            this.f5304x = ((LinearLayout.LayoutParams) b2Var3).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) b2Var3).rightMargin + i29;
                        } else {
                            this.f5304x = Math.max(i29, i29 + measuredWidth + ((LinearLayout.LayoutParams) b2Var3).leftMargin + ((LinearLayout.LayoutParams) b2Var3).rightMargin);
                        }
                        if (z) {
                            iMax10 = Math.max(measuredWidth, iMax10);
                        }
                    }
                    z9 = z24;
                    i30 = 1073741824;
                    if (mode4 == i30) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    i31 = ((LinearLayout.LayoutParams) b2Var3).topMargin + ((LinearLayout.LayoutParams) b2Var3).bottomMargin;
                    measuredHeight = childAt9.getMeasuredHeight() + i31;
                    int iCombineMeasuredStates4 = View.combineMeasuredStates(i72, childAt9.getMeasuredState());
                    if (!z8) {
                    }
                    int iMax13 = Math.max(i26, measuredHeight);
                    if (z23) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (((LinearLayout.LayoutParams) b2Var3).weight > 0.0f) {
                        if (z10) {
                            measuredHeight = i31;
                        }
                        iMax11 = Math.max(iMax11, measuredHeight);
                        iMax9 = i25;
                    } else {
                        if (z10) {
                            measuredHeight = i31;
                        }
                        iMax9 = Math.max(i25, measuredHeight);
                    }
                    i70 = iMax13;
                    i72 = iCombineMeasuredStates4;
                    z24 = z9;
                    z23 = z11;
                    f16 = f18;
                }
            }
            i71 = i28 + 1;
            z21 = z;
            z20 = z8;
        }
        int i79 = i70;
        boolean z26 = z21;
        boolean z27 = z20;
        if (this.f5304x > 0 && k(virtualChildCount2)) {
            this.f5304x += this.D;
        }
        int i80 = iArr[1];
        if (i80 == -1 && iArr[0] == -1 && iArr[2] == -1) {
            c9 = 3;
            if (iArr[3] == -1) {
                iMax = i79;
            }
            if (z26 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
                this.f5304x = 0;
                for (i21 = 0; i21 < virtualChildCount2; i21++) {
                    childAt3 = getChildAt(i21);
                    if (childAt3 == null) {
                        iMax2 = this.f5304x;
                    } else {
                        if (childAt3.getVisibility() == 8) {
                            b2Var2 = (b2) childAt3.getLayoutParams();
                            i22 = this.f5304x;
                            if (z22) {
                                this.f5304x = ((LinearLayout.LayoutParams) b2Var2).leftMargin + iMax10 + ((LinearLayout.LayoutParams) b2Var2).rightMargin + i22;
                            } else {
                                iMax2 = Math.max(i22, i22 + iMax10 + ((LinearLayout.LayoutParams) b2Var2).leftMargin + ((LinearLayout.LayoutParams) b2Var2).rightMargin);
                            }
                        }
                    }
                    this.f5304x = iMax2;
                }
            }
            int paddingRight = getPaddingRight() + getPaddingLeft() + this.f5304x;
            this.f5304x = paddingRight;
            int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i9, 0);
            i11 = (16777215 & iResolveSizeAndState2) - this.f5304x;
            if (!z24 || (i11 != 0 && f16 > 0.0f)) {
                f9 = this.f5305y;
                if (f9 > 0.0f) {
                    f16 = f9;
                }
                iArr[3] = -1;
                iArr[2] = -1;
                iArr[1] = -1;
                iArr[0] = -1;
                iArr2[3] = -1;
                iArr2[2] = -1;
                iArr2[1] = -1;
                iArr2[0] = -1;
                this.f5304x = 0;
                int iCombineMeasuredStates5 = i72;
                iMax = -1;
                i12 = 0;
                while (i12 < virtualChildCount2) {
                    childAt = getChildAt(i12);
                    if (childAt != null || childAt.getVisibility() == 8) {
                        i16 = i11;
                        virtualChildCount2 = virtualChildCount2;
                    } else {
                        b2 b2Var10 = (b2) childAt.getLayoutParams();
                        float f19 = ((LinearLayout.LayoutParams) b2Var10).weight;
                        if (f19 > 0.0f) {
                            int measuredWidth4 = (int) ((i11 * f19) / f16);
                            float f20 = f16 - f19;
                            int i81 = i11 - measuredWidth4;
                            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop() + ((LinearLayout.LayoutParams) b2Var10).topMargin + ((LinearLayout.LayoutParams) b2Var10).bottomMargin, ((LinearLayout.LayoutParams) b2Var10).height);
                            if (((LinearLayout.LayoutParams) b2Var10).width == 0) {
                                i19 = 1073741824;
                                if (mode3 == 1073741824) {
                                    if (measuredWidth4 <= 0) {
                                        measuredWidth4 = 0;
                                    }
                                }
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i19), childMeasureSpec2);
                                iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, childAt.getMeasuredState() & (-16777216));
                                f16 = f20;
                                i17 = i81;
                            } else {
                                i19 = 1073741824;
                            }
                            measuredWidth4 = childAt.getMeasuredWidth() + measuredWidth4;
                            if (measuredWidth4 < 0) {
                                measuredWidth4 = 0;
                            }
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i19), childMeasureSpec2);
                            iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, childAt.getMeasuredState() & (-16777216));
                            f16 = f20;
                            i17 = i81;
                        } else {
                            i17 = i11;
                        }
                        if (z22) {
                            this.f5304x = childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) b2Var10).leftMargin + ((LinearLayout.LayoutParams) b2Var10).rightMargin + this.f5304x;
                        } else {
                            int i82 = this.f5304x;
                            this.f5304x = Math.max(i82, childAt.getMeasuredWidth() + i82 + ((LinearLayout.LayoutParams) b2Var10).leftMargin + ((LinearLayout.LayoutParams) b2Var10).rightMargin);
                        }
                        boolean z28 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) b2Var10).height == -1;
                        int i83 = ((LinearLayout.LayoutParams) b2Var10).topMargin + ((LinearLayout.LayoutParams) b2Var10).bottomMargin;
                        int measuredHeight4 = childAt.getMeasuredHeight() + i83;
                        iMax = Math.max(iMax, measuredHeight4);
                        if (!z28) {
                            i83 = measuredHeight4;
                        }
                        iMax9 = Math.max(iMax9, i83);
                        if (z23) {
                            i18 = -1;
                            boolean z29 = ((LinearLayout.LayoutParams) b2Var10).height == -1;
                            if (!z27 && (baseline = childAt.getBaseline()) != i18) {
                                int i84 = ((LinearLayout.LayoutParams) b2Var10).gravity;
                                if (i84 < 0) {
                                    i84 = this.f5303w;
                                }
                                int i85 = (((i84 & 112) >> 4) & (-2)) >> 1;
                                iArr[i85] = Math.max(iArr[i85], baseline);
                                iArr2[i85] = Math.max(iArr2[i85], measuredHeight4 - baseline);
                            }
                            z23 = z29;
                            i16 = i17;
                            f16 = f16;
                        } else {
                            i18 = -1;
                        }
                        if (!z27) {
                        }
                        z23 = z29;
                        i16 = i17;
                        f16 = f16;
                    }
                    i12++;
                    i11 = i16;
                    virtualChildCount2 = virtualChildCount2;
                }
                i13 = virtualChildCount2;
                this.f5304x = getPaddingRight() + getPaddingLeft() + this.f5304x;
                i14 = iArr[1];
                if (i14 != -1 && iArr[0] == -1 && iArr[2] == -1) {
                    c10 = 3;
                    if (iArr[3] == -1) {
                        i15 = 0;
                    }
                    i72 = iCombineMeasuredStates5;
                } else {
                    c10 = 3;
                }
                i15 = 0;
                iMax = Math.max(iMax, Math.max(iArr2[c10], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c10], Math.max(iArr[0], Math.max(i14, iArr[2]))));
                i72 = iCombineMeasuredStates5;
            } else {
                iMax9 = Math.max(iMax9, iMax11);
                if (z26 && mode3 != 1073741824) {
                    for (int i86 = 0; i86 < virtualChildCount2; i86++) {
                        View childAt10 = getChildAt(i86);
                        if (childAt10 != null && childAt10.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((b2) childAt10.getLayoutParams())).weight > 0.0f) {
                            childAt10.measure(View.MeasureSpec.makeMeasureSpec(iMax10, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt10.getMeasuredHeight(), 1073741824));
                        }
                    }
                }
                i13 = virtualChildCount2;
                i15 = 0;
            }
            if (z23 || mode4 == 1073741824) {
                iMax9 = iMax;
            }
            setMeasuredDimension((i72 & (-16777216)) | iResolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax9, getSuggestedMinimumHeight()), i10, i72 << 16));
            if (z25) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                i20 = i13;
                while (i15 < i20) {
                    childAt2 = getChildAt(i15);
                    if (childAt2.getVisibility() != 8) {
                        b2Var = (b2) childAt2.getLayoutParams();
                        if (((LinearLayout.LayoutParams) b2Var).height == -1) {
                            int i87 = ((LinearLayout.LayoutParams) b2Var).width;
                            ((LinearLayout.LayoutParams) b2Var).width = childAt2.getMeasuredWidth();
                            measureChildWithMargins(childAt2, i9, 0, iMakeMeasureSpec, 0);
                            ((LinearLayout.LayoutParams) b2Var).width = i87;
                        }
                    }
                    i15++;
                }
            }
        }
        c9 = 3;
        iMax = Math.max(i79, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c9], Math.max(iArr[0], Math.max(i80, iArr[2]))));
        if (z26) {
            this.f5304x = 0;
            while (i21 < virtualChildCount2) {
                childAt3 = getChildAt(i21);
                if (childAt3 == null) {
                    iMax2 = this.f5304x;
                } else {
                    if (childAt3.getVisibility() == 8) {
                        b2Var2 = (b2) childAt3.getLayoutParams();
                        i22 = this.f5304x;
                        if (z22) {
                            this.f5304x = ((LinearLayout.LayoutParams) b2Var2).leftMargin + iMax10 + ((LinearLayout.LayoutParams) b2Var2).rightMargin + i22;
                        } else {
                            iMax2 = Math.max(i22, i22 + iMax10 + ((LinearLayout.LayoutParams) b2Var2).leftMargin + ((LinearLayout.LayoutParams) b2Var2).rightMargin);
                        }
                    }
                }
                this.f5304x = iMax2;
            }
        }
        int paddingRight2 = getPaddingRight() + getPaddingLeft() + this.f5304x;
        this.f5304x = paddingRight2;
        int iResolveSizeAndState3 = View.resolveSizeAndState(Math.max(paddingRight2, getSuggestedMinimumWidth()), i9, 0);
        i11 = (16777215 & iResolveSizeAndState3) - this.f5304x;
        if (z24) {
            f9 = this.f5305y;
            if (f9 > 0.0f) {
                f16 = f9;
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.f5304x = 0;
            int iCombineMeasuredStates6 = i72;
            iMax = -1;
            i12 = 0;
            while (i12 < virtualChildCount2) {
                childAt = getChildAt(i12);
                if (childAt != null) {
                    i16 = i11;
                    virtualChildCount2 = virtualChildCount2;
                } else {
                    i16 = i11;
                    virtualChildCount2 = virtualChildCount2;
                }
                i12++;
                i11 = i16;
                virtualChildCount2 = virtualChildCount2;
            }
            i13 = virtualChildCount2;
            this.f5304x = getPaddingRight() + getPaddingLeft() + this.f5304x;
            i14 = iArr[1];
            if (i14 != -1) {
                c10 = 3;
                i15 = 0;
                iMax = Math.max(iMax, Math.max(iArr2[c10], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c10], Math.max(iArr[0], Math.max(i14, iArr[2]))));
            } else {
                c10 = 3;
                i15 = 0;
                iMax = Math.max(iMax, Math.max(iArr2[c10], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c10], Math.max(iArr[0], Math.max(i14, iArr[2]))));
            }
            i72 = iCombineMeasuredStates6;
        } else {
            f9 = this.f5305y;
            if (f9 > 0.0f) {
                f16 = f9;
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.f5304x = 0;
            int iCombineMeasuredStates7 = i72;
            iMax = -1;
            i12 = 0;
            while (i12 < virtualChildCount2) {
                childAt = getChildAt(i12);
                if (childAt != null) {
                    i16 = i11;
                    virtualChildCount2 = virtualChildCount2;
                } else {
                    i16 = i11;
                    virtualChildCount2 = virtualChildCount2;
                }
                i12++;
                i11 = i16;
                virtualChildCount2 = virtualChildCount2;
            }
            i13 = virtualChildCount2;
            this.f5304x = getPaddingRight() + getPaddingLeft() + this.f5304x;
            i14 = iArr[1];
            if (i14 != -1) {
                c10 = 3;
                i15 = 0;
                iMax = Math.max(iMax, Math.max(iArr2[c10], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c10], Math.max(iArr[0], Math.max(i14, iArr[2]))));
            } else {
                c10 = 3;
                i15 = 0;
                iMax = Math.max(iMax, Math.max(iArr2[c10], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c10], Math.max(iArr[0], Math.max(i14, iArr[2]))));
            }
            i72 = iCombineMeasuredStates7;
        }
        if (z23) {
            iMax9 = iMax;
        } else {
            iMax9 = iMax;
        }
        setMeasuredDimension((i72 & (-16777216)) | iResolveSizeAndState3, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax9, getSuggestedMinimumHeight()), i10, i72 << 16));
        if (z25) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
            i20 = i13;
            while (i15 < i20) {
                childAt2 = getChildAt(i15);
                if (childAt2.getVisibility() != 8) {
                    b2Var = (b2) childAt2.getLayoutParams();
                    if (((LinearLayout.LayoutParams) b2Var).height == -1) {
                        int i88 = ((LinearLayout.LayoutParams) b2Var).width;
                        ((LinearLayout.LayoutParams) b2Var).width = childAt2.getMeasuredWidth();
                        measureChildWithMargins(childAt2, i9, 0, iMakeMeasureSpec, 0);
                        ((LinearLayout.LayoutParams) b2Var).width = i88;
                    }
                }
                i15++;
            }
        }
    }

    public void setBaselineAligned(boolean z) {
        this.f5299s = z;
    }

    public void setBaselineAlignedChildIndex(int i9) {
        if (i9 >= 0 && i9 < getChildCount()) {
            this.f5300t = i9;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.C) {
            return;
        }
        this.C = drawable;
        if (drawable != null) {
            this.D = drawable.getIntrinsicWidth();
            this.E = drawable.getIntrinsicHeight();
        } else {
            this.D = 0;
            this.E = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i9) {
        this.G = i9;
    }

    public void setGravity(int i9) {
        if (this.f5303w != i9) {
            if ((8388615 & i9) == 0) {
                i9 |= 8388611;
            }
            if ((i9 & 112) == 0) {
                i9 |= 48;
            }
            this.f5303w = i9;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i9) {
        int i10 = i9 & 8388615;
        int i11 = this.f5303w;
        if ((8388615 & i11) != i10) {
            this.f5303w = i10 | ((-8388616) & i11);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.z = z;
    }

    public void setOrientation(int i9) {
        if (this.f5302v != i9) {
            this.f5302v = i9;
            requestLayout();
        }
    }

    public void setShowDividers(int i9) {
        if (i9 != this.F) {
            requestLayout();
        }
        this.F = i9;
    }

    public void setVerticalGravity(int i9) {
        int i10 = i9 & 112;
        int i11 = this.f5303w;
        if ((i11 & 112) != i10) {
            this.f5303w = i10 | (i11 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f9) {
        this.f5305y = Math.max(0.0f, f9);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
