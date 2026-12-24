package r;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class h2 extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f7595s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f7596t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ j2 f7597u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f7598v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ s.h f7599w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(j2 j2Var, s.h hVar, boolean z, boolean z8) {
        super(3);
        this.f7596t = z;
        this.f7597u = j2Var;
        this.f7598v = z8;
        this.f7599w = hVar;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        b2 b2Var;
        ((Number) obj3).intValue();
        v4.d.m((n0.o) obj, "$this$composed");
        c0.d0 d0Var = (c0.d0) ((c0.m) obj2);
        d0Var.U(1478351300);
        d0Var.U(1809802212);
        n0.o oVar = h.f7585a;
        d0Var.U(-81138291);
        Context context = (Context) d0Var.k(androidx.compose.ui.platform.o0.f1055b);
        z1 z1Var = (z1) d0Var.k(a2.f7500a);
        s5.e eVar = c0.l.f2533s;
        if (z1Var != null) {
            d0Var.U(511388516);
            boolean zE = d0Var.e(context) | d0Var.e(z1Var);
            Object objA = d0Var.A();
            if (zE || objA == eVar) {
                objA = new e(context, z1Var);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            b2Var = (b2) objA;
        } else {
            b2Var = x1.f7760a;
        }
        d0Var.q(false);
        d0Var.q(false);
        d0Var.U(773894976);
        d0Var.U(-492369756);
        Object objA2 = d0Var.A();
        if (objA2 == eVar) {
            c0.m0 m0Var = new c0.m0(c0.e0.t(d0Var));
            d0Var.e0(m0Var);
            objA2 = m0Var;
        }
        d0Var.q(false);
        s7.y yVar = ((c0.m0) objA2).f2558a;
        d0Var.q(false);
        n0.l lVar = n0.l.f6638s;
        n0.o oVarV0 = q4.a.v0(lVar, false, new d2(this.f7596t, this.f7595s, this.f7598v, this.f7597u, yVar));
        s.r0 r0Var = s.r0.f8222s;
        boolean z = this.f7595s;
        s.r0 r0Var2 = z ? r0Var : s.r0.f8223t;
        w1.i iVar = (w1.i) d0Var.k(androidx.compose.ui.platform.f1.f979k);
        v4.d.m(iVar, "layoutDirection");
        boolean z8 = this.f7596t;
        boolean z9 = (iVar != w1.i.f9614t || r0Var2 == r0Var) ? !z8 : z8;
        j2 j2Var = this.f7597u;
        t.m mVar = j2Var.f7629c;
        boolean z10 = this.f7598v;
        s.h hVar = this.f7599w;
        s.g1 g1Var = s.q1.f8211a;
        boolean z11 = z9;
        b2 b2Var2 = b2Var;
        s.r0 r0Var3 = r0Var2;
        n0.o oVarM = j7.h.m(lVar, androidx.compose.ui.platform.t.M, new s.n1(b2Var, hVar, r0Var2, j2Var, mVar, z11, z10));
        l2 l2Var = new l2(j2Var, z8, z);
        float f9 = m0.f7665a;
        v4.d.m(oVarV0, "<this>");
        n0.o oVarC = oVarV0.c(r0Var3 == r0Var ? m0.f7667c : m0.f7666b);
        v4.d.m(oVarC, "<this>");
        v4.d.m(b2Var2, "overscrollEffect");
        n0.o oVarC2 = oVarC.c(b2Var2.b()).c(oVarM).c(l2Var);
        d0Var.q(false);
        return oVarC2;
    }
}
