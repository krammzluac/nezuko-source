package e8;

import java.net.Socket;

/* JADX INFO: loaded from: classes.dex */
public final class l extends d8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f4277e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, String str) {
        super(str, true);
        this.f4277e = mVar;
    }

    @Override // d8.a
    public final long a() {
        m mVar = this.f4277e;
        long jNanoTime = System.nanoTime();
        int i9 = 0;
        long j5 = Long.MIN_VALUE;
        k kVar = null;
        int i10 = 0;
        for (k kVar2 : mVar.f4281d) {
            v4.d.l(kVar2, "connection");
            synchronized (kVar2) {
                if (mVar.b(kVar2, jNanoTime) > 0) {
                    i10++;
                } else {
                    i9++;
                    long j9 = jNanoTime - kVar2.f4275p;
                    if (j9 > j5) {
                        kVar = kVar2;
                        j5 = j9;
                    }
                }
            }
        }
        long j10 = mVar.f4278a;
        if (j5 < j10 && i9 <= mVar.f4282e) {
            if (i9 > 0) {
                return j10 - j5;
            }
            if (i10 > 0) {
                return j10;
            }
            return -1L;
        }
        v4.d.j(kVar);
        synchronized (kVar) {
            if (!(!kVar.f4274o.isEmpty()) && kVar.f4275p + j5 == jNanoTime) {
                kVar.f4268i = true;
                mVar.f4281d.remove(kVar);
                Socket socket = kVar.f4262c;
                v4.d.j(socket);
                b8.c.c(socket);
                if (!mVar.f4281d.isEmpty()) {
                    return 0L;
                }
                mVar.f4279b.a();
                return 0L;
            }
            return 0L;
        }
    }
}
