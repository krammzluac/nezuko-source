// [reconstructed] Original obfuscated name: j7.i
// [reconstructed] Recovered name: kotlin.jvm.internal.Lambda (confidence: Tinggi)
// [reconstructed] Evidence: field `arity`, `getArity()`, toString via `renderLambdaToString(this)`; superclass semua lambda Nezuko
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class Lambda implements f, Serializable {
    private final int arity;

    public Lambda(int i9) {
        this.arity = i9;
    }

    @Override // j7.f
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        t.f5716a.getClass();
        String strA = u.a(this);
        recovered.v4.DiDalamnyaXLong.l(strA, "renderLambdaToString(this)");
        return strA;
    }
}
