package q0;

import androidx.compose.ui.focus.FocusOwnerImpl$modifier$1;
import androidx.compose.ui.platform.s;
import g1.i0;
import g1.u0;
import g1.x0;
import java.util.LinkedHashSet;
import n0.n;
import p.d0;
import q0.q;
import r.j0;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public final class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f7350a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f7351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FocusOwnerImpl$modifier$1 f7352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w1.i f7353d;

    /* JADX WARN: Type inference failed for: r3v5, types: [androidx.compose.ui.focus.FocusOwnerImpl$modifier$1] */
    public g(s sVar) {
        d dVar = new d();
        dVar.f7339s = sVar;
        dVar.f7340t = new LinkedHashSet();
        dVar.f7341u = new LinkedHashSet();
        dVar.f7342v = new LinkedHashSet();
        dVar.f7343w = new j0(5, dVar);
        this.f7351b = dVar;
        this.f7352c = new u0() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
            @Override // g1.u0
            public final n d() {
                return this.f844s.f7350a;
            }

            public final boolean equals(Object obj) {
                return obj == this;
            }

            @Override // g1.u0
            public final n f(n nVar) {
                q qVar = (q) nVar;
                d.m(qVar, "node");
                return qVar;
            }

            public final int hashCode() {
                return this.f844s.f7350a.hashCode();
            }
        };
    }

    public final void a(boolean z, boolean z8) {
        p pVar;
        q qVar = this.f7350a;
        p pVar2 = qVar.C;
        if (androidx.compose.ui.focus.a.d(qVar, z, z8)) {
            int iOrdinal = pVar2.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                pVar = p.f7368s;
            } else {
                if (iOrdinal != 3) {
                    throw new androidx.fragment.app.q();
                }
                pVar = p.f7371v;
            }
            qVar.getClass();
            qVar.C = pVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:150:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:160:0x0202  */
    /* JADX WARN: Code duplicated, block: B:90:0x012a A[PHI: r3
      0x012a: PHI (r3v18 java.lang.Boolean) = (r3v17 java.lang.Boolean), (r3v30 java.lang.Boolean), (r3v37 java.lang.Boolean) binds: [B:89:0x0128, B:138:0x01be, B:102:0x0150] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean b(int i9) {
        f fVar;
        b bVar;
        l lVar;
        boolean zA;
        int iOrdinal;
        Boolean boolC;
        q qVar;
        q qVar2;
        x0 x0Var;
        q qVar3 = this.f7350a;
        q qVarF = androidx.compose.ui.focus.a.f(qVar3);
        if (qVarF == null) {
            return false;
        }
        w1.i iVar = this.f7353d;
        if (iVar == null) {
            v4.d.q0("layoutDirection");
            throw null;
        }
        i iVarN = qVarF.n();
        int i10 = 4;
        if (b.a(i9, 1)) {
            lVar = iVarN.f7355b;
        } else if (b.a(i9, 2)) {
            lVar = iVarN.f7356c;
        } else if (b.a(i9, 5)) {
            lVar = iVarN.f7357d;
        } else if (b.a(i9, 6)) {
            lVar = iVarN.f7358e;
        } else if (b.a(i9, 3)) {
            int iOrdinal2 = iVar.ordinal();
            if (iOrdinal2 == 0) {
                lVar = iVarN.f7361h;
            } else {
                if (iOrdinal2 != 1) {
                    throw new androidx.fragment.app.q();
                }
                lVar = iVarN.f7362i;
            }
            if (v4.d.c(lVar, l.f7365b)) {
                lVar = null;
            }
            if (lVar == null) {
                lVar = iVarN.f7359f;
            }
        } else if (b.a(i9, 4)) {
            int iOrdinal3 = iVar.ordinal();
            if (iOrdinal3 == 0) {
                lVar = iVarN.f7362i;
            } else {
                if (iOrdinal3 != 1) {
                    throw new androidx.fragment.app.q();
                }
                lVar = iVarN.f7361h;
            }
            if (v4.d.c(lVar, l.f7365b)) {
                lVar = null;
            }
            if (lVar == null) {
                lVar = iVarN.f7360g;
            }
        } else {
            if (b.a(i9, 7)) {
                fVar = iVarN.f7363j;
                bVar = new b(i9);
            } else {
                if (!b.a(i9, 8)) {
                    throw new IllegalStateException("invalid FocusDirection".toString());
                }
                fVar = iVarN.f7364k;
                bVar = new b(i9);
            }
            lVar = (l) fVar.invoke(bVar);
        }
        if (v4.d.c(lVar, l.f7366c)) {
            return false;
        }
        if (!v4.d.c(lVar, l.f7365b)) {
            return lVar.a(f.f7344t);
        }
        w1.i iVar2 = this.f7353d;
        if (iVar2 == null) {
            v4.d.q0("layoutDirection");
            throw null;
        }
        d0 d0Var = new d0(9, qVarF);
        if (!b.a(i9, 1) && !b.a(i9, 2)) {
            if (b.a(i9, 3) || b.a(i9, 4) || b.a(i9, 5) || b.a(i9, 6)) {
                boolC = androidx.compose.ui.focus.a.C(qVar3, i9, d0Var);
                if (boolC != null) {
                    zA = boolC.booleanValue();
                }
                return true;
            }
            if (b.a(i9, 7)) {
                int iOrdinal4 = iVar2.ordinal();
                if (iOrdinal4 != 0) {
                    if (iOrdinal4 != 1) {
                        throw new androidx.fragment.app.q();
                    }
                    i10 = 3;
                }
                q qVarF2 = androidx.compose.ui.focus.a.f(qVar3);
                if (qVarF2 != null && (boolC = androidx.compose.ui.focus.a.C(qVarF2, i10, d0Var)) != null) {
                    zA = boolC.booleanValue();
                }
                return true;
            }
            if (!b.a(i9, 8)) {
                throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) b.b(i9))).toString());
            }
            q qVarF3 = androidx.compose.ui.focus.a.f(qVar3);
            if (qVarF3 != null) {
                n0.n nVar = qVarF3.f6639s;
                if (!nVar.B) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                n0.n nVar2 = nVar.f6642v;
                i0 i0VarQ = g1.h.q(qVarF3);
                loop0: while (true) {
                    if (i0VarQ == null) {
                        qVar2 = null;
                        break;
                    }
                    if ((i0VarQ.P.f4611e.f6641u & 1024) != 0) {
                        while (nVar2 != null) {
                            if ((nVar2.f6640t & 1024) != 0 && (nVar2 instanceof q)) {
                                q qVar4 = (q) nVar2;
                                if (qVar4.n().f7354a) {
                                    qVar2 = qVar4;
                                    break loop0;
                                }
                            }
                            nVar2 = nVar2.f6642v;
                        }
                    }
                    i0VarQ = i0VarQ.k();
                    nVar2 = (i0VarQ == null || (x0Var = i0VarQ.P) == null) ? null : x0Var.f4610d;
                }
                qVar = qVar2;
            } else {
                qVar = null;
            }
            if (qVar != null && !v4.d.c(qVar, qVar3)) {
                boolC = (Boolean) d0Var.invoke(qVar);
                zA = boolC.booleanValue();
            }
            return true;
            iOrdinal = qVar3.C.ordinal();
            if (iOrdinal != 0 || iOrdinal == 1 || iOrdinal == 2) {
                if (qVar3.C.a() && (b.a(i9, 1) || b.a(i9, 2))) {
                    a(false, true);
                    if (qVar3.C.a() && b(i9)) {
                        return true;
                    }
                }
                return false;
            }
            if (iOrdinal != 3) {
                throw new androidx.fragment.app.q();
            }
            return false;
        }
        if (b.a(i9, 1)) {
            zA = androidx.compose.ui.focus.a.l(qVar3, d0Var);
        } else {
            if (!b.a(i9, 2)) {
                throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
            }
            zA = androidx.compose.ui.focus.a.a(qVar3, d0Var);
        }
        if (!zA) {
            iOrdinal = qVar3.C.ordinal();
            if (iOrdinal != 0) {
                if (qVar3.C.a()) {
                    a(false, true);
                    if (qVar3.C.a()) {
                    }
                }
            } else if (qVar3.C.a()) {
                a(false, true);
                if (qVar3.C.a()) {
                }
            }
            return false;
        }
        return true;
    }
}
