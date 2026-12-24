package com.google.android.material.carousel;

import android.graphics.Rect;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d0;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.r0;
import androidx.recyclerview.widget.s0;
import androidx.recyclerview.widget.y0;
import com.google.android.gms.internal.measurement.r4;
import f5.a;
import f5.b;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends r0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3317p;

    public CarouselLayoutManager() {
        new a();
        i0();
    }

    public static float x0(float f9, r4 r4Var) {
        b bVar = (b) r4Var.f3123t;
        bVar.getClass();
        b bVar2 = (b) r4Var.f3124u;
        bVar2.getClass();
        bVar.getClass();
        bVar2.getClass();
        return z4.a.b(0.0f, 0.0f, 0.0f, 0.0f, f9);
    }

    public static r4 y0(float f9, List list, boolean z) {
        float f10 = Float.MAX_VALUE;
        float f11 = Float.MAX_VALUE;
        float f12 = Float.MAX_VALUE;
        float f13 = -3.4028235E38f;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((b) list.get(i13)).getClass();
            float fAbs = Math.abs(0.0f - f9);
            if (0.0f <= f9 && fAbs <= f10) {
                i9 = i13;
                f10 = fAbs;
            }
            if (0.0f > f9 && fAbs <= f11) {
                i11 = i13;
                f11 = fAbs;
            }
            if (0.0f <= f12) {
                i10 = i13;
                f12 = 0.0f;
            }
            if (0.0f > f13) {
                i12 = i13;
                f13 = 0.0f;
            }
        }
        if (i9 == -1) {
            i9 = i10;
        }
        if (i11 == -1) {
            i11 = i12;
        }
        return new r4((b) list.get(i9), (b) list.get(i11));
    }

    public final void A0() {
        z0();
        throw null;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void Q(AccessibilityEvent accessibilityEvent) {
        super.Q(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(r0.F(u(0)));
            accessibilityEvent.setToIndex(r0.F(u(v() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final void Y(y0 y0Var, e1 e1Var) {
        if (e1Var.b() <= 0) {
            d0(y0Var);
        } else {
            z0();
            View view = y0Var.i(0, Long.MAX_VALUE).itemView;
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
    }

    @Override // androidx.recyclerview.widget.r0
    public final void Z(e1 e1Var) {
        if (v() == 0) {
            return;
        }
        r0.F(u(0));
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean d() {
        return true;
    }

    @Override // androidx.recyclerview.widget.r0
    public final boolean h0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z8) {
        return false;
    }

    @Override // androidx.recyclerview.widget.r0
    public final int j(e1 e1Var) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.r0
    public final int j0(int i9, y0 y0Var, e1 e1Var) {
        if (v() == 0 || i9 == 0) {
            return 0;
        }
        int i10 = this.f3317p;
        int i11 = i10 + i9;
        if (i11 < 0 || i11 > 0) {
            i9 = 0 - i10;
        }
        this.f3317p = i10 + i9;
        A0();
        throw null;
    }

    @Override // androidx.recyclerview.widget.r0
    public final int k(e1 e1Var) {
        return this.f3317p;
    }

    @Override // androidx.recyclerview.widget.r0
    public final void k0(int i9) {
    }

    @Override // androidx.recyclerview.widget.r0
    public final int l(e1 e1Var) {
        return 0 - 0;
    }

    @Override // androidx.recyclerview.widget.r0
    public final s0 r() {
        return new s0(-2, -2);
    }

    @Override // androidx.recyclerview.widget.r0
    public final void u0(RecyclerView recyclerView, int i9) {
        d0 d0Var = new d0(this, recyclerView.getContext(), 1);
        d0Var.f1679a = i9;
        v0(d0Var);
    }

    @Override // androidx.recyclerview.widget.r0
    public final void y(View view, Rect rect) {
        RecyclerView.J(view, rect);
        rect.centerX();
        throw null;
    }

    public final boolean z0() {
        return A() == 1;
    }
}
