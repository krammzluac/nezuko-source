package y7;

import s7.q0;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends q0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b f10918u;

    public g(int i9, int i10, long j5, String str) {
        this.f10918u = new b(i9, i10, j5, str);
    }

    @Override // s7.u
    public final void I(c7.j jVar, Runnable runnable) {
        b.e(this.f10918u, runnable, false, 6);
    }
}
