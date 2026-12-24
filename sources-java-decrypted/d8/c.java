package d8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f4034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f4037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4038f;

    public c(f fVar, String str) {
        v4.d.m(fVar, "taskRunner");
        v4.d.m(str, "name");
        this.f4037e = fVar;
        this.f4038f = str;
        this.f4035c = new ArrayList();
    }

    public final void a() {
        byte[] bArr = b8.c.f2346a;
        synchronized (this.f4037e) {
            if (b()) {
                this.f4037e.e(this);
            }
        }
    }

    public final boolean b() {
        a aVar = this.f4034b;
        if (aVar != null && aVar.f4030d) {
            this.f4036d = true;
        }
        ArrayList arrayList = this.f4035c;
        boolean z = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((a) arrayList.get(size)).f4030d) {
                a aVar2 = (a) arrayList.get(size);
                f fVar = f.f4041h;
                if (f.f4042i.isLoggable(Level.FINE)) {
                    z.j(aVar2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(a aVar, long j5) {
        v4.d.m(aVar, "task");
        synchronized (this.f4037e) {
            if (!this.f4033a) {
                if (d(aVar, j5, false)) {
                    this.f4037e.e(this);
                }
            } else if (aVar.f4030d) {
                f.f4043j.getClass();
                if (f.f4042i.isLoggable(Level.FINE)) {
                    z.j(aVar, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                f.f4043j.getClass();
                if (f.f4042i.isLoggable(Level.FINE)) {
                    z.j(aVar, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean d(a aVar, long j5, boolean z) {
        String strZ;
        String str;
        v4.d.m(aVar, "task");
        c cVar = aVar.f4027a;
        if (cVar != this) {
            if (cVar != null) {
                throw new IllegalStateException("task is in multiple queues".toString());
            }
            aVar.f4027a = this;
        }
        this.f4037e.f4050g.getClass();
        long jNanoTime = System.nanoTime();
        long j9 = jNanoTime + j5;
        ArrayList arrayList = this.f4035c;
        int iIndexOf = arrayList.indexOf(aVar);
        if (iIndexOf != -1) {
            if (aVar.f4028b <= j9) {
                f fVar = f.f4041h;
                if (f.f4042i.isLoggable(Level.FINE)) {
                    z.j(aVar, this, "already scheduled");
                }
                return false;
            }
            arrayList.remove(iIndexOf);
        }
        aVar.f4028b = j9;
        f fVar2 = f.f4041h;
        if (f.f4042i.isLoggable(Level.FINE)) {
            long j10 = j9 - jNanoTime;
            if (z) {
                strZ = z.z(j10);
                str = "run again after ";
            } else {
                strZ = z.z(j10);
                str = "scheduled after ";
            }
            z.j(aVar, this, str.concat(strZ));
        }
        Iterator it = arrayList.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((a) it.next()).f4028b - jNanoTime > j5) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = arrayList.size();
        }
        arrayList.add(size, aVar);
        return size == 0;
    }

    public final void e() {
        byte[] bArr = b8.c.f2346a;
        synchronized (this.f4037e) {
            this.f4033a = true;
            if (b()) {
                this.f4037e.e(this);
            }
        }
    }

    public final String toString() {
        return this.f4038f;
    }
}
