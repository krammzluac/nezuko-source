package v5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import j.f1;

/* JADX INFO: loaded from: classes.dex */
public final class q extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f9210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f9212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f9213e;

    public q(s sVar, int i9, TextView textView, int i10, TextView textView2) {
        this.f9213e = sVar;
        this.f9209a = i9;
        this.f9210b = textView;
        this.f9211c = i10;
        this.f9212d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        f1 f1Var;
        int i9 = this.f9209a;
        s sVar = this.f9213e;
        sVar.f9228n = i9;
        sVar.f9226l = null;
        TextView textView = this.f9210b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f9211c == 1 && (f1Var = sVar.f9232r) != null) {
                f1Var.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f9212d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f9212d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}
