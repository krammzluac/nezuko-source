// [reconstructed] Original obfuscated name: k0.c
// [reconstructed] Recovered name: recovered.k0.RememberSaveable (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: invoke membaca saver+state lalu `kVar.f5751a.invoke(new b(), value)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.k0;

import androidx.compose.runtime.State;

/* JADX INFO: loaded from: classes.dex */
public final class RememberSaveable extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ s2 f5739s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ s2 f5740t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RememberSaveable(s2 s2Var, s2 s2Var2, d dVar) {
        super(0);
        this.f5739s = s2Var;
        this.f5740t = s2Var2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        k kVar = (k) this.f5739s.getValue();
        b bVar = new b();
        Object value = this.f5740t.getValue();
        kVar.getClass();
        return kVar.f5751a.invoke(bVar, value);
    }
}
