package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class n extends v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f1822a;

    public n(q qVar) {
        this.f1822a = qVar;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void b(RecyclerView recyclerView, int i9, int i10) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        q qVar = this.f1822a;
        int iComputeVerticalScrollRange = qVar.f1865s.computeVerticalScrollRange();
        int i11 = qVar.f1864r;
        int i12 = iComputeVerticalScrollRange - i11;
        int i13 = qVar.f1847a;
        qVar.f1866t = i12 > 0 && i11 >= i13;
        int iComputeHorizontalScrollRange = qVar.f1865s.computeHorizontalScrollRange();
        int i14 = qVar.f1863q;
        boolean z = iComputeHorizontalScrollRange - i14 > 0 && i14 >= i13;
        qVar.f1867u = z;
        boolean z8 = qVar.f1866t;
        if (!z8 && !z) {
            if (qVar.f1868v != 0) {
                qVar.g(0);
                return;
            }
            return;
        }
        if (z8) {
            float f9 = i11;
            qVar.f1858l = (int) ((((f9 / 2.0f) + iComputeVerticalScrollOffset) * f9) / iComputeVerticalScrollRange);
            qVar.f1857k = Math.min(i11, (i11 * i11) / iComputeVerticalScrollRange);
        }
        if (qVar.f1867u) {
            float f10 = iComputeHorizontalScrollOffset;
            float f11 = i14;
            qVar.f1861o = (int) ((((f11 / 2.0f) + f10) * f11) / iComputeHorizontalScrollRange);
            qVar.f1860n = Math.min(i14, (i14 * i14) / iComputeHorizontalScrollRange);
        }
        int i15 = qVar.f1868v;
        if (i15 == 0 || i15 == 1) {
            qVar.g(1);
        }
    }
}
