package w4;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class s5 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10171s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f10172t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f10173u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ long f10174v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f10175w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Object f10176x;

    public /* synthetic */ s5(Object obj, Object obj2, Object obj3, Object obj4, long j5, int i9) {
        this.f10171s = i9;
        this.f10172t = obj2;
        this.f10173u = obj3;
        this.f10175w = obj4;
        this.f10174v = j5;
        this.f10176x = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y7 y7Var;
        String str;
        Object obj = this.f10175w;
        v6 v6Var = null;
        int i9 = this.f10171s;
        Object obj2 = this.f10173u;
        Object obj3 = this.f10172t;
        Object obj4 = this.f10176x;
        switch (i9) {
            case 0:
                String str2 = (String) obj3;
                if (str2 == null) {
                    y7Var = ((q5) obj4).f10110a;
                    str = (String) obj2;
                    y7Var.f().o();
                    String str3 = y7Var.F;
                    if (str3 != null && !str3.equals(str)) {
                    }
                } else {
                    v6Var = new v6((String) obj, str2, this.f10174v);
                    y7Var = ((q5) obj4).f10110a;
                    str = (String) obj2;
                    y7Var.f().o();
                    String str4 = y7Var.F;
                    if (str4 != null) {
                        str4.equals(str);
                    }
                }
                y7Var.F = str;
                y7Var.E = v6Var;
                break;
            case 1:
                ((e6) obj4).G((String) obj3, (String) obj2, obj, this.f10174v);
                break;
            default:
                w6 w6Var = (w6) obj4;
                Bundle bundle = (Bundle) obj3;
                v6 v6Var2 = (v6) obj2;
                v6 v6Var3 = (v6) obj;
                long j5 = this.f10174v;
                if (bundle != null) {
                    bundle.remove("screen_name");
                    bundle.remove("screen_class");
                }
                w6Var.C(v6Var2, v6Var3, j5, true, w6Var.n().z("screen_view", bundle, null, false));
                break;
        }
    }
}
