package r2;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class d2 extends c2 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public k2.c f7834n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public k2.c f7835o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public k2.c f7836p;

    public d2(i2 i2Var, WindowInsets windowInsets) {
        super(i2Var, windowInsets);
        this.f7834n = null;
        this.f7835o = null;
        this.f7836p = null;
    }

    @Override // r2.f2
    public k2.c g() {
        if (this.f7835o == null) {
            this.f7835o = k2.c.c(this.f7819c.getMandatorySystemGestureInsets());
        }
        return this.f7835o;
    }

    @Override // r2.f2
    public k2.c i() {
        if (this.f7834n == null) {
            this.f7834n = k2.c.c(this.f7819c.getSystemGestureInsets());
        }
        return this.f7834n;
    }

    @Override // r2.f2
    public k2.c k() {
        if (this.f7836p == null) {
            this.f7836p = k2.c.c(this.f7819c.getTappableElementInsets());
        }
        return this.f7836p;
    }

    @Override // r2.a2, r2.f2
    public i2 l(int i9, int i10, int i11, int i12) {
        return i2.g(null, this.f7819c.inset(i9, i10, i11, i12));
    }

    @Override // r2.b2, r2.f2
    public void q(k2.c cVar) {
    }
}
