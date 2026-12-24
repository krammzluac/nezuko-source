package h8;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class v implements f8.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f4977g = b8.c.j("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List f4978h = b8.c.j("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile a0 f4979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a8.v f4980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f4981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e8.k f4982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f8.f f4983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f4984f;

    public v(a8.u uVar, e8.k kVar, f8.f fVar, u uVar2) {
        v4.d.m(kVar, "connection");
        this.f4982d = kVar;
        this.f4983e = fVar;
        this.f4984f = uVar2;
        a8.v vVar = a8.v.H2_PRIOR_KNOWLEDGE;
        this.f4980b = uVar.J.contains(vVar) ? vVar : a8.v.HTTP_2;
    }

    @Override // f8.d
    public final long a(a8.y yVar) {
        if (f8.e.a(yVar)) {
            return b8.c.i(yVar);
        }
        return 0L;
    }

    @Override // f8.d
    public final m8.s b(j.w wVar, long j5) {
        a0 a0Var = this.f4979a;
        v4.d.j(a0Var);
        return a0Var.g();
    }

    @Override // f8.d
    public final void c() throws InterruptedIOException {
        a0 a0Var = this.f4979a;
        v4.d.j(a0Var);
        a0Var.g().close();
    }

    @Override // f8.d
    public final void cancel() {
        this.f4981c = true;
        a0 a0Var = this.f4979a;
        if (a0Var != null) {
            a0Var.e(b.f4881y);
        }
    }

    @Override // f8.d
    public final void d() {
        this.f4984f.flush();
    }

    @Override // f8.d
    public final m8.t e(a8.y yVar) {
        a0 a0Var = this.f4979a;
        v4.d.j(a0Var);
        return a0Var.f4868g;
    }

    @Override // f8.d
    public final a8.x f(boolean z) throws IOException {
        a8.p pVar;
        a0 a0Var = this.f4979a;
        v4.d.j(a0Var);
        synchronized (a0Var) {
            a0Var.f4870i.h();
            while (a0Var.f4866e.isEmpty() && a0Var.f4872k == null) {
                try {
                    a0Var.l();
                } catch (Throwable th) {
                    a0Var.f4870i.l();
                    throw th;
                }
            }
            a0Var.f4870i.l();
            if (!(!a0Var.f4866e.isEmpty())) {
                IOException iOException = a0Var.f4873l;
                if (iOException != null) {
                    throw iOException;
                }
                b bVar = a0Var.f4872k;
                v4.d.j(bVar);
                throw new g0(bVar);
            }
            Object objRemoveFirst = a0Var.f4866e.removeFirst();
            v4.d.l(objRemoveFirst, "headersQueue.removeFirst()");
            pVar = (a8.p) objRemoveFirst;
        }
        a8.v vVar = this.f4980b;
        v4.d.m(vVar, "protocol");
        ArrayList arrayList = new ArrayList(20);
        int size = pVar.size();
        f8.h hVarC = null;
        for (int i9 = 0; i9 < size; i9++) {
            String strD = pVar.d(i9);
            String strG = pVar.g(i9);
            if (v4.d.c(strD, ":status")) {
                hVarC = s4.j.c("HTTP/1.1 " + strG);
            } else if (!f4978h.contains(strD)) {
                v4.d.m(strD, "name");
                v4.d.m(strG, "value");
                arrayList.add(strD);
                arrayList.add(r7.i.Z0(strG).toString());
            }
        }
        if (hVarC == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        a8.x xVar = new a8.x();
        xVar.f501b = vVar;
        xVar.f502c = hVarC.f4425b;
        String str = hVarC.f4426c;
        v4.d.m(str, "message");
        xVar.f503d = str;
        Object[] array = arrayList.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        a8.o oVar = new a8.o();
        ArrayList arrayList2 = oVar.f458a;
        v4.d.m(arrayList2, "<this>");
        arrayList2.addAll(z6.k.A((String[]) array));
        xVar.f505f = oVar;
        if (z && xVar.f502c == 100) {
            return null;
        }
        return xVar;
    }

    @Override // f8.d
    public final void g(j.w wVar) throws IOException {
        int i9;
        a0 a0Var;
        if (this.f4979a != null) {
            return;
        }
        Object obj = wVar.f5547f;
        a8.p pVar = (a8.p) wVar.f5546e;
        ArrayList arrayList = new ArrayList(pVar.size() + 4);
        arrayList.add(new c(c.f4892f, (String) wVar.f5545d));
        m8.h hVar = c.f4893g;
        a8.r rVar = (a8.r) wVar.f5544c;
        v4.d.m(rVar, "url");
        String strB = rVar.b();
        String strD = rVar.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new c(hVar, strB));
        String strB2 = ((a8.p) wVar.f5546e).b("Host");
        if (strB2 != null) {
            arrayList.add(new c(c.f4895i, strB2));
        }
        arrayList.add(new c(c.f4894h, ((a8.r) wVar.f5544c).f470b));
        int size = pVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strD2 = pVar.d(i10);
            Locale locale = Locale.US;
            v4.d.l(locale, "Locale.US");
            if (strD2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = strD2.toLowerCase(locale);
            v4.d.l(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            if (!f4977g.contains(lowerCase) || (v4.d.c(lowerCase, "te") && v4.d.c(pVar.g(i10), "trailers"))) {
                arrayList.add(new c(lowerCase, pVar.g(i10)));
            }
        }
        u uVar = this.f4984f;
        uVar.getClass();
        boolean z = !false;
        synchronized (uVar.Q) {
            synchronized (uVar) {
                try {
                    if (uVar.f4975x > 1073741823) {
                        uVar.k(b.f4880x);
                    }
                    if (uVar.f4976y) {
                        throw new a();
                    }
                    i9 = uVar.f4975x;
                    uVar.f4975x = i9 + 2;
                    a0Var = new a0(i9, uVar, z, false, null);
                    if (a0Var.i()) {
                        uVar.f4972u.put(Integer.valueOf(i9), a0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            uVar.Q.g(i9, arrayList, z);
        }
        uVar.Q.flush();
        this.f4979a = a0Var;
        if (this.f4981c) {
            a0 a0Var2 = this.f4979a;
            v4.d.j(a0Var2);
            a0Var2.e(b.f4881y);
            throw new IOException("Canceled");
        }
        a0 a0Var3 = this.f4979a;
        v4.d.j(a0Var3);
        e8.h hVar2 = a0Var3.f4870i;
        long j5 = this.f4983e.f4421h;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        hVar2.g(j5, timeUnit);
        a0 a0Var4 = this.f4979a;
        v4.d.j(a0Var4);
        a0Var4.f4871j.g(this.f4983e.f4422i, timeUnit);
    }

    @Override // f8.d
    public final e8.k h() {
        return this.f4982d;
    }
}
