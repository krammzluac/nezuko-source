package q6;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Trace;
import com.google.firebase.FirebaseCommonRegistrar;
import f6.f;
import g6.j;
import j.d4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7459s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f7460t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7461u;

    public /* synthetic */ d(int i9, Object obj, String str) {
        this.f7459s = i9;
        this.f7460t = str;
        this.f7461u = obj;
    }

    @Override // f6.f
    public final Object b(d4 d4Var) {
        int i9 = this.f7459s;
        Object obj = this.f7461u;
        String str = this.f7460t;
        switch (i9) {
            case 0:
                Context context = (Context) d4Var.b(Context.class);
                int i10 = ((j) ((e) obj)).f4688s;
                String strValueOf = "";
                switch (i10) {
                    case 4:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            strValueOf = String.valueOf(applicationInfo.targetSdkVersion);
                        }
                        break;
                    case 5:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null && Build.VERSION.SDK_INT >= 24) {
                            strValueOf = String.valueOf(applicationInfo2.minSdkVersion);
                        }
                        break;
                    case 6:
                        int i11 = Build.VERSION.SDK_INT;
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            strValueOf = "tv";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            strValueOf = "watch";
                        } else if (i11 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            strValueOf = "auto";
                        } else if (i11 >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            strValueOf = "embedded";
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            strValueOf = FirebaseCommonRegistrar.a(installerPackageName);
                        }
                        break;
                }
                return new a(str, strValueOf);
            default:
                f6.c cVar = (f6.c) obj;
                try {
                    Trace.beginSection(str);
                    return cVar.f4375f.b(d4Var);
                } finally {
                    Trace.endSection();
                }
        }
    }
}
