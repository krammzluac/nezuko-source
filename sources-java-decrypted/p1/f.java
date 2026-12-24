package p1;

import d.g0;
import p.d0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j6.d f7019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f7020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g4.b f7021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f7022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g0 f7023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0 f7024f;

    public f(j6.d dVar, a aVar) {
        g4.b bVar = g.f7025a;
        i iVar = new i(g.f7026b);
        g0 g0Var = new g0(12, (a2.a) null);
        v4.d.m(bVar, "typefaceRequestCache");
        this.f7019a = dVar;
        this.f7020b = aVar;
        this.f7021c = bVar;
        this.f7022d = iVar;
        this.f7023e = g0Var;
        this.f7024f = new d0(21, this);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final s a(q qVar) {
        s sVar;
        g4.b bVar = this.f7021c;
        r.p pVar = new r.p(this, 19, qVar);
        bVar.getClass();
        synchronized (((j6.d) bVar.f4640t)) {
            sVar = (s) ((o1.b) bVar.f4641u).a(qVar);
            if (sVar == null) {
                try {
                    sVar = (s) pVar.invoke(new r.p(bVar, 20, qVar));
                    synchronized (((j6.d) bVar.f4640t)) {
                        if (((o1.b) bVar.f4641u).a(qVar) == null && ((r) sVar).f7044t) {
                            ((o1.b) bVar.f4641u).b(qVar, sVar);
                        }
                    }
                } catch (Exception e9) {
                    throw new IllegalStateException("Could not load font", e9);
                }
            } else if (!((r) sVar).f7044t) {
                sVar = (s) pVar.invoke(new r.p(bVar, 20, qVar));
                synchronized (((j6.d) bVar.f4640t)) {
                    if (((o1.b) bVar.f4641u).a(qVar) == null) {
                        ((o1.b) bVar.f4641u).b(qVar, sVar);
                    }
                }
            }
        }
        return sVar;
    }

    public final s b(e eVar, l lVar, int i9, int i10) {
        v4.d.m(lVar, "fontWeight");
        n nVar = this.f7020b;
        nVar.c(eVar);
        l lVarB = nVar.b(lVar);
        nVar.d(i9);
        nVar.a(i10);
        this.f7019a.getClass();
        return a(new q(eVar, lVarB, i9, i10, null));
    }
}
