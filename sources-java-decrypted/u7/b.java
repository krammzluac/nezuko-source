package u7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s7.v1;
import s7.z;
import w4.c6;
import x7.v;
import x7.w;

/* JADX INFO: loaded from: classes.dex */
public final class b implements v1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object f9020s = e.f9045p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public s7.h f9021t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c f9022u;

    public b(c cVar) {
        this.f9022u = cVar;
    }

    @Override // s7.v1
    public final void a(v vVar, int i9) {
        s7.h hVar = this.f9021t;
        if (hVar != null) {
            hVar.a(vVar, i9);
        }
    }

    public final Object b(e7.c cVar) throws Throwable {
        k kVar;
        s7.h hVar;
        Boolean bool;
        k kVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.z;
        c cVar2 = this.f9022u;
        k kVar3 = (k) atomicReferenceFieldUpdater.get(cVar2);
        while (true) {
            cVar2.getClass();
            if (cVar2.v(true, c.f9023u.get(cVar2))) {
                this.f9020s = e.f9041l;
                Throwable thQ = cVar2.q();
                if (thQ == null) {
                    return Boolean.FALSE;
                }
                int i9 = w.f10678a;
                throw thQ;
            }
            long andIncrement = c.f9024v.getAndIncrement(cVar2);
            long j5 = e.f9031b;
            long j9 = andIncrement / j5;
            int i10 = (int) (andIncrement % j5);
            if (kVar3.f10677u != j9) {
                k kVarP = cVar2.p(j9, kVar3);
                if (kVarP == null) {
                    continue;
                } else {
                    kVar = kVarP;
                }
            } else {
                kVar = kVar3;
            }
            Object objD = cVar2.D(kVar, i10, andIncrement, null);
            androidx.emoji2.text.r rVar = e.f9042m;
            if (objD == rVar) {
                throw new IllegalStateException("unreachable".toString());
            }
            androidx.emoji2.text.r rVar2 = e.f9044o;
            if (objD == rVar2) {
                if (andIncrement < cVar2.t()) {
                    kVar.a();
                }
                kVar3 = kVar;
            } else {
                if (objD != e.f9043n) {
                    kVar.a();
                    this.f9020s = objD;
                    return Boolean.TRUE;
                }
                c cVar3 = this.f9022u;
                s7.h hVarM = v4.d.M(v4.d.N(cVar));
                try {
                    this.f9021t = hVarM;
                    hVar = hVarM;
                    try {
                        Object objD2 = cVar3.D(kVar, i10, andIncrement, this);
                        if (objD2 != rVar) {
                            p.v vVarP = null;
                            c7.j jVar = hVar.f8625w;
                            i7.c cVar4 = cVar3.f9029t;
                            if (objD2 == rVar2) {
                                if (andIncrement < cVar3.t()) {
                                    kVar.a();
                                }
                                k kVar4 = (k) c.z.get(cVar3);
                                while (true) {
                                    if (cVar3.v(true, c.f9023u.get(cVar3))) {
                                        s7.h hVar2 = this.f9021t;
                                        v4.d.j(hVar2);
                                        this.f9021t = null;
                                        this.f9020s = e.f9041l;
                                        Throwable thQ2 = cVar2.q();
                                        hVar2.resumeWith(thQ2 == null ? Boolean.FALSE : c6.i(thQ2));
                                        break;
                                    }
                                    long andIncrement2 = c.f9024v.getAndIncrement(cVar3);
                                    long j10 = e.f9031b;
                                    long j11 = andIncrement2 / j10;
                                    int i11 = (int) (andIncrement2 % j10);
                                    if (kVar4.f10677u != j11) {
                                        k kVarP2 = cVar3.p(j11, kVar4);
                                        if (kVarP2 != null) {
                                            kVar2 = kVarP2;
                                        }
                                    } else {
                                        kVar2 = kVar4;
                                    }
                                    i7.c cVar5 = cVar4;
                                    Object objD3 = cVar3.D(kVar2, i11, andIncrement2, this);
                                    if (objD3 == e.f9042m) {
                                        a(kVar2, i11);
                                        break;
                                    }
                                    if (objD3 == e.f9044o) {
                                        if (andIncrement2 < cVar3.t()) {
                                            kVar2.a();
                                        }
                                        cVar4 = cVar5;
                                        kVar4 = kVar2;
                                    } else {
                                        if (objD3 == e.f9043n) {
                                            throw new IllegalStateException("unexpected".toString());
                                        }
                                        kVar2.a();
                                        this.f9020s = objD3;
                                        this.f9021t = null;
                                        bool = Boolean.TRUE;
                                        if (cVar5 != null) {
                                            vVarP = z.p(cVar5, objD3, jVar);
                                        }
                                    }
                                }
                            } else {
                                kVar.a();
                                this.f9020s = objD2;
                                this.f9021t = null;
                                bool = Boolean.TRUE;
                                if (cVar4 != null) {
                                    vVarP = z.p(cVar4, objD2, jVar);
                                }
                            }
                            hVar.A(bool, vVarP);
                            break;
                        }
                        a(kVar, i10);
                        return hVar.p();
                    } catch (Throwable th) {
                        th = th;
                        hVar.z();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    hVar = hVarM;
                }
            }
        }
    }

    public final Object c() throws Throwable {
        Object obj = this.f9020s;
        androidx.emoji2.text.r rVar = e.f9045p;
        if (obj == rVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked".toString());
        }
        this.f9020s = rVar;
        if (obj != e.f9041l) {
            return obj;
        }
        Throwable thR = this.f9022u.r();
        int i9 = w.f10678a;
        throw thR;
    }
}
