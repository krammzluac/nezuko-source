// [reconstructed] Original obfuscated name: e7.i
// [reconstructed] Recovered name: kotlin.coroutines.jvm.internal.SuspendLambda (confidence: Tinggi)
// [reconstructed] Evidence: extends `e7.a`, implements Function; superclass lambda suspend slider
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package kotlin.coroutines.jvm.internal;

import j7.t;
import j7.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class SuspendLambda extends c implements j7.f {
    private final int arity;

    public SuspendLambda(int i9, kotlin.coroutines.Continuation eVar) {
        super(eVar);
        this.arity = i9;
    }

    @Override // j7.f
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        t.f5716a.getClass();
        String strA = u.a(this);
        recovered.v4.DiDalamnyaXLong.l(strA, "renderLambdaToString(this)");
        return strA;
    }
}
