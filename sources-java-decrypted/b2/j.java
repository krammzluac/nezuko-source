package b2;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p {
    @Override // b2.d
    public final void a(d dVar) {
        a2.b bVar = (a2.b) this.f2301b;
        int i9 = bVar.f137r0;
        f fVar = this.f2307h;
        Iterator it = fVar.f2278l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = ((f) it.next()).f2273g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (i9 == 0 || i9 == 2) {
            fVar.d(i11 + bVar.f139t0);
        } else {
            fVar.d(i10 + bVar.f139t0);
        }
    }

    @Override // b2.p
    public final void d() {
        p pVar;
        a2.e eVar = this.f2301b;
        if (eVar instanceof a2.b) {
            f fVar = this.f2307h;
            fVar.f2268b = true;
            a2.b bVar = (a2.b) eVar;
            int i9 = bVar.f137r0;
            boolean z = bVar.f138s0;
            int i10 = 0;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 == 2) {
                        fVar.f2271e = 6;
                        while (i10 < bVar.f252q0) {
                            a2.e eVar2 = bVar.f251p0[i10];
                            if (z || eVar2.f178f0 != 8) {
                                f fVar2 = eVar2.f175e.f2307h;
                                fVar2.f2277k.add(fVar);
                                fVar.f2278l.add(fVar2);
                            }
                            i10++;
                        }
                    } else {
                        if (i9 != 3) {
                            return;
                        }
                        fVar.f2271e = 7;
                        while (i10 < bVar.f252q0) {
                            a2.e eVar3 = bVar.f251p0[i10];
                            if (z || eVar3.f178f0 != 8) {
                                f fVar3 = eVar3.f175e.f2308i;
                                fVar3.f2277k.add(fVar);
                                fVar.f2278l.add(fVar3);
                            }
                            i10++;
                        }
                    }
                    m(this.f2301b.f175e.f2307h);
                    pVar = this.f2301b.f175e;
                } else {
                    fVar.f2271e = 5;
                    while (i10 < bVar.f252q0) {
                        a2.e eVar4 = bVar.f251p0[i10];
                        if (z || eVar4.f178f0 != 8) {
                            f fVar4 = eVar4.f173d.f2308i;
                            fVar4.f2277k.add(fVar);
                            fVar.f2278l.add(fVar4);
                        }
                        i10++;
                    }
                }
                m(pVar.f2308i);
            }
            fVar.f2271e = 4;
            while (i10 < bVar.f252q0) {
                a2.e eVar5 = bVar.f251p0[i10];
                if (z || eVar5.f178f0 != 8) {
                    f fVar5 = eVar5.f173d.f2307h;
                    fVar5.f2277k.add(fVar);
                    fVar.f2278l.add(fVar5);
                }
                i10++;
            }
            m(this.f2301b.f173d.f2307h);
            pVar = this.f2301b.f173d;
            m(pVar.f2308i);
        }
    }

    @Override // b2.p
    public final void e() {
        a2.e eVar = this.f2301b;
        if (eVar instanceof a2.b) {
            int i9 = ((a2.b) eVar).f137r0;
            f fVar = this.f2307h;
            if (i9 == 0 || i9 == 1) {
                eVar.X = fVar.f2273g;
            } else {
                eVar.Y = fVar.f2273g;
            }
        }
    }

    @Override // b2.p
    public final void f() {
        this.f2302c = null;
        this.f2307h.c();
    }

    @Override // b2.p
    public final boolean k() {
        return false;
    }

    public final void m(f fVar) {
        f fVar2 = this.f2307h;
        fVar2.f2277k.add(fVar);
        fVar.f2278l.add(fVar2);
    }
}
