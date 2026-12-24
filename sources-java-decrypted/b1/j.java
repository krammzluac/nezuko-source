package b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final j f2201s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final j f2202t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final j f2203u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ j[] f2204v;

    static {
        j jVar = new j("Initial", 0);
        f2201s = jVar;
        j jVar2 = new j("Main", 1);
        f2202t = jVar2;
        j jVar3 = new j("Final", 2);
        f2203u = jVar3;
        f2204v = new j[]{jVar, jVar2, jVar3};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f2204v.clone();
    }
}
