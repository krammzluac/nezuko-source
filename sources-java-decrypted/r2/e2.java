package r2;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class e2 extends d2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final i2 f7838q = i2.g(null, WindowInsets.CONSUMED);

    public e2(i2 i2Var, WindowInsets windowInsets) {
        super(i2Var, windowInsets);
    }

    @Override // r2.a2, r2.f2
    public final void d(View view) {
    }

    @Override // r2.a2, r2.f2
    public k2.c f(int i9) {
        return k2.c.c(this.f7819c.getInsets(h2.a(i9)));
    }
}
