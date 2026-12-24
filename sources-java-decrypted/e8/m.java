package e8;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d8.c f4279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f4280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue f4281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4282e;

    public m(d8.f fVar, TimeUnit timeUnit) {
        v4.d.m(fVar, "taskRunner");
        v4.d.m(timeUnit, "timeUnit");
        this.f4282e = 5;
        this.f4278a = timeUnit.toNanos(5L);
        this.f4279b = fVar.f();
        this.f4280c = new l(this, a2.a.q(new StringBuilder(), b8.c.f2352g, " ConnectionPool"));
        this.f4281d = new ConcurrentLinkedQueue();
    }

    public final boolean a(a8.a aVar, i iVar, List list, boolean z) {
        v4.d.m(aVar, "address");
        v4.d.m(iVar, "call");
        for (k kVar : this.f4281d) {
            v4.d.l(kVar, "connection");
            synchronized (kVar) {
                if (z) {
                    if (kVar.f4265f == null) {
                        continue;
                    }
                }
                if (kVar.i(aVar, list)) {
                    iVar.b(kVar);
                    return true;
                }
            }
        }
        return false;
    }

    public final int b(k kVar, long j5) {
        byte[] bArr = b8.c.f2346a;
        ArrayList arrayList = kVar.f4274o;
        int i9 = 0;
        while (i9 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i9);
            if (reference.get() != null) {
                i9++;
            } else {
                String str = "A connection to " + kVar.f4276q.f381a.f369a + " was leaked. Did you forget to close a response body?";
                i8.n nVar = i8.n.f5268a;
                i8.n.f5268a.j(((g) reference).f4250a, str);
                arrayList.remove(i9);
                kVar.f4268i = true;
                if (arrayList.isEmpty()) {
                    kVar.f4275p = j5 - this.f4278a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
