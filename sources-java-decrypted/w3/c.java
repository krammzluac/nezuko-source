package w3;

import android.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f9635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f9636b;

    public c(e eVar, d dVar) {
        this.f9636b = eVar;
        this.f9635a = dVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        e eVar = this.f9636b;
        d dVar = this.f9635a;
        eVar.a(1.0f, dVar, true);
        dVar.f9647k = dVar.f9641e;
        dVar.f9648l = dVar.f9642f;
        dVar.f9649m = dVar.f9643g;
        dVar.a((dVar.f9646j + 1) % dVar.f9645i.length);
        if (!eVar.f9664x) {
            eVar.f9663w += 1.0f;
            return;
        }
        eVar.f9664x = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (dVar.f9650n) {
            dVar.f9650n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f9636b.f9663w = 0.0f;
    }
}
