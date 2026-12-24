package w4;

import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.x8;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class o5 implements x5 {
    public static volatile o5 I;
    public volatile Boolean A;
    public final Boolean B;
    public final Boolean C;
    public volatile boolean D;
    public int E;
    public int F;
    public final long H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.q0 f10046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f10047g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x4 f10048h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p4 f10049i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j5 f10050j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j7 f10051k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g8 f10052l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m4 f10053m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p4.b f10054n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final w6 f10055o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e6 f10056p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b f10057q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final q6 f10058r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f10059s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public k4 f10060t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public y6 f10061u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public s f10062v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public l4 f10063w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Boolean f10065y;
    public long z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f10064x = false;
    public final AtomicInteger G = new AtomicInteger(0);

    public o5(d6 d6Var) {
        r4 r4Var;
        String str;
        Bundle bundle;
        boolean z = false;
        Context context = d6Var.f9747a;
        com.google.android.gms.internal.measurement.q0 q0Var = new com.google.android.gms.internal.measurement.q0();
        this.f10046f = q0Var;
        i8.l.f5263w = q0Var;
        this.f10041a = context;
        this.f10042b = d6Var.f9748b;
        this.f10043c = d6Var.f9749c;
        this.f10044d = d6Var.f9750d;
        this.f10045e = d6Var.f9754h;
        this.A = d6Var.f9751e;
        this.f10059s = d6Var.f9756j;
        int i9 = 1;
        this.D = true;
        com.google.android.gms.internal.measurement.d1 d1Var = d6Var.f9753g;
        if (d1Var != null && (bundle = d1Var.f2794y) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = d1Var.f2794y.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        if (com.google.android.gms.internal.measurement.v4.f3174h == null && context != null) {
            Object obj3 = com.google.android.gms.internal.measurement.v4.f3173g;
            synchronized (obj3) {
                try {
                    if (com.google.android.gms.internal.measurement.v4.f3174h == null) {
                        synchronized (obj3) {
                            try {
                                com.google.android.gms.internal.measurement.o4 o4Var = com.google.android.gms.internal.measurement.v4.f3174h;
                                Context applicationContext = context.getApplicationContext();
                                applicationContext = applicationContext == null ? context : applicationContext;
                                if (o4Var == null || o4Var.f3072a != applicationContext) {
                                    if (o4Var != null) {
                                        com.google.android.gms.internal.measurement.n4.d();
                                        com.google.android.gms.internal.measurement.f5.c();
                                        com.google.android.gms.internal.measurement.r4.m();
                                    }
                                    com.google.android.gms.internal.measurement.x4 x4Var = new com.google.android.gms.internal.measurement.x4();
                                    x4Var.f3207s = applicationContext;
                                    com.google.android.gms.internal.measurement.v4.f3174h = new com.google.android.gms.internal.measurement.o4(applicationContext, i8.d.L(x4Var));
                                    com.google.android.gms.internal.measurement.v4.f3176j.incrementAndGet();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f10054n = p4.b.f7079a;
        Long l9 = d6Var.f9755i;
        this.H = l9 != null ? l9.longValue() : System.currentTimeMillis();
        f fVar = new f();
        fVar.f7062a = this;
        fVar.f9821d = h.f9853a;
        this.f10047g = fVar;
        x4 x4Var2 = new x4(this);
        x4Var2.q();
        this.f10048h = x4Var2;
        p4 p4Var = new p4(this);
        p4Var.q();
        this.f10049i = p4Var;
        g8 g8Var = new g8(this);
        g8Var.q();
        this.f10052l = g8Var;
        p5 p5Var = new p5();
        p5Var.f10091a = this;
        this.f10053m = new m4(p5Var);
        this.f10057q = new b(this);
        w6 w6Var = new w6(this);
        w6Var.w();
        this.f10055o = w6Var;
        e6 e6Var = new e6(this);
        e6Var.w();
        this.f10056p = e6Var;
        j7 j7Var = new j7(this);
        j7Var.w();
        this.f10051k = j7Var;
        q6 q6Var = new q6(this);
        q6Var.q();
        this.f10058r = q6Var;
        j5 j5Var = new j5(this);
        j5Var.q();
        this.f10050j = j5Var;
        com.google.android.gms.internal.measurement.d1 d1Var2 = d6Var.f9753g;
        if (d1Var2 != null && d1Var2.f2789t != 0) {
            z = true;
        }
        boolean z8 = !z;
        if (context.getApplicationContext() instanceof Application) {
            d(e6Var);
            if (e6Var.b().getApplicationContext() instanceof Application) {
                Application application = (Application) e6Var.b().getApplicationContext();
                if (e6Var.f9794c == null) {
                    e6Var.f9794c = new com.google.android.gms.internal.measurement.g1(i9, e6Var);
                }
                if (z8) {
                    application.unregisterActivityLifecycleCallbacks(e6Var.f9794c);
                    application.registerActivityLifecycleCallbacks(e6Var.f9794c);
                    r4Var = e6Var.e().f10090n;
                    str = "Registered activity lifecycle callback";
                }
            }
            j5Var.x(new j.j(this, 12, d6Var));
        }
        i(p4Var);
        r4Var = p4Var.f10085i;
        str = "Application context is not an Application";
        r4Var.d(str);
        j5Var.x(new j.j(this, 12, d6Var));
    }

    public static o5 c(Context context, com.google.android.gms.internal.measurement.d1 d1Var, Long l9) {
        Bundle bundle;
        if (d1Var != null && (d1Var.f2792w == null || d1Var.f2793x == null)) {
            d1Var = new com.google.android.gms.internal.measurement.d1(d1Var.f2788s, d1Var.f2789t, d1Var.f2790u, d1Var.f2791v, null, null, d1Var.f2794y, null);
        }
        q4.a.v(context);
        q4.a.v(context.getApplicationContext());
        if (I == null) {
            synchronized (o5.class) {
                try {
                    if (I == null) {
                        I = new o5(new d6(context, d1Var, l9));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (d1Var != null && (bundle = d1Var.f2794y) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            q4.a.v(I);
            I.A = Boolean.valueOf(d1Var.f2794y.getBoolean("dataCollectionDefaultEnabled"));
        }
        q4.a.v(I);
        return I;
    }

    public static void d(o4 o4Var) {
        if (o4Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!o4Var.f10040b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(o4Var.getClass())));
        }
    }

    public static void h(w5 w5Var) {
        if (w5Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static void i(w5 w5Var) {
        if (w5Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!w5Var.f10264b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(w5Var.getClass())));
        }
    }

    @Override // w4.x5
    public final com.google.android.gms.internal.measurement.q0 a() {
        return this.f10046f;
    }

    @Override // w4.x5
    public final Context b() {
        return this.f10041a;
    }

    @Override // w4.x5
    public final p4 e() {
        p4 p4Var = this.f10049i;
        i(p4Var);
        return p4Var;
    }

    @Override // w4.x5
    public final j5 f() {
        j5 j5Var = this.f10050j;
        i(j5Var);
        return j5Var;
    }

    @Override // w4.x5
    public final p4.a g() {
        return this.f10054n;
    }

    public final boolean j() {
        return m() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    public final boolean k() {
        g8 g8Var;
        boolean z;
        boolean z8;
        Boolean boolValueOf;
        String strZ;
        l4 l4VarP;
        l4 l4VarP2;
        if (!this.f10064x) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        j5 j5Var = this.f10050j;
        i(j5Var);
        j5Var.o();
        Boolean bool = this.f10065y;
        p4.b bVar = this.f10054n;
        if (bool == null || this.z == 0) {
            bVar.getClass();
            this.z = SystemClock.elapsedRealtime();
            g8Var = this.f10052l;
            h(g8Var);
            z = true;
            if (g8Var.r0("android.permission.INTERNET") || !g8Var.r0("android.permission.ACCESS_NETWORK_STATE")) {
                z8 = false;
            } else {
                Context context = this.f10041a;
                if (q4.b.a(context).c() || this.f10047g.E() || (g8.U(context) && g8.f0(context))) {
                    z8 = true;
                } else {
                    z8 = false;
                }
            }
            boolValueOf = Boolean.valueOf(z8);
            this.f10065y = boolValueOf;
            if (boolValueOf.booleanValue()) {
                strZ = p().z();
                l4VarP = p();
                l4VarP.v();
                if (!g8Var.X(strZ, l4VarP.f9972m)) {
                    l4VarP2 = p();
                    l4VarP2.v();
                    if (TextUtils.isEmpty(l4VarP2.f9972m)) {
                        z = false;
                    }
                }
                this.f10065y = Boolean.valueOf(z);
            }
        } else if (!bool.booleanValue()) {
            bVar.getClass();
            if (Math.abs(SystemClock.elapsedRealtime() - this.z) > 1000) {
                bVar.getClass();
                this.z = SystemClock.elapsedRealtime();
                g8Var = this.f10052l;
                h(g8Var);
                z = true;
                if (g8Var.r0("android.permission.INTERNET")) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                boolValueOf = Boolean.valueOf(z8);
                this.f10065y = boolValueOf;
                if (boolValueOf.booleanValue()) {
                    strZ = p().z();
                    l4VarP = p();
                    l4VarP.v();
                    if (!g8Var.X(strZ, l4VarP.f9972m)) {
                        l4VarP2 = p();
                        l4VarP2.v();
                        if (TextUtils.isEmpty(l4VarP2.f9972m)) {
                            z = false;
                        }
                    }
                    this.f10065y = Boolean.valueOf(z);
                }
            }
        }
        return this.f10065y.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0166  */
    /* JADX WARN: Code duplicated, block: B:62:0x0169  */
    /* JADX WARN: Code duplicated, block: B:64:0x016c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0176  */
    /* JADX WARN: Code duplicated, block: B:69:0x017c  */
    /* JADX WARN: Code duplicated, block: B:70:0x017f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0195  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d6  */
    public final boolean l() {
        Pair pair;
        NetworkInfo activeNetworkInfo;
        k kVarJ;
        Bundle bundle;
        q qVarB;
        int i9;
        String str;
        int i10;
        boolean z;
        String str2;
        j5 j5Var = this.f10050j;
        i(j5Var);
        j5Var.o();
        q6 q6Var = this.f10058r;
        i(q6Var);
        i(q6Var);
        String strY = p().y();
        x4 x4Var = this.f10048h;
        h(x4Var);
        x4Var.o();
        if (x4Var.z().i(z5.AD_STORAGE)) {
            ((p4.b) x4Var.g()).getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (x4Var.f10286i == null || jElapsedRealtime >= x4Var.f10288k) {
                f fVarK = x4Var.k();
                fVarK.getClass();
                x4Var.f10288k = fVarK.v(strY, y.f10310b) + jElapsedRealtime;
                try {
                    d.j0 j0VarA = j4.a.a(x4Var.b());
                    x4Var.f10286i = "";
                    String str3 = (String) j0VarA.f3688u;
                    if (str3 != null) {
                        x4Var.f10286i = str3;
                    }
                    x4Var.f10287j = j0VarA.f3687t;
                } catch (Exception e9) {
                    x4Var.e().f10089m.c(e9, "Unable to get advertising id");
                    x4Var.f10286i = "";
                }
                pair = new Pair(x4Var.f10286i, Boolean.valueOf(x4Var.f10287j));
            } else {
                pair = new Pair(x4Var.f10286i, Boolean.valueOf(x4Var.f10287j));
            }
        } else {
            pair = new Pair("", Boolean.FALSE);
        }
        Pair pair2 = pair;
        f fVar = this.f10047g;
        Boolean boolZ = fVar.z("google_analytics_adid_collection_enabled");
        boolean z8 = boolZ == null || boolZ.booleanValue();
        p4 p4Var = this.f10049i;
        if (!z8 || ((Boolean) pair2.second).booleanValue() || TextUtils.isEmpty((CharSequence) pair2.first)) {
            i(p4Var);
            p4Var.f10089m.d("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return false;
        }
        i(q6Var);
        q6Var.p();
        ConnectivityManager connectivityManager = (ConnectivityManager) q6Var.b().getSystemService("connectivity");
        URL url = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
                activeNetworkInfo = null;
            }
        } else {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            i(p4Var);
            p4Var.f10085i.d("Network is not available for Deferred Deep Link request. Skipping");
            return false;
        }
        StringBuilder sb = new StringBuilder();
        x8.a();
        if (fVar.A(null, y.N0)) {
            y6 y6VarR = r();
            y6VarR.o();
            y6VarR.v();
            if (!y6VarR.H() || y6VarR.n().t0() >= 234200) {
                e6 e6Var = this.f10056p;
                d(e6Var);
                e6Var.o();
                y6 y6VarT = e6Var.t();
                y6VarT.o();
                y6VarT.v();
                i4 i4Var = y6VarT.f10375d;
                if (i4Var == null) {
                    y6VarT.D();
                    y6VarT.e().f10089m.d("Failed to get consents; not connected to service yet.");
                } else {
                    try {
                        kVarJ = i4Var.j(y6VarT.K(false));
                        y6VarT.J();
                    } catch (RemoteException e10) {
                        y6VarT.e().f10082f.c(e10, "Failed to get consents; remote exception");
                        kVarJ = null;
                    }
                    if (kVarJ != null) {
                        bundle = kVarJ.f9934s;
                    } else {
                        bundle = null;
                    }
                    if (bundle == null) {
                        int i11 = this.F;
                        this.F = i11 + 1;
                        z = i11 < 10;
                        i(p4Var);
                        if (z) {
                            str2 = "Retrying.";
                        } else {
                            str2 = "Skipping.";
                        }
                        p4Var.f10089m.c(Integer.valueOf(this.F), a2.a.o("Failed to retrieve DMA consent from the service, ", str2, " retryCount"));
                        return z;
                    }
                    a6 a6VarE = a6.e(100, bundle);
                    sb.append("&gcs=");
                    sb.append(a6VarE.o());
                    qVarB = q.b(100, bundle);
                    sb.append("&dma=");
                    if (qVarB.f10103c == Boolean.FALSE) {
                        i9 = 0;
                    } else {
                        i9 = 1;
                    }
                    sb.append(i9);
                    str = qVarB.f10104d;
                    if (!TextUtils.isEmpty(str)) {
                        sb.append("&dma_cps=");
                        sb.append(str);
                    }
                    if (q.a(bundle) == Boolean.TRUE) {
                        i10 = 0;
                    } else {
                        i10 = 1;
                    }
                    sb.append("&npa=");
                    sb.append(i10);
                    i(p4Var);
                    p4Var.f10090n.c(sb, "Consent query parameters to Bow");
                }
                kVarJ = null;
                if (kVarJ != null) {
                    bundle = kVarJ.f9934s;
                } else {
                    bundle = null;
                }
                if (bundle == null) {
                    int i12 = this.F;
                    this.F = i12 + 1;
                    if (i12 < 10) {
                    }
                    i(p4Var);
                    if (z) {
                        str2 = "Retrying.";
                    } else {
                        str2 = "Skipping.";
                    }
                    p4Var.f10089m.c(Integer.valueOf(this.F), a2.a.o("Failed to retrieve DMA consent from the service, ", str2, " retryCount"));
                    return z;
                }
                a6 a6VarE2 = a6.e(100, bundle);
                sb.append("&gcs=");
                sb.append(a6VarE2.o());
                qVarB = q.b(100, bundle);
                sb.append("&dma=");
                if (qVarB.f10103c == Boolean.FALSE) {
                    i9 = 0;
                } else {
                    i9 = 1;
                }
                sb.append(i9);
                str = qVarB.f10104d;
                if (!TextUtils.isEmpty(str)) {
                    sb.append("&dma_cps=");
                    sb.append(str);
                }
                if (q.a(bundle) == Boolean.TRUE) {
                    i10 = 0;
                } else {
                    i10 = 1;
                }
                sb.append("&npa=");
                sb.append(i10);
                i(p4Var);
                p4Var.f10090n.c(sb, "Consent query parameters to Bow");
            }
        }
        g8 g8Var = this.f10052l;
        h(g8Var);
        p();
        String str4 = (String) pair2.first;
        long jA = x4Var.f10299v.a() - 1;
        String string = sb.toString();
        try {
            q4.a.r(str4);
            q4.a.r(strY);
            String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 87000L, Integer.valueOf(g8Var.t0())), str4, strY, Long.valueOf(jA));
            if (strY.equals(g8Var.k().r("debug.deferred.deeplink"))) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            if (!string.isEmpty()) {
                if (string.charAt(0) != '&') {
                    strConcat = strConcat.concat("&");
                }
                strConcat = strConcat.concat(string);
            }
            url = new URL(strConcat);
        } catch (IllegalArgumentException e11) {
            e = e11;
            g8Var.e().f10082f.c(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
        } catch (MalformedURLException e12) {
            e = e12;
            g8Var.e().f10082f.c(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
        }
        if (url != null) {
            i(q6Var);
            p5 p5Var = new p5(this);
            q6Var.o();
            q6Var.p();
            q6Var.f().v(new s6(q6Var, strY, url, p5Var));
        }
        return false;
    }

    public final int m() {
        j5 j5Var = this.f10050j;
        i(j5Var);
        j5Var.o();
        Boolean boolZ = this.f10047g.z("firebase_analytics_collection_deactivated");
        if (boolZ != null && boolZ.booleanValue()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        j5 j5Var2 = this.f10050j;
        i(j5Var2);
        j5Var2.o();
        if (!this.D) {
            return 8;
        }
        x4 x4Var = this.f10048h;
        h(x4Var);
        x4Var.o();
        Boolean boolValueOf = x4Var.x().contains("measurement_enabled") ? Boolean.valueOf(x4Var.x().getBoolean("measurement_enabled", true)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue() ? 0 : 3;
        }
        Boolean boolZ2 = this.f10047g.z("firebase_analytics_collection_enabled");
        if (boolZ2 != null) {
            return boolZ2.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.B;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (this.A == null || this.A.booleanValue()) ? 0 : 7;
    }

    public final b n() {
        b bVar = this.f10057q;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("Component not created");
    }

    public final s o() {
        i(this.f10062v);
        return this.f10062v;
    }

    public final l4 p() {
        d(this.f10063w);
        return this.f10063w;
    }

    public final m4 q() {
        return this.f10053m;
    }

    public final y6 r() {
        d(this.f10061u);
        return this.f10061u;
    }

    public final void s() {
        h(this.f10052l);
    }
}
