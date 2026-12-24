package s7;

import java.util.concurrent.CancellationException;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 extends y7.h {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8619u;

    public g0(int i9) {
        super(0L, y7.j.f10928g);
        this.f8619u = i9;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract c7.e d();

    public Throwable e(Object obj) {
        p pVar = obj instanceof p ? (p) obj : null;
        if (pVar != null) {
            return pVar.f8648a;
        }
        return null;
    }

    public Object f(Object obj) {
        return obj;
    }

    public final void g(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            i8.d.b(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        v4.d.j(th);
        z.D(d().getContext(), new y6.d("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object h();

    @Override // java.lang.Runnable
    public final void run() {
        Object objI;
        Object objI2 = y6.l.f10897a;
        androidx.fragment.app.n0 n0Var = this.f10920t;
        try {
            c7.e eVarD = d();
            v4.d.k(eVarD, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            x7.h hVar = (x7.h) eVarD;
            c7.e eVar = hVar.f10650w;
            Object obj = hVar.f10652y;
            c7.j context = eVar.getContext();
            Object objE = x7.a.e(context, obj);
            t1 t1VarW0 = objE != x7.a.f10639f ? v4.d.w0(eVar, context, objE) : null;
            try {
                c7.j context2 = eVar.getContext();
                Object objH = h();
                Throwable thE = e(objH);
                x0 x0Var = (thE == null && j7.v.m(this.f8619u)) ? (x0) context2.f(v.f8670t) : null;
                if (x0Var == null || x0Var.b()) {
                    objI = thE != null ? c6.i(thE) : f(objH);
                } else {
                    CancellationException cancellationExceptionE = ((g1) x0Var).E();
                    b(objH, cancellationExceptionE);
                    objI = c6.i(cancellationExceptionE);
                }
                eVar.resumeWith(objI);
                if (t1VarW0 == null || t1VarW0.g0()) {
                    x7.a.b(context, objE);
                }
                try {
                    n0Var.getClass();
                } catch (Throwable th) {
                    objI2 = c6.i(th);
                }
                g(null, y6.g.a(objI2));
            } catch (Throwable th2) {
                if (t1VarW0 == null || t1VarW0.g0()) {
                    x7.a.b(context, objE);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                n0Var.getClass();
            } catch (Throwable th4) {
                objI2 = c6.i(th4);
            }
            g(th3, y6.g.a(objI2));
        }
    }
}
