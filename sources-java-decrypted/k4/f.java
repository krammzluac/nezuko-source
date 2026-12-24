package k4;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f6084a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f6085b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f6086c;

    static {
        new AtomicBoolean();
        f6086c = new AtomicBoolean();
    }

    public static boolean a(Context context) {
        if (!f6085b) {
            try {
                try {
                    PackageInfo packageInfoB = q4.b.a(context).b(64, "com.google.android.gms");
                    g.a(context);
                    if (packageInfoB == null || g.d(packageInfoB, false) || !g.d(packageInfoB, true)) {
                        f6084a = false;
                    } else {
                        f6084a = true;
                    }
                } catch (PackageManager.NameNotFoundException e9) {
                    Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e9);
                }
                f6085b = true;
            } catch (Throwable th) {
                f6085b = true;
                throw th;
            }
        }
        return f6084a || !"user".equals(Build.TYPE);
    }
}
