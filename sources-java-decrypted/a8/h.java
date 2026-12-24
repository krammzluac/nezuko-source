package a8;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f428a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f431d;

    public final i a() {
        return new i(this.f428a, this.f431d, this.f429b, this.f430c);
    }

    public final void b(g... gVarArr) {
        v4.d.m(gVarArr, "cipherSuites");
        if (!this.f428a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }
        ArrayList arrayList = new ArrayList(gVarArr.length);
        for (g gVar : gVarArr) {
            arrayList.add(gVar.f427a);
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final void c(String... strArr) {
        v4.d.m(strArr, "cipherSuites");
        if (!this.f428a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }
        if (!(!(strArr.length == 0))) {
            throw new IllegalArgumentException("At least one cipher suite is required".toString());
        }
        Object objClone = strArr.clone();
        if (objClone == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        }
        this.f429b = (String[]) objClone;
    }

    public final void d() {
        if (!this.f428a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
        }
        this.f431d = true;
    }

    public final void e(c0... c0VarArr) {
        if (!this.f428a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }
        ArrayList arrayList = new ArrayList(c0VarArr.length);
        for (c0 c0Var : c0VarArr) {
            arrayList.add(c0Var.f404s);
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        f((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final void f(String... strArr) {
        v4.d.m(strArr, "tlsVersions");
        if (!this.f428a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }
        if (!(!(strArr.length == 0))) {
            throw new IllegalArgumentException("At least one TLS version is required".toString());
        }
        Object objClone = strArr.clone();
        if (objClone == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        }
        this.f430c = (String[]) objClone;
    }
}
