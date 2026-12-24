package s;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0.h f8016a;

    public b() {
        d0.h hVar = new d0.h();
        hVar.f3807s = new c[16];
        hVar.f3809u = 0;
        this.f8016a = hVar;
    }

    public final void a(CancellationException cancellationException) {
        d0.h hVar = this.f8016a;
        int i9 = hVar.f3809u;
        s7.g[] gVarArr = new s7.g[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            gVarArr[i10] = ((c) hVar.f3807s[i10]).f8030b;
        }
        for (int i11 = 0; i11 < i9; i11++) {
            gVarArr[i11].w(cancellationException);
        }
        if (!hVar.j()) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final void b() {
        d0.h hVar = this.f8016a;
        int i9 = 0;
        int i10 = new o7.e(0, hVar.f3809u - 1, 1).f6870t;
        if (i10 >= 0) {
            while (true) {
                ((c) hVar.f3807s[i9]).f8030b.resumeWith(y6.l.f10897a);
                if (i9 == i10) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        hVar.g();
    }
}
