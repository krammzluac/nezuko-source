package r2;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class n1 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u1 f7867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i2 f7868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i2 f7869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f7871e;

    public n1(u1 u1Var, i2 i2Var, i2 i2Var2, int i9, View view) {
        this.f7867a = u1Var;
        this.f7868b = i2Var;
        this.f7869c = i2Var2;
        this.f7870d = i9;
        this.f7871e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        k2.c cVarE;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        u1 u1Var = this.f7867a;
        u1Var.f7904a.d(animatedFraction);
        float fB = u1Var.f7904a.b();
        int i9 = Build.VERSION.SDK_INT;
        i2 i2Var = this.f7868b;
        z1 y1Var = i9 >= 30 ? new y1(i2Var) : i9 >= 29 ? new x1(i2Var) : new w1(i2Var);
        for (int i10 = 1; i10 <= 256; i10 <<= 1) {
            if ((this.f7870d & i10) == 0) {
                cVarE = i2Var.f7859a.f(i10);
            } else {
                k2.c cVarF = i2Var.f7859a.f(i10);
                k2.c cVarF2 = this.f7869c.f7859a.f(i10);
                float f9 = 1.0f - fB;
                cVarE = i2.e(cVarF, (int) (((double) ((cVarF.f5898a - cVarF2.f5898a) * f9)) + 0.5d), (int) (((double) ((cVarF.f5899b - cVarF2.f5899b) * f9)) + 0.5d), (int) (((double) ((cVarF.f5900c - cVarF2.f5900c) * f9)) + 0.5d), (int) (((double) ((cVarF.f5901d - cVarF2.f5901d) * f9)) + 0.5d));
            }
            y1Var.c(i10, cVarE);
        }
        q1.g(this.f7871e, y1Var.b(), Collections.singletonList(u1Var));
    }
}
