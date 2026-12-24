package androidx.lifecycle;

import android.os.Looper;
import android.util.Log;
import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f1532j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l.g f1534b = new l.g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1535c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f1537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f1538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1540h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1541i;

    public b0() {
        Object obj = f1532j;
        this.f1538f = obj;
        this.f1537e = obj;
        this.f1539g = -1;
    }

    public static void a(String str) {
        k.b.b0().f5735f.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(a2.a.o("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(a0 a0Var) {
        if (a0Var.f1529t) {
            if (!a0Var.g()) {
                a0Var.a(false);
                return;
            }
            int i9 = a0Var.f1530u;
            int i10 = this.f1539g;
            if (i9 >= i10) {
                return;
            }
            a0Var.f1530u = i10;
            d.g0 g0Var = a0Var.f1528s;
            Object obj = this.f1537e;
            g0Var.getClass();
            if (((v) obj) != null) {
                androidx.fragment.app.m mVar = (androidx.fragment.app.m) g0Var.f3661t;
                if (mVar.f1403t0) {
                    View viewD = mVar.D();
                    if (viewD.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    if (((androidx.fragment.app.m) g0Var.f3661t).f1407x0 != null) {
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "DialogFragment " + g0Var + " setting the content view on " + ((androidx.fragment.app.m) g0Var.f3661t).f1407x0);
                        }
                        ((androidx.fragment.app.m) g0Var.f3661t).f1407x0.setContentView(viewD);
                    }
                }
            }
        }
    }

    public final void c(a0 a0Var) {
        if (this.f1540h) {
            this.f1541i = true;
            return;
        }
        this.f1540h = true;
        do {
            this.f1541i = false;
            if (a0Var != null) {
                b(a0Var);
                a0Var = null;
            } else {
                l.g gVar = this.f1534b;
                gVar.getClass();
                l.d dVar = new l.d(gVar);
                gVar.f6143u.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((a0) ((Map.Entry) dVar.next()).getValue());
                    if (this.f1541i) {
                        break;
                    }
                }
            }
        } while (this.f1541i);
        this.f1540h = false;
    }

    public final void d(d.g0 g0Var) {
        Object obj;
        a("observeForever");
        z zVar = new z(this, g0Var);
        l.g gVar = this.f1534b;
        l.c cVarB = gVar.b(g0Var);
        if (cVarB != null) {
            obj = cVarB.f6133t;
        } else {
            l.c cVar = new l.c(g0Var, zVar);
            gVar.f6144v++;
            l.c cVar2 = gVar.f6142t;
            if (cVar2 == null) {
                gVar.f6141s = cVar;
            } else {
                cVar2.f6134u = cVar;
                cVar.f6135v = cVar2;
            }
            gVar.f6142t = cVar;
            obj = null;
        }
        a0 a0Var = (a0) obj;
        if (a0Var instanceof LiveData$LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (a0Var != null) {
            return;
        }
        zVar.a(true);
    }

    public final void e(Object obj) {
        a("setValue");
        this.f1539g++;
        this.f1537e = obj;
        c(null);
    }
}
