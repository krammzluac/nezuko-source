package e1;

import androidx.compose.ui.platform.j1;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends j1 implements z {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final i7.c f4092t;

    public a0(x.h hVar) {
        this.f4092t = hVar;
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        return v4.d.c(this.f4092t, ((a0) obj).f4092t);
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        return this.f4092t.hashCode();
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }

    @Override // e1.z
    public final void q(l lVar) {
        this.f4092t.invoke(lVar);
    }
}
