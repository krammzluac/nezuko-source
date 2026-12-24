package u7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f9016s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f9017t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f9018u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ a[] f9019v;

    static {
        a aVar = new a("SUSPEND", 0);
        f9016s = aVar;
        a aVar2 = new a("DROP_OLDEST", 1);
        f9017t = aVar2;
        a aVar3 = new a("DROP_LATEST", 2);
        f9018u = aVar3;
        f9019v = new a[]{aVar, aVar2, aVar3};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f9019v.clone();
    }
}
