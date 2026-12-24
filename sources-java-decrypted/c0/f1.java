package c0;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class f1 implements d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7.e f2475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x7.e f2476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s7.n1 f2477c;

    public f1(c7.j jVar, i7.e eVar) {
        v4.d.m(jVar, "parentCoroutineContext");
        v4.d.m(eVar, "task");
        this.f2475a = eVar;
        this.f2476b = j7.v.a(jVar);
    }

    @Override // c0.d2
    public final void a() {
        s7.n1 n1Var = this.f2477c;
        if (n1Var != null) {
            n1Var.a(null);
        }
        this.f2477c = null;
    }

    @Override // c0.d2
    public final void b() {
        s7.n1 n1Var = this.f2477c;
        if (n1Var != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            n1Var.a(cancellationException);
        }
        this.f2477c = j7.v.o(this.f2476b, null, 0, this.f2475a, 3);
    }

    @Override // c0.d2
    public final void c() {
        s7.n1 n1Var = this.f2477c;
        if (n1Var != null) {
            n1Var.a(null);
        }
        this.f2477c = null;
    }
}
