package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r0 f1707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1708b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1709c = new Rect();

    public c0(r0 r0Var) {
        this.f1707a = r0Var;
    }

    public static b0 a(r0 r0Var, int i9) {
        if (i9 == 0) {
            return new b0(r0Var, 0);
        }
        int i10 = 1;
        if (i9 == 1) {
            return new b0(r0Var, i10);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public final int h() {
        if (Integer.MIN_VALUE == this.f1708b) {
            return 0;
        }
        return g() - this.f1708b;
    }

    public abstract int i(View view);

    public abstract int j(View view);

    public abstract void k(int i9);
}
