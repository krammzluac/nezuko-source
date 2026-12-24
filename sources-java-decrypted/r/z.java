package r;

import c0.s2;

/* JADX INFO: loaded from: classes.dex */
public final class z extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7771s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f7772t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7773u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(boolean z, s2 s2Var) {
        super(1);
        this.f7772t = z;
        this.f7773u = s2Var;
    }

    public final void a() {
        switch (this.f7771s) {
            case 1:
                v4.d.m(null, "$this$$receiver");
                throw null;
            case 2:
                v4.d.m(null, "$this$$receiver");
                throw null;
            case 3:
                v4.d.m(null, "$this$$receiver");
                throw null;
            default:
                v4.d.m(null, "$this$null");
                throw null;
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        switch (this.f7771s) {
            case 0:
                long j5 = ((r0.c) obj).f7787a;
                if (this.f7772t) {
                    ((i7.a) ((s2) this.f7773u).getValue()).invoke();
                }
                return y6.l.f10897a;
            case 1:
                a2.a.v(obj);
                a();
                throw null;
            case 2:
                a2.a.v(obj);
                a();
                throw null;
            default:
                a2.a.v(obj);
                a();
                throw null;
        }
    }
}
