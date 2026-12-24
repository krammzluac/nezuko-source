package w4;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.p9;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u6 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ s6 f10212s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ int f10213t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Exception f10214u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public /* synthetic */ byte[] f10215v;

    @Override // java.lang.Runnable
    public final void run() {
        o5 o5Var = ((p5) this.f10212s.f10182x).f10091a;
        p4 p4Var = o5Var.f10049i;
        int i9 = this.f10213t;
        Exception exc = this.f10214u;
        if ((i9 != 200 && i9 != 204 && i9 != 304) || exc != null) {
            o5.i(p4Var);
            p4Var.f10085i.b(Integer.valueOf(i9), exc, "Network Request for Deferred Deep Link failed. response, exception");
            return;
        }
        x4 x4Var = o5Var.f10048h;
        o5.h(x4Var);
        x4Var.f10298u.a(true);
        byte[] bArr = this.f10215v;
        if (bArr == null || bArr.length == 0) {
            o5.i(p4Var);
            p4Var.f10089m.d("Deferred Deep Link response empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            String strOptString = jSONObject.optString("deeplink", "");
            String strOptString2 = jSONObject.optString("gclid", "");
            String strOptString3 = jSONObject.optString("gbraid", "");
            double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
            if (TextUtils.isEmpty(strOptString)) {
                o5.i(p4Var);
                p4Var.f10089m.d("Deferred Deep Link is empty.");
                return;
            }
            Bundle bundle = new Bundle();
            p9.a();
            boolean zA = o5Var.f10047g.A(null, y.S0);
            g8 g8Var = o5Var.f10052l;
            if (zA) {
                o5.h(g8Var);
                if (!g8Var.x0(strOptString)) {
                    o5.i(p4Var);
                    p4Var.f10085i.e("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                    return;
                }
                bundle.putString("gbraid", strOptString3);
            } else {
                o5.h(g8Var);
                if (!g8Var.x0(strOptString)) {
                    o5.i(p4Var);
                    p4Var.f10085i.b(strOptString2, strOptString, "Deferred Deep Link validation failed. gclid, deep link");
                    return;
                }
            }
            bundle.putString("gclid", strOptString2);
            bundle.putString("_cis", "ddp");
            o5Var.f10056p.W("auto", "_cmp", bundle);
            o5.h(g8Var);
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            try {
                SharedPreferences.Editor editorEdit = g8Var.b().getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                editorEdit.putString("deeplink", strOptString);
                editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                if (editorEdit.commit()) {
                    g8Var.b().sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                }
            } catch (RuntimeException e9) {
                g8Var.e().f10082f.c(e9, "Failed to persist Deferred Deep Link. exception");
            }
        } catch (JSONException e10) {
            o5.i(p4Var);
            p4Var.f10082f.c(e10, "Failed to parse the Deferred Deep Link response. exception");
        }
    }
}
