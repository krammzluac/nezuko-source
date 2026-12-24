package x1;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Throwable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10547s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i9, String str) {
        super(str);
        this.f10547s = i9;
    }

    private synchronized void a() {
    }

    private synchronized void b() {
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        switch (this.f10547s) {
            case 0:
                a();
                return this;
            default:
                b();
                return this;
        }
    }
}
