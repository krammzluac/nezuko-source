package m8;

import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class r extends h {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final transient byte[][] f6596w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final transient int[] f6597x;

    public r(byte[][] bArr, int[] iArr) {
        super(h.f6563v.f6566u);
        this.f6596w = bArr;
        this.f6597x = iArr;
    }

    @Override // m8.h
    public final String a() {
        throw null;
    }

    @Override // m8.h
    public final int b() {
        return this.f6597x[this.f6596w.length - 1];
    }

    @Override // m8.h
    public final String c() {
        return new h(k()).c();
    }

    @Override // m8.h
    public final byte[] d() {
        return k();
    }

    @Override // m8.h
    public final byte e(int i9) {
        byte[][] bArr = this.f6596w;
        int length = bArr.length - 1;
        int[] iArr = this.f6597x;
        z.u(iArr[length], i9, 1L);
        int I = z.I(this, i9);
        return bArr[I][(i9 - (I == 0 ? 0 : iArr[I - 1])) + iArr[bArr.length + I]];
    }

    @Override // m8.h
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (hVar.b() == b() && g(hVar, b())) {
                return true;
            }
        }
        return false;
    }

    @Override // m8.h
    public final boolean f(int i9, int i10, int i11, byte[] bArr) {
        v4.d.m(bArr, "other");
        if (i9 < 0 || i9 > b() - i11 || i10 < 0 || i10 > bArr.length - i11) {
            return false;
        }
        int i12 = i11 + i9;
        int I = z.I(this, i9);
        while (i9 < i12) {
            int[] iArr = this.f6597x;
            int i13 = I == 0 ? 0 : iArr[I - 1];
            int i14 = iArr[I] - i13;
            byte[][] bArr2 = this.f6596w;
            int i15 = iArr[bArr2.length + I];
            int iMin = Math.min(i12, i14 + i13) - i9;
            if (!z.l((i9 - i13) + i15, i10, iMin, bArr2[I], bArr)) {
                return false;
            }
            i10 += iMin;
            i9 += iMin;
            I++;
        }
        return true;
    }

    @Override // m8.h
    public final boolean g(h hVar, int i9) {
        v4.d.m(hVar, "other");
        if (b() - i9 < 0) {
            return false;
        }
        int I = z.I(this, 0);
        int i10 = 0;
        int i11 = 0;
        while (i10 < i9) {
            int[] iArr = this.f6597x;
            int i12 = I == 0 ? 0 : iArr[I - 1];
            int i13 = iArr[I] - i12;
            byte[][] bArr = this.f6596w;
            int i14 = iArr[bArr.length + I];
            int iMin = Math.min(i9, i13 + i12) - i10;
            if (!hVar.f(i11, (i10 - i12) + i14, iMin, bArr[I])) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            I++;
        }
        return true;
    }

    @Override // m8.h
    public final h h() {
        return new h(k()).h();
    }

    @Override // m8.h
    public final int hashCode() {
        int i9 = this.f6564s;
        if (i9 != 0) {
            return i9;
        }
        byte[][] bArr = this.f6596w;
        int length = bArr.length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int[] iArr = this.f6597x;
            int i13 = iArr[length + i10];
            int i14 = iArr[i10];
            byte[] bArr2 = bArr[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr2[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        this.f6564s = i11;
        return i11;
    }

    @Override // m8.h
    public final void j(e eVar, int i9) {
        v4.d.m(eVar, "buffer");
        int I = z.I(this, 0);
        int i10 = 0;
        while (i10 < i9) {
            int[] iArr = this.f6597x;
            int i11 = I == 0 ? 0 : iArr[I - 1];
            int i12 = iArr[I] - i11;
            byte[][] bArr = this.f6596w;
            int i13 = iArr[bArr.length + I];
            int iMin = Math.min(i9, i12 + i11) - i10;
            int i14 = (i10 - i11) + i13;
            p pVar = new p(bArr[I], i14, i14 + iMin, true);
            p pVar2 = eVar.f6561s;
            if (pVar2 == null) {
                pVar.f6592g = pVar;
                pVar.f6591f = pVar;
                eVar.f6561s = pVar;
            } else {
                p pVar3 = pVar2.f6592g;
                v4.d.j(pVar3);
                pVar3.b(pVar);
            }
            i10 += iMin;
            I++;
        }
        eVar.f6562t += (long) b();
    }

    public final byte[] k() {
        byte[] bArr = new byte[b()];
        byte[][] bArr2 = this.f6596w;
        int length = bArr2.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < length) {
            int[] iArr = this.f6597x;
            int i12 = iArr[length + i9];
            int i13 = iArr[i9];
            int i14 = i13 - i10;
            z6.k.B(i11, i12, i12 + i14, bArr2[i9], bArr);
            i11 += i14;
            i9++;
            i10 = i13;
        }
        return bArr;
    }

    @Override // m8.h
    public final String toString() {
        return new h(k()).toString();
    }
}
