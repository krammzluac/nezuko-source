package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class o5 extends q5 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f3074w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f3075x;

    public o5(int i9, byte[] bArr, int i10) {
        super(bArr);
        p5.g(i9, i9 + i10, bArr.length);
        this.f3074w = i9;
        this.f3075x = i10;
    }

    @Override // com.google.android.gms.internal.measurement.q5, com.google.android.gms.internal.measurement.p5
    public final byte f(int i9) {
        int i10 = this.f3075x;
        if (((i10 - (i9 + 1)) | i9) >= 0) {
            return this.f3106v[this.f3074w + i9];
        }
        if (i9 < 0) {
            throw new ArrayIndexOutOfBoundsException(a2.a.k("Index < 0: ", i9));
        }
        throw new ArrayIndexOutOfBoundsException(a2.a.m("Index > length: ", i9, ", ", i10));
    }

    @Override // com.google.android.gms.internal.measurement.q5, com.google.android.gms.internal.measurement.p5
    public final byte n(int i9) {
        return this.f3106v[this.f3074w + i9];
    }

    @Override // com.google.android.gms.internal.measurement.q5, com.google.android.gms.internal.measurement.p5
    public final int o() {
        return this.f3075x;
    }

    @Override // com.google.android.gms.internal.measurement.q5
    public final int p() {
        return this.f3074w;
    }
}
