// [reconstructed] Original obfuscated name: c0.s1
// [reconstructed] Recovered name: androidx.compose.runtime.CompositionLocal (confidence: Tinggi)
// [reconstructed] Evidence: string `defaultFactory`; tipe `LocalActiveDraggingSlider`, `LocalDraggingChanged`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public abstract class CompositionLocal extends l0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompositionLocal(kotlin.jvm.functions.Function0 aVar) {
        super(aVar);
        recovered.v4.DiDalamnyaXLong.m(aVar, "defaultFactory");
    }

    public final t1 b(Object obj) {
        return new t1(this, obj, true);
    }
}
