package com.google.android.material.internal;

import a5.a;
import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import j.a0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public class CheckableImageButton extends a0 implements Checkable {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f3398y = {R.attr.state_checked};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3399v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3400w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3401x;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.nezukosamp.game.R.attr.imageButtonStyle);
        this.f3400w = true;
        this.f3401x = true;
        y0.p(this, new a(2, this));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f3399v;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        return this.f3399v ? View.mergeDrawableStates(super.onCreateDrawableState(i9 + 1), f3398y) : super.onCreateDrawableState(i9);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof m5.a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        m5.a aVar = (m5.a) parcelable;
        super.onRestoreInstanceState(aVar.f10743s);
        setChecked(aVar.f6469u);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        m5.a aVar = new m5.a(super.onSaveInstanceState());
        aVar.f6469u = this.f3399v;
        return aVar;
    }

    public void setCheckable(boolean z) {
        if (this.f3400w != z) {
            this.f3400w = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.f3400w || this.f3399v == z) {
            return;
        }
        this.f3399v = z;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z) {
        this.f3401x = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.f3401x) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f3399v);
    }
}
