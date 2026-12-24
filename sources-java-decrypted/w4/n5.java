package w4;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.x8;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n5 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10019s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ e6 f10020t;

    public /* synthetic */ n5(e6 e6Var, int i9) {
        this.f10019s = i9;
        this.f10020t = e6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e6 e6Var = this.f10020t;
        switch (this.f10019s) {
            case 0:
                e6Var.R();
                break;
            case 1:
                e6Var.o();
                if (e6Var.m().f10298u.b()) {
                    e6Var.e().f10089m.d("Deferred Deep Link already retrieved. Not fetching again.");
                } else {
                    long jA = e6Var.m().f10299v.a();
                    e6Var.m().f10299v.b(1 + jA);
                    int i9 = 1;
                    if (jA >= 5) {
                        e6Var.e().f10085i.d("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        e6Var.m().f10298u.a(true);
                    } else {
                        x8.a();
                        boolean zA = e6Var.k().A(null, y.N0);
                        Object obj = e6Var.f7062a;
                        if (zA) {
                            if (e6Var.f9807p == null) {
                                e6Var.f9807p = new m6(e6Var, (o5) obj, i9);
                            }
                            e6Var.f9807p.b(0L);
                        } else {
                            ((o5) obj).l();
                        }
                    }
                }
                break;
            case 2:
                p5 p5Var = e6Var.f9805n;
                o5 o5Var = p5Var.f10091a;
                j5 j5Var = o5Var.f10050j;
                o5.i(j5Var);
                j5Var.o();
                if (p5Var.c()) {
                    boolean zD = p5Var.d();
                    e6 e6Var2 = o5Var.f10056p;
                    x4 x4Var = o5Var.f10048h;
                    if (zD) {
                        o5.h(x4Var);
                        x4Var.f10301x.g(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        o5.d(e6Var2);
                        e6Var2.W("auto", "_cmpx", bundle);
                    } else {
                        o5.h(x4Var);
                        a0.a0 a0Var = x4Var.f10301x;
                        String strF = a0Var.f();
                        if (TextUtils.isEmpty(strF)) {
                            p4 p4Var = o5Var.f10049i;
                            o5.i(p4Var);
                            p4Var.f10083g.d("Cache still valid but referrer not found");
                        } else {
                            long jA2 = ((x4Var.f10302y.a() / 3600000) - 1) * 3600000;
                            Uri uri = Uri.parse(strF);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(uri.getPath(), bundle2);
                            for (String str : uri.getQueryParameterNames()) {
                                bundle2.putString(str, uri.getQueryParameter(str));
                            }
                            ((Bundle) pair.second).putLong("_cc", jA2);
                            Object obj2 = pair.first;
                            String str2 = obj2 == null ? "app" : (String) obj2;
                            o5.d(e6Var2);
                            e6Var2.W(str2, "_cmp", (Bundle) pair.second);
                        }
                        a0Var.g(null);
                    }
                    o5.h(x4Var);
                    x4Var.f10302y.b(0L);
                    break;
                }
                break;
            default:
                e6Var.R();
                break;
        }
    }
}
