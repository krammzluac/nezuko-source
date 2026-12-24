package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f1764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f1766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f1767e;

    public /* synthetic */ h(k kVar, i iVar, ViewPropertyAnimator viewPropertyAnimator, View view, int i9) {
        this.f1763a = i9;
        this.f1767e = kVar;
        this.f1764b = iVar;
        this.f1765c = viewPropertyAnimator;
        this.f1766d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i9 = this.f1763a;
        k kVar = this.f1767e;
        i iVar = this.f1764b;
        View view = this.f1766d;
        ViewPropertyAnimator viewPropertyAnimator = this.f1765c;
        switch (i9) {
            case 0:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                kVar.c(iVar.f1768a);
                kVar.f1795r.remove(iVar.f1768a);
                kVar.i();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                kVar.c(iVar.f1769b);
                kVar.f1795r.remove(iVar.f1769b);
                kVar.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i9 = this.f1763a;
        k kVar = this.f1767e;
        i iVar = this.f1764b;
        switch (i9) {
            case 0:
                h1 h1Var = iVar.f1768a;
                kVar.getClass();
                break;
            default:
                h1 h1Var2 = iVar.f1769b;
                kVar.getClass();
                break;
        }
    }
}
