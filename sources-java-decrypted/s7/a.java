package s7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends g1 implements c7.e, y {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final c7.j f8598u;

    public a(c7.j jVar, boolean z) {
        super(z);
        P((x0) jVar.f(v.f8670t));
        this.f8598u = jVar.H(this);
    }

    @Override // s7.g1
    public final void O(androidx.fragment.app.q qVar) {
        z.D(this.f8598u, qVar);
    }

    @Override // s7.g1
    public String U() {
        return super.U();
    }

    @Override // s7.g1
    public final void X(Object obj) {
        if (!(obj instanceof p)) {
            e0(obj);
            return;
        }
        p pVar = (p) obj;
        Throwable th = pVar.f8648a;
        pVar.getClass();
        d0(th, p.f8647b.get(pVar) != 0);
    }

    @Override // s7.g1, s7.x0
    public boolean b() {
        return super.b();
    }

    public void d0(Throwable th, boolean z) {
    }

    public void e0(Object obj) {
    }

    public final void f0(int i9, a aVar, i7.e eVar) {
        if (i9 == 0) {
            throw null;
        }
        int i10 = i9 - 1;
        if (i10 == 0) {
            v4.d.k0(eVar, aVar, this);
            return;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                v4.d.m(eVar, "<this>");
                v4.d.N(v4.d.z(aVar, this, eVar)).resumeWith(y6.l.f10897a);
                return;
            }
            if (i10 != 3) {
                throw new androidx.fragment.app.q();
            }
            try {
                c7.j jVar = this.f8598u;
                Object objE = x7.a.e(jVar, null);
                try {
                    j7.v.e(2, eVar);
                    Object objInvoke = eVar.invoke(aVar, this);
                    x7.a.b(jVar, objE);
                    if (objInvoke != d7.a.f4017s) {
                        resumeWith(objInvoke);
                    }
                } catch (Throwable th) {
                    x7.a.b(jVar, objE);
                    throw th;
                }
            } catch (Throwable th2) {
                resumeWith(c6.i(th2));
            }
        }
    }

    @Override // c7.e
    public final c7.j getContext() {
        return this.f8598u;
    }

    @Override // s7.y
    public final c7.j l() {
        return this.f8598u;
    }

    @Override // c7.e
    public final void resumeWith(Object obj) {
        Throwable thA = y6.g.a(obj);
        if (thA != null) {
            obj = new p(thA, false);
        }
        Object objT = T(obj);
        if (objT == z.f8682e) {
            return;
        }
        p(objT);
    }

    @Override // s7.g1
    public final String z() {
        return getClass().getSimpleName().concat(" was cancelled");
    }
}
