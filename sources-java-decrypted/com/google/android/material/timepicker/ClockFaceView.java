package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.nezukosamp.game.R;
import d2.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import r2.y0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends f implements d {
    public final ClockHandView N;
    public final Rect O;
    public final RectF P;
    public final Rect Q;
    public final SparseArray R;
    public final c S;
    public final int[] T;
    public final float[] U;
    public final int V;
    public final int W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f3481a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f3482b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final String[] f3483c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f3484d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ColorStateList f3485e0;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.O = new Rect();
        this.P = new RectF();
        this.Q = new Rect();
        SparseArray sparseArray = new SparseArray();
        this.R = sparseArray;
        this.U = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y4.a.f10823e, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListL = c6.l(context, typedArrayObtainStyledAttributes, 1);
        this.f3485e0 = colorStateListL;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.N = clockHandView;
        this.V = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = colorStateListL.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListL.getDefaultColor());
        this.T = new int[]{colorForState, colorForState, colorStateListL.getDefaultColor()};
        clockHandView.f3488u.add(this);
        int defaultColor = i2.h.c(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListL2 = c6.l(context, typedArrayObtainStyledAttributes, 0);
        setBackgroundColor(colorStateListL2 != null ? colorStateListL2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new b(this));
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.S = new c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f3483c0 = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z = false;
        for (int i9 = 0; i9 < Math.max(this.f3483c0.length, size); i9++) {
            TextView textView = (TextView) sparseArray.get(i9);
            if (i9 >= this.f3483c0.length) {
                removeView(textView);
                sparseArray.remove(i9);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i9, textView);
                    addView(textView);
                }
                textView.setText(this.f3483c0[i9]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i9));
                int i10 = (i9 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i10));
                z = i10 > 1 ? true : z;
                y0.p(textView, this.S);
                textView.setTextColor(this.f3485e0);
            }
        }
        ClockHandView clockHandView2 = this.N;
        if (clockHandView2.f3487t && !z) {
            clockHandView2.E = 1;
        }
        clockHandView2.f3487t = z;
        clockHandView2.invalidate();
        this.W = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f3481a0 = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f3482b0 = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // com.google.android.material.timepicker.f
    public final void m() {
        m mVar = new m();
        mVar.b(this);
        HashMap map = new HashMap();
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i10 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i10 == null) {
                    i10 = 1;
                }
                if (!map.containsKey(i10)) {
                    map.put(i10, new ArrayList());
                }
                ((List) map.get(i10)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            int iRound = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.L * 0.66f) : this.L;
            Iterator it = list.iterator();
            float size = 0.0f;
            while (it.hasNext()) {
                int id = ((View) it.next()).getId();
                HashMap map2 = mVar.f3966c;
                if (!map2.containsKey(Integer.valueOf(id))) {
                    map2.put(Integer.valueOf(id), new d2.h());
                }
                d2.i iVar = ((d2.h) map2.get(Integer.valueOf(id))).f3890d;
                iVar.f3932y = R.id.circle_center;
                iVar.z = iRound;
                iVar.A = size;
                size += 360.0f / list.size();
            }
        }
        mVar.a(this);
        setConstraintSet(null);
        requestLayout();
        int i11 = 0;
        while (true) {
            SparseArray sparseArray = this.R;
            if (i11 >= sparseArray.size()) {
                return;
            }
            ((TextView) sparseArray.get(i11)).setVisibility(0);
            i11++;
        }
    }

    public final void n() {
        SparseArray sparseArray;
        RectF rectF;
        Rect rect;
        RectF rectF2 = this.N.f3492y;
        float f9 = Float.MAX_VALUE;
        TextView textView = null;
        int i9 = 0;
        while (true) {
            sparseArray = this.R;
            int size = sparseArray.size();
            rectF = this.P;
            rect = this.O;
            if (i9 >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i9);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float fHeight = rectF.height() * rectF.width();
                if (fHeight < f9) {
                    textView = textView2;
                    f9 = fHeight;
                }
            }
            i9++;
        }
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            TextView textView3 = (TextView) sparseArray.get(i10);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                Rect rect2 = this.Q;
                textView3.getLineBounds(0, rect2);
                rectF.inset(rect2.left, rect2.top);
                textView3.getPaint().setShader(!RectF.intersects(rectF2, rectF) ? null : new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.T, this.U, Shader.TileMode.CLAMP));
                textView3.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, this.f3483c0.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        super.onLayout(z, i9, i10, i11, i12);
        n();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.f3482b0 / Math.max(Math.max(this.W / displayMetrics.heightPixels, this.f3481a0 / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }
}
