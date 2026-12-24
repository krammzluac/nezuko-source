// [reconstructed] Original obfuscated name: c0.n2
// [reconstructed] Recovered name: androidx.compose.runtime.SnapshotMutableStateImpl (confidence: Tinggi)
// [reconstructed] Evidence: toString `"MutableState(value=...)"`, field policy; `((n2)state).a(value)` = setValue
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public abstract class SnapshotMutableStateImpl implements l0.e0, j1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final o2 f2566s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public m2 f2567t;

    public SnapshotMutableStateImpl(Object obj, o2 o2Var) {
        recovered.v4.DiDalamnyaXLong.m(o2Var, "policy");
        this.f2566s = o2Var;
        this.f2567t = new m2(obj);
    }

    public final void a(Object obj) {
        l0.i iVarI;
        m2 m2Var = (m2) l0.o.h(this.f2567t);
        if (this.f2566s.a(m2Var.f2559c, obj)) {
            return;
        }
        m2 m2Var2 = this.f2567t;
        synchronized (l0.o.f6211b) {
            iVarI = l0.o.i();
            ((m2) l0.o.n(m2Var2, this, iVarI, m2Var)).f2559c = obj;
        }
        l0.o.m(iVarI, this);
    }

    @Override // l0.e0
    public final l0.f0 b() {
        return this.f2567t;
    }

    @Override // l0.e0
    public final void d(l0.f0 f0Var) {
        this.f2567t = (m2) f0Var;
    }

    @Override // l0.e0
    public final l0.f0 f(l0.f0 f0Var, l0.f0 f0Var2, l0.f0 f0Var3) {
        Object obj = ((m2) f0Var2).f2559c;
        Object obj2 = ((m2) f0Var3).f2559c;
        o2 o2Var = this.f2566s;
        if (o2Var.a(obj, obj2)) {
            return f0Var2;
        }
        o2Var.b();
        return null;
    }

    @Override // androidx.compose.runtime.State
    public final Object getValue() {
        return ((m2) l0.o.r(this.f2567t, this)).f2559c;
    }

    public final String toString() {
        return "MutableState(value=" + ((m2) l0.o.h(this.f2567t)).f2559c + ")@" + hashCode();
    }
}
