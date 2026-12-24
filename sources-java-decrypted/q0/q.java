package q0;

import g1.d1;
import g1.i0;
import g1.x0;
import j7.s;
import java.util.Set;
import r.x;

/* JADX INFO: loaded from: classes.dex */
public final class q extends n0.n implements d1, f1.f {
    public p C = p.f7371v;

    @Override // f1.f
    public final /* synthetic */ q4.a e() {
        return f1.b.f4325n;
    }

    @Override // f1.h
    public final Object g(f1.i iVar) {
        x0 x0Var;
        v4.d.m(iVar, "<this>");
        n0.n nVar = this.f6639s;
        boolean z = nVar.B;
        if (!z) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!z) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n0.n nVar2 = nVar.f6642v;
        i0 i0VarQ = g1.h.q(this);
        while (i0VarQ != null) {
            if ((i0VarQ.P.f4611e.f6641u & 32) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f6640t & 32) != 0 && (nVar2 instanceof f1.f)) {
                        f1.f fVar = (f1.f) nVar2;
                        if (fVar.e().H(iVar)) {
                            return fVar.e().Q(iVar);
                        }
                    }
                    nVar2 = nVar2.f6642v;
                }
            }
            i0VarQ = i0VarQ.k();
            nVar2 = (i0VarQ == null || (x0Var = i0VarQ.P) == null) ? null : x0Var.f4610d;
        }
        return iVar.f4326a.invoke();
    }

    @Override // n0.n
    public final void m() {
        p pVar = this.C;
        if (pVar == p.f7368s || pVar == p.f7370u) {
            ((g) g1.h.r(this).getFocusOwner()).a(true, true);
            return;
        }
        p pVar2 = p.f7369t;
        p pVar3 = p.f7371v;
        if (pVar == pVar2) {
            p();
            this.C = pVar3;
        } else if (pVar == pVar3) {
            p();
        }
    }

    public final i n() {
        x0 x0Var;
        i iVar = new i();
        iVar.f7354a = true;
        l lVar = l.f7365b;
        iVar.f7355b = lVar;
        iVar.f7356c = lVar;
        iVar.f7357d = lVar;
        iVar.f7358e = lVar;
        iVar.f7359f = lVar;
        iVar.f7360g = lVar;
        iVar.f7361h = lVar;
        iVar.f7362i = lVar;
        iVar.f7363j = f.f7345u;
        iVar.f7364k = f.f7346v;
        n0.n nVar = this.f6639s;
        if (!nVar.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n0.n nVar2 = nVar.f6642v;
        i0 i0VarQ = g1.h.q(this);
        while (i0VarQ != null) {
            if ((i0VarQ.P.f4611e.f6641u & 3072) != 0) {
                while (nVar2 != null) {
                    int i9 = nVar2.f6640t;
                    if ((i9 & 3072) != 0) {
                        if ((i9 & 1024) != 0) {
                            return iVar;
                        }
                        if (!(nVar2 instanceof j)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        ((j) nVar2).f(iVar);
                    }
                    nVar2 = nVar2.f6642v;
                }
            }
            i0VarQ = i0VarQ.k();
            nVar2 = (i0VarQ == null || (x0Var = i0VarQ.P) == null) ? null : x0Var.f4610d;
        }
        return iVar;
    }

    public final void o() {
        p pVar = this.C;
        if (pVar == p.f7368s || pVar == p.f7370u) {
            s sVar = new s();
            g1.h.o(this, new x(sVar, 6, this));
            Object obj = sVar.f5715s;
            if (obj == null) {
                v4.d.q0("focusProperties");
                throw null;
            }
            if (((h) obj).a()) {
                return;
            }
            ((g) g1.h.r(this).getFocusOwner()).a(true, true);
        }
    }

    public final void p() {
        x0 x0Var;
        n0.n nVar = this.f6639s;
        if (!nVar.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n0.n nVar2 = nVar.f6642v;
        i0 i0VarQ = g1.h.q(this);
        while (i0VarQ != null) {
            if ((i0VarQ.P.f4611e.f6641u & 5120) != 0) {
                while (nVar2 != null) {
                    int i9 = nVar2.f6640t;
                    if ((i9 & 5120) != 0 && (i9 & 1024) == 0) {
                        if (!(nVar2 instanceof c)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        g gVar = (g) g1.h.r(this).getFocusOwner();
                        gVar.getClass();
                        d dVar = gVar.f7351b;
                        dVar.getClass();
                        dVar.a((Set) dVar.f7341u, (c) nVar2);
                    }
                    nVar2 = nVar2.f6642v;
                }
            }
            i0VarQ = i0VarQ.k();
            nVar2 = (i0VarQ == null || (x0Var = i0VarQ.P) == null) ? null : x0Var.f4610d;
        }
    }
}
