package w0;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9485s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f9486t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f9487u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f9488v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f9489w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f1(int i9, int i10, int i11, Object obj, Object obj2) {
        super(2);
        this.f9485s = i11;
        this.f9488v = obj;
        this.f9489w = obj2;
        this.f9486t = i9;
        this.f9487u = i10;
    }

    @Override // i7.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f9485s) {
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
        int i10 = this.f9485s;
        int i11 = this.f9487u;
        int i12 = this.f9486t;
        Object obj = this.f9489w;
        Object obj2 = this.f9488v;
        switch (i10) {
            case 0:
                q4.a.h((a1) obj2, (Map) obj, mVar, c0.e0.H(i12 | 1), i11);
                break;
            default:
                androidx.compose.ui.layout.a.c((n0.o) obj2, (i7.e) obj, mVar, c0.e0.H(i12 | 1), i11);
                break;
        }
    }
}
