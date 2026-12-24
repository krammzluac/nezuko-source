package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class p implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f1838a;

    public p(q qVar) {
        this.f1838a = qVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        q qVar = this.f1838a;
        qVar.f1849c.setAlpha(iFloatValue);
        qVar.f1850d.setAlpha(iFloatValue);
        qVar.f1865s.invalidate();
    }
}
