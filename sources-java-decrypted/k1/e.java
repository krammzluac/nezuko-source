package k1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final e f5771s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final e f5772t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final e f5773u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final e f5774v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final e f5775w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ e[] f5776x;

    static {
        e eVar = new e("Paragraph", 0);
        f5771s = eVar;
        e eVar2 = new e("Span", 1);
        f5772t = eVar2;
        e eVar3 = new e("VerbatimTts", 2);
        f5773u = eVar3;
        e eVar4 = new e("Url", 3);
        f5774v = eVar4;
        e eVar5 = new e("String", 4);
        f5775w = eVar5;
        f5776x = new e[]{eVar, eVar2, eVar3, eVar4, eVar5};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f5776x.clone();
    }
}
