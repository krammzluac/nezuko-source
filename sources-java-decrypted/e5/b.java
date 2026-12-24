package e5;

import android.animation.ValueAnimator;
import v5.l;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4187b;

    public /* synthetic */ b(int i9, Object obj) {
        this.f4186a = i9;
        this.f4187b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i9 = this.f4186a;
        Object obj = this.f4187b;
        switch (i9) {
            case 0:
                d dVar = (d) obj;
                dVar.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dVar.f4198j.setAlpha((int) (255.0f * fFloatValue));
                dVar.f4212x = fFloatValue;
                break;
            default:
                l lVar = (l) obj;
                lVar.getClass();
                lVar.f9208d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
