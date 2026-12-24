package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import java.util.WeakHashMap;
import n5.d;
import n5.g;
import n5.k;
import n5.l;
import n5.m;
import n5.o;
import n5.p;
import r2.i0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class LinearProgressIndicator extends d {
    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Context context2 = getContext();
        p pVar = this.f6688s;
        l lVar = new l(pVar);
        i.d mVar = pVar.f6736g == 0 ? new m(pVar) : new o(context2, pVar);
        k kVar = new k(context2, pVar);
        kVar.D = lVar;
        lVar.f6711b = kVar;
        kVar.E = mVar;
        mVar.f5034a = kVar;
        setIndeterminateDrawable(kVar);
        setProgressDrawable(new g(getContext(), pVar, new l(pVar)));
    }

    @Override // n5.d
    public final void a(int i9, boolean z) {
        p pVar = this.f6688s;
        if (pVar != null && pVar.f6736g == 0 && isIndeterminate()) {
            return;
        }
        super.a(i9, z);
    }

    public int getIndeterminateAnimationType() {
        return this.f6688s.f6736g;
    }

    public int getIndicatorDirection() {
        return this.f6688s.f6737h;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        super.onLayout(z, i9, i10, i11, i12);
        p pVar = this.f6688s;
        boolean z8 = true;
        if (pVar.f6737h != 1) {
            WeakHashMap weakHashMap = y0.f7923a;
            if ((i0.d(this) != 1 || pVar.f6737h != 2) && (i0.d(this) != 0 || pVar.f6737h != 3)) {
                z8 = false;
            }
        }
        pVar.f6738i = z8;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        int paddingRight = i9 - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i10 - (getPaddingBottom() + getPaddingTop());
        k indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        g progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void setIndeterminateAnimationType(int i9) {
        k indeterminateDrawable;
        i.d oVar;
        p pVar = this.f6688s;
        if (pVar.f6736g == i9) {
            return;
        }
        if (b() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        pVar.f6736g = i9;
        pVar.a();
        if (i9 == 0) {
            indeterminateDrawable = getIndeterminateDrawable();
            oVar = new m(pVar);
        } else {
            indeterminateDrawable = getIndeterminateDrawable();
            oVar = new o(getContext(), pVar);
        }
        indeterminateDrawable.E = oVar;
        oVar.f5034a = indeterminateDrawable;
        invalidate();
    }

    @Override // n5.d
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        this.f6688s.a();
    }

    public void setIndicatorDirection(int i9) {
        p pVar = this.f6688s;
        pVar.f6737h = i9;
        boolean z = true;
        if (i9 != 1) {
            WeakHashMap weakHashMap = y0.f7923a;
            if ((i0.d(this) != 1 || pVar.f6737h != 2) && (i0.d(this) != 0 || i9 != 3)) {
                z = false;
            }
        }
        pVar.f6738i = z;
        invalidate();
    }

    @Override // n5.d
    public void setTrackCornerRadius(int i9) {
        super.setTrackCornerRadius(i9);
        this.f6688s.a();
        invalidate();
    }
}
