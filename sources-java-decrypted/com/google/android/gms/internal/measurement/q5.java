package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public class q5 extends p5 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final byte[] f3106v;

    public q5(byte[] bArr) {
        this.f3093s = 0;
        bArr.getClass();
        this.f3106v = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p5) || o() != ((p5) obj).o()) {
            return false;
        }
        if (o() == 0) {
            return true;
        }
        if (!(obj instanceof q5)) {
            return obj.equals(this);
        }
        q5 q5Var = (q5) obj;
        int i9 = this.f3093s;
        int i10 = q5Var.f3093s;
        if (i9 != 0 && i10 != 0 && i9 != i10) {
            return false;
        }
        int iO = o();
        if (iO > q5Var.o()) {
            throw new IllegalArgumentException("Length too large: " + iO + o());
        }
        if (iO > q5Var.o()) {
            throw new IllegalArgumentException(a2.a.m("Ran off end of other: 0, ", iO, ", ", q5Var.o()));
        }
        int iP = p() + iO;
        int iP2 = p();
        int iP3 = q5Var.p();
        while (iP2 < iP) {
            if (this.f3106v[iP2] != q5Var.f3106v[iP3]) {
                return false;
            }
            iP2++;
            iP3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.p5
    public byte f(int i9) {
        return this.f3106v[i9];
    }

    @Override // com.google.android.gms.internal.measurement.p5
    public byte n(int i9) {
        return this.f3106v[i9];
    }

    @Override // com.google.android.gms.internal.measurement.p5
    public int o() {
        return this.f3106v.length;
    }

    public int p() {
        return 0;
    }
}
