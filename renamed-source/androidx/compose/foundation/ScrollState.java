// [reconstructed] Original obfuscated name: r.j2
// [reconstructed] Recovered name: androidx.compose.foundation.ScrollState (confidence: Tinggi)
// [reconstructed] Evidence: field saver `f7626i`, value int, animateScroll suspend `d(int,Function2,Continuation)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.foundation;

import c0.p2;
import androidx.compose.runtime.StructuralEqualityPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollState implements s.r1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.compose.runtime.saveable.Saver f7626i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.ParcelableSnapshotMutableState f7627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.ParcelableSnapshotMutableState f7628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.sync.MutexImpl f7629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.ParcelableSnapshotMutableState f7630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s.l f7632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c0.t0 f7633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c0.t0 f7634h;

    static {
        i2 i2Var = i2.f7611s;
        o oVar = o.f7679v;
        int i9 = k0.l.f5753a;
        f7626i = new androidx.compose.runtime.saveable.Saver(i2Var, oVar);
    }

    public ScrollState(int i9) {
        Integer numValueOf = Integer.valueOf(i9);
        v2 v2Var = v2.f2645a;
        this.f7627a = recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.z(numValueOf, v2Var);
        this.f7628b = recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.z(0, v2Var);
        this.f7629c = new kotlinx.coroutines.sync.MutexImpl();
        this.f7630d = recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.z(Integer.MAX_VALUE, v2Var);
        this.f7632f = new s.l(new p.d0(3, this));
        g2 g2Var = new g2(this, 3);
        recovered.g4.FirebaseInstallationsGMSBucket bVar = p2.f2583a;
        this.f7633g = new c0.t0(g2Var);
        this.f7634h = new c0.t0(new g2(this, 2));
    }

    @Override // s.r1
    public final boolean a() {
        return ((Boolean) this.f7633g.getValue()).booleanValue();
    }

    @Override // s.r1
    public final float b(float f9) {
        return this.f7632f.b(f9);
    }

    @Override // s.r1
    public final boolean c() {
        return ((Boolean) this.f7634h.getValue()).booleanValue();
    }

    @Override // s.r1
    public final Object d(int i9, kotlin.jvm.functions.Function2 eVar, kotlin.coroutines.Continuation eVar2) {
        Object objD = this.f7632f.d(i9, eVar, eVar2);
        return objD == kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s ? objD : kotlin.Unit.f10897a;
    }

    @Override // s.r1
    public final boolean e() {
        return this.f7632f.e();
    }

    public final int f() {
        return ((Number) this.f7627a.getValue()).intValue();
    }
}
