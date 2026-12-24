package w4;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends q1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o.b f9692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o.b f9693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9694d;

    public b(o5 o5Var) {
        q4.a.v(o5Var);
        this.f7062a = o5Var;
        this.f9693c = new o.b();
        this.f9692b = new o.b();
    }

    public final void A(long j5) {
        o.b bVar = this.f9692b;
        Iterator it = ((o.h) bVar.keySet()).iterator();
        while (it.hasNext()) {
            bVar.put((String) it.next(), Long.valueOf(j5));
        }
        if (bVar.isEmpty()) {
            return;
        }
        this.f9694d = j5;
    }

    public final void v(long j5) {
        v6 v6VarZ = s().z(false);
        o.b bVar = this.f9692b;
        for (String str : (o.h) bVar.keySet()) {
            y(str, j5 - ((Long) bVar.getOrDefault(str, null)).longValue(), v6VarZ);
        }
        if (!bVar.isEmpty()) {
            w(j5 - this.f9694d, v6VarZ);
        }
        A(j5);
    }

    public final void w(long j5, v6 v6Var) {
        if (v6Var == null) {
            e().f10090n.d("Not logging ad exposure. No active activity");
            return;
        }
        if (j5 < 1000) {
            p4 p4VarE = e();
            p4VarE.f10090n.c(Long.valueOf(j5), "Not logging ad exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j5);
            g8.R(v6Var, bundle, true);
            r().W("am", "_xa", bundle);
        }
    }

    public final void x(String str, long j5) {
        if (str == null || str.length() == 0) {
            e().f10082f.d("Ad unit id must be a non-empty string");
        } else {
            f().x(new t(this, str, j5, 1));
        }
    }

    public final void y(String str, long j5, v6 v6Var) {
        if (v6Var == null) {
            e().f10090n.d("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j5 < 1000) {
            p4 p4VarE = e();
            p4VarE.f10090n.c(Long.valueOf(j5), "Not logging ad unit exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j5);
            g8.R(v6Var, bundle, true);
            r().W("am", "_xu", bundle);
        }
    }

    public final void z(String str, long j5) {
        if (str == null || str.length() == 0) {
            e().f10082f.d("Ad unit id must be a non-empty string");
        } else {
            f().x(new t(this, str, j5, 0));
        }
    }
}
