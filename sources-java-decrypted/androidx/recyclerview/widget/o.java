package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1828a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1829b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1830c;

    public o(View view) {
        this.f1830c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f1828a) {
            case 0:
                this.f1829b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i9 = this.f1828a;
        Object obj = this.f1830c;
        switch (i9) {
            case 0:
                if (!this.f1829b) {
                    q qVar = (q) obj;
                    if (((Float) qVar.z.getAnimatedValue()).floatValue() != 0.0f) {
                        qVar.A = 2;
                        qVar.f1865s.invalidate();
                    } else {
                        qVar.A = 0;
                        qVar.g(0);
                    }
                } else {
                    this.f1829b = false;
                }
                break;
            default:
                View view = (View) obj;
                y3.a0.f10744a.n(view, 1.0f);
                if (this.f1829b) {
                    view.setLayerType(0, null);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f1828a) {
            case 1:
                View view = (View) this.f1830c;
                WeakHashMap weakHashMap = r2.y0.f7923a;
                if (r2.h0.h(view) && view.getLayerType() == 0) {
                    this.f1829b = true;
                    view.setLayerType(2, null);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public o(q qVar) {
        this.f1830c = qVar;
    }
}
