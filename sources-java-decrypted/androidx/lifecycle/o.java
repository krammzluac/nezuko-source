package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final o f1573s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final o f1574t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o f1575u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final o f1576v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final o f1577w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ o[] f1578x;

    static {
        o oVar = new o("DESTROYED", 0);
        f1573s = oVar;
        o oVar2 = new o("INITIALIZED", 1);
        f1574t = oVar2;
        o oVar3 = new o("CREATED", 2);
        f1575u = oVar3;
        o oVar4 = new o("STARTED", 3);
        f1576v = oVar4;
        o oVar5 = new o("RESUMED", 4);
        f1577w = oVar5;
        f1578x = new o[]{oVar, oVar2, oVar3, oVar4, oVar5};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f1578x.clone();
    }
}
