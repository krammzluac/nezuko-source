package com.google.android.gms.internal.measurement;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class r1 extends f1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f3118w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Activity f3119x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ g1 f3120y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(g1 g1Var, Activity activity, int i9) {
        super((h1) g1Var.f2894t, true);
        this.f3118w = i9;
        if (i9 == 1) {
            this.f3119x = activity;
            this.f3120y = g1Var;
            super((h1) g1Var.f2894t, true);
            return;
        }
        if (i9 == 2) {
            this.f3119x = activity;
            this.f3120y = g1Var;
            super((h1) g1Var.f2894t, true);
        } else if (i9 == 3) {
            this.f3119x = activity;
            this.f3120y = g1Var;
            super((h1) g1Var.f2894t, true);
        } else if (i9 != 4) {
            this.f3119x = activity;
            this.f3120y = g1Var;
        } else {
            this.f3119x = activity;
            this.f3120y = g1Var;
            super((h1) g1Var.f2894t, true);
        }
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final void a() {
        switch (this.f3118w) {
            case 0:
                s0 s0Var = ((h1) this.f3120y.f2894t).f2916g;
                q4.a.v(s0Var);
                s0Var.onActivityStarted(new r4.b(this.f3119x), this.f2869t);
                break;
            case 1:
                s0 s0Var2 = ((h1) this.f3120y.f2894t).f2916g;
                q4.a.v(s0Var2);
                s0Var2.onActivityPaused(new r4.b(this.f3119x), this.f2869t);
                break;
            case 2:
                s0 s0Var3 = ((h1) this.f3120y.f2894t).f2916g;
                q4.a.v(s0Var3);
                s0Var3.onActivityResumed(new r4.b(this.f3119x), this.f2869t);
                break;
            case 3:
                s0 s0Var4 = ((h1) this.f3120y.f2894t).f2916g;
                q4.a.v(s0Var4);
                s0Var4.onActivityStopped(new r4.b(this.f3119x), this.f2869t);
                break;
            default:
                s0 s0Var5 = ((h1) this.f3120y.f2894t).f2916g;
                q4.a.v(s0Var5);
                s0Var5.onActivityDestroyed(new r4.b(this.f3119x), this.f2869t);
                break;
        }
    }
}
