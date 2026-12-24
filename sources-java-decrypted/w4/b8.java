package w4;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.ia;
import com.google.android.gms.internal.measurement.s8;
import com.google.android.gms.internal.measurement.ua;
import com.google.android.gms.internal.measurement.v8;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class b8 extends s7 {
    public static com.google.android.gms.internal.measurement.k3 A(com.google.android.gms.internal.measurement.g3 g3Var, String str) {
        for (com.google.android.gms.internal.measurement.k3 k3Var : g3Var.G()) {
            if (k3Var.G().equals(str)) {
                return k3Var;
            }
        }
        return null;
    }

    public static com.google.android.gms.internal.measurement.a6 B(com.google.android.gms.internal.measurement.a6 a6Var, byte[] bArr) throws com.google.android.gms.internal.measurement.j6 {
        com.google.android.gms.internal.measurement.t5 t5VarR;
        com.google.android.gms.internal.measurement.t5 t5Var = com.google.android.gms.internal.measurement.t5.f3151a;
        if (t5Var == null) {
            synchronized (com.google.android.gms.internal.measurement.t5.class) {
                try {
                    t5VarR = com.google.android.gms.internal.measurement.t5.f3151a;
                    if (t5VarR == null) {
                        t5VarR = com.google.android.gms.internal.measurement.z5.r();
                        com.google.android.gms.internal.measurement.t5.f3151a = t5VarR;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            t5Var = t5VarR;
        }
        a6Var.getClass();
        if (t5Var != null) {
            a6Var.e(bArr, bArr.length, t5Var);
            return a6Var;
        }
        a6Var.e(bArr, bArr.length, com.google.android.gms.internal.measurement.t5.f3152b);
        return a6Var;
    }

    public static String D(boolean z, boolean z8, boolean z9) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z8) {
            sb.append("Sequence ");
        }
        if (z9) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    public static ArrayList E(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i9 = 0; i9 < length; i9++) {
            long j5 = 0;
            for (int i10 = 0; i10 < 64; i10++) {
                int i11 = (i9 << 6) + i10;
                if (i11 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i11)) {
                    j5 |= 1 << i10;
                }
            }
            arrayList.add(Long.valueOf(j5));
        }
        return arrayList;
    }

    public static HashMap F(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z8 = obj instanceof Parcelable[];
            if (z8 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z8) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(F((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj2 = arrayList2.get(i9);
                            i9++;
                            if (obj2 instanceof Bundle) {
                                arrayList.add(F((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(F((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public static w H(com.google.android.gms.internal.measurement.c cVar) {
        Object obj;
        Bundle bundleY = y(cVar.f2772c, true);
        String string = (!bundleY.containsKey("_o") || (obj = bundleY.get("_o")) == null) ? "app" : obj.toString();
        String strR = i8.l.R(cVar.f2770a, c6.f9723e, c6.f9725g);
        if (strR == null) {
            strR = cVar.f2770a;
        }
        return new w(strR, new u(bundleY), string, cVar.f2771b);
    }

    public static void K(int i9, StringBuilder sb) {
        for (int i10 = 0; i10 < i9; i10++) {
            sb.append("  ");
        }
    }

    public static void L(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public static void M(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                L(builder, str3, string, set);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void N(com.google.android.gms.internal.measurement.f3 f3Var, String str, Long l9) {
        List listL = f3Var.l();
        int i9 = 0;
        while (true) {
            if (i9 >= listL.size()) {
                i9 = -1;
                break;
            } else if (str.equals(((com.google.android.gms.internal.measurement.k3) listL.get(i9)).G())) {
                break;
            } else {
                i9++;
            }
        }
        com.google.android.gms.internal.measurement.j3 j3VarF = com.google.android.gms.internal.measurement.k3.F();
        j3VarF.g(str);
        if (l9 instanceof Long) {
            j3VarF.f(l9.longValue());
        } else if (l9 instanceof String) {
            j3VarF.h((String) l9);
        } else if (l9 instanceof Double) {
            double dDoubleValue = ((Double) l9).doubleValue();
            j3VarF.d();
            com.google.android.gms.internal.measurement.k3.s((com.google.android.gms.internal.measurement.k3) j3VarF.f2757t, dDoubleValue);
        }
        if (i9 < 0) {
            f3Var.f(j3VarF);
        } else {
            f3Var.d();
            com.google.android.gms.internal.measurement.g3.w((com.google.android.gms.internal.measurement.g3) f3Var.f2757t, i9, (com.google.android.gms.internal.measurement.k3) j3VarF.b());
        }
    }

    public static void R(StringBuilder sb, int i9, String str, com.google.android.gms.internal.measurement.b2 b2Var) {
        if (b2Var == null) {
            return;
        }
        K(i9, sb);
        sb.append(str);
        sb.append(" {\n");
        if (b2Var.y()) {
            S(sb, i9, "comparison_type", a2.a.z(b2Var.r()));
        }
        if (b2Var.A()) {
            S(sb, i9, "match_as_float", Boolean.valueOf(b2Var.x()));
        }
        if (b2Var.z()) {
            S(sb, i9, "comparison_value", b2Var.u());
        }
        if (b2Var.C()) {
            S(sb, i9, "min_comparison_value", b2Var.w());
        }
        if (b2Var.B()) {
            S(sb, i9, "max_comparison_value", b2Var.v());
        }
        K(i9, sb);
        sb.append("}\n");
    }

    public static void S(StringBuilder sb, int i9, String str, Object obj) {
        if (obj == null) {
            return;
        }
        K(i9 + 1, sb);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    public static void T(StringBuilder sb, String str, com.google.android.gms.internal.measurement.s3 s3Var) {
        if (s3Var == null) {
            return;
        }
        K(3, sb);
        sb.append(str);
        sb.append(" {\n");
        if (s3Var.u() != 0) {
            K(4, sb);
            sb.append("results: ");
            int i9 = 0;
            for (Long l9 : s3Var.G()) {
                int i10 = i9 + 1;
                if (i9 != 0) {
                    sb.append(", ");
                }
                sb.append(l9);
                i9 = i10;
            }
            sb.append('\n');
        }
        if (s3Var.A() != 0) {
            K(4, sb);
            sb.append("status: ");
            int i11 = 0;
            for (Long l10 : s3Var.I()) {
                int i12 = i11 + 1;
                if (i11 != 0) {
                    sb.append(", ");
                }
                sb.append(l10);
                i11 = i12;
            }
            sb.append('\n');
        }
        if (s3Var.r() != 0) {
            K(4, sb);
            sb.append("dynamic_filter_timestamps: {");
            int i13 = 0;
            for (com.google.android.gms.internal.measurement.e3 e3Var : s3Var.F()) {
                int i14 = i13 + 1;
                if (i13 != 0) {
                    sb.append(", ");
                }
                sb.append(e3Var.x() ? Integer.valueOf(e3Var.r()) : null);
                sb.append(":");
                sb.append(e3Var.w() ? Long.valueOf(e3Var.u()) : null);
                i13 = i14;
            }
            sb.append("}\n");
        }
        if (s3Var.x() != 0) {
            K(4, sb);
            sb.append("sequence_filter_timestamps: {");
            int i15 = 0;
            for (com.google.android.gms.internal.measurement.u3 u3Var : s3Var.H()) {
                int i16 = i15 + 1;
                if (i15 != 0) {
                    sb.append(", ");
                }
                sb.append(u3Var.y() ? Integer.valueOf(u3Var.v()) : null);
                sb.append(": [");
                Iterator it = u3Var.x().iterator();
                int i17 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i18 = i17 + 1;
                    if (i17 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i17 = i18;
                }
                sb.append("]");
                i15 = i16;
            }
            sb.append("}\n");
        }
        K(3, sb);
        sb.append("}\n");
    }

    public static boolean U(int i9, com.google.android.gms.internal.measurement.g6 g6Var) {
        if (i9 < (g6Var.size() << 6)) {
            return ((1 << (i9 % 64)) & ((Long) g6Var.get(i9 / 64)).longValue()) != 0;
        }
        return false;
    }

    public static Bundle W(List list) {
        String strValueOf;
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.k3 k3Var = (com.google.android.gms.internal.measurement.k3) it.next();
            String strG = k3Var.G();
            if (k3Var.J()) {
                strValueOf = String.valueOf(k3Var.r());
            } else if (k3Var.K()) {
                strValueOf = String.valueOf(k3Var.y());
            } else if (k3Var.N()) {
                strValueOf = k3Var.H();
            } else if (k3Var.L()) {
                strValueOf = String.valueOf(k3Var.D());
            }
            bundle.putString(strG, strValueOf);
        }
        return bundle;
    }

    /* JADX WARN: Type inference failed for: r6v9, types: [android.os.Bundle[], java.io.Serializable] */
    public static Serializable X(com.google.android.gms.internal.measurement.g3 g3Var, String str) {
        com.google.android.gms.internal.measurement.k3 k3VarA = A(g3Var, str);
        if (k3VarA == null) {
            return null;
        }
        if (k3VarA.N()) {
            return k3VarA.H();
        }
        if (k3VarA.L()) {
            return Long.valueOf(k3VarA.D());
        }
        if (k3VarA.J()) {
            return Double.valueOf(k3VarA.r());
        }
        if (k3VarA.B() <= 0) {
            return null;
        }
        List<com.google.android.gms.internal.measurement.k3> listI = k3VarA.I();
        ArrayList arrayList = new ArrayList();
        for (com.google.android.gms.internal.measurement.k3 k3Var : listI) {
            if (k3Var != null) {
                Bundle bundle = new Bundle();
                for (com.google.android.gms.internal.measurement.k3 k3Var2 : k3Var.I()) {
                    if (k3Var2.N()) {
                        bundle.putString(k3Var2.G(), k3Var2.H());
                    } else if (k3Var2.L()) {
                        bundle.putLong(k3Var2.G(), k3Var2.D());
                    } else if (k3Var2.J()) {
                        bundle.putDouble(k3Var2.G(), k3Var2.r());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static boolean Y(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static Bundle a0(List list) {
        String strValueOf;
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.w3 w3Var = (com.google.android.gms.internal.measurement.w3) it.next();
            String strE = w3Var.E();
            if (w3Var.G()) {
                strValueOf = String.valueOf(w3Var.r());
            } else if (w3Var.H()) {
                strValueOf = String.valueOf(w3Var.w());
            } else if (w3Var.K()) {
                strValueOf = w3Var.F();
            } else if (w3Var.I()) {
                strValueOf = String.valueOf(w3Var.A());
            }
            bundle.putString(strE, strValueOf);
        }
        return bundle;
    }

    public static int v(com.google.android.gms.internal.measurement.o3 o3Var, String str) {
        for (int i9 = 0; i9 < ((com.google.android.gms.internal.measurement.p3) o3Var.f2757t).j1(); i9++) {
            if (str.equals(((com.google.android.gms.internal.measurement.p3) o3Var.f2757t).e0(i9).E())) {
                return i9;
            }
        }
        return -1;
    }

    public static Bundle x(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.k3 k3Var = (com.google.android.gms.internal.measurement.k3) it.next();
            String strG = k3Var.G();
            if (k3Var.J()) {
                bundle.putDouble(strG, k3Var.r());
            } else if (k3Var.K()) {
                bundle.putFloat(strG, k3Var.y());
            } else if (k3Var.N()) {
                bundle.putString(strG, k3Var.H());
            } else if (k3Var.L()) {
                bundle.putLong(strG, k3Var.D());
            }
        }
        return bundle;
    }

    public static Bundle y(Map map, boolean z) {
        String string;
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                string = null;
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                string = obj.toString();
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    arrayList2.add(y((Map) obj2, false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
            bundle.putString(str, string);
        }
        return bundle;
    }

    public final String C(com.google.android.gms.internal.measurement.n3 n3Var) {
        com.google.android.gms.internal.measurement.a3 a3VarU1;
        StringBuilder sbR = a2.a.r("\nbatch {\n");
        for (com.google.android.gms.internal.measurement.p3 p3Var : n3Var.w()) {
            if (p3Var != null) {
                K(1, sbR);
                sbR.append("bundle {\n");
                if (p3Var.v0()) {
                    S(sbR, 1, "protocol_version", Integer.valueOf(p3Var.T0()));
                }
                ua.a();
                if (k().A(p3Var.X1(), y.f10346s0) && p3Var.y0()) {
                    S(sbR, 1, "session_stitching_token", p3Var.P());
                }
                S(sbR, 1, "platform", p3Var.N());
                if (p3Var.q0()) {
                    S(sbR, 1, "gmp_version", Long.valueOf(p3Var.F1()));
                }
                if (p3Var.D0()) {
                    S(sbR, 1, "uploading_gmp_version", Long.valueOf(p3Var.S1()));
                }
                if (p3Var.o0()) {
                    S(sbR, 1, "dynamite_version", Long.valueOf(p3Var.x1()));
                }
                if (p3Var.b0()) {
                    S(sbR, 1, "config_version", Long.valueOf(p3Var.o1()));
                }
                S(sbR, 1, "gmp_app_id", p3Var.L());
                S(sbR, 1, "admob_app_id", p3Var.W1());
                S(sbR, 1, "app_id", p3Var.X1());
                S(sbR, 1, "app_version", p3Var.E());
                if (p3Var.Y()) {
                    S(sbR, 1, "app_version_major", Integer.valueOf(p3Var.d0()));
                }
                S(sbR, 1, "firebase_instance_id", p3Var.K());
                if (p3Var.n0()) {
                    S(sbR, 1, "dev_cert_hash", Long.valueOf(p3Var.t1()));
                }
                S(sbR, 1, "app_store", p3Var.Z1());
                if (p3Var.C0()) {
                    S(sbR, 1, "upload_timestamp_millis", Long.valueOf(p3Var.Q1()));
                }
                if (p3Var.z0()) {
                    S(sbR, 1, "start_timestamp_millis", Long.valueOf(p3Var.M1()));
                }
                if (p3Var.p0()) {
                    S(sbR, 1, "end_timestamp_millis", Long.valueOf(p3Var.B1()));
                }
                if (p3Var.u0()) {
                    S(sbR, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(p3Var.K1()));
                }
                if (p3Var.t0()) {
                    S(sbR, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(p3Var.I1()));
                }
                S(sbR, 1, "app_instance_id", p3Var.Y1());
                S(sbR, 1, "resettable_device_id", p3Var.O());
                S(sbR, 1, "ds_id", p3Var.J());
                if (p3Var.s0()) {
                    S(sbR, 1, "limited_ad_tracking", Boolean.valueOf(p3Var.W()));
                }
                S(sbR, 1, "os_version", p3Var.r());
                S(sbR, 1, "device_model", p3Var.I());
                S(sbR, 1, "user_default_language", p3Var.Q());
                if (p3Var.B0()) {
                    S(sbR, 1, "time_zone_offset_minutes", Integer.valueOf(p3Var.e1()));
                }
                if (p3Var.a0()) {
                    S(sbR, 1, "bundle_sequential_index", Integer.valueOf(p3Var.E0()));
                }
                if (p3Var.x0()) {
                    S(sbR, 1, "service_upload", Boolean.valueOf(p3Var.X()));
                }
                S(sbR, 1, "health_monitor", p3Var.M());
                if (p3Var.w0()) {
                    S(sbR, 1, "retry_counter", Integer.valueOf(p3Var.Z0()));
                }
                if (p3Var.l0()) {
                    S(sbR, 1, "consent_signals", p3Var.G());
                }
                if (p3Var.r0()) {
                    S(sbR, 1, "is_dma_region", Boolean.valueOf(p3Var.V()));
                }
                if (p3Var.m0()) {
                    S(sbR, 1, "core_platform_services", p3Var.H());
                }
                if (p3Var.c0()) {
                    S(sbR, 1, "consent_diagnostics", p3Var.F());
                }
                if (p3Var.A0()) {
                    S(sbR, 1, "target_os_version", Long.valueOf(p3Var.O1()));
                }
                ia.a();
                if (k().A(p3Var.X1(), y.E0)) {
                    S(sbR, 1, "ad_services_version", Integer.valueOf(p3Var.s()));
                    if (p3Var.Z() && (a3VarU1 = p3Var.U1()) != null) {
                        K(2, sbR);
                        sbR.append("attribution_eligibility_status {\n");
                        S(sbR, 2, "eligible", Boolean.valueOf(a3VarU1.B()));
                        S(sbR, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(a3VarU1.E()));
                        S(sbR, 2, "pre_r", Boolean.valueOf(a3VarU1.F()));
                        S(sbR, 2, "r_extensions_too_old", Boolean.valueOf(a3VarU1.G()));
                        S(sbR, 2, "adservices_extension_too_old", Boolean.valueOf(a3VarU1.z()));
                        S(sbR, 2, "ad_storage_not_allowed", Boolean.valueOf(a3VarU1.x()));
                        S(sbR, 2, "measurement_manager_disabled", Boolean.valueOf(a3VarU1.D()));
                        K(2, sbR);
                        sbR.append("}\n");
                    }
                }
                com.google.android.gms.internal.measurement.k6<com.google.android.gms.internal.measurement.w3> k6VarT = p3Var.T();
                if (k6VarT != null) {
                    for (com.google.android.gms.internal.measurement.w3 w3Var : k6VarT) {
                        if (w3Var != null) {
                            K(2, sbR);
                            sbR.append("user_property {\n");
                            S(sbR, 2, "set_timestamp_millis", w3Var.J() ? Long.valueOf(w3Var.C()) : null);
                            S(sbR, 2, "name", l().g(w3Var.E()));
                            S(sbR, 2, "string_value", w3Var.F());
                            S(sbR, 2, "int_value", w3Var.I() ? Long.valueOf(w3Var.A()) : null);
                            S(sbR, 2, "double_value", w3Var.G() ? Double.valueOf(w3Var.r()) : null);
                            K(2, sbR);
                            sbR.append("}\n");
                        }
                    }
                }
                com.google.android.gms.internal.measurement.k6<com.google.android.gms.internal.measurement.c3> k6VarR = p3Var.R();
                if (k6VarR != null) {
                    for (com.google.android.gms.internal.measurement.c3 c3Var : k6VarR) {
                        if (c3Var != null) {
                            K(2, sbR);
                            sbR.append("audience_membership {\n");
                            if (c3Var.A()) {
                                S(sbR, 2, "audience_id", Integer.valueOf(c3Var.r()));
                            }
                            if (c3Var.B()) {
                                S(sbR, 2, "new_audience", Boolean.valueOf(c3Var.z()));
                            }
                            T(sbR, "current_data", c3Var.x());
                            if (c3Var.C()) {
                                T(sbR, "previous_data", c3Var.y());
                            }
                            K(2, sbR);
                            sbR.append("}\n");
                        }
                    }
                }
                com.google.android.gms.internal.measurement.k6<com.google.android.gms.internal.measurement.g3> k6VarS = p3Var.S();
                if (k6VarS != null) {
                    for (com.google.android.gms.internal.measurement.g3 g3Var : k6VarS) {
                        if (g3Var != null) {
                            K(2, sbR);
                            sbR.append("event {\n");
                            S(sbR, 2, "name", l().b(g3Var.F()));
                            if (g3Var.J()) {
                                S(sbR, 2, "timestamp_millis", Long.valueOf(g3Var.D()));
                            }
                            if (g3Var.I()) {
                                S(sbR, 2, "previous_timestamp_millis", Long.valueOf(g3Var.C()));
                            }
                            if (g3Var.H()) {
                                S(sbR, 2, "count", Integer.valueOf(g3Var.r()));
                            }
                            if (g3Var.A() != 0) {
                                Q(sbR, 2, g3Var.G());
                            }
                            K(2, sbR);
                            sbR.append("}\n");
                        }
                    }
                }
                K(1, sbR);
                sbR.append("}\n");
            }
        }
        sbR.append("}\n");
        return sbR.toString();
    }

    public final List G(com.google.android.gms.internal.measurement.g6 g6Var, List list) {
        int i9;
        ArrayList arrayList = new ArrayList(g6Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                e().f10085i.c(num, "Ignoring negative bit index to be cleared");
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    e().f10085i.b(num, Integer.valueOf(arrayList.size()), "Ignoring bit index greater than bitSet size");
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i10 = size2;
            i9 = size;
            size = i10;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i9);
    }

    public final q7 I(String str, com.google.android.gms.internal.measurement.o3 o3Var, com.google.android.gms.internal.measurement.f3 f3Var, String str2) {
        int iIndexOf;
        ia.a();
        if (!k().A(str, y.E0)) {
            return null;
        }
        ((p4.b) g()).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Set setS = i8.l.S(k().w(str, y.f10318e0).split(","));
        Uri.Builder builderS = this.f10203b.f10390j.s(str);
        L(builderS, "gmp_app_id", ((com.google.android.gms.internal.measurement.p3) o3Var.f2757t).L(), setS);
        L(builderS, "gmp_version", "87000", setS);
        String strY1 = ((com.google.android.gms.internal.measurement.p3) o3Var.f2757t).Y1();
        f fVarK = k();
        h4 h4Var = y.H0;
        String str3 = "";
        if (fVarK.A(str, h4Var) && r().L(str)) {
            strY1 = "";
        }
        L(builderS, "app_instance_id", strY1, setS);
        L(builderS, "rdid", ((com.google.android.gms.internal.measurement.p3) o3Var.f2757t).O(), setS);
        L(builderS, "bundle_id", o3Var.v(), setS);
        String strK = f3Var.k();
        String strR = i8.l.R(strK, c6.f9725g, c6.f9723e);
        if (!TextUtils.isEmpty(strR)) {
            strK = strR;
        }
        L(builderS, "app_event_name", strK, setS);
        L(builderS, "app_version", String.valueOf(((com.google.android.gms.internal.measurement.p3) o3Var.f2757t).d0()), setS);
        String strR2 = ((com.google.android.gms.internal.measurement.p3) o3Var.f2757t).r();
        if (!k().A(str, h4Var) || !r().M(str)) {
            str3 = strR2;
        } else if (k().A(str, y.f10354w0)) {
            if (!TextUtils.isEmpty(strR2) && (iIndexOf = strR2.indexOf(".")) != -1) {
                strR2 = strR2.substring(0, iIndexOf);
            }
            str3 = strR2;
        }
        L(builderS, "os_version", str3, setS);
        L(builderS, "timestamp", String.valueOf(f3Var.j()), setS);
        if (((com.google.android.gms.internal.measurement.p3) o3Var.f2757t).W()) {
            L(builderS, "lat", "1", setS);
        }
        L(builderS, "privacy_sandbox_version", String.valueOf(((com.google.android.gms.internal.measurement.p3) o3Var.f2757t).s()), setS);
        L(builderS, "trigger_uri_source", "1", setS);
        L(builderS, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), setS);
        L(builderS, "request_uuid", str2, setS);
        M(builderS, k().w(str, y.f10316d0).split("\\|"), W(f3Var.l()), setS);
        M(builderS, k().w(str, y.f10314c0).split("\\|"), a0(Collections.unmodifiableList(((com.google.android.gms.internal.measurement.p3) o3Var.f2757t).T())), setS);
        if (k().A(null, y.M0)) {
            L(builderS, "dma", ((com.google.android.gms.internal.measurement.p3) o3Var.f2757t).V() ? "1" : "0", setS);
            if (!((com.google.android.gms.internal.measurement.p3) o3Var.f2757t).H().isEmpty()) {
                L(builderS, "dma_cps", ((com.google.android.gms.internal.measurement.p3) o3Var.f2757t).H(), setS);
            }
        }
        return new q7(1, jCurrentTimeMillis, builderS.build().toString());
    }

    public final q7 J(String str, com.google.android.gms.internal.measurement.p3 p3Var, com.google.android.gms.internal.measurement.f3 f3Var, String str2) {
        int iIndexOf;
        ia.a();
        if (!k().A(str, y.E0)) {
            return null;
        }
        ((p4.b) g()).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Set setS = i8.l.S(k().w(str, y.f10318e0).split(","));
        Uri.Builder builderS = this.f10203b.f10390j.s(str);
        L(builderS, "gmp_app_id", p3Var.L(), setS);
        L(builderS, "gmp_version", "87000", setS);
        String strY1 = p3Var.Y1();
        f fVarK = k();
        h4 h4Var = y.H0;
        String str3 = "";
        if (fVarK.A(str, h4Var) && r().L(str)) {
            strY1 = "";
        }
        L(builderS, "app_instance_id", strY1, setS);
        L(builderS, "rdid", p3Var.O(), setS);
        L(builderS, "bundle_id", p3Var.X1(), setS);
        String strK = f3Var.k();
        String strR = i8.l.R(strK, c6.f9725g, c6.f9723e);
        if (!TextUtils.isEmpty(strR)) {
            strK = strR;
        }
        L(builderS, "app_event_name", strK, setS);
        L(builderS, "app_version", String.valueOf(p3Var.d0()), setS);
        String strR2 = p3Var.r();
        if (!k().A(str, h4Var) || !r().M(str)) {
            str3 = strR2;
        } else if (k().A(str, y.f10354w0)) {
            if (!TextUtils.isEmpty(strR2) && (iIndexOf = strR2.indexOf(".")) != -1) {
                strR2 = strR2.substring(0, iIndexOf);
            }
            str3 = strR2;
        }
        L(builderS, "os_version", str3, setS);
        L(builderS, "timestamp", String.valueOf(f3Var.j()), setS);
        if (p3Var.W()) {
            L(builderS, "lat", "1", setS);
        }
        L(builderS, "privacy_sandbox_version", String.valueOf(p3Var.s()), setS);
        L(builderS, "trigger_uri_source", "1", setS);
        L(builderS, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), setS);
        L(builderS, "request_uuid", str2, setS);
        M(builderS, k().w(str, y.f10316d0).split("\\|"), W(f3Var.l()), setS);
        M(builderS, k().w(str, y.f10314c0).split("\\|"), a0(p3Var.T()), setS);
        if (k().A(null, y.M0)) {
            L(builderS, "dma", p3Var.V() ? "1" : "0", setS);
            if (!p3Var.H().isEmpty()) {
                L(builderS, "dma_cps", p3Var.H(), setS);
            }
        }
        return new q7(1, jCurrentTimeMillis, builderS.build().toString());
    }

    public final void O(com.google.android.gms.internal.measurement.j3 j3Var, Object obj) {
        j3Var.d();
        com.google.android.gms.internal.measurement.k3.x((com.google.android.gms.internal.measurement.k3) j3Var.f2757t);
        j3Var.d();
        com.google.android.gms.internal.measurement.k3.z((com.google.android.gms.internal.measurement.k3) j3Var.f2757t);
        j3Var.d();
        com.google.android.gms.internal.measurement.k3.C((com.google.android.gms.internal.measurement.k3) j3Var.f2757t);
        j3Var.d();
        com.google.android.gms.internal.measurement.k3.E((com.google.android.gms.internal.measurement.k3) j3Var.f2757t);
        if (obj instanceof String) {
            j3Var.h((String) obj);
            return;
        }
        if (obj instanceof Long) {
            j3Var.f(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            j3Var.d();
            com.google.android.gms.internal.measurement.k3.s((com.google.android.gms.internal.measurement.k3) j3Var.f2757t, dDoubleValue);
            return;
        }
        if (!(obj instanceof Bundle[])) {
            e().f10082f.c(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                com.google.android.gms.internal.measurement.j3 j3VarF = com.google.android.gms.internal.measurement.k3.F();
                for (String str : bundle.keySet()) {
                    com.google.android.gms.internal.measurement.j3 j3VarF2 = com.google.android.gms.internal.measurement.k3.F();
                    j3VarF2.g(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        j3VarF2.f(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        j3VarF2.h((String) obj2);
                    } else if (obj2 instanceof Double) {
                        double dDoubleValue2 = ((Double) obj2).doubleValue();
                        j3VarF2.d();
                        com.google.android.gms.internal.measurement.k3.s((com.google.android.gms.internal.measurement.k3) j3VarF2.f2757t, dDoubleValue2);
                    }
                    j3VarF.d();
                    com.google.android.gms.internal.measurement.k3.u((com.google.android.gms.internal.measurement.k3) j3VarF.f2757t, (com.google.android.gms.internal.measurement.k3) j3VarF2.b());
                }
                if (((com.google.android.gms.internal.measurement.k3) j3VarF.f2757t).B() > 0) {
                    arrayList.add((com.google.android.gms.internal.measurement.k3) j3VarF.b());
                }
            }
        }
        j3Var.d();
        com.google.android.gms.internal.measurement.k3.w((com.google.android.gms.internal.measurement.k3) j3Var.f2757t, arrayList);
    }

    public final void P(StringBuilder sb, int i9, com.google.android.gms.internal.measurement.y1 y1Var) {
        if (y1Var == null) {
            return;
        }
        K(i9, sb);
        sb.append("filter {\n");
        if (y1Var.x()) {
            S(sb, i9, "complement", Boolean.valueOf(y1Var.w()));
        }
        if (y1Var.z()) {
            S(sb, i9, "param_name", l().f(y1Var.v()));
        }
        if (y1Var.A()) {
            int i10 = i9 + 1;
            com.google.android.gms.internal.measurement.e2 e2VarU = y1Var.u();
            if (e2VarU != null) {
                K(i10, sb);
                sb.append("string_filter");
                sb.append(" {\n");
                if (e2VarU.A()) {
                    S(sb, i10, "match_type", a2.a.A(e2VarU.s()));
                }
                if (e2VarU.z()) {
                    S(sb, i10, "expression", e2VarU.v());
                }
                if (e2VarU.y()) {
                    S(sb, i10, "case_sensitive", Boolean.valueOf(e2VarU.x()));
                }
                if (e2VarU.r() > 0) {
                    K(i9 + 2, sb);
                    sb.append("expression_list {\n");
                    for (String str : e2VarU.w()) {
                        K(i9 + 3, sb);
                        sb.append(str);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                K(i10, sb);
                sb.append("}\n");
            }
        }
        if (y1Var.y()) {
            R(sb, i9 + 1, "number_filter", y1Var.t());
        }
        K(i9, sb);
        sb.append("}\n");
    }

    public final void Q(StringBuilder sb, int i9, com.google.android.gms.internal.measurement.k6 k6Var) {
        if (k6Var == null) {
            return;
        }
        int i10 = i9 + 1;
        Iterator it = k6Var.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.k3 k3Var = (com.google.android.gms.internal.measurement.k3) it.next();
            if (k3Var != null) {
                K(i10, sb);
                sb.append("param {\n");
                S(sb, i10, "name", k3Var.M() ? l().f(k3Var.G()) : null);
                S(sb, i10, "string_value", k3Var.N() ? k3Var.H() : null);
                S(sb, i10, "int_value", k3Var.L() ? Long.valueOf(k3Var.D()) : null);
                S(sb, i10, "double_value", k3Var.J() ? Double.valueOf(k3Var.r()) : null);
                if (k3Var.B() > 0) {
                    Q(sb, i10, (com.google.android.gms.internal.measurement.k6) k3Var.I());
                }
                K(i10, sb);
                sb.append("}\n");
            }
        }
    }

    public final boolean V(long j5, long j9) {
        if (j5 == 0 || j9 <= 0) {
            return true;
        }
        ((p4.b) g()).getClass();
        return Math.abs(System.currentTimeMillis() - j5) > j9;
    }

    public final byte[] Z(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e9) {
            e().f10082f.c(e9, "Failed to gzip content");
            throw e9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cf  */
    public final boolean b0(String str) {
        com.google.android.gms.internal.measurement.q2 q2VarG;
        ((v8) s8.f3145t.get()).getClass();
        if (k().A(null, y.U0)) {
            return false;
        }
        q4.a.v(str);
        s3 s3VarE0 = q().e0(str);
        if (s3VarE0 == null) {
            return false;
        }
        s sVarO = ((o5) this.f7062a).o();
        sVarO.o();
        ((p4.b) sVarO.g()).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - sVarO.f10142g > 86400000) {
            sVarO.f10141f = null;
        }
        Boolean bool = sVarO.f10141f;
        if (bool == null) {
            if (i2.h.a(sVarO.b(), "android.permission.GET_ACCOUNTS") != 0) {
                sVarO.e().f10086j.d("Permission error checking for dasher/unicorn accounts");
            } else {
                if (sVarO.f10140e == null) {
                    sVarO.f10140e = AccountManager.get(sVarO.b());
                }
                try {
                    Account[] result = sVarO.f10140e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
                    if (result == null || result.length <= 0) {
                        Account[] result2 = sVarO.f10140e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
                        if (result2 != null && result2.length > 0) {
                            sVarO.f10141f = Boolean.TRUE;
                        }
                    } else {
                        sVarO.f10141f = Boolean.TRUE;
                    }
                    sVarO.f10142g = jCurrentTimeMillis;
                    if (s3VarE0.k()) {
                        e5 e5VarR = r();
                        e5VarR.o();
                        q2VarG = e5VarR.G(str);
                        if (q2VarG != null) {
                            return true;
                        }
                    }
                } catch (AuthenticatorException e9) {
                    e = e9;
                    sVarO.e().f10083g.c(e, "Exception checking account types");
                } catch (OperationCanceledException e10) {
                    e = e10;
                    sVarO.e().f10083g.c(e, "Exception checking account types");
                } catch (IOException e11) {
                    e = e11;
                    sVarO.e().f10083g.c(e, "Exception checking account types");
                }
            }
            sVarO.f10142g = jCurrentTimeMillis;
            sVarO.f10141f = Boolean.FALSE;
        } else if (bool.booleanValue()) {
            if (s3VarE0.k()) {
                e5 e5VarR2 = r();
                e5VarR2.o();
                q2VarG = e5VarR2.G(str);
                if (q2VarG != null && q2VarG.H()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final byte[] c0(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i9 = gZIPInputStream.read(bArr2);
                if (i9 <= 0) {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, i9);
            }
        } catch (IOException e9) {
            e().f10082f.c(e9, "Failed to ungzip content");
            throw e9;
        }
    }

    public final ArrayList d0() {
        Context context = this.f10203b.f10392l.f10041a;
        List list = y.f10307a;
        com.google.android.gms.internal.measurement.n4 n4VarA = com.google.android.gms.internal.measurement.n4.a(context.getContentResolver(), com.google.android.gms.internal.measurement.w4.a("com.google.android.gms.measurement"), x.f10275s);
        Map mapEmptyMap = n4VarA == null ? Collections.emptyMap() : n4VarA.c();
        if (mapEmptyMap == null || mapEmptyMap.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iIntValue = ((Integer) y.Q.a(null)).intValue();
        for (Map.Entry entry : mapEmptyMap.entrySet()) {
            if (((String) entry.getKey()).startsWith("measurement.id.")) {
                try {
                    int i9 = Integer.parseInt((String) entry.getValue());
                    if (i9 != 0) {
                        arrayList.add(Integer.valueOf(i9));
                        if (arrayList.size() >= iIntValue) {
                            e().f10085i.c(Integer.valueOf(arrayList.size()), "Too many experiment IDs. Number of IDs");
                            break;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e9) {
                    e().f10085i.c(e9, "Experiment ID NumberFormatException");
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // w4.s7
    public final boolean u() {
        return false;
    }

    public final long w(byte[] bArr) {
        q4.a.v(bArr);
        n().o();
        MessageDigest messageDigestC0 = g8.C0();
        if (messageDigestC0 != null) {
            return g8.w(messageDigestC0.digest(bArr));
        }
        e().f10082f.d("Failed to get MD5");
        return 0L;
    }

    public final Parcelable z(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (n4.b unused) {
            e().f10082f.d("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }
}
