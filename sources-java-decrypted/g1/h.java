package g1;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f4503a = new f();

    public static final long a(float f9, boolean z) {
        return ((z ? 1L : 0L) & 4294967295L) | (((long) Float.floatToIntBits(f9)) << 32);
    }

    public static final void b(d0.h hVar, n0.n nVar) {
        d0.h hVarM = q(nVar).m();
        int i9 = hVarM.f3809u;
        if (i9 > 0) {
            int i10 = i9 - 1;
            Object[] objArr = hVarM.f3807s;
            do {
                hVar.b(((i0) objArr[i10]).P.f4611e);
                i10--;
            } while (i10 >= 0);
        }
    }

    public static final int c(q0 q0Var, e1.a aVar) {
        long j5;
        q0 q0VarQ = q0Var.Q();
        if (q0VarQ == null) {
            throw new IllegalStateException(("Child of " + q0Var + " cannot be null when calculating alignment line").toString());
        }
        if (q0Var.U().c().containsKey(aVar)) {
            Integer num = (Integer) q0Var.U().c().get(aVar);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iP = q0VarQ.P(aVar);
        if (iP == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        q0VarQ.f4579w = true;
        q0Var.f4580x = true;
        q0Var.Y();
        q0VarQ.f4579w = false;
        q0Var.f4580x = false;
        if (aVar instanceof e1.k) {
            long jW = q0VarQ.W();
            int i9 = w1.g.f9610c;
            j5 = jW & 4294967295L;
        } else {
            long jW2 = q0VarQ.W();
            int i10 = w1.g.f9610c;
            j5 = jW2 >> 32;
        }
        return iP + ((int) j5);
    }

    public static final n0.n d(n nVar, int i9) {
        n0.n nVar2 = ((n0.n) nVar).f6639s.f6643w;
        if (nVar2 == null || (nVar2.f6641u & i9) == 0) {
            return null;
        }
        while (nVar2 != null) {
            int i10 = nVar2.f6640t;
            if ((i10 & 2) != 0) {
                return null;
            }
            if ((i10 & i9) != 0) {
                return nVar2;
            }
            nVar2 = nVar2.f6643w;
        }
        return null;
    }

    public static final void e(i0 i0Var, d0.h hVar, g gVar) {
        d0.h hVarM = i0Var.m();
        int i9 = hVarM.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVarM.f3807s;
            int i10 = 0;
            do {
                i0 i0Var2 = (i0) objArr[i10];
                int i11 = hVar.f3809u;
                Object objInvoke = gVar.invoke(i0Var2);
                if (i11 <= i10) {
                    hVar.b(objInvoke);
                } else {
                    Object[] objArr2 = hVar.f3807s;
                    Object obj = objArr2[i10];
                    objArr2[i10] = objInvoke;
                }
                i10++;
            } while (i10 < i9);
        }
        hVar.n(i0Var.i().size(), hVar.f3809u);
    }

    public static final ArrayList f(n nVar, int i9) {
        x0 x0Var;
        n0.n nVar2 = ((n0.n) nVar).f6639s;
        if (!nVar2.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n0.n nVar3 = nVar2.f6642v;
        i0 i0VarQ = q(nVar);
        ArrayList arrayList = null;
        while (i0VarQ != null) {
            if ((i0VarQ.P.f4611e.f6641u & i9) != 0) {
                while (nVar3 != null) {
                    if ((nVar3.f6640t & i9) != 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(nVar3);
                    }
                    nVar3 = nVar3.f6642v;
                }
            }
            i0VarQ = i0VarQ.k();
            nVar3 = (i0VarQ == null || (x0Var = i0VarQ.P) == null) ? null : x0Var.f4610d;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x00fa -> B:53:0x00e0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final void g(n0.n r8, int r9) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.h.g(n0.n, int):void");
    }

    public static final int h(n0.m mVar) {
        v4.d.m(mVar, "element");
        int i9 = mVar instanceof e1.m ? 3 : 1;
        if (mVar instanceof p0.e) {
            i9 |= 4;
        }
        if (mVar instanceof i1.g) {
            i9 |= 8;
        }
        if (mVar instanceof b1.v) {
            i9 |= 16;
        }
        if ((mVar instanceof f1.d) || (mVar instanceof f1.g)) {
            i9 |= 32;
        }
        if (mVar instanceof e1.z) {
            i9 |= 256;
        }
        if (mVar instanceof e1.e0) {
            i9 |= 64;
        }
        return ((mVar instanceof e1.b0) || (mVar instanceof e1.c0)) ? i9 | 128 : i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final i1.f i(q1 q1Var) {
        v4.d.m(q1Var, "<this>");
        n0.n nVar = ((n0.n) q1Var).f6639s.f6643w;
        if (nVar == null || (nVar.f6641u & 8) == 0) {
            nVar = null;
            break;
        }
        while (true) {
            if (nVar == null) {
                nVar = null;
                break;
            }
            if ((nVar.f6640t & 8) != 0) {
                break;
            }
            nVar = nVar.f6643w;
        }
        q1 q1Var2 = (q1) (nVar instanceof q1 ? nVar : null);
        if (q1Var2 == null || q1Var.h().f5174u) {
            return q1Var.h();
        }
        i1.f fVarH = q1Var.h();
        fVarH.getClass();
        i1.f fVar = new i1.f();
        fVar.f5173t = fVarH.f5173t;
        fVar.f5174u = fVarH.f5174u;
        LinkedHashMap linkedHashMap = fVar.f5172s;
        linkedHashMap.putAll(fVarH.f5172s);
        i1.f fVarI = i(q1Var2);
        v4.d.m(fVarI, "peer");
        if (fVarI.f5173t) {
            fVar.f5173t = true;
        }
        if (fVarI.f5174u) {
            fVar.f5174u = true;
        }
        for (Map.Entry entry : fVarI.f5172s.entrySet()) {
            i1.q qVar = (i1.q) entry.getKey();
            Object value = entry.getValue();
            if (!linkedHashMap.containsKey(qVar)) {
                linkedHashMap.put(qVar, value);
            } else if (value instanceof i1.a) {
                Object obj = linkedHashMap.get(qVar);
                v4.d.k(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                i1.a aVar = (i1.a) obj;
                String str = aVar.f5143a;
                if (str == null) {
                    str = ((i1.a) value).f5143a;
                }
                y6.a aVar2 = aVar.f5144b;
                if (aVar2 == null) {
                    aVar2 = ((i1.a) value).f5144b;
                }
                linkedHashMap.put(qVar, new i1.a(str, aVar2));
            }
        }
        return fVar;
    }

    public static final int j(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    public static final boolean k(int i9) {
        return (i9 & 128) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(o oVar) {
        v4.d.m(oVar, "<this>");
        if (((n0.n) oVar).f6639s.B) {
            p(oVar, 1).p0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean m(n1 n1Var) {
        v4.d.m(n1Var, "<this>");
        return ((n0.n) n1Var).f6639s.B;
    }

    public static final n0.n n(n nVar, int i9) {
        x0 x0Var;
        v4.d.m(nVar, "<this>");
        n0.n nVar2 = ((n0.n) nVar).f6639s;
        if (!nVar2.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n0.n nVar3 = nVar2.f6642v;
        i0 i0VarQ = q(nVar);
        while (i0VarQ != null) {
            if ((i0VarQ.P.f4611e.f6641u & i9) != 0) {
                while (nVar3 != null) {
                    if ((nVar3.f6640t & i9) != 0) {
                        return nVar3;
                    }
                    nVar3 = nVar3.f6642v;
                }
            }
            i0VarQ = i0VarQ.k();
            nVar3 = (i0VarQ == null || (x0Var = i0VarQ.P) == null) ? null : x0Var.f4610d;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o(n0.n nVar, i7.a aVar) {
        v4.d.m(nVar, "<this>");
        v0 v0Var = nVar.f6644x;
        if (v0Var == null) {
            v0Var = new v0((d1) nVar);
            nVar.f6644x = v0Var;
        }
        r(nVar).getSnapshotObserver().a(v0Var, g.D, aVar);
    }

    public static final c1 p(n nVar, int i9) {
        v4.d.m(nVar, "$this$requireCoordinator");
        c1 c1Var = ((n0.n) nVar).f6639s.f6645y;
        v4.d.j(c1Var);
        if (c1Var.l0() != nVar || !k(i9)) {
            return c1Var;
        }
        c1 c1Var2 = c1Var.z;
        v4.d.j(c1Var2);
        return c1Var2;
    }

    public static final i0 q(n nVar) {
        v4.d.m(nVar, "<this>");
        c1 c1Var = ((n0.n) nVar).f6639s.f6645y;
        if (c1Var != null) {
            return c1Var.f4491y;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final j1 r(n nVar) {
        v4.d.m(nVar, "<this>");
        j1 j1Var = q(nVar).z;
        if (j1Var != null) {
            return j1Var;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final j1 s(i0 i0Var) {
        v4.d.m(i0Var, "<this>");
        j1 j1Var = i0Var.z;
        if (j1Var != null) {
            return j1Var;
        }
        throw new IllegalStateException("LayoutNode should be attached to an owner".toString());
    }
}
