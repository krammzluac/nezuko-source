package com.google.android.material.snackbar;

import a2.a;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import h.h;
import u5.c;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z f3437i = new z(this);

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, f2.a
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        z zVar = this.f3437i;
        zVar.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (h.f4732e == null) {
                    h.f4732e = new h(9);
                }
                h hVar = h.f4732e;
                a.v(zVar.f10818t);
                synchronized (hVar.f4733a) {
                    a.v(hVar.f4735c);
                }
            }
        } else if (coordinatorLayout.o(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (h.f4732e == null) {
                h.f4732e = new h(9);
            }
            h hVar2 = h.f4732e;
            a.v(zVar.f10818t);
            hVar2.p();
        }
        return super.f(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean r(View view) {
        this.f3437i.getClass();
        return view instanceof c;
    }
}
