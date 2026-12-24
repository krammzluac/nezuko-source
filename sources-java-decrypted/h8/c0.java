package h8;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0[] f4899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4901c;

    public c0() {
        this.f4899a = new c0[256];
        this.f4900b = 0;
        this.f4901c = 0;
    }

    public c0(int i9, int i10) {
        this.f4899a = null;
        this.f4900b = i9;
        int i11 = i10 & 7;
        this.f4901c = i11 == 0 ? 8 : i11;
    }
}
