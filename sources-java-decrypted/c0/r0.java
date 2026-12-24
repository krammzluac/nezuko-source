package c0;

import android.view.Choreographer;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class r0 implements h1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final r0 f2605s = new r0();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Choreographer f2606t;

    static {
        y7.d dVar = s7.h0.f8626a;
        f2606t = (Choreographer) j7.v.s(((t7.c) x7.q.f10673a).f8836x, new o0(2, null));
    }

    @Override // c0.h1
    public final Object G(i7.c cVar, c7.e eVar) {
        s7.h hVar = new s7.h(1, v4.d.N(eVar));
        hVar.q();
        q0 q0Var = new q0(hVar, cVar);
        f2606t.postFrameCallback(q0Var);
        hVar.n(new p0(0, q0Var));
        return hVar.p();
    }

    @Override // c7.j
    public final c7.j H(c7.j jVar) {
        v4.d.m(jVar, "context");
        return c6.u(this, jVar);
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
