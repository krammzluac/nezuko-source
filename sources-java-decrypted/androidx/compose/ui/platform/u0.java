package androidx.compose.ui.platform;

import android.view.Choreographer;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class u0 implements c0.h1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Choreographer f1119s;

    public u0(Choreographer choreographer) {
        this.f1119s = choreographer;
    }

    @Override // c0.h1
    public final Object G(i7.c cVar, c7.e eVar) {
        e3 e3Var;
        c7.h hVarF = eVar.getContext().f(c7.f.f2742s);
        s0 s0Var = hVarF instanceof s0 ? (s0) hVarF : null;
        s7.h hVar = new s7.h(1, v4.d.N(eVar));
        hVar.q();
        t0 t0Var = new t0(hVar, this, cVar);
        if (s0Var == null || !v4.d.c(s0Var.f1082u, this.f1119s)) {
            this.f1119s.postFrameCallback(t0Var);
            e3Var = new e3(this, 3, t0Var);
        } else {
            synchronized (s0Var.f1084w) {
                s0Var.f1086y.add(t0Var);
                if (!s0Var.B) {
                    s0Var.B = true;
                    s0Var.f1082u.postFrameCallback(s0Var.C);
                }
            }
            e3Var = new e3(s0Var, 2, t0Var);
        }
        hVar.n(e3Var);
        return hVar.p();
    }

    @Override // c7.j
    public final c7.j H(c7.j jVar) {
        v4.d.m(jVar, "context");
        return c6.u(this, jVar);
    }

    @Override // c7.j
    public final c7.h f(c7.i iVar) {
        v4.d.m(iVar, "key");
        return i8.d.y(this, iVar);
    }

    @Override // c7.h
    public final c7.i getKey() {
        return c0.l.f2534t;
    }

    @Override // c7.j
    public final c7.j q(c7.i iVar) {
        v4.d.m(iVar, "key");
        return i8.d.N(this, iVar);
    }

    @Override // c7.j
    public final Object y(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }
}
