package f0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final f f4315u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4316v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public j f4317w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4318x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(f fVar, int i9) {
        super(i9, fVar.b());
        v4.d.m(fVar, "builder");
        this.f4315u = fVar;
        this.f4316v = fVar.h();
        this.f4318x = -1;
        b();
    }

    public final void a() {
        if (this.f4316v != this.f4315u.h()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // f0.a, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i9 = this.f4296s;
        f fVar = this.f4315u;
        fVar.add(i9, obj);
        this.f4296s++;
        this.f4297t = fVar.b();
        this.f4316v = fVar.h();
        this.f4318x = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void b() {
        f fVar = this.f4315u;
        Object[] objArr = fVar.f4311x;
        if (objArr == null) {
            this.f4317w = null;
            return;
        }
        int i9 = (fVar.z - 1) & (-32);
        int i10 = this.f4296s;
        if (i10 > i9) {
            i10 = i9;
        }
        int i11 = (fVar.f4309v / 5) + 1;
        j jVar = this.f4317w;
        if (jVar == null) {
            this.f4317w = new j(objArr, i10, i9, i11);
            return;
        }
        jVar.f4296s = i10;
        jVar.f4297t = i9;
        jVar.f4321u = i11;
        if (jVar.f4322v.length < i11) {
            jVar.f4322v = new Object[i11];
        }
        jVar.f4322v[0] = objArr;
        ?? r8 = i10 == i9 ? 1 : 0;
        jVar.f4323w = r8;
        jVar.b(i10 - r8, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f4296s;
        this.f4318x = i9;
        j jVar = this.f4317w;
        f fVar = this.f4315u;
        if (jVar == null) {
            Object[] objArr = fVar.f4312y;
            this.f4296s = i9 + 1;
            return objArr[i9];
        }
        if (jVar.hasNext()) {
            this.f4296s++;
            return jVar.next();
        }
        Object[] objArr2 = fVar.f4312y;
        int i10 = this.f4296s;
        this.f4296s = i10 + 1;
        return objArr2[i10 - jVar.f4297t];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f4296s;
        this.f4318x = i9 - 1;
        j jVar = this.f4317w;
        f fVar = this.f4315u;
        if (jVar == null) {
            Object[] objArr = fVar.f4312y;
            int i10 = i9 - 1;
            this.f4296s = i10;
            return objArr[i10];
        }
        int i11 = jVar.f4297t;
        if (i9 <= i11) {
            this.f4296s = i9 - 1;
            return jVar.previous();
        }
        Object[] objArr2 = fVar.f4312y;
        int i12 = i9 - 1;
        this.f4296s = i12;
        return objArr2[i12 - i11];
    }

    @Override // f0.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i9 = this.f4318x;
        if (i9 == -1) {
            throw new IllegalStateException();
        }
        f fVar = this.f4315u;
        fVar.d(i9);
        int i10 = this.f4318x;
        if (i10 < this.f4296s) {
            this.f4296s = i10;
        }
        this.f4297t = fVar.b();
        this.f4316v = fVar.h();
        this.f4318x = -1;
        b();
    }

    @Override // f0.a, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i9 = this.f4318x;
        if (i9 == -1) {
            throw new IllegalStateException();
        }
        f fVar = this.f4315u;
        fVar.set(i9, obj);
        this.f4316v = fVar.h();
        b();
    }
}
