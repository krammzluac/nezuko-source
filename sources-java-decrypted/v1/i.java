package v1;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f9103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f9104c;

    static {
        a(0.0f);
        a(0.5f);
        f9102a = 0.5f;
        a(-1.0f);
        f9103b = -1.0f;
        a(1.0f);
        f9104c = 1.0f;
    }

    public static void a(float f9) {
        if ((0.0f > f9 || f9 > 1.0f) && f9 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1".toString());
        }
    }
}
