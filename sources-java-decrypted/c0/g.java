package c0;

import java.util.ArrayList;
import java.util.List;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class g implements h1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i7.a f2479s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Throwable f2481u;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f2480t = new Object();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public List f2482v = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public List f2483w = new ArrayList();

    public g(p1 p1Var) {
        this.f2479s = p1Var;
    }

    public static final void c(g gVar, Throwable th) {
        synchronized (gVar.f2480t) {
            try {
                if (gVar.f2481u != null) {
                    return;
                }
                gVar.f2481u = th;
                List list = gVar.f2482v;
                int size = list.size();
                for (int i9 = 0; i9 < size; i9++) {
                    ((f) list.get(i9)).f2474b.resumeWith(c6.i(th));
                }
                gVar.f2482v.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // c0.h1
    public final Object G(i7.c cVar, c7.e eVar) {
        i7.a aVar;
        s7.h hVar = new s7.h(1, v4.d.N(eVar));
        hVar.q();
        j7.s sVar = new j7.s();
        synchronized (this.f2480t) {
            Throwable th = this.f2481u;
            if (th != null) {
                hVar.resumeWith(c6.i(th));
            } else {
                sVar.f5715s = new f(cVar, hVar);
                boolean zIsEmpty = this.f2482v.isEmpty();
                List list = this.f2482v;
                Object obj = sVar.f5715s;
                if (obj == null) {
                    v4.d.q0("awaiter");
                    throw null;
                }
                list.add((f) obj);
                hVar.n(new r.p(this, 10, sVar));
                if (zIsEmpty && (aVar = this.f2479s) != null) {
                    try {
                        aVar.invoke();
                    } catch (Throwable th2) {
                        c(this, th2);
                    }
                }
            }
        }
        return hVar.p();
    }

    @Override // c7.j
    public final c7.j H(c7.j jVar) {
        v4.d.m(jVar, "context");
        return c6.u(this, jVar);
    }

    public final boolean d() {
        boolean z;
        synchronized (this.f2480t) {
            z = !this.f2482v.isEmpty();
        }
        return z;
    }

    @Override // c7.j
    public final c7.h f(c7.i iVar) {
        v4.d.m(iVar, "key");
        return i8.d.y(this, iVar);
    }

    @Override // c7.h
    public final c7.i getKey() {
        return l.f2534t;
    }

    public final void h(long j5) {
        Object objI;
        synchronized (this.f2480t) {
            try {
                List list = this.f2482v;
                this.f2482v = this.f2483w;
                this.f2483w = list;
                int size = list.size();
                for (int i9 = 0; i9 < size; i9++) {
                    f fVar = (f) list.get(i9);
                    fVar.getClass();
                    try {
                        objI = fVar.f2473a.invoke(Long.valueOf(j5));
                    } catch (Throwable th) {
                        objI = c6.i(th);
                    }
                    fVar.f2474b.resumeWith(objI);
                }
                list.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // c7.j
    public final c7.j q(c7.i iVar) {
        v4.d.m(iVar, "key");
        return i8.d.N(this, iVar);
    }

    @Override // c7.j
    public final Object y(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }
}
