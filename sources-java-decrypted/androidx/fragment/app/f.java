package androidx.fragment.app;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.ab;
import com.google.android.gms.internal.measurement.db;
import com.google.android.gms.internal.measurement.p9;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import w4.e6;
import w4.g8;
import w4.h4;
import w4.n6;
import w4.y6;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1343s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f1344t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f1345u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f1346v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f1347w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Object f1348x;

    public f(i iVar, e1 e1Var, e1 e1Var2, boolean z, o.b bVar) {
        this.f1348x = iVar;
        this.f1345u = e1Var;
        this.f1346v = e1Var2;
        this.f1344t = z;
        this.f1347w = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0143  */
    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleX;
        String str;
        int i9 = this.f1343s;
        boolean z = this.f1344t;
        Object obj = this.f1348x;
        Object obj2 = this.f1347w;
        Object obj3 = this.f1346v;
        Object obj4 = this.f1345u;
        switch (i9) {
            case 0:
                r rVar = ((e1) obj4).f1337c;
                r rVar2 = ((e1) obj3).f1337c;
                y0 y0Var = t0.f1482a;
                if (!z) {
                    rVar.getClass();
                } else {
                    rVar2.getClass();
                }
                break;
            case 1:
                y6 y6VarR = ((AppMeasurementDynamiteService) obj).f3252a.r();
                boolean z8 = this.f1344t;
                y6VarR.o();
                y6VarR.v();
                y6VarR.y(new n6(y6VarR, (String) obj3, (String) obj2, y6VarR.K(false), z8, (com.google.android.gms.internal.measurement.w0) obj4));
                break;
            default:
                Uri uri = (Uri) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                Object obj5 = ((com.google.android.gms.internal.measurement.g1) obj).f2894t;
                e6 e6Var = (e6) obj5;
                e6Var.o();
                try {
                    g8 g8VarN = ((e6) obj5).n();
                    ((db) ab.f2762t.get()).getClass();
                    w4.f fVarK = ((e6) obj5).k();
                    h4 h4Var = w4.y.f10358y0;
                    boolean zA = fVarK.A(null, h4Var);
                    p9.a();
                    w4.f fVarK2 = ((e6) obj5).k();
                    h4 h4Var2 = w4.y.S0;
                    boolean zA2 = fVarK2.A(null, h4Var2);
                    if (TextUtils.isEmpty(str3)) {
                        bundleX = null;
                    } else {
                        try {
                            if (!str3.contains("gclid") && (!zA2 || !str3.contains("gbraid"))) {
                                if (!str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains("utm_medium") && !str3.contains("utm_id") && !str3.contains("dclid") && !str3.contains("srsltid") && (!zA || !str3.contains("sfmc_id"))) {
                                    g8VarN.e().f10089m.d("Activity created with data 'referrer' without required params");
                                    bundleX = null;
                                }
                            }
                            bundleX = g8VarN.x(Uri.parse("https://google.com/search?".concat(str3)), zA, zA2);
                            if (bundleX != null) {
                                bundleX.putString("_cis", "referrer");
                            }
                        } catch (RuntimeException e9) {
                            e = e9;
                            e6Var.e().f10082f.c(e, "Throwable caught in handleReferrerForOnActivityCreated");
                        }
                    }
                    if (z) {
                        g8 g8VarN2 = ((e6) obj5).n();
                        ((db) ab.f2762t.get()).getClass();
                        boolean zA3 = ((e6) obj5).k().A(null, h4Var);
                        p9.a();
                        Bundle bundleX2 = g8VarN2.x(uri, zA3, ((e6) obj5).k().A(null, h4Var2));
                        if (bundleX2 != null) {
                            bundleX2.putString("_cis", "intent");
                            if (!bundleX2.containsKey("gclid") && bundleX != null && bundleX.containsKey("gclid")) {
                                bundleX2.putString("_cer", String.format("gclid=%s", bundleX.getString("gclid")));
                            }
                            str = str2;
                            ((e6) obj5).W(str, "_cmp", bundleX2);
                            ((e6) obj5).f9805n.a(str, bundleX2);
                        } else {
                            str = str2;
                        }
                    } else {
                        str = str2;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        ((e6) obj5).e().f10089m.c(str3, "Activity created with referrer");
                        if (((e6) obj5).k().A(null, w4.y.f10328j0)) {
                            if (bundleX != null) {
                                ((e6) obj5).W(str, "_cmp", bundleX);
                                ((e6) obj5).f9805n.a(str, bundleX);
                            } else {
                                ((e6) obj5).e().f10089m.c(str3, "Referrer does not contain valid parameters");
                            }
                            ((e6) obj5).I("auto", "_ldl", null, true);
                        } else if (!str3.contains("gclid") || (!str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains("utm_medium") && !str3.contains("utm_term") && !str3.contains("utm_content"))) {
                            ((e6) obj5).e().f10089m.d("Activity created with data 'referrer' without required params");
                        } else if (!TextUtils.isEmpty(str3)) {
                            ((e6) obj5).I("auto", "_ldl", str3, true);
                        }
                    }
                } catch (RuntimeException e10) {
                    e = e10;
                }
                break;
        }
    }

    public f(com.google.android.gms.internal.measurement.g1 g1Var, boolean z, Uri uri, String str, String str2) {
        this.f1344t = z;
        this.f1345u = uri;
        this.f1346v = str;
        this.f1347w = str2;
        this.f1348x = g1Var;
    }

    public f(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.w0 w0Var, String str, String str2, boolean z) {
        this.f1345u = w0Var;
        this.f1346v = str;
        this.f1347w = str2;
        this.f1344t = z;
        this.f1348x = appMeasurementDynamiteService;
    }
}
