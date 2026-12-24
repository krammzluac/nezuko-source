package x;

import c0.x0;
import java.util.List;
import k1.t;
import k1.w;
import k1.x;
import s0.c0;
import s0.n;
import s0.p;
import s0.r;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class h extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10519s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i f10520t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(i iVar, int i9) {
        super(1);
        this.f10519s = i9;
        this.f10520t = iVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f10519s;
        boolean z = false;
        i iVar = this.f10520t;
        switch (i9) {
            case 0:
                v4.d.m((e1.l) obj, "it");
                iVar.f10521a.getClass();
                x0 x0Var = y.b.f10689a;
                return lVar;
            case 1:
                List list = (List) obj;
                v4.d.m(list, "it");
                x xVar = iVar.f10521a.f10540c;
                if (xVar != null) {
                    list.add(xVar);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                u0.h hVar = (u0.h) obj;
                v4.d.m(hVar, "$this$drawBehind");
                l lVar2 = iVar.f10521a;
                x xVar2 = lVar2.f10540c;
                if (xVar2 != null) {
                    lVar2.f10541d.getValue();
                    iVar.f10521a.getClass();
                    p pVarA = hVar.A().a();
                    v4.d.m(pVarA, "canvas");
                    long j5 = xVar2.f5885c;
                    float f9 = (int) (j5 >> 32);
                    k1.g gVar = xVar2.f5884b;
                    float f10 = gVar.f5781d;
                    w wVar = xVar2.f5883a;
                    if ((f9 < f10 || gVar.f5780c || ((int) (j5 & 4294967295L)) < gVar.f5782e) && !s4.h.y(wVar.f5878f, 3)) {
                        z = true;
                    }
                    if (z) {
                        r0.d dVarG = q4.a.g(r0.c.f7783b, z.i(f9, (int) (j5 & 4294967295L)));
                        pVarA.e();
                        pVarA.i(dVarG, 1);
                    }
                    t tVar = wVar.f5874b.f5893a;
                    v1.l lVar3 = tVar.f5864m;
                    v1.p pVar = tVar.f5852a;
                    if (lVar3 == null) {
                        lVar3 = v1.l.f9108b;
                    }
                    v1.l lVar4 = lVar3;
                    c0 c0Var = tVar.f5865n;
                    if (c0Var == null) {
                        c0Var = c0.f8367d;
                    }
                    c0 c0Var2 = c0Var;
                    u0.e eVar = tVar.f5866o;
                    if (eVar == null) {
                        eVar = u0.j.f8953b;
                    }
                    u0.e eVar2 = eVar;
                    try {
                        n nVarB = pVar.b();
                        v1.n nVar = v1.n.f9113a;
                        if (nVarB != null) {
                            k1.g.b(xVar2.f5884b, pVarA, nVarB, pVar != nVar ? pVar.c() : 1.0f, c0Var2, lVar4, eVar2);
                        } else {
                            k1.g.a(xVar2.f5884b, pVarA, pVar != nVar ? pVar.a() : r.f8397b, c0Var2, lVar4, eVar2);
                        }
                    } finally {
                        if (z) {
                            pVarA.a();
                        }
                    }
                }
                return lVar;
        }
    }
}
