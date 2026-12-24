package w4;

/* JADX INFO: loaded from: classes.dex */
public final class c5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o5 f9718a;

    public c5(y7 y7Var) {
        this.f9718a = y7Var.f10392l;
    }

    public final boolean a() {
        o5 o5Var = this.f9718a;
        try {
            h.a aVarA = q4.b.a(o5Var.f10041a);
            if (aVarA != null) {
                return aVarA.b(128, "com.android.vending").versionCode >= 80837300;
            }
            p4 p4Var = o5Var.f10049i;
            o5.i(p4Var);
            p4Var.f10090n.d("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e9) {
            p4 p4Var2 = o5Var.f10049i;
            o5.i(p4Var2);
            p4Var2.f10090n.c(e9, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }
}
