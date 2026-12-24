package x1;

import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class k implements z5.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final WeakReference f10572s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final j f10573t = new j(this);

    public k(i iVar) {
        this.f10572s = new WeakReference(iVar);
    }

    @Override // z5.a
    public final void a(j.j jVar, d4.e eVar) {
        this.f10573t.a(jVar, eVar);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        i iVar = (i) this.f10572s.get();
        boolean zCancel = this.f10573t.cancel(z);
        if (zCancel && iVar != null) {
            iVar.f10568a = null;
            iVar.f10569b = null;
            iVar.f10570c.i(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f10573t.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f10573t.f10565s instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f10573t.isDone();
    }

    public final String toString() {
        return this.f10573t.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j5, TimeUnit timeUnit) {
        return this.f10573t.get(j5, timeUnit);
    }
}
