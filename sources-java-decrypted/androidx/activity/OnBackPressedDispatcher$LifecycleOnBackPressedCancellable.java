package androidx.activity;

import android.os.Build;
import androidx.fragment.app.b0;

/* JADX INFO: loaded from: classes.dex */
final class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements androidx.lifecycle.t, a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.lifecycle.p f532s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final q f533t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public u f534u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ v f535v;

    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(v vVar, androidx.lifecycle.p pVar, b0 b0Var) {
        v4.d.m(b0Var, "onBackPressedCallback");
        this.f535v = vVar;
        this.f532s = pVar;
        this.f533t = b0Var;
        pVar.a(this);
    }

    @Override // androidx.activity.a
    public final void cancel() {
        this.f532s.b(this);
        q qVar = this.f533t;
        qVar.getClass();
        qVar.f563b.remove(this);
        u uVar = this.f534u;
        if (uVar != null) {
            uVar.cancel();
        }
        this.f534u = null;
    }

    @Override // androidx.lifecycle.t
    public final void f(androidx.lifecycle.v vVar, androidx.lifecycle.n nVar) {
        if (nVar != androidx.lifecycle.n.ON_START) {
            if (nVar != androidx.lifecycle.n.ON_STOP) {
                if (nVar == androidx.lifecycle.n.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                u uVar = this.f534u;
                if (uVar != null) {
                    uVar.cancel();
                    return;
                }
                return;
            }
        }
        v vVar2 = this.f535v;
        vVar2.getClass();
        q qVar = this.f533t;
        v4.d.m(qVar, "onBackPressedCallback");
        vVar2.f603b.g(qVar);
        u uVar2 = new u(vVar2, qVar);
        qVar.f563b.add(uVar2);
        if (Build.VERSION.SDK_INT >= 33) {
            vVar2.c();
            qVar.f564c = vVar2.f604c;
        }
        this.f534u = uVar2;
    }
}
