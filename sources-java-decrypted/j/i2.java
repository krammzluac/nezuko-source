package j;

import android.os.Handler;
import android.widget.AbsListView;

/* JADX INFO: loaded from: classes.dex */
public final class i2 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2 f5372a;

    public i2(k2 k2Var) {
        this.f5372a = k2Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i9, int i10, int i11) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i9) {
        if (i9 == 1) {
            k2 k2Var = this.f5372a;
            if (k2Var.R.getInputMethodMode() == 2 || k2Var.R.getContentView() == null) {
                return;
            }
            Handler handler = k2Var.N;
            d2 d2Var = k2Var.J;
            handler.removeCallbacks(d2Var);
            d2Var.run();
        }
    }
}
