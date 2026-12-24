package j;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class z2 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5592s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ SearchView f5593t;

    public /* synthetic */ z2(SearchView searchView, int i9) {
        this.f5592s = i9;
        this.f5593t = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f5592s;
        SearchView searchView = this.f5593t;
        switch (i9) {
            case 0:
                searchView.u();
                break;
            default:
                w2.a aVar = searchView.f664j0;
                if (aVar instanceof m3) {
                    aVar.b(null);
                }
                break;
        }
    }
}
