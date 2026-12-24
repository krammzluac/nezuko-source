package n5;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.nezukosamp.game.R;
import j.n3;

/* JADX INFO: loaded from: classes.dex */
public final class o extends i.d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f6725l = {533, 567, 850, 750};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f6726m = {1267, 1000, 333, 0};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final n3 f6727n = new n3(Float.class, "animationFraction", 14);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f6728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f6729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator[] f6730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f6731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f6734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public z3.c f6735k;

    public o(Context context, p pVar) {
        super(2);
        this.f6732h = 0;
        this.f6735k = null;
        this.f6731g = pVar;
        this.f6730f = new Interpolator[]{AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_tail_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_tail_interpolator)};
    }

    @Override // i.d
    public final void c() {
        ObjectAnimator objectAnimator = this.f6728d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // i.d
    public final void o() {
        v();
    }

    @Override // i.d
    public final void p(c cVar) {
        this.f6735k = cVar;
    }

    @Override // i.d
    public final void q() {
        ObjectAnimator objectAnimator = this.f6729e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        c();
        if (((k) this.f5034a).isVisible()) {
            this.f6729e.setFloatValues(this.f6734j, 1.0f);
            this.f6729e.setDuration((long) ((1.0f - this.f6734j) * 1800.0f));
            this.f6729e.start();
        }
    }

    @Override // i.d
    public final void s() {
        ObjectAnimator objectAnimator = this.f6728d;
        n3 n3Var = f6727n;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, n3Var, 0.0f, 1.0f);
            this.f6728d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.f6728d.setInterpolator(null);
            this.f6728d.setRepeatCount(-1);
            this.f6728d.addListener(new n(this, 0));
        }
        if (this.f6729e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, n3Var, 1.0f);
            this.f6729e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.f6729e.setInterpolator(null);
            this.f6729e.addListener(new n(this, 1));
        }
        v();
        this.f6728d.start();
    }

    @Override // i.d
    public final void u() {
        this.f6735k = null;
    }

    public final void v() {
        this.f6732h = 0;
        int iM = i8.d.m(this.f6731g.f6697c[0], ((k) this.f5034a).B);
        int[] iArr = (int[]) this.f5036c;
        iArr[0] = iM;
        iArr[1] = iM;
    }
}
