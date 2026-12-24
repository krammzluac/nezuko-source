package m8;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class i extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v f6567e;

    public i(v vVar) {
        v4.d.m(vVar, "delegate");
        this.f6567e = vVar;
    }

    @Override // m8.v
    public final v a() {
        return this.f6567e.a();
    }

    @Override // m8.v
    public final v b() {
        return this.f6567e.b();
    }

    @Override // m8.v
    public final long c() {
        return this.f6567e.c();
    }

    @Override // m8.v
    public final v d(long j5) {
        return this.f6567e.d(j5);
    }

    @Override // m8.v
    public final boolean e() {
        return this.f6567e.e();
    }

    @Override // m8.v
    public final void f() throws InterruptedIOException {
        this.f6567e.f();
    }

    @Override // m8.v
    public final v g(long j5, TimeUnit timeUnit) {
        v4.d.m(timeUnit, "unit");
        return this.f6567e.g(j5, timeUnit);
    }
}
