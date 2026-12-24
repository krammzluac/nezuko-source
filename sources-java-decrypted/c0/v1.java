package c0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class v1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final v1 f2638s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final v1 f2639t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final v1 f2640u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final v1 f2641v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final v1 f2642w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final v1 f2643x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ v1[] f2644y;

    static {
        v1 v1Var = new v1("ShutDown", 0);
        f2638s = v1Var;
        v1 v1Var2 = new v1("ShuttingDown", 1);
        f2639t = v1Var2;
        v1 v1Var3 = new v1("Inactive", 2);
        f2640u = v1Var3;
        v1 v1Var4 = new v1("InactivePendingWork", 3);
        f2641v = v1Var4;
        v1 v1Var5 = new v1("Idle", 4);
        f2642w = v1Var5;
        v1 v1Var6 = new v1("PendingWork", 5);
        f2643x = v1Var6;
        f2644y = new v1[]{v1Var, v1Var2, v1Var3, v1Var4, v1Var5, v1Var6};
    }

    public static v1 valueOf(String str) {
        return (v1) Enum.valueOf(v1.class, str);
    }

    public static v1[] values() {
        return (v1[]) f2644y.clone();
    }
}
