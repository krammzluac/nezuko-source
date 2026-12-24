package v7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final e0 f9315s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final e0 f9316t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final e0 f9317u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ e0[] f9318v;

    static {
        e0 e0Var = new e0("START", 0);
        f9315s = e0Var;
        e0 e0Var2 = new e0("STOP", 1);
        f9316t = e0Var2;
        e0 e0Var3 = new e0("STOP_AND_RESET_REPLAY_CACHE", 2);
        f9317u = e0Var3;
        f9318v = new e0[]{e0Var, e0Var2, e0Var3};
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) f9318v.clone();
    }
}
