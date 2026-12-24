package d8;

import androidx.fragment.app.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f4041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Logger f4042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n0 f4043j = new n0(19, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4046c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f4050g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4044a = 10000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f4047d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f4048e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f4049f = new e(this);

    static {
        String str = b8.c.f2352g + " TaskRunner";
        v4.d.m(str, "name");
        f4041h = new f(new d(new b8.b(str, true)));
        Logger logger = Logger.getLogger(f.class.getName());
        v4.d.l(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        f4042i = logger;
    }

    public f(d dVar) {
        this.f4050g = dVar;
    }

    public static final void a(f fVar, a aVar) {
        fVar.getClass();
        byte[] bArr = b8.c.f2346a;
        Thread threadCurrentThread = Thread.currentThread();
        v4.d.l(threadCurrentThread, "currentThread");
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(aVar.f4029c);
        try {
            long jA = aVar.a();
            synchronized (fVar) {
                fVar.b(aVar, jA);
            }
        } finally {
            synchronized (fVar) {
                fVar.b(aVar, -1L);
                threadCurrentThread.setName(name);
            }
        }
    }

    public final void b(a aVar, long j5) {
        byte[] bArr = b8.c.f2346a;
        c cVar = aVar.f4027a;
        v4.d.j(cVar);
        if (cVar.f4034b != aVar) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean z = cVar.f4036d;
        cVar.f4036d = false;
        cVar.f4034b = null;
        this.f4047d.remove(cVar);
        if (j5 != -1 && !z && !cVar.f4033a) {
            cVar.d(aVar, j5, true);
        }
        if (!cVar.f4035c.isEmpty()) {
            this.f4048e.add(cVar);
        }
    }

    public final a c() {
        boolean z;
        byte[] bArr = b8.c.f2346a;
        while (true) {
            ArrayList arrayList = this.f4048e;
            if (arrayList.isEmpty()) {
                return null;
            }
            d dVar = this.f4050g;
            dVar.getClass();
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                a aVar2 = (a) ((c) it.next()).f4035c.get(0);
                long jMax = Math.max(0L, aVar2.f4028b - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar != null) {
                        z = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                byte[] bArr2 = b8.c.f2346a;
                aVar.f4028b = -1L;
                c cVar = aVar.f4027a;
                v4.d.j(cVar);
                cVar.f4035c.remove(aVar);
                arrayList.remove(cVar);
                cVar.f4034b = aVar;
                this.f4047d.add(cVar);
                if (z || (!this.f4045b && (!arrayList.isEmpty()))) {
                    e eVar = this.f4049f;
                    v4.d.m(eVar, "runnable");
                    dVar.f4039a.execute(eVar);
                }
                return aVar;
            }
            if (this.f4045b) {
                if (jMin < this.f4046c - jNanoTime) {
                    notify();
                }
                return null;
            }
            this.f4045b = true;
            this.f4046c = jNanoTime + jMin;
            try {
                try {
                    long j5 = jMin / 1000000;
                    Long.signum(j5);
                    long j9 = jMin - (1000000 * j5);
                    if (j5 > 0 || jMin > 0) {
                        wait(j5, (int) j9);
                    }
                } catch (InterruptedException unused) {
                    d();
                }
                this.f4045b = false;
            } catch (Throwable th) {
                this.f4045b = false;
                throw th;
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.f4047d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((c) arrayList.get(size)).b();
        }
        ArrayList arrayList2 = this.f4048e;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c cVar = (c) arrayList2.get(size2);
            cVar.b();
            if (cVar.f4035c.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
    }

    public final void e(c cVar) {
        v4.d.m(cVar, "taskQueue");
        byte[] bArr = b8.c.f2346a;
        if (cVar.f4034b == null) {
            boolean z = !cVar.f4035c.isEmpty();
            ArrayList arrayList = this.f4048e;
            if (z) {
                v4.d.m(arrayList, "$this$addIfAbsent");
                if (!arrayList.contains(cVar)) {
                    arrayList.add(cVar);
                }
            } else {
                arrayList.remove(cVar);
            }
        }
        boolean z8 = this.f4045b;
        d dVar = this.f4050g;
        dVar.getClass();
        if (z8) {
            notify();
            return;
        }
        e eVar = this.f4049f;
        v4.d.m(eVar, "runnable");
        dVar.f4039a.execute(eVar);
    }

    public final c f() {
        int i9;
        synchronized (this) {
            i9 = this.f4044a;
            this.f4044a = i9 + 1;
        }
        return new c(this, a2.a.k("Q", i9));
    }
}
