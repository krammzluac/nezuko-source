package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class k1 extends v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1796a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0 f1797b;

    public k1(e0 e0Var) {
        this.f1797b = e0Var;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void a(RecyclerView recyclerView, int i9) {
        if (i9 == 0 && this.f1796a) {
            this.f1796a = false;
            this.f1797b.f();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void b(RecyclerView recyclerView, int i9, int i10) {
        if (i9 == 0 && i10 == 0) {
            return;
        }
        this.f1796a = true;
    }
}
