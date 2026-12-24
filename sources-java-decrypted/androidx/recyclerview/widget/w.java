package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b0 f1933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1937e;

    public w() {
        d();
    }

    public final void a() {
        this.f1935c = this.f1936d ? this.f1933a.e() : this.f1933a.f();
    }

    public final void b(View view, int i9) {
        if (this.f1936d) {
            this.f1935c = this.f1933a.h() + this.f1933a.b(view);
        } else {
            this.f1935c = this.f1933a.d(view);
        }
        this.f1934b = i9;
    }

    public final void c(View view, int i9) {
        int iMin;
        int iH = this.f1933a.h();
        if (iH >= 0) {
            b(view, i9);
            return;
        }
        this.f1934b = i9;
        if (this.f1936d) {
            int iE = (this.f1933a.e() - iH) - this.f1933a.b(view);
            this.f1935c = this.f1933a.e() - iE;
            if (iE <= 0) {
                return;
            }
            int iC = this.f1935c - this.f1933a.c(view);
            int iF = this.f1933a.f();
            int iMin2 = iC - (Math.min(this.f1933a.d(view) - iF, 0) + iF);
            if (iMin2 >= 0) {
                return;
            }
            iMin = Math.min(iE, -iMin2) + this.f1935c;
        } else {
            int iD = this.f1933a.d(view);
            int iF2 = iD - this.f1933a.f();
            this.f1935c = iD;
            if (iF2 <= 0) {
                return;
            }
            int iE2 = (this.f1933a.e() - Math.min(0, (this.f1933a.e() - iH) - this.f1933a.b(view))) - (this.f1933a.c(view) + iD);
            if (iE2 >= 0) {
                return;
            } else {
                iMin = this.f1935c - Math.min(iF2, -iE2);
            }
        }
        this.f1935c = iMin;
    }

    public final void d() {
        this.f1934b = -1;
        this.f1935c = Integer.MIN_VALUE;
        this.f1936d = false;
        this.f1937e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f1934b + ", mCoordinate=" + this.f1935c + ", mLayoutFromEnd=" + this.f1936d + ", mValid=" + this.f1937e + '}';
    }
}
