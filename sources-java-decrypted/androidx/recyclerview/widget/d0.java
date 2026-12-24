package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends a0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f1720q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f1721r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(Object obj, Context context, int i9) {
        super(context);
        this.f1720q = i9;
        this.f1721r = obj;
    }

    @Override // androidx.recyclerview.widget.a0
    public final int b(View view, int i9) {
        switch (this.f1720q) {
            case 1:
                ((CarouselLayoutManager) this.f1721r).getClass();
                throw null;
            default:
                return super.b(view, i9);
        }
    }

    @Override // androidx.recyclerview.widget.a0
    public final float c(DisplayMetrics displayMetrics) {
        switch (this.f1720q) {
            case 0:
                return 100.0f / displayMetrics.densityDpi;
            case 1:
            default:
                return 25.0f / displayMetrics.densityDpi;
            case 2:
                return 100.0f / displayMetrics.densityDpi;
        }
    }

    @Override // androidx.recyclerview.widget.a0
    public final int d(int i9) {
        switch (this.f1720q) {
            case 0:
                return Math.min(100, super.d(i9));
            default:
                return super.d(i9);
        }
    }

    @Override // androidx.recyclerview.widget.a0
    public final PointF e(int i9) {
        switch (this.f1720q) {
            case 1:
                ((CarouselLayoutManager) this.f1721r).getClass();
                return null;
            default:
                return super.e(i9);
        }
    }

    @Override // androidx.recyclerview.widget.a0
    public final void g(View view, e1 e1Var, c1 c1Var) {
        switch (this.f1720q) {
            case 0:
                e0 e0Var = (e0) this.f1721r;
                int[] iArrA = e0Var.a(e0Var.f1725a.getLayoutManager(), view);
                int i9 = iArrA[0];
                int i10 = iArrA[1];
                int iCeil = (int) Math.ceil(((double) d(Math.max(Math.abs(i9), Math.abs(i10)))) / 0.3356d);
                if (iCeil > 0) {
                    DecelerateInterpolator decelerateInterpolator = this.f1688j;
                    c1Var.f1710a = i9;
                    c1Var.f1711b = i10;
                    c1Var.f1712c = iCeil;
                    c1Var.f1714e = decelerateInterpolator;
                    c1Var.f1715f = true;
                }
                break;
            default:
                super.g(view, e1Var, c1Var);
                break;
        }
    }
}
