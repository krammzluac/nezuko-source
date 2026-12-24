package w4;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i6 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9892s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f9893t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f9894u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f9895v;

    public /* synthetic */ i6(e6 e6Var, Bundle bundle, long j5) {
        this.f9894u = e6Var;
        this.f9895v = bundle;
        this.f9893t = j5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9892s) {
            case 0:
                e6 e6Var = (e6) this.f9894u;
                Bundle bundle = (Bundle) this.f9895v;
                long j5 = this.f9893t;
                if (!TextUtils.isEmpty(e6Var.p().z())) {
                    e6Var.e().f10087k.d("Using developer consent only; google app id found");
                } else {
                    e6Var.z(bundle, 0, j5);
                }
                break;
            default:
                ((w6) this.f9895v).D((v6) this.f9894u, false, this.f9893t);
                w6 w6Var = (w6) this.f9895v;
                w6Var.f10267e = null;
                y6 y6VarT = w6Var.t();
                y6VarT.o();
                y6VarT.v();
                y6VarT.y(new j.j(y6VarT, 20, (Object) null));
                break;
        }
    }

    public i6(w6 w6Var, v6 v6Var, long j5) {
        this.f9894u = v6Var;
        this.f9893t = j5;
        this.f9895v = w6Var;
    }
}
