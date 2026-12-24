package androidx.compose.material3;

import e1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class s implements e1.m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f815s;

    public s(long j5) {
        this.f815s = j5;
    }

    @Override // e1.m
    public final e1.w b(e1.y yVar, e1.u uVar, long j5) {
        v4.d.m(yVar, "$this$measure");
        i0 i0VarA = uVar.a(j5);
        int i9 = i0VarA.f4108s;
        long j9 = w1.f.f9607b;
        long j10 = this.f815s;
        if (j10 == j9) {
            throw new IllegalStateException("DpSize is unspecified".toString());
        }
        int iMax = Math.max(i9, yVar.g(Float.intBitsToFloat((int) (j10 >> 32))));
        int i10 = i0VarA.f4109t;
        if (j10 == j9) {
            throw new IllegalStateException("DpSize is unspecified".toString());
        }
        int iMax2 = Math.max(i10, yVar.g(Float.intBitsToFloat((int) (4294967295L & j10))));
        return yVar.f(iMax, iMax2, z6.r.f11104s, new x.e(iMax, iMax2, i0VarA));
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        s sVar = obj instanceof s ? (s) obj : null;
        if (sVar == null) {
            return false;
        }
        int i9 = w1.f.f9608c;
        return this.f815s == sVar.f815s;
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        int i9 = w1.f.f9608c;
        long j5 = this.f815s;
        return (int) (j5 ^ (j5 >>> 32));
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }
}
