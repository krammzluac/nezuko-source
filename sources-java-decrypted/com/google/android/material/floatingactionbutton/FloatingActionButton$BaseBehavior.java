package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import f2.a;
import f2.d;

/* JADX INFO: loaded from: classes.dex */
public class FloatingActionButton$BaseBehavior<T> extends a {
    public FloatingActionButton$BaseBehavior() {
    }

    @Override // f2.a
    public final boolean a(View view) {
        a2.a.x(view);
        throw null;
    }

    @Override // f2.a
    public final void c(d dVar) {
        if (dVar.f4341h == 0) {
            dVar.f4341h = 80;
        }
    }

    @Override // f2.a
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        a2.a.x(view);
        throw null;
    }

    @Override // f2.a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        a2.a.x(view);
        throw null;
    }

    public FloatingActionButton$BaseBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y4.a.f10826h);
        typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
