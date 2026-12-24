package q0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class p implements o {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p f7368s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p f7369t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final p f7370u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p f7371v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ p[] f7372w;

    static {
        p pVar = new p("Active", 0);
        f7368s = pVar;
        p pVar2 = new p("ActiveParent", 1);
        f7369t = pVar2;
        p pVar3 = new p("Captured", 2);
        f7370u = pVar3;
        p pVar4 = new p("Inactive", 3);
        f7371v = pVar4;
        f7372w = new p[]{pVar, pVar2, pVar3, pVar4};
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f7372w.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return true;
            }
            if (iOrdinal != 3) {
                throw new androidx.fragment.app.q();
            }
        }
        return false;
    }
}
