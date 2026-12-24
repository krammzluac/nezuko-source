package g1;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t extends r0 {
    public final /* synthetic */ int F = 1;
    public final /* synthetic */ c1 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar, d.g0 g0Var) {
        super(vVar, g0Var);
        v4.d.m(g0Var, "scope");
        this.G = vVar;
    }

    @Override // g1.q0
    public final int O(e1.a aVar) {
        LinkedHashMap linkedHashMap = this.E;
        switch (this.F) {
            case 0:
                v4.d.m(aVar, "alignmentLine");
                m0 m0Var = this.f4584y.f4491y.Q.f4574l;
                v4.d.j(m0Var);
                p0 p0Var = m0Var.G;
                int i9 = p0Var.f4564b;
                j0 j0Var = m0Var.B;
                if (i9 == 2) {
                    j0Var.f4471f = true;
                    if (j0Var.f4467b) {
                        p0Var.f4569g = true;
                        p0Var.f4570h = true;
                    }
                } else {
                    j0Var.f4472g = true;
                }
                r0 r0Var = m0Var.B().I;
                if (r0Var != null) {
                    r0Var.f4580x = true;
                }
                m0Var.h();
                r0 r0Var2 = m0Var.B().I;
                if (r0Var2 != null) {
                    r0Var2.f4580x = false;
                }
                Integer num = (Integer) j0Var.f4474i.get(aVar);
                int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
                linkedHashMap.put(aVar, Integer.valueOf(iIntValue));
                return iIntValue;
            default:
                v4.d.m(aVar, "alignmentLine");
                int iC = h.c(this, aVar);
                linkedHashMap.put(aVar, Integer.valueOf(iC));
                return iC;
        }
    }

    @Override // e1.u
    public final e1.i0 a(long j5) {
        switch (this.F) {
            case 0:
                N(j5);
                c1 c1Var = this.f4584y;
                d0.h hVarM = c1Var.f4491y.m();
                int i9 = hVarM.f3809u;
                if (i9 > 0) {
                    Object[] objArr = hVarM.f3807s;
                    int i10 = 0;
                    do {
                        i0 i0Var = (i0) objArr[i10];
                        i0Var.getClass();
                        i0Var.f4511a0 = 3;
                        i10++;
                    } while (i10 < i9);
                }
                i0 i0Var2 = c1Var.f4491y;
                e1.v vVar = i0Var2.E;
                m0 m0Var = i0Var2.Q.f4574l;
                v4.d.j(m0Var);
                p0 p0Var = m0Var.G;
                p0Var.f4563a.i();
                boolean z = m0Var.D;
                d0.h hVar = m0Var.C;
                if (z) {
                    h.e(p0Var.f4563a, hVar, g.f4498v);
                    m0Var.D = false;
                }
                r0.Z(this, vVar.a(this, hVar.f(), j5));
                break;
            default:
                c0 c0Var = (c0) this.G;
                N(j5);
                a0 a0Var = c0Var.V;
                c1 c1Var2 = c0Var.z;
                v4.d.j(c1Var2);
                r0 r0Var = c1Var2.I;
                v4.d.j(r0Var);
                r0.Z(this, a0Var.b(this, r0Var, j5));
                break;
        }
        return this;
    }

    @Override // g1.r0
    public final void a0() {
        switch (this.F) {
            case 0:
                c1 c1Var = this.f4584y;
                m0 m0Var = c1Var.f4491y.Q.f4574l;
                v4.d.j(m0Var);
                if (!m0Var.z) {
                    m0Var.z = true;
                    if (!m0Var.A) {
                        m0Var.R();
                    }
                }
                m0 m0Var2 = c1Var.f4491y.Q.f4574l;
                v4.d.j(m0Var2);
                m0Var2.h();
                break;
            default:
                super.a0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(c0 c0Var, d.g0 g0Var) {
        super(c0Var, g0Var);
        v4.d.m(g0Var, "scope");
        this.G = c0Var;
    }
}
