package s7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends b1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f8631w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Object f8632x;

    public j0(int i9, Object obj) {
        this.f8631w = i9;
        this.f8632x = obj;
    }

    @Override // i7.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f8631w) {
            case 0:
                l((Throwable) obj);
                break;
            case 1:
                l((Throwable) obj);
                break;
            case 2:
                l((Throwable) obj);
                break;
            default:
                l((Throwable) obj);
                break;
        }
        return lVar;
    }

    @Override // s7.b1
    public final void l(Throwable th) {
        int i9 = this.f8631w;
        Object obj = this.f8632x;
        switch (i9) {
            case 0:
                ((i0) obj).a();
                break;
            case 1:
                ((i7.c) obj).invoke(th);
                break;
            case 2:
                Object objM = k().M();
                ((h) obj).resumeWith(objM instanceof p ? c6.i(((p) objM).f8648a) : z.M(objM));
                break;
            default:
                ((c7.e) obj).resumeWith(y6.l.f10897a);
                break;
        }
    }
}
