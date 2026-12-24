package r1;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f7812a;

    static {
        f7812a = Build.VERSION.SDK_INT >= 24 ? new b() : new j6.d();
    }
}
