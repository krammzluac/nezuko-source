package y7;

import androidx.fragment.app.n0;
import java.util.concurrent.TimeUnit;
import x7.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f10923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f10926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f10927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n0 f10928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n0 f10929h;

    static {
        String property;
        int i9 = x.f10679a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f10922a = property;
        f10923b = v4.d.n0("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i10 = x.f10679a;
        if (i10 < 2) {
            i10 = 2;
        }
        f10924c = v4.d.o0("kotlinx.coroutines.scheduler.core.pool.size", i10, 1, 0, 8);
        f10925d = v4.d.o0("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f10926e = TimeUnit.SECONDS.toNanos(v4.d.n0("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f10927f = f.f10917m;
        f10928g = new n0(0);
        f10929h = new n0(1);
    }
}
