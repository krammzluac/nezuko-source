package w4;

import android.os.Bundle;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j6 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9924s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Bundle f9925t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ e6 f9926u;

    public /* synthetic */ j6(e6 e6Var, Bundle bundle, int i9) {
        this.f9924s = i9;
        this.f9926u = e6Var;
        this.f9925t = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = this.f9925t;
        e6 e6Var = this.f9926u;
        switch (this.f9924s) {
            case 0:
                if (bundle == null) {
                    e6Var.m().z.y(new Bundle());
                    break;
                } else {
                    Bundle bundleS = e6Var.m().z.s();
                    Iterator<String> it = bundle.keySet().iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        y3.z zVar = e6Var.f9810s;
                        if (!zHasNext) {
                            e6Var.n();
                            int i9 = e6Var.k().n().e0(201500000) ? 100 : 25;
                            if (bundleS.size() > i9) {
                                int i10 = 0;
                                for (String str : new TreeSet(bundleS.keySet())) {
                                    i10++;
                                    if (i10 > i9) {
                                        bundleS.remove(str);
                                    }
                                }
                                e6Var.n();
                                g8.S(zVar, null, 26, null, null, 0);
                                e6Var.e().f10087k.d("Too many default event parameters set. Discarding beyond event parameter limit");
                            }
                            e6Var.m().z.y(bundleS);
                            y6 y6VarT = e6Var.t();
                            y6VarT.o();
                            y6VarT.v();
                            y6VarT.y(new o2.a((Object) y6VarT, (Object) y6VarT.K(false), (Object) bundleS, 13));
                            break;
                        } else {
                            String next = it.next();
                            Object obj = bundle.get(next);
                            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                                e6Var.n();
                                if (g8.W(obj)) {
                                    e6Var.n();
                                    g8.S(zVar, null, 27, null, null, 0);
                                }
                                e6Var.e().f10087k.b(next, obj, "Invalid default event parameter type. Name, value");
                            } else if (g8.u0(next)) {
                                e6Var.e().f10087k.c(next, "Invalid default event parameter name. Name");
                            } else if (obj == null) {
                                bundleS.remove(next);
                            } else if (e6Var.n().Z("param", next, e6Var.k().q(null, false), obj)) {
                                e6Var.n().H(bundleS, next, obj);
                            }
                        }
                    }
                }
                break;
            case 1:
                e6Var.o();
                e6Var.v();
                q4.a.v(bundle);
                String string = bundle.getString("name");
                String string2 = bundle.getString("origin");
                q4.a.r(string);
                q4.a.r(string2);
                q4.a.v(bundle.get("value"));
                if (!((o5) e6Var.f7062a).j()) {
                    e6Var.e().f10090n.d("Conditional property not set since app measurement is disabled");
                } else {
                    d8 d8Var = new d8(string, string2, bundle.getLong("triggered_timestamp"), bundle.get("value"));
                    try {
                        g8 g8VarN = e6Var.n();
                        bundle.getString("app_id");
                        w wVarD = g8VarN.D(bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true);
                        g8 g8VarN2 = e6Var.n();
                        bundle.getString("app_id");
                        w wVarD2 = g8VarN2.D(bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true);
                        g8 g8VarN3 = e6Var.n();
                        bundle.getString("app_id");
                        e6Var.t().A(new e(bundle.getString("app_id"), string2, d8Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), wVarD2, bundle.getLong("trigger_timeout"), wVarD, bundle.getLong("time_to_live"), g8VarN3.D(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true)));
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                break;
            default:
                e6Var.o();
                e6Var.v();
                q4.a.v(bundle);
                String string3 = bundle.getString("name");
                q4.a.r(string3);
                if (!((o5) e6Var.f7062a).j()) {
                    e6Var.e().f10090n.d("Conditional property not cleared since app measurement is disabled");
                } else {
                    d8 d8Var2 = new d8(string3, "", 0L, null);
                    try {
                        g8 g8VarN4 = e6Var.n();
                        bundle.getString("app_id");
                        e6Var.t().A(new e(bundle.getString("app_id"), "", d8Var2, bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), g8VarN4.D(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true)));
                    } catch (IllegalArgumentException unused2) {
                        return;
                    }
                }
                break;
        }
    }
}
