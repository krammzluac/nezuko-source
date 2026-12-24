package r;

/* JADX INFO: loaded from: classes.dex */
public final class d1 implements f1.d, e1.z {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public i7.c f7529s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public e1.l f7530t;

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // f1.d
    public final void j(f1.h hVar) {
        i7.c cVar;
        v4.d.m(hVar, "scope");
        i7.c cVar2 = (i7.c) hVar.g(c1.f7522a);
        if (cVar2 == null && (cVar = this.f7529s) != null) {
            cVar.invoke(null);
        }
        this.f7529s = cVar2;
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }

    @Override // e1.z
    public final void q(e1.l lVar) {
        i7.c cVar;
        this.f7530t = lVar;
        if (!((g1.c1) lVar).m()) {
            i7.c cVar2 = this.f7529s;
            if (cVar2 != null) {
                cVar2.invoke(null);
                return;
            }
            return;
        }
        e1.l lVar2 = this.f7530t;
        if (lVar2 == null || !lVar2.m() || (cVar = this.f7529s) == null) {
            return;
        }
        cVar.invoke(this.f7530t);
    }
}
