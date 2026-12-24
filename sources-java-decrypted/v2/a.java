package v2;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9139i;

    public final float a(long j5) {
        long j9 = this.f9135e;
        if (j5 < j9) {
            return 0.0f;
        }
        long j10 = this.f9137g;
        if (j10 < 0 || j5 < j10) {
            return h.b((j5 - j9) / this.f9131a, 0.0f, 1.0f) * 0.5f;
        }
        float f9 = this.f9138h;
        return (h.b((j5 - j10) / this.f9139i, 0.0f, 1.0f) * f9) + (1.0f - f9);
    }
}
