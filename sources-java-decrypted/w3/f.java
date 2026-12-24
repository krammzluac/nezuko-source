package w3;

import android.view.animation.Animation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.nezukosamp.launcher.ui.fragment.FavoriteServersFragment;
import com.nezukosamp.launcher.ui.fragment.HostedServersFragment;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f9666b;

    public /* synthetic */ f(SwipeRefreshLayout swipeRefreshLayout, int i9) {
        this.f9665a = i9;
        this.f9666b = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        j jVar;
        int i9 = this.f9665a;
        SwipeRefreshLayout swipeRefreshLayout = this.f9666b;
        switch (i9) {
            case 0:
                if (!swipeRefreshLayout.f1980u) {
                    swipeRefreshLayout.l();
                } else {
                    swipeRefreshLayout.R.setAlpha(255);
                    swipeRefreshLayout.R.start();
                    if (swipeRefreshLayout.W && (jVar = swipeRefreshLayout.f1979t) != null) {
                        f6.a aVar = (f6.a) jVar;
                        int i10 = aVar.f4362s;
                        Object obj = aVar.f4363t;
                        switch (i10) {
                            case 3:
                                ((FavoriteServersFragment) obj).I();
                                break;
                            default:
                                HostedServersFragment hostedServersFragment = (HostedServersFragment) obj;
                                hostedServersFragment.f3564o0.setRefreshing(true);
                                hostedServersFragment.f3562m0.b();
                                hostedServersFragment.f3564o0.setRefreshing(false);
                                break;
                        }
                    }
                    swipeRefreshLayout.F = swipeRefreshLayout.L.getTop();
                }
                break;
            default:
                swipeRefreshLayout.getClass();
                g gVar = new g(swipeRefreshLayout, 1);
                swipeRefreshLayout.T = gVar;
                gVar.setDuration(150L);
                a aVar2 = swipeRefreshLayout.L;
                aVar2.f9631s = null;
                aVar2.clearAnimation();
                swipeRefreshLayout.L.startAnimation(swipeRefreshLayout.T);
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
