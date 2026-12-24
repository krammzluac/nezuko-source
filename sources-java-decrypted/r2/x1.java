package r2;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class x1 extends z1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f7922c;

    public x1() {
        this.f7922c = j8.a.c();
    }

    @Override // r2.z1
    public i2 b() {
        a();
        i2 i2VarG = i2.g(null, this.f7922c.build());
        i2VarG.f7859a.o(this.f7931b);
        return i2VarG;
    }

    @Override // r2.z1
    public void d(k2.c cVar) {
        this.f7922c.setMandatorySystemGestureInsets(cVar.d());
    }

    @Override // r2.z1
    public void e(k2.c cVar) {
        this.f7922c.setStableInsets(cVar.d());
    }

    @Override // r2.z1
    public void f(k2.c cVar) {
        this.f7922c.setSystemGestureInsets(cVar.d());
    }

    @Override // r2.z1
    public void g(k2.c cVar) {
        this.f7922c.setSystemWindowInsets(cVar.d());
    }

    @Override // r2.z1
    public void h(k2.c cVar) {
        this.f7922c.setTappableElementInsets(cVar.d());
    }

    public x1(i2 i2Var) {
        super(i2Var);
        WindowInsets windowInsetsF = i2Var.f();
        this.f7922c = windowInsetsF != null ? j8.a.d(windowInsetsF) : j8.a.c();
    }
}
