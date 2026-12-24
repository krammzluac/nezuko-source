package w0;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends j7.i implements i7.e {
    public final /* synthetic */ List A;
    public final /* synthetic */ i7.e B;
    public final /* synthetic */ int C;
    public final /* synthetic */ int D;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f9528s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ float f9529t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ float f9530u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ float f9531v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ float f9532w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ float f9533x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ float f9534y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(String str, float f9, float f10, float f11, float f12, float f13, float f14, float f15, List list, i7.e eVar, int i9, int i10) {
        super(2);
        this.f9528s = str;
        this.f9529t = f9;
        this.f9530u = f10;
        this.f9531v = f11;
        this.f9532w = f12;
        this.f9533x = f13;
        this.f9534y = f14;
        this.z = f15;
        this.A = list;
        this.B = eVar;
        this.C = i9;
        this.D = i10;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        s7.z.e(this.f9528s, this.f9529t, this.f9530u, this.f9531v, this.f9532w, this.f9533x, this.f9534y, this.z, this.A, this.B, (c0.m) obj, c0.e0.H(this.C | 1), this.D);
        return y6.l.f10897a;
    }
}
