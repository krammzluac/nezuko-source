package l0;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7.c f6246a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6248c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0.h f6251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f6252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y f6254i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f6247b = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s.t f6249d = new s.t(4, this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p.d0 f6250e = new p.d0(8, this);

    public z(androidx.compose.ui.platform.s sVar) {
        this.f6246a = sVar;
        d0.h hVar = new d0.h();
        hVar.f3807s = new y[16];
        hVar.f3809u = 0;
        this.f6251f = hVar;
    }

    public static final boolean a(z zVar) {
        boolean z;
        Set set;
        synchronized (zVar.f6251f) {
            z = zVar.f6248c;
        }
        if (z) {
            return false;
        }
        boolean z8 = false;
        while (true) {
            AtomicReference atomicReference = zVar.f6247b;
            Object obj = atomicReference.get();
            Set set2 = null;
            objSubList = null;
            Object objSubList = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        c0.e0.q("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                }
                Object obj2 = objSubList;
                while (true) {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set2 = set;
                    } else if (atomicReference.get() != obj) {
                    }
                }
            }
            if (set2 == null) {
                return z8;
            }
            synchronized (zVar.f6251f) {
                d0.h hVar = zVar.f6251f;
                int i9 = hVar.f3809u;
                if (i9 > 0) {
                    Object[] objArr = hVar.f3807s;
                    int i10 = 0;
                    do {
                        z8 = ((y) objArr[i10]).b(set2) || z8;
                        i10++;
                    } while (i10 < i9);
                }
            }
        }
    }
}
