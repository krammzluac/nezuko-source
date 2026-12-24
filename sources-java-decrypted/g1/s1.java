package g1;

import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
public final class s1 extends c0.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(i0 i0Var) {
        super(i0Var);
        v4.d.m(i0Var, "root");
    }

    @Override // c0.e
    public final void b(int i9, Object obj) {
        i0 i0Var = (i0) obj;
        v4.d.m(i0Var, "instance");
        ((i0) this.f2380c).o(i9, i0Var);
    }

    @Override // c0.e
    public final void f(int i9, Object obj) {
        v4.d.m((i0) obj, "instance");
    }

    @Override // c0.a, c0.e
    public final void g() {
        j1 j1Var = ((i0) this.f2378a).z;
        if (j1Var != null) {
            ((AndroidComposeView) j1Var).u();
        }
    }

    @Override // c0.e
    public final void h(int i9, int i10, int i11) {
        ((i0) this.f2380c).y(i9, i10, i11);
    }

    @Override // c0.e
    public final void i(int i9, int i10) {
        ((i0) this.f2380c).E(i9, i10);
    }

    @Override // c0.a
    public final void j() {
        ((i0) this.f2378a).D();
    }
}
