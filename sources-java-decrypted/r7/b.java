package r7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7992s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7993t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7994u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public o7.e f7995v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f7996w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ c f7997x;

    public b(c cVar) {
        this.f7997x = cVar;
        int iU = v4.d.u(cVar.f7999b, 0, cVar.f7998a.length());
        this.f7993t = iU;
        this.f7994u = iU;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x0071  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final void a() {
        y6.e eVar;
        o7.e eVar2;
        int i9 = this.f7994u;
        if (i9 < 0) {
            this.f7992s = 0;
            this.f7995v = null;
            return;
        }
        c cVar = this.f7997x;
        int i10 = cVar.f8000c;
        if (i10 > 0) {
            int i11 = this.f7996w + 1;
            this.f7996w = i11;
            if (i11 >= i10) {
                eVar2 = new o7.e(this.f7993t, i.D0(cVar.f7998a), 1);
                this.f7995v = eVar2;
                this.f7994u = -1;
            } else if (i9 > cVar.f7998a.length() && (eVar = (y6.e) cVar.f8001d.invoke(cVar.f7998a, Integer.valueOf(this.f7994u))) != null) {
                int iIntValue = ((Number) eVar.f10885s).intValue();
                int iIntValue2 = ((Number) eVar.f10886t).intValue();
                this.f7995v = v4.d.v0(this.f7993t, iIntValue);
                int i12 = iIntValue + iIntValue2;
                this.f7993t = i12;
                this.f7994u = i12 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                eVar2 = new o7.e(this.f7993t, i.D0(cVar.f7998a), 1);
                this.f7995v = eVar2;
                this.f7994u = -1;
            }
        } else {
            if (i9 > cVar.f7998a.length()) {
                eVar2 = new o7.e(this.f7993t, i.D0(cVar.f7998a), 1);
            } else {
                int iIntValue3 = ((Number) eVar.f10885s).intValue();
                int iIntValue4 = ((Number) eVar.f10886t).intValue();
                this.f7995v = v4.d.v0(this.f7993t, iIntValue3);
                int i13 = iIntValue3 + iIntValue4;
                this.f7993t = i13;
                this.f7994u = i13 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.f7995v = eVar2;
            this.f7994u = -1;
        }
        this.f7992s = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f7992s == -1) {
            a();
        }
        return this.f7992s == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f7992s == -1) {
            a();
        }
        if (this.f7992s == 0) {
            throw new NoSuchElementException();
        }
        o7.e eVar = this.f7995v;
        v4.d.k(eVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f7995v = null;
        this.f7992s = -1;
        return eVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
