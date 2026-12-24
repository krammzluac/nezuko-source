package g1;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class v extends c1 {
    public static final s0.e W;
    public final u V;

    static {
        s0.e eVarD = androidx.compose.ui.graphics.a.d();
        eVarD.c(s0.r.f8399d);
        Paint paint = eVarD.f8372a;
        v4.d.m(paint, "<this>");
        paint.setStrokeWidth(1.0f);
        eVarD.g(1);
        W = eVarD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(i0 i0Var) {
        super(i0Var);
        v4.d.m(i0Var, "layoutNode");
        u uVar = new u(0);
        this.V = uVar;
        uVar.f6645y = this;
    }

    @Override // g1.c1, e1.i0
    public final void K(long j5, float f9, i7.c cVar) {
        super.K(j5, f9, cVar);
        if (this.f4579w) {
            return;
        }
        w0();
        i0 i0Var = this.f4491y;
        i0 i0VarK = i0Var.k();
        x0 x0Var = i0Var.P;
        v vVar = x0Var.f4608b;
        float f10 = vVar.L;
        c1 c1Var = x0Var.f4609c;
        while (c1Var != vVar) {
            v4.d.k(c1Var, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            c0 c0Var = (c0) c1Var;
            f10 += c0Var.L;
            c1Var = c0Var.z;
        }
        if (f10 != i0Var.R) {
            i0Var.R = f10;
            if (i0VarK != null) {
                i0VarK.A();
            }
            if (i0VarK != null) {
                i0VarK.p();
            }
        }
        if (!i0Var.K) {
            if (i0VarK != null) {
                i0VarK.p();
            }
            i0Var.w();
        }
        if (i0VarK == null) {
            i0Var.L = 0;
        } else if (!i0Var.X && i0VarK.Q.f4564b == 3) {
            if (i0Var.L != Integer.MAX_VALUE) {
                throw new IllegalStateException("Place was called on a node which was placed already".toString());
            }
            int i9 = i0VarK.N;
            i0Var.L = i9;
            i0VarK.N = i9 + 1;
        }
        i0Var.Q.f4573k.h();
    }

    @Override // g1.q0
    public final int O(e1.a aVar) {
        v4.d.m(aVar, "alignmentLine");
        r0 r0Var = this.I;
        if (r0Var != null) {
            return r0Var.O(aVar);
        }
        o0 o0Var = this.f4491y.Q.f4573k;
        p0 p0Var = o0Var.G;
        int i9 = p0Var.f4564b;
        j0 j0Var = o0Var.D;
        if (i9 == 1) {
            j0Var.f4471f = true;
            if (j0Var.f4467b) {
                p0Var.f4566d = true;
                p0Var.f4567e = true;
            }
        } else {
            j0Var.f4472g = true;
        }
        o0Var.B().f4580x = true;
        o0Var.h();
        o0Var.B().f4580x = false;
        Integer num = (Integer) j0Var.f4474i.get(aVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // e1.u
    public final e1.i0 a(long j5) {
        N(j5);
        i0 i0Var = this.f4491y;
        d0.h hVarM = i0Var.m();
        int i9 = hVarM.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVarM.f3807s;
            int i10 = 0;
            do {
                i0 i0Var2 = (i0) objArr[i10];
                i0Var2.getClass();
                i0Var2.Z = 3;
                i10++;
            } while (i10 < i9);
        }
        z0(i0Var.E.a(this, i0Var.h(), j5));
        v0();
        return this;
    }

    @Override // g1.c1
    public final r0 c0(d.g0 g0Var) {
        v4.d.m(g0Var, "scope");
        return new t(this, g0Var);
    }

    @Override // g1.c1
    public final n0.n l0() {
        return this.V;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x001c. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // g1.c1
    public final void o0(z0 z0Var, long j5, s sVar, boolean z, boolean z8) {
        float fD0;
        boolean z9;
        i1.f fVarI;
        s sVar2 = sVar;
        v4.d.m(z0Var, "hitTestSource");
        v4.d.m(sVar2, "hitTestResult");
        i0 i0Var = this.f4491y;
        boolean z10 = false;
        int i9 = ((androidx.fragment.app.n0) z0Var).f1419s;
        switch (i9) {
            case 0:
                v4.d.m(i0Var, "parentLayoutNode");
                if (D0(j5)) {
                    z9 = z8;
                    z10 = true;
                } else if (z) {
                    z9 = z8;
                } else {
                    fD0 = d0(j5, j0());
                    if (Float.isInfinite(fD0) || Float.isNaN(fD0)) {
                        z9 = z8;
                    } else {
                        z10 = true;
                        z9 = false;
                    }
                }
                break;
            default:
                v4.d.m(i0Var, "parentLayoutNode");
                q1 q1VarJ = s4.h.J(i0Var);
                if (!(!((q1VarJ == null || (fVarI = h.i(q1VarJ)) == null || !fVarI.f5174u) ? false : true))) {
                    z9 = z8;
                } else if (D0(j5)) {
                    z9 = z8;
                    z10 = true;
                } else if (z) {
                    z9 = z8;
                } else {
                    fD0 = d0(j5, j0());
                    if (Float.isInfinite(fD0)) {
                        z9 = z8;
                    } else {
                        z9 = z8;
                    }
                }
                break;
        }
        if (z10) {
            int i10 = sVar2.f4587u;
            d0.h hVarL = i0Var.l();
            int i11 = hVarL.f3809u;
            if (i11 > 0) {
                Object[] objArr = hVarL.f3807s;
                int i12 = i11 - 1;
                while (true) {
                    i0 i0Var2 = (i0) objArr[i12];
                    if (i0Var2.K) {
                        x0 x0Var = i0Var2.P;
                        switch (i9) {
                            case 0:
                                i0Var2.n(j5, sVar, z, z9);
                                break;
                            default:
                                x0Var.f4609c.n0(c1.U, x0Var.f4609c.i0(j5), sVar, true, z9);
                                break;
                        }
                        long jB = sVar.b();
                        if (Float.intBitsToFloat((int) (jB >> 32)) < 0.0f && ((int) (jB & 4294967295L)) != 0) {
                            n0.n nVarM0 = x0Var.f4609c.m0(h.k(16));
                            if (nVarM0 != null) {
                                n0.n nVar = nVarM0.f6639s;
                                if (!nVar.B) {
                                    throw new IllegalStateException("Check failed.".toString());
                                }
                                if ((nVar.f6641u & 16) != 0) {
                                    while (true) {
                                        nVar = nVar.f6643w;
                                        if (nVar != 0) {
                                            if ((nVar.f6640t & 16) != 0 && (nVar instanceof n1)) {
                                                n0.m mVar = ((e) ((n1) nVar)).C;
                                                v4.d.k(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        objArr = objArr;
                        i10 = i10;
                        i9 = i9;
                        sVar2 = sVar2;
                    }
                    i12--;
                    if (i12 >= 0) {
                        objArr = objArr;
                        i10 = i10;
                        i9 = i9;
                        sVar2 = sVar2;
                    }
                }
            } else {
                i10 = i10;
                sVar2 = sVar2;
            }
            sVar2.f4587u = i10;
        }
    }

    @Override // g1.c1
    public final void x0(s0.p pVar) {
        v4.d.m(pVar, "canvas");
        i0 i0Var = this.f4491y;
        j1 j1VarS = h.s(i0Var);
        d0.h hVarL = i0Var.l();
        int i9 = hVarL.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVarL.f3807s;
            int i10 = 0;
            do {
                i0 i0Var2 = (i0) objArr[i10];
                if (i0Var2.K) {
                    i0Var2.g(pVar);
                }
                i10++;
            } while (i10 < i9);
        }
        if (j1VarS.getShowLayoutBounds()) {
            f0(pVar, W);
        }
    }
}
