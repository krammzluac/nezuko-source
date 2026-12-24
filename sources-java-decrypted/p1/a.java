package p1;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7016a;

    public a(int i9) {
        this.f7016a = i9;
    }

    @Override // p1.n
    public final int a(int i9) {
        return i9;
    }

    @Override // p1.n
    public final l b(l lVar) {
        v4.d.m(lVar, "fontWeight");
        int i9 = this.f7016a;
        return (i9 == 0 || i9 == Integer.MAX_VALUE) ? lVar : new l(v4.d.u(lVar.f7035s + i9, 1, 1000));
    }

    @Override // p1.n
    public final e c(e eVar) {
        return eVar;
    }

    @Override // p1.n
    public final int d(int i9) {
        return i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f7016a == ((a) obj).f7016a;
    }

    public final int hashCode() {
        return this.f7016a;
    }

    public final String toString() {
        return y1.i(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f7016a, ')');
    }
}
