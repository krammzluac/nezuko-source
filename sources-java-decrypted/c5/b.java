package c5;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import i8.l;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class b extends l {
    public final /* synthetic */ BottomSheetBehavior z;

    public b(BottomSheetBehavior bottomSheetBehavior) {
        this.z = bottomSheetBehavior;
    }

    @Override // i8.l
    public final boolean I(View view, int i9) {
        BottomSheetBehavior bottomSheetBehavior = this.z;
        int i10 = bottomSheetBehavior.L;
        if (i10 == 1 || bottomSheetBehavior.f3278a0) {
            return false;
        }
        if (i10 == 3 && bottomSheetBehavior.Y == i9) {
            WeakReference weakReference = bottomSheetBehavior.V;
            View view2 = weakReference != null ? (View) weakReference.get() : null;
            if (view2 != null && view2.canScrollVertically(-1)) {
                return false;
            }
        }
        System.currentTimeMillis();
        WeakReference weakReference2 = bottomSheetBehavior.U;
        return weakReference2 != null && weakReference2.get() == view;
    }

    @Override // i8.l
    public final int c(View view, int i9) {
        return view.getLeft();
    }

    @Override // i8.l
    public final int d(View view, int i9) {
        return a6.b.g(i9, this.z.w(), o());
    }

    @Override // i8.l
    public final int o() {
        BottomSheetBehavior bottomSheetBehavior = this.z;
        return bottomSheetBehavior.I ? bottomSheetBehavior.T : bottomSheetBehavior.G;
    }

    @Override // i8.l
    public final void w(int i9) {
        if (i9 == 1) {
            BottomSheetBehavior bottomSheetBehavior = this.z;
            if (bottomSheetBehavior.K) {
                bottomSheetBehavior.A(1);
            }
        }
    }

    @Override // i8.l
    public final void x(View view, int i9, int i10) {
        this.z.t(i10);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    @Override // i8.l
    public final void y(View view, float f9, float f10) {
        int i9 = 6;
        BottomSheetBehavior bottomSheetBehavior = this.z;
        if (f10 < 0.0f) {
            if (bottomSheetBehavior.f3279b) {
                i9 = 3;
            } else {
                int top = view.getTop();
                System.currentTimeMillis();
                if (top <= bottomSheetBehavior.E) {
                    i9 = 3;
                }
            }
        } else if (bottomSheetBehavior.I && bottomSheetBehavior.B(view, f10)) {
            if (Math.abs(f9) >= Math.abs(f10) || f10 <= bottomSheetBehavior.f3283d) {
                if (view.getTop() > (bottomSheetBehavior.w() + bottomSheetBehavior.T) / 2) {
                    i9 = 5;
                } else if (bottomSheetBehavior.f3279b || Math.abs(view.getTop() - bottomSheetBehavior.w()) < Math.abs(view.getTop() - bottomSheetBehavior.E)) {
                    i9 = 3;
                }
            } else {
                i9 = 5;
            }
        } else if (f10 == 0.0f || Math.abs(f9) > Math.abs(f10)) {
            int top2 = view.getTop();
            if (!bottomSheetBehavior.f3279b) {
                int i10 = bottomSheetBehavior.E;
                if (top2 < i10) {
                    if (top2 < Math.abs(top2 - bottomSheetBehavior.G)) {
                        i9 = 3;
                    }
                } else if (Math.abs(top2 - i10) >= Math.abs(top2 - bottomSheetBehavior.G)) {
                    i9 = 4;
                }
            } else if (Math.abs(top2 - bottomSheetBehavior.D) < Math.abs(top2 - bottomSheetBehavior.G)) {
                i9 = 3;
            } else {
                i9 = 4;
            }
        } else if (bottomSheetBehavior.f3279b) {
            i9 = 4;
        } else {
            int top3 = view.getTop();
            if (Math.abs(top3 - bottomSheetBehavior.E) >= Math.abs(top3 - bottomSheetBehavior.G)) {
                i9 = 4;
            }
        }
        bottomSheetBehavior.getClass();
        bottomSheetBehavior.C(view, i9, true);
    }
}
