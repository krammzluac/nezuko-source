package b6;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.h1;
import com.google.android.gms.internal.measurement.i1;
import com.google.android.gms.internal.measurement.l1;
import com.google.android.gms.internal.measurement.m1;
import com.google.android.gms.internal.measurement.n1;
import com.google.android.gms.internal.measurement.p1;
import com.google.android.gms.internal.measurement.q1;
import com.google.android.gms.internal.measurement.t0;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import w4.r6;

/* JADX INFO: loaded from: classes.dex */
public final class a implements r6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f2339a;

    public a(h1 h1Var) {
        this.f2339a = h1Var;
    }

    @Override // w4.r6
    public final void a(String str, String str2, Bundle bundle) {
        h1 h1Var = this.f2339a;
        h1Var.getClass();
        h1Var.b(new i1(h1Var, str, str2, bundle, 1));
    }

    @Override // w4.r6
    public final int b(String str) {
        h1 h1Var = this.f2339a;
        h1Var.getClass();
        t0 t0Var = new t0();
        h1Var.b(new p1(h1Var, str, t0Var));
        Integer num = (Integer) t0.v(t0Var.u(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    @Override // w4.r6
    public final void c(Bundle bundle) {
        h1 h1Var = this.f2339a;
        h1Var.getClass();
        h1Var.b(new l1(h1Var, bundle, 2));
    }

    @Override // w4.r6
    public final void d(String str) {
        h1 h1Var = this.f2339a;
        h1Var.getClass();
        h1Var.b(new l1(h1Var, str, 0));
    }

    @Override // w4.r6
    public final String e() {
        h1 h1Var = this.f2339a;
        h1Var.getClass();
        t0 t0Var = new t0();
        h1Var.b(new m1(h1Var, t0Var, 1));
        return (String) t0.v(t0Var.u(500L), String.class);
    }

    @Override // w4.r6
    public final long f() {
        h1 h1Var = this.f2339a;
        h1Var.getClass();
        t0 t0Var = new t0();
        h1Var.b(new m1(h1Var, t0Var, 3));
        Long l9 = (Long) t0.v(t0Var.u(500L), Long.class);
        if (l9 != null) {
            return l9.longValue();
        }
        long jNanoTime = System.nanoTime();
        h1Var.f2911b.getClass();
        long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
        int i9 = h1Var.f2914e + 1;
        h1Var.f2914e = i9;
        return jNextLong + ((long) i9);
    }

    @Override // w4.r6
    public final String g() {
        h1 h1Var = this.f2339a;
        h1Var.getClass();
        t0 t0Var = new t0();
        h1Var.b(new m1(h1Var, t0Var, 4));
        return (String) t0.v(t0Var.u(500L), String.class);
    }

    @Override // w4.r6
    public final void h(String str, String str2, Bundle bundle) {
        h1 h1Var = this.f2339a;
        h1Var.getClass();
        h1Var.b(new q1(h1Var, str, str2, bundle));
    }

    @Override // w4.r6
    public final List i(String str, String str2) {
        h1 h1Var = this.f2339a;
        h1Var.getClass();
        t0 t0Var = new t0();
        h1Var.b(new i1(h1Var, str, str2, t0Var, 0));
        List list = (List) t0.v(t0Var.u(5000L), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    @Override // w4.r6
    public final void j(String str) {
        h1 h1Var = this.f2339a;
        h1Var.getClass();
        h1Var.b(new l1(h1Var, str, 1));
    }

    @Override // w4.r6
    public final Map k(String str, String str2, boolean z) {
        h1 h1Var = this.f2339a;
        h1Var.getClass();
        t0 t0Var = new t0();
        h1Var.b(new n1(h1Var, str, str2, z, t0Var));
        Bundle bundleU = t0Var.u(5000L);
        if (bundleU == null || bundleU.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap(bundleU.size());
        for (String str3 : bundleU.keySet()) {
            Object obj = bundleU.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    @Override // w4.r6
    public final String l() {
        h1 h1Var = this.f2339a;
        h1Var.getClass();
        t0 t0Var = new t0();
        h1Var.b(new m1(h1Var, t0Var, 0));
        return (String) t0.v(t0Var.u(50L), String.class);
    }

    @Override // w4.r6
    public final String m() {
        h1 h1Var = this.f2339a;
        h1Var.getClass();
        t0 t0Var = new t0();
        h1Var.b(new m1(h1Var, t0Var, 2));
        return (String) t0.v(t0Var.u(500L), String.class);
    }
}
