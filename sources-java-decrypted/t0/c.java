package t0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f8710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f8711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f8712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f8713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f8714e = 0;

    static {
        long j5 = 3;
        long j9 = j5 << 32;
        f8710a = (((long) 0) & 4294967295L) | j9;
        f8711b = (((long) 1) & 4294967295L) | j9;
        f8712c = j9 | (((long) 2) & 4294967295L);
        f8713d = (j5 & 4294967295L) | (((long) 4) << 32);
    }

    public static final boolean a(long j5, long j9) {
        return j5 == j9;
    }

    public static String b(long j5) {
        if (a(j5, f8710a)) {
            return "Rgb";
        }
        if (a(j5, f8711b)) {
            return "Xyz";
        }
        if (a(j5, f8712c)) {
            return "Lab";
        }
        return a(j5, f8713d) ? "Cmyk" : "Unknown";
    }
}
