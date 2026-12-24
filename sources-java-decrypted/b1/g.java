package b1;

import g1.c1;
import g1.n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n1 f2185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0.h f2186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f2187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c1 f2188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f2189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2192i;

    public g(n1 n1Var) {
        v4.d.m(n1Var, "pointerInputNode");
        this.f2185b = n1Var;
        d0.h hVar = new d0.h();
        hVar.f3807s = new p[16];
        hVar.f3809u = 0;
        this.f2186c = hVar;
        this.f2187d = new LinkedHashMap();
        this.f2191h = true;
        this.f2192i = true;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:93:0x0222  */
    @Override // b1.h
    public final boolean a(Map map, e1.l lVar, d dVar, boolean z) {
        LinkedHashMap linkedHashMap;
        d0.h hVar;
        Object obj;
        boolean z8;
        i iVar;
        this = this;
        lVar = lVar;
        v4.d.m(map, "changes");
        v4.d.m(lVar, "parentCoordinates");
        boolean zA = super.a(map, lVar, dVar, z);
        n1 n1Var = this.f2185b;
        if (!g1.h.m(n1Var)) {
            return true;
        }
        this.f2188e = g1.h.p(n1Var, 16);
        Iterator it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedHashMap = this.f2187d;
            int i9 = 0;
            hVar = this.f2186c;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            long j5 = ((p) entry.getKey()).f2213a;
            q qVar = (q) entry.getValue();
            if (hVar.h(new p(j5))) {
                ArrayList arrayList = new ArrayList();
                List list = qVar.f2224k;
                if (list == null) {
                    list = z6.q.f11103s;
                }
                int size = list.size();
                while (i9 < size) {
                    c cVar = (c) list.get(i9);
                    List list2 = list;
                    long j9 = cVar.f2152a;
                    Iterator it2 = it;
                    c1 c1Var = this.f2188e;
                    v4.d.j(c1Var);
                    arrayList.add(new c(j9, c1Var.r0(lVar, cVar.f2153b)));
                    i9++;
                    list = list2;
                    size = size;
                    it = it2;
                    zA = zA;
                }
                boolean z9 = zA;
                Iterator it3 = it;
                p pVar = new p(j5);
                c1 c1Var2 = this.f2188e;
                v4.d.j(c1Var2);
                long jR0 = c1Var2.r0(lVar, qVar.f2219f);
                c1 c1Var3 = this.f2188e;
                v4.d.j(c1Var3);
                long jR1 = c1Var3.r0(lVar, qVar.f2216c);
                long j10 = qVar.f2214a;
                long j11 = qVar.f2215b;
                boolean z10 = qVar.f2217d;
                long j12 = qVar.f2218e;
                boolean z11 = qVar.f2220g;
                int i10 = qVar.f2221h;
                long j13 = qVar.f2222i;
                Float f9 = qVar.f2223j;
                q qVar2 = new q(j10, j11, jR1, z10, f9 != null ? f9.floatValue() : 0.0f, j12, jR0, z11, i10, arrayList, j13);
                qVar2.f2225l = qVar.f2225l;
                linkedHashMap.put(pVar, qVar2);
                it = it3;
                zA = z9;
            }
        }
        boolean z12 = zA;
        if (linkedHashMap.isEmpty()) {
            hVar.g();
            this.f2197a.g();
            return true;
        }
        for (int i11 = hVar.f3809u - 1; -1 < i11; i11--) {
            if (!map.containsKey(new p(((p) hVar.f3807s[i11]).f2213a))) {
                hVar.m(i11);
            }
        }
        List listS0 = z6.o.S0(linkedHashMap.values());
        i iVar2 = new i(listS0, dVar);
        int size2 = listS0.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                obj = null;
                break;
            }
            obj = listS0.get(i12);
            if (dVar.a(((q) obj).f2214a)) {
                break;
            }
            i12++;
        }
        q qVar3 = (q) obj;
        if (qVar3 != null) {
            boolean z13 = qVar3.f2217d;
            if (z) {
                if (!this.f2191h && (z13 || qVar3.f2220g)) {
                    c1 c1Var4 = this.f2188e;
                    v4.d.j(c1Var4);
                    this.f2191h = !s4.h.Q(qVar3, c1Var4.f4110u);
                }
                if (this.f2191h == this.f2190g && (v4.d.E(iVar2.f2200b, 3) || v4.d.E(iVar2.f2200b, 4) || v4.d.E(iVar2.f2200b, 5))) {
                    iVar2.f2200b = this.f2191h ? 4 : 5;
                } else if ((v4.d.E(iVar2.f2200b, 4) && this.f2190g && !this.f2192i) || (v4.d.E(iVar2.f2200b, 5) && this.f2191h && z13)) {
                    iVar2.f2200b = 3;
                }
            } else {
                this.f2191h = false;
            }
            if (this.f2191h == this.f2190g) {
                if (v4.d.E(iVar2.f2200b, 4)) {
                    iVar2.f2200b = 3;
                } else {
                    iVar2.f2200b = 3;
                }
            } else if (v4.d.E(iVar2.f2200b, 4)) {
                iVar2.f2200b = 3;
            } else {
                iVar2.f2200b = 3;
            }
        }
        if (!z12 && v4.d.E(iVar2.f2200b, 3) && (iVar = this.f2189f) != null) {
            List list3 = iVar.f2199a;
            if (list3.size() != listS0.size()) {
                z8 = true;
                break;
            }
            int size3 = listS0.size();
            int i13 = 0;
            while (true) {
                if (i13 >= size3) {
                    z8 = false;
                    break;
                }
                if (!r0.c.a(((q) list3.get(i13)).f2216c, ((q) listS0.get(i13)).f2216c)) {
                    z8 = true;
                    break;
                }
                i13++;
            }
        } else {
            z8 = true;
            break;
        }
        this.f2189f = iVar2;
        return z8;
    }

    @Override // b1.h
    public final void b(d dVar) {
        super.b(dVar);
        i iVar = this.f2189f;
        if (iVar == null) {
            return;
        }
        this.f2190g = this.f2191h;
        List list = iVar.f2199a;
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            q qVar = (q) list.get(i9);
            if (!qVar.f2217d) {
                long j5 = qVar.f2214a;
                if (!dVar.a(j5) || !this.f2191h) {
                    this.f2186c.l(new p(j5));
                }
            }
        }
        this.f2191h = false;
        this.f2192i = v4.d.E(iVar.f2200b, 5);
    }

    @Override // b1.h
    public final void c() {
        d0.h hVar = this.f2197a;
        int i9 = hVar.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVar.f3807s;
            int i10 = 0;
            do {
                ((g) objArr[i10]).c();
                i10++;
            } while (i10 < i9);
        }
        n0.m mVar = ((g1.e) this.f2185b).C;
        v4.d.k(mVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        d0 d0Var = (d0) ((v) mVar);
        i iVar = d0Var.f2169y;
        if (iVar == null) {
            return;
        }
        List list = iVar.f2199a;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!(!((q) list.get(i11)).f2217d)) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    q qVar = (q) list.get(i12);
                    long j5 = qVar.f2214a;
                    long j9 = qVar.f2216c;
                    long j10 = qVar.f2215b;
                    Float f9 = qVar.f2223j;
                    float fFloatValue = f9 != null ? f9.floatValue() : 0.0f;
                    long j11 = qVar.f2216c;
                    long j12 = qVar.f2215b;
                    boolean z = qVar.f2217d;
                    arrayList.add(new q(j5, j10, j9, false, fFloatValue, j12, j11, z, z, 1, r0.c.f7783b));
                }
                i iVar2 = new i(arrayList, null);
                d0Var.f2166v = iVar2;
                d0Var.w(iVar2, j.f2201s);
                d0Var.w(iVar2, j.f2202t);
                d0Var.w(iVar2, j.f2203u);
                d0Var.f2169y = null;
                return;
            }
        }
    }

    @Override // b1.h
    public final boolean d(d dVar) {
        d0.h hVar;
        int i9;
        LinkedHashMap linkedHashMap = this.f2187d;
        boolean z = false;
        int i10 = 0;
        z = false;
        if (!linkedHashMap.isEmpty()) {
            n1 n1Var = this.f2185b;
            if (g1.h.m(n1Var)) {
                i iVar = this.f2189f;
                v4.d.j(iVar);
                c1 c1Var = this.f2188e;
                v4.d.j(c1Var);
                ((g1.e) n1Var).p(iVar, j.f2203u, c1Var.f4110u);
                if (g1.h.m(n1Var) && (i9 = (hVar = this.f2197a).f3809u) > 0) {
                    Object[] objArr = hVar.f3807s;
                    do {
                        ((g) objArr[i10]).d(dVar);
                        i10++;
                    } while (i10 < i9);
                }
                z = true;
            }
        }
        b(dVar);
        linkedHashMap.clear();
        this.f2188e = null;
        return z;
    }

    @Override // b1.h
    public final boolean e(Map map, e1.l lVar, d dVar, boolean z) {
        d0.h hVar;
        int i9;
        v4.d.m(map, "changes");
        v4.d.m(lVar, "parentCoordinates");
        LinkedHashMap linkedHashMap = this.f2187d;
        int i10 = 0;
        if (linkedHashMap.isEmpty()) {
            return false;
        }
        n1 n1Var = this.f2185b;
        if (!g1.h.m(n1Var)) {
            return false;
        }
        i iVar = this.f2189f;
        v4.d.j(iVar);
        c1 c1Var = this.f2188e;
        v4.d.j(c1Var);
        long j5 = c1Var.f4110u;
        g1.e eVar = (g1.e) n1Var;
        eVar.p(iVar, j.f2201s, j5);
        if (g1.h.m(n1Var) && (i9 = (hVar = this.f2197a).f3809u) > 0) {
            Object[] objArr = hVar.f3807s;
            do {
                g gVar = (g) objArr[i10];
                c1 c1Var2 = this.f2188e;
                v4.d.j(c1Var2);
                gVar.e(linkedHashMap, c1Var2, dVar, z);
                i10++;
            } while (i10 < i9);
        }
        if (g1.h.m(n1Var)) {
            eVar.p(iVar, j.f2202t, j5);
        }
        return true;
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.f2185b + ", children=" + this.f2197a + ", pointerIds=" + this.f2186c + ')';
    }
}
