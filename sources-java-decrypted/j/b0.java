package j;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.appbar.AppBarLayout$BaseBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements s2.w {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5285s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final View f5286t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f5287u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f5288v;

    public b0(ImageView imageView) {
        this.f5286t = imageView;
    }

    public final void a() {
        ImageView imageView = (ImageView) this.f5286t;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            t1.a(drawable);
        }
        if (drawable != null) {
            int i9 = Build.VERSION.SDK_INT;
            if (i9 <= 21 && i9 == 21) {
                if (((t3) this.f5288v) == null) {
                    this.f5288v = new t3();
                }
                t3 t3Var = (t3) this.f5288v;
                t3Var.f5505c = null;
                t3Var.f5504b = false;
                t3Var.f5506d = null;
                t3Var.f5503a = false;
                ColorStateList colorStateListA = v2.g.a(imageView);
                if (colorStateListA != null) {
                    t3Var.f5504b = true;
                    t3Var.f5505c = colorStateListA;
                }
                PorterDuff.Mode modeB = v2.g.b(imageView);
                if (modeB != null) {
                    t3Var.f5503a = true;
                    t3Var.f5506d = modeB;
                }
                if (t3Var.f5504b || t3Var.f5503a) {
                    x.e(drawable, t3Var, imageView.getDrawableState());
                    return;
                }
            }
            t3 t3Var2 = (t3) this.f5287u;
            if (t3Var2 != null) {
                x.e(drawable, t3Var2, imageView.getDrawableState());
            }
        }
    }

    @Override // s2.w
    public final boolean b(View view) {
        AppBarLayout$BaseBehavior appBarLayout$BaseBehavior = (AppBarLayout$BaseBehavior) this.f5288v;
        int i9 = this.f5285s;
        appBarLayout$BaseBehavior.getClass();
        throw null;
    }

    public final void c(AttributeSet attributeSet, int i9) {
        Drawable drawable;
        Drawable drawable2;
        int iS;
        View view = this.f5286t;
        ImageView imageView = (ImageView) view;
        Context context = imageView.getContext();
        int[] iArr = c.a.f2358f;
        d.e eVarY = d.e.y(context, attributeSet, iArr, i9);
        r2.y0.o(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) eVarY.f3640u, i9);
        try {
            Drawable drawable3 = ((ImageView) view).getDrawable();
            if (drawable3 == null && (iS = eVarY.s(1, -1)) != -1 && (drawable3 = j7.h.n(((ImageView) view).getContext(), iS)) != null) {
                ((ImageView) view).setImageDrawable(drawable3);
            }
            if (drawable3 != null) {
                t1.a(drawable3);
            }
            if (eVarY.v(2)) {
                ImageView imageView2 = (ImageView) view;
                ColorStateList colorStateListJ = eVarY.j(2);
                int i10 = Build.VERSION.SDK_INT;
                v2.g.c(imageView2, colorStateListJ);
                if (i10 == 21 && (drawable2 = imageView2.getDrawable()) != null && v2.g.a(imageView2) != null) {
                    if (drawable2.isStateful()) {
                        drawable2.setState(imageView2.getDrawableState());
                    }
                    imageView2.setImageDrawable(drawable2);
                }
            }
            if (eVarY.v(3)) {
                ImageView imageView3 = (ImageView) view;
                PorterDuff.Mode modeC = t1.c(eVarY.q(3, -1), null);
                int i11 = Build.VERSION.SDK_INT;
                v2.g.d(imageView3, modeC);
                if (i11 == 21 && (drawable = imageView3.getDrawable()) != null && v2.g.a(imageView3) != null) {
                    if (drawable.isStateful()) {
                        drawable.setState(imageView3.getDrawableState());
                    }
                    imageView3.setImageDrawable(drawable);
                }
            }
        } finally {
            eVarY.z();
        }
    }

    public final void d(int i9) {
        Drawable drawableN;
        ImageView imageView = (ImageView) this.f5286t;
        if (i9 != 0) {
            drawableN = j7.h.n(imageView.getContext(), i9);
            if (drawableN != null) {
                t1.a(drawableN);
            }
        } else {
            drawableN = null;
        }
        imageView.setImageDrawable(drawableN);
        a();
    }
}
