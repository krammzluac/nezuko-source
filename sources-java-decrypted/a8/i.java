package a8;

import androidx.fragment.app.n0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f433f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f437d;

    static {
        g gVar = g.f423q;
        g gVar2 = g.f424r;
        g gVar3 = g.f425s;
        g gVar4 = g.f417k;
        g gVar5 = g.f419m;
        g gVar6 = g.f418l;
        g gVar7 = g.f420n;
        g gVar8 = g.f422p;
        g gVar9 = g.f421o;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9};
        g[] gVarArr2 = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, g.f415i, g.f416j, g.f413g, g.f414h, g.f411e, g.f412f, g.f410d};
        h hVar = new h();
        hVar.b((g[]) Arrays.copyOf(gVarArr, 9));
        c0 c0Var = c0.TLS_1_3;
        c0 c0Var2 = c0.TLS_1_2;
        hVar.e(c0Var, c0Var2);
        hVar.d();
        hVar.a();
        h hVar2 = new h();
        hVar2.b((g[]) Arrays.copyOf(gVarArr2, 16));
        hVar2.e(c0Var, c0Var2);
        hVar2.d();
        f432e = hVar2.a();
        h hVar3 = new h();
        hVar3.b((g[]) Arrays.copyOf(gVarArr2, 16));
        hVar3.e(c0Var, c0Var2, c0.TLS_1_1, c0.TLS_1_0);
        hVar3.d();
        hVar3.a();
        f433f = new i(false, false, null, null);
    }

    public i(boolean z, boolean z8, String[] strArr, String[] strArr2) {
        this.f434a = z;
        this.f435b = z8;
        this.f436c = strArr;
        this.f437d = strArr2;
    }

    public final List a() {
        String[] strArr = this.f436c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(g.f426t.d(str));
        }
        return z6.o.S0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.f434a) {
            return false;
        }
        String[] strArr = this.f437d;
        if (strArr != null && !b8.c.h(strArr, sSLSocket.getEnabledProtocols(), b7.b.f2341a)) {
            return false;
        }
        String[] strArr2 = this.f436c;
        return strArr2 == null || b8.c.h(strArr2, sSLSocket.getEnabledCipherSuites(), g.f408b);
    }

    public final List c() {
        String[] strArr = this.f437d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(n0.l(str));
        }
        return z6.o.S0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        i iVar = (i) obj;
        boolean z = iVar.f434a;
        boolean z8 = this.f434a;
        if (z8 != z) {
            return false;
        }
        return !z8 || (Arrays.equals(this.f436c, iVar.f436c) && Arrays.equals(this.f437d, iVar.f437d) && this.f435b == iVar.f435b);
    }

    public final int hashCode() {
        if (!this.f434a) {
            return 17;
        }
        String[] strArr = this.f436c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f437d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f435b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f434a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.f435b + ')';
    }
}
