package r2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7855d;

    public /* synthetic */ g1(Object obj, Object obj2, Object obj3, int i9) {
        this.f7852a = i9;
        this.f7855d = obj;
        this.f7854c = obj2;
        this.f7853b = obj3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f7852a) {
            case 0:
                ((j1) this.f7854c).b((View) this.f7853b);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i9 = this.f7852a;
        Object obj = this.f7854c;
        switch (i9) {
            case 0:
                ((j1) obj).a();
                break;
            default:
                ((u1) obj).f7904a.d(1.0f);
                q1.e((View) this.f7853b);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f7852a) {
            case 0:
                ((j1) this.f7854c).c();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
