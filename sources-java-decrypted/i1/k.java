package i1;

import g1.c1;
import g1.i0;
import g1.q1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p.d0;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q1 f5180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0 f5182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f5184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f5185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5186g;

    public /* synthetic */ k(q1 q1Var, boolean z) {
        this(q1Var, z, g1.h.q(q1Var));
    }

    public final k a(c cVar, i7.c cVar2) {
        k kVar = new k(new i(cVar2), false, new i0(this.f5186g + (cVar != null ? 1000000000 : 2000000000), true));
        kVar.f5183d = true;
        kVar.f5184e = this;
        return kVar;
    }

    public final c1 b() {
        if (this.f5183d) {
            k kVarH = h();
            if (kVarH != null) {
                return kVarH.b();
            }
            return null;
        }
        q1 q1VarI = this.f5185f.f5173t ? s4.h.I(this.f5182c) : null;
        if (q1VarI == null) {
            q1VarI = this.f5180a;
        }
        return g1.h.p(q1VarI, 8);
    }

    public final void c(List list) {
        List listL = l(false);
        int size = listL.size();
        for (int i9 = 0; i9 < size; i9++) {
            k kVar = (k) listL.get(i9);
            if (kVar.j()) {
                list.add(kVar);
            } else if (!kVar.f5185f.f5174u) {
                kVar.c(list);
            }
        }
    }

    public final r0.d d() {
        c1 c1VarB = b();
        if (c1VarB != null) {
            if (!c1VarB.m()) {
                c1VarB = null;
            }
            if (c1VarB != null) {
                return ((c1) androidx.compose.ui.layout.a.e(c1VarB)).w(c1VarB, true);
            }
        }
        return r0.d.f7788e;
    }

    public final r0.d e() {
        c1 c1VarB = b();
        r0.d dVar = r0.d.f7788e;
        if (c1VarB == null) {
            return dVar;
        }
        if (!c1VarB.m()) {
            c1VarB = null;
        }
        if (c1VarB == null) {
            return dVar;
        }
        e1.l lVarE = androidx.compose.ui.layout.a.e(c1VarB);
        r0.d dVarW = ((c1) androidx.compose.ui.layout.a.e(c1VarB)).w(c1VarB, true);
        c1 c1Var = (c1) lVarE;
        long j5 = c1Var.f4110u;
        float f9 = (int) (j5 >> 32);
        float f10 = (int) (j5 & 4294967295L);
        float fT = v4.d.t(dVarW.f7789a, 0.0f, f9);
        float fT2 = v4.d.t(dVarW.f7790b, 0.0f, f10);
        float fT3 = v4.d.t(dVarW.f7791c, 0.0f, f9);
        float fT4 = v4.d.t(dVarW.f7792d, 0.0f, f10);
        if (fT == fT3 || fT2 == fT4) {
            return dVar;
        }
        long jS0 = c1Var.s0(z.f(fT, fT2));
        long jS1 = c1Var.s0(z.f(fT3, fT2));
        long jS2 = c1Var.s0(z.f(fT3, fT4));
        long jS3 = c1Var.s0(z.f(fT, fT4));
        float fC = r0.c.c(jS0);
        float[] fArr = {r0.c.c(jS1), r0.c.c(jS3), r0.c.c(jS2)};
        for (int i9 = 0; i9 < 3; i9++) {
            fC = Math.min(fC, fArr[i9]);
        }
        float fD = r0.c.d(jS0);
        float[] fArr2 = {r0.c.d(jS1), r0.c.d(jS3), r0.c.d(jS2)};
        for (int i10 = 0; i10 < 3; i10++) {
            fD = Math.min(fD, fArr2[i10]);
        }
        float fC2 = r0.c.c(jS0);
        float[] fArr3 = {r0.c.c(jS1), r0.c.c(jS3), r0.c.c(jS2)};
        for (int i11 = 0; i11 < 3; i11++) {
            fC2 = Math.max(fC2, fArr3[i11]);
        }
        float fD2 = r0.c.d(jS0);
        float[] fArr4 = {r0.c.d(jS1), r0.c.d(jS3), r0.c.d(jS2)};
        for (int i12 = 0; i12 < 3; i12++) {
            fD2 = Math.max(fD2, fArr4[i12]);
        }
        return new r0.d(fC, fD, fC2, fD2);
    }

    public final List f(boolean z, boolean z8) {
        if (!z && this.f5185f.f5174u) {
            return z6.q.f11103s;
        }
        if (!j()) {
            return l(z8);
        }
        ArrayList arrayList = new ArrayList();
        c(arrayList);
        return arrayList;
    }

    public final f g() {
        boolean zJ = j();
        f fVar = this.f5185f;
        if (!zJ) {
            return fVar;
        }
        fVar.getClass();
        f fVar2 = new f();
        fVar2.f5173t = fVar.f5173t;
        fVar2.f5174u = fVar.f5174u;
        fVar2.f5172s.putAll(fVar.f5172s);
        k(fVar2);
        return fVar2;
    }

    public final k h() {
        k kVar = this.f5184e;
        if (kVar != null) {
            return kVar;
        }
        boolean z = this.f5181b;
        i0 i0Var = this.f5182c;
        i0 i0VarZ = z ? s4.h.z(i0Var, j.f5177t) : null;
        if (i0VarZ == null) {
            i0VarZ = s4.h.z(i0Var, j.f5178u);
        }
        q1 q1VarJ = i0VarZ != null ? s4.h.J(i0VarZ) : null;
        if (q1VarJ == null) {
            return null;
        }
        return new k(q1VarJ, z, g1.h.q(q1VarJ));
    }

    public final r0.d i() {
        q1 q1VarI;
        boolean z = this.f5185f.f5173t;
        q1 q1Var = this.f5180a;
        if (z && (q1VarI = s4.h.I(this.f5182c)) != null) {
            q1Var = q1VarI;
        }
        v4.d.m(q1Var, "<this>");
        boolean z8 = ((n0.n) q1Var).f6639s.B;
        r0.d dVar = r0.d.f7788e;
        if (!z8) {
            return dVar;
        }
        if (a6.b.w(q1Var.h(), e.f5154b) == null) {
            c1 c1VarP = g1.h.p(q1Var, 8);
            return ((c1) androidx.compose.ui.layout.a.e(c1VarP)).w(c1VarP, true);
        }
        c1 c1VarP2 = g1.h.p(q1Var, 8);
        if (!c1VarP2.m()) {
            return dVar;
        }
        e1.l lVarE = androidx.compose.ui.layout.a.e(c1VarP2);
        r0.b bVar = c1VarP2.M;
        if (bVar == null) {
            bVar = new r0.b();
            bVar.f7779a = 0.0f;
            bVar.f7780b = 0.0f;
            bVar.f7781c = 0.0f;
            bVar.f7782d = 0.0f;
            c1VarP2.M = bVar;
        }
        long jB0 = c1VarP2.b0(c1VarP2.j0());
        bVar.f7779a = -r0.f.d(jB0);
        bVar.f7780b = -r0.f.b(jB0);
        bVar.f7781c = r0.f.d(jB0) + c1VarP2.J();
        bVar.f7782d = r0.f.b(jB0) + c1VarP2.I();
        while (c1VarP2 != lVarE) {
            c1VarP2.y0(bVar, false, true);
            if (bVar.b()) {
                return dVar;
            }
            c1VarP2 = c1VarP2.A;
            v4.d.j(c1VarP2);
        }
        return new r0.d(bVar.f7779a, bVar.f7780b, bVar.f7781c, bVar.f7782d);
    }

    public final boolean j() {
        return this.f5181b && this.f5185f.f5173t;
    }

    public final void k(f fVar) {
        if (this.f5185f.f5174u) {
            return;
        }
        List listL = l(false);
        int size = listL.size();
        for (int i9 = 0; i9 < size; i9++) {
            k kVar = (k) listL.get(i9);
            if (!kVar.j()) {
                f fVar2 = kVar.f5185f;
                v4.d.m(fVar2, "child");
                for (Map.Entry entry : fVar2.f5172s.entrySet()) {
                    q qVar = (q) entry.getKey();
                    Object value = entry.getValue();
                    LinkedHashMap linkedHashMap = fVar.f5172s;
                    Object obj = linkedHashMap.get(qVar);
                    v4.d.k(qVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                    Object objInvoke = qVar.f5222b.invoke(obj, value);
                    if (objInvoke != null) {
                        linkedHashMap.put(qVar, objInvoke);
                    }
                }
                kVar.k(fVar);
            }
        }
    }

    public final List l(boolean z) {
        if (this.f5183d) {
            return z6.q.f11103s;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        s4.h.A(this.f5182c, arrayList2);
        int size = arrayList2.size();
        for (int i9 = 0; i9 < size; i9++) {
            arrayList.add(new k((q1) arrayList2.get(i9), this.f5181b));
        }
        if (z) {
            q qVar = n.f5210p;
            f fVar = this.f5185f;
            c cVar = (c) a6.b.w(fVar, qVar);
            int i10 = 1;
            if (cVar != null && fVar.f5173t && (!arrayList.isEmpty())) {
                arrayList.add(a(cVar, new d0(20, cVar)));
            }
            q qVar2 = n.f5195a;
            if (fVar.b(qVar2) && (!arrayList.isEmpty()) && fVar.f5173t) {
                List list = (List) a6.b.w(fVar, qVar2);
                String str = list != null ? (String) z6.o.F0(list) : null;
                if (str != null) {
                    arrayList.add(0, a(null, new androidx.compose.material3.m(i10, str)));
                }
            }
        }
        return arrayList;
    }

    public k(q1 q1Var, boolean z, i0 i0Var) {
        v4.d.m(q1Var, "outerSemanticsNode");
        v4.d.m(i0Var, "layoutNode");
        this.f5180a = q1Var;
        this.f5181b = z;
        this.f5182c = i0Var;
        this.f5185f = g1.h.i(q1Var);
        this.f5186g = i0Var.f4515t;
    }
}
