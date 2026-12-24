package h;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import r2.i1;
import r2.j1;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f4779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j1 f4780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4781e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4778b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f4782f = new m(this);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4777a = new ArrayList();

    public final void a() {
        if (this.f4781e) {
            Iterator it = this.f4777a.iterator();
            while (it.hasNext()) {
                ((i1) it.next()).b();
            }
            this.f4781e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f4781e) {
            return;
        }
        for (i1 i1Var : this.f4777a) {
            long j5 = this.f4778b;
            if (j5 >= 0) {
                i1Var.c(j5);
            }
            Interpolator interpolator = this.f4779c;
            if (interpolator != null && (view = (View) i1Var.f7857a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f4780d != null) {
                i1Var.d(this.f4782f);
            }
            View view2 = (View) i1Var.f7857a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f4781e = true;
    }
}
