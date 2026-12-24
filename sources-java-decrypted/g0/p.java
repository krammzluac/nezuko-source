package g0;

/* JADX INFO: loaded from: classes.dex */
public final class p extends o {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f4464v;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4464v) {
            case 0:
                int i9 = this.f4463u;
                this.f4463u = i9 + 2;
                Object[] objArr = this.f4461s;
                return new a(objArr[i9], objArr[i9 + 1]);
            case 1:
                int i10 = this.f4463u;
                this.f4463u = i10 + 2;
                return this.f4461s[i10];
            default:
                int i11 = this.f4463u;
                this.f4463u = i11 + 2;
                return this.f4461s[i11 + 1];
        }
    }
}
