package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import f2.a;
import java.util.ArrayList;
import java.util.WeakHashMap;
import r2.k0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends a {
    public ExpandableBehavior() {
    }

    @Override // f2.a
    public abstract void b(View view);

    @Override // f2.a
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        a2.a.v(view2);
        throw null;
    }

    @Override // f2.a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        WeakHashMap weakHashMap = y0.f7923a;
        if (!k0.c(view)) {
            ArrayList arrayListJ = coordinatorLayout.j(view);
            int size = arrayListJ.size();
            for (int i10 = 0; i10 < size; i10++) {
                b(view);
            }
        }
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(0);
    }
}
