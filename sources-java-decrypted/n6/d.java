package n6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f6752s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f6753t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ d[] f6754u;

    static {
        d dVar = new d("OK", 0);
        f6752s = dVar;
        d dVar2 = new d("BAD_CONFIG", 1);
        f6753t = dVar2;
        f6754u = new d[]{dVar, dVar2};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f6754u.clone();
    }
}
