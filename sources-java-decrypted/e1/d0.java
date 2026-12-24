package e1;

import androidx.compose.ui.platform.j1;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends j1 implements c0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final i7.c f4095t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f4096u = q4.a.e(Integer.MIN_VALUE, Integer.MIN_VALUE);

    public d0(r.d dVar) {
        this.f4095t = dVar;
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        return v4.d.c(this.f4095t, ((d0) obj).f4095t);
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        return this.f4095t.hashCode();
    }

    @Override // e1.c0
    public final void m(long j5) {
        if (w1.h.a(this.f4096u, j5)) {
            return;
        }
        this.f4095t.invoke(new w1.h(j5));
        this.f4096u = j5;
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }
}
