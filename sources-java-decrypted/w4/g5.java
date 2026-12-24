package w4;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: loaded from: classes.dex */
public final class g5 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9839s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.w0 f9840t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f9841u;

    public /* synthetic */ g5(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.w0 w0Var, int i9) {
        this.f9839s = i9;
        this.f9840t = w0Var;
        this.f9841u = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f9839s;
        com.google.android.gms.internal.measurement.w0 w0Var = this.f9840t;
        AppMeasurementDynamiteService appMeasurementDynamiteService = this.f9841u;
        boolean z = false;
        switch (i9) {
            case 0:
                y6 y6VarR = appMeasurementDynamiteService.f3252a.r();
                y6VarR.o();
                y6VarR.v();
                y6VarR.y(new o2.a(y6VarR, y6VarR.K(false), w0Var, 11));
                break;
            default:
                g8 g8Var = appMeasurementDynamiteService.f3252a.f10052l;
                o5.h(g8Var);
                o5 o5Var = appMeasurementDynamiteService.f3252a;
                if (o5Var.A != null && o5Var.A.booleanValue()) {
                    z = true;
                }
                g8Var.M(w0Var, z);
                break;
        }
    }
}
