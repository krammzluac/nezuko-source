package v4;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import r2.o1;
import w4.d8;
import w4.e6;
import w4.g8;
import w4.j5;
import w4.n6;
import w4.o5;
import w4.p4;
import w4.v6;
import w4.w6;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o5 f9157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e6 f9158b;

    public c(o5 o5Var) {
        q4.a.v(o5Var);
        this.f9157a = o5Var;
        e6 e6Var = o5Var.f10056p;
        o5.d(e6Var);
        this.f9158b = e6Var;
    }

    @Override // w4.r6
    public final void a(String str, String str2, Bundle bundle) {
        e6 e6Var = this.f9157a.f10056p;
        o5.d(e6Var);
        e6Var.E(str, str2, bundle);
    }

    @Override // w4.r6
    public final int b(String str) {
        q4.a.r(str);
        return 25;
    }

    @Override // w4.r6
    public final void c(Bundle bundle) {
        e6 e6Var = this.f9158b;
        ((p4.b) e6Var.g()).getClass();
        e6Var.A(bundle, System.currentTimeMillis());
    }

    @Override // w4.r6
    public final void d(String str) {
        o5 o5Var = this.f9157a;
        w4.b bVarN = o5Var.n();
        o5Var.f10054n.getClass();
        bVarN.z(str, SystemClock.elapsedRealtime());
    }

    @Override // w4.r6
    public final String e() {
        return (String) this.f9158b.f9798g.get();
    }

    @Override // w4.r6
    public final long f() {
        g8 g8Var = this.f9157a.f10052l;
        o5.h(g8Var);
        return g8Var.z0();
    }

    @Override // w4.r6
    public final String g() {
        w6 w6Var = ((o5) this.f9158b.f7062a).f10055o;
        o5.d(w6Var);
        v6 v6Var = w6Var.f10265c;
        if (v6Var != null) {
            return v6Var.f10246b;
        }
        return null;
    }

    @Override // w4.r6
    public final void h(String str, String str2, Bundle bundle) {
        e6 e6Var = this.f9158b;
        ((p4.b) e6Var.g()).getClass();
        e6Var.F(str, str2, bundle, true, true, System.currentTimeMillis());
    }

    @Override // w4.r6
    public final List i(String str, String str2) {
        e6 e6Var = this.f9158b;
        if (e6Var.f().z()) {
            e6Var.e().f10082f.d("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (q0.f()) {
            e6Var.e().f10082f.d("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        j5 j5Var = ((o5) e6Var.f7062a).f10050j;
        o5.i(j5Var);
        j5Var.s(atomicReference, 5000L, "get conditional user properties", new o1(e6Var, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return g8.j0(list);
        }
        e6Var.e().f10082f.c(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }

    @Override // w4.r6
    public final void j(String str) {
        o5 o5Var = this.f9157a;
        w4.b bVarN = o5Var.n();
        o5Var.f10054n.getClass();
        bVarN.x(str, SystemClock.elapsedRealtime());
    }

    @Override // w4.r6
    public final Map k(String str, String str2, boolean z) {
        p4 p4VarE;
        String str3;
        e6 e6Var = this.f9158b;
        if (e6Var.f().z()) {
            p4VarE = e6Var.e();
            str3 = "Cannot get user properties from analytics worker thread";
        } else {
            if (!q0.f()) {
                AtomicReference atomicReference = new AtomicReference();
                j5 j5Var = ((o5) e6Var.f7062a).f10050j;
                o5.i(j5Var);
                j5Var.s(atomicReference, 5000L, "get user properties", new n6(e6Var, atomicReference, str, str2, z));
                List<d8> list = (List) atomicReference.get();
                if (list == null) {
                    p4 p4VarE2 = e6Var.e();
                    p4VarE2.f10082f.c(Boolean.valueOf(z), "Timed out waiting for handle get user properties, includeInternal");
                    return Collections.emptyMap();
                }
                o.b bVar = new o.b(list.size());
                for (d8 d8Var : list) {
                    Object objB = d8Var.b();
                    if (objB != null) {
                        bVar.put(d8Var.f9765t, objB);
                    }
                }
                return bVar;
            }
            p4VarE = e6Var.e();
            str3 = "Cannot get user properties from main thread";
        }
        p4VarE.f10082f.d(str3);
        return Collections.emptyMap();
    }

    @Override // w4.r6
    public final String l() {
        return (String) this.f9158b.f9798g.get();
    }

    @Override // w4.r6
    public final String m() {
        w6 w6Var = ((o5) this.f9158b.f7062a).f10055o;
        o5.d(w6Var);
        v6 v6Var = w6Var.f10265c;
        if (v6Var != null) {
            return v6Var.f10245a;
        }
        return null;
    }
}
