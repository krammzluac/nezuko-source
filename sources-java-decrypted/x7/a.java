package x7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s7.g1;
import s7.p0;
import s7.p1;
import s7.q1;
import s7.t1;
import s7.x0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.emoji2.text.r f10634a = new androidx.emoji2.text.r(1, "NO_DECISION");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.emoji2.text.r f10635b = new androidx.emoji2.text.r(1, "CLOSED");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.emoji2.text.r f10636c = new androidx.emoji2.text.r(1, "UNDEFINED");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.emoji2.text.r f10637d = new androidx.emoji2.text.r(1, "REUSABLE_CLAIMED");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.emoji2.text.r f10638e = new androidx.emoji2.text.r(1, "CONDITION_FALSE");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.emoji2.text.r f10639f = new androidx.emoji2.text.r(1, "NO_THREAD_ELEMENTS");

    public static final Object a(v vVar, long j5, i7.e eVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (vVar.f10677u >= j5 && !vVar.c()) {
                return vVar;
            }
            Object obj = d.f10644s.get(vVar);
            androidx.emoji2.text.r rVar = f10635b;
            if (obj == rVar) {
                return rVar;
            }
            v vVar2 = (v) ((d) obj);
            if (vVar2 == null) {
                vVar2 = (v) eVar.invoke(Long.valueOf(vVar.f10677u + 1), vVar);
                do {
                    atomicReferenceFieldUpdater = d.f10644s;
                    if (atomicReferenceFieldUpdater.compareAndSet(vVar, null, vVar2)) {
                        if (vVar.c()) {
                            vVar.d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(vVar) == null);
            }
            vVar = vVar2;
        }
    }

    public static final void b(c7.j jVar, Object obj) {
        if (obj == f10639f) {
            return;
        }
        if (!(obj instanceof a0)) {
            Object objY = jVar.y(null, y.f10681u);
            v4.d.k(objY, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            a2.a.v(objY);
            throw null;
        }
        a0 a0Var = (a0) obj;
        p1[] p1VarArr = a0Var.f10641b;
        int length = p1VarArr.length - 1;
        if (length < 0) {
            return;
        }
        p1 p1Var = p1VarArr[length];
        v4.d.j(null);
        Object obj2 = a0Var.f10640a[length];
        throw null;
    }

    public static final void c(c7.e eVar, Object obj, i7.c cVar) {
        Object pVar;
        if (!(eVar instanceof h)) {
            eVar.resumeWith(obj);
            return;
        }
        h hVar = (h) eVar;
        Throwable thA = y6.g.a(obj);
        if (thA == null) {
            pVar = cVar != null ? new s7.q(obj, cVar) : obj;
        } else {
            pVar = new s7.p(thA, false);
        }
        c7.e eVar2 = hVar.f10650w;
        eVar2.getContext();
        s7.u uVar = hVar.f10649v;
        if (uVar.J()) {
            hVar.f10651x = pVar;
            hVar.f8619u = 1;
            uVar.I(eVar2.getContext(), hVar);
            return;
        }
        p0 p0VarA = q1.a();
        if (p0VarA.O()) {
            hVar.f10651x = pVar;
            hVar.f8619u = 1;
            p0VarA.L(hVar);
            return;
        }
        p0VarA.N(true);
        try {
            x0 x0Var = (x0) eVar2.getContext().f(s7.v.f8670t);
            if (x0Var == null || x0Var.b()) {
                Object obj2 = hVar.f10652y;
                c7.j context = eVar2.getContext();
                Object objE = e(context, obj2);
                t1 t1VarW0 = objE != f10639f ? v4.d.w0(eVar2, context, objE) : null;
                try {
                    eVar2.resumeWith(obj);
                    if (t1VarW0 == null || t1VarW0.g0()) {
                        b(context, objE);
                    }
                } catch (Throwable th) {
                    if (t1VarW0 == null || t1VarW0.g0()) {
                        b(context, objE);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionE = ((g1) x0Var).E();
                hVar.b(pVar, cancellationExceptionE);
                hVar.resumeWith(c6.i(cancellationExceptionE));
            }
            while (p0VarA.Q()) {
            }
        } catch (Throwable th2) {
            try {
                hVar.g(th2, null);
            } finally {
                p0VarA.K(true);
            }
        }
    }

    public static final Object d(c7.j jVar) {
        Object objY = jVar.y(0, y.f10680t);
        v4.d.j(objY);
        return objY;
    }

    public static final Object e(c7.j jVar, Object obj) {
        if (obj == null) {
            obj = d(jVar);
        }
        if (obj == 0) {
            return f10639f;
        }
        if (obj instanceof Integer) {
            return jVar.y(new a0(jVar, ((Number) obj).intValue()), y.f10682v);
        }
        a2.a.v(obj);
        throw null;
    }
}
