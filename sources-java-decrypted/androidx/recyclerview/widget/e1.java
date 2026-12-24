package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1738j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1739k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1740l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1741m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1742n;

    public final void a(int i9) {
        if ((this.f1732d & i9) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i9) + " but it is " + Integer.toBinaryString(this.f1732d));
    }

    public final int b() {
        return this.f1735g ? this.f1730b - this.f1731c : this.f1733e;
    }

    public final String toString() {
        return "State{mTargetPosition=" + this.f1729a + ", mData=null, mItemCount=" + this.f1733e + ", mIsMeasuring=" + this.f1737i + ", mPreviousLayoutItemCount=" + this.f1730b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f1731c + ", mStructureChanged=" + this.f1734f + ", mInPreLayout=" + this.f1735g + ", mRunSimpleAnimations=" + this.f1738j + ", mRunPredictiveAnimations=" + this.f1739k + '}';
    }
}
