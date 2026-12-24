package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import d.g0;
import java.io.File;
import k.a;
import r3.e;
import s4.h;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws Throwable {
        Bundle extras;
        File codeCacheDir;
        int i9;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            e.p(context, new a(8), new g0(28, this), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if (!"WRITE_SKIP_FILE".equals(string)) {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        g0 g0Var = new g0(28, this);
                        new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                        new r3.a(11, 1, g0Var, null).run();
                        return;
                    }
                    return;
                }
                g0 g0Var2 = new g0(28, this);
                try {
                    e.d(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                    new r3.a(10, 1, g0Var2, null).run();
                    return;
                } catch (PackageManager.NameNotFoundException e9) {
                    new r3.a(7, 1, g0Var2, e9).run();
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            g0 g0Var3 = new g0(28, this);
            if (Build.VERSION.SDK_INT >= 24) {
                Process.sendSignal(Process.myPid(), 10);
                i9 = 12;
            } else {
                i9 = 13;
            }
            g0Var3.j(i9, null);
            return;
        }
        if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
        g0 g0Var4 = new g0(28, this);
        if (!"DROP_SHADER_CACHE".equals(string2)) {
            g0Var4.j(16, null);
            return;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 24) {
            codeCacheDir = context.createDeviceProtectedStorageContext().getCodeCacheDir();
        } else {
            codeCacheDir = i10 >= 23 ? context.getCodeCacheDir() : context.getCacheDir();
        }
        g0Var4.j(h.v(codeCacheDir) ? 14 : 15, null);
    }
}
