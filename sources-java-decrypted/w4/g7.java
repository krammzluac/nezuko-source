package w4;

import android.content.ComponentName;

/* JADX INFO: loaded from: classes.dex */
public final class g7 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9843s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ f7 f9844t;

    public /* synthetic */ g7(f7 f7Var, int i9) {
        this.f9843s = i9;
        this.f9844t = f7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f9843s;
        f7 f7Var = this.f9844t;
        switch (i9) {
            case 0:
                y6 y6Var = f7Var.f9833c;
                y6Var.f10375d = null;
                y6Var.I();
                break;
            default:
                y6 y6Var2 = f7Var.f9833c;
                ComponentName componentName = new ComponentName(f7Var.f9833c.b(), "com.google.android.gms.measurement.AppMeasurementService");
                y6Var2.o();
                if (y6Var2.f10375d != null) {
                    y6Var2.f10375d = null;
                    y6Var2.e().f10090n.c(componentName, "Disconnected from device MeasurementService");
                    y6Var2.o();
                    y6Var2.D();
                }
                break;
        }
    }
}
