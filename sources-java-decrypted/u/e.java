package u;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8849b;

    public e(float f9) {
        this.f8848a = f9;
        this.f8849b = f9;
    }

    @Override // u.d, u.f
    public final float a() {
        return this.f8849b;
    }

    @Override // u.f
    public final void b(w1.b bVar, int i9, int[] iArr, int[] iArr2) {
        v4.d.m(bVar, "<this>");
        v4.d.m(iArr, "sizes");
        v4.d.m(iArr2, "outPositions");
        c(i9, bVar, w1.i.f9613s, iArr, iArr2);
    }

    @Override // u.d
    public final void c(int i9, w1.b bVar, w1.i iVar, int[] iArr, int[] iArr2) {
        int i10;
        int iMin;
        v4.d.m(bVar, "<this>");
        v4.d.m(iArr, "sizes");
        v4.d.m(iVar, "layoutDirection");
        v4.d.m(iArr2, "outPositions");
        if (iArr.length == 0) {
            return;
        }
        int iG = bVar.g(this.f8848a);
        boolean z = iVar == w1.i.f9614t;
        c cVar = h.f8865a;
        if (z) {
            i10 = 0;
            iMin = 0;
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i11 = iArr[length];
                int iMin2 = Math.min(i10, i9 - i11);
                iArr2[length] = iMin2;
                iMin = Math.min(iG, (i9 - iMin2) - i11);
                i10 = iArr2[length] + i11 + iMin;
            }
        } else {
            int length2 = iArr.length;
            int i12 = 0;
            i10 = 0;
            iMin = 0;
            int i13 = 0;
            while (i12 < length2) {
                int i14 = iArr[i12];
                int iMin3 = Math.min(i10, i9 - i14);
                iArr2[i13] = iMin3;
                int iMin4 = Math.min(iG, (i9 - iMin3) - i14);
                int i15 = iArr2[i13] + i14 + iMin4;
                i12++;
                i13++;
                iMin = iMin4;
                i10 = i15;
            }
        }
        int i16 = i10 - iMin;
        if (i16 < i9) {
            int iIntValue = Integer.valueOf(i8.d.X((1 + (iVar != w1.i.f9613s ? (-1.0f) * (-1) : -1.0f)) * (Integer.valueOf(i9 - i16).intValue() / 2.0f))).intValue();
            int length3 = iArr2.length;
            for (int i17 = 0; i17 < length3; i17++) {
                iArr2[i17] = iArr2[i17] + iIntValue;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e) || !w1.d.a(this.f8848a, ((e) obj).f8848a)) {
            return false;
        }
        g gVar = g.f8859s;
        return v4.d.c(gVar, gVar);
    }

    public final int hashCode() {
        return g.f8859s.hashCode() + (((Float.floatToIntBits(this.f8848a) * 31) + 1) * 31);
    }

    public final String toString() {
        return "Arrangement#spacedAligned(" + ((Object) w1.d.b(this.f8848a)) + ", " + g.f8859s + ')';
    }
}
