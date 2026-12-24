package w3;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Animation {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9667s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f9668t;

    public /* synthetic */ g(SwipeRefreshLayout swipeRefreshLayout, int i9) {
        this.f9667s = i9;
        this.f9668t = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f9, Transformation transformation) {
        int i9 = this.f9667s;
        SwipeRefreshLayout swipeRefreshLayout = this.f9668t;
        switch (i9) {
            case 0:
                swipeRefreshLayout.setAnimationProgress(f9);
                break;
            case 1:
                swipeRefreshLayout.setAnimationProgress(1.0f - f9);
                break;
            case 2:
                swipeRefreshLayout.getClass();
                int iAbs = swipeRefreshLayout.P - Math.abs(swipeRefreshLayout.O);
                int i10 = swipeRefreshLayout.N;
                swipeRefreshLayout.setTargetOffsetTopAndBottom((i10 + ((int) ((iAbs - i10) * f9))) - swipeRefreshLayout.L.getTop());
                e eVar = swipeRefreshLayout.R;
                float f10 = 1.0f - f9;
                d dVar = eVar.f9659s;
                if (f10 != dVar.f9652p) {
                    dVar.f9652p = f10;
                }
                eVar.invalidateSelf();
                break;
            case 3:
                swipeRefreshLayout.k(f9);
                break;
            default:
                swipeRefreshLayout.getClass();
                swipeRefreshLayout.setAnimationProgress(((-0.0f) * f9) + 0.0f);
                swipeRefreshLayout.k(f9);
                break;
        }
    }
}
