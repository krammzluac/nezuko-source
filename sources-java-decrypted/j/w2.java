package j;

/* JADX INFO: loaded from: classes.dex */
public final class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5558h;

    public final void a(int i9, int i10) {
        this.f5553c = i9;
        this.f5554d = i10;
        this.f5558h = true;
        if (this.f5557g) {
            if (i10 != Integer.MIN_VALUE) {
                this.f5551a = i10;
            }
            if (i9 != Integer.MIN_VALUE) {
                this.f5552b = i9;
                return;
            }
            return;
        }
        if (i9 != Integer.MIN_VALUE) {
            this.f5551a = i9;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f5552b = i10;
        }
    }
}
