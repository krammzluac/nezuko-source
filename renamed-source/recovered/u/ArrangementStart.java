// [reconstructed] Original obfuscated name: u.c
// [reconstructed] Recovered name: recovered.u.ArrangementStart (confidence: Tinggi)
// [reconstructed] Evidence: toString `Arrangement#Start`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.u;

/* JADX INFO: loaded from: classes.dex */
public final class ArrangementStart implements d {
    @Override // u.d, u.f
    public final float a() {
        return 0;
    }

    @Override // u.d
    public final void ArrangementStart(int i9, androidx.compose.ui.unit.Density bVar, androidx.compose.ui.unit.LayoutDirection iVar, int[] iArr, int[] iArr2) {
        recovered.v4.DiDalamnyaXLong.m(bVar, "<this>");
        recovered.v4.DiDalamnyaXLong.m(iArr, "sizes");
        recovered.v4.DiDalamnyaXLong.m(iVar, "layoutDirection");
        recovered.v4.DiDalamnyaXLong.m(iArr2, "outPositions");
        if (iVar == androidx.compose.ui.unit.LayoutDirection.f9613s) {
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
