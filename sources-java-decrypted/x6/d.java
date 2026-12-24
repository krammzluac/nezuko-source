package x6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f10619s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f10620t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final d f10621u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final d f10622v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ d[] f10623w;

    static {
        d dVar = new d(r6."NONE", 0);
        f10619s = dVar;
        d dVar2 = new d(r6."DXT", 1);
        f10620t = dVar2;
        d dVar3 = new d(r6."PVR", 2);
        f10621u = dVar3;
        d dVar4 = new d(r6."ETC", 3);
        f10622v = dVar4;
        f10623w = new d[]{dVar, dVar2, dVar3, dVar4};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f10623w.clone();
    }
}
