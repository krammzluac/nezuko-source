package q;

import c0.s2;
import c0.v2;

/* JADX INFO: loaded from: classes.dex */
public final class m implements s2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g1 f7242s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c0.m1 f7243t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public q f7244u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f7245v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f7246w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f7247x;

    public /* synthetic */ m(g1 g1Var, Comparable comparable, q qVar, int i9) {
        this(g1Var, comparable, (i9 & 4) != 0 ? null : qVar, (i9 & 8) != 0 ? Long.MIN_VALUE : 0L, (i9 & 16) != 0 ? Long.MIN_VALUE : 0L, false);
    }

    @Override // c0.s2
    public final Object getValue() {
        return this.f7243t.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.f7243t.getValue() + ", velocity=" + this.f7242s.f7188b.invoke(this.f7244u) + ", isRunning=" + this.f7247x + ", lastFrameTimeNanos=" + this.f7245v + ", finishedTimeNanos=" + this.f7246w + ')';
    }

    public m(g1 g1Var, Object obj, q qVar, long j5, long j9, boolean z) {
        v4.d.m(g1Var, "typeConverter");
        this.f7242s = g1Var;
        this.f7243t = c0.e0.z(obj, v2.f2645a);
        this.f7244u = qVar != null ? i8.d.n(qVar) : i8.d.O((q) g1Var.f7187a.invoke(obj));
        this.f7245v = j5;
        this.f7246w = j9;
        this.f7247x = z;
    }
}
