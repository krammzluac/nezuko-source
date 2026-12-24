package com.google.android.material.snackbar;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.nezukosamp.game.R;
import i8.d;
import java.util.WeakHashMap;
import r2.i0;
import r2.y0;
import z4.a;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextView f3438s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Button f3439t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3440u;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d.W(context, R.attr.motionEasingEmphasizedInterpolator, a.f11080b);
    }

    public final boolean a(int i9, int i10, int i11) {
        boolean z;
        if (i9 != getOrientation()) {
            setOrientation(i9);
            z = true;
        } else {
            z = false;
        }
        if (this.f3438s.getPaddingTop() == i10 && this.f3438s.getPaddingBottom() == i11) {
            return z;
        }
        TextView textView = this.f3438s;
        WeakHashMap weakHashMap = y0.f7923a;
        if (i0.g(textView)) {
            i0.k(textView, i0.f(textView), i10, i0.e(textView), i11);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i10, textView.getPaddingRight(), i11);
        return true;
    }

    public Button getActionView() {
        return this.f3439t;
    }

    public TextView getMessageView() {
        return this.f3438s;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f3438s = (TextView) findViewById(R.id.snackbar_text);
        this.f3439t = (Button) findViewById(R.id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        Layout layout = this.f3438s.getLayout();
        boolean z = layout != null && layout.getLineCount() > 1;
        if (!z || this.f3440u <= 0 || this.f3439t.getMeasuredWidth() <= this.f3440u) {
            if (!z) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i9, i10);
    }

    public void setMaxInlineActionWidth(int i9) {
        this.f3440u = i9;
    }
}
