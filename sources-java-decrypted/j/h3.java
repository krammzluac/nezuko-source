package j;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Method f5367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Method f5368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Method f5369c;

    public /* synthetic */ h3(Method method, Method method2, Method method3) {
        this.f5367a = method;
        this.f5368b = method2;
        this.f5369c = method3;
    }

    public static void a() {
        if (Build.VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }
}
