package e3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f4167s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f4168t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f4169u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f4170v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f4171w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ a[] f4172x;

    static {
        a aVar = new a("PENALTY_LOG", 0);
        f4167s = aVar;
        a aVar2 = new a("PENALTY_DEATH", 1);
        f4168t = aVar2;
        a aVar3 = new a("DETECT_FRAGMENT_REUSE", 2);
        f4169u = aVar3;
        a aVar4 = new a("DETECT_FRAGMENT_TAG_USAGE", 3);
        f4170v = aVar4;
        a aVar5 = new a("DETECT_RETAIN_INSTANCE_USAGE", 4);
        a aVar6 = new a("DETECT_SET_USER_VISIBLE_HINT", 5);
        a aVar7 = new a("DETECT_TARGET_FRAGMENT_USAGE", 6);
        a aVar8 = new a("DETECT_WRONG_FRAGMENT_CONTAINER", 7);
        f4171w = aVar8;
        f4172x = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f4172x.clone();
    }
}
