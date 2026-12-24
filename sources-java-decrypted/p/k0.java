package p;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ l0 f6937s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ e1.i0 f6938t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f6939u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var, e1.i0 i0Var, long j5) {
        super(1);
        this.f6937s = l0Var;
        this.f6938t = i0Var;
        this.f6939u = j5;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        v4.d.m((e1.h0) obj, "$this$layout");
        l0 l0Var = this.f6937s;
        long j5 = ((w1.g) l0Var.f6941s.a(l0Var.f6944v, new j0(l0Var, this.f6939u)).getValue()).f9611a;
        int i9 = e1.k0.f4116b;
        e1.h0.f(this.f6938t, j5, 0.0f, e1.j0.f4112t);
        return y6.l.f10897a;
    }
}
