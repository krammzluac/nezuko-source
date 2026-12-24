package n6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final f f6760s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final f f6761t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final f f6762u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ f[] f6763v;

    static {
        f fVar = new f("OK", 0);
        f6760s = fVar;
        f fVar2 = new f("BAD_CONFIG", 1);
        f6761t = fVar2;
        f fVar3 = new f("AUTH_ERROR", 2);
        f6762u = fVar3;
        f6763v = new f[]{fVar, fVar2, fVar3};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f6763v.clone();
    }
}
