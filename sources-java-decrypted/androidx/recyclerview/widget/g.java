package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f1750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f1755f;

    public g(k kVar, h1 h1Var, int i9, View view, int i10, ViewPropertyAnimator viewPropertyAnimator) {
        this.f1755f = kVar;
        this.f1750a = h1Var;
        this.f1751b = i9;
        this.f1752c = view;
        this.f1753d = i10;
        this.f1754e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i9 = this.f1751b;
        View view = this.f1752c;
        if (i9 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f1753d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f1754e.setListener(null);
        k kVar = this.f1755f;
        h1 h1Var = this.f1750a;
        kVar.c(h1Var);
        kVar.f1793p.remove(h1Var);
        kVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f1755f.getClass();
    }
}
