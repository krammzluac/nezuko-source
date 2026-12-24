// [reconstructed] Original obfuscated name: p1.l
// [reconstructed] Recovered name: androidx.compose.ui.text.font.FontWeight (confidence: Tinggi)
// [reconstructed] Evidence: toString `FontWeight(weight=`, string range [1,1000]; `p1.l.f7034x/f7031u` = Bold/Normal pola
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.ui.text.font;

import recovered.r.DpTextUnitLayoutNodeEmit;

/* JADX INFO: loaded from: classes.dex */
public final class FontWeight implements Comparable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final l f7030t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final l f7031u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final l f7032v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final l f7033w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final l f7034x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f7035s;

    static {
        l lVar = new FontWeight(100);
        l lVar2 = new FontWeight(200);
        l lVar3 = new FontWeight(300);
        l lVar4 = new FontWeight(400);
        l lVar5 = new FontWeight(500);
        l lVar6 = new FontWeight(600);
        f7030t = lVar6;
        l lVar7 = new FontWeight(700);
        l lVar8 = new FontWeight(800);
        l lVar9 = new FontWeight(900);
        f7031u = lVar4;
        f7032v = lVar5;
        f7033w = lVar6;
        f7034x = lVar7;
        recovered.v4.DiDalamnyaXLong.U(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9);
    }

    public FontWeight(int i9) {
        this.f7035s = i9;
        if (1 > i9 || i9 >= 1001) {
            throw new IllegalArgumentException(recovered.a2.StringBuilderConstraintLayoutCompose.k("Font weight can be in range [1, 1000]. Current value: ", i9).toString());
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l lVar) {
        recovered.v4.DiDalamnyaXLong.m(lVar, "other");
        return recovered.v4.DiDalamnyaXLong.v(this.f7035s, lVar.f7035s);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return this.f7035s == ((l) obj).f7035s;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7035s;
    }

    public final String toString() {
        return y1.i(new StringBuilder("FontWeight(weight="), this.f7035s, ')');
    }
}
