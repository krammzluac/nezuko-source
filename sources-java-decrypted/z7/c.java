package z7;

import androidx.emoji2.text.r;
import s7.u;
import s7.v1;
import x7.v;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class c implements s7.g, v1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final s7.h f11109s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f11110t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ d f11111u;

    public c(d dVar, s7.h hVar, Object obj) {
        this.f11111u = dVar;
        this.f11109s = hVar;
        this.f11110t = obj;
    }

    @Override // s7.v1
    public final void a(v vVar, int i9) {
        this.f11109s.a(vVar, i9);
    }

    @Override // s7.g
    public final r c(Object obj, i7.c cVar) {
        d dVar = this.f11111u;
        b bVar = new b(dVar, this, 1);
        r rVarC = this.f11109s.c((l) obj, bVar);
        if (rVarC != null) {
            d.f11112h.set(dVar, this.f11110t);
        }
        return rVarC;
    }

    @Override // c7.e
    public final c7.j getContext() {
        return this.f11109s.f8625w;
    }

    @Override // s7.g
    public final void n(i7.c cVar) {
        this.f11109s.n(cVar);
    }

    @Override // c7.e
    public final void resumeWith(Object obj) {
        this.f11109s.resumeWith(obj);
    }

    @Override // s7.g
    public final void v(Object obj) {
        this.f11109s.v(obj);
    }

    @Override // s7.g
    public final boolean w(Throwable th) {
        return this.f11109s.w(th);
    }

    @Override // s7.g
    public final void x(u uVar) {
        this.f11109s.x(uVar);
    }
}
