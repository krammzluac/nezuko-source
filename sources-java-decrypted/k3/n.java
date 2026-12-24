package k3;

import android.util.Log;
import androidx.compose.ui.platform.i1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f6009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v7.p0 f6010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v7.p0 f6011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v7.x f6013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v7.x f6014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n0 f6015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a0 f6016h;

    public n(a0 a0Var, n0 n0Var) {
        v4.d.m(n0Var, "navigator");
        this.f6016h = a0Var;
        this.f6009a = new ReentrantLock(true);
        v7.p0 p0VarB = v7.c0.b(z6.q.f11103s);
        this.f6010b = p0VarB;
        v7.p0 p0VarB2 = v7.c0.b(z6.s.f11105s);
        this.f6011c = p0VarB2;
        this.f6013e = new v7.x(p0VarB);
        this.f6014f = new v7.x(p0VarB2);
        this.f6015g = n0Var;
    }

    public final void a(k kVar) {
        v4.d.m(kVar, "backStackEntry");
        ReentrantLock reentrantLock = this.f6009a;
        reentrantLock.lock();
        try {
            v7.p0 p0Var = this.f6010b;
            p0Var.k(z6.o.N0((Collection) p0Var.getValue(), kVar));
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(k kVar, boolean z) {
        v4.d.m(kVar, "popUpTo");
        a0 a0Var = this.f6016h;
        n0 n0VarB = a0Var.f5936u.b(kVar.f5985t.f6061s);
        if (!v4.d.c(n0VarB, this.f6015g)) {
            Object obj = a0Var.f5937v.get(n0VarB);
            v4.d.j(obj);
            ((n) obj).b(kVar, z);
            return;
        }
        i7.c cVar = a0Var.f5939x;
        if (cVar != null) {
            cVar.invoke(kVar);
            c(kVar);
            return;
        }
        i1 i1Var = new i1(this, kVar, z);
        z6.j jVar = a0Var.f5922g;
        int iIndexOf = jVar.indexOf(kVar);
        if (iIndexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + kVar + " as it was not found on the current back stack");
            return;
        }
        int i9 = iIndexOf + 1;
        if (i9 != jVar.f11099u) {
            a0Var.i(((k) jVar.get(i9)).f5985t.z, true, false);
        }
        a0.k(a0Var, kVar);
        i1Var.invoke();
        a0Var.q();
        a0Var.b();
    }

    public final void c(k kVar) {
        v4.d.m(kVar, "popUpTo");
        ReentrantLock reentrantLock = this.f6009a;
        reentrantLock.lock();
        try {
            v7.p0 p0Var = this.f6010b;
            Iterable iterable = (Iterable) p0Var.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!(!v4.d.c((k) obj, kVar))) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            p0Var.k(arrayList);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(k kVar) {
        v4.d.m(kVar, "backStackEntry");
        a0 a0Var = this.f6016h;
        n0 n0VarB = a0Var.f5936u.b(kVar.f5985t.f6061s);
        if (!v4.d.c(n0VarB, this.f6015g)) {
            Object obj = a0Var.f5937v.get(n0VarB);
            if (obj == null) {
                throw new IllegalStateException(a2.a.q(new StringBuilder("NavigatorBackStack for "), kVar.f5985t.f6061s, " should already be created").toString());
            }
            ((n) obj).d(kVar);
            return;
        }
        i7.c cVar = a0Var.f5938w;
        if (cVar != null) {
            cVar.invoke(kVar);
            a(kVar);
        } else {
            Log.i("NavController", "Ignoring add of destination " + kVar.f5985t + " outside of the call to navigate(). ");
        }
    }
}
