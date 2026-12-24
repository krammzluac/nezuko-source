package n5;

/* JADX INFO: loaded from: classes.dex */
public final class p extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6738i;

    @Override // n5.e
    public final void a() {
        if (this.f6736g == 0) {
            if (this.f6696b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.f6697c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
