package r3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1.l f7969a = new x1.l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f7970b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static j6.d f7971c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return (Build.VERSION.SDK_INT >= 33 ? i.a(packageManager, context) : packageManager.getPackageInfo(context.getPackageName(), 0)).lastUpdateTime;
    }

    public static j6.d b() {
        j6.d dVar = new j6.d();
        f7971c = dVar;
        f7969a.i(dVar);
        return f7971c;
    }

    public static void c(Context context, boolean z) {
        j jVarA;
        int i9;
        if (z || f7971c == null) {
            synchronized (f7970b) {
                if (!z) {
                    try {
                        if (f7971c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 28 && i10 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i11 = 0;
                    boolean z8 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z9 = file2.exists() && length2 > 0;
                    try {
                        long jA = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                jVarA = j.a(file3);
                            } catch (IOException unused) {
                                b();
                                return;
                            }
                        } else {
                            jVarA = null;
                        }
                        if (jVarA != null && jVarA.f7967c == jA && (i9 = jVarA.f7966b) != 2) {
                            i11 = i9;
                        } else if (z8) {
                            i11 = 1;
                        } else if (z9) {
                            i11 = 2;
                        }
                        if (z && z9 && i11 != 1) {
                            i11 = 2;
                        }
                        j jVar = new j(1, (jVarA == null || jVarA.f7966b != 2 || i11 != 1 || length >= jVarA.f7968d) ? i11 : 3, jA, length2);
                        if (jVarA == null || !jVarA.equals(jVar)) {
                            try {
                                jVar.b(file3);
                            } catch (IOException unused2) {
                            }
                        }
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
