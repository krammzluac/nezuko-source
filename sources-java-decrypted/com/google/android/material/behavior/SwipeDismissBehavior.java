package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import f2.a;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;
import s2.i;
import y3.z;
import z2.e;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f3269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3272d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3273e = 0.5f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3274f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3275g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b5.a f3276h = new b5.a(this);

    @Override // f2.a
    public boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zO = this.f3270b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zO = coordinatorLayout.o(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f3270b = zO;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f3270b = false;
        }
        if (!zO) {
            return false;
        }
        if (this.f3269a == null) {
            this.f3269a = new e(coordinatorLayout.getContext(), coordinatorLayout, this.f3276h);
        }
        return !this.f3271c && this.f3269a.p(motionEvent);
    }

    @Override // f2.a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        WeakHashMap weakHashMap = y0.f7923a;
        if (h0.c(view) == 0) {
            h0.s(view, 1);
            y0.m(view, 1048576);
            y0.i(view, 0);
            if (r(view)) {
                y0.n(view, i.f8456l, new z(15, this));
            }
        }
        return false;
    }

    @Override // f2.a
    public final boolean q(View view, MotionEvent motionEvent) {
        if (this.f3269a == null) {
            return false;
        }
        if (this.f3271c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f3269a.j(motionEvent);
        return true;
    }

    public boolean r(View view) {
        return true;
    }
}
