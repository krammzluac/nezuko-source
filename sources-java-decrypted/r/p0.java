package r;

import android.graphics.Canvas;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends androidx.compose.ui.platform.j1 implements p0.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e f7685t;

    public p0(e eVar) {
        v4.d.m(eVar, "overscrollEffect");
        this.f7685t = eVar;
    }

    @Override // p0.e
    public final void a(g1.k0 k0Var) {
        boolean zG;
        v4.d.m(k0Var, "<this>");
        k0Var.b();
        e eVar = this.f7685t;
        eVar.getClass();
        if (r0.f.e(eVar.f7550o)) {
            return;
        }
        s0.p pVarA = k0Var.f4532s.f8943t.a();
        eVar.f7547l.getValue();
        Canvas canvas = s0.c.f8366a;
        v4.d.m(pVarA, "<this>");
        Canvas canvas2 = ((s0.b) pVarA).f8356a;
        EdgeEffect edgeEffect = eVar.f7545j;
        if (a6.b.v(edgeEffect) != 0.0f) {
            eVar.h(k0Var, edgeEffect, canvas2);
            edgeEffect.finish();
        }
        EdgeEffect edgeEffect2 = eVar.f7540e;
        if (edgeEffect2.isFinished()) {
            zG = false;
        } else {
            zG = eVar.g(k0Var, edgeEffect2, canvas2);
            a6.b.D(edgeEffect, a6.b.v(edgeEffect2));
        }
        EdgeEffect edgeEffect3 = eVar.f7543h;
        if (a6.b.v(edgeEffect3) != 0.0f) {
            eVar.f(k0Var, edgeEffect3, canvas2);
            edgeEffect3.finish();
        }
        EdgeEffect edgeEffect4 = eVar.f7538c;
        boolean zIsFinished = edgeEffect4.isFinished();
        z1 z1Var = eVar.f7536a;
        if (!zIsFinished) {
            int iSave = canvas2.save();
            canvas2.translate(0.0f, k0Var.r(z1Var.f7776b.f8856b));
            boolean zDraw = edgeEffect4.draw(canvas2);
            canvas2.restoreToCount(iSave);
            zG = zDraw || zG;
            a6.b.D(edgeEffect3, a6.b.v(edgeEffect4));
        }
        EdgeEffect edgeEffect5 = eVar.f7546k;
        if (a6.b.v(edgeEffect5) != 0.0f) {
            eVar.g(k0Var, edgeEffect5, canvas2);
            edgeEffect5.finish();
        }
        EdgeEffect edgeEffect6 = eVar.f7541f;
        if (!edgeEffect6.isFinished()) {
            zG = eVar.h(k0Var, edgeEffect6, canvas2) || zG;
            a6.b.D(edgeEffect5, a6.b.v(edgeEffect6));
        }
        EdgeEffect edgeEffect7 = eVar.f7544i;
        if (a6.b.v(edgeEffect7) != 0.0f) {
            int iSave2 = canvas2.save();
            canvas2.translate(0.0f, k0Var.r(z1Var.f7776b.f8856b));
            edgeEffect7.draw(canvas2);
            canvas2.restoreToCount(iSave2);
            edgeEffect7.finish();
        }
        EdgeEffect edgeEffect8 = eVar.f7539d;
        if (!edgeEffect8.isFinished()) {
            boolean z = eVar.f(k0Var, edgeEffect8, canvas2) || zG;
            a6.b.D(edgeEffect7, a6.b.v(edgeEffect8));
            zG = z;
        }
        if (zG) {
            eVar.i();
        }
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        return v4.d.c(this.f7685t, ((p0) obj).f7685t);
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        return this.f7685t.hashCode();
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }

    public final String toString() {
        return "DrawOverscrollModifier(overscrollEffect=" + this.f7685t + ')';
    }
}
