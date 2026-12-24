package r2;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class f2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i2 f7850b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i2 f7851a;

    static {
        z1 x1Var;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 30) {
            x1Var = new y1();
        } else {
            x1Var = i9 >= 29 ? new x1() : new w1();
        }
        f7850b = x1Var.b().f7859a.a().f7859a.b().f7859a.c();
    }

    public f2(i2 i2Var) {
        this.f7851a = i2Var;
    }

    public i2 a() {
        return this.f7851a;
    }

    public i2 b() {
        return this.f7851a;
    }

    public i2 c() {
        return this.f7851a;
    }

    public void d(View view) {
    }

    public j e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        return n() == f2Var.n() && m() == f2Var.m() && q2.b.a(j(), f2Var.j()) && q2.b.a(h(), f2Var.h()) && q2.b.a(e(), f2Var.e());
    }

    public k2.c f(int i9) {
        return k2.c.f5897e;
    }

    public k2.c g() {
        return j();
    }

    public k2.c h() {
        return k2.c.f5897e;
    }

    public int hashCode() {
        return q2.b.b(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
    }

    public k2.c i() {
        return j();
    }

    public k2.c j() {
        return k2.c.f5897e;
    }

    public k2.c k() {
        return j();
    }

    public i2 l(int i9, int i10, int i11, int i12) {
        return f7850b;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public void o(k2.c[] cVarArr) {
    }

    public void p(i2 i2Var) {
    }

    public void q(k2.c cVar) {
    }
}
