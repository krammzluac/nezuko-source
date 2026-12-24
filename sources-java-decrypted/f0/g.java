package f0;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object[] f4313u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final j f4314v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i9, int i10, int i11, Object[] objArr, Object[] objArr2) {
        super(i9, i10);
        v4.d.m(objArr, "root");
        v4.d.m(objArr2, "tail");
        this.f4313u = objArr2;
        int i12 = (i10 - 1) & (-32);
        this.f4314v = new j(objArr, i9 > i12 ? i12 : i9, i12, i11);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        j jVar = this.f4314v;
        if (jVar.hasNext()) {
            this.f4296s++;
            return jVar.next();
        }
        int i9 = this.f4296s;
        this.f4296s = i9 + 1;
        return this.f4313u[i9 - jVar.f4297t];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f4296s;
        j jVar = this.f4314v;
        int i10 = jVar.f4297t;
        if (i9 <= i10) {
            this.f4296s = i9 - 1;
            return jVar.previous();
        }
        int i11 = i9 - 1;
        this.f4296s = i11;
        return this.f4313u[i11 - i10];
    }
}
