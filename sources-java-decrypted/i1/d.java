package i1;

import r.g2;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7.a f5150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i7.a f5151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5152c;

    public d(g2 g2Var, g2 g2Var2, boolean z) {
        this.f5150a = g2Var;
        this.f5151b = g2Var2;
        this.f5152c = z;
    }

    public final String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.f5150a.invoke()).floatValue() + ", maxValue=" + ((Number) this.f5151b.invoke()).floatValue() + ", reverseScrolling=" + this.f5152c + ')';
    }
}
