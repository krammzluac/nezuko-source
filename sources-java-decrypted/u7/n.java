package u7;

import java.util.concurrent.CancellationException;
import s7.e1;
import s7.y0;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class n extends s7.a implements o, g {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final g f9056v;

    public n(c7.j jVar, c cVar) {
        super(jVar, true);
        this.f9056v = cVar;
    }

    @Override // s7.g1, s7.x0
    public final void a(CancellationException cancellationException) {
        Object objM = M();
        if (objM instanceof s7.p) {
            return;
        }
        if ((objM instanceof e1) && ((e1) objM).e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new y0(z(), null, this);
        }
        s(cancellationException);
    }

    @Override // s7.a, s7.g1, s7.x0
    public final boolean b() {
        return super.b();
    }

    @Override // u7.p
    public final Object d(e7.i iVar) {
        return this.f9056v.d(iVar);
    }

    @Override // s7.a
    public final void d0(Throwable th, boolean z) {
        if (this.f9056v.j(th) || z) {
            return;
        }
        z.D(this.f8598u, th);
    }

    @Override // s7.a
    public final void e0(Object obj) {
        this.f9056v.j(null);
    }

    @Override // u7.q
    public final Object h(Object obj, c7.e eVar) {
        return this.f9056v.h(obj, eVar);
    }

    @Override // u7.p
    public final Object i() {
        return this.f9056v.i();
    }

    @Override // u7.p
    public final b iterator() {
        return this.f9056v.iterator();
    }

    @Override // u7.q
    public final boolean j(Throwable th) {
        return this.f9056v.j(th);
    }

    @Override // u7.q
    public final Object k(Object obj) {
        return this.f9056v.k(obj);
    }

    @Override // s7.g1
    public final void s(CancellationException cancellationException) {
        this.f9056v.a(cancellationException);
        r(cancellationException);
    }
}
