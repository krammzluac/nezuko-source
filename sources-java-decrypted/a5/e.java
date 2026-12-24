package a5;

import android.view.View;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f327d;

    public e(View view) {
        this.f324a = view;
    }

    public final void a() {
        int i9 = this.f327d;
        View view = this.f324a;
        y0.k(view, i9 - (view.getTop() - this.f325b));
        y0.j(view, 0 - (view.getLeft() - this.f326c));
    }
}
