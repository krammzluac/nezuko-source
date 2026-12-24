package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1813s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f1814t;

    public /* synthetic */ m(int i9, Object obj) {
        this.f1813s = i9;
        this.f1814t = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f1813s;
        Object obj = this.f1814t;
        switch (i9) {
            case 0:
                q qVar = (q) obj;
                int i10 = qVar.A;
                ValueAnimator valueAnimator = qVar.z;
                if (i10 == 1) {
                    valueAnimator.cancel();
                } else if (i10 != 2) {
                }
                qVar.A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                break;
            default:
                ((StaggeredGridLayoutManager) obj).y0();
                break;
        }
    }
}
