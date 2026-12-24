package f0;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class j extends a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4321u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object[] f4322v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4323w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public j(Object[] objArr, int i9, int i10, int i11) {
        super(i9, i10);
        v4.d.m(objArr, "root");
        this.f4321u = i11;
        Object[] objArr2 = new Object[i11];
        this.f4322v = objArr2;
        ?? r8 = i9 == i10 ? 1 : 0;
        this.f4323w = r8;
        objArr2[0] = objArr;
        b(i9 - r8, 1);
    }

    public final Object a() {
        int i9 = this.f4296s & 31;
        Object obj = this.f4322v[this.f4321u - 1];
        v4.d.k(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i9];
    }

    public final void b(int i9, int i10) {
        int i11 = (this.f4321u - i10) * 5;
        while (i10 < this.f4321u) {
            Object[] objArr = this.f4322v;
            Object obj = objArr[i10 - 1];
            v4.d.k(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i10] = ((Object[]) obj)[q4.a.Z(i9, i11)];
            i11 -= 5;
            i10++;
        }
    }

    public final void c(int i9) {
        int i10 = 0;
        while (q4.a.Z(this.f4296s, i10) == i9) {
            i10 += 5;
        }
        if (i10 > 0) {
            b(this.f4296s, ((this.f4321u - 1) - (i10 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a();
        int i9 = this.f4296s + 1;
        this.f4296s = i9;
        if (i9 == this.f4297t) {
            this.f4323w = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f4296s--;
        if (this.f4323w) {
            this.f4323w = false;
        } else {
            c(31);
        }
        return a();
    }
}
