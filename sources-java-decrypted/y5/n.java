package y5;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n extends k {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final n f10874w = new n(0, new Object[0]);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final transient Object[] f10875u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final transient int f10876v;

    public n(int i9, Object[] objArr) {
        this.f10875u = objArr;
        this.f10876v = i9;
    }

    @Override // y5.k, y5.h
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.f10875u;
        int i9 = this.f10876v;
        System.arraycopy(objArr2, 0, objArr, 0, i9);
        return i9;
    }

    @Override // y5.h
    public final Object[] d() {
        return this.f10875u;
    }

    @Override // y5.h
    public final int f() {
        return this.f10876v;
    }

    @Override // y5.h
    public final int g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        v4.d.h(i9, this.f10876v);
        Object obj = this.f10875u[i9];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10876v;
    }
}
