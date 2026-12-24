package l0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class c extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i7.c f6155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i7.c f6156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Set f6157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f6158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f6159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6160j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6161k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i9, m mVar, i7.c cVar, i7.c cVar2) {
        super(i9, mVar);
        v4.d.m(mVar, "invalid");
        this.f6155e = cVar;
        this.f6156f = cVar2;
        this.f6158h = m.f6202w;
        this.f6159i = new int[0];
        this.f6160j = 1;
    }

    @Override // l0.i
    public final void b() {
        o.f6212c = o.f6212c.d(d()).b(this.f6158h);
    }

    @Override // l0.i
    public void c() {
        if (this.f6186c) {
            return;
        }
        this.f6186c = true;
        synchronized (o.f6211b) {
            int i9 = this.f6187d;
            if (i9 >= 0) {
                o.s(i9);
                this.f6187d = -1;
            }
        }
        k(this);
    }

    @Override // l0.i
    public final i7.c f() {
        return this.f6155e;
    }

    @Override // l0.i
    public boolean g() {
        return false;
    }

    @Override // l0.i
    public final i7.c h() {
        return this.f6156f;
    }

    @Override // l0.i
    public void j(i iVar) {
        v4.d.m(iVar, "snapshot");
        this.f6160j++;
    }

    @Override // l0.i
    public void k(i iVar) {
        v4.d.m(iVar, "snapshot");
        int i9 = this.f6160j;
        if (i9 <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i10 = i9 - 1;
        this.f6160j = i10;
        if (i10 != 0 || this.f6161k) {
            return;
        }
        Set setU = u();
        if (setU != null) {
            if (!(!this.f6161k)) {
                throw new IllegalStateException("Unsupported operation on a snapshot that has been applied".toString());
            }
            y(null);
            int iD = d();
            Iterator it = setU.iterator();
            while (it.hasNext()) {
                for (f0 f0VarB = ((e0) it.next()).b(); f0VarB != null; f0VarB = f0VarB.f6173b) {
                    int i11 = f0VarB.f6172a;
                    if (i11 == iD || z6.o.C0(this.f6158h, Integer.valueOf(i11))) {
                        f0VarB.f6172a = 0;
                    }
                }
            }
        }
        a();
    }

    @Override // l0.i
    public void l() {
        if (this.f6161k || this.f6186c) {
            return;
        }
        s();
    }

    @Override // l0.i
    public void m(e0 e0Var) {
        v4.d.m(e0Var, "state");
        Set setU = u();
        HashSet hashSet = setU;
        if (setU == null) {
            HashSet hashSet2 = new HashSet();
            y(hashSet2);
            hashSet = hashSet2;
        }
        hashSet.add(e0Var);
    }

    @Override // l0.i
    public final void n() {
        int length = this.f6159i.length;
        for (int i9 = 0; i9 < length; i9++) {
            o.s(this.f6159i[i9]);
        }
        int i10 = this.f6187d;
        if (i10 >= 0) {
            o.s(i10);
            this.f6187d = -1;
        }
    }

    @Override // l0.i
    public i r(i7.c cVar) {
        e eVar;
        if (!(!this.f6186c)) {
            throw new IllegalArgumentException("Cannot use a disposed snapshot".toString());
        }
        if (this.f6161k && this.f6187d < 0) {
            throw new IllegalStateException("Unsupported operation on a disposed or applied snapshot".toString());
        }
        int iD = d();
        w(d());
        Object obj = o.f6211b;
        synchronized (obj) {
            int i9 = o.f6213d;
            o.f6213d = i9 + 1;
            o.f6212c = o.f6212c.h(i9);
            eVar = new e(i9, o.e(iD + 1, i9, e()), cVar, this);
        }
        if (!this.f6161k && !this.f6186c) {
            int iD2 = d();
            synchronized (obj) {
                int i10 = o.f6213d;
                o.f6213d = i10 + 1;
                p(i10);
                o.f6212c = o.f6212c.h(d());
            }
            q(o.e(iD2 + 1, d(), e()));
        }
        return eVar;
    }

    public final void s() {
        w(d());
        if (this.f6161k || this.f6186c) {
            return;
        }
        int iD = d();
        synchronized (o.f6211b) {
            int i9 = o.f6213d;
            o.f6213d = i9 + 1;
            p(i9);
            o.f6212c = o.f6212c.h(d());
        }
        q(o.e(iD + 1, d(), e()));
    }

    public q4.a t() {
        HashMap mapC;
        y6.e eVar;
        Set setU = u();
        if (setU != null) {
            AtomicReference atomicReference = o.f6217h;
            Object obj = atomicReference.get();
            v4.d.l(obj, "currentGlobalSnapshot.get()");
            mapC = o.c((c) obj, this, o.f6212c.d(((b) atomicReference.get()).f6185b));
        } else {
            mapC = null;
        }
        synchronized (o.f6211b) {
            try {
                o.d(this);
                if (setU == null || setU.size() == 0) {
                    b();
                    b bVar = (b) o.f6217h.get();
                    v4.d.l(bVar, "previousGlobalSnapshot");
                    o.t(bVar, n.f6208u);
                    Set set = bVar.f6157g;
                    eVar = (set == null || !(set.isEmpty() ^ true)) ? new y6.e(z6.q.f11103s, null) : new y6.e(z6.o.T0(o.f6215f), set);
                } else {
                    b bVar2 = (b) o.f6217h.get();
                    q4.a aVarV = v(o.f6213d, mapC, o.f6212c.d(bVar2.f6185b));
                    if (!v4.d.c(aVarV, k.f6195n)) {
                        return aVarV;
                    }
                    b();
                    o.t(bVar2, n.f6208u);
                    Set set2 = bVar2.f6157g;
                    y(null);
                    bVar2.f6157g = null;
                    eVar = new y6.e(z6.o.T0(o.f6215f), set2);
                }
                List list = (List) eVar.f10885s;
                Set set3 = (Set) eVar.f10886t;
                this.f6161k = true;
                if (set3 != null && !set3.isEmpty()) {
                    int size = list.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        ((i7.e) list.get(i9)).invoke(set3, this);
                    }
                }
                if (setU != null && !setU.isEmpty()) {
                    int size2 = list.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        ((i7.e) list.get(i10)).invoke(setU, this);
                    }
                }
                synchronized (o.f6211b) {
                    try {
                        n();
                        if (set3 != null) {
                            Iterator it = set3.iterator();
                            while (it.hasNext()) {
                                o.o((e0) it.next());
                            }
                        }
                        if (setU != null) {
                            Iterator it2 = setU.iterator();
                            while (it2.hasNext()) {
                                o.o((e0) it2.next());
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return k.f6195n;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Set u() {
        return this.f6157g;
    }

    public final q4.a v(int i9, HashMap map, m mVar) {
        f0 f0VarQ;
        f0 f0VarF;
        v4.d.m(mVar, "invalidSnapshots");
        m mVarG = e().h(d()).g(this.f6158h);
        Set<e0> setU = u();
        v4.d.j(setU);
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (e0 e0Var : setU) {
            f0 f0VarB = e0Var.b();
            f0 f0VarQ2 = o.q(f0VarB, i9, mVar);
            if (f0VarQ2 != null && (f0VarQ = o.q(f0VarB, d(), mVarG)) != null && !v4.d.c(f0VarQ2, f0VarQ)) {
                f0 f0VarQ3 = o.q(f0VarB, d(), e());
                if (f0VarQ3 == null) {
                    o.p();
                    throw null;
                }
                if (map == null || (f0VarF = (f0) map.get(f0VarQ2)) == null) {
                    f0VarF = e0Var.f(f0VarQ, f0VarQ2, f0VarQ3);
                }
                if (f0VarF == null) {
                    return new j();
                }
                if (!v4.d.c(f0VarF, f0VarQ3)) {
                    if (v4.d.c(f0VarF, f0VarQ2)) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(new y6.e(e0Var, f0VarQ2.b()));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(e0Var);
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(!v4.d.c(f0VarF, f0VarQ) ? new y6.e(e0Var, f0VarF) : new y6.e(e0Var, f0VarQ.b()));
                    }
                }
            }
        }
        if (arrayList != null) {
            s();
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                y6.e eVar = (y6.e) arrayList.get(i10);
                e0 e0Var2 = (e0) eVar.f10885s;
                f0 f0Var = (f0) eVar.f10886t;
                f0Var.f6172a = d();
                synchronized (o.f6211b) {
                    f0Var.f6173b = e0Var2.b();
                    e0Var2.d(f0Var);
                }
            }
        }
        if (arrayList2 != null) {
            setU.removeAll(arrayList2);
        }
        return k.f6195n;
    }

    public final void w(int i9) {
        synchronized (o.f6211b) {
            this.f6158h = this.f6158h.h(i9);
        }
    }

    public final void x(m mVar) {
        v4.d.m(mVar, "snapshots");
        synchronized (o.f6211b) {
            this.f6158h = this.f6158h.g(mVar);
        }
    }

    public void y(HashSet hashSet) {
        this.f6157g = hashSet;
    }

    public c z(i7.c cVar, i7.c cVar2) {
        d dVar;
        if (!(!this.f6186c)) {
            throw new IllegalArgumentException("Cannot use a disposed snapshot".toString());
        }
        if (this.f6161k && this.f6187d < 0) {
            throw new IllegalStateException("Unsupported operation on a disposed or applied snapshot".toString());
        }
        w(d());
        Object obj = o.f6211b;
        synchronized (obj) {
            int i9 = o.f6213d;
            o.f6213d = i9 + 1;
            o.f6212c = o.f6212c.h(i9);
            m mVarE = e();
            q(mVarE.h(i9));
            dVar = new d(i9, o.e(d() + 1, i9, mVarE), o.j(cVar, this.f6155e, true), o.b(cVar2, this.f6156f), this);
        }
        if (!this.f6161k && !this.f6186c) {
            int iD = d();
            synchronized (obj) {
                int i10 = o.f6213d;
                o.f6213d = i10 + 1;
                p(i10);
                o.f6212c = o.f6212c.h(d());
            }
            q(o.e(iD + 1, d(), e()));
        }
        return dVar;
    }
}
