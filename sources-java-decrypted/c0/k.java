package c0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends IllegalStateException {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f2527s;

    public k(String str) {
        v4.d.m(str, "message");
        this.f2527s = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f2527s;
    }
}
