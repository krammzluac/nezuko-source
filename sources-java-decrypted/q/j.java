package q;

import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f7208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7209b;

    public j(m mVar, int i9) {
        v4.d.m(mVar, "endState");
        y1.m(i9, "endReason");
        this.f7208a = mVar;
        this.f7209b = i9;
    }

    public final String toString() {
        return "AnimationResult(endReason=" + i.f(this.f7209b) + ", endState=" + this.f7208a + ')';
    }
}
