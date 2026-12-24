package y3;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f10811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f10812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f10813c;

    static {
        int i9 = Build.VERSION.SDK_INT;
        f10811a = true;
        f10812b = true;
        f10813c = i9 >= 28;
    }
}
