package p;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ e1.i0 f6889s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f6890t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f6891u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(e1.i0 i0Var, long j5, long j9) {
        super(1);
        this.f6889s = i0Var;
        this.f6890t = j5;
        this.f6891u = j9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        e1.h0 h0Var = (e1.h0) obj;
        v4.d.m(h0Var, "$this$layout");
        int i9 = w1.g.f9610c;
        long j5 = this.f6890t;
        long j9 = this.f6891u;
        e1.h0.a(h0Var, this.f6889s, ((int) (j5 >> 32)) + ((int) (j9 >> 32)), ((int) (j5 & 4294967295L)) + ((int) (4294967295L & j9)));
        return y6.l.f10897a;
    }
}
