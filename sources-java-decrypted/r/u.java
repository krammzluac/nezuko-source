package r;

import androidx.compose.ui.platform.AndroidComposeView;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class u extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7726s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f7727t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7728u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f7729v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f7730w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(Object obj, Object obj2, Object obj3, int i9, int i10) {
        super(2);
        this.f7726s = i10;
        this.f7728u = obj;
        this.f7729v = obj2;
        this.f7730w = obj3;
        this.f7727t = i9;
    }

    @Override // i7.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f7726s) {
            case 0:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
            case 1:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
            case 2:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                break;
        }
        return lVar;
    }

    public final void invoke(c0.m mVar, int i9) {
        int i10 = this.f7726s;
        int i11 = this.f7727t;
        Object obj = this.f7730w;
        Object obj2 = this.f7729v;
        Object obj3 = this.f7728u;
        switch (i10) {
            case 0:
                s7.z.h((t.m) obj3, (c0.j1) obj2, (Map) obj, mVar, c0.e0.H(i11 | 1));
                break;
            case 1:
                v4.d.m(mVar, "nc");
                ((j0.b) obj3).b(obj2, obj, mVar, i11 | 1);
                break;
            case 2:
                if ((i9 & 11) == 2) {
                    c0.d0 d0Var = (c0.d0) mVar;
                    if (d0Var.x()) {
                        d0Var.P();
                    }
                }
                androidx.compose.ui.platform.f1.a((AndroidComposeView) obj3, (androidx.compose.ui.platform.v0) obj2, (i7.e) obj, mVar, ((i11 << 3) & 896) | 72);
                break;
            default:
                androidx.compose.ui.platform.f1.a((g1.j1) obj3, (androidx.compose.ui.platform.f2) obj2, (i7.e) obj, mVar, c0.e0.H(i11 | 1));
                break;
        }
    }
}
