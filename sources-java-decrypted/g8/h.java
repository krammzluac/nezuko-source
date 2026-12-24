package g8;

import a8.p;
import a8.r;
import a8.u;
import a8.v;
import a8.x;
import a8.y;
import e8.k;
import j.w;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import m8.s;
import m8.t;
import r7.i;
import s4.j;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f8.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f4712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f4713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f4714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f4715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m8.g f4716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m8.f f4717g;

    public h(u uVar, k kVar, m8.g gVar, m8.f fVar) {
        v4.d.m(kVar, "connection");
        this.f4714d = uVar;
        this.f4715e = kVar;
        this.f4716f = gVar;
        this.f4717g = fVar;
        this.f4712b = new a(gVar);
    }

    @Override // f8.d
    public final long a(y yVar) {
        if (!f8.e.a(yVar)) {
            return 0L;
        }
        if (i.C0("chunked", y.a(yVar, "Transfer-Encoding"))) {
            return -1L;
        }
        return b8.c.i(yVar);
    }

    @Override // f8.d
    public final s b(w wVar, long j5) {
        Object obj = wVar.f5547f;
        if (i.C0("chunked", ((p) wVar.f5546e).b("Transfer-Encoding"))) {
            if (this.f4711a == 1) {
                this.f4711a = 2;
                return new c(this);
            }
            throw new IllegalStateException(("state: " + this.f4711a).toString());
        }
        if (j5 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f4711a == 1) {
            this.f4711a = 2;
            return new f(this);
        }
        throw new IllegalStateException(("state: " + this.f4711a).toString());
    }

    @Override // f8.d
    public final void c() {
        this.f4717g.flush();
    }

    @Override // f8.d
    public final void cancel() {
        Socket socket = this.f4715e.f4261b;
        if (socket != null) {
            b8.c.c(socket);
        }
    }

    @Override // f8.d
    public final void d() {
        this.f4717g.flush();
    }

    @Override // f8.d
    public final t e(y yVar) {
        if (!f8.e.a(yVar)) {
            return i(0L);
        }
        if (i.C0("chunked", y.a(yVar, "Transfer-Encoding"))) {
            r rVar = (r) yVar.f513s.f5544c;
            if (this.f4711a == 4) {
                this.f4711a = 5;
                return new d(this, rVar);
            }
            throw new IllegalStateException(("state: " + this.f4711a).toString());
        }
        long jI = b8.c.i(yVar);
        if (jI != -1) {
            return i(jI);
        }
        if (this.f4711a == 4) {
            this.f4711a = 5;
            this.f4715e.l();
            return new g(this);
        }
        throw new IllegalStateException(("state: " + this.f4711a).toString());
    }

    @Override // f8.d
    public final x f(boolean z) throws IOException {
        a aVar = this.f4712b;
        int i9 = this.f4711a;
        if (i9 != 1 && i9 != 3) {
            throw new IllegalStateException(("state: " + this.f4711a).toString());
        }
        try {
            String strJ = aVar.f4694b.j(aVar.f4693a);
            aVar.f4693a -= (long) strJ.length();
            f8.h hVarC = j.c(strJ);
            int i10 = hVarC.f4425b;
            x xVar = new x();
            v vVar = hVarC.f4424a;
            v4.d.m(vVar, "protocol");
            xVar.f501b = vVar;
            xVar.f502c = i10;
            String str = hVarC.f4426c;
            v4.d.m(str, "message");
            xVar.f503d = str;
            xVar.f505f = aVar.a().f();
            if (z && i10 == 100) {
                return null;
            }
            if (i10 == 100) {
                this.f4711a = 3;
                return xVar;
            }
            this.f4711a = 4;
            return xVar;
        } catch (EOFException e9) {
            throw new IOException("unexpected end of stream on " + this.f4715e.f4276q.f381a.f369a.f(), e9);
        }
    }

    @Override // f8.d
    public final void g(w wVar) {
        Proxy.Type type = this.f4715e.f4276q.f382b.type();
        v4.d.l(type, "connection.route().proxy.type()");
        StringBuilder sb = new StringBuilder();
        sb.append((String) wVar.f5545d);
        sb.append(' ');
        Object obj = wVar.f5544c;
        if (((r) obj).f469a || type != Proxy.Type.HTTP) {
            r rVar = (r) obj;
            v4.d.m(rVar, "url");
            String strB = rVar.b();
            String strD = rVar.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append((r) obj);
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        v4.d.l(string, "StringBuilder().apply(builderAction).toString()");
        j((p) wVar.f5546e, string);
    }

    @Override // f8.d
    public final k h() {
        return this.f4715e;
    }

    public final e i(long j5) {
        if (this.f4711a == 4) {
            this.f4711a = 5;
            return new e(this, j5);
        }
        throw new IllegalStateException(("state: " + this.f4711a).toString());
    }

    public final void j(p pVar, String str) {
        v4.d.m(pVar, "headers");
        v4.d.m(str, "requestLine");
        if (!(this.f4711a == 0)) {
            throw new IllegalStateException(("state: " + this.f4711a).toString());
        }
        m8.f fVar = this.f4717g;
        fVar.x(str).x("\r\n");
        int size = pVar.size();
        for (int i9 = 0; i9 < size; i9++) {
            fVar.x(pVar.d(i9)).x(": ").x(pVar.g(i9)).x("\r\n");
        }
        fVar.x("\r\n");
        this.f4711a = 1;
    }
}
