package c0;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class o extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashSet f2570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f2571d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m1 f2572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f2573f;

    public o(d0 d0Var, int i9, boolean z) {
        this.f2573f = d0Var;
        this.f2568a = i9;
        this.f2569b = z;
        g0.c cVar = g0.c.f4432u;
        this.f2572e = e0.z(j6.d.f(), v2.f2645a);
    }

    @Override // c0.g0
    public final void a(n0 n0Var, j0.b bVar) {
        v4.d.m(n0Var, "composition");
        this.f2573f.f2430b.a(n0Var, bVar);
    }

    @Override // c0.g0
    public final void b() {
        this.f2573f.z--;
    }

    @Override // c0.g0
    public final boolean c() {
        return this.f2569b;
    }

    @Override // c0.g0
    public final e0.e d() {
        return (e0.e) this.f2572e.getValue();
    }

    @Override // c0.g0
    public final int e() {
        return this.f2568a;
    }

    @Override // c0.g0
    public final c7.j f() {
        return this.f2573f.f2430b.f();
    }

    @Override // c0.g0
    public final void g(n0 n0Var) {
        v4.d.m(n0Var, "composition");
        d0 d0Var = this.f2573f;
        d0Var.f2430b.g(d0Var.f2435g);
        d0Var.f2430b.g(n0Var);
    }

    @Override // c0.g0
    public final i1 h() {
        v4.d.m(null, "reference");
        return this.f2573f.f2430b.h();
    }

    @Override // c0.g0
    public final void i(Set set) {
        HashSet hashSet = this.f2570c;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f2570c = hashSet;
        }
        hashSet.add(set);
    }

    @Override // c0.g0
    public final void j(d0 d0Var) {
        this.f2571d.add(d0Var);
    }

    @Override // c0.g0
    public final void k() {
        this.f2573f.z++;
    }

    @Override // c0.g0
    public final void l(m mVar) {
        v4.d.m(mVar, "composer");
        HashSet hashSet = this.f2570c;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Set) it.next()).remove(((d0) mVar).f2431c);
            }
        }
        LinkedHashSet linkedHashSet = this.f2571d;
        j7.v.b(linkedHashSet);
        linkedHashSet.remove(mVar);
    }

    @Override // c0.g0
    public final void m(n0 n0Var) {
        v4.d.m(n0Var, "composition");
        this.f2573f.f2430b.m(n0Var);
    }

    public final void n() {
        LinkedHashSet<d0> linkedHashSet = this.f2571d;
        if (!linkedHashSet.isEmpty()) {
            HashSet hashSet = this.f2570c;
            if (hashSet != null) {
                for (d0 d0Var : linkedHashSet) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(d0Var.f2431c);
                    }
                }
            }
            linkedHashSet.clear();
        }
    }
}
