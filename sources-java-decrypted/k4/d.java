package k4;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import com.nezukosamp.game.R;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f6082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f6083b;

    static {
        boolean z = f.f6084a;
        f6082a = 12451000;
        f6083b = new d();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0213  */
    /* JADX WARN: Code duplicated, block: B:127:0x01fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0232 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:? A[LOOP:0: B:117:0x020b->B:143:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x0171  */
    /* JADX WARN: Code duplicated, block: B:93:0x018f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0191  */
    /* JADX WARN: Code duplicated, block: B:97:0x0196  */
    /* JADX WARN: Code duplicated, block: B:99:0x019a  */
    /* JADX WARN: Instruction removed from duplicated block: B:99:0x019a, please report this as an issue */
    public static int a(Context context, int i9) {
        boolean z;
        int i10;
        String strValueOf;
        String str;
        PackageInfo packageInfo;
        Iterator<PackageInstaller.SessionInfo> it;
        int i11;
        int i12;
        ApplicationInfo applicationInfo;
        boolean z8 = f.f6084a;
        try {
            context.getResources().getString(R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !f.f6086c.get()) {
            synchronized (m4.o.f6432a) {
                try {
                    if (!m4.o.f6433b) {
                        m4.o.f6433b = true;
                        try {
                            Bundle bundle = q4.b.a(context).f4718a.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                            if (bundle != null) {
                                bundle.getString("com.google.app.id");
                                m4.o.f6434c = bundle.getInt("com.google.android.gms.version");
                            }
                        } catch (PackageManager.NameNotFoundException e9) {
                            Log.wtf("MetadataValueReader", "This should never happen.", e9);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i13 = m4.o.f6434c;
            if (i13 == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if (i13 != 12451000) {
                throw new GooglePlayServicesIncorrectManifestValueException("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected " + f6082a + " but found " + i13 + ".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
            }
        }
        PackageManager packageManager = context.getPackageManager();
        if (s4.h.f8496i == null) {
            s4.h.f8496i = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        int i14 = 0;
        if (!s4.h.f8496i.booleanValue() || Build.VERSION.SDK_INT >= 24) {
            if (s4.h.f8497j == null) {
                s4.h.f8497j = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
            }
            if (!s4.h.f8497j.booleanValue() || ((i10 = Build.VERSION.SDK_INT) >= 26 && i10 < 30)) {
                if (s4.h.f8498k == null) {
                    s4.h.f8498k = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
                }
                if (s4.h.f8498k.booleanValue()) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        q4.a.o(i9 >= 0);
        String packageName = context.getPackageName();
        PackageManager packageManager2 = context.getPackageManager();
        if (z) {
            try {
                packageInfo = packageManager2.getPackageInfo("com.android.vending", 8256);
            } catch (PackageManager.NameNotFoundException unused2) {
                strValueOf = String.valueOf(packageName);
                str = " requires the Google Play Store, but it is missing.";
            }
        } else {
            packageInfo = null;
        }
        try {
            PackageInfo packageInfo2 = packageManager2.getPackageInfo("com.google.android.gms", 64);
            g.a(context);
            if (g.d(packageInfo2, true)) {
                if (z) {
                    q4.a.v(packageInfo);
                    if (!g.d(packageInfo, true)) {
                        strValueOf = String.valueOf(packageName);
                        str = " requires Google Play Store, but its signature is invalid.";
                    } else if (z || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                        i11 = packageInfo2.versionCode;
                        if (i11 == -1) {
                            i12 = -1;
                        } else {
                            i12 = i11 / 1000;
                        }
                        if (i12 < (i9 != -1 ? i9 / 1000 : -1)) {
                            Log.w("GooglePlayServicesUtil", "Google Play services out of date for " + packageName + ".  Requires " + i9 + " but found " + i11);
                            i14 = 2;
                        } else {
                            applicationInfo = packageInfo2.applicationInfo;
                            if (applicationInfo == null) {
                                try {
                                    applicationInfo = packageManager2.getApplicationInfo("com.google.android.gms", 0);
                                } catch (PackageManager.NameNotFoundException e10) {
                                    Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e10);
                                    i14 = 1;
                                }
                            }
                            if (!applicationInfo.enabled) {
                                i14 = 3;
                            }
                        }
                    } else {
                        strValueOf = String.valueOf(packageName);
                        str = " requires Google Play Store, but its signature doesn't match that of Google Play services.";
                    }
                } else {
                    if (z) {
                    }
                    i11 = packageInfo2.versionCode;
                    if (i11 == -1) {
                        i12 = -1;
                    } else {
                        i12 = i11 / 1000;
                    }
                    if (i12 < (i9 != -1 ? i9 / 1000 : -1)) {
                        Log.w("GooglePlayServicesUtil", "Google Play services out of date for " + packageName + ".  Requires " + i9 + " but found " + i11);
                        i14 = 2;
                    } else {
                        applicationInfo = packageInfo2.applicationInfo;
                        if (applicationInfo == null) {
                            applicationInfo = packageManager2.getApplicationInfo("com.google.android.gms", 0);
                        }
                        if (!applicationInfo.enabled) {
                            i14 = 3;
                        }
                    }
                }
                if (i14 != 18) {
                    if (i14 == 1) {
                        try {
                            it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
                            while (it.hasNext()) {
                                if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                                }
                            }
                            if (context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled) {
                            }
                        } catch (PackageManager.NameNotFoundException | Exception unused3) {
                        }
                    }
                    return i14;
                }
                return 18;
            }
            strValueOf = String.valueOf(packageName);
            str = " requires Google Play services, but their signature is invalid.";
            Log.w("GooglePlayServicesUtil", strValueOf.concat(str));
            i14 = 9;
        } catch (PackageManager.NameNotFoundException unused4) {
            Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
        }
        if (i14 != 18) {
            if (i14 == 1) {
                it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
                while (it.hasNext()) {
                    if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                    }
                }
                if (context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled) {
                }
            }
            return i14;
        }
        return 18;
    }
}
