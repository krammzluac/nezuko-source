package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1743a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f1744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f1747e;

    public f(k kVar, h1 h1Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f1747e = kVar;
        this.f1744b = h1Var;
        this.f1745c = view;
        this.f1746d = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f1743a) {
            case 1:
                this.f1745c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i9 = this.f1743a;
        h1 h1Var = this.f1744b;
        k kVar = this.f1747e;
        ViewPropertyAnimator viewPropertyAnimator = this.f1746d;
        switch (i9) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.f1745c.setAlpha(1.0f);
                kVar.c(h1Var);
                kVar.f1794q.remove(h1Var);
                kVar.i();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                kVar.c(h1Var);
                kVar.f1792o.remove(h1Var);
                kVar.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i9 = this.f1743a;
        k kVar = this.f1747e;
        switch (i9) {
            case 0:
                kVar.getClass();
                break;
            default:
                kVar.getClass();
                break;
        }
    }

    public f(k kVar, h1 h1Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f1747e = kVar;
        this.f1744b = h1Var;
        this.f1746d = viewPropertyAnimator;
        this.f1745c = view;
    }
}
