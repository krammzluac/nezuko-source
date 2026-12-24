package s7;

/* JADX INFO: loaded from: classes.dex */
public abstract class u extends c7.a implements c7.g {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final t f8667t = new t(0);

    public u() {
        super(c7.f.f2742s);
    }

    public abstract void I(c7.j jVar, Runnable runnable);

    public boolean J() {
        return !(this instanceof s1);
    }

    @Override // c7.a, c7.j
    public final c7.h f(c7.i iVar) {
        v4.d.m(iVar, "key");
        if (!(iVar instanceof c7.b)) {
            if (c7.f.f2742s == iVar) {
                return this;
            }
            return null;
        }
        c7.b bVar = (c7.b) iVar;
        c7.i iVar2 = this.f2734s;
        v4.d.m(iVar2, "key");
        if (iVar2 != bVar && bVar.f2736t != iVar2) {
            return null;
        }
        c7.h hVar = (c7.h) bVar.f2735s.invoke(this);
        if (hVar instanceof c7.h) {
            return hVar;
        }
        return null;
    }

    @Override // c7.a, c7.j
    public final c7.j q(c7.i iVar) {
        v4.d.m(iVar, "key");
        boolean z = iVar instanceof c7.b;
        c7.k kVar = c7.k.f2744s;
        if (z) {
            c7.b bVar = (c7.b) iVar;
            c7.i iVar2 = this.f2734s;
            v4.d.m(iVar2, "key");
            if ((iVar2 == bVar || bVar.f2736t == iVar2) && ((c7.h) bVar.f2735s.invoke(this)) != null) {
                return kVar;
            }
        } else if (c7.f.f2742s == iVar) {
            return kVar;
        }
        return this;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + z.B(this);
    }
}
