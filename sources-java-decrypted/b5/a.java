package b5;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import i8.l;
import java.util.WeakHashMap;
import r2.h0;
import r2.i0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class a extends l {
    public int A = -1;
    public final /* synthetic */ SwipeDismissBehavior B;
    public int z;

    public a(SwipeDismissBehavior swipeDismissBehavior) {
        this.B = swipeDismissBehavior;
    }

    @Override // i8.l
    public final boolean I(View view, int i9) {
        int i10 = this.A;
        return (i10 == -1 || i10 == i9) && this.B.r(view);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    @Override // i8.l
    public final int c(View view, int i9) {
        int width;
        int width2;
        WeakHashMap weakHashMap = y0.f7923a;
        boolean z = i0.d(view) == 1;
        int i10 = this.B.f3272d;
        if (i10 == 0) {
            if (z) {
                width = this.z - view.getWidth();
                width2 = this.z;
            } else {
                width = this.z;
                width2 = view.getWidth() + width;
            }
        } else if (i10 != 1) {
            width = this.z - view.getWidth();
            width2 = view.getWidth() + this.z;
        } else if (z) {
            width = this.z;
            width2 = view.getWidth() + width;
        } else {
            width = this.z - view.getWidth();
            width2 = this.z;
        }
        return Math.min(Math.max(width, i9), width2);
    }

    @Override // i8.l
    public final int d(View view, int i9) {
        return view.getTop();
    }

    @Override // i8.l
    public final int n(View view) {
        return view.getWidth();
    }

    @Override // i8.l
    public final void v(View view, int i9) {
        this.A = i9;
        this.z = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.B;
            swipeDismissBehavior.f3271c = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f3271c = false;
        }
    }

    @Override // i8.l
    public final void w(int i9) {
        this.B.getClass();
    }

    @Override // i8.l
    public final void x(View view, int i9, int i10) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.B;
        float f9 = width * swipeDismissBehavior.f3274f;
        float width2 = view.getWidth() * swipeDismissBehavior.f3275g;
        float fAbs = Math.abs(i9 - this.z);
        if (fAbs <= f9) {
            view.setAlpha(1.0f);
        } else if (fAbs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f9) / (width2 - f9))), 1.0f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    @Override // i8.l
    public final void y(View view, float f9, float f10) {
        int i9;
        int left;
        int i10;
        this.A = -1;
        int width = view.getWidth();
        boolean z = true;
        SwipeDismissBehavior swipeDismissBehavior = this.B;
        if (f9 != 0.0f) {
            WeakHashMap weakHashMap = y0.f7923a;
            boolean z8 = i0.d(view) == 1;
            int i11 = swipeDismissBehavior.f3272d;
            if (i11 != 2 && (i11 != 0 ? i11 != 1 || (!z8 ? f9 < 0.0f : f9 > 0.0f) : !z8 ? f9 > 0.0f : f9 < 0.0f)) {
                i9 = this.z;
                z = false;
            } else if (f9 >= 0.0f) {
                left = view.getLeft();
                i10 = this.z;
                if (left < i10) {
                    i9 = this.z - width;
                } else {
                    i9 = i10 + width;
                }
            } else {
                i9 = this.z - width;
            }
        } else {
            if (Math.abs(view.getLeft() - this.z) < Math.round(view.getWidth() * swipeDismissBehavior.f3273e)) {
                i9 = this.z;
                z = false;
            } else if (f9 >= 0.0f) {
                left = view.getLeft();
                i10 = this.z;
                if (left < i10) {
                    i9 = this.z - width;
                } else {
                    i9 = i10 + width;
                }
            } else {
                i9 = this.z - width;
            }
        }
        if (swipeDismissBehavior.f3269a.o(i9, view.getTop())) {
            b bVar = new b(swipeDismissBehavior, view, z);
            WeakHashMap weakHashMap2 = y0.f7923a;
            h0.m(view, bVar);
        }
    }
}
