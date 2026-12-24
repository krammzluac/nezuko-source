// [reconstructed] Original obfuscated name: q.e0
// [reconstructed] Recovered name: androidx.compose.animation.core.MutableTransitionState (confidence: Tinggi)
// [reconstructed] Evidence: tiga field MutableState (current/target/isRunning pola); field `$transitionState`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.animation.core;

import androidx.compose.runtime.StructuralEqualityPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class MutableTransitionState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.ParcelableSnapshotMutableState f7162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.ParcelableSnapshotMutableState f7163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.ParcelableSnapshotMutableState f7164c;

    public MutableTransitionState(Object obj) {
        v2 v2Var = v2.f2645a;
        this.f7162a = recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.z(obj, v2Var);
        this.f7163b = recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.z(obj, v2Var);
        this.f7164c = recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.z(Boolean.FALSE, v2Var);
    }
}
