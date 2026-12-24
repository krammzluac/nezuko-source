package w4;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class w6 extends o4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile v6 f10265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile v6 f10266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v6 f10267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f10268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Activity f10269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f10270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile v6 f10271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public v6 f10272j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10273k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f10274l;

    public w6(o5 o5Var) {
        super(o5Var);
        this.f10274l = new Object();
        this.f10268f = new ConcurrentHashMap();
    }

    public final void A(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!k().D() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f10268f.put(activity, new v6(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void B(Activity activity, v6 v6Var, boolean z) {
        v6 v6Var2;
        v6 v6Var3 = this.f10265c == null ? this.f10266d : this.f10265c;
        if (v6Var.f10246b == null) {
            v6Var2 = new v6(v6Var.f10245a, activity != null ? y(activity.getClass()) : null, v6Var.f10247c, v6Var.f10249e, v6Var.f10250f);
        } else {
            v6Var2 = v6Var;
        }
        this.f10266d = this.f10265c;
        this.f10265c = v6Var2;
        ((p4.b) g()).getClass();
        f().x(new o6(this, v6Var2, v6Var3, SystemClock.elapsedRealtime(), z));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0026  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ab  */
    public final void C(v6 v6Var, v6 v6Var2, long j5, boolean z, Bundle bundle) {
        boolean z8;
        long j9;
        o();
        boolean z9 = false;
        if (v6Var2 != null) {
            if (v6Var2.f10247c == v6Var.f10247c && Objects.equals(v6Var2.f10246b, v6Var.f10246b) && Objects.equals(v6Var2.f10245a, v6Var.f10245a)) {
                z8 = false;
            } else {
                z8 = true;
            }
        } else {
            z8 = true;
        }
        if (z && this.f10267e != null) {
            z9 = true;
        }
        if (z8) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            g8.R(v6Var, bundle2, true);
            if (v6Var2 != null) {
                String str = v6Var2.f10245a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = v6Var2.f10246b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", v6Var2.f10247c);
            }
            if (z9) {
                n7 n7Var = u().f9930f;
                long j10 = j5 - n7Var.f10029b;
                n7Var.f10029b = j5;
                if (j10 > 0) {
                    n().F(bundle2, j10);
                }
            }
            if (!k().D()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = v6Var.f10249e ? "app" : "auto";
            ((p4.b) g()).getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (v6Var.f10249e) {
                long j11 = v6Var.f10250f;
                if (j11 != 0) {
                    j9 = j11;
                } else {
                    j9 = jCurrentTimeMillis;
                }
            } else {
                j9 = jCurrentTimeMillis;
            }
            r().y(j9, bundle2, str3, "_vs");
        }
        if (z9) {
            D(this.f10267e, true, j5);
        }
        this.f10267e = v6Var;
        if (v6Var.f10249e) {
            this.f10272j = v6Var;
        }
        y6 y6VarT = t();
        y6VarT.o();
        y6VarT.v();
        y6VarT.y(new j.j(y6VarT, 20, v6Var));
    }

    public final void D(v6 v6Var, boolean z, long j5) {
        b bVarN = ((o5) this.f7062a).n();
        ((p4.b) g()).getClass();
        bVarN.v(SystemClock.elapsedRealtime());
        if (!u().f9930f.a(v6Var != null && v6Var.f10248d, z, j5) || v6Var == null) {
            return;
        }
        v6Var.f10248d = false;
    }

    public final v6 E(Activity activity) {
        q4.a.v(activity);
        v6 v6Var = (v6) this.f10268f.get(activity);
        if (v6Var == null) {
            v6 v6Var2 = new v6(null, y(activity.getClass()), n().z0());
            this.f10268f.put(activity, v6Var2);
            v6Var = v6Var2;
        }
        return this.f10271i != null ? this.f10271i : v6Var;
    }

    @Override // w4.o4
    public final boolean x() {
        return false;
    }

    public final String y(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        String str = strArrSplit.length > 0 ? strArrSplit[strArrSplit.length - 1] : "";
        return str.length() > k().q(null, false) ? str.substring(0, k().q(null, false)) : str;
    }

    public final v6 z(boolean z) {
        v();
        o();
        if (!z) {
            return this.f10267e;
        }
        v6 v6Var = this.f10267e;
        return v6Var != null ? v6Var : this.f10272j;
    }
}
