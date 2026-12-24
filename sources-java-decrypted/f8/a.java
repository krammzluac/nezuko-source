package f8;

import a8.a0;
import a8.k;
import a8.m;
import a8.o;
import a8.p;
import a8.r;
import a8.s;
import a8.x;
import a8.y;
import a8.z;
import j.w;
import m8.j;
import r7.i;

/* JADX INFO: loaded from: classes.dex */
public final class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f4411a;

    public a(k kVar) {
        v4.d.m(kVar, "cookieJar");
        this.f4411a = kVar;
    }

    @Override // a8.s
    public final y a(f fVar) {
        a0 a0Var;
        w wVar = fVar.f4419f;
        a8.w wVarE = wVar.e();
        Object obj = wVar.f5547f;
        boolean z = false;
        if (((p) wVar.f5546e).b("Host") == null) {
            wVarE.b("Host", b8.c.t((r) wVar.f5544c, false));
        }
        if (((p) wVar.f5546e).b("Connection") == null) {
            wVarE.b("Connection", "Keep-Alive");
        }
        if (((p) wVar.f5546e).b("Accept-Encoding") == null && ((p) wVar.f5546e).b("Range") == null) {
            wVarE.b("Accept-Encoding", "gzip");
            z = true;
        }
        r rVar = (r) wVar.f5544c;
        k kVar = this.f4411a;
        ((m) kVar).getClass();
        v4.d.m(rVar, "url");
        if (((p) wVar.f5546e).b("User-Agent") == null) {
            wVarE.b("User-Agent", "okhttp/4.9.1");
        }
        y yVarB = fVar.b(wVarE.a());
        r rVar2 = (r) wVar.f5544c;
        p pVar = yVarB.f518x;
        e.b(kVar, rVar2, pVar);
        x xVarB = yVarB.b();
        xVarB.f500a = wVar;
        if (z && i.C0("gzip", y.a(yVarB, "Content-Encoding")) && e.a(yVarB) && (a0Var = yVarB.f519y) != null) {
            j jVar = new j(((z) a0Var).f522u);
            o oVarF = pVar.f();
            oVarF.c("Content-Encoding");
            oVarF.c("Content-Length");
            xVarB.f505f = oVarF.b().f();
            xVarB.f506g = new z(y.a(yVarB, "Content-Type"), -1L, new m8.o(jVar));
        }
        return xVarB.a();
    }
}
