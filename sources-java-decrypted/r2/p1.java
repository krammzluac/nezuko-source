package r2;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import com.google.android.gms.internal.measurement.r4;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p1 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c5.e f7883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i2 f7884b;

    public p1(View view, c5.e eVar) {
        i2 i2VarB;
        this.f7883a = eVar;
        i2 i2VarH = y0.h(view);
        if (i2VarH != null) {
            int i9 = Build.VERSION.SDK_INT;
            i2VarB = (i9 >= 30 ? new y1(i2VarH) : i9 >= 29 ? new x1(i2VarH) : new w1(i2VarH)).b();
        } else {
            i2VarB = null;
        }
        this.f7884b = i2VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        f2 f2Var;
        if (!view.isLaidOut()) {
            this.f7884b = i2.g(view, windowInsets);
            return q1.i(view, windowInsets);
        }
        i2 i2VarG = i2.g(view, windowInsets);
        if (this.f7884b == null) {
            this.f7884b = y0.h(view);
        }
        if (this.f7884b == null) {
            this.f7884b = i2VarG;
            return q1.i(view, windowInsets);
        }
        c5.e eVarJ = q1.j(view);
        if (eVarJ != null && Objects.equals(eVarJ.f2726a, windowInsets)) {
            return q1.i(view, windowInsets);
        }
        i2 i2Var = this.f7884b;
        int i9 = 1;
        int i10 = 0;
        while (true) {
            f2Var = i2VarG.f7859a;
            if (i9 > 256) {
                break;
            }
            if (!f2Var.f(i9).equals(i2Var.f7859a.f(i9))) {
                i10 |= i9;
            }
            i9 <<= 1;
        }
        if (i10 == 0) {
            return q1.i(view, windowInsets);
        }
        i2 i2Var2 = this.f7884b;
        u1 u1Var = new u1(i10, new DecelerateInterpolator(), 160L);
        u1Var.f7904a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(u1Var.f7904a.a());
        k2.c cVarF = f2Var.f(i10);
        k2.c cVarF2 = i2Var2.f7859a.f(i10);
        int iMin = Math.min(cVarF.f5898a, cVarF2.f5898a);
        int i11 = cVarF.f5899b;
        int i12 = cVarF2.f5899b;
        int iMin2 = Math.min(i11, i12);
        int i13 = cVarF.f5900c;
        int i14 = cVarF2.f5900c;
        int iMin3 = Math.min(i13, i14);
        int i15 = cVarF.f5901d;
        int i16 = i10;
        int i17 = cVarF2.f5901d;
        r4 r4Var = new r4(k2.c.b(iMin, iMin2, iMin3, Math.min(i15, i17)), 6, k2.c.b(Math.max(cVarF.f5898a, cVarF2.f5898a), Math.max(i11, i12), Math.max(i13, i14), Math.max(i15, i17)));
        q1.f(view, windowInsets, false);
        duration.addUpdateListener(new n1(u1Var, i2VarG, i2Var2, i16, view));
        duration.addListener(new g1(this, u1Var, view, 1));
        b0.a(view, new o1(this, view, u1Var, r4Var, duration, 0));
        this.f7884b = i2VarG;
        return q1.i(view, windowInsets);
    }
}
