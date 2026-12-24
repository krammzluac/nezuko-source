package i3;

import androidx.fragment.app.n0;
import androidx.lifecycle.t0;
import o.l;

/* JADX INFO: loaded from: classes.dex */
public final class b extends t0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n0 f5225e = new n0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f5226d = new l();

    @Override // androidx.lifecycle.t0
    public final void b() {
        l lVar = this.f5226d;
        if (lVar.h() > 0) {
            a2.a.v(lVar.i(0));
            throw null;
        }
        int i9 = lVar.f6810v;
        Object[] objArr = lVar.f6809u;
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = null;
        }
        lVar.f6810v = 0;
        lVar.f6807s = false;
    }
}
