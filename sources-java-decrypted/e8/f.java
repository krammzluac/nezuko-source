package e8;

import a8.r;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile AtomicInteger f4247s = new AtomicInteger(0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final a8.e f4248t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ i f4249u;

    public f(i iVar, u6.k kVar) {
        this.f4249u = iVar;
        this.f4248t = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f6.b bVar;
        String str = "OkHttp " + ((r) this.f4249u.I.f5544c).f();
        Thread threadCurrentThread = Thread.currentThread();
        v4.d.l(threadCurrentThread, "currentThread");
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(str);
        try {
            this.f4249u.f4255u.h();
            boolean z = false;
            try {
                try {
                    try {
                        ((u6.k) this.f4248t).b(this.f4249u.f());
                        bVar = this.f4249u.H.f482s;
                    } catch (IOException e9) {
                        e = e9;
                        z = true;
                        if (z) {
                            i8.n nVar = i8.n.f5268a;
                            i8.n nVar2 = i8.n.f5268a;
                            String str2 = "Callback failure for " + i.a(this.f4249u);
                            nVar2.getClass();
                            i8.n.i(str2, 4, e);
                        } else {
                            ((u6.k) this.f4248t).a();
                        }
                        bVar = this.f4249u.H.f482s;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        this.f4249u.d();
                        if (!z) {
                            i8.d.b(new IOException("canceled due to " + th), th);
                            ((u6.k) this.f4248t).a();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.f4249u.H.f482s.f(this);
                    throw th2;
                }
            } catch (IOException e10) {
                e = e10;
            } catch (Throwable th3) {
                th = th3;
            }
            bVar.f(this);
            threadCurrentThread.setName(name);
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
