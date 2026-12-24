package l0;

import c0.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g4.b f6210a = new g4.b(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f6211b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static m f6212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f6213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r2.f f6214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ArrayList f6215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayList f6216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReference f6217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f6218i;

    static {
        m mVar = m.f6202w;
        f6212c = mVar;
        f6213d = 1;
        f6214e = new r2.f();
        f6215f = new ArrayList();
        f6216g = new ArrayList();
        int i9 = f6213d;
        f6213d = i9 + 1;
        b bVar = new b(i9, mVar);
        f6212c = f6212c.h(bVar.f6185b);
        AtomicReference atomicReference = new AtomicReference(bVar);
        f6217h = atomicReference;
        Object obj = atomicReference.get();
        v4.d.l(obj, "currentGlobalSnapshot.get()");
        f6218i = (i) obj;
    }

    public static final void a() {
        f(n.f6207t);
    }

    public static final i7.c b(i7.c cVar, i7.c cVar2) {
        if (cVar == null || cVar2 == null || v4.d.c(cVar, cVar2)) {
            return cVar == null ? cVar2 : cVar;
        }
        return new a(cVar, cVar2, 3);
    }

    public static final HashMap c(c cVar, c cVar2, m mVar) {
        f0 f0VarQ;
        Set<e0> setU = cVar2.u();
        int iD = cVar.d();
        if (setU == null) {
            return null;
        }
        m mVarG = cVar2.e().h(cVar2.d()).g(cVar2.f6158h);
        HashMap map = null;
        for (e0 e0Var : setU) {
            f0 f0VarB = e0Var.b();
            f0 f0VarQ2 = q(f0VarB, iD, mVar);
            if (f0VarQ2 != null && (f0VarQ = q(f0VarB, iD, mVarG)) != null && !v4.d.c(f0VarQ2, f0VarQ)) {
                f0 f0VarQ3 = q(f0VarB, cVar2.d(), cVar2.e());
                if (f0VarQ3 == null) {
                    p();
                    throw null;
                }
                f0 f0VarF = e0Var.f(f0VarQ, f0VarQ2, f0VarQ3);
                if (f0VarF == null) {
                    return null;
                }
                if (map == null) {
                    map = new HashMap();
                }
                map.put(f0VarQ2, f0VarF);
                map = map;
            }
        }
        return map;
    }

    public static final void d(i iVar) {
        if (!f6212c.f(iVar.d())) {
            throw new IllegalStateException("Snapshot is not open".toString());
        }
    }

    public static final m e(int i9, int i10, m mVar) {
        v4.d.m(mVar, "<this>");
        while (i9 < i10) {
            mVar = mVar.h(i9);
            i9++;
        }
        return mVar;
    }

    public static final Object f(i7.c cVar) {
        Object obj;
        Object objT;
        ArrayList arrayListT0;
        i iVar = f6218i;
        v4.d.k(iVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        Object obj2 = f6211b;
        synchronized (obj2) {
            obj = f6217h.get();
            v4.d.l(obj, "currentGlobalSnapshot.get()");
            objT = t((i) obj, cVar);
        }
        Set set = ((b) obj).f6157g;
        if (set != null) {
            synchronized (obj2) {
                arrayListT0 = z6.o.T0(f6215f);
            }
            int size = arrayListT0.size();
            for (int i9 = 0; i9 < size; i9++) {
                ((i7.e) arrayListT0.get(i9)).invoke(set, obj);
            }
        }
        synchronized (f6211b) {
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    o((e0) it.next());
                }
            }
        }
        return objT;
    }

    public static final i g(i iVar, i7.c cVar, boolean z) {
        boolean z8 = iVar instanceof c;
        if (z8 || iVar == null) {
            return new i0(z8 ? (c) iVar : null, cVar, null, false, z);
        }
        return new j0(iVar, cVar, z);
    }

    public static final f0 h(f0 f0Var) {
        f0 f0VarQ;
        v4.d.m(f0Var, "r");
        i iVarI = i();
        f0 f0VarQ2 = q(f0Var, iVarI.d(), iVarI.e());
        if (f0VarQ2 != null) {
            return f0VarQ2;
        }
        synchronized (f6211b) {
            i iVarI2 = i();
            f0VarQ = q(f0Var, iVarI2.d(), iVarI2.e());
        }
        if (f0VarQ != null) {
            return f0VarQ;
        }
        p();
        throw null;
    }

    public static final i i() {
        i iVar = (i) f6210a.s();
        if (iVar != null) {
            return iVar;
        }
        Object obj = f6217h.get();
        v4.d.l(obj, "currentGlobalSnapshot.get()");
        return (i) obj;
    }

    public static final i7.c j(i7.c cVar, i7.c cVar2, boolean z) {
        if (!z) {
            cVar2 = null;
        }
        if (cVar == null || cVar2 == null || v4.d.c(cVar, cVar2)) {
            return cVar == null ? cVar2 : cVar;
        }
        return new a(cVar, cVar2, 2);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e A[EDGE_INSN: B:31:0x005e->B:33:0x0063 BREAK  A[LOOP:0: B:6:0x0021->B:32:0x0060]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        r6 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final f0 k(f0 f0Var, e0 e0Var) {
        boolean z;
        v4.d.m(f0Var, "<this>");
        v4.d.m(e0Var, "state");
        int i9 = f6213d;
        r2.f fVar = f6214e;
        if (fVar.f7841u > 0) {
            i9 = ((int[]) fVar.f7840t)[0];
        }
        int i10 = i9 - 1;
        f0 f0Var2 = null;
        f0 f0Var3 = null;
        for (f0 f0VarB = e0Var.b(); f0VarB != null; f0VarB = f0VarB.f6173b) {
            int i11 = f0VarB.f6172a;
            if (i11 != 0) {
                if (i11 != 0 && i11 <= i10) {
                    if ((r6 = i11 + 0) < 0) {
                        z = false;
                        if (z) {
                            if (f0Var3 == null) {
                                if (f0VarB.f6172a < f0Var3.f6172a) {
                                    f0Var2 = f0Var3;
                                    break;
                                }
                                break;
                            }
                            f0Var3 = f0VarB;
                        } else {
                            continue;
                        }
                    } else {
                        z = false;
                        if (z) {
                            if (f0Var3 == null) {
                                if (f0VarB.f6172a < f0Var3.f6172a) {
                                    f0Var2 = f0Var3;
                                    break;
                                }
                                break;
                            }
                            f0Var3 = f0VarB;
                        } else {
                            continue;
                        }
                    }
                }
            }
            f0Var2 = f0VarB;
            break;
        }
        if (f0Var2 != null) {
            f0Var2.f6172a = Integer.MAX_VALUE;
            return f0Var2;
        }
        f0 f0VarB2 = f0Var.b();
        f0VarB2.f6172a = Integer.MAX_VALUE;
        f0VarB2.f6173b = e0Var.b();
        e0Var.d(f0VarB2);
        return f0VarB2;
    }

    public static final f0 l(f0 f0Var, e0 e0Var, i iVar) {
        f0 f0VarK;
        v4.d.m(f0Var, "<this>");
        v4.d.m(e0Var, "state");
        synchronized (f6211b) {
            f0VarK = k(f0Var, e0Var);
            f0VarK.a(f0Var);
            f0VarK.f6172a = iVar.d();
        }
        return f0VarK;
    }

    public static final void m(i iVar, e0 e0Var) {
        v4.d.m(e0Var, "state");
        i7.c cVarH = iVar.h();
        if (cVarH != null) {
            cVarH.invoke(e0Var);
        }
    }

    public static final f0 n(m2 m2Var, e0 e0Var, i iVar, m2 m2Var2) {
        f0 f0VarK;
        v4.d.m(m2Var, "<this>");
        v4.d.m(e0Var, "state");
        if (iVar.g()) {
            iVar.m(e0Var);
        }
        int iD = iVar.d();
        if (m2Var2.f6172a == iD) {
            return m2Var2;
        }
        synchronized (f6211b) {
            f0VarK = k(m2Var, e0Var);
        }
        f0VarK.f6172a = iD;
        iVar.m(e0Var);
        return f0VarK;
    }

    public static final boolean o(e0 e0Var) {
        f0 f0Var;
        int i9 = f6213d;
        r2.f fVar = f6214e;
        if (fVar.f7841u > 0) {
            i9 = ((int[]) fVar.f7840t)[0];
        }
        int i10 = i9 - 1;
        f0 f0Var2 = null;
        int i11 = 0;
        for (f0 f0VarB = e0Var.b(); f0VarB != null; f0VarB = f0VarB.f6173b) {
            int i12 = f0VarB.f6172a;
            if (i12 != 0) {
                if (i12 > i10) {
                    i11++;
                } else if (f0Var2 == null) {
                    f0Var2 = f0VarB;
                } else {
                    if (i12 < f0Var2.f6172a) {
                        f0Var = f0Var2;
                        f0Var2 = f0VarB;
                    } else {
                        f0Var = f0VarB;
                    }
                    f0Var2.f6172a = 0;
                    f0Var2.a(f0Var);
                    f0Var2 = f0Var;
                }
            }
        }
        return i11 < 1;
    }

    public static final void p() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final f0 q(f0 f0Var, int i9, m mVar) {
        f0 f0Var2 = null;
        while (f0Var != null) {
            int i10 = f0Var.f6172a;
            if (i10 != 0 && i10 <= i9 && !mVar.f(i10) && (f0Var2 == null || f0Var2.f6172a < f0Var.f6172a)) {
                f0Var2 = f0Var;
            }
            f0Var = f0Var.f6173b;
        }
        if (f0Var2 != null) {
            return f0Var2;
        }
        return null;
    }

    public static final f0 r(f0 f0Var, e0 e0Var) {
        f0 f0VarQ;
        v4.d.m(f0Var, "<this>");
        v4.d.m(e0Var, "state");
        i iVarI = i();
        i7.c cVarF = iVarI.f();
        if (cVarF != null) {
            cVarF.invoke(e0Var);
        }
        f0 f0VarQ2 = q(f0Var, iVarI.d(), iVarI.e());
        if (f0VarQ2 != null) {
            return f0VarQ2;
        }
        synchronized (f6211b) {
            i iVarI2 = i();
            f0 f0VarB = e0Var.b();
            v4.d.k(f0VarB, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$7");
            f0VarQ = q(f0VarB, iVarI2.d(), iVarI2.e());
            if (f0VarQ == null) {
                p();
                throw null;
            }
        }
        return f0VarQ;
    }

    public static final void s(int i9) {
        int i10;
        r2.f fVar = f6214e;
        int i11 = ((int[]) fVar.f7844x)[i9];
        fVar.h(i11, fVar.f7841u - 1);
        fVar.f7841u--;
        int[] iArr = (int[]) fVar.f7840t;
        int i12 = iArr[i11];
        int i13 = i11;
        while (i13 > 0) {
            int i14 = ((i13 + 1) >> 1) - 1;
            if (iArr[i14] <= i12) {
                break;
            }
            fVar.h(i14, i13);
            i13 = i14;
        }
        int[] iArr2 = (int[]) fVar.f7840t;
        int i15 = fVar.f7841u >> 1;
        while (i11 < i15) {
            int i16 = (i11 + 1) << 1;
            int i17 = i16 - 1;
            if (i16 < fVar.f7841u && (i10 = iArr2[i16]) < iArr2[i17]) {
                if (i10 >= iArr2[i11]) {
                    break;
                }
                fVar.h(i16, i11);
                i11 = i16;
            } else {
                if (iArr2[i17] >= iArr2[i11]) {
                    break;
                }
                fVar.h(i17, i11);
                i11 = i17;
            }
        }
        ((int[]) fVar.f7844x)[i9] = fVar.f7842v;
        fVar.f7842v = i9;
    }

    public static final Object t(i iVar, i7.c cVar) {
        Object objInvoke = cVar.invoke(f6212c.d(iVar.d()));
        synchronized (f6211b) {
            int i9 = f6213d;
            f6213d = i9 + 1;
            m mVarD = f6212c.d(iVar.d());
            f6212c = mVarD;
            f6217h.set(new b(i9, mVarD));
            iVar.c();
            f6212c = f6212c.h(i9);
        }
        return objInvoke;
    }

    public static final f0 u(f0 f0Var, e0 e0Var, i iVar) {
        v4.d.m(e0Var, "state");
        if (iVar.g()) {
            iVar.m(e0Var);
        }
        f0 f0VarQ = q(f0Var, iVar.d(), iVar.e());
        if (f0VarQ == null) {
            p();
            throw null;
        }
        if (f0VarQ.f6172a == iVar.d()) {
            return f0VarQ;
        }
        f0 f0VarL = l(f0VarQ, e0Var, iVar);
        iVar.m(e0Var);
        return f0VarL;
    }
}
