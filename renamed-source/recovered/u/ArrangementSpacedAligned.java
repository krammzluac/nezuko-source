// [reconstructed] Original obfuscated name: u.e
// [reconstructed] Recovered name: recovered.u.ArrangementSpacedAligned (confidence: Tinggi)
// [reconstructed] Evidence: toString `Arrangement#spacedAligned(`; `new u.e(2f)` = spacedBy(2.dp)
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.u;

/* JADX INFO: loaded from: classes.dex */
public final class ArrangementSpacedAligned implements d, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8849b;

    public ArrangementSpacedAligned(float f9) {
        this.f8848a = f9;
        this.f8849b = f9;
    }

    @Override // u.d, u.f
    public final float a() {
        return this.f8849b;
    }

    @Override // u.f
    public final void b(androidx.compose.ui.unit.Density bVar, int i9, int[] iArr, int[] iArr2) {
        recovered.v4.DiDalamnyaXLong.m(bVar, "<this>");
        recovered.v4.DiDalamnyaXLong.m(iArr, "sizes");
        recovered.v4.DiDalamnyaXLong.m(iArr2, "outPositions");
        c(i9, bVar, androidx.compose.ui.unit.LayoutDirection.f9613s, iArr, iArr2);
    }

    @Override // u.d
    public final void c(int i9, androidx.compose.ui.unit.Density bVar, androidx.compose.ui.unit.LayoutDirection iVar, int[] iArr, int[] iArr2) {
        int i10;
        int iMin;
        recovered.v4.DiDalamnyaXLong.m(bVar, "<this>");
        recovered.v4.DiDalamnyaXLong.m(iArr, "sizes");
        recovered.v4.DiDalamnyaXLong.m(iVar, "layoutDirection");
        recovered.v4.DiDalamnyaXLong.m(iArr2, "outPositions");
        if (iArr.length == 0) {
            return;
        }
        int iG = bVar.g(this.f8848a);
        boolean z = iVar == androidx.compose.ui.unit.LayoutDirection.f9614t;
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
            int iIntValue = Integer.valueOf(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X((1 + (iVar != androidx.compose.ui.unit.LayoutDirection.f9613s ? (-1.0f) * (-1) : -1.0f)) * (Integer.valueOf(i9 - i16).intValue() / 2.0f))).intValue();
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
        return recovered.v4.DiDalamnyaXLong.c(gVar, gVar);
    }

    public final int hashCode() {
        return g.f8859s.hashCode() + (((Float.floatToIntBits(this.f8848a) * 31) + 1) * 31);
    }

    public final String toString() {
        return "Arrangement#spacedAligned(" + ((Object) w1.d.b(this.f8848a)) + ", " + g.f8859s + ')';
    }
}
