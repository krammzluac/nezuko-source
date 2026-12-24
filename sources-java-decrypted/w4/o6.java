package w4;

import com.google.android.gms.internal.measurement.ua;

/* JADX INFO: loaded from: classes.dex */
public final class o6 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10066s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f10067t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f10068u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f10069v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f10070w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ o4 f10071x;

    public o6(e6 e6Var, a6 a6Var, long j5, boolean z, a6 a6Var2) {
        this.f10069v = a6Var;
        this.f10067t = j5;
        this.f10068u = z;
        this.f10070w = a6Var2;
        this.f10071x = e6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f10066s;
        Object obj = this.f10070w;
        Object obj2 = this.f10069v;
        o4 o4Var = this.f10071x;
        switch (i9) {
            case 0:
                e6 e6Var = (e6) o4Var;
                a6 a6Var = (a6) obj2;
                e6Var.K(a6Var);
                e6.M(e6Var, a6Var, this.f10067t, false, this.f10068u);
                ua.a();
                if (e6Var.k().A(null, y.f10344r0)) {
                    e6.N(e6Var, a6Var, (a6) obj);
                }
                break;
            default:
                ((w6) o4Var).C((v6) obj2, (v6) obj, this.f10067t, this.f10068u, null);
                break;
        }
    }

    public o6(w6 w6Var, v6 v6Var, v6 v6Var2, long j5, boolean z) {
        this.f10069v = v6Var;
        this.f10070w = v6Var2;
        this.f10067t = j5;
        this.f10068u = z;
        this.f10071x = w6Var;
    }
}
