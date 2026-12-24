// [reconstructed] Original obfuscated name: t.m
// [reconstructed] Recovered name: kotlinx.coroutines.sync.MutexImpl (confidence: Sedang)
// [reconstructed] Evidence: field channel `c0.a(0,16,1)`, suspend `a(k, Continuation)` pola lock
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package kotlinx.coroutines.sync;

import v7.b0;
import v7.c0;

/* JADX INFO: loaded from: classes.dex */
public final class MutexImpl implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f8701a = c0.a(0, 16, 1);

    public final Object a(k kVar, kotlin.coroutines.Continuation eVar) {
        Object objE = this.f8701a.e(kVar, eVar);
        return objE == kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s ? objE : kotlin.Unit.f10897a;
    }
}
