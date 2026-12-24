package w4;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.gms.internal.measurement.ia;
import com.google.android.gms.internal.measurement.k9;
import com.google.android.gms.internal.measurement.n9;
import com.google.android.gms.internal.measurement.p9;
import com.google.android.gms.internal.measurement.ua;
import com.google.android.gms.internal.measurement.x8;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class e6 extends o4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.g1 f9794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.r4 f9795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArraySet f9796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f9798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f9799h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9800i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PriorityQueue f9801j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a6 f9802k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicLong f9803l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f9804m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p5 f9805n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9806o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public m6 f9807p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.e5 f9808q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public m6 f9809r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final y3.z f9810s;

    public e6(o5 o5Var) {
        super(o5Var);
        this.f9796e = new CopyOnWriteArraySet();
        this.f9799h = new Object();
        this.f9800i = false;
        this.f9806o = true;
        this.f9810s = new y3.z(11, this);
        this.f9798g = new AtomicReference();
        this.f9802k = a6.f9685c;
        this.f9804m = -1L;
        this.f9803l = new AtomicLong(0L);
        this.f9805n = new p5(o5Var);
    }

    public static void M(e6 e6Var, a6 a6Var, long j5, boolean z, boolean z8) {
        e6Var.o();
        e6Var.v();
        a6 a6VarZ = e6Var.m().z();
        if (j5 <= e6Var.f9804m) {
            if (a6.h(a6VarZ.f9687b, a6Var.f9687b)) {
                e6Var.e().f10088l.c(a6Var, "Dropped out-of-date consent setting, proposed settings");
                return;
            }
        }
        x4 x4VarM = e6Var.m();
        x4VarM.o();
        int i9 = a6Var.f9687b;
        if (!x4VarM.s(i9)) {
            p4 p4VarE = e6Var.e();
            p4VarE.f10088l.c(Integer.valueOf(a6Var.f9687b), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor editorEdit = x4VarM.x().edit();
        editorEdit.putString("consent_settings", a6Var.p());
        editorEdit.putInt("consent_source", i9);
        editorEdit.apply();
        e6Var.f9804m = j5;
        e6Var.t().C(z);
        if (z8) {
            e6Var.t().z(new AtomicReference());
        }
    }

    public static void N(e6 e6Var, a6 a6Var, a6 a6Var2) {
        boolean z;
        z5 z5Var = z5.ANALYTICS_STORAGE;
        z5 z5Var2 = z5.AD_STORAGE;
        z5[] z5VarArr = {z5Var, z5Var2};
        a6Var.getClass();
        int i9 = 0;
        while (true) {
            if (i9 >= 2) {
                z = false;
                break;
            }
            z5 z5Var3 = z5VarArr[i9];
            if (!a6Var2.i(z5Var3) && a6Var.i(z5Var3)) {
                z = true;
                break;
            }
            i9++;
        }
        boolean zL = a6Var.l(a6Var2, z5Var, z5Var2);
        if (z || zL) {
            e6Var.p().A();
        }
    }

    public final void A(Bundle bundle, long j5) {
        q4.a.v(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            e().f10085i.d("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        q4.a.L0(bundle2, "app_id", String.class, null);
        q4.a.L0(bundle2, "origin", String.class, null);
        q4.a.L0(bundle2, "name", String.class, null);
        q4.a.L0(bundle2, "value", Object.class, null);
        q4.a.L0(bundle2, "trigger_event_name", String.class, null);
        q4.a.L0(bundle2, "trigger_timeout", Long.class, 0L);
        q4.a.L0(bundle2, "timed_out_event_name", String.class, null);
        q4.a.L0(bundle2, "timed_out_event_params", Bundle.class, null);
        q4.a.L0(bundle2, "triggered_event_name", String.class, null);
        q4.a.L0(bundle2, "triggered_event_params", Bundle.class, null);
        q4.a.L0(bundle2, "time_to_live", Long.class, 0L);
        q4.a.L0(bundle2, "expired_event_name", String.class, null);
        q4.a.L0(bundle2, "expired_event_params", Bundle.class, null);
        q4.a.r(bundle2.getString("name"));
        q4.a.r(bundle2.getString("origin"));
        q4.a.v(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j5);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (n().h0(string) != 0) {
            p4 p4VarE = e();
            p4VarE.f10082f.c(l().g(string), "Invalid conditional user property name");
            return;
        }
        if (n().s(obj, string) != 0) {
            p4 p4VarE2 = e();
            p4VarE2.f10082f.b(l().g(string), obj, "Invalid conditional user property value");
            return;
        }
        Object objN0 = n().n0(obj, string);
        if (objN0 == null) {
            p4 p4VarE3 = e();
            p4VarE3.f10082f.b(l().g(string), obj, "Unable to normalize conditional user property value");
            return;
        }
        q4.a.M0(bundle2, objN0);
        long j9 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j9 > 15552000000L || j9 < 1)) {
            p4 p4VarE4 = e();
            p4VarE4.f10082f.b(l().g(string), Long.valueOf(j9), "Invalid conditional user property timeout");
            return;
        }
        long j10 = bundle2.getLong("time_to_live");
        if (j10 <= 15552000000L && j10 >= 1) {
            f().x(new j6(this, bundle2, 1));
            return;
        }
        p4 p4VarE5 = e();
        p4VarE5.f10082f.b(l().g(string), Long.valueOf(j10), "Invalid conditional user property time to live");
    }

    public final void B(Boolean bool, boolean z) {
        o();
        v();
        e().f10089m.c(bool, "Setting app measurement enabled (FE)");
        x4 x4VarM = m();
        x4VarM.o();
        SharedPreferences.Editor editorEdit = x4VarM.x().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
        if (z) {
            x4 x4VarM2 = m();
            x4VarM2.o();
            SharedPreferences.Editor editorEdit2 = x4VarM2.x().edit();
            if (bool != null) {
                editorEdit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit2.remove("measurement_enabled_from_api");
            }
            editorEdit2.apply();
        }
        o5 o5Var = (o5) this.f7062a;
        j5 j5Var = o5Var.f10050j;
        o5.i(j5Var);
        j5Var.o();
        if (o5Var.D || !(bool == null || bool.booleanValue())) {
            V();
        }
    }

    public final void C(String str) {
        this.f9798g.set(str);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x013a  */
    public final void D(String str, String str2, long j5, Bundle bundle, boolean z, boolean z8, boolean z9, String str3) {
        boolean z10;
        String str4;
        boolean zB;
        long j9;
        int i9;
        boolean z11;
        boolean z12;
        Bundle[] bundleArr;
        Object[] array;
        int i10;
        q4.a.r(str);
        q4.a.v(bundle);
        o();
        v();
        Object obj = this.f7062a;
        o5 o5Var = (o5) obj;
        if (!o5Var.j()) {
            e().f10089m.d("Event not sent since app measurement is disabled");
            return;
        }
        List list = p().f9968i;
        if (list != null && !list.contains(str2)) {
            e().f10089m.b(str2, str, "Dropping non-safelisted event. event name, origin");
            return;
        }
        String str5 = null;
        if (!this.f9797f) {
            this.f9797f = true;
            try {
                try {
                    (!((o5) obj).f10045e ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, b().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, b());
                } catch (Exception e9) {
                    e().f10085i.c(e9, "Failed to invoke Tag Manager's initialize() method");
                }
            } catch (ClassNotFoundException unused) {
                e().f10088l.d("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2)) {
            if (bundle.containsKey("gclid")) {
                String string = bundle.getString("gclid");
                ((p4.b) g()).getClass();
                G("auto", "_lgclid", string, System.currentTimeMillis());
            }
            p9.a();
            if (k().A(str5, y.S0) && bundle.containsKey("gbraid")) {
                String string2 = bundle.getString("gbraid");
                ((p4.b) g()).getClass();
                G("auto", "_gbraid", string2, System.currentTimeMillis());
            }
        } else {
            str5 = null;
        }
        if (z) {
            z10 = false;
            if (!g8.f9846j[0].equals(str2)) {
                n().G(bundle, m().z.s());
            }
        } else {
            z10 = false;
        }
        y3.z zVar = this.f9810s;
        if (!z9 && !"_iap".equals(str2)) {
            g8 g8Var = o5Var.f10052l;
            o5.h(g8Var);
            if (!g8Var.p0("event", str2)) {
                i10 = 2;
            } else if (!g8Var.c0("event", c6.f9723e, c6.f9724f, str2)) {
                i10 = 13;
            } else if (g8Var.Y("event", str2, 40)) {
                i10 = 0;
            } else {
                i10 = 2;
            }
            if (i10 != 0) {
                e().f10084h.c(l().b(str2), "Invalid public event name. Event will not be logged (FE)");
                o5Var.s();
                String strC = g8.C(40, true, str2);
                int length = str2 != null ? str2.length() : 0;
                o5Var.s();
                g8.S(zVar, null, i10, "_ev", strC, length);
                return;
            }
        }
        v6 v6VarZ = s().z(z10);
        if (v6VarZ != null && !bundle.containsKey("_sc")) {
            v6VarZ.f10248d = true;
        }
        g8.R(v6VarZ, bundle, z && !z9);
        boolean zEquals = "am".equals(str);
        boolean zU0 = g8.u0(str2);
        if (z && this.f9795d != null && !zU0 && !zEquals) {
            e().f10089m.b(l().b(str2), l().a(bundle), "Passing event to registered event handler (FE)");
            q4.a.v(this.f9795d);
            com.google.android.gms.internal.measurement.r4 r4Var = this.f9795d;
            r4Var.getClass();
            try {
                com.google.android.gms.internal.measurement.z0 z0Var = (com.google.android.gms.internal.measurement.z0) ((com.google.android.gms.internal.measurement.x0) r4Var.f3123t);
                Parcel parcelT = z0Var.t();
                parcelT.writeString(str);
                parcelT.writeString(str2);
                com.google.android.gms.internal.measurement.g0.c(parcelT, bundle);
                parcelT.writeLong(j5);
                z0Var.x(parcelT, 1);
                return;
            } catch (RemoteException e10) {
                o5 o5Var2 = ((AppMeasurementDynamiteService) r4Var.f3124u).f3252a;
                if (o5Var2 != null) {
                    p4 p4Var = o5Var2.f10049i;
                    o5.i(p4Var);
                    p4Var.f10085i.c(e10, "Event interceptor threw exception");
                    return;
                }
                return;
            }
        }
        if (o5Var.k()) {
            int iT = n().t(str2);
            if (iT != 0) {
                e().f10084h.c(l().b(str2), "Invalid event name. Event will not be logged (FE)");
                n();
                String strC2 = g8.C(40, true, str2);
                int length2 = str2 != null ? str2.length() : 0;
                o5Var.s();
                g8.S(zVar, str3, iT, "_ev", strC2, length2);
                return;
            }
            Bundle bundleZ = n().z(str2, bundle, Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si")), z9);
            q4.a.v(bundleZ);
            if (s().z(z10) == null || !"_ae".equals(str2)) {
                str4 = "_o";
            } else {
                n7 n7Var = u().f9930f;
                ((p4.b) n7Var.f10031d.g()).getClass();
                str4 = "_o";
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j10 = jElapsedRealtime - n7Var.f10029b;
                n7Var.f10029b = jElapsedRealtime;
                if (j10 > 0) {
                    n().F(bundleZ, j10);
                }
            }
            if (!"auto".equals(str) && "_ssr".equals(str2)) {
                g8 g8VarN = n();
                String string3 = bundleZ.getString("_ffr");
                int i11 = p4.d.f7084a;
                if (string3 == null || string3.trim().isEmpty()) {
                    string3 = str5;
                } else if (string3 != null) {
                    string3 = string3.trim();
                }
                if (Objects.equals(string3, g8VarN.m().f10300w.f())) {
                    g8VarN.e().f10089m.d("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                g8VarN.m().f10300w.g(string3);
            } else if ("_ae".equals(str2)) {
                String strF = n().m().f10300w.f();
                if (!TextUtils.isEmpty(strF)) {
                    bundleZ.putString("_ffr", strF);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleZ);
            if (k().A(str5, y.K0)) {
                j7 j7VarU = u();
                j7VarU.o();
                zB = j7VarU.f9928d;
            } else {
                zB = m().f10297t.b();
            }
            if (m().f10294q.a() > 0 && m().t(j5) && zB) {
                e().f10090n.d("Current session is expired, remove the session number, ID, and engagement time");
                ((p4.b) g()).getClass();
                j9 = 0;
                i9 = 0;
                G("auto", "_sid", null, System.currentTimeMillis());
                ((p4.b) g()).getClass();
                G("auto", "_sno", null, System.currentTimeMillis());
                ((p4.b) g()).getClass();
                G("auto", "_se", null, System.currentTimeMillis());
                m().f10295r.b(0L);
            } else {
                j9 = 0;
                i9 = 0;
            }
            if (bundleZ.getLong("extend_session", j9) == 1) {
                e().f10090n.d("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                j7 j7Var = o5Var.f10051k;
                o5.d(j7Var);
                j7Var.f9929e.w(true, j5);
            }
            ArrayList arrayList2 = new ArrayList(bundleZ.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                String str6 = (String) obj2;
                if (str6 != null) {
                    n();
                    Object obj3 = bundleZ.get(str6);
                    if (obj3 instanceof Bundle) {
                        Bundle[] bundleArr2 = new Bundle[1];
                        bundleArr2[i9] = (Bundle) obj3;
                        bundleArr = bundleArr2;
                    } else {
                        if (obj3 instanceof Parcelable[]) {
                            Parcelable[] parcelableArr = (Parcelable[]) obj3;
                            array = Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                        } else if (obj3 instanceof ArrayList) {
                            ArrayList arrayList3 = (ArrayList) obj3;
                            array = arrayList3.toArray(new Bundle[arrayList3.size()]);
                        } else {
                            bundleArr = null;
                        }
                        bundleArr = (Bundle[]) array;
                    }
                    if (bundleArr != null) {
                        bundleZ.putParcelableArray(str6, bundleArr);
                    }
                }
            }
            int i13 = 0;
            while (i13 < arrayList.size()) {
                Bundle bundleY = (Bundle) arrayList.get(i13);
                String str7 = i13 != 0 ? "_ep" : str2;
                String str8 = str4;
                bundleY.putString(str8, str);
                if (z8) {
                    bundleY = n().y(bundleY);
                }
                Bundle bundle2 = bundleY;
                Bundle bundle3 = bundle2;
                w wVar = new w(str7, new u(bundle2), str, j5);
                y6 y6VarT = t();
                y6VarT.getClass();
                y6VarT.o();
                y6VarT.v();
                k4 k4VarQ = y6VarT.q();
                k4VarQ.getClass();
                Parcel parcelObtain = Parcel.obtain();
                wVar.writeToParcel(parcelObtain, i9);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                if (bArrMarshall.length > 131072) {
                    k4VarQ.e().f10083g.d("Event is too long for local database. Sending event directly to service");
                    z12 = true;
                    z11 = false;
                } else {
                    z11 = k4VarQ.z(i9, bArrMarshall);
                    z12 = true;
                }
                y6VarT.y(new c7(y6VarT, y6VarT.K(z12), z11, wVar, str3));
                if (!zEquals) {
                    for (a aVar : this.f9796e) {
                        Bundle bundle4 = bundle3;
                        Bundle bundle5 = new Bundle(bundle4);
                        aVar.getClass();
                        try {
                            com.google.android.gms.internal.measurement.z0 z0Var2 = (com.google.android.gms.internal.measurement.z0) aVar.f9673a;
                            Parcel parcelT2 = z0Var2.t();
                            parcelT2.writeString(str);
                            parcelT2.writeString(str2);
                            com.google.android.gms.internal.measurement.g0.c(parcelT2, bundle5);
                            parcelT2.writeLong(j5);
                            z0Var2.x(parcelT2, 1);
                        } catch (RemoteException e11) {
                            o5 o5Var3 = aVar.f9674b.f3252a;
                            if (o5Var3 != null) {
                                p4 p4Var2 = o5Var3.f10049i;
                                o5.i(p4Var2);
                                p4Var2.f10085i.c(e11, "Event listener threw exception");
                            }
                        }
                        bundle3 = bundle4;
                    }
                }
                i13++;
                str4 = str8;
                i9 = 0;
            }
            if (s().z(false) == null || !"_ae".equals(str2)) {
                return;
            }
            j7 j7VarU2 = u();
            ((p4.b) g()).getClass();
            j7VarU2.f9930f.a(true, true, SystemClock.elapsedRealtime());
        }
    }

    public final void E(String str, String str2, Bundle bundle) {
        ((p4.b) g()).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        q4.a.r(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        f().x(new j6(this, bundle2, 2));
    }

    public final void F(String str, String str2, Bundle bundle, boolean z, boolean z8, long j5) {
        String strY;
        String str3 = str == null ? "app" : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (!Objects.equals(str2, "screen_view")) {
            boolean z9 = !z8 || this.f9795d == null || g8.u0(str2);
            Bundle bundle3 = new Bundle(bundle2);
            for (String str4 : bundle3.keySet()) {
                Object obj = bundle3.get(str4);
                if (obj instanceof Bundle) {
                    bundle3.putBundle(str4, new Bundle((Bundle) obj));
                } else if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    for (int i9 = 0; i9 < parcelableArr.length; i9++) {
                        if (parcelableArr[i9] instanceof Bundle) {
                            parcelableArr[i9] = new Bundle((Bundle) parcelableArr[i9]);
                        }
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        Object obj2 = list.get(i10);
                        if (obj2 instanceof Bundle) {
                            list.set(i10, new Bundle((Bundle) obj2));
                        }
                    }
                }
            }
            f().x(new l6(this, str3, str2, j5, bundle3, z8, z9, z));
            return;
        }
        w6 w6VarS = s();
        synchronized (w6VarS.f10274l) {
            try {
                if (w6VarS.f10273k) {
                    String string = bundle2.getString("screen_name");
                    if (string == null || (string.length() > 0 && string.length() <= w6VarS.k().q(null, false))) {
                        String string2 = bundle2.getString("screen_class");
                        if (string2 == null || (string2.length() > 0 && string2.length() <= w6VarS.k().q(null, false))) {
                            if (string2 == null) {
                                Activity activity = w6VarS.f10269g;
                                strY = activity != null ? w6VarS.y(activity.getClass()) : "Activity";
                            } else {
                                strY = string2;
                            }
                            v6 v6Var = w6VarS.f10265c;
                            if (w6VarS.f10270h && v6Var != null) {
                                w6VarS.f10270h = false;
                                boolean zEquals = Objects.equals(v6Var.f10246b, strY);
                                boolean zEquals2 = Objects.equals(v6Var.f10245a, string);
                                if (zEquals && zEquals2) {
                                    w6VarS.e().f10087k.d("Ignoring call to log screen view event with duplicate parameters.");
                                }
                            }
                            w6VarS.e().f10090n.b(string == null ? "null" : string, strY == null ? "null" : strY, "Logging screen view with name, class");
                            v6 v6Var2 = w6VarS.f10265c == null ? w6VarS.f10266d : w6VarS.f10265c;
                            v6 v6Var3 = new v6(string, strY, w6VarS.n().z0(), true, j5);
                            w6VarS.f10265c = v6Var3;
                            w6VarS.f10266d = v6Var2;
                            w6VarS.f10271i = v6Var3;
                            ((p4.b) w6VarS.g()).getClass();
                            w6VarS.f().x(new s5(w6VarS, bundle2, v6Var3, v6Var2, SystemClock.elapsedRealtime(), 2));
                            return;
                        }
                        w6VarS.e().f10087k.c(Integer.valueOf(string2.length()), "Invalid screen class length for screen view. Length");
                    } else {
                        w6VarS.e().f10087k.c(Integer.valueOf(string.length()), "Invalid screen name length for screen view. Length");
                    }
                } else {
                    w6VarS.e().f10087k.d("Cannot log screen view event when the app is in the background.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    public final void G(String str, String str2, Object obj, long j5) {
        String str3;
        Object obj2;
        q4.a.r(str);
        q4.a.r(str2);
        o();
        v();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    Long lValueOf = Long.valueOf("false".equals(str4.toLowerCase(Locale.ENGLISH)) ? 1L : 0L);
                    m().f10291n.g(lValueOf.longValue() == 1 ? "true" : "false");
                    obj2 = lValueOf;
                } else if (obj == null) {
                    m().f10291n.g("unset");
                    obj2 = obj;
                } else {
                    str3 = str2;
                    obj2 = obj;
                }
            } else if (obj == null) {
                m().f10291n.g("unset");
                obj2 = obj;
            } else {
                str3 = str2;
                obj2 = obj;
            }
            str3 = "_npa";
        } else {
            str3 = str2;
            obj2 = obj;
        }
        o5 o5Var = (o5) this.f7062a;
        if (!o5Var.j()) {
            e().f10090n.d("User property not set since app measurement is disabled");
            return;
        }
        if (o5Var.k()) {
            d8 d8Var = new d8(str3, str, j5, obj2);
            y6 y6VarT = t();
            y6VarT.o();
            y6VarT.v();
            k4 k4VarQ = y6VarT.q();
            k4VarQ.getClass();
            Parcel parcelObtain = Parcel.obtain();
            boolean z = false;
            d8Var.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                k4VarQ.e().f10083g.d("User property too long for local database. Sending directly to service");
            } else {
                z = k4VarQ.z(1, bArrMarshall);
            }
            y6VarT.y(new b7(y6VarT, y6VarT.K(true), z, d8Var));
        }
    }

    public final void H(String str, String str2, Object obj, boolean z, long j5) {
        int iH0;
        int length;
        String str3 = str == null ? "app" : str;
        g8 g8VarN = n();
        if (z) {
            iH0 = g8VarN.h0(str2);
        } else {
            iH0 = 6;
            if (g8VarN.p0("user property", str2)) {
                if (!g8VarN.c0("user property", c6.f9727i, null, str2)) {
                    iH0 = 15;
                } else if (g8VarN.Y("user property", str2, 24)) {
                    iH0 = 0;
                }
            }
        }
        y3.z zVar = this.f9810s;
        Object obj2 = this.f7062a;
        if (iH0 != 0) {
            n();
            String strC = g8.C(24, true, str2);
            length = str2 != null ? str2.length() : 0;
            ((o5) obj2).s();
            g8.S(zVar, null, iH0, "_ev", strC, length);
            return;
        }
        if (obj == null) {
            f().x(new s5(this, str3, str2, null, j5, 1));
            return;
        }
        int iS = n().s(obj, str2);
        if (iS == 0) {
            Object objN0 = n().n0(obj, str2);
            if (objN0 != null) {
                f().x(new s5(this, str3, str2, objN0, j5, 1));
                return;
            }
            return;
        }
        n();
        String strC2 = g8.C(24, true, str2);
        length = ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0;
        ((o5) obj2).s();
        g8.S(zVar, null, iS, "_ev", strC2, length);
    }

    public final void I(String str, String str2, String str3, boolean z) {
        ((p4.b) g()).getClass();
        H(str, str2, str3, z, System.currentTimeMillis());
    }

    public final void J(q qVar, boolean z) {
        j.j jVar = new j.j(this, 17, qVar);
        if (!z) {
            f().x(jVar);
        } else {
            o();
            jVar.run();
        }
    }

    public final void K(a6 a6Var) {
        o();
        boolean z = (a6Var.i(z5.ANALYTICS_STORAGE) && a6Var.i(z5.AD_STORAGE)) || t().G();
        o5 o5Var = (o5) this.f7062a;
        j5 j5Var = o5Var.f10050j;
        o5.i(j5Var);
        j5Var.o();
        if (z != o5Var.D) {
            o5 o5Var2 = (o5) this.f7062a;
            j5 j5Var2 = o5Var2.f10050j;
            o5.i(j5Var2);
            j5Var2.o();
            o5Var2.D = z;
            x4 x4VarM = m();
            x4VarM.o();
            Boolean boolValueOf = x4VarM.x().contains("measurement_enabled_from_api") ? Boolean.valueOf(x4VarM.x().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                B(Boolean.valueOf(z), false);
            }
        }
    }

    public final void L(a6 a6Var, long j5, boolean z) {
        a6 a6Var2;
        boolean z8;
        boolean zL;
        boolean z9;
        a6 a6VarK = a6Var;
        v();
        int i9 = a6VarK.f9687b;
        com.google.android.gms.internal.measurement.g8.a();
        if (k().A(null, y.Y0)) {
            if (i9 != -10) {
                y5 y5Var = (y5) a6VarK.f9686a.get(z5.AD_STORAGE);
                if (y5Var == null) {
                    y5Var = y5.f10369s;
                }
                y5 y5Var2 = y5.f10369s;
                if (y5Var == y5Var2) {
                    y5 y5Var3 = (y5) a6VarK.f9686a.get(z5.ANALYTICS_STORAGE);
                    if (y5Var3 == null) {
                        y5Var3 = y5Var2;
                    }
                    if (y5Var3 == y5Var2) {
                        e().f10087k.d("Ignoring empty consent settings");
                        return;
                    }
                }
            }
        } else if (i9 != -10 && a6Var.m() == null && a6Var.n() == null) {
            e().f10087k.d("Discarding empty consent settings");
            return;
        }
        synchronized (this.f9799h) {
            try {
                a6Var2 = this.f9802k;
                z8 = false;
                if (a6.h(i9, a6Var2.f9687b)) {
                    zL = a6Var.l(this.f9802k, (z5[]) a6VarK.f9686a.keySet().toArray(new z5[0]));
                    z5 z5Var = z5.ANALYTICS_STORAGE;
                    if (a6Var.i(z5Var) && !this.f9802k.i(z5Var)) {
                        z8 = true;
                    }
                    a6VarK = a6Var.k(this.f9802k);
                    this.f9802k = a6VarK;
                    z9 = z8;
                    z8 = true;
                } else {
                    zL = false;
                    z9 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z8) {
            e().f10088l.c(a6VarK, "Ignoring lower-priority consent settings, proposed settings");
            return;
        }
        long andIncrement = this.f9803l.getAndIncrement();
        if (zL) {
            C(null);
            p6 p6Var = new p6(this, a6VarK, j5, andIncrement, z9, a6Var2);
            if (!z) {
                f().y(p6Var);
                return;
            } else {
                o();
                p6Var.run();
                return;
            }
        }
        o6 o6Var = new o6(this, a6VarK, andIncrement, z9, a6Var2);
        if (z) {
            o();
            o6Var.run();
        } else if (i9 == 30 || i9 == -10) {
            f().y(o6Var);
        } else {
            f().x(o6Var);
        }
    }

    public final void O(boolean z, long j5) {
        o();
        v();
        e().f10089m.d("Resetting analytics data (FE)");
        j7 j7VarU = u();
        j7VarU.o();
        n7 n7Var = j7VarU.f9930f;
        n7Var.f10030c.a();
        n7Var.f10028a = 0L;
        n7Var.f10029b = 0L;
        ua.a();
        if (k().A(null, y.f10344r0)) {
            p().A();
        }
        boolean zJ = ((o5) this.f7062a).j();
        x4 x4VarM = m();
        x4VarM.f10284g.b(j5);
        if (!TextUtils.isEmpty(x4VarM.m().f10300w.f())) {
            x4VarM.f10300w.g(null);
        }
        ((n9) k9.f2989t.get()).getClass();
        f fVarK = x4VarM.k();
        h4 h4Var = y.f10334m0;
        if (fVarK.A(null, h4Var)) {
            x4VarM.f10294q.b(0L);
        }
        x4VarM.f10295r.b(0L);
        Boolean boolZ = x4VarM.k().z("firebase_analytics_collection_deactivated");
        if (boolZ == null || !boolZ.booleanValue()) {
            x4VarM.v(!zJ);
        }
        x4VarM.f10301x.g(null);
        x4VarM.f10302y.b(0L);
        x4VarM.z.y(null);
        if (z) {
            y6 y6VarT = t();
            y6VarT.o();
            y6VarT.v();
            u7 u7VarK = y6VarT.K(false);
            y6VarT.q().A();
            y6VarT.y(new a7(y6VarT, u7VarK, 0));
        }
        ((n9) k9.f2989t.get()).getClass();
        if (k().A(null, h4Var)) {
            u().f9929e.y();
        }
        this.f9806o = !zJ;
    }

    public final void P() {
        o();
        v();
        if (((o5) this.f7062a).k()) {
            Boolean boolZ = k().z("google_analytics_deferred_deep_link_enabled");
            int i9 = 1;
            if (boolZ != null && boolZ.booleanValue()) {
                e().f10089m.d("Deferred Deep Link feature enabled.");
                f().x(new n5(this, i9));
            }
            y6 y6VarT = t();
            y6VarT.o();
            y6VarT.v();
            u7 u7VarK = y6VarT.K(true);
            y6VarT.q().z(3, new byte[0]);
            y6VarT.y(new a7(y6VarT, u7VarK, i9));
            this.f9806o = false;
            x4 x4VarM = m();
            x4VarM.o();
            String string = x4VarM.x().getString("previous_os_version", null);
            ((o5) x4VarM.f7062a).o().p();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = x4VarM.x().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            ((o5) this.f7062a).o().p();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            W("auto", "_ou", bundle);
        }
    }

    public final void Q() {
        if (!(b().getApplicationContext() instanceof Application) || this.f9794c == null) {
            return;
        }
        ((Application) b().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f9794c);
    }

    public final void R() {
        ia.a();
        if (k().A(null, y.F0)) {
            if (f().z()) {
                e().f10082f.d("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (com.google.android.gms.internal.measurement.q0.f()) {
                e().f10082f.d("Cannot get trigger URIs from main thread");
                return;
            }
            v();
            e().f10090n.d("Getting trigger URIs (FE)");
            AtomicReference atomicReference = new AtomicReference();
            f().s(atomicReference, 5000L, "get trigger URIs", new h6(this, atomicReference, 0));
            List list = (List) atomicReference.get();
            if (list == null) {
                e().f10082f.d("Timed out waiting for get trigger URIs");
            } else {
                f().x(new j.j(this, list, 14));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x010d  */
    public final void S() {
        String string;
        int i9;
        int i10;
        int i11;
        String string2;
        int i12;
        Bundle bundle;
        int i13;
        int iB;
        o();
        e().f10089m.d("Handle tcf update.");
        SharedPreferences sharedPreferencesW = m().w();
        HashMap map = new HashMap();
        try {
            string = sharedPreferencesW.getString("IABTCF_VendorConsents", "\u0000");
        } catch (ClassCastException unused) {
            string = "\u0000";
        }
        if (!"\u0000".equals(string) && string.length() > 754) {
            map.put("GoogleConsent", String.valueOf(string.charAt(754)));
        }
        try {
            i9 = sharedPreferencesW.getInt("IABTCF_gdprApplies", -1);
        } catch (ClassCastException unused2) {
            i9 = -1;
        }
        if (i9 != -1) {
            map.put("gdprApplies", String.valueOf(i9));
        }
        try {
            i10 = sharedPreferencesW.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
        } catch (ClassCastException unused3) {
            i10 = -1;
        }
        if (i10 != -1) {
            map.put("EnableAdvertiserConsentMode", String.valueOf(i10));
        }
        try {
            i11 = sharedPreferencesW.getInt("IABTCF_PolicyVersion", -1);
        } catch (ClassCastException unused4) {
            i11 = -1;
        }
        if (i11 != -1) {
            map.put("PolicyVersion", String.valueOf(i11));
        }
        try {
            string2 = sharedPreferencesW.getString("IABTCF_PurposeConsents", "\u0000");
        } catch (ClassCastException unused5) {
            string2 = "\u0000";
        }
        if (!"\u0000".equals(string2)) {
            map.put("PurposeConsents", string2);
        }
        try {
            i12 = sharedPreferencesW.getInt("IABTCF_CmpSdkID", -1);
        } catch (ClassCastException unused6) {
            i12 = -1;
        }
        if (i12 != -1) {
            map.put("CmpSdkID", String.valueOf(i12));
        }
        p7 p7Var = new p7(map);
        e().f10090n.c(p7Var, "Tcf preferences read");
        x4 x4VarM = m();
        x4VarM.o();
        String string3 = x4VarM.x().getString("stored_tcf_param", "");
        String strA = p7Var.a();
        if (strA.equals(string3)) {
            return;
        }
        SharedPreferences.Editor editorEdit = x4VarM.x().edit();
        editorEdit.putString("stored_tcf_param", strA);
        editorEdit.apply();
        HashMap map2 = p7Var.f10099a;
        if ("1".equals(map2.get("GoogleConsent")) && "1".equals(map2.get("gdprApplies")) && "1".equals(map2.get("EnableAdvertiserConsentMode")) && (iB = p7Var.b()) >= 0) {
            String str = (String) map2.get("PurposeConsents");
            if (TextUtils.isEmpty(str)) {
                bundle = Bundle.EMPTY;
            } else {
                Bundle bundle2 = new Bundle();
                String str2 = "denied";
                if (str.length() > 0) {
                    bundle2.putString("ad_storage", str.charAt(0) == '1' ? "granted" : "denied");
                }
                if (str.length() > 3) {
                    bundle2.putString("ad_personalization", (str.charAt(2) == '1' && str.charAt(3) == '1') ? "granted" : "denied");
                }
                if (str.length() > 6 && iB >= 4) {
                    if (str.charAt(0) == '1' && str.charAt(6) == '1') {
                        str2 = "granted";
                    }
                    bundle2.putString("ad_user_data", str2);
                }
                bundle = bundle2;
            }
        } else {
            bundle = Bundle.EMPTY;
        }
        e().f10090n.c(bundle, "Consent generated from Tcf");
        if (bundle != Bundle.EMPTY) {
            ((p4.b) g()).getClass();
            z(bundle, -30, System.currentTimeMillis());
        }
        Bundle bundle3 = new Bundle();
        StringBuilder sb = new StringBuilder("1");
        try {
            String str3 = (String) map2.get("CmpSdkID");
            i13 = !TextUtils.isEmpty(str3) ? Integer.parseInt(str3) : -1;
        } catch (NumberFormatException unused7) {
            i13 = -1;
        }
        if (i13 < 0 || i13 > 4095) {
            sb.append("00");
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt((i13 >> 6) & 63));
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i13 & 63));
        }
        int iB2 = p7Var.b();
        if (iB2 < 0 || iB2 > 63) {
            sb.append("0");
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iB2));
        }
        int i14 = "1".equals(map2.get("gdprApplies")) ? 2 : 0;
        int i15 = i14 | 4;
        if ("1".equals(map2.get("EnableAdvertiserConsentMode"))) {
            i15 = i14 | 12;
        }
        sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i15));
        bundle3.putString("_tcfd", sb.toString());
        W("auto", "_tcf", bundle3);
    }

    public final void T() {
        q7 q7Var;
        p3.d dVarA0;
        o();
        if (U().isEmpty() || this.f9800i || (q7Var = (q7) U().poll()) == null || (dVarA0 = n().A0()) == null) {
            return;
        }
        this.f9800i = true;
        r4 r4Var = e().f10090n;
        String str = q7Var.f10113s;
        r4Var.c(str, "Registering trigger URI");
        z5.a aVarD = dVarA0.d(Uri.parse(str));
        if (aVarD == null) {
            this.f9800i = false;
            U().add(q7Var);
            return;
        }
        SparseArray sparseArrayY = m().y();
        sparseArrayY.put(q7Var.f10115u, Long.valueOf(q7Var.f10114t));
        x4 x4VarM = m();
        int[] iArr = new int[sparseArrayY.size()];
        long[] jArr = new long[sparseArrayY.size()];
        for (int i9 = 0; i9 < sparseArrayY.size(); i9++) {
            iArr[i9] = sparseArrayY.keyAt(i9);
            jArr[i9] = ((Long) sparseArrayY.valueAt(i9)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        x4VarM.f10292o.y(bundle);
        aVarD.a(new j.j(aVarD, new g4.b(12, this, q7Var), 27), new d4.e(this));
    }

    public final PriorityQueue U() {
        if (this.f9801j == null) {
            g6 g6Var = g6.f9842a;
            this.f9801j = s2.h.e(Comparator.comparing(g6.f9842a, f6.f9830a));
        }
        return this.f9801j;
    }

    public final void V() {
        o();
        String strF = m().f10291n.f();
        if (strF != null) {
            if ("unset".equals(strF)) {
                ((p4.b) g()).getClass();
                G("app", "_npa", null, System.currentTimeMillis());
            } else {
                Long lValueOf = Long.valueOf("true".equals(strF) ? 1L : 0L);
                ((p4.b) g()).getClass();
                G("app", "_npa", lValueOf, System.currentTimeMillis());
            }
        }
        int i9 = 2;
        if (!((o5) this.f7062a).j() || !this.f9806o) {
            e().f10089m.d("Updating Scion state (FE)");
            y6 y6VarT = t();
            y6VarT.o();
            y6VarT.v();
            y6VarT.y(new a7(y6VarT, y6VarT.K(true), i9));
            return;
        }
        e().f10089m.d("Recording app launch after enabling measurement for the first time (FE)");
        P();
        ((n9) k9.f2989t.get()).getClass();
        if (k().A(null, y.f10334m0)) {
            u().f9929e.y();
        }
        f().x(new n5(this, i9));
    }

    public final void W(String str, String str2, Bundle bundle) {
        o();
        ((p4.b) g()).getClass();
        y(System.currentTimeMillis(), bundle, str, str2);
    }

    @Override // w4.o4
    public final boolean x() {
        return false;
    }

    public final void y(long j5, Bundle bundle, String str, String str2) {
        o();
        D(str, str2, j5, bundle, true, this.f9795d == null || g8.u0(str2), true, null);
    }

    public final void z(Bundle bundle, int i9, long j5) {
        String string;
        Boolean bool;
        v();
        a6 a6Var = a6.f9685c;
        z5[] z5VarArr = b6.STORAGE.f9705s;
        int length = z5VarArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                string = null;
                break;
            }
            z5 z5Var = z5VarArr[i10];
            if (bundle.containsKey(z5Var.f10421s) && (string = bundle.getString(z5Var.f10421s)) != null) {
                if (string.equals("granted")) {
                    bool = Boolean.TRUE;
                } else {
                    bool = string.equals("denied") ? Boolean.FALSE : null;
                }
                if (bool == null) {
                    break;
                }
            }
            i10++;
        }
        if (string != null) {
            e().f10087k.c(string, "Ignoring invalid consent setting");
            e().f10087k.d("Valid consent values are 'granted', 'denied'");
        }
        a6 a6VarE = a6.e(i9, bundle);
        x8.a();
        if (!k().A(null, y.L0)) {
            L(a6VarE, j5, false);
            return;
        }
        if (a6VarE.s()) {
            L(a6VarE, j5, false);
        }
        q qVarB = q.b(i9, bundle);
        Iterator it = qVarB.f10105e.values().iterator();
        while (it.hasNext()) {
            if (((y5) it.next()) != y5.f10369s) {
                J(qVarB, false);
                break;
            }
        }
        Boolean boolA = q.a(bundle);
        if (boolA != null) {
            I(i9 == -30 ? "tcf" : "app", "allow_personalized_ads", boolA.toString(), false);
        }
    }
}
