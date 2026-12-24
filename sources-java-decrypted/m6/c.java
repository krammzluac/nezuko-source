package m6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final c f6539s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final c f6540t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c f6541u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final c f6542v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final c f6543w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ c[] f6544x;

    static {
        c cVar = new c("ATTEMPT_MIGRATION", 0);
        f6539s = cVar;
        c cVar2 = new c("NOT_GENERATED", 1);
        f6540t = cVar2;
        c cVar3 = new c("UNREGISTERED", 2);
        f6541u = cVar3;
        c cVar4 = new c("REGISTERED", 3);
        f6542v = cVar4;
        c cVar5 = new c("REGISTER_ERROR", 4);
        f6543w = cVar5;
        f6544x = new c[]{cVar, cVar2, cVar3, cVar4, cVar5};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f6544x.clone();
    }
}
