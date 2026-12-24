package w4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.measurement.fb;
import com.google.android.gms.internal.measurement.w9;
import com.google.android.gms.internal.measurement.z9;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes.dex */
public final class g8 extends w5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f9845i = {"firebase_", "google_", "ga_"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f9846j = {"_err"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SecureRandom f9847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f9848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p3.d f9850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f9851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f9852h;

    public g8(o5 o5Var) {
        super(o5Var);
        this.f9852h = null;
        this.f9848d = new AtomicLong(0L);
    }

    public static Bundle A(List list) {
        Bundle bundle = new Bundle();
        if (list == null) {
            return bundle;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d8 d8Var = (d8) it.next();
            String str = d8Var.f9768w;
            String str2 = d8Var.f9765t;
            if (str != null) {
                bundle.putString(str2, str);
            } else {
                Long l9 = d8Var.f9767v;
                if (l9 != null) {
                    bundle.putLong(str2, l9.longValue());
                } else {
                    Double d9 = d8Var.f9770y;
                    if (d9 != null) {
                        bundle.putDouble(str2, d9.doubleValue());
                    }
                }
            }
        }
        return bundle;
    }

    public static String C(int i9, boolean z, String str) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i9) {
            return str;
        }
        if (z) {
            return a2.a.n(str.substring(0, str.offsetByCodePoints(0, i9)), "...");
        }
        return null;
    }

    public static MessageDigest C0() {
        for (int i9 = 0; i9 < 2; i9++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static void E(Bundle bundle, int i9, String str, Object obj) {
        if (k0(i9, bundle)) {
            bundle.putString("_ev", C(40, true, str));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    public static void R(v6 v6Var, Bundle bundle, boolean z) {
        if (bundle == null || v6Var == null || (bundle.containsKey("_sc") && !z)) {
            if (bundle != null && v6Var == null && z) {
                bundle.remove("_sn");
                bundle.remove("_sc");
                bundle.remove("_si");
                return;
            }
            return;
        }
        String str = v6Var.f10245a;
        if (str != null) {
            bundle.putString("_sn", str);
        } else {
            bundle.remove("_sn");
        }
        String str2 = v6Var.f10246b;
        if (str2 != null) {
            bundle.putString("_sc", str2);
        } else {
            bundle.remove("_sc");
        }
        bundle.putLong("_si", v6Var.f10247c);
    }

    public static void S(f8 f8Var, String str, int i9, String str2, String str3, int i10) {
        Bundle bundle = new Bundle();
        k0(i9, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i9 == 6 || i9 == 7 || i9 == 2) {
            bundle.putLong("_el", i10);
        }
        f8Var.a(str, "_err", bundle);
    }

    public static boolean U(Context context) {
        ActivityInfo receiverInfo;
        q4.a.v(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean V(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    public static boolean W(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    public static boolean a0(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            q4.a.v(str);
            return !str.equals(str2);
        }
        if (zIsEmpty && zIsEmpty2) {
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                return !TextUtils.isEmpty(str4);
            }
            return !str3.equals(str4);
        }
        if (zIsEmpty || !zIsEmpty2) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    public static boolean b0(String str, String[] strArr) {
        q4.a.v(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] d0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static boolean f0(Context context) {
        q4.a.v(context);
        return o0(context, Build.VERSION.SDK_INT >= 24 ? "com.google.android.gms.measurement.AppMeasurementJobService" : "com.google.android.gms.measurement.AppMeasurementService");
    }

    public static ArrayList j0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", eVar.f9771s);
            bundle.putString("origin", eVar.f9772t);
            bundle.putLong("creation_timestamp", eVar.f9774v);
            bundle.putString("name", eVar.f9773u.f9765t);
            Object objB = eVar.f9773u.b();
            q4.a.v(objB);
            q4.a.M0(bundle, objB);
            bundle.putBoolean("active", eVar.f9775w);
            String str = eVar.f9776x;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            w wVar = eVar.f9777y;
            if (wVar != null) {
                bundle.putString("timed_out_event_name", wVar.f10253s);
                u uVar = wVar.f10254t;
                if (uVar != null) {
                    bundle.putBundle("timed_out_event_params", uVar.d());
                }
            }
            bundle.putLong("trigger_timeout", eVar.z);
            w wVar2 = eVar.A;
            if (wVar2 != null) {
                bundle.putString("triggered_event_name", wVar2.f10253s);
                u uVar2 = wVar2.f10254t;
                if (uVar2 != null) {
                    bundle.putBundle("triggered_event_params", uVar2.d());
                }
            }
            bundle.putLong("triggered_timestamp", eVar.f9773u.f9766u);
            bundle.putLong("time_to_live", eVar.B);
            w wVar3 = eVar.C;
            if (wVar3 != null) {
                bundle.putString("expired_event_name", wVar3.f10253s);
                u uVar3 = wVar3.f10254t;
                if (uVar3 != null) {
                    bundle.putBundle("expired_event_params", uVar3.d());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean k0(int i9, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i9);
        return true;
    }

    public static boolean o0(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean s0(String str) {
        String str2 = (String) y.f10352v0.a(null);
        return str2.equals("*") || Arrays.asList(str2.split(",")).contains(str);
    }

    public static boolean u0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static long v(u uVar) {
        long length = 0;
        if (uVar == null) {
            return 0L;
        }
        Bundle bundle = uVar.f10204s;
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            Object obj = bundle.get(it.next());
            if (obj instanceof Parcelable[]) {
                length += (long) ((Parcelable[]) obj).length;
            }
        }
        return length;
    }

    public static long w(byte[] bArr) {
        q4.a.v(bArr);
        if (bArr.length <= 0) {
            throw new IllegalStateException();
        }
        int i9 = 0;
        long j5 = 0;
        for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
            j5 += (((long) bArr[length]) & 255) << i9;
            i9 += 8;
        }
        return j5;
    }

    public static boolean w0(String str) {
        q4.a.r(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static int y0(String str) {
        if ("_ldl".equals(str)) {
            return 2048;
        }
        if ("_id".equals(str)) {
            return 256;
        }
        return ("_lgclid".equals(str) || "_gbraid".equals(str)) ? 100 : 36;
    }

    public final p3.d A0() {
        if (this.f9850f == null) {
            Context contextB = b();
            v4.d.m(contextB, "context");
            StringBuilder sb = new StringBuilder("AdServicesInfo.version=");
            int i9 = Build.VERSION.SDK_INT;
            n3.a aVar = n3.a.f6683a;
            sb.append(i9 >= 30 ? aVar.a() : 0);
            Log.d("MeasurementManager", sb.toString());
            q3.b bVar = (i9 < 30 || aVar.a() < 5) ? null : new q3.b(contextB);
            this.f9850f = bVar != null ? new p3.d(bVar) : null;
        }
        return this.f9850f;
    }

    public final Object B(int i9, Object obj, boolean z, boolean z8) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return C(i9, z, String.valueOf(obj));
        }
        if (!z8 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleY = y((Bundle) parcelable);
                if (!bundleY.isEmpty()) {
                    arrayList.add(bundleY);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public final String B0() {
        byte[] bArr = new byte[16];
        D0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final w D(String str, Bundle bundle, String str2, long j5, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (t(str) != 0) {
            e().f10082f.c(l().g(str), "Invalid conditional property event name");
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle bundleZ = z(str, bundle2, Collections.singletonList("_o"), true);
        if (z) {
            bundleZ = y(bundleZ);
        }
        q4.a.v(bundleZ);
        return new w(str, new u(bundleZ), str2, j5);
    }

    public final SecureRandom D0() {
        o();
        if (this.f9847c == null) {
            this.f9847c = new SecureRandom();
        }
        return this.f9847c;
    }

    public final void F(Bundle bundle, long j5) {
        long j9 = bundle.getLong("_et");
        if (j9 != 0) {
            p4 p4VarE = e();
            p4VarE.f10085i.c(Long.valueOf(j9), "Params already contained engagement");
        }
        bundle.putLong("_et", j5 + j9);
    }

    public final void G(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                n().H(bundle, str, bundle2.get(str));
            }
        }
    }

    public final void H(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            e().f10087k.b(l().f(str), simpleName, "Not putting event parameter. Invalid value type. name, type");
        }
    }

    public final void I(com.google.android.gms.internal.measurement.w0 w0Var, int i9) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i9);
        try {
            w0Var.c(bundle);
        } catch (RemoteException e9) {
            p4 p4Var = ((o5) this.f7062a).f10049i;
            o5.i(p4Var);
            p4Var.f10085i.c(e9, "Error returning int value to wrapper");
        }
    }

    public final void J(com.google.android.gms.internal.measurement.w0 w0Var, long j5) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j5);
        try {
            w0Var.c(bundle);
        } catch (RemoteException e9) {
            p4 p4Var = ((o5) this.f7062a).f10049i;
            o5.i(p4Var);
            p4Var.f10085i.c(e9, "Error returning long value to wrapper");
        }
    }

    public final void K(com.google.android.gms.internal.measurement.w0 w0Var, Bundle bundle) {
        try {
            w0Var.c(bundle);
        } catch (RemoteException e9) {
            p4 p4Var = ((o5) this.f7062a).f10049i;
            o5.i(p4Var);
            p4Var.f10085i.c(e9, "Error returning bundle value to wrapper");
        }
    }

    public final void L(com.google.android.gms.internal.measurement.w0 w0Var, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            w0Var.c(bundle);
        } catch (RemoteException e9) {
            p4 p4Var = ((o5) this.f7062a).f10049i;
            o5.i(p4Var);
            p4Var.f10085i.c(e9, "Error returning bundle list to wrapper");
        }
    }

    public final void M(com.google.android.gms.internal.measurement.w0 w0Var, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            w0Var.c(bundle);
        } catch (RemoteException e9) {
            p4 p4Var = ((o5) this.f7062a).f10049i;
            o5.i(p4Var);
            p4Var.f10085i.c(e9, "Error returning boolean value to wrapper");
        }
    }

    public final void N(com.google.android.gms.internal.measurement.w0 w0Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            w0Var.c(bundle);
        } catch (RemoteException e9) {
            p4 p4Var = ((o5) this.f7062a).f10049i;
            o5.i(p4Var);
            p4Var.f10085i.c(e9, "Error returning byte array to wrapper");
        }
    }

    public final void O(String str, com.google.android.gms.internal.measurement.w0 w0Var) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            w0Var.c(bundle);
        } catch (RemoteException e9) {
            p4 p4Var = ((o5) this.f7062a).f10049i;
            o5.i(p4Var);
            p4Var.f10085i.c(e9, "Error returning string value to wrapper");
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    public final void P(String str, String str2, Bundle bundle, List list, boolean z) {
        int i9;
        int iU;
        String strB;
        String strA;
        r4 r4Var;
        String str3;
        if (bundle == null) {
            return;
        }
        f fVarK = k();
        fVarK.getClass();
        ((z9) w9.f3199t.get()).getClass();
        int i10 = (fVarK.k().A(null, y.B0) && fVarK.n().e0(231100000)) ? 35 : 0;
        int i11 = 0;
        for (String str4 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str4)) {
                int i12 = 14;
                if (z) {
                    i9 = 0;
                } else if (!p0("event param", str4)) {
                    i9 = 3;
                } else if (!c0("event param", null, null, str4)) {
                    i9 = 14;
                } else if (Y("event param", str4, 40)) {
                    i9 = 0;
                } else {
                    i9 = 3;
                }
                if (i9 == 0) {
                    if (!m0("event param", str4)) {
                        i12 = 3;
                    } else if (c0("event param", null, null, str4)) {
                        if (Y("event param", str4, 40)) {
                            i12 = 0;
                        } else {
                            i12 = 3;
                        }
                    }
                    i9 = i12;
                }
            } else {
                i9 = 0;
            }
            if (i9 != 0) {
                E(bundle, i9, str4, i9 == 3 ? str4 : null);
                bundle.remove(str4);
            } else {
                if (W(bundle.get(str4))) {
                    e().f10087k.e("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str4);
                    iU = 22;
                } else {
                    iU = u(str, str4, bundle.get(str4), bundle, list, z, false);
                }
                if (iU != 0 && !"_ev".equals(str4)) {
                    E(bundle, iU, str4, bundle.get(str4));
                    bundle.remove(str4);
                } else if (w0(str4) && !b0(str4, c6.f9722d)) {
                    int i13 = i11 + 1;
                    if (e0(231100000)) {
                        if (i13 > i10) {
                            ((z9) w9.f3199t.get()).getClass();
                            if (k().A(null, y.B0)) {
                                p4 p4VarE = e();
                                p4VarE.f10084h.b(l().b(str), l().a(bundle), a2.a.l("Item can't contain more than ", i10, " item-scoped custom params"));
                                k0(28, bundle);
                            } else {
                                p4 p4VarE2 = e();
                                strB = l().b(str);
                                strA = l().a(bundle);
                                r4Var = p4VarE2.f10084h;
                                str3 = "Item cannot contain custom parameters";
                            }
                            bundle.remove(str4);
                        }
                        i11 = i13;
                    } else {
                        p4 p4VarE3 = e();
                        strB = l().b(str);
                        strA = l().a(bundle);
                        r4Var = p4VarE3.f10084h;
                        str3 = "Item array not supported on client's version of Google Play Services (Android Only)";
                    }
                    r4Var.b(strB, strA, str3);
                    k0(23, bundle);
                    bundle.remove(str4);
                    i11 = i13;
                }
            }
        }
    }

    public final void Q(t4 t4Var, int i9) {
        int i10 = 0;
        for (String str : new TreeSet(((Bundle) t4Var.f10197e).keySet())) {
            if (w0(str) && (i10 = i10 + 1) > i9) {
                e().f10084h.b(l().b((String) t4Var.f10195c), l().a((Bundle) t4Var.f10197e), a2.a.l("Event can't contain more than ", i9, " params"));
                k0(5, (Bundle) t4Var.f10197e);
                ((Bundle) t4Var.f10197e).remove(str);
            }
        }
    }

    public final void T(Parcelable[] parcelableArr, int i9, boolean z) {
        int i10;
        q4.a.v(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i11 = 0;
            for (String str : new TreeSet(bundle.keySet())) {
                if (w0(str) && !b0(str, c6.f9722d) && (i11 = i11 + 1) > i9) {
                    if (z) {
                        e().f10084h.b(l().f(str), l().a(bundle), a2.a.l("Param can't contain more than ", i9, " item-scoped custom parameters"));
                        i10 = 28;
                    } else {
                        e().f10084h.b(l().f(str), l().a(bundle), "Param cannot contain item-scoped custom parameters");
                        i10 = 23;
                    }
                    k0(i10, bundle);
                    bundle.remove(str);
                }
            }
        }
    }

    public final boolean X(String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        Object obj = this.f7062a;
        if (!zIsEmpty) {
            q4.a.v(str);
            if (str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                return true;
            }
            if (TextUtils.isEmpty(((o5) obj).f10042b)) {
                p4 p4VarE = e();
                p4VarE.f10084h.c(p4.u(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
            }
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(((o5) obj).f10042b)) {
                e().f10084h.d("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        }
        q4.a.v(str2);
        if (str2.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
            return true;
        }
        p4 p4VarE2 = e();
        p4VarE2.f10084h.c(p4.u(str2), "Invalid admob_app_id. Analytics disabled.");
        return false;
    }

    public final boolean Y(String str, String str2, int i9) {
        if (str2 == null) {
            e().f10084h.c(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i9) {
            return true;
        }
        p4 p4VarE = e();
        p4VarE.f10084h.e("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i9), str2);
        return false;
    }

    public final boolean Z(String str, String str2, int i9, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String strValueOf = String.valueOf(obj);
            if (strValueOf.codePointCount(0, strValueOf.length()) > i9) {
                p4 p4VarE = e();
                p4VarE.f10087k.e("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(strValueOf.length()));
                return false;
            }
        }
        return true;
    }

    public final boolean c0(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            e().f10084h.c(str, "Name is required and can't be null. Type");
            return false;
        }
        String[] strArr3 = f9845i;
        for (int i9 = 0; i9 < 3; i9++) {
            if (str2.startsWith(strArr3[i9])) {
                e().f10084h.b(str, str2, "Name starts with reserved prefix. Type, name");
                return false;
            }
        }
        if (strArr == null || !b0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && b0(str2, strArr2)) {
            return true;
        }
        e().f10084h.b(str, str2, "Name is reserved. Type, name");
        return false;
    }

    public final boolean e0(int i9) {
        Boolean bool = ((o5) this.f7062a).r().f10376e;
        if (t0() < i9 / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }

    public final void g0() {
        o();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                e().f10085i.d("Utils falling back to Random for random id");
            }
        }
        this.f9848d.set(jNextLong);
    }

    public final int h0(String str) {
        if (!m0("user property", str)) {
            return 6;
        }
        if (c0("user property", c6.f9727i, null, str)) {
            return !Y("user property", str, 24) ? 6 : 0;
        }
        return 15;
    }

    public final Object i0(Object obj, String str) {
        if ("_ev".equals(str)) {
            return B(Math.max(k().q(null, false), 256), obj, true, true);
        }
        return B(u0(str) ? Math.max(k().q(null, false), 256) : k().q(null, false), obj, false, true);
    }

    public final boolean l0(Context context, String str) {
        p4 p4VarE;
        String str2;
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoB = q4.b.a(context).b(64, str);
            if (packageInfoB == null || (signatureArr = packageInfoB.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e9) {
            e = e9;
            p4VarE = e();
            str2 = "Package name not found";
            p4VarE.f10082f.c(e, str2);
            return true;
        } catch (CertificateException e10) {
            e = e10;
            p4VarE = e();
            str2 = "Error obtaining certificate";
            p4VarE.f10082f.c(e, str2);
            return true;
        }
    }

    public final boolean m0(String str, String str2) {
        if (str2 == null) {
            e().f10084h.c(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            e().f10084h.c(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt) && iCodePointAt != 95) {
            e().f10084h.b(str, str2, "Name must start with a letter or _ (underscore). Type, name");
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                e().f10084h.b(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final Object n0(Object obj, String str) {
        boolean zEquals = "_ldl".equals(str);
        int iY0 = y0(str);
        return zEquals ? B(iY0, obj, true, false) : B(iY0, obj, false, false);
    }

    public final boolean p0(String str, String str2) {
        if (str2 == null) {
            e().f10084h.c(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            e().f10084h.c(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            e().f10084h.b(str, str2, "Name must start with a letter. Type, name");
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                e().f10084h.b(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean q0(String str, String str2) {
        fb.a();
        if (k().A(null, y.f10350u0) && !TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return k().r("debug.firebase.analytics.app").equals(str);
    }

    @Override // w4.w5
    public final boolean r() {
        return true;
    }

    public final boolean r0(String str) {
        o();
        if (q4.b.a(b()).f4718a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        e().f10089m.c(str, "Permission not granted");
        return false;
    }

    public final int s(Object obj, String str) {
        return Z("_ldl".equals(str) ? "user property referrer" : "user property", str, y0(str), obj) ? 0 : 7;
    }

    public final int t(String str) {
        if (!m0("event", str)) {
            return 2;
        }
        if (c0("event", c6.f9723e, c6.f9724f, str)) {
            return !Y("event", str, 40) ? 2 : 0;
        }
        return 13;
    }

    public final int t0() {
        if (this.f9852h == null) {
            k4.d dVar = k4.d.f6083b;
            Context contextB = b();
            dVar.getClass();
            boolean z = k4.f.f6084a;
            int i9 = 0;
            try {
                i9 = contextB.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            }
            this.f9852h = Integer.valueOf(i9 / 1000);
        }
        return this.f9852h.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    public final int u(String str, String str2, Object obj, Bundle bundle, List list, boolean z, boolean z8) {
        int i9;
        Object obj2;
        r4 r4Var;
        String str3;
        int size;
        o();
        int i10 = 0;
        if (!W(obj)) {
            i9 = 0;
        } else {
            if (!z8) {
                return 21;
            }
            if (!b0(str2, c6.f9721c)) {
                return 20;
            }
            y6 y6VarR = ((o5) this.f7062a).r();
            y6VarR.o();
            y6VarR.v();
            if (y6VarR.H() && y6VarR.n().t0() < 200900) {
                return 25;
            }
            boolean z9 = obj instanceof Parcelable[];
            if (z9) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i9 = 0;
            }
            if (size > 200) {
                e().f10087k.e("Parameter array is too long; discarded. Value kind, name, array length", "param", str2, Integer.valueOf(size));
                if (z9) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str2, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str2, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
                i9 = 17;
            } else {
                i9 = 0;
            }
        }
        if (Z("param", str2, (u0(str) || u0(str2)) ? Math.max(k().q(null, false), 256) : k().q(null, false), obj)) {
            return i9;
        }
        if (!z8) {
            return 4;
        }
        if (obj instanceof Bundle) {
            P(str, str2, (Bundle) obj, list, z);
        } else if (obj instanceof Parcelable[]) {
            for (Parcelable parcelable : (Parcelable[]) obj) {
                if (!(parcelable instanceof Bundle)) {
                    p4 p4VarE = e();
                    obj2 = parcelable.getClass();
                    r4Var = p4VarE.f10087k;
                    str3 = "All Parcelable[] elements must be of type Bundle. Value type, name";
                    r4Var.b(obj2, str2, str3);
                    return 4;
                }
                P(str, str2, (Bundle) parcelable, list, z);
            }
        } else {
            if (!(obj instanceof ArrayList)) {
                return 4;
            }
            ArrayList arrayList2 = (ArrayList) obj;
            int size2 = arrayList2.size();
            while (i10 < size2) {
                Object obj3 = arrayList2.get(i10);
                int i11 = i10 + 1;
                if (!(obj3 instanceof Bundle)) {
                    p4 p4VarE2 = e();
                    obj2 = obj3 != null ? obj3.getClass() : "null";
                    r4Var = p4VarE2.f10087k;
                    str3 = "All ArrayList elements must be of type Bundle. Value type, name";
                    r4Var.b(obj2, str2, str3);
                    return 4;
                }
                P(str, str2, (Bundle) obj3, list, z);
                i10 = i11;
            }
        }
        return i9;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00dd  */
    public final long v0() {
        long j5;
        Integer num;
        Object e9;
        o();
        String strY = ((o5) this.f7062a).p().y();
        String str = (String) y.f10311b0.a(null);
        boolean z = true;
        if (!(str.equals("*") || Arrays.asList(str.split(",")).contains(strY))) {
            return 0L;
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 30) {
            j5 = 4;
        } else if (SdkExtensions.getExtensionVersion(30) < 4) {
            j5 = 8;
        } else {
            j5 = ((i9 < 30 || SdkExtensions.getExtensionVersion(30) <= 3) ? 0 : SdkExtensions.getExtensionVersion(1000000)) < ((Integer) y.W.a(null)).intValue() ? 16L : 0L;
        }
        if (!r0("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j5 |= 2;
        }
        if (j5 == 0) {
            if (this.f9851g == null) {
                p3.d dVarA0 = A0();
                if (dVarA0 == null) {
                    j5 |= 64;
                } else {
                    try {
                        num = (Integer) dVarA0.b().get(10000L, TimeUnit.MILLISECONDS);
                        if (num != null) {
                            try {
                                if (num.intValue() != 1) {
                                    z = false;
                                }
                                this.f9851g = Boolean.valueOf(z);
                            } catch (InterruptedException e10) {
                                e9 = e10;
                                e().f10085i.c(e9, "Measurement manager api exception");
                                this.f9851g = Boolean.FALSE;
                            } catch (CancellationException e11) {
                                e9 = e11;
                                e().f10085i.c(e9, "Measurement manager api exception");
                                this.f9851g = Boolean.FALSE;
                            } catch (ExecutionException e12) {
                                e9 = e12;
                                e().f10085i.c(e9, "Measurement manager api exception");
                                this.f9851g = Boolean.FALSE;
                            } catch (TimeoutException e13) {
                                e9 = e13;
                                e().f10085i.c(e9, "Measurement manager api exception");
                                this.f9851g = Boolean.FALSE;
                            }
                            e().f10090n.c(num, "Measurement manager api status result");
                            if (!this.f9851g.booleanValue()) {
                                j5 |= 64;
                            }
                        } else {
                            z = false;
                            this.f9851g = Boolean.valueOf(z);
                            e().f10090n.c(num, "Measurement manager api status result");
                            if (!this.f9851g.booleanValue()) {
                                j5 |= 64;
                            }
                        }
                    } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e14) {
                        num = null;
                        e9 = e14;
                    }
                }
            } else if (!this.f9851g.booleanValue()) {
                j5 |= 64;
            }
        }
        if (j5 == 0) {
            return 1L;
        }
        return j5;
    }

    public final Bundle x(Uri uri, boolean z, boolean z8) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter("gclid");
                queryParameter5 = z8 ? uri.getQueryParameter("gbraid") : null;
                queryParameter6 = uri.getQueryParameter("utm_id");
                queryParameter7 = uri.getQueryParameter("dclid");
                queryParameter8 = uri.getQueryParameter("srsltid");
                queryParameter9 = z ? uri.getQueryParameter("sfmc_id") : null;
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
                queryParameter5 = null;
                queryParameter6 = null;
                queryParameter7 = null;
                queryParameter8 = null;
                queryParameter9 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && ((!z8 || TextUtils.isEmpty(queryParameter5)) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && (!z || TextUtils.isEmpty(queryParameter9)))) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString("campaign", queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("source", queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("medium", queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("gclid", queryParameter4);
            }
            if (z8 && !TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("gbraid", queryParameter5);
            }
            String queryParameter10 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter10)) {
                bundle.putString("term", queryParameter10);
            }
            String queryParameter11 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter11)) {
                bundle.putString("content", queryParameter11);
            }
            String queryParameter12 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter12)) {
                bundle.putString("aclid", queryParameter12);
            }
            String queryParameter13 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter13)) {
                bundle.putString("cp1", queryParameter13);
            }
            String queryParameter14 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter14)) {
                bundle.putString("anid", queryParameter14);
            }
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("campaign_id", queryParameter6);
            }
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("dclid", queryParameter7);
            }
            String queryParameter15 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter15)) {
                bundle.putString("source_platform", queryParameter15);
            }
            String queryParameter16 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter16)) {
                bundle.putString("creative_format", queryParameter16);
            }
            String queryParameter17 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter17)) {
                bundle.putString("marketing_tactic", queryParameter17);
            }
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("srsltid", queryParameter8);
            }
            if (z && !TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("sfmc_id", queryParameter9);
            }
            return bundle;
        } catch (UnsupportedOperationException e9) {
            e().f10085i.c(e9, "Install referrer url isn't a hierarchical URI");
            return null;
        }
    }

    public final boolean x0(String str) {
        List<ResolveInfo> listQueryIntentActivities;
        return (TextUtils.isEmpty(str) || (listQueryIntentActivities = b().getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(str)), 0)) == null || listQueryIntentActivities.isEmpty()) ? false : true;
    }

    public final Bundle y(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objI0 = i0(bundle.get(str), str);
                if (objI0 == null) {
                    p4 p4VarE = e();
                    p4VarE.f10087k.c(l().f(str), "Param value can't be null");
                } else {
                    H(bundle2, str, objI0);
                }
            }
        }
        return bundle2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    public final Bundle z(String str, Bundle bundle, List list, boolean z) {
        int i9;
        boolean zB0 = b0(str, c6.f9726h);
        String[] strArr = null;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        int i10 = k().n().e0(201500000) ? 100 : 25;
        int i11 = 0;
        for (String str2 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str2)) {
                int i12 = 14;
                if (z) {
                    i9 = 0;
                } else if (!p0("event param", str2)) {
                    i9 = 3;
                } else if (!c0("event param", strArr, strArr, str2)) {
                    i9 = 14;
                } else if (Y("event param", str2, 40)) {
                    i9 = 0;
                } else {
                    i9 = 3;
                }
                if (i9 == 0) {
                    if (!m0("event param", str2)) {
                        i12 = 3;
                    } else if (c0("event param", strArr, strArr, str2)) {
                        if (Y("event param", str2, 40)) {
                            i12 = 0;
                        } else {
                            i12 = 3;
                        }
                    }
                    i9 = i12;
                }
            } else {
                i9 = 0;
            }
            if (i9 != 0) {
                E(bundle2, i9, str2, i9 == 3 ? str2 : strArr);
                bundle2.remove(str2);
            } else {
                int iU = u(str, str2, bundle.get(str2), bundle2, list, z, zB0);
                if (iU == 17) {
                    E(bundle2, iU, str2, Boolean.FALSE);
                } else if (iU != 0 && !"_ev".equals(str2)) {
                    E(bundle2, iU, iU == 21 ? str : str2, bundle.get(str2));
                    bundle2.remove(str2);
                }
                if (w0(str2)) {
                    int i13 = i11 + 1;
                    if (i13 > i10) {
                        e().f10084h.b(l().b(str), l().a(bundle), a2.a.l("Event can't contain more than ", i10, " params"));
                        k0(5, bundle2);
                        bundle2.remove(str2);
                    }
                    i11 = i13;
                }
            }
            strArr = null;
        }
        return bundle2;
    }

    public final long z0() {
        long andIncrement;
        long j5;
        if (this.f9848d.get() != 0) {
            synchronized (this.f9848d) {
                this.f9848d.compareAndSet(-1L, 1L);
                andIncrement = this.f9848d.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (this.f9848d) {
            long jNanoTime = System.nanoTime();
            ((p4.b) g()).getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i9 = this.f9849e + 1;
            this.f9849e = i9;
            j5 = jNextLong + ((long) i9);
        }
        return j5;
    }
}
