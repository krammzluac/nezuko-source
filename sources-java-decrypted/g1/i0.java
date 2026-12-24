package g1;

import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.h2;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements c0.j, k1, m, i1 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final f0 f4508d0 = new f0();

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final e0 f4509e0 = new e0();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final d0 f4510f0 = new d0(0);
    public int A;
    public boolean B;
    public final d0.h C;
    public boolean D;
    public e1.v E;
    public final x F;
    public w1.b G;
    public d.g0 H;
    public w1.i I;
    public h2 J;
    public boolean K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public final x0 P;
    public final p0 Q;
    public float R;
    public e1.s S;
    public c1 T;
    public boolean U;
    public n0.o V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f4511a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f4512b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f4513c0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f4514s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4515t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4516u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final g4.b f4517v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public d0.h f4518w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4519x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public i0 f4520y;
    public j1 z;

    public i0(int i9, boolean z) {
        this.f4514s = z;
        this.f4515t = i9;
        d0.h hVar = new d0.h();
        hVar.f3807s = new i0[16];
        hVar.f3809u = 0;
        this.f4517v = new g4.b(hVar, new r.j0(13, this));
        d0.h hVar2 = new d0.h();
        hVar2.f3807s = new i0[16];
        hVar2.f3809u = 0;
        this.C = hVar2;
        this.D = true;
        this.E = f4508d0;
        this.F = new x(this);
        this.G = new w1.c(1.0f, 1.0f);
        this.I = w1.i.f9613s;
        this.J = f4509e0;
        this.L = Integer.MAX_VALUE;
        this.M = Integer.MAX_VALUE;
        this.Z = 3;
        this.f4511a0 = 3;
        this.f4512b0 = 3;
        this.f4513c0 = 3;
        this.P = new x0(this);
        this.Q = new p0(this);
        this.U = true;
        this.V = n0.l.f6638s;
    }

    public static boolean C(i0 i0Var) {
        o0 o0Var = i0Var.Q.f4573k;
        return i0Var.B(o0Var.f4559w ? new w1.a(o0Var.f4111v) : null);
    }

    public static void I(i0 i0Var) {
        j1 j1Var;
        v4.d.m(i0Var, "it");
        p0 p0Var = i0Var.Q;
        if (h0.f4504a[q.i.e(p0Var.f4564b)] != 1) {
            throw new IllegalStateException("Unexpected state ".concat(a2.a.E(p0Var.f4564b)));
        }
        if (p0Var.f4565c) {
            i0Var.H(true);
            return;
        }
        if (p0Var.f4566d) {
            i0Var.G(true);
            return;
        }
        if (p0Var.f4568f) {
            i0Var.F(true);
        } else {
            if (!p0Var.f4569g || i0Var.f4514s || (j1Var = i0Var.z) == null) {
                return;
            }
            ((AndroidComposeView) j1Var).x(i0Var, true, true);
        }
    }

    public final void A() {
        if (!this.f4514s) {
            this.D = true;
            return;
        }
        i0 i0VarK = k();
        if (i0VarK != null) {
            i0VarK.A();
        }
    }

    public final boolean B(w1.a aVar) {
        if (aVar == null) {
            return false;
        }
        if (this.f4512b0 == 3) {
            c();
        }
        return this.Q.f4573k.Q(aVar.f9599a);
    }

    public final void D() {
        g4.b bVar = this.f4517v;
        int i9 = ((d0.h) bVar.f4640t).f3809u;
        while (true) {
            i9--;
            if (-1 >= i9) {
                ((d0.h) bVar.f4640t).g();
                ((i7.a) bVar.f4641u).invoke();
                return;
            }
            z((i0) ((d0.h) bVar.f4640t).f3807s[i9]);
        }
    }

    public final void E(int i9, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(a2.a.l("count (", i10, ") must be greater than 0").toString());
        }
        int i11 = (i10 + i9) - 1;
        if (i9 > i11) {
            return;
        }
        while (true) {
            g4.b bVar = this.f4517v;
            Object objM = ((d0.h) bVar.f4640t).m(i11);
            ((i7.a) bVar.f4641u).invoke();
            z((i0) objM);
            if (i11 == i9) {
                return;
            } else {
                i11--;
            }
        }
    }

    public final void F(boolean z) {
        j1 j1Var;
        i0 i0VarK;
        if (this.H == null) {
            throw new IllegalStateException("Lookahead measure cannot be requested on a node that is not a part of theLookaheadLayout".toString());
        }
        j1 j1Var2 = this.z;
        if (j1Var2 == null || this.B || this.f4514s) {
            return;
        }
        ((AndroidComposeView) j1Var2).w(this, true, z);
        m0 m0Var = this.Q.f4574l;
        v4.d.j(m0Var);
        p0 p0Var = m0Var.G;
        i0 i0VarK2 = p0Var.f4563a.k();
        int i9 = p0Var.f4563a.f4512b0;
        if (i0VarK2 == null || i9 == 3) {
            return;
        }
        while (i0VarK2.f4512b0 == i9 && (i0VarK = i0VarK2.k()) != null) {
            i0VarK2 = i0VarK;
        }
        int iE = q.i.e(i9);
        if (iE == 0) {
            i0VarK2.F(z);
        } else {
            if (iE != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
            }
            if (i0VarK2.f4514s || (j1Var = i0VarK2.z) == null) {
                return;
            }
            ((AndroidComposeView) j1Var).x(i0VarK2, true, z);
        }
    }

    public final void G(boolean z) {
        j1 j1Var;
        if (this.f4514s || (j1Var = this.z) == null) {
            return;
        }
        int i9 = h1.f4505a;
        ((AndroidComposeView) j1Var).x(this, false, z);
    }

    public final void H(boolean z) {
        j1 j1Var;
        i0 i0VarK;
        if (this.B || this.f4514s || (j1Var = this.z) == null) {
            return;
        }
        int i9 = h1.f4505a;
        ((AndroidComposeView) j1Var).w(this, false, z);
        p0 p0Var = this.Q.f4573k.G;
        i0 i0VarK2 = p0Var.f4563a.k();
        int i10 = p0Var.f4563a.f4512b0;
        if (i0VarK2 == null || i10 == 3) {
            return;
        }
        while (i0VarK2.f4512b0 == i10 && (i0VarK = i0VarK2.k()) != null) {
            i0VarK2 = i0VarK;
        }
        int iE = q.i.e(i10);
        if (iE == 0) {
            i0VarK2.H(z);
        } else {
            if (iE != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
            }
            i0VarK2.G(z);
        }
    }

    public final void J() {
        x0 x0Var = this.P;
        d0.h hVar = x0Var.f4612f;
        if (hVar == null) {
            return;
        }
        int i9 = hVar.f3809u;
        n0.n nVar = x0Var.f4610d.f6642v;
        for (int i10 = i9 - 1; nVar != null && i10 >= 0; i10--) {
            boolean z = nVar.B;
            if (z) {
                if (!z) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                nVar.m();
                nVar.j();
            }
            nVar = nVar.f6642v;
        }
    }

    public final void K() {
        d0.h hVarM = m();
        int i9 = hVarM.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVarM.f3807s;
            int i10 = 0;
            do {
                i0 i0Var = (i0) objArr[i10];
                int i11 = i0Var.f4513c0;
                i0Var.f4512b0 = i11;
                if (i11 != 3) {
                    i0Var.K();
                }
                i10++;
            } while (i10 < i9);
        }
    }

    public final void L(e1.v vVar) {
        v4.d.m(vVar, "value");
        if (v4.d.c(this.E, vVar)) {
            return;
        }
        this.E = vVar;
        x xVar = this.F;
        xVar.getClass();
        xVar.f4606a.a(vVar);
        s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void M(n0.o oVar) {
        boolean z;
        n0.n nVar;
        r0 r0VarC0;
        c0 c0Var;
        n0.o oVar2;
        v4.d.m(oVar, "value");
        if (this.f4514s && this.V != n0.l.f6638s) {
            throw new IllegalArgumentException("Modifiers are not supported on virtual LayoutNodes".toString());
        }
        this.V = oVar;
        x0 x0Var = this.P;
        x0Var.getClass();
        n0.n nVar2 = x0Var.f4611e;
        u uVar = y0.f4624a;
        if (nVar2 == uVar) {
            throw new IllegalStateException("Check failed.".toString());
        }
        nVar2.f6642v = uVar;
        uVar.f6643w = nVar2;
        x0Var.f4611e = uVar;
        d0.h hVar = x0Var.f4612f;
        int i9 = 0;
        if (hVar == null) {
            hVar = new d0.h();
            hVar.f3807s = new n0.m[0];
            hVar.f3809u = 0;
        }
        d0.h hVar2 = hVar;
        d0.h hVar3 = x0Var.f4613g;
        if (hVar3 == null) {
            hVar3 = new d0.h();
            hVar3.f3807s = new n0.m[16];
            hVar3.f3809u = 0;
        }
        d0.h hVar4 = hVar3;
        n0.o[] oVarArr = new n0.o[hVar4.f3809u];
        d0.h hVar5 = new d0.h();
        hVar5.f3807s = oVarArr;
        hVar5.f3809u = 0;
        loop0: while (true) {
            hVar5.b(oVar);
            while (true) {
                z = true;
                if (!hVar5.k()) {
                    break loop0;
                }
                oVar2 = (n0.o) hVar5.m(hVar5.f3809u - 1);
                if (oVar2 instanceof n0.i) {
                    break;
                } else if (oVar2 instanceof n0.m) {
                    hVar4.b(oVar2);
                } else {
                    oVar2.n(new p.d0(15, hVar4));
                }
            }
            n0.i iVar = (n0.i) oVar2;
            hVar5.b(iVar.f6635t);
            oVar = iVar.f6634s;
        }
        int i10 = hVar4.f3809u;
        int i11 = hVar2.f3809u;
        u uVar2 = x0Var.f4610d;
        if (i10 == i11) {
            n0.n nVarE = uVar2.f6642v;
            int i12 = i11 - 1;
            int i13 = 0;
            boolean z8 = false;
            while (nVarE != null && i12 >= 0) {
                n0.m mVar = (n0.m) hVar2.f3807s[i12];
                n0.m mVar2 = (n0.m) hVar4.f3807s[i12];
                int iA = y0.a(mVar, mVar2);
                if (iA == 0) {
                    i12++;
                    nVarE = nVarE.f6643w;
                    break;
                }
                if (iA == 1) {
                    nVarE = x0.e(mVar, mVar2, nVarE);
                }
                if (!nVarE.B) {
                    z8 = true;
                }
                i13 |= nVarE.f6640t;
                nVarE.f6641u = i13;
                nVarE = nVarE.f6642v;
                i12--;
            }
            n0.n nVar3 = nVarE;
            int i14 = i12;
            if (i14 <= 0) {
                z = z8;
            } else {
                if (nVar3 == null) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                i11 = i14;
                i10 = i14;
                nVar = nVar3;
                x0Var.d(hVar2, i11, hVar4, i10, nVar);
                i9 = 1;
            }
        } else if (i11 == 0) {
            n0.n nVarB = uVar2;
            for (int i15 = i10 - 1; i15 >= 0; i15--) {
                nVarB = x0.b((n0.m) hVar4.f3807s[i15], nVarB);
                i9 |= nVarB.f6640t;
                nVarB.f6641u = i9;
            }
            i9 = 1;
        } else if (i10 == 0) {
            int i16 = i11 - 1;
            n0.n nVar4 = uVar2.f6642v;
            while (nVar4 != null && i16 >= 0) {
                n0.n nVar5 = nVar4.f6642v;
                x0.c(nVar4);
                i16--;
                nVar4 = nVar5;
            }
            i9 = 1;
            z = false;
        } else {
            nVar = uVar2;
            x0Var.d(hVar2, i11, hVar4, i10, nVar);
            i9 = 1;
        }
        x0Var.f4612f = hVar4;
        hVar2.g();
        x0Var.f4613g = hVar2;
        n0.n nVar6 = x0Var.f4611e;
        u uVar3 = y0.f4624a;
        if (nVar6 != uVar3) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n0.n nVar7 = uVar3.f6643w;
        if (nVar7 == null) {
            nVar7 = uVar2;
        }
        x0Var.f4611e = nVar7;
        nVar7.f6642v = null;
        uVar3.f6643w = null;
        if (nVar7 == uVar3) {
            throw new IllegalStateException("Check failed.".toString());
        }
        v vVar = x0Var.f4608b;
        i0 i0Var = x0Var.f4607a;
        if (i9 != 0) {
            c1 c1Var = vVar;
            for (n0.n nVar8 = uVar2.f6642v; nVar8 != null; nVar8 = nVar8.f6642v) {
                if ((nVar8.f6640t & 2) == 0 || !(nVar8 instanceof a0)) {
                    nVar8.f6645y = c1Var;
                } else {
                    c1 c1Var2 = nVar8.f6645y;
                    if (c1Var2 != null) {
                        c0Var = (c0) c1Var2;
                        a0 a0Var = c0Var.V;
                        c0Var.V = (a0) nVar8;
                        if (a0Var != nVar8) {
                            c0Var.u0();
                        }
                    } else {
                        a0 a0Var2 = (a0) nVar8;
                        v4.d.m(i0Var, "layoutNode");
                        c0Var = new c0(i0Var);
                        c0Var.V = a0Var2;
                        c0Var.W = ((((n0.n) a0Var2).f6639s.f6640t & 512) == 0 || !(a0Var2 instanceof w)) ? null : (w) a0Var2;
                        nVar8.f6645y = c0Var;
                    }
                    c1Var.A = c0Var;
                    c0Var.z = c1Var;
                    c1Var = c0Var;
                }
            }
            i0 i0VarK = i0Var.k();
            c1Var.A = i0VarK != null ? i0VarK.P.f4608b : null;
            x0Var.f4609c = c1Var;
        }
        if (z && i0Var.u()) {
            x0Var.a();
        }
        c1 c1Var3 = vVar.z;
        for (c1 c1Var4 = x0Var.f4609c; !v4.d.c(c1Var4, c1Var3) && c1Var4 != null; c1Var4 = c1Var4.z) {
            d.g0 g0Var = this.H;
            if (g0Var != null) {
                r0 r0Var = c1Var4.I;
                r0VarC0 = !v4.d.c(g0Var, r0Var != null ? r0Var.z : null) ? c1Var4.c0(g0Var) : c1Var4.I;
            } else {
                r0VarC0 = null;
            }
            c1Var4.I = r0VarC0;
        }
        this.Q.d();
    }

    public final void N() {
        if (this.f4516u <= 0 || !this.f4519x) {
            return;
        }
        int i9 = 0;
        this.f4519x = false;
        d0.h hVar = this.f4518w;
        if (hVar == null) {
            hVar = new d0.h();
            hVar.f3807s = new i0[16];
            hVar.f3809u = 0;
            this.f4518w = hVar;
        }
        hVar.g();
        d0.h hVar2 = (d0.h) this.f4517v.f4640t;
        int i10 = hVar2.f3809u;
        if (i10 > 0) {
            Object[] objArr = hVar2.f3807s;
            do {
                i0 i0Var = (i0) objArr[i9];
                if (i0Var.f4514s) {
                    hVar.d(hVar.f3809u, i0Var.m());
                } else {
                    hVar.b(i0Var);
                }
                i9++;
            } while (i9 < i10);
        }
        p0 p0Var = this.Q;
        p0Var.f4573k.F = true;
        m0 m0Var = p0Var.f4574l;
        if (m0Var != null) {
            m0Var.D = true;
        }
    }

    @Override // g1.i1
    public final void a() {
        n0.n nVar;
        x0 x0Var = this.P;
        v vVar = x0Var.f4608b;
        boolean zK = h.k(128);
        if (zK) {
            nVar = vVar.V;
        } else {
            nVar = vVar.V.f6642v;
            if (nVar == null) {
                return;
            }
        }
        s0.b0 b0Var = c1.R;
        for (n0.n nVarM0 = vVar.m0(zK); nVarM0 != null && (nVarM0.f6641u & 128) != 0; nVarM0 = nVarM0.f6643w) {
            if ((nVarM0.f6640t & 128) != 0 && (nVarM0 instanceof z)) {
                ((e) ((z) nVarM0)).o(x0Var.f4608b);
            }
            if (nVarM0 == nVar) {
                return;
            }
        }
    }

    public final void b(j1 j1Var) {
        d.g0 g0Var;
        m0 m0Var;
        r0 r0VarC0;
        v4.d.m(j1Var, "owner");
        if (this.z != null) {
            throw new IllegalStateException(("Cannot attach " + this + " as it already is attached.  Tree: " + e(0)).toString());
        }
        i0 i0Var = this.f4520y;
        if (i0Var != null && !v4.d.c(i0Var.z, j1Var)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(j1Var);
            sb.append(") than the parent's owner(");
            i0 i0VarK = k();
            sb.append(i0VarK != null ? i0VarK.z : null);
            sb.append("). This tree: ");
            sb.append(e(0));
            sb.append(" Parent tree: ");
            i0 i0Var2 = this.f4520y;
            sb.append(i0Var2 != null ? i0Var2.e(0) : null);
            throw new IllegalStateException(sb.toString().toString());
        }
        i0 i0VarK2 = k();
        if (i0VarK2 == null) {
            this.K = true;
        }
        this.z = j1Var;
        this.A = (i0VarK2 != null ? i0VarK2.A : -1) + 1;
        if (s4.h.J(this) != null) {
            ((AndroidComposeView) j1Var).y();
        }
        if (i0VarK2 == null || (g0Var = i0VarK2.H) == null) {
            g0Var = null;
        }
        boolean zC = v4.d.c(g0Var, this.H);
        p0 p0Var = this.Q;
        x0 x0Var = this.P;
        if (!zC) {
            this.H = g0Var;
            if (g0Var != null) {
                p0Var.getClass();
                m0Var = new m0(p0Var, g0Var);
            } else {
                m0Var = null;
            }
            p0Var.f4574l = m0Var;
            c1 c1Var = x0Var.f4608b.z;
            for (c1 c1Var2 = x0Var.f4609c; !v4.d.c(c1Var2, c1Var) && c1Var2 != null; c1Var2 = c1Var2.z) {
                if (g0Var != null) {
                    r0 r0Var = c1Var2.I;
                    r0VarC0 = !v4.d.c(g0Var, r0Var != null ? r0Var.z : null) ? c1Var2.c0(g0Var) : c1Var2.I;
                } else {
                    r0VarC0 = null;
                }
                c1Var2.I = r0VarC0;
            }
        }
        x0Var.a();
        d0.h hVar = (d0.h) this.f4517v.f4640t;
        int i9 = hVar.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVar.f3807s;
            int i10 = 0;
            do {
                ((i0) objArr[i10]).b(j1Var);
                i10++;
            } while (i10 < i9);
        }
        s();
        if (i0VarK2 != null) {
            i0VarK2.s();
        }
        c1 c1Var3 = x0Var.f4608b.z;
        for (c1 c1Var4 = x0Var.f4609c; !v4.d.c(c1Var4, c1Var3) && c1Var4 != null; c1Var4 = c1Var4.z) {
            c1Var4.t0(c1Var4.D, false);
        }
        p0Var.d();
        n0.n nVar = x0Var.f4611e;
        if ((nVar.f6641u & 7168) != 0) {
            while (nVar != null) {
                int i11 = nVar.f6640t;
                if (((i11 & 4096) != 0) | ((i11 & 1024) != 0) | ((i11 & 2048) != 0)) {
                    h.g(nVar, 1);
                }
                nVar = nVar.f6643w;
            }
        }
    }

    public final void c() {
        this.f4513c0 = this.f4512b0;
        this.f4512b0 = 3;
        d0.h hVarM = m();
        int i9 = hVarM.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVarM.f3807s;
            int i10 = 0;
            do {
                i0 i0Var = (i0) objArr[i10];
                if (i0Var.f4512b0 != 3) {
                    i0Var.c();
                }
                i10++;
            } while (i10 < i9);
        }
    }

    public final void d() {
        this.f4513c0 = this.f4512b0;
        this.f4512b0 = 3;
        d0.h hVarM = m();
        int i9 = hVarM.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVarM.f3807s;
            int i10 = 0;
            do {
                i0 i0Var = (i0) objArr[i10];
                if (i0Var.f4512b0 == 2) {
                    i0Var.d();
                }
                i10++;
            } while (i10 < i9);
        }
    }

    public final String e(int i9) {
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < i9; i10++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        d0.h hVarM = m();
        int i11 = hVarM.f3809u;
        if (i11 > 0) {
            Object[] objArr = hVarM.f3807s;
            int i12 = 0;
            do {
                sb.append(((i0) objArr[i12]).e(i9 + 1));
                i12++;
            } while (i12 < i11);
        }
        String string = sb.toString();
        v4.d.l(string, "tree.toString()");
        if (i9 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        v4.d.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final void f() {
        j0 j0Var;
        j1 j1Var = this.z;
        if (j1Var == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            i0 i0VarK = k();
            sb.append(i0VarK != null ? i0VarK.e(0) : null);
            throw new IllegalStateException(sb.toString().toString());
        }
        x0 x0Var = this.P;
        int i9 = x0Var.f4611e.f6641u & 1024;
        n0.n nVar = x0Var.f4610d;
        if (i9 != 0) {
            for (n0.n nVar2 = nVar; nVar2 != null; nVar2 = nVar2.f6642v) {
                if ((nVar2.f6640t & 1024) != 0 && (nVar2 instanceof q0.q)) {
                    q0.q qVar = (q0.q) nVar2;
                    if (qVar.C.a()) {
                        ((q0.g) h.s(this).getFocusOwner()).a(true, false);
                        qVar.p();
                    }
                }
            }
        }
        i0 i0VarK2 = k();
        if (i0VarK2 != null) {
            i0VarK2.p();
            i0VarK2.s();
            this.Z = 3;
        }
        p0 p0Var = this.Q;
        j0 j0Var2 = p0Var.f4573k.D;
        j0Var2.f4467b = true;
        j0Var2.f4468c = false;
        j0Var2.f4470e = false;
        j0Var2.f4469d = false;
        j0Var2.f4471f = false;
        j0Var2.f4472g = false;
        j0Var2.f4473h = null;
        m0 m0Var = p0Var.f4574l;
        if (m0Var != null && (j0Var = m0Var.B) != null) {
            j0Var.f4467b = true;
            j0Var.f4468c = false;
            j0Var.f4470e = false;
            j0Var.f4469d = false;
            j0Var.f4471f = false;
            j0Var.f4472g = false;
            j0Var.f4473h = null;
        }
        if (s4.h.J(this) != null) {
            ((AndroidComposeView) j1Var).y();
        }
        while (nVar != null) {
            if (nVar.B) {
                nVar.j();
            }
            nVar = nVar.f6642v;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) j1Var;
        t0 t0Var = androidComposeView.U;
        t0Var.getClass();
        t0Var.f4593b.c(this);
        androidComposeView.L = true;
        this.z = null;
        this.A = 0;
        d0.h hVar = (d0.h) this.f4517v.f4640t;
        int i10 = hVar.f3809u;
        if (i10 > 0) {
            Object[] objArr = hVar.f3807s;
            int i11 = 0;
            do {
                ((i0) objArr[i11]).f();
                i11++;
            } while (i11 < i10);
        }
        this.L = Integer.MAX_VALUE;
        this.M = Integer.MAX_VALUE;
        this.K = false;
    }

    public final void g(s0.p pVar) {
        v4.d.m(pVar, "canvas");
        this.P.f4609c.e0(pVar);
    }

    public final List h() {
        o0 o0Var = this.Q.f4573k;
        p0 p0Var = o0Var.G;
        p0Var.f4563a.N();
        boolean z = o0Var.F;
        d0.h hVar = o0Var.E;
        if (z) {
            h.e(p0Var.f4563a, hVar, g.z);
            o0Var.F = false;
        }
        return hVar.f();
    }

    public final List i() {
        return m().f();
    }

    public final List j() {
        return ((d0.h) this.f4517v.f4640t).f();
    }

    public final i0 k() {
        i0 i0Var = this.f4520y;
        if (i0Var == null || !i0Var.f4514s) {
            return i0Var;
        }
        if (i0Var != null) {
            return i0Var.k();
        }
        return null;
    }

    public final d0.h l() {
        boolean z = this.D;
        d0.h hVar = this.C;
        if (z) {
            hVar.g();
            hVar.d(hVar.f3809u, m());
            d0 d0Var = f4510f0;
            Object[] objArr = hVar.f3807s;
            int i9 = hVar.f3809u;
            v4.d.m(objArr, "<this>");
            Arrays.sort(objArr, 0, i9, d0Var);
            this.D = false;
        }
        return hVar;
    }

    public final d0.h m() {
        N();
        if (this.f4516u == 0) {
            return (d0.h) this.f4517v.f4640t;
        }
        d0.h hVar = this.f4518w;
        v4.d.j(hVar);
        return hVar;
    }

    public final void n(long j5, s sVar, boolean z, boolean z8) {
        v4.d.m(sVar, "hitTestResult");
        x0 x0Var = this.P;
        x0Var.f4609c.n0(c1.T, x0Var.f4609c.i0(j5), sVar, z, z8);
    }

    public final void o(int i9, i0 i0Var) {
        d0.h hVar;
        int i10;
        v4.d.m(i0Var, "instance");
        int i11 = 0;
        v vVar = null;
        if (i0Var.f4520y != null) {
            StringBuilder sb = new StringBuilder("Cannot insert ");
            sb.append(i0Var);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(e(0));
            sb.append(" Other tree: ");
            i0 i0Var2 = i0Var.f4520y;
            sb.append(i0Var2 != null ? i0Var2.e(0) : null);
            throw new IllegalStateException(sb.toString().toString());
        }
        if (i0Var.z != null) {
            throw new IllegalStateException(("Cannot insert " + i0Var + " because it already has an owner. This tree: " + e(0) + " Other tree: " + i0Var.e(0)).toString());
        }
        i0Var.f4520y = this;
        g4.b bVar = this.f4517v;
        ((d0.h) bVar.f4640t).a(i9, i0Var);
        ((i7.a) bVar.f4641u).invoke();
        A();
        boolean z = this.f4514s;
        boolean z8 = i0Var.f4514s;
        if (z8) {
            if (!(!z)) {
                throw new IllegalArgumentException("Virtual LayoutNode can't be added into a virtual parent".toString());
            }
            this.f4516u++;
        }
        t();
        c1 c1Var = i0Var.P.f4609c;
        x0 x0Var = this.P;
        if (z) {
            i0 i0Var3 = this.f4520y;
            if (i0Var3 != null) {
                vVar = i0Var3.P.f4608b;
            }
        } else {
            vVar = x0Var.f4608b;
        }
        c1Var.A = vVar;
        if (z8 && (i10 = (hVar = (d0.h) i0Var.f4517v.f4640t).f3809u) > 0) {
            Object[] objArr = hVar.f3807s;
            do {
                ((i0) objArr[i11]).P.f4609c.A = x0Var.f4608b;
                i11++;
            } while (i11 < i10);
        }
        j1 j1Var = this.z;
        if (j1Var != null) {
            i0Var.b(j1Var);
        }
        if (i0Var.Q.f4572j > 0) {
            p0 p0Var = this.Q;
            p0Var.c(p0Var.f4572j + 1);
        }
    }

    public final void p() {
        if (this.U) {
            x0 x0Var = this.P;
            c1 c1Var = x0Var.f4608b;
            c1 c1Var2 = x0Var.f4609c.A;
            this.T = null;
            while (!v4.d.c(c1Var, c1Var2)) {
                if ((c1Var != null ? c1Var.Q : null) != null) {
                    this.T = c1Var;
                    break;
                }
                c1Var = c1Var != null ? c1Var.A : null;
            }
        }
        c1 c1Var3 = this.T;
        if (c1Var3 != null && c1Var3.Q == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (c1Var3 != null) {
            c1Var3.p0();
            return;
        }
        i0 i0VarK = k();
        if (i0VarK != null) {
            i0VarK.p();
        }
    }

    @Override // g1.k1
    public final boolean q() {
        return u();
    }

    public final void r() {
        v vVar;
        x0 x0Var = this.P;
        c1 c1Var = x0Var.f4609c;
        while (true) {
            vVar = x0Var.f4608b;
            if (c1Var == vVar) {
                break;
            }
            v4.d.k(c1Var, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            c0 c0Var = (c0) c1Var;
            g1 g1Var = c0Var.Q;
            if (g1Var != null) {
                g1Var.invalidate();
            }
            c1Var = c0Var.z;
        }
        g1 g1Var2 = vVar.Q;
        if (g1Var2 != null) {
            g1Var2.invalidate();
        }
    }

    public final void s() {
        if (this.H != null) {
            F(false);
        } else {
            H(false);
        }
    }

    public final void t() {
        i0 i0VarK;
        if (this.f4516u > 0) {
            this.f4519x = true;
        }
        if (!this.f4514s || (i0VarK = k()) == null) {
            return;
        }
        i0VarK.f4519x = true;
    }

    public final String toString() {
        return androidx.compose.ui.platform.j1.s(this) + " children: " + i().size() + " measurePolicy: " + this.E;
    }

    public final boolean u() {
        return this.z != null;
    }

    public final Boolean v() {
        m0 m0Var = this.Q.f4574l;
        if (m0Var != null) {
            return Boolean.valueOf(m0Var.z);
        }
        return null;
    }

    public final void w() {
        boolean z = this.K;
        this.K = true;
        if (!z) {
            p0 p0Var = this.Q;
            if (p0Var.f4565c) {
                H(true);
            } else if (p0Var.f4568f) {
                F(true);
            }
        }
        x0 x0Var = this.P;
        c1 c1Var = x0Var.f4608b.z;
        for (c1 c1Var2 = x0Var.f4609c; !v4.d.c(c1Var2, c1Var) && c1Var2 != null; c1Var2 = c1Var2.z) {
            if (c1Var2.P) {
                c1Var2.p0();
            }
        }
        d0.h hVarM = m();
        int i9 = hVarM.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVarM.f3807s;
            int i10 = 0;
            do {
                i0 i0Var = (i0) objArr[i10];
                if (i0Var.L != Integer.MAX_VALUE) {
                    i0Var.w();
                    I(i0Var);
                }
                i10++;
            } while (i10 < i9);
        }
    }

    public final void x() {
        if (this.K) {
            int i9 = 0;
            this.K = false;
            d0.h hVarM = m();
            int i10 = hVarM.f3809u;
            if (i10 > 0) {
                Object[] objArr = hVarM.f3807s;
                do {
                    ((i0) objArr[i9]).x();
                    i9++;
                } while (i9 < i10);
            }
        }
    }

    public final void y(int i9, int i10, int i11) {
        if (i9 == i10) {
            return;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i9 > i10 ? i9 + i12 : i9;
            int i14 = i9 > i10 ? i10 + i12 : (i10 + i11) - 2;
            g4.b bVar = this.f4517v;
            Object objM = ((d0.h) bVar.f4640t).m(i13);
            Object obj = bVar.f4641u;
            ((i7.a) obj).invoke();
            ((d0.h) bVar.f4640t).a(i14, (i0) objM);
            ((i7.a) obj).invoke();
        }
        A();
        t();
        s();
    }

    public final void z(i0 i0Var) {
        if (i0Var.Q.f4572j > 0) {
            p0 p0Var = this.Q;
            p0Var.c(p0Var.f4572j - 1);
        }
        if (this.z != null) {
            i0Var.f();
        }
        i0Var.f4520y = null;
        i0Var.P.f4609c.A = null;
        if (i0Var.f4514s) {
            this.f4516u--;
            d0.h hVar = (d0.h) i0Var.f4517v.f4640t;
            int i9 = hVar.f3809u;
            if (i9 > 0) {
                Object[] objArr = hVar.f3807s;
                int i10 = 0;
                do {
                    ((i0) objArr[i10]).P.f4609c.A = null;
                    i10++;
                } while (i10 < i9);
            }
        }
        t();
        A();
    }

    public i0(boolean z, int i9) {
        this((i9 & 2) != 0 ? i1.h.f5175u.addAndGet(1) : 0, (i9 & 1) != 0 ? false : z);
    }
}
