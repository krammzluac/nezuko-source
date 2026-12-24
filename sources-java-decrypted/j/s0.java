package j;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.SpinnerAdapter;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends k2 implements u0 {
    public CharSequence V;
    public ListAdapter W;
    public final Rect X;
    public int Y;
    public final /* synthetic */ v0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(v0 v0Var, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.Z = v0Var;
        this.X = new Rect();
        this.G = v0Var;
        this.Q = true;
        this.R.setFocusable(true);
        this.H = new d.h(this, 1, v0Var);
    }

    @Override // j.u0
    public final void d(int i9, int i10) {
        ViewTreeObserver viewTreeObserver;
        e0 e0Var = this.R;
        boolean zIsShowing = e0Var.isShowing();
        s();
        this.R.setInputMethodMode(2);
        k();
        x1 x1Var = this.f5382u;
        x1Var.setChoiceMode(1);
        n0.d(x1Var, i9);
        n0.c(x1Var, i10);
        v0 v0Var = this.Z;
        int selectedItemPosition = v0Var.getSelectedItemPosition();
        x1 x1Var2 = this.f5382u;
        if (e0Var.isShowing() && x1Var2 != null) {
            x1Var2.setListSelectionHidden(false);
            x1Var2.setSelection(selectedItemPosition);
            if (x1Var2.getChoiceMode() != 0) {
                x1Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = v0Var.getViewTreeObserver()) == null) {
            return;
        }
        i.e eVar = new i.e(3, this);
        viewTreeObserver.addOnGlobalLayoutListener(eVar);
        this.R.setOnDismissListener(new r0(this, eVar));
    }

    @Override // j.u0
    public final CharSequence h() {
        return this.V;
    }

    @Override // j.u0
    public final void j(CharSequence charSequence) {
        this.V = charSequence;
    }

    @Override // j.k2, j.u0
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.W = listAdapter;
    }

    @Override // j.u0
    public final void p(int i9) {
        this.Y = i9;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:23:0x0080  */
    public final void s() {
        int i9;
        int iMax;
        int i10;
        e0 e0Var = this.R;
        Drawable background = e0Var.getBackground();
        v0 v0Var = this.Z;
        if (background != null) {
            background.getPadding(v0Var.z);
            boolean zA = g4.a(v0Var);
            Rect rect = v0Var.z;
            i9 = zA ? rect.right : -rect.left;
        } else {
            Rect rect2 = v0Var.z;
            rect2.right = 0;
            rect2.left = 0;
            i9 = 0;
        }
        int paddingLeft = v0Var.getPaddingLeft();
        int paddingRight = v0Var.getPaddingRight();
        int width = v0Var.getWidth();
        int i11 = v0Var.f5534y;
        if (i11 != -2) {
            if (i11 == -1) {
                iMax = (width - paddingLeft) - paddingRight;
            } else {
                r(i11);
            }
            if (g4.a(v0Var)) {
                i10 = (((width - paddingRight) - this.f5384w) - this.Y) + i9;
            } else {
                i10 = paddingLeft + this.Y + i9;
            }
            this.f5385x = i10;
        }
        int iA = v0Var.a((SpinnerAdapter) this.W, e0Var.getBackground());
        int i12 = v0Var.getContext().getResources().getDisplayMetrics().widthPixels;
        Rect rect3 = v0Var.z;
        int i13 = (i12 - rect3.left) - rect3.right;
        if (iA > i13) {
            iA = i13;
        }
        iMax = Math.max(iA, (width - paddingLeft) - paddingRight);
        r(iMax);
        if (g4.a(v0Var)) {
            i10 = (((width - paddingRight) - this.f5384w) - this.Y) + i9;
        } else {
            i10 = paddingLeft + this.Y + i9;
        }
        this.f5385x = i10;
    }
}
