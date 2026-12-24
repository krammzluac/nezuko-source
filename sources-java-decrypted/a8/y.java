package a8;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Closeable {
    public final y A;
    public final y B;
    public final long C;
    public final long D;
    public final e8.d E;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final j.w f513s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final v f514t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f515u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f516v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final n f517w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p f518x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final a0 f519y;
    public final y z;

    public y(j.w wVar, v vVar, String str, int i9, n nVar, p pVar, a0 a0Var, y yVar, y yVar2, y yVar3, long j5, long j9, e8.d dVar) {
        this.f513s = wVar;
        this.f514t = vVar;
        this.f515u = str;
        this.f516v = i9;
        this.f517w = nVar;
        this.f518x = pVar;
        this.f519y = a0Var;
        this.z = yVar;
        this.A = yVar2;
        this.B = yVar3;
        this.C = j5;
        this.D = j9;
        this.E = dVar;
    }

    public static String a(y yVar, String str) {
        yVar.getClass();
        String strB = yVar.f518x.b(str);
        if (strB != null) {
            return strB;
        }
        return null;
    }

    public final x b() {
        x xVar = new x();
        xVar.f500a = this.f513s;
        xVar.f501b = this.f514t;
        xVar.f502c = this.f516v;
        xVar.f503d = this.f515u;
        xVar.f504e = this.f517w;
        xVar.f505f = this.f518x.f();
        xVar.f506g = this.f519y;
        xVar.f507h = this.z;
        xVar.f508i = this.A;
        xVar.f509j = this.B;
        xVar.f510k = this.C;
        xVar.f511l = this.D;
        xVar.f512m = this.E;
        return xVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a0 a0Var = this.f519y;
        if (a0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
        }
        a0Var.close();
    }

    public final String toString() {
        return "Response{protocol=" + this.f514t + ", code=" + this.f516v + ", message=" + this.f515u + ", url=" + ((r) this.f513s.f5544c) + '}';
    }
}
