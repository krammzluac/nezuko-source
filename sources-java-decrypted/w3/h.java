package w3;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: loaded from: classes.dex */
public final class h extends Animation {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9669s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f9670t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f9671u;

    public h(SwipeRefreshLayout swipeRefreshLayout, int i9, int i10) {
        this.f9671u = swipeRefreshLayout;
        this.f9669s = i9;
        this.f9670t = i10;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f9, Transformation transformation) {
        e eVar = this.f9671u.R;
        int i9 = this.f9669s;
        eVar.setAlpha((int) (((this.f9670t - i9) * f9) + i9));
    }
}
