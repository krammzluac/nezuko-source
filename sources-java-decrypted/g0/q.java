package g0;

/* JADX INFO: loaded from: classes.dex */
public final class q extends o {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final h f4465v;

    public q(h hVar) {
        v4.d.m(hVar, "parentIterator");
        this.f4465v = hVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i9 = this.f4463u;
        this.f4463u = i9 + 2;
        Object[] objArr = this.f4461s;
        return new b(this.f4465v, objArr[i9], objArr[i9 + 1]);
    }
}
