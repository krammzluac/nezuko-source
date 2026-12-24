package z6;

import androidx.fragment.app.n0;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d implements RandomAccess {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d f11091s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f11092t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f11093u;

    public c(d dVar, int i9, int i10) {
        v4.d.m(dVar, "list");
        this.f11091s = dVar;
        this.f11092t = i9;
        n0.h(i9, i10, dVar.b());
        this.f11093u = i10 - i9;
    }

    @Override // z6.a
    public final int b() {
        return this.f11093u;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        int i10 = this.f11093u;
        if (i9 < 0 || i9 >= i10) {
            throw new IndexOutOfBoundsException(a2.a.m("index: ", i9, ", size: ", i10));
        }
        return this.f11091s.get(this.f11092t + i9);
    }
}
