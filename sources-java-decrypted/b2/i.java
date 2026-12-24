package b2;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p {
    @Override // b2.d
    public final void a(d dVar) {
        f fVar = this.f2307h;
        if (fVar.f2269c && !fVar.f2276j) {
            fVar.d((int) ((((f) fVar.f2278l.get(0)).f2273g * ((a2.i) this.f2301b).f245p0) + 0.5f));
        }
    }

    @Override // b2.p
    public final void d() {
        p pVar;
        a2.e eVar = this.f2301b;
        a2.i iVar = (a2.i) eVar;
        int i9 = iVar.f246q0;
        int i10 = iVar.f247r0;
        int i11 = iVar.f249t0;
        f fVar = this.f2307h;
        if (i11 == 1) {
            if (i9 != -1) {
                fVar.f2278l.add(eVar.S.f173d.f2307h);
                this.f2301b.S.f173d.f2307h.f2277k.add(fVar);
                fVar.f2272f = i9;
            } else if (i10 != -1) {
                fVar.f2278l.add(eVar.S.f173d.f2308i);
                this.f2301b.S.f173d.f2308i.f2277k.add(fVar);
                fVar.f2272f = -i10;
            } else {
                fVar.f2268b = true;
                fVar.f2278l.add(eVar.S.f173d.f2308i);
                this.f2301b.S.f173d.f2308i.f2277k.add(fVar);
            }
            m(this.f2301b.f173d.f2307h);
            pVar = this.f2301b.f173d;
        } else {
            if (i9 != -1) {
                fVar.f2278l.add(eVar.S.f175e.f2307h);
                this.f2301b.S.f175e.f2307h.f2277k.add(fVar);
                fVar.f2272f = i9;
            } else if (i10 != -1) {
                fVar.f2278l.add(eVar.S.f175e.f2308i);
                this.f2301b.S.f175e.f2308i.f2277k.add(fVar);
                fVar.f2272f = -i10;
            } else {
                fVar.f2268b = true;
                fVar.f2278l.add(eVar.S.f175e.f2308i);
                this.f2301b.S.f175e.f2308i.f2277k.add(fVar);
            }
            m(this.f2301b.f175e.f2307h);
            pVar = this.f2301b.f175e;
        }
        m(pVar.f2308i);
    }

    @Override // b2.p
    public final void e() {
        a2.e eVar = this.f2301b;
        int i9 = ((a2.i) eVar).f249t0;
        f fVar = this.f2307h;
        if (i9 == 1) {
            eVar.X = fVar.f2273g;
        } else {
            eVar.Y = fVar.f2273g;
        }
    }

    @Override // b2.p
    public final void f() {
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
