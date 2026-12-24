package w0;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i7.a f9574a;

    public abstract void a(u0.h hVar);

    public i7.a b() {
        return this.f9574a;
    }

    public final void c() {
        i7.a aVarB = b();
        if (aVarB != null) {
            aVarB.invoke();
        }
    }

    public void d(i7.a aVar) {
        this.f9574a = aVar;
    }
}
