package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1702d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(r0 r0Var, int i9) {
        super(r0Var);
        this.f1702d = i9;
    }

    @Override // androidx.recyclerview.widget.c0
    public final int b(View view) {
        int i9 = this.f1702d;
        r0 r0Var = this.f1707a;
        switch (i9) {
            case 0:
                s0 s0Var = (s0) view.getLayoutParams();
                r0Var.getClass();
                return view.getRight() + ((s0) view.getLayoutParams()).f1906b.right + ((ViewGroup.MarginLayoutParams) s0Var).rightMargin;
            default:
                s0 s0Var2 = (s0) view.getLayoutParams();
                r0Var.getClass();
                return view.getBottom() + ((s0) view.getLayoutParams()).f1906b.bottom + ((ViewGroup.MarginLayoutParams) s0Var2).bottomMargin;
        }
    }

    @Override // androidx.recyclerview.widget.c0
    public final int c(View view) {
        int i9 = this.f1702d;
        r0 r0Var = this.f1707a;
        switch (i9) {
            case 0:
                s0 s0Var = (s0) view.getLayoutParams();
                r0Var.getClass();
                Rect rect = ((s0) view.getLayoutParams()).f1906b;
                return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) s0Var).leftMargin + ((ViewGroup.MarginLayoutParams) s0Var).rightMargin;
            default:
                s0 s0Var2 = (s0) view.getLayoutParams();
                r0Var.getClass();
                Rect rect2 = ((s0) view.getLayoutParams()).f1906b;
                return view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) s0Var2).topMargin + ((ViewGroup.MarginLayoutParams) s0Var2).bottomMargin;
        }
    }

    @Override // androidx.recyclerview.widget.c0
    public final int d(View view) {
        int i9 = this.f1702d;
        r0 r0Var = this.f1707a;
        switch (i9) {
            case 0:
                s0 s0Var = (s0) view.getLayoutParams();
                r0Var.getClass();
                return (view.getLeft() - ((s0) view.getLayoutParams()).f1906b.left) - ((ViewGroup.MarginLayoutParams) s0Var).leftMargin;
            default:
                s0 s0Var2 = (s0) view.getLayoutParams();
                r0Var.getClass();
                return (view.getTop() - ((s0) view.getLayoutParams()).f1906b.top) - ((ViewGroup.MarginLayoutParams) s0Var2).topMargin;
        }
    }

    @Override // androidx.recyclerview.widget.c0
    public final int e() {
        int i9 = this.f1702d;
        r0 r0Var = this.f1707a;
        switch (i9) {
            case 0:
                return r0Var.f1898n - r0Var.D();
            default:
                return r0Var.f1899o - r0Var.B();
        }
    }

    @Override // androidx.recyclerview.widget.c0
    public final int f() {
        int i9 = this.f1702d;
        r0 r0Var = this.f1707a;
        switch (i9) {
            case 0:
                return r0Var.C();
            default:
                return r0Var.E();
        }
    }

    @Override // androidx.recyclerview.widget.c0
    public final int g() {
        int i9 = this.f1702d;
        r0 r0Var = this.f1707a;
        switch (i9) {
            case 0:
                return (r0Var.f1898n - r0Var.C()) - r0Var.D();
            default:
                return (r0Var.f1899o - r0Var.E()) - r0Var.B();
        }
    }

    @Override // androidx.recyclerview.widget.c0
    public final int i(View view) {
        int i9 = this.f1702d;
        Rect rect = this.f1709c;
        r0 r0Var = this.f1707a;
        switch (i9) {
            case 0:
                r0Var.I(view, rect);
                return rect.right;
            default:
                r0Var.I(view, rect);
                return rect.bottom;
        }
    }

    @Override // androidx.recyclerview.widget.c0
    public final int j(View view) {
        int i9 = this.f1702d;
        Rect rect = this.f1709c;
        r0 r0Var = this.f1707a;
        switch (i9) {
            case 0:
                r0Var.I(view, rect);
                return rect.left;
            default:
                r0Var.I(view, rect);
                return rect.top;
        }
    }

    @Override // androidx.recyclerview.widget.c0
    public final void k(int i9) {
        int i10 = this.f1702d;
        r0 r0Var = this.f1707a;
        switch (i10) {
            case 0:
                r0Var.M(i9);
                break;
            default:
                r0Var.N(i9);
                break;
        }
    }

    public final int l(View view) {
        int i9 = this.f1702d;
        r0 r0Var = this.f1707a;
        switch (i9) {
            case 0:
                s0 s0Var = (s0) view.getLayoutParams();
                r0Var.getClass();
                Rect rect = ((s0) view.getLayoutParams()).f1906b;
                return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) s0Var).topMargin + ((ViewGroup.MarginLayoutParams) s0Var).bottomMargin;
            default:
                s0 s0Var2 = (s0) view.getLayoutParams();
                r0Var.getClass();
                Rect rect2 = ((s0) view.getLayoutParams()).f1906b;
                return view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) s0Var2).leftMargin + ((ViewGroup.MarginLayoutParams) s0Var2).rightMargin;
        }
    }
}
