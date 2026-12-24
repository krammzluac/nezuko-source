package y5;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class o extends l {
    public static final o A;
    public static final Object[] z = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final transient Object[] f10877u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final transient int f10878v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final transient Object[] f10879w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final transient int f10880x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final transient int f10881y;

    static {
        Object[] objArr = new Object[0];
        A = new o(0, 0, 0, objArr, objArr);
    }

    public o(int i9, int i10, int i11, Object[] objArr, Object[] objArr2) {
        this.f10877u = objArr;
        this.f10878v = i9;
        this.f10879w = objArr2;
        this.f10880x = i10;
        this.f10881y = i11;
    }

    @Override // y5.h
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.f10877u;
        int i9 = this.f10881y;
        System.arraycopy(objArr2, 0, objArr, 0, i9);
        return i9;
    }

    @Override // y5.h, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f10879w;
            if (objArr.length != 0) {
                int iC0 = q4.a.C0(obj);
                while (true) {
                    int i9 = iC0 & this.f10880x;
                    Object obj2 = objArr[i9];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iC0 = i9 + 1;
                }
            }
        }
        return false;
    }

    @Override // y5.h
    public final Object[] d() {
        return this.f10877u;
    }

    @Override // y5.h
    public final int f() {
        return this.f10881y;
    }

    @Override // y5.h
    public final int g() {
        return 0;
    }

    @Override // y5.l, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f10878v;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        k kVarO = this.f10871t;
        if (kVarO == null) {
            kVarO = o();
            this.f10871t = kVarO;
        }
        return kVarO.listIterator(0);
    }

    public final k o() {
        i iVar = k.f10870t;
        int i9 = this.f10881y;
        return i9 == 0 ? n.f10874w : new n(i9, this.f10877u);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f10881y;
    }
}
