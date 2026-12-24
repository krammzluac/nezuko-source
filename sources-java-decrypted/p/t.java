package p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final t f6973s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final t f6974t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final t f6975u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ t[] f6976v;

    static {
        t tVar = new t("PreEnter", 0);
        f6973s = tVar;
        t tVar2 = new t("Visible", 1);
        f6974t = tVar2;
        t tVar3 = new t("PostExit", 2);
        f6975u = tVar3;
        f6976v = new t[]{tVar, tVar2, tVar3};
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f6976v.clone();
    }
}
