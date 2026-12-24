package u;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class u extends j7.i implements i7.h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8928s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f8929t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(int i9, Object obj) {
        super(5);
        this.f8928s = i9;
        this.f8929t = obj;
    }

    public final void a(int i9, w1.b bVar, w1.i iVar, int[] iArr, int[] iArr2) {
        int i10 = this.f8928s;
        Object obj = this.f8929t;
        switch (i10) {
            case 0:
                v4.d.m(iArr, "size");
                v4.d.m(iVar, "<anonymous parameter 2>");
                v4.d.m(bVar, "density");
                v4.d.m(iArr2, "outPosition");
                ((f) obj).b(bVar, i9, iArr, iArr2);
                break;
            default:
                v4.d.m(iArr, "size");
                v4.d.m(iVar, "layoutDirection");
                v4.d.m(bVar, "density");
                v4.d.m(iArr2, "outPosition");
                ((d) obj).c(i9, bVar, iVar, iArr, iArr2);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i7.h
    public final /* bridge */ /* synthetic */ Object i(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f8928s) {
            case 0:
                w1.b bVar = (w1.b) obj4;
                a(((Number) obj).intValue(), bVar, (w1.i) obj3, (int[]) obj2, (int[]) serializable);
                break;
            default:
                w1.b bVar2 = (w1.b) obj4;
                a(((Number) obj).intValue(), bVar2, (w1.i) obj3, (int[]) obj2, (int[]) serializable);
                break;
        }
        return lVar;
    }
}
