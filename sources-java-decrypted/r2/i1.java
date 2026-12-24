package r2;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f7857a;

    public i1(View view) {
        this.f7857a = new WeakReference(view);
    }

    public final void a(float f9) {
        View view = (View) this.f7857a.get();
        if (view != null) {
            view.animate().alpha(f9);
        }
    }

    public final void b() {
        View view = (View) this.f7857a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j5) {
        View view = (View) this.f7857a.get();
        if (view != null) {
            view.animate().setDuration(j5);
        }
    }

    public final void d(j1 j1Var) {
        View view = (View) this.f7857a.get();
        if (view != null) {
            if (j1Var != null) {
                view.animate().setListener(new g1(this, j1Var, view, 0));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f9) {
        View view = (View) this.f7857a.get();
        if (view != null) {
            view.animate().translationY(f9);
        }
    }
}
