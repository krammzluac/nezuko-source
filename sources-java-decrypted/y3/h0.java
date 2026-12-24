package y3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends AnimatorListenerAdapter implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f10766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f10768c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10771f = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10769d = true;

    public h0(View view, int i9) {
        this.f10766a = view;
        this.f10767b = i9;
        this.f10768c = (ViewGroup) view.getParent();
        f(true);
    }

    @Override // y3.q
    public final void a() {
    }

    @Override // y3.q
    public final void b(r rVar) {
        if (!this.f10771f) {
            a0.f10744a.l(this.f10766a, this.f10767b);
            ViewGroup viewGroup = this.f10768c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
        rVar.w(this);
    }

    @Override // y3.q
    public final void c() {
        f(false);
    }

    @Override // y3.q
    public final void d(r rVar) {
    }

    @Override // y3.q
    public final void e() {
        f(true);
    }

    public final void f(boolean z) {
        ViewGroup viewGroup;
        if (!this.f10769d || this.f10770e == z || (viewGroup = this.f10768c) == null) {
            return;
        }
        this.f10770e = z;
        i8.l.H(viewGroup, z);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f10771f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f10771f) {
            a0.f10744a.l(this.f10766a, this.f10767b);
            ViewGroup viewGroup = this.f10768c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        if (this.f10771f) {
            return;
        }
        a0.f10744a.l(this.f10766a, this.f10767b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        if (this.f10771f) {
            return;
        }
        a0.f10744a.l(this.f10766a, 0);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
