package r;

import android.view.View;
import androidx.compose.ui.input.key.OnKeyEventElement;
import c0.t2;
import c0.v2;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ i7.a f7504s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f7505t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ t.m f7506u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ n1 f7507v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ String f7508w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ i1.c f7509x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(n1 n1Var, t.m mVar, i1.c cVar, String str, i7.a aVar, boolean z) {
        super(3);
        this.f7504s = aVar;
        this.f7505t = z;
        this.f7506u = mVar;
        this.f7507v = n1Var;
        this.f7508w = str;
        this.f7509x = cVar;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        v4.d.m((n0.o) obj, "$this$composed");
        c0.d0 d0Var = (c0.d0) ((c0.m) obj2);
        d0Var.U(92076020);
        i7.a aVar = this.f7504s;
        c0.j1 j1VarC = c0.e0.C(aVar, d0Var);
        d0Var.U(-492369756);
        Object objA = d0Var.A();
        s5.e eVar = c0.l.f2533s;
        v2 v2Var = v2.f2645a;
        if (objA == eVar) {
            objA = c0.e0.z(null, v2Var);
            d0Var.e0(objA);
        }
        int i9 = 0;
        d0Var.q(false);
        c0.j1 j1Var = (c0.j1) objA;
        d0Var.U(-492369756);
        Object objA2 = d0Var.A();
        if (objA2 == eVar) {
            objA2 = new LinkedHashMap();
            d0Var.e0(objA2);
        }
        d0Var.q(false);
        Map map = (Map) objA2;
        d0Var.U(1841981561);
        t.m mVar = this.f7506u;
        boolean z = this.f7505t;
        if (z) {
            s7.z.h(mVar, j1Var, map, d0Var, 560);
        }
        d0Var.q(false);
        int i10 = k0.f7640b;
        d0Var.U(-1990508712);
        j0 j0Var = new j0(0, (View) d0Var.k(androidx.compose.ui.platform.o0.f1059f));
        d0Var.q(false);
        d0Var.U(-492369756);
        Object objA3 = d0Var.A();
        if (objA3 == eVar) {
            objA3 = c0.e0.z(Boolean.TRUE, v2Var);
            d0Var.e0(objA3);
        }
        d0Var.q(false);
        c0.j1 j1Var2 = (c0.j1) objA3;
        d0Var.U(511388516);
        boolean zE = d0Var.e(j1Var2) | d0Var.e(j0Var);
        Object objA4 = d0Var.A();
        if (zE || objA4 == eVar) {
            objA4 = new x(j1Var2, i9, j0Var);
            d0Var.e0(objA4);
        }
        d0Var.q(false);
        c0.j1 j1VarC2 = c0.e0.C(objA4, d0Var);
        d0Var.U(-492369756);
        Object objA5 = d0Var.A();
        if (objA5 == eVar) {
            objA5 = c0.e0.z(new r0.c(r0.c.f7783b), v2Var);
            d0Var.e0(objA5);
        }
        d0Var.q(false);
        c0.j1 j1Var3 = (c0.j1) objA5;
        n0.l lVar = n0.l.f6638s;
        Boolean boolValueOf = Boolean.valueOf(z);
        t.m mVar2 = this.f7506u;
        Object[] objArr = {j1Var3, Boolean.valueOf(z), mVar2, j1Var, j1VarC2, j1VarC};
        boolean z8 = this.f7505t;
        d0Var.U(-568225417);
        int i11 = 0;
        boolean zE2 = false;
        for (int i12 = 6; i11 < i12; i12 = 6) {
            zE2 |= d0Var.e(objArr[i11]);
            i11++;
        }
        Object objA6 = d0Var.A();
        if (zE2 || objA6 == eVar) {
            objA6 = new a0(j1Var3, z8, mVar2, j1Var, j1VarC2, j1VarC, null);
            d0Var.e0(objA6);
        }
        d0Var.q(false);
        n0.o oVarB = b1.h0.b(lVar, mVar, boolValueOf, (i7.e) objA6);
        d0Var.U(-492369756);
        Object objA7 = d0Var.A();
        if (objA7 == eVar) {
            objA7 = new w(j1Var2);
            d0Var.e0(objA7);
        }
        d0Var.q(false);
        n0.o oVar = (n0.o) objA7;
        v4.d.m(oVar, "other");
        d0Var.U(773894976);
        d0Var.U(-492369756);
        Object objA8 = d0Var.A();
        if (objA8 == eVar) {
            objA8 = new c0.m0(c0.e0.t(d0Var));
            d0Var.e0(objA8);
        }
        d0Var.q(false);
        s7.y yVar = ((c0.m0) objA8).f2558a;
        d0Var.q(false);
        boolean z9 = this.f7505t;
        v4.d.m(oVarB, "gestureModifiers");
        v4.d.m(mVar, "interactionSource");
        v4.d.m(yVar, "indicationScope");
        v4.d.m(map, "currentKeyPressInteractions");
        v4.d.m(j1Var3, "keyClickOffset");
        v4.d.m(aVar, "onClick");
        n0.o oVarV0 = q4.a.v0(oVar, true, new c0(this.f7509x, this.f7508w, z9, aVar));
        c0 c0Var = new c0(z9, map, j1Var3, yVar, aVar, mVar);
        v4.d.m(oVarV0, "<this>");
        n0.o oVarC = oVarV0.c(new OnKeyEventElement(c0Var));
        t2 t2Var = q1.f7696a;
        v4.d.m(oVarC, "<this>");
        androidx.compose.ui.platform.t tVar = androidx.compose.ui.platform.t.M;
        n0.o oVarM = j7.h.m(oVarC, tVar, new p1(this.f7507v, 0, mVar));
        v4.d.m(oVarM, "<this>");
        n0.o oVarM2 = j7.h.m(oVarM, tVar, new y0(mVar, z9, 2));
        androidx.compose.ui.platform.p1 p1Var = z0.f7774a;
        v4.d.m(oVarM2, "<this>");
        n0.o oVarC2 = j7.h.m(oVarM2, tVar, new y0(mVar, z9)).c(oVarB);
        d0Var.q(false);
        return oVarC2;
    }
}
