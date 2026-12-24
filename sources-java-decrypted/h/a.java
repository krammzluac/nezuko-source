package h;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import w4.o5;
import w4.p4;

/* JADX INFO: loaded from: classes.dex */
public final class a implements androidx.emoji2.text.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4718a;

    @Override // androidx.emoji2.text.k
    public final void a(a6.b bVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new androidx.emoji2.text.a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new g6.d(this, bVar, threadPoolExecutor, 3));
    }

    public final PackageInfo b(int i9, String str) {
        return this.f4718a.getPackageManager().getPackageInfo(str, i9);
    }

    public final boolean c() {
        String nameForUid;
        if (Binder.getCallingUid() == Process.myUid()) {
            return q4.a.e0(this.f4718a);
        }
        if (Build.VERSION.SDK_INT < 26 || (nameForUid = this.f4718a.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return this.f4718a.getPackageManager().isInstantApp(nameForUid);
    }

    public final p4 d() {
        p4 p4Var = o5.c(this.f4718a, null, null).f10049i;
        o5.i(p4Var);
        return p4Var;
    }

    public a(Context context, int i9) {
        if (i9 != 3) {
            this.f4718a = context.getApplicationContext();
        } else {
            q4.a.v(context);
            this.f4718a = context;
        }
    }
}
