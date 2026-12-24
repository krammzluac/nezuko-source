package w0;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends j7.i implements i7.e {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ float C;
    public final /* synthetic */ float D;
    public final /* synthetic */ float E;
    public final /* synthetic */ float F;
    public final /* synthetic */ int G;
    public final /* synthetic */ int H;
    public final /* synthetic */ int I;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ List f9588s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f9589t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ String f9590u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ s0.n f9591v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ float f9592w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ s0.n f9593x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ float f9594y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(List list, int i9, String str, s0.n nVar, float f9, s0.n nVar2, float f10, float f11, int i10, int i11, float f12, float f13, float f14, float f15, int i12, int i13, int i14) {
        super(2);
        this.f9588s = list;
        this.f9589t = i9;
        this.f9590u = str;
        this.f9591v = nVar;
        this.f9592w = f9;
        this.f9593x = nVar2;
        this.f9594y = f10;
        this.z = f11;
        this.A = i10;
        this.B = i11;
        this.C = f12;
        this.D = f13;
        this.E = f14;
        this.F = f15;
        this.G = i12;
        this.H = i13;
        this.I = i14;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        s7.z.g(this.f9588s, this.f9589t, this.f9590u, this.f9591v, this.f9592w, this.f9593x, this.f9594y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, (c0.m) obj, c0.e0.H(this.G | 1), c0.e0.H(this.H), this.I);
        return y6.l.f10897a;
    }
}
