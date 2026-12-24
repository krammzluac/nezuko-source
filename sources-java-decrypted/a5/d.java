package a5;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends f2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f323b;

    public d() {
        this.f323b = 0;
    }

    @Override // f2.a
    public boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        r(coordinatorLayout, view, i9);
        if (this.f322a == null) {
            this.f322a = new e(view);
        }
        e eVar = this.f322a;
        View view2 = eVar.f324a;
        eVar.f325b = view2.getTop();
        eVar.f326c = view2.getLeft();
        this.f322a.a();
        int i10 = this.f323b;
        if (i10 == 0) {
            return true;
        }
        e eVar2 = this.f322a;
        if (eVar2.f327d != i10) {
            eVar2.f327d = i10;
            eVar2.a();
        }
        this.f323b = 0;
        return true;
    }

    public void r(CoordinatorLayout coordinatorLayout, View view, int i9) {
        coordinatorLayout.q(view, i9);
    }

    public d(int i9) {
        super(0);
        this.f323b = 0;
    }
}
