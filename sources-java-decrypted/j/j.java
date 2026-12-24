package j;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import com.google.android.gms.internal.measurement.e5;
import com.google.android.gms.internal.measurement.gb;
import com.google.android.gms.internal.measurement.ia;
import com.google.android.gms.internal.measurement.jb;
import com.google.android.gms.internal.measurement.r4;
import com.google.android.gms.internal.measurement.sa;
import com.google.android.gms.internal.measurement.ta;
import com.google.android.gms.internal.measurement.x8;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import com.nezukosamp.launcher.UpdateService;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import w4.a5;
import w4.a6;
import w4.c5;
import w4.c6;
import w4.d6;
import w4.e6;
import w4.f7;
import w4.g8;
import w4.h4;
import w4.h8;
import w4.i4;
import w4.i7;
import w4.j5;
import w4.j7;
import w4.k4;
import w4.l4;
import w4.m6;
import w4.n5;
import w4.o5;
import w4.p4;
import w4.p5;
import w4.q5;
import w4.q7;
import w4.r7;
import w4.t6;
import w4.u7;
import w4.v6;
import w4.w4;
import w4.x4;
import w4.x5;
import w4.y5;
import w4.y6;
import w4.y7;
import w4.z5;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5374s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f5375t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f5376u;

    public /* synthetic */ j(Object obj, int i9, Object obj2) {
        this.f5374s = i9;
        this.f5376u = obj;
        this.f5375t = obj2;
    }

    private void a() {
        try {
            Method method = h2.i.f4804d;
            if (method != null) {
                method.invoke(this.f5375t, this.f5376u, Boolean.FALSE, "AppCompat recreation");
            } else {
                h2.i.f4805e.invoke(this.f5375t, this.f5376u, Boolean.FALSE);
            }
        } catch (RuntimeException e9) {
            if (e9.getClass() == RuntimeException.class && e9.getMessage() != null && e9.getMessage().startsWith("Unable to stop")) {
                throw e9;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
        }
    }

    private final void b() {
        synchronized (((x4.e) this.f5376u).f10579c) {
            try {
                Object obj = ((x4.e) this.f5376u).f10580d;
                if (((x4.b) obj) != null) {
                    q4.a.v(((x4.h) this.f5375t).a());
                    ((CountDownLatch) ((y3.z) ((x4.b) obj)).f10818t).countDown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0321  */
    /* JADX WARN: Code duplicated, block: B:226:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:321:0x0910  */
    /* JADX WARN: Code duplicated, block: B:323:0x0949  */
    /* JADX WARN: Code duplicated, block: B:325:0x0965  */
    /* JADX WARN: Code duplicated, block: B:326:0x0973  */
    /* JADX WARN: Code duplicated, block: B:329:0x0984  */
    /* JADX WARN: Code duplicated, block: B:347:0x0a4e  */
    /* JADX WARN: Code duplicated, block: B:352:0x0a5f  */
    /* JADX WARN: Code duplicated, block: B:357:0x0a70  */
    /* JADX WARN: Code duplicated, block: B:360:0x0a7a  */
    /* JADX WARN: Code duplicated, block: B:446:0x033a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        i.m mVar;
        a6 a6Var;
        Bundle bundle;
        a6 a6Var2;
        String strZ;
        String string;
        String str;
        Boolean boolValueOf;
        boolean zJ;
        SharedPreferences sharedPreferences;
        w4.f fVar;
        Boolean boolZ;
        Boolean boolZ2;
        w4.q qVar;
        boolean zA;
        Bundle bundle2;
        Boolean boolA;
        Bundle bundle3;
        Bundle bundle4;
        String str2;
        p4 p4VarE;
        String str3;
        Long lValueOf;
        r4 r4Var;
        long j5;
        String str4;
        String str5;
        String packageName;
        g4.b bVar;
        Throwable e9;
        boolean z = false;
        switch (this.f5374s) {
            case 0:
                i.o oVar = ((m) this.f5376u).f5407u;
                if (oVar != null && (mVar = oVar.f5081e) != null) {
                    mVar.b(oVar);
                }
                View view = (View) ((m) this.f5376u).z;
                if (view != null && view.getWindowToken() != null) {
                    h hVar = (h) this.f5375t;
                    if (hVar.b()) {
                        ((m) this.f5376u).K = (h) this.f5375t;
                    } else if (hVar.f5027f != null) {
                        hVar.d(0, 0, false, false);
                        ((m) this.f5376u).K = (h) this.f5375t;
                    }
                }
                ((m) this.f5376u).M = null;
                return;
            case 1:
                ((h2.h) this.f5375t).f4795s = this.f5376u;
                return;
            case 2:
                ((Application) this.f5375t).unregisterActivityLifecycleCallbacks((h2.h) this.f5376u);
                return;
            case 3:
                a();
                return;
            case 4:
                androidx.fragment.app.t0.a((ArrayList) this.f5375t, 4);
                return;
            case 5:
                ((androidx.fragment.app.f1) this.f5375t).c();
                return;
            case 6:
                b4.f fVar2 = ((b4.e) this.f5376u).f2328i;
                if (fVar2 != null) {
                    fVar2.onKeyEvent((b4.j) this.f5375t);
                    return;
                }
                return;
            case 7:
                b4.f fVar3 = ((b4.e) this.f5376u).f2328i;
                if (fVar3 != null) {
                    fVar3.onMotionEvent((b4.k) this.f5375t);
                    return;
                }
                return;
            case NezukoMenu.$stable /* 8 */:
                b4.f fVar4 = ((b4.e) this.f5376u).f2328i;
                if (fVar4 != null) {
                    fVar4.onStateEvent((b4.l) this.f5375t);
                    return;
                }
                return;
            case 9:
                try {
                    ((d4.f) this.f5376u).getClass();
                    Process.setThreadPriority(10);
                    break;
                } catch (Throwable unused) {
                }
                ((Runnable) this.f5375t).run();
                return;
            case 10:
                q0.d dVar = ((h4.b) this.f5376u).f4830k;
                if (dVar != null) {
                    b1.b bVar2 = (b1.b) this.f5375t;
                    UpdateService updateService = (UpdateService) dVar.f7343w;
                    updateService.f3555x = false;
                    updateService.f3556y.add((x6.a) ((ArrayList) dVar.f7341u).get(((j7.q) dVar.f7342v).f5713s));
                    UpdateService updateService2 = (UpdateService) dVar.f7343w;
                    updateService2.A++;
                    updateService2.z -= ((x6.a) dVar.f7340t).f10600c;
                    String strA = r6."UpdateService";
                    StringBuilder sb = new StringBuilder();
                    sb.append(r6."onError. ServerError = ");
                    sb.append(bVar2 != null ? Boolean.valueOf(bVar2.f2147a) : null);
                    sb.append(r6.". ConnectionError = ");
                    sb.append(bVar2 != null ? Boolean.valueOf(bVar2.f2148b) : null);
                    Log.d(strA, sb.toString());
                }
                h4.b bVar3 = (h4.b) this.f5376u;
                bVar3.f4829j = null;
                bVar3.f4830k = null;
                ((Map) g4.b.t().f4640t).remove(Integer.valueOf(bVar3.f4831l));
                return;
            case 11:
                ((x5) this.f5375t).a();
                if (com.google.android.gms.internal.measurement.q0.f()) {
                    ((x5) this.f5375t).f().x(this);
                    return;
                }
                boolean z8 = ((w4.o) this.f5376u).f10035c != 0;
                ((w4.o) this.f5376u).f10035c = 0L;
                if (z8) {
                    ((w4.o) this.f5376u).c();
                    return;
                }
                return;
            case 12:
                o5 o5Var = (o5) this.f5376u;
                d6 d6Var = (d6) this.f5375t;
                j5 j5Var = o5Var.f10050j;
                o5.i(j5Var);
                j5Var.o();
                w4.s sVar = new w4.s(o5Var);
                sVar.q();
                o5Var.f10062v = sVar;
                long j9 = d6Var.f9752f;
                l4 l4Var = new l4(o5Var);
                l4Var.f9974o = 0L;
                l4Var.f9975p = null;
                l4Var.f9967h = j9;
                l4Var.w();
                o5Var.f10063w = l4Var;
                k4 k4Var = new k4(o5Var);
                k4Var.w();
                o5Var.f10060t = k4Var;
                y6 y6Var = new y6(o5Var);
                y6Var.w();
                o5Var.f10061u = y6Var;
                g8 g8Var = o5Var.f10052l;
                if (g8Var.f10264b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                g8Var.g0();
                ((o5) g8Var.f7062a).G.incrementAndGet();
                g8Var.f10264b = true;
                x4 x4Var = o5Var.f10048h;
                if (x4Var.f10264b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                x4Var.u();
                ((o5) x4Var.f7062a).G.incrementAndGet();
                x4Var.f10264b = true;
                l4 l4Var2 = o5Var.f10063w;
                if (l4Var2.f10040b) {
                    throw new IllegalStateException("Can't initialize twice");
                }
                l4Var2.B();
                ((o5) l4Var2.f7062a).G.incrementAndGet();
                l4Var2.f10040b = true;
                p4 p4Var = o5Var.f10049i;
                o5.i(p4Var);
                w4.r4 r4Var2 = p4Var.f10088l;
                r4Var2.c(87000L, "App measurement initialized, version");
                o5.i(p4Var);
                r4Var2.d("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                String strY = l4Var.y();
                if (TextUtils.isEmpty(o5Var.f10042b)) {
                    if (g8Var.q0(strY, o5Var.f10047g.f9820c)) {
                        o5.i(p4Var);
                        str2 = "Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.";
                    } else {
                        o5.i(p4Var);
                        str2 = "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strY;
                    }
                    r4Var2.d(str2);
                }
                o5.i(p4Var);
                p4Var.f10089m.d("Debug-level message logging enabled");
                int i9 = o5Var.E;
                AtomicInteger atomicInteger = o5Var.G;
                if (i9 != atomicInteger.get()) {
                    o5.i(p4Var);
                    p4Var.f10082f.b(Integer.valueOf(o5Var.E), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                }
                o5Var.f10064x = true;
                o5 o5Var2 = (o5) this.f5376u;
                com.google.android.gms.internal.measurement.d1 d1Var = ((d6) this.f5375t).f9753g;
                j5 j5Var2 = o5Var2.f10050j;
                o5.i(j5Var2);
                j5Var2.o();
                ia.a();
                h4 h4Var = w4.y.F0;
                w4.f fVar5 = o5Var2.f10047g;
                boolean zA2 = fVar5.A(null, h4Var);
                g8 g8Var2 = o5Var2.f10052l;
                if (zA2) {
                    o5.h(g8Var2);
                    g8Var2.o();
                    if (g8Var2.v0() == 1) {
                        g8Var2.o();
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        d.y yVar = new d.y((o5) g8Var2.f7062a);
                        Context contextB = g8Var2.b();
                        Object obj = i2.h.f5223a;
                        if (q4.a.b0()) {
                            i2.g.a(contextB, yVar, intentFilter, null, null, 2);
                        } else if (Build.VERSION.SDK_INT >= 26) {
                            i2.f.a(contextB, yVar, intentFilter, null, null, 2);
                        } else {
                            contextB.registerReceiver(yVar, intentFilter, null, null);
                        }
                        g8Var2.e().f10089m.d("Registered app receiver");
                    }
                }
                x4 x4Var2 = o5Var2.f10048h;
                o5.h(x4Var2);
                a6 a6VarZ = x4Var2.z();
                com.google.android.gms.internal.measurement.g8.a();
                h4 h4Var2 = w4.y.Y0;
                boolean zA3 = fVar5.A(null, h4Var2);
                z5 z5Var = z5.ANALYTICS_STORAGE;
                y5 y5Var = y5.f10369s;
                long j10 = o5Var2.H;
                e6 e6Var = o5Var2.f10056p;
                g8 g8Var3 = g8Var2;
                int i10 = a6VarZ.f9687b;
                if (zA3) {
                    y5 y5VarX = fVar5.x("google_analytics_default_allow_ad_storage");
                    y5 y5VarX2 = fVar5.x("google_analytics_default_allow_analytics_storage");
                    if (!(y5VarX == y5Var && y5VarX2 == y5Var) && x4Var2.s(-10)) {
                        EnumMap enumMap = new EnumMap(z5.class);
                        enumMap.put(z5.AD_STORAGE, y5VarX);
                        enumMap.put(z5Var, y5VarX2);
                        a6Var = new a6(enumMap, -10);
                    } else if (!TextUtils.isEmpty(o5Var2.p().z()) && (i10 == 0 || i10 == 30 || i10 == 10 || i10 == 30 || i10 == 30 || i10 == 40)) {
                        o5.d(e6Var);
                        a6Var2 = new a6(null, null, -10);
                        e6Var.L(a6Var2, j10, false);
                        a6Var = null;
                    } else if (!TextUtils.isEmpty(o5Var2.p().z()) || d1Var == null || (bundle4 = d1Var.f2794y) == null || !x4Var2.s(30)) {
                        a6Var = null;
                    } else {
                        a6Var = a6.e(30, bundle4);
                        if (!a6Var.s()) {
                            a6Var = null;
                        }
                    }
                } else {
                    Boolean boolZ3 = fVar5.z("google_analytics_default_allow_ad_storage");
                    Boolean boolZ4 = fVar5.z("google_analytics_default_allow_analytics_storage");
                    if (!(boolZ3 == null && boolZ4 == null) && x4Var2.s(-10)) {
                        a6Var = new a6(boolZ3, boolZ4, -10);
                    } else if (!TextUtils.isEmpty(o5Var2.p().z()) && (i10 == 0 || i10 == 30 || i10 == 10 || i10 == 30 || i10 == 30 || i10 == 40)) {
                        o5.d(e6Var);
                        a6Var2 = new a6(null, null, -10);
                        e6Var.L(a6Var2, j10, false);
                        a6Var = null;
                    } else if (!TextUtils.isEmpty(o5Var2.p().z()) || d1Var == null || (bundle = d1Var.f2794y) == null || !x4Var2.s(30)) {
                        a6Var = null;
                    } else {
                        a6Var = a6.e(30, bundle);
                        if (!a6Var.s()) {
                            a6Var = null;
                        }
                    }
                }
                if (a6Var != null) {
                    o5.d(e6Var);
                    e6Var.L(a6Var, j10, fVar5.A(null, w4.y.f10312b1));
                } else {
                    a6Var = a6VarZ;
                }
                o5.d(e6Var);
                e6Var.K(a6Var);
                x8.a();
                if (fVar5.A(null, w4.y.L0)) {
                    x4Var2.o();
                    int i11 = w4.q.c(x4Var2.x().getString("dma_consent_settings", null)).f10101a;
                    com.google.android.gms.internal.measurement.g8.a();
                    if (fVar5.A(null, h4Var2)) {
                        y5 y5VarX3 = fVar5.x("google_analytics_default_allow_ad_user_data");
                        if (y5VarX3 != y5Var && a6.h(-10, i11)) {
                            o5.d(e6Var);
                            EnumMap enumMap2 = new EnumMap(z5.class);
                            enumMap2.put(z5.AD_USER_DATA, y5VarX3);
                            e6Var.J(new w4.q(enumMap2, -10, (Boolean) null, (String) null), fVar5.A(null, w4.y.f10312b1));
                        }
                    } else {
                        Boolean boolZ5 = fVar5.z("google_analytics_default_allow_ad_user_data");
                        if (boolZ5 != null && a6.h(-10, i11)) {
                            o5.d(e6Var);
                            qVar = new w4.q(boolZ5, -10, (Boolean) null, (String) null);
                            zA = fVar5.A(null, w4.y.f10312b1);
                        }
                        e6Var.J(qVar, zA);
                    }
                    if (TextUtils.isEmpty(o5Var2.p().z()) || !(i11 == 0 || i11 == 30)) {
                        if (TextUtils.isEmpty(o5Var2.p().z()) && d1Var != null && (bundle3 = d1Var.f2794y) != null && a6.h(30, i11)) {
                            w4.q qVarB = w4.q.b(30, bundle3);
                            Iterator it = qVarB.f10105e.values().iterator();
                            while (it.hasNext()) {
                                if (((y5) it.next()) != y5.f10369s) {
                                    o5.d(e6Var);
                                    e6Var.J(qVarB, fVar5.A(null, w4.y.f10312b1));
                                }
                            }
                        }
                        if (TextUtils.isEmpty(o5Var2.p().z()) && d1Var != null && (bundle2 = d1Var.f2794y) != null && x4Var2.f10291n.f() == null && (boolA = w4.q.a(bundle2)) != null) {
                            o5.d(e6Var);
                            e6Var.I(d1Var.f2792w, "allow_personalized_ads", boolA.toString(), false);
                        }
                    } else {
                        o5.d(e6Var);
                        qVar = new w4.q((Boolean) null, -10, (Boolean) null, (String) null);
                        zA = fVar5.A(null, w4.y.f10312b1);
                        e6Var.J(qVar, zA);
                    }
                }
                ((jb) gb.f2905t.get()).getClass();
                boolean zA4 = fVar5.A(null, w4.y.V0);
                p4 p4Var2 = o5Var2.f10049i;
                if (zA4 && ((boolZ2 = fVar5.z("google_analytics_tcf_data_enabled")) == null || boolZ2.booleanValue())) {
                    o5.i(p4Var2);
                    p4Var2.f10089m.d("TCF client enabled.");
                    o5.d(e6Var);
                    e6Var.o();
                    e6Var.e().f10089m.d("Register tcfPrefChangeListener.");
                    if (e6Var.f9808q == null) {
                        e6Var.f9809r = new m6(e6Var, (o5) e6Var.f7062a, 0);
                        e6Var.f9808q = new e5(1, e6Var);
                    }
                    e6Var.m().w().registerOnSharedPreferenceChangeListener(e6Var.f9808q);
                    o5.d(e6Var);
                    e6Var.S();
                }
                a5 a5Var = x4Var2.f10284g;
                if (a5Var.a() == 0) {
                    o5.i(p4Var2);
                    p4Var2.f10090n.c(Long.valueOf(j10), "Persisting first open");
                    a5Var.b(j10);
                }
                o5.d(e6Var);
                p5 p5Var = e6Var.f9805n;
                if (p5Var.c() && p5Var.d()) {
                    x4 x4Var3 = p5Var.f10091a.f10048h;
                    o5.h(x4Var3);
                    x4Var3.f10301x.g(null);
                }
                if (o5Var2.k()) {
                    g8Var3 = g8Var3;
                    boolean zIsEmpty = TextUtils.isEmpty(o5Var2.p().z());
                    a0.a0 a0Var = x4Var2.f10285h;
                    if (zIsEmpty) {
                        l4 l4VarP = o5Var2.p();
                        l4VarP.v();
                        if (!TextUtils.isEmpty(l4VarP.f9972m)) {
                            o5Var2.s();
                            strZ = o5Var2.p().z();
                            x4Var2.o();
                            string = x4Var2.x().getString("gmp_app_id", null);
                            l4 l4VarP2 = o5Var2.p();
                            l4VarP2.v();
                            str = l4VarP2.f9972m;
                            x4Var2.o();
                            if (g8.a0(strZ, string, str, x4Var2.x().getString("admob_app_id", null))) {
                                o5.i(p4Var2);
                                p4Var2.f10088l.d("Rechecking which service to use due to a GMP App Id change");
                                x4Var2.o();
                                x4Var2.o();
                                if (x4Var2.x().contains("measurement_enabled")) {
                                    boolValueOf = Boolean.valueOf(x4Var2.x().getBoolean("measurement_enabled", true));
                                } else {
                                    boolValueOf = null;
                                }
                                SharedPreferences.Editor editorEdit = x4Var2.x().edit();
                                editorEdit.clear();
                                editorEdit.apply();
                                if (boolValueOf != null) {
                                    x4Var2.o();
                                    SharedPreferences.Editor editorEdit2 = x4Var2.x().edit();
                                    editorEdit2.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit2.apply();
                                }
                                o5.d(o5Var2.f10060t);
                                o5Var2.f10060t.A();
                                o5Var2.f10061u.E();
                                o5Var2.f10061u.D();
                                a5Var.b(j10);
                                a0Var.g(null);
                            }
                            String strZ2 = o5Var2.p().z();
                            x4Var2.o();
                            SharedPreferences.Editor editorEdit3 = x4Var2.x().edit();
                            editorEdit3.putString("gmp_app_id", strZ2);
                            editorEdit3.apply();
                            l4 l4VarP3 = o5Var2.p();
                            l4VarP3.v();
                            String str6 = l4VarP3.f9972m;
                            x4Var2.o();
                            SharedPreferences.Editor editorEdit4 = x4Var2.x().edit();
                            editorEdit4.putString("admob_app_id", str6);
                            editorEdit4.apply();
                        }
                    } else {
                        o5Var2.s();
                        strZ = o5Var2.p().z();
                        x4Var2.o();
                        string = x4Var2.x().getString("gmp_app_id", null);
                        l4 l4VarP4 = o5Var2.p();
                        l4VarP4.v();
                        str = l4VarP4.f9972m;
                        x4Var2.o();
                        if (g8.a0(strZ, string, str, x4Var2.x().getString("admob_app_id", null))) {
                            o5.i(p4Var2);
                            p4Var2.f10088l.d("Rechecking which service to use due to a GMP App Id change");
                            x4Var2.o();
                            x4Var2.o();
                            if (x4Var2.x().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(x4Var2.x().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit5 = x4Var2.x().edit();
                            editorEdit5.clear();
                            editorEdit5.apply();
                            if (boolValueOf != null) {
                                x4Var2.o();
                                SharedPreferences.Editor editorEdit6 = x4Var2.x().edit();
                                editorEdit6.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit6.apply();
                            }
                            o5.d(o5Var2.f10060t);
                            o5Var2.f10060t.A();
                            o5Var2.f10061u.E();
                            o5Var2.f10061u.D();
                            a5Var.b(j10);
                            a0Var.g(null);
                        }
                        String strZ3 = o5Var2.p().z();
                        x4Var2.o();
                        SharedPreferences.Editor editorEdit7 = x4Var2.x().edit();
                        editorEdit7.putString("gmp_app_id", strZ3);
                        editorEdit7.apply();
                        l4 l4VarP5 = o5Var2.p();
                        l4VarP5.v();
                        String str7 = l4VarP5.f9972m;
                        x4Var2.o();
                        SharedPreferences.Editor editorEdit8 = x4Var2.x().edit();
                        editorEdit8.putString("admob_app_id", str7);
                        editorEdit8.apply();
                    }
                    if (!x4Var2.z().i(z5Var)) {
                        a0Var.g(null);
                    }
                    o5.d(e6Var);
                    e6Var.C(a0Var.f());
                    o5.h(g8Var3);
                    try {
                        g8Var3.b().getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                    } catch (ClassNotFoundException unused2) {
                        a0.a0 a0Var2 = x4Var2.f10300w;
                        if (!TextUtils.isEmpty(a0Var2.f())) {
                            o5.i(p4Var2);
                            p4Var2.f10085i.d("Remote config removed with active feature rollouts");
                            a0Var2.g(null);
                        }
                    }
                    if (TextUtils.isEmpty(o5Var2.p().z())) {
                        l4 l4VarP6 = o5Var2.p();
                        l4VarP6.v();
                        if (TextUtils.isEmpty(l4VarP6.f9972m)) {
                            fVar = fVar5;
                        } else {
                            zJ = o5Var2.j();
                            sharedPreferences = x4Var2.f10280c;
                            if (sharedPreferences == null && sharedPreferences.contains("deferred_analytics_collection")) {
                                fVar = fVar5;
                            } else {
                                fVar = fVar5;
                                boolZ = fVar.z("firebase_analytics_collection_deactivated");
                                if (boolZ != null || !boolZ.booleanValue()) {
                                    x4Var2.v(!zJ);
                                }
                            }
                            if (zJ) {
                                o5.d(e6Var);
                                e6Var.P();
                            }
                            j7 j7Var = o5Var2.f10051k;
                            o5.d(j7Var);
                            j7Var.f9929e.y();
                            o5Var2.r().z(new AtomicReference());
                            y6 y6VarR = o5Var2.r();
                            Bundle bundleS = x4Var2.z.s();
                            y6VarR.o();
                            y6VarR.v();
                            y6VarR.y(new o2.a((Object) y6VarR, (Object) y6VarR.K(false), (Object) bundleS, 13));
                        }
                    } else {
                        zJ = o5Var2.j();
                        sharedPreferences = x4Var2.f10280c;
                        if (sharedPreferences == null) {
                            fVar = fVar5;
                            boolZ = fVar.z("firebase_analytics_collection_deactivated");
                            if (boolZ != null) {
                                x4Var2.v(!zJ);
                            } else {
                                x4Var2.v(!zJ);
                            }
                        } else {
                            fVar = fVar5;
                        }
                        if (zJ) {
                            o5.d(e6Var);
                            e6Var.P();
                        }
                        j7 j7Var2 = o5Var2.f10051k;
                        o5.d(j7Var2);
                        j7Var2.f9929e.y();
                        o5Var2.r().z(new AtomicReference());
                        y6 y6VarR2 = o5Var2.r();
                        Bundle bundleS2 = x4Var2.z.s();
                        y6VarR2.o();
                        y6VarR2.v();
                        y6VarR2.y(new o2.a((Object) y6VarR2, (Object) y6VarR2.K(false), (Object) bundleS2, 13));
                    }
                    break;
                } else {
                    if (o5Var2.j()) {
                        o5.h(g8Var3);
                        if (!g8Var3.r0("android.permission.INTERNET")) {
                            o5.i(p4Var2);
                            p4Var2.f10082f.d("App is missing INTERNET permission");
                        }
                        if (!g8Var3.r0("android.permission.ACCESS_NETWORK_STATE")) {
                            o5.i(p4Var2);
                            p4Var2.f10082f.d("App is missing ACCESS_NETWORK_STATE permission");
                        }
                        Context context = o5Var2.f10041a;
                        if (!q4.b.a(context).c() && !fVar5.E()) {
                            if (!g8.U(context)) {
                                o5.i(p4Var2);
                                p4Var2.f10082f.d("AppMeasurementReceiver not registered/enabled");
                            }
                            if (!g8.f0(context)) {
                                o5.i(p4Var2);
                                p4Var2.f10082f.d("AppMeasurementService not registered/enabled");
                            }
                        }
                        o5.i(p4Var2);
                        p4Var2.f10082f.d("Uploading is not possible. App measurement disabled");
                        g8Var3 = g8Var3;
                    }
                    fVar = fVar5;
                }
                ia.a();
                if (fVar.A(null, w4.y.F0)) {
                    o5.h(g8Var3);
                    g8Var3.o();
                    if (g8Var3.v0() == 1) {
                        o5.d(e6Var);
                        new Thread(new n5(e6Var, 0)).start();
                    }
                }
                x4Var2.f10293p.a(true);
                return;
            case 13:
                ((q5) this.f5376u).f10110a.W();
                if (((w4.e) this.f5375t).f9773u.b() == null) {
                    y7 y7Var = ((q5) this.f5376u).f10110a;
                    w4.e eVar = (w4.e) this.f5375t;
                    y7Var.getClass();
                    String str8 = eVar.f9771s;
                    q4.a.v(str8);
                    u7 u7VarJ = y7Var.J(str8);
                    if (u7VarJ != null) {
                        y7Var.t(eVar, u7VarJ);
                        return;
                    }
                    return;
                }
                y7 y7Var2 = ((q5) this.f5376u).f10110a;
                w4.e eVar2 = (w4.e) this.f5375t;
                y7Var2.getClass();
                String str9 = eVar2.f9771s;
                q4.a.v(str9);
                u7 u7VarJ2 = y7Var2.J(str9);
                if (u7VarJ2 != null) {
                    y7Var2.G(eVar2, u7VarJ2);
                    return;
                }
                return;
            case 14:
                e6 e6Var2 = (e6) this.f5375t;
                List<q7> list = (List) this.f5376u;
                e6Var2.o();
                if (Build.VERSION.SDK_INT >= 30) {
                    SparseArray sparseArrayY = e6Var2.m().y();
                    for (q7 q7Var : list) {
                        if (!sparseArrayY.contains(q7Var.f10115u) || ((Long) sparseArrayY.get(q7Var.f10115u)).longValue() < q7Var.f10114t) {
                            e6Var2.U().add(q7Var);
                        }
                    }
                    e6Var2.T();
                    return;
                }
                return;
            case 15:
                e6 e6Var3 = (e6) this.f5375t;
                String str10 = (String) this.f5376u;
                l4 l4VarP7 = e6Var3.p();
                String str11 = l4VarP7.f9975p;
                if (str11 != null && !str11.equals(str10)) {
                    z = true;
                }
                l4VarP7.f9975p = str10;
                if (z) {
                    e6Var3.p().A();
                    return;
                }
                return;
            case 16:
                j7 j7VarU = ((e6) this.f5376u).u();
                ((sa) ta.f3160t.get()).getClass();
                if (j7VarU.k().A(null, w4.y.f10356x0)) {
                    if (j7VarU.m().z().i(z5.ANALYTICS_STORAGE)) {
                        x4 x4VarM = j7VarU.m();
                        ((p4.b) j7VarU.g()).getClass();
                        lValueOf = (x4VarM.t(System.currentTimeMillis()) || j7VarU.m().f10295r.a() == 0) ? null : Long.valueOf(j7VarU.m().f10295r.a());
                    } else {
                        p4VarE = j7VarU.e();
                        str3 = "Analytics storage consent denied; will not get session id";
                    }
                    if (lValueOf == null) {
                        g8 g8Var4 = ((o5) ((e6) this.f5376u).f7062a).f10052l;
                        o5.h(g8Var4);
                        g8Var4.J((com.google.android.gms.internal.measurement.w0) this.f5375t, lValueOf.longValue());
                        return;
                    } else {
                        try {
                            ((com.google.android.gms.internal.measurement.w0) this.f5375t).c(null);
                            return;
                        } catch (RemoteException e10) {
                            p4 p4Var3 = ((o5) ((e6) this.f5376u).f7062a).f10049i;
                            o5.i(p4Var3);
                            p4Var3.f10082f.c(e10, "getSessionId failed with exception");
                            return;
                        }
                    }
                }
                p4VarE = j7VarU.e();
                str3 = "getSessionId has been disabled.";
                p4VarE.f10087k.d(str3);
                if (lValueOf == null) {
                    ((com.google.android.gms.internal.measurement.w0) this.f5375t).c(null);
                    return;
                }
                g8 g8Var5 = ((o5) ((e6) this.f5376u).f7062a).f10052l;
                o5.h(g8Var5);
                g8Var5.J((com.google.android.gms.internal.measurement.w0) this.f5375t, lValueOf.longValue());
                return;
            case 17:
                x4 x4VarM2 = ((e6) this.f5376u).m();
                w4.q qVar2 = (w4.q) this.f5375t;
                x4VarM2.o();
                x4VarM2.o();
                if (!a6.h(qVar2.f10101a, w4.q.c(x4VarM2.x().getString("dma_consent_settings", null)).f10101a)) {
                    ((e6) this.f5376u).e().f10088l.c(Integer.valueOf(((w4.q) this.f5375t).f10101a), "Lower precedence consent source ignored, proposed source");
                    return;
                }
                SharedPreferences.Editor editorEdit9 = x4VarM2.x().edit();
                editorEdit9.putString("dma_consent_settings", qVar2.f10102b);
                editorEdit9.apply();
                ((e6) this.f5376u).t().C(false);
                return;
            case 18:
                ((e6) this.f5376u).B((Boolean) this.f5375t, true);
                return;
            case 19:
                e6 e6Var4 = ((AppMeasurementDynamiteService) this.f5376u).f3252a.f10056p;
                o5.d(e6Var4);
                r4 r4Var3 = (r4) this.f5375t;
                e6Var4.o();
                e6Var4.v();
                if (r4Var3 != null && r4Var3 != (r4Var = e6Var4.f9795d)) {
                    q4.a.x("EventInterceptor already set.", r4Var == null);
                }
                e6Var4.f9795d = r4Var3;
                return;
            case 20:
                Object obj2 = this.f5376u;
                y6 y6Var2 = (y6) obj2;
                i4 i4Var = y6Var2.f10375d;
                if (i4Var == null) {
                    y6Var2.e().f10082f.d("Failed to send current screen to service");
                    return;
                }
                try {
                    Object obj3 = this.f5375t;
                    if (((v6) obj3) == null) {
                        j5 = 0;
                        str4 = null;
                        str5 = null;
                        packageName = ((y6) obj2).b().getPackageName();
                    } else {
                        j5 = ((v6) obj3).f10247c;
                        str4 = ((v6) obj3).f10245a;
                        str5 = ((v6) obj3).f10246b;
                        packageName = ((y6) obj2).b().getPackageName();
                    }
                    i4Var.l(j5, str4, str5, packageName);
                    ((y6) this.f5376u).J();
                    return;
                } catch (RemoteException e11) {
                    ((y6) this.f5376u).e().f10082f.c(e11, "Failed to send current screen to the service");
                    return;
                }
            case 21:
                y6 y6Var3 = ((f7) this.f5376u).f9833c;
                ComponentName componentName = (ComponentName) this.f5375t;
                y6Var3.o();
                if (y6Var3.f10375d != null) {
                    y6Var3.f10375d = null;
                    y6Var3.e().f10090n.c(componentName, "Disconnected from device MeasurementService");
                    y6Var3.o();
                    y6Var3.D();
                    return;
                }
                return;
            case 22:
                ((y7) this.f5375t).W();
                y7 y7Var3 = (y7) this.f5375t;
                Runnable runnable = (Runnable) this.f5376u;
                y7Var3.f().o();
                if (y7Var3.f10396p == null) {
                    y7Var3.f10396p = new ArrayList();
                }
                y7Var3.f10396p.add(runnable);
                ((y7) this.f5375t).Y();
                return;
            case 23:
                y7 y7Var4 = (y7) this.f5376u;
                y7Var4.f().o();
                y7Var4.f10391k = new c5(y7Var4);
                w4.l lVar = new w4.l(y7Var4);
                lVar.t();
                y7Var4.f10383c = lVar;
                w4.f fVarQ = y7Var4.Q();
                w4.e5 e5Var = y7Var4.f10381a;
                q4.a.v(e5Var);
                fVarQ.f9821d = e5Var;
                i7 i7Var = new i7(y7Var4);
                i7Var.t();
                y7Var4.f10389i = i7Var;
                h8 h8Var = new h8(y7Var4);
                h8Var.t();
                y7Var4.f10386f = h8Var;
                t6 t6Var = new t6(y7Var4);
                t6Var.t();
                y7Var4.f10388h = t6Var;
                r7 r7Var = new r7(y7Var4);
                r7Var.t();
                y7Var4.f10385e = r7Var;
                y7Var4.f10384d = new w4(y7Var4);
                if (y7Var4.f10398r != y7Var4.f10399s) {
                    y7Var4.e().f10082f.b(Integer.valueOf(y7Var4.f10398r), Integer.valueOf(y7Var4.f10399s), "Not all upload components initialized");
                }
                y7Var4.f10393m = true;
                y7 y7Var5 = (y7) this.f5376u;
                y7Var5.f().o();
                w4.l lVar2 = y7Var5.f10383c;
                y7.w(lVar2);
                lVar2.m0();
                if (y7Var5.f10389i.f9899g.a() == 0) {
                    a5 a5Var2 = y7Var5.f10389i.f9899g;
                    ((p4.b) y7Var5.g()).getClass();
                    a5Var2.b(System.currentTimeMillis());
                }
                y7Var5.D();
                return;
            case 24:
                b();
                return;
            case 25:
                synchronized (((x4.e) this.f5376u).f10579c) {
                    try {
                        Object obj4 = ((x4.e) this.f5376u).f10580d;
                        if (((x4.c) obj4) != null) {
                            ((x4.h) this.f5375t).b();
                            ((CountDownLatch) ((y3.z) ((x4.c) obj4)).f10818t).countDown();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 26:
                try {
                    ((x4.h) this.f5375t).e(((Callable) this.f5376u).call());
                    return;
                } catch (Exception e12) {
                    ((x4.h) this.f5375t).d(e12);
                    return;
                } catch (Throwable th2) {
                    ((x4.h) this.f5375t).d(new RuntimeException(th2));
                    return;
                }
            case 27:
                try {
                    c6.o((Future) this.f5375t);
                    g4.b bVar4 = (g4.b) this.f5376u;
                    e6 e6Var5 = (e6) bVar4.f4641u;
                    e6Var5.o();
                    e6Var5.f9800i = false;
                    e6Var5.T();
                    e6Var5.e().f10089m.c(((q7) bVar4.f4640t).f10113s, "registerTriggerAsync ran. uri");
                    return;
                } catch (Error e13) {
                    e9 = e13;
                    bVar = (g4.b) this.f5376u;
                    bVar.y(e9);
                    return;
                } catch (RuntimeException e14) {
                    e9 = e14;
                    bVar = (g4.b) this.f5376u;
                    bVar.y(e9);
                    return;
                } catch (ExecutionException e15) {
                    bVar = (g4.b) this.f5376u;
                    e9 = e15.getCause();
                    bVar.y(e9);
                    return;
                }
            default:
                ((s7.g) this.f5376u).x((s7.u) this.f5375t);
                return;
        }
    }

    public final String toString() {
        switch (this.f5374s) {
            case 27:
                x5.c cVar = new x5.c(j.class.getSimpleName());
                g4.b bVar = (g4.b) this.f5376u;
                d.e eVar = new d.e();
                cVar.f10589c.f3641v = eVar;
                cVar.f10589c = eVar;
                eVar.f3640u = bVar;
                return cVar.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ j(Object obj, Object obj2, int i9) {
        this.f5374s = i9;
        this.f5375t = obj;
        this.f5376u = obj2;
    }

    public j(y7 y7Var, Runnable runnable) {
        this.f5374s = 22;
        this.f5375t = y7Var;
        this.f5376u = runnable;
    }
}
