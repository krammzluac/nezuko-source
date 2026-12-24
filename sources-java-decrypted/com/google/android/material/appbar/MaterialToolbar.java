package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import c0.v;
import com.nezukosamp.game.R;
import i.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import l2.b;
import m5.k;
import r2.h0;
import r2.n0;
import r2.y0;
import s4.h;
import s5.g;
import w4.c6;
import w5.a;

/* JADX INFO: loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final ImageView.ScaleType[] f3255r0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public Integer f3256m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f3257n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f3258o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public ImageView.ScaleType f3259p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Boolean f3260q0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar), attributeSet, 0);
        Context context2 = getContext();
        TypedArray typedArrayE = k.e(context2, attributeSet, y4.a.f10842x, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar, new int[0]);
        if (typedArrayE.hasValue(2)) {
            setNavigationIconTint(typedArrayE.getColor(2, -1));
        }
        this.f3257n0 = typedArrayE.getBoolean(4, false);
        this.f3258o0 = typedArrayE.getBoolean(3, false);
        int i9 = typedArrayE.getInt(1, -1);
        if (i9 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f3255r0;
            if (i9 < scaleTypeArr.length) {
                this.f3259p0 = scaleTypeArr[i9];
            }
        }
        if (typedArrayE.hasValue(0)) {
            this.f3260q0 = Boolean.valueOf(typedArrayE.getBoolean(0, false));
        }
        typedArrayE.recycle();
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            g gVar = new g();
            gVar.m(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            gVar.j(context2);
            WeakHashMap weakHashMap = y0.f7923a;
            gVar.l(n0.i(this));
            h0.q(this, gVar);
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f3259p0;
    }

    public Integer getNavigationIconTint() {
        return this.f3256m0;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void n(int i9) {
        Menu menu = getMenu();
        boolean z = menu instanceof o;
        if (z) {
            ((o) menu).w();
        }
        super.n(i9);
        if (z) {
            ((o) menu).v();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof g) {
            c6.v(this, (g) background);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z, i9, i10, i11, i12);
        ImageView imageView2 = null;
        if (this.f3257n0 || this.f3258o0) {
            ArrayList arrayListD = k.d(this, getTitle());
            boolean zIsEmpty = arrayListD.isEmpty();
            v vVar = k.f6527c;
            TextView textView = zIsEmpty ? null : (TextView) Collections.min(arrayListD, vVar);
            ArrayList arrayListD2 = k.d(this, getSubtitle());
            TextView textView2 = arrayListD2.isEmpty() ? null : (TextView) Collections.max(arrayListD2, vVar);
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i13 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i14 = 0; i14 < getChildCount(); i14++) {
                    View childAt = getChildAt(i14);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i13 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i13 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.f3257n0 && textView != null) {
                    x(textView, pair);
                }
                if (this.f3258o0 && textView2 != null) {
                    x(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            for (int i15 = 0; i15 < getChildCount(); i15++) {
                View childAt2 = getChildAt(i15);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.f3260q0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f3259p0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f9) {
        super.setElevation(f9);
        Drawable background = getBackground();
        if (background instanceof g) {
            ((g) background).l(f9);
        }
    }

    public void setLogoAdjustViewBounds(boolean z) {
        Boolean bool = this.f3260q0;
        if (bool == null || bool.booleanValue() != z) {
            this.f3260q0 = Boolean.valueOf(z);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f3259p0 != scaleType) {
            this.f3259p0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f3256m0 != null) {
            drawable = h.s0(drawable.mutate());
            b.g(drawable, this.f3256m0.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i9) {
        this.f3256m0 = Integer.valueOf(i9);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if (this.f3258o0 != z) {
            this.f3258o0 = z;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if (this.f3257n0 != z) {
            this.f3257n0 = z;
            requestLayout();
        }
    }

    public final void x(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i9 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i10 = measuredWidth2 + i9;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i9, 0), Math.max(i10 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i9 += iMax;
            i10 -= iMax;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i10 - i9, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i9, textView.getTop(), i10, textView.getBottom());
    }
}
