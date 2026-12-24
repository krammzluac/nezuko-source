package g1;

/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f4624a;

    static {
        u uVar = new u(1);
        uVar.f6641u = -1;
        f4624a = uVar;
    }

    public static final int a(n0.m mVar, n0.m mVar2) {
        v4.d.m(mVar, "prev");
        v4.d.m(mVar2, "next");
        if (v4.d.c(mVar, mVar2)) {
            return 2;
        }
        return mVar.getClass() == mVar2.getClass() ? 1 : 0;
    }
}
