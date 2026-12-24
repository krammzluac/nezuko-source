package e1;

/* JADX INFO: loaded from: classes.dex */
public final class n extends n0.n implements g1.a0 {
    public i7.f C;

    @Override // g1.a0
    public final w b(y yVar, u uVar, long j5) {
        v4.d.m(yVar, "$this$measure");
        return (w) this.C.invoke(yVar, uVar, new w1.a(j5));
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.C + ')';
    }
}
