package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.nezukosamp.game.R;
import f2.a;
import i8.d;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f3261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f3264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TimeInterpolator f3265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewPropertyAnimator f3268h;

    public HideBottomViewOnScrollBehavior() {
        this.f3261a = new LinkedHashSet();
        this.f3266f = 0;
        this.f3267g = 2;
    }

    @Override // f2.a
    public boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        this.f3266f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f3262b = d.V(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f3263c = d.V(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.f3264d = d.W(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, z4.a.f11082d);
        this.f3265e = d.W(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, z4.a.f11081c);
        return false;
    }

    @Override // f2.a
    public final void k(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11, int[] iArr) {
        int i12 = 3;
        LinkedHashSet linkedHashSet = this.f3261a;
        if (i9 > 0) {
            if (this.f3267g == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f3268h;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f3267g = 1;
            Iterator it = linkedHashSet.iterator();
            if (it.hasNext()) {
                a2.a.v(it.next());
                throw null;
            }
            this.f3268h = view.animate().translationY(this.f3266f).setInterpolator(this.f3265e).setDuration(this.f3263c).setListener(new j.d(i12, this));
            return;
        }
        if (i9 >= 0 || this.f3267g == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f3268h;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f3267g = 2;
        Iterator it2 = linkedHashSet.iterator();
        if (it2.hasNext()) {
            a2.a.v(it2.next());
            throw null;
        }
        this.f3268h = view.animate().translationY(0).setInterpolator(this.f3264d).setDuration(this.f3262b).setListener(new j.d(i12, this));
    }

    @Override // f2.a
    public boolean o(View view, int i9, int i10) {
        return i9 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        this.f3261a = new LinkedHashSet();
        this.f3266f = 0;
        this.f3267g = 2;
    }
}
