package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.nezukosamp.game.R;
import java.util.WeakHashMap;
import r2.h0;
import r2.i0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends ConstraintLayout {
    public final e K;
    public int L;
    public final s5.g M;

    /* JADX WARN: Type inference failed for: r6v2, types: [com.google.android.material.timepicker.e] */
    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        s5.g gVar = new s5.g();
        this.M = gVar;
        s5.h hVar = new s5.h(0.5f);
        s5.j jVarE = gVar.f8527s.f8506a.e();
        jVarE.f8539e = hVar;
        jVarE.f8540f = hVar;
        jVarE.f8541g = hVar;
        jVarE.f8542h = hVar;
        gVar.setShapeAppearanceModel(jVarE.a());
        this.M.m(ColorStateList.valueOf(-1));
        s5.g gVar2 = this.M;
        WeakHashMap weakHashMap = y0.f7923a;
        h0.q(this, gVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y4.a.f10843y, R.attr.materialClockStyle, 0);
        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.K = new Runnable() { // from class: com.google.android.material.timepicker.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f3496s.m();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i9, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = y0.f7923a;
            view.setId(i0.a());
        }
        Handler handler = getHandler();
        if (handler != null) {
            e eVar = this.K;
            handler.removeCallbacks(eVar);
            handler.post(eVar);
        }
    }

    public abstract void m();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        m();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            e eVar = this.K;
            handler.removeCallbacks(eVar);
            handler.post(eVar);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i9) {
        this.M.m(ColorStateList.valueOf(i9));
    }
}
