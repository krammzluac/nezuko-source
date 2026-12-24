package w4;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.fb;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class w7 extends t7 {
    public final Uri.Builder s(String str) {
        String strW;
        String strK = r().K(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(k().w(str, y.Y));
        if (TextUtils.isEmpty(strK)) {
            strW = k().w(str, y.Z);
        } else {
            strW = strK + "." + k().w(str, y.Z);
        }
        builder.authority(strW);
        builder.path(k().w(str, y.f10308a0));
        return builder;
    }

    public final Pair t(String str) {
        s3 s3VarE0;
        fb.a();
        v7 v7Var = null;
        if (k().A(null, y.f10348t0)) {
            n();
            if (g8.s0(str)) {
                e().f10090n.d("sgtm feature flag enabled.");
                s3 s3VarE1 = q().e0(str);
                if (s3VarE1 == null) {
                    return Pair.create(new v7(u(str)), Boolean.TRUE);
                }
                String strE = s3VarE1.e();
                com.google.android.gms.internal.measurement.q2 q2VarG = r().G(str);
                if (q2VarG == null || (s3VarE0 = q().e0(str)) == null || ((!q2VarG.K() || q2VarG.A().r() != 100) && !n().q0(str, s3VarE0.j()) && (TextUtils.isEmpty(strE) || strE.hashCode() % 100 >= q2VarG.A().r()))) {
                    return Pair.create(new v7(u(str)), Boolean.TRUE);
                }
                if (s3VarE1.l()) {
                    e().f10090n.d("sgtm upload enabled in manifest.");
                    com.google.android.gms.internal.measurement.q2 q2VarG2 = r().G(s3VarE1.d());
                    if (q2VarG2 != null && q2VarG2.K()) {
                        String strV = q2VarG2.A().v();
                        if (!TextUtils.isEmpty(strV)) {
                            String strU = q2VarG2.A().u();
                            e().f10090n.b(strV, TextUtils.isEmpty(strU) ? "Y" : "N", "sgtm configured with upload_url, server_info");
                            if (TextUtils.isEmpty(strU)) {
                                v7Var = new v7(strV);
                            } else {
                                HashMap map = new HashMap();
                                map.put("x-sgtm-server-info", strU);
                                if (!TextUtils.isEmpty(s3VarE1.j())) {
                                    map.put("x-gtm-server-preview", s3VarE1.j());
                                }
                                v7 v7Var2 = new v7();
                                v7Var2.f10251a = strV;
                                v7Var2.f10252b = map;
                                v7Var = v7Var2;
                            }
                        }
                    }
                }
                if (v7Var != null) {
                    return Pair.create(v7Var, Boolean.FALSE);
                }
            }
        }
        return Pair.create(new v7(u(str)), Boolean.TRUE);
    }

    public final String u(String str) throws Throwable {
        String strK = r().K(str);
        if (TextUtils.isEmpty(strK)) {
            return (String) y.f10343r.a(null);
        }
        Uri uri = Uri.parse((String) y.f10343r.a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority(strK + "." + uri.getAuthority());
        return builderBuildUpon.build().toString();
    }
}
