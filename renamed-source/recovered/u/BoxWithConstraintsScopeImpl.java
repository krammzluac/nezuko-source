// [reconstructed] Original obfuscated name: u.s
// [reconstructed] Recovered name: recovered.u.BoxWithConstraintsScopeImpl (confidence: Tinggi)
// [reconstructed] Evidence: toString `BoxWithConstraintsScopeImpl(density=, constraints=`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.u;

/* JADX INFO: loaded from: classes.dex */
public final class BoxWithConstraintsScopeImpl implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.unit.Density f8923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8924b;

    public BoxWithConstraintsScopeImpl(androidx.compose.ui.unit.Density bVar, long j5) {
        this.f8923a = bVar;
        this.f8924b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return recovered.v4.DiDalamnyaXLong.c(this.f8923a, sVar.f8923a) && androidx.compose.ui.unit.Constraints.b(this.f8924b, sVar.f8924b);
    }

    public final int hashCode() {
        int iHashCode = this.f8923a.hashCode() * 31;
        long j5 = this.f8924b;
        return ((int) (j5 ^ (j5 >>> 32))) + iHashCode;
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f8923a + ", constraints=" + ((Object) androidx.compose.ui.unit.Constraints.i(this.f8924b)) + ')';
    }
}
