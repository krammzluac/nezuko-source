package n5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class n extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f6724b;

    public /* synthetic */ n(o oVar, int i9) {
        this.f6723a = i9;
        this.f6724b = oVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f6723a) {
            case 1:
                super.onAnimationEnd(animator);
                o oVar = this.f6724b;
                oVar.c();
                z3.c cVar = oVar.f6735k;
                if (cVar != null) {
                    cVar.a((k) oVar.f5034a);
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f6723a) {
            case 0:
                super.onAnimationRepeat(animator);
                o oVar = this.f6724b;
                oVar.f6732h = (oVar.f6732h + 1) % oVar.f6731g.f6697c.length;
                oVar.f6733i = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
