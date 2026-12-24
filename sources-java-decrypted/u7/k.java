package u7;

import java.util.concurrent.atomic.AtomicReferenceArray;
import s7.v1;
import s7.z;
import x7.v;

/* JADX INFO: loaded from: classes.dex */
public final class k extends v {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c f9054w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final AtomicReferenceArray f9055x;

    public k(long j5, k kVar, c cVar, int i9) {
        super(j5, kVar, i9);
        this.f9054w = cVar;
        this.f9055x = new AtomicReferenceArray(e.f9031b * 2);
    }

    @Override // x7.v
    public final int f() {
        return e.f9031b;
    }

    @Override // x7.v
    public final void g(int i9, c7.j jVar) {
        c cVar;
        androidx.fragment.app.q qVarR;
        androidx.fragment.app.q qVarR2;
        int i10 = e.f9031b;
        boolean z = i9 >= i10;
        if (z) {
            i9 -= i10;
        }
        Object obj = this.f9055x.get(i9 * 2);
        while (true) {
            Object objK = k(i9);
            boolean z8 = objK instanceof v1;
            cVar = this.f9054w;
            if (z8 || (objK instanceof r)) {
                if (j(objK, i9, z ? e.f9039j : e.f9040k)) {
                    m(i9, null);
                    l(i9, !z);
                    if (z) {
                        v4.d.j(cVar);
                        i7.c cVar2 = cVar.f9029t;
                        if (cVar2 == null || (qVarR = z.r(cVar2, obj, null)) == null) {
                            return;
                        }
                        z.D(jVar, qVarR);
                        return;
                    }
                    return;
                }
            } else {
                if (objK == e.f9039j || objK == e.f9040k) {
                    break;
                }
                if (objK != e.f9036g && objK != e.f9035f) {
                    if (objK == e.f9038i || objK == e.f9033d || objK == e.f9041l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objK).toString());
                }
            }
        }
        m(i9, null);
        if (z) {
            v4.d.j(cVar);
            i7.c cVar3 = cVar.f9029t;
            if (cVar3 == null || (qVarR2 = z.r(cVar3, obj, null)) == null) {
                return;
            }
            z.D(jVar, qVarR2);
        }
    }

    public final boolean j(Object obj, int i9, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f9055x;
        int i10 = (i9 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i10, obj, obj2)) {
            if (atomicReferenceArray.get(i10) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i9) {
        return this.f9055x.get((i9 * 2) + 1);
    }

    public final void l(int i9, boolean z) {
        if (z) {
            c cVar = this.f9054w;
            v4.d.j(cVar);
            cVar.F((this.f10677u * ((long) e.f9031b)) + ((long) i9));
        }
        h();
    }

    public final void m(int i9, Object obj) {
        this.f9055x.lazySet(i9 * 2, obj);
    }

    public final void n(int i9, androidx.emoji2.text.r rVar) {
        this.f9055x.set((i9 * 2) + 1, rVar);
    }
}
