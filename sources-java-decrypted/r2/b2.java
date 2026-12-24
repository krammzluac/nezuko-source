package r2;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class b2 extends a2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k2.c f7828m;

    public b2(i2 i2Var, WindowInsets windowInsets) {
        super(i2Var, windowInsets);
        this.f7828m = null;
    }

    @Override // r2.f2
    public i2 b() {
        return i2.g(null, this.f7819c.consumeStableInsets());
    }

    @Override // r2.f2
    public i2 c() {
        return i2.g(null, this.f7819c.consumeSystemWindowInsets());
    }

    @Override // r2.f2
    public final k2.c h() {
        if (this.f7828m == null) {
            WindowInsets windowInsets = this.f7819c;
            this.f7828m = k2.c.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f7828m;
    }

    @Override // r2.f2
    public boolean m() {
        return this.f7819c.isConsumed();
    }

    @Override // r2.f2
    public void q(k2.c cVar) {
        this.f7828m = cVar;
    }
}
