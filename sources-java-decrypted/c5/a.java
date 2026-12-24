package c5;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import s5.g;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2715b;

    public /* synthetic */ a(int i9, Object obj) {
        this.f2714a = i9;
        this.f2715b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i9 = this.f2714a;
        Object obj = this.f2715b;
        switch (i9) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g gVar = ((BottomSheetBehavior) obj).f3289i;
                if (gVar != null) {
                    gVar.n(fFloatValue);
                }
                break;
            default:
                ((TextInputLayout) obj).K0.k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
