package p;

import q.c1;

/* JADX INFO: loaded from: classes.dex */
public final class n extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6950s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ n0.o f6951t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ q.z f6952u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.f f6953v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f6954w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f6955x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ Object f6956y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(Object obj, n0.o oVar, q.z zVar, Object obj2, i7.f fVar, int i9, int i10, int i11) {
        super(2);
        this.f6950s = i11;
        this.f6956y = obj;
        this.f6951t = oVar;
        this.f6952u = zVar;
        this.z = obj2;
        this.f6953v = fVar;
        this.f6954w = i9;
        this.f6955x = i10;
    }

    @Override // i7.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f6950s) {
            case 0:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
        }
        return lVar;
    }

    public final void invoke(c0.m mVar, int i9) {
        int i10 = this.f6950s;
        int i11 = this.f6954w;
        Object obj = this.z;
        switch (i10) {
            case 0:
                j7.h.b(this.f6956y, this.f6951t, this.f6952u, (String) obj, this.f6953v, mVar, i11 | 1, this.f6955x);
                break;
            default:
                j7.h.c((c1) this.f6956y, this.f6951t, this.f6952u, (i7.c) obj, this.f6953v, mVar, i11 | 1, this.f6955x);
                break;
        }
    }
}
