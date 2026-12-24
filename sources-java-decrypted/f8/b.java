package f8;

import a8.a0;
import a8.m;
import a8.p;
import a8.s;
import a8.x;
import a8.y;
import a8.z;
import e8.i;
import e8.k;
import j.w;
import java.io.IOException;
import java.net.ProtocolException;
import m8.o;

/* JADX INFO: loaded from: classes.dex */
public final class b implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4412a;

    public b(boolean z) {
        this.f4412a = z;
    }

    @Override // a8.s
    public final y a(f fVar) throws IOException {
        x xVarB;
        z zVar;
        e8.d dVar = fVar.f4418e;
        v4.d.j(dVar);
        d dVar2 = dVar.f4236f;
        m mVar = dVar.f4234d;
        i iVar = dVar.f4233c;
        w wVar = fVar.f4419f;
        Object obj = wVar.f5547f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            mVar.getClass();
            v4.d.m(iVar, "call");
            dVar2.g(wVar);
            s4.h.V((String) wVar.f5545d);
            k kVar = dVar.f4232b;
            iVar.g(dVar, true, false, null);
            try {
                dVar2.c();
                x xVarB2 = dVar.b(false);
                v4.d.j(xVarB2);
                mVar.getClass();
                v4.d.m(iVar, "call");
                xVarB2.f500a = wVar;
                xVarB2.f504e = kVar.f4263d;
                xVarB2.f510k = jCurrentTimeMillis;
                xVarB2.f511l = System.currentTimeMillis();
                y yVarA = xVarB2.a();
                int i9 = yVarA.f516v;
                if (i9 == 100) {
                    x xVarB3 = dVar.b(false);
                    v4.d.j(xVarB3);
                    xVarB3.f500a = wVar;
                    xVarB3.f504e = kVar.f4263d;
                    xVarB3.f510k = jCurrentTimeMillis;
                    xVarB3.f511l = System.currentTimeMillis();
                    yVarA = xVarB3.a();
                    i9 = yVarA.f516v;
                }
                if (this.f4412a && i9 == 101) {
                    xVarB = yVarA.b();
                    zVar = b8.c.f2348c;
                } else {
                    xVarB = yVarA.b();
                    try {
                        String strA = y.a(yVarA, "Content-Type");
                        long jA = dVar2.a(yVarA);
                        zVar = new z(strA, jA, new o(new e8.c(dVar, dVar2.e(yVarA), jA)));
                    } catch (IOException e9) {
                        dVar.c(e9);
                        throw e9;
                    }
                }
                xVarB.f506g = zVar;
                y yVarA2 = xVarB.a();
                if (r7.i.C0("close", ((p) yVarA2.f513s.f5546e).b("Connection")) || r7.i.C0("close", y.a(yVarA2, "Connection"))) {
                    dVar2.h().l();
                }
                if (i9 == 204 || i9 == 205) {
                    a0 a0Var = yVarA2.f519y;
                    if ((a0Var != null ? ((z) a0Var).f521t : -1L) > 0) {
                        StringBuilder sb = new StringBuilder("HTTP ");
                        sb.append(i9);
                        sb.append(" had non-zero Content-Length: ");
                        sb.append(a0Var != null ? Long.valueOf(((z) a0Var).f521t) : null);
                        throw new ProtocolException(sb.toString());
                    }
                }
                return yVarA2;
            } catch (IOException e10) {
                dVar.c(e10);
                throw e10;
            }
        } catch (IOException e11) {
            mVar.getClass();
            v4.d.m(iVar, "call");
            dVar.c(e11);
            throw e11;
        }
    }
}
