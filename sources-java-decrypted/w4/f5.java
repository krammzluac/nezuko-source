package w4;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f5 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e5 f9828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9829c;

    public /* synthetic */ f5(e5 e5Var, String str, int i9) {
        this.f9827a = i9;
        this.f9828b = e5Var;
        this.f9829c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str = this.f9829c;
        e5 e5Var = this.f9828b;
        switch (this.f9827a) {
            case 0:
                return new com.google.android.gms.internal.measurement.o7(new g4.b(11, e5Var, str), 0);
            case 1:
                s3 s3VarE0 = e5Var.q().e0(str);
                HashMap map = new HashMap();
                map.put("platform", "android");
                map.put("package_name", str);
                map.put("gmp_version", 87000L);
                if (s3VarE0 != null) {
                    String strF = s3VarE0.f();
                    if (strF != null) {
                        map.put("app_version", strF);
                    }
                    map.put("app_version_int", Long.valueOf(s3VarE0.v()));
                    map.put("dynamite_version", Long.valueOf(s3VarE0.K()));
                }
                return map;
            default:
                return new com.google.android.gms.internal.measurement.h6(new f5(e5Var, str, 1));
        }
    }
}
