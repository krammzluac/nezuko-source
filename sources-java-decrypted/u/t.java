package u;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class t extends j7.i implements i7.h {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final t f8925t = new t(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final t f8926u = new t(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8927s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(int i9) {
        super(5);
        this.f8927s = i9;
    }

    public final void a(int i9, w1.b bVar, w1.i iVar, int[] iArr, int[] iArr2) {
        switch (this.f8927s) {
            case 0:
                v4.d.m(iArr, "size");
                v4.d.m(iVar, "<anonymous parameter 2>");
                v4.d.m(bVar, "density");
                v4.d.m(iArr2, "outPosition");
                h.f8866b.b(bVar, i9, iArr, iArr2);
                break;
            default:
                v4.d.m(iArr, "size");
                v4.d.m(iVar, "layoutDirection");
                v4.d.m(bVar, "density");
                v4.d.m(iArr2, "outPosition");
                h.f8865a.c(i9, bVar, iVar, iArr, iArr2);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i7.h
    public final /* bridge */ /* synthetic */ Object i(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f8927s) {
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
