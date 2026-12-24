package s7;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f8601a;

    static {
        String property;
        e0 e0Var;
        int i9 = x7.x.f10679a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null || !Boolean.parseBoolean(property)) {
            e0Var = a0.B;
        } else {
            y7.d dVar = h0.f8626a;
            c7.g gVar = x7.q.f10673a;
            t7.c cVar = ((t7.c) gVar).f8836x;
            e0Var = !(gVar instanceof e0) ? a0.B : (e0) gVar;
        }
        f8601a = e0Var;
    }
}
