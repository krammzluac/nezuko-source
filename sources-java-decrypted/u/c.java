package u;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {
    @Override // u.d, u.f
    public final float a() {
        return 0;
    }

    @Override // u.d
    public final void c(int i9, w1.b bVar, w1.i iVar, int[] iArr, int[] iArr2) {
        v4.d.m(bVar, "<this>");
        v4.d.m(iArr, "sizes");
        v4.d.m(iVar, "layoutDirection");
        v4.d.m(iArr2, "outPositions");
        if (iVar == w1.i.f9613s) {
            h.b(iArr, iArr2, false);
            return;
        }
        c cVar = h.f8865a;
        int i10 = 0;
        for (int i11 : iArr) {
            i10 += i11;
        }
        int i12 = i9 - i10;
        int length = iArr.length;
        while (true) {
            length--;
            if (-1 >= length) {
                return;
            }
            int i13 = iArr[length];
            iArr2[length] = i12;
            i12 += i13;
        }
    }

    public final String toString() {
        return "Arrangement#Start";
    }
}
