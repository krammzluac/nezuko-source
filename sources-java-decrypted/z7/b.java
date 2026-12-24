package z7;

import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f11106s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ d f11107t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c f11108u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(d dVar, c cVar, int i9) {
        super(1);
        this.f11106s = i9;
        this.f11107t = dVar;
        this.f11108u = cVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        l lVar = l.f10897a;
        c cVar = this.f11108u;
        d dVar = this.f11107t;
        int i9 = this.f11106s;
        switch (i9) {
            case 0:
                switch (i9) {
                    case 0:
                        dVar.e(cVar.f11110t);
                        break;
                    default:
                        d.f11112h.set(dVar, cVar.f11110t);
                        dVar.e(cVar.f11110t);
                        break;
                }
                break;
            default:
                switch (i9) {
                    case 0:
                        dVar.e(cVar.f11110t);
                        break;
                    default:
                        d.f11112h.set(dVar, cVar.f11110t);
                        dVar.e(cVar.f11110t);
                        break;
                }
                break;
        }
        return lVar;
    }
}
