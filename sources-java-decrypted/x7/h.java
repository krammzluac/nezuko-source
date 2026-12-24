package x7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s7.g0;
import s7.p0;
import s7.q1;

/* JADX INFO: loaded from: classes.dex */
public final class h extends g0 implements e7.d, c7.e {
    public static final AtomicReferenceFieldUpdater z = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final s7.u f10649v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c7.e f10650w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Object f10651x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Object f10652y;

    public h(s7.u uVar, c7.e eVar) {
        super(-1);
        this.f10649v = uVar;
        this.f10650w = eVar;
        this.f10651x = a.f10636c;
        this.f10652y = a.d(eVar.getContext());
    }

    @Override // s7.g0
    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof s7.q) {
            ((s7.q) obj).f8654b.invoke(cancellationException);
        }
    }

    @Override // s7.g0
    public final c7.e d() {
        return this;
    }

    @Override // e7.d
    public final e7.d getCallerFrame() {
        c7.e eVar = this.f10650w;
        if (eVar instanceof e7.d) {
            return (e7.d) eVar;
        }
        return null;
    }

    @Override // c7.e
    public final c7.j getContext() {
        return this.f10650w.getContext();
    }

    @Override // s7.g0
    public final Object h() {
        Object obj = this.f10651x;
        this.f10651x = a.f10636c;
        return obj;
    }

    @Override // c7.e
    public final void resumeWith(Object obj) {
        c7.e eVar = this.f10650w;
        c7.j context = eVar.getContext();
        Throwable thA = y6.g.a(obj);
        Object pVar = thA == null ? obj : new s7.p(thA, false);
        s7.u uVar = this.f10649v;
        if (uVar.J()) {
            this.f10651x = pVar;
            this.f8619u = 0;
            uVar.I(context, this);
            return;
        }
        p0 p0VarA = q1.a();
        if (p0VarA.O()) {
            this.f10651x = pVar;
            this.f8619u = 0;
            p0VarA.L(this);
            return;
        }
        p0VarA.N(true);
        try {
            c7.j context2 = eVar.getContext();
            Object objE = a.e(context2, this.f10652y);
            try {
                eVar.resumeWith(obj);
                a.b(context2, objE);
                while (p0VarA.Q()) {
                }
            } catch (Throwable th) {
                a.b(context2, objE);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                g(th2, null);
            } finally {
                p0VarA.K(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f10649v + ", " + s7.z.L(this.f10650w) + ']';
    }
}
