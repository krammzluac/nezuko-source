package s7;

/* JADX INFO: loaded from: classes.dex */
public final class s1 extends u {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f8664u = 0;

    static {
        new s1();
    }

    @Override // s7.u
    public final void I(c7.j jVar, Runnable runnable) {
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // s7.u
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
