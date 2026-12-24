package g1;

import androidx.compose.ui.platform.AndroidComposeView;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends n0.n implements a0, w, o, q1, n1, f1.f, f1.h, m1, z, p, q0.c, q0.j, q0.m, k1, p0.a {
    public n0.m C;
    public boolean D;
    public f1.a E;
    public HashSet F;
    public e1.l G;

    @Override // g1.o
    public final void a(k0 k0Var) {
        v4.d.m(k0Var, "<this>");
        n0.m mVar = this.C;
        v4.d.k(mVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        p0.e eVar = (p0.e) mVar;
        if (this.D && (mVar instanceof p0.d)) {
            n0.m mVar2 = this.C;
            if (mVar2 instanceof p0.d) {
                h.r(this).getSnapshotObserver().a(this, g.f4496t, new r.x(mVar2, 7, this));
            }
            this.D = false;
        }
        eVar.a(k0Var);
    }

    @Override // g1.a0
    public final e1.w b(e1.y yVar, e1.u uVar, long j5) {
        v4.d.m(yVar, "$this$measure");
        n0.m mVar = this.C;
        v4.d.k(mVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((e1.m) mVar).b(yVar, uVar, j5);
    }

    @Override // q0.c
    public final void c(q0.p pVar) {
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // p0.a
    public final long d() {
        return q4.a.G0(h.p(this, 128).f4110u);
    }

    @Override // f1.f
    public final q4.a e() {
        f1.a aVar = this.E;
        return aVar != null ? aVar : f1.b.f4325n;
    }

    @Override // q0.j
    public final void f(q0.h hVar) {
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // f1.h
    public final Object g(f1.i iVar) {
        x0 x0Var;
        v4.d.m(iVar, "<this>");
        this.F.add(iVar);
        n0.n nVar = this.f6639s;
        if (!nVar.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n0.n nVar2 = nVar.f6642v;
        i0 i0VarQ = h.q(this);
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

    @Override // p0.a
    public final w1.b getDensity() {
        return h.q(this).G;
    }

    @Override // p0.a
    public final w1.i getLayoutDirection() {
        return h.q(this).I;
    }

    @Override // g1.q1
    public final i1.f h() {
        n0.m mVar = this.C;
        v4.d.k(mVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        return ((i1.h) ((i1.g) mVar)).f5176t;
    }

    @Override // g1.o
    public final void i() {
        this.D = true;
        h.l(this);
    }

    @Override // n0.n
    public final void k() {
        n(true);
    }

    @Override // n0.n
    public final void l() {
        r();
    }

    public final void n(boolean z) {
        if (!this.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n0.m mVar = this.C;
        if ((this.f6640t & 32) != 0) {
            if (mVar instanceof f1.g) {
                f1.g gVar = (f1.g) mVar;
                f1.a aVar = this.E;
                if (aVar == null || !aVar.H(gVar.getKey())) {
                    v4.d.m(gVar, "element");
                    f1.a aVar2 = new f1.a();
                    aVar2.f4324n = gVar;
                    this.E = aVar2;
                    if (h.q(this).P.f4610d.B) {
                        f1.e modifierLocalManager = h.r(this).getModifierLocalManager();
                        f1.i key = gVar.getKey();
                        modifierLocalManager.getClass();
                        v4.d.m(key, "key");
                        modifierLocalManager.f4328b.b(this);
                        modifierLocalManager.f4329c.b(key);
                        modifierLocalManager.a();
                    }
                } else {
                    aVar.f4324n = gVar;
                    f1.e modifierLocalManager2 = h.r(this).getModifierLocalManager();
                    f1.i key2 = gVar.getKey();
                    modifierLocalManager2.getClass();
                    v4.d.m(key2, "key");
                    modifierLocalManager2.f4328b.b(this);
                    modifierLocalManager2.f4329c.b(key2);
                    modifierLocalManager2.a();
                }
            }
            if (mVar instanceof f1.d) {
                if (z) {
                    s();
                } else {
                    ((AndroidComposeView) h.r(this)).B(new c(this, 0));
                }
            }
        }
        if ((this.f6640t & 4) != 0) {
            if (mVar instanceof p0.d) {
                this.D = true;
            }
            if (!z) {
                h.p(this, 2).p0();
            }
        }
        if ((this.f6640t & 2) != 0) {
            if (h.q(this).P.f4610d.B) {
                c1 c1Var = this.f6645y;
                v4.d.j(c1Var);
                ((c0) c1Var).V = this;
                c1Var.u0();
            }
            if (!z) {
                h.p(this, 2).p0();
                h.q(this).s();
            }
        }
        if ((this.f6640t & 128) != 0) {
            if ((mVar instanceof e1.c0) && h.q(this).P.f4610d.B) {
                h.q(this).s();
            }
            if (mVar instanceof e1.b0) {
                this.G = null;
                if (h.q(this).P.f4610d.B) {
                    j1 j1VarR = h.r(this);
                    d dVar = new d(this);
                    AndroidComposeView androidComposeView = (AndroidComposeView) j1VarR;
                    t0 t0Var = androidComposeView.U;
                    t0Var.getClass();
                    t0Var.f4596e.b(dVar);
                    androidComposeView.C(null);
                }
            }
        }
        if ((this.f6640t & 256) != 0 && (mVar instanceof e1.z) && h.q(this).P.f4610d.B) {
            h.q(this).s();
        }
        if ((this.f6640t & 16) != 0 && (mVar instanceof b1.v)) {
            b1.d0 d0Var = (b1.d0) ((b1.v) mVar);
            d0Var.getClass();
            d0Var.f2163s = this.f6645y;
        }
        if ((this.f6640t & 8) != 0) {
            ((AndroidComposeView) h.r(this)).y();
        }
    }

    public final void o(c1 c1Var) {
        v4.d.m(c1Var, "coordinates");
        this.G = c1Var;
        n0.m mVar = this.C;
        if (mVar instanceof e1.b0) {
            ((e1.b0) mVar).v(c1Var);
        }
    }

    public final void p(b1.i iVar, b1.j jVar, long j5) {
        n0.m mVar = this.C;
        v4.d.k(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        b1.d0 d0Var = (b1.d0) ((b1.v) mVar);
        d0Var.z = j5;
        if (jVar == b1.j.f2201s) {
            d0Var.f2166v = iVar;
        }
        d0Var.w(iVar, jVar);
        List list = iVar.f2199a;
        int size = list.size();
        boolean z = false;
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                z = true;
                break;
            } else if (!s4.h.k((b1.q) list.get(i9))) {
                break;
            } else {
                i9++;
            }
        }
        if (!(!z)) {
            iVar = null;
        }
        d0Var.f2169y = iVar;
    }

    @Override // g1.k1
    public final boolean q() {
        return this.B;
    }

    public final void r() {
        if (!this.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n0.m mVar = this.C;
        if ((this.f6640t & 32) != 0) {
            if (mVar instanceof f1.g) {
                f1.e modifierLocalManager = h.r(this).getModifierLocalManager();
                f1.i key = ((f1.g) mVar).getKey();
                modifierLocalManager.getClass();
                v4.d.m(key, "key");
                modifierLocalManager.f4330d.b(h.q(this));
                modifierLocalManager.f4331e.b(key);
                modifierLocalManager.a();
            }
            if (mVar instanceof f1.d) {
                ((f1.d) mVar).j(h.f4503a);
            }
        }
        if ((this.f6640t & 8) != 0) {
            ((AndroidComposeView) h.r(this)).y();
        }
    }

    public final void s() {
        if (this.B) {
            this.F.clear();
            h.r(this).getSnapshotObserver().a(this, g.f4497u, new c(this, 1));
        }
    }

    public final String toString() {
        return this.C.toString();
    }
}
