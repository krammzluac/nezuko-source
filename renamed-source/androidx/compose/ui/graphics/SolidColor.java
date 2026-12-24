// [reconstructed] Original obfuscated name: s0.g0
// [reconstructed] Recovered name: androidx.compose.ui.graphics.SolidColor (confidence: Tinggi)
// [reconstructed] Evidence: toString `SolidColor(value=`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class SolidColor extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8382a;

    public SolidColor(long j5) {
        this.f8382a = j5;
    }

    @Override // s0.n
    public final void a(float f9, long j5, e eVar) {
        recovered.v4.DiDalamnyaXLong.m(eVar, "p");
        eVar.a(1.0f);
        long jB = this.f8382a;
        if (f9 != 1.0f) {
            jB = r.b(jB, r.d(jB) * f9);
        }
        eVar.c(jB);
        if (eVar.f8374c != null) {
            eVar.d(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g0) {
            return r.c(this.f8382a, ((g0) obj).f8382a);
        }
        return false;
    }

    public final int hashCode() {
        int i9 = r.f8403h;
        return y6.j.a(this.f8382a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) r.i(this.f8382a)) + ')';
    }
}
