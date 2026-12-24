// [reconstructed] Original obfuscated name: c0.u0
// [reconstructed] Recovered name: androidx.compose.runtime.DisposableEffectImpl (confidence: Sedang)
// [reconstructed] Evidence: field effect Function1; `d0Var2.e0(new u0(aVar))` pola DisposableEffect
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class DisposableEffectImpl implements d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f2627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v0 f2628b;

    public DisposableEffectImpl(kotlin.jvm.functions.Function1 cVar) {
        recovered.v4.DiDalamnyaXLong.m(cVar, "effect");
        this.f2627a = cVar;
    }

    @Override // c0.d2
    public final void a() {
        v0 v0Var = this.f2628b;
        if (v0Var != null) {
            v0Var.a();
        }
        this.f2628b = null;
    }

    @Override // c0.d2
    public final void b() {
        this.f2628b = (v0) this.f2627a.invoke(e0.f2464g);
    }

    @Override // c0.d2
    public final void c() {
    }
}
