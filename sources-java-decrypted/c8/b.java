package c8;

import a8.a0;
import a8.m;
import a8.o;
import a8.p;
import a8.s;
import a8.v;
import a8.x;
import a8.y;
import e8.i;
import f8.f;
import j.w;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public final class b implements s {
    @Override // a8.s
    public final y a(f fVar) {
        p pVar;
        p pVar2;
        System.currentTimeMillis();
        w wVar = fVar.f4419f;
        d.m(wVar, "request");
        c cVar = new c(wVar, null);
        a8.c cVarE = (a8.c) wVar.f5543b;
        if (cVarE == null) {
            int i9 = a8.c.f384n;
            cVarE = a6.b.E((p) wVar.f5546e);
            wVar.f5543b = cVarE;
        }
        if (cVarE.f394j) {
            cVar = new c(null, null);
        }
        i iVar = fVar.f4415b;
        i iVar2 = !(iVar instanceof i) ? null : iVar;
        if (iVar2 != null) {
            m mVar = iVar2.f4254t;
        }
        w wVar2 = cVar.f2747a;
        y yVar = cVar.f2748b;
        if (wVar2 == null && yVar == null) {
            x xVar = new x();
            xVar.f500a = wVar;
            xVar.f501b = v.HTTP_1_1;
            xVar.f502c = 504;
            xVar.f503d = "Unsatisfiable Request (only-if-cached)";
            xVar.f506g = b8.c.f2348c;
            xVar.f510k = -1L;
            xVar.f511l = System.currentTimeMillis();
            y yVarA = xVar.a();
            d.m(iVar, "call");
            return yVarA;
        }
        if (wVar2 == null) {
            d.j(yVar);
            x xVarB = yVar.b();
            y yVarA2 = a.a(yVar);
            x.b("cacheResponse", yVarA2);
            xVarB.f508i = yVarA2;
            y yVarA3 = xVarB.a();
            d.m(iVar, "call");
            return yVarA3;
        }
        if (yVar != null) {
            d.m(iVar, "call");
        }
        y yVarB = fVar.b(wVar2);
        if (yVar != null) {
            if (yVarB.f516v == 304) {
                x xVarB2 = yVar.b();
                o oVar = new o();
                p pVar3 = yVar.f518x;
                int size = pVar3.size();
                int i10 = 0;
                while (true) {
                    pVar = yVarB.f518x;
                    if (i10 >= size) {
                        break;
                    }
                    String strD = pVar3.d(i10);
                    String strG = pVar3.g(i10);
                    if (r7.i.C0("Warning", strD)) {
                        pVar2 = pVar3;
                        if (r7.i.U0(strG, "1", false)) {
                        }
                        i10++;
                        pVar3 = pVar2;
                    } else {
                        pVar2 = pVar3;
                    }
                    if (r7.i.C0("Content-Length", strD) || r7.i.C0("Content-Encoding", strD) || r7.i.C0("Content-Type", strD) || !a.b(strD) || pVar.b(strD) == null) {
                        oVar.a(strD, strG);
                    }
                    i10++;
                    pVar3 = pVar2;
                }
                int size2 = pVar.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    String strD2 = pVar.d(i11);
                    if (!r7.i.C0("Content-Length", strD2) && !r7.i.C0("Content-Encoding", strD2) && !r7.i.C0("Content-Type", strD2) && a.b(strD2)) {
                        oVar.a(strD2, pVar.g(i11));
                    }
                }
                xVarB2.f505f = oVar.b().f();
                xVarB2.f510k = yVarB.C;
                xVarB2.f511l = yVarB.D;
                y yVarA4 = a.a(yVar);
                x.b("cacheResponse", yVarA4);
                xVarB2.f508i = yVarA4;
                y yVarA5 = a.a(yVarB);
                x.b("networkResponse", yVarA5);
                xVarB2.f507h = yVarA5;
                xVarB2.a();
                a0 a0Var = yVarB.f519y;
                d.j(a0Var);
                a0Var.close();
                d.j(null);
                throw null;
            }
            a0 a0Var2 = yVar.f519y;
            if (a0Var2 != null) {
                b8.c.b(a0Var2);
            }
        }
        x xVarB3 = yVarB.b();
        y yVarA6 = a.a(yVar);
        x.b("cacheResponse", yVarA6);
        xVarB3.f508i = yVarA6;
        y yVarA7 = a.a(yVarB);
        x.b("networkResponse", yVarA7);
        xVarB3.f507h = yVarA7;
        return xVarB3.a();
    }
}
