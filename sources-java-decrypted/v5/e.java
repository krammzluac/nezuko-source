package v5;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class e extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f9171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TimeInterpolator f9172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EditText f9173i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f9174j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f9175k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f9176l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f9177m;

    public e(o oVar) {
        super(oVar);
        this.f9174j = new b(0, this);
        this.f9175k = new c(this, 0);
        this.f9169e = i8.d.V(oVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f9170f = i8.d.V(oVar.getContext(), R.attr.motionDurationShort3, 150);
        this.f9171g = i8.d.W(oVar.getContext(), R.attr.motionEasingLinearInterpolator, z4.a.f11079a);
        this.f9172h = i8.d.W(oVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, z4.a.f11082d);
    }

    @Override // v5.p
    public final void a() {
        if (this.f9206b.H != null) {
            return;
        }
        t(u());
    }

    @Override // v5.p
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // v5.p
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // v5.p
    public final View.OnFocusChangeListener e() {
        return this.f9175k;
    }

    @Override // v5.p
    public final View.OnClickListener f() {
        return this.f9174j;
    }

    @Override // v5.p
    public final View.OnFocusChangeListener g() {
        return this.f9175k;
    }

    @Override // v5.p
    public final void m(EditText editText) {
        this.f9173i = editText;
        this.f9205a.setEndIconVisible(u());
    }

    @Override // v5.p
    public final void p(boolean z) {
        if (this.f9206b.H == null) {
            return;
        }
        t(z);
    }

    @Override // v5.p
    public final void r() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f9172h);
        valueAnimatorOfFloat.setDuration(this.f9170f);
        final int i9 = 0;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: v5.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f9162b;

            {
                this.f9162b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i10 = i9;
                e eVar = this.f9162b;
                switch (i10) {
                    case 0:
                        eVar.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = eVar.f9208d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                    default:
                        eVar.getClass();
                        eVar.f9208d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f9171g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i10 = this.f9169e;
        valueAnimatorOfFloat2.setDuration(i10);
        final int i11 = 1;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: v5.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f9162b;

            {
                this.f9162b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i12 = i11;
                e eVar = this.f9162b;
                switch (i12) {
                    case 0:
                        eVar.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = eVar.f9208d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                    default:
                        eVar.getClass();
                        eVar.f9208d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f9176l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f9176l.addListener(new d(this, i9));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i10);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: v5.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f9162b;

            {
                this.f9162b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i12 = i11;
                e eVar = this.f9162b;
                switch (i12) {
                    case 0:
                        eVar.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = eVar.f9208d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                    default:
                        eVar.getClass();
                        eVar.f9208d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                }
            }
        });
        this.f9177m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new d(this, i11));
    }

    @Override // v5.p
    public final void s() {
        EditText editText = this.f9173i;
        if (editText != null) {
            editText.post(new androidx.activity.b(14, this));
        }
    }

    public final void t(boolean z) {
        boolean z8 = this.f9206b.c() == z;
        if (z && !this.f9176l.isRunning()) {
            this.f9177m.cancel();
            this.f9176l.start();
            if (z8) {
                this.f9176l.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.f9176l.cancel();
        this.f9177m.start();
        if (z8) {
            this.f9177m.end();
        }
    }

    public final boolean u() {
        EditText editText = this.f9173i;
        return editText != null && (editText.hasFocus() || this.f9208d.hasFocus()) && this.f9173i.getText().length() > 0;
    }
}
