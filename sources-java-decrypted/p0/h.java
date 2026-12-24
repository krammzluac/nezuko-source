package p0;

import androidx.fragment.app.n0;
import e1.i0;
import e1.j;
import e1.u;
import e1.w;
import e1.y;
import g1.a0;
import g1.k0;
import g1.o;
import n0.n;
import s0.s;
import s7.z;
import w0.e1;
import z6.r;

/* JADX INFO: loaded from: classes.dex */
public final class h extends n implements a0, o {
    public v0.a C;
    public boolean D;
    public n0.d E;
    public j F;
    public float G;
    public s H;

    public static boolean n(long j5) {
        if (!r0.f.a(j5, r0.f.f7802c)) {
            float fB = r0.f.b(j5);
            if (!Float.isInfinite(fB) && !Float.isNaN(fB)) {
                return true;
            }
        }
        return false;
    }

    public static boolean o(long j5) {
        if (!r0.f.a(j5, r0.f.f7802c)) {
            float fD = r0.f.d(j5);
            if (!Float.isInfinite(fD) && !Float.isNaN(fD)) {
                return true;
            }
        }
        return false;
    }

    @Override // g1.o
    public final void a(k0 k0Var) {
        long jH;
        v4.d.m(k0Var, "<this>");
        long jA = this.C.a();
        boolean zO = o(jA);
        u0.c cVar = k0Var.f4532s;
        float fD = zO ? r0.f.d(jA) : r0.f.d(cVar.d());
        if (!n(jA)) {
            jA = cVar.d();
        }
        long jI = z.i(fD, r0.f.b(jA));
        if (r0.f.d(cVar.d()) == 0.0f || r0.f.b(cVar.d()) == 0.0f) {
            jH = r0.f.f7801b;
        } else {
            jH = androidx.compose.ui.layout.a.h(jI, ((n0) this.F).i(jI, cVar.d()));
        }
        long jA2 = ((n0.g) this.E).a(q4.a.e(i8.d.X(r0.f.d(jH)), i8.d.X(r0.f.b(jH))), q4.a.e(i8.d.X(r0.f.d(cVar.d())), i8.d.X(r0.f.b(cVar.d()))), k0Var.getLayoutDirection());
        int i9 = w1.g.f9610c;
        float f9 = (int) (jA2 >> 32);
        float f10 = (int) (jA2 & 4294967295L);
        cVar.f8943t.f8940a.f8946a.a().o(f9, f10);
        v0.a aVar = this.C;
        float f11 = this.G;
        s sVar = this.H;
        aVar.getClass();
        if (aVar.f9090b != f11) {
            ((e1) aVar).f9479i = f11;
            aVar.f9090b = f11;
        }
        if (!v4.d.c(aVar.f9089a, sVar)) {
            ((e1) aVar).f9480j = sVar;
            aVar.f9089a = sVar;
        }
        w1.i layoutDirection = k0Var.getLayoutDirection();
        if (aVar.f9091c != layoutDirection) {
            v4.d.m(layoutDirection, "layoutDirection");
            aVar.f9091c = layoutDirection;
        }
        float fD2 = r0.f.d(cVar.d()) - r0.f.d(jH);
        float fB = r0.f.b(cVar.d()) - r0.f.b(jH);
        cVar.f8943t.f8940a.a(0.0f, 0.0f, fD2, fB);
        if (f11 > 0.0f && r0.f.d(jH) > 0.0f && r0.f.b(jH) > 0.0f) {
            aVar.b(k0Var);
        }
        cVar.f8943t.f8940a.a(-0.0f, -0.0f, -fD2, -fB);
        cVar.f8943t.f8940a.f8946a.a().o(-f9, -f10);
        k0Var.b();
    }

    @Override // g1.a0
    public final w b(y yVar, u uVar, long j5) {
        long jA;
        v4.d.m(yVar, "$this$measure");
        boolean z = false;
        boolean z8 = w1.a.d(j5) && w1.a.c(j5);
        if (w1.a.f(j5) == w1.a.h(j5) && w1.a.e(j5) == w1.a.g(j5)) {
            z = true;
        }
        if (((!this.D || this.C.a() == r0.f.f7802c) && z8) || z) {
            jA = w1.a.a(j5, w1.a.f(j5), 0, w1.a.e(j5), 0, 10);
        } else {
            long jA2 = this.C.a();
            long jI = z.i(v4.d.u(o(jA2) ? i8.d.X(r0.f.d(jA2)) : w1.a.h(j5), w1.a.h(j5), w1.a.f(j5)), v4.d.u(n(jA2) ? i8.d.X(r0.f.b(jA2)) : w1.a.g(j5), w1.a.g(j5), w1.a.e(j5)));
            if (this.D && this.C.a() != r0.f.f7802c) {
                long jI2 = z.i(!o(this.C.a()) ? r0.f.d(jI) : r0.f.d(this.C.a()), !n(this.C.a()) ? r0.f.b(jI) : r0.f.b(this.C.a()));
                jI = (r0.f.d(jI) == 0.0f || r0.f.b(jI) == 0.0f) ? r0.f.f7801b : androidx.compose.ui.layout.a.h(jI2, ((n0) this.F).i(jI2, jI));
            }
            jA = w1.a.a(j5, v4.d.u(i8.d.X(r0.f.d(jI)), w1.a.h(j5), w1.a.f(j5)), 0, v4.d.u(i8.d.X(r0.f.b(jI)), w1.a.g(j5), w1.a.e(j5)), 0, 10);
        }
        i0 i0VarA = uVar.a(jA);
        return yVar.f(i0VarA.f4108s, i0VarA.f4109t, r.f11104s, new u.z(i0VarA, 2));
    }

    @Override // g1.o
    public final /* synthetic */ void i() {
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.C + ", sizeToIntrinsics=" + this.D + ", alignment=" + this.E + ", alpha=" + this.G + ", colorFilter=" + this.H + ')';
    }
}
