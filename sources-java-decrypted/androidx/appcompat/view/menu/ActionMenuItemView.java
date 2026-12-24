package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import c.a;
import i.b;
import i.c;
import i.d0;
import i.o;
import i.q;
import j.f1;
import j.n;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends f1 implements d0, View.OnClickListener, n {
    public Drawable A;
    public i.n B;
    public b C;
    public c D;
    public boolean E;
    public boolean F;
    public final int G;
    public int H;
    public final int I;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public q f610y;
    public CharSequence z;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.E = d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f2355c, 0, 0);
        this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.I = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.H = -1;
        setSaveEnabled(false);
    }

    @Override // j.n
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // j.n
    public final boolean b() {
        return (TextUtils.isEmpty(getText()) ^ true) && this.f610y.getIcon() == null;
    }

    public final boolean d() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i9 = configuration.screenWidthDp;
        return i9 >= 480 || (i9 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // i.d0
    public final void e(q qVar) {
        this.f610y = qVar;
        setIcon(qVar.getIcon());
        setTitle(qVar.getTitleCondensed());
        setId(qVar.f5104a);
        setVisibility(qVar.isVisible() ? 0 : 8);
        setEnabled(qVar.isEnabled());
        if (qVar.hasSubMenu() && this.C == null) {
            this.C = new b(this);
        }
    }

    public final void f() {
        boolean z = true;
        boolean z8 = !TextUtils.isEmpty(this.z);
        if (this.A != null && ((this.f610y.f5128y & 4) != 4 || (!this.E && !this.F))) {
            z = false;
        }
        boolean z9 = z8 & z;
        setText(z9 ? this.z : null);
        CharSequence charSequence = this.f610y.f5120q;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = z9 ? null : this.f610y.f5108e;
        }
        setContentDescription(charSequence);
        CharSequence charSequence2 = this.f610y.f5121r;
        if (TextUtils.isEmpty(charSequence2)) {
            q4.a.A0(this, z9 ? null : this.f610y.f5108e);
        } else {
            q4.a.A0(this, charSequence2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // i.d0
    public q getItemData() {
        return this.f610y;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        i.n nVar = this.B;
        if (nVar != null) {
            nVar.a(this.f610y);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.E = d();
        f();
    }

    @Override // j.f1, android.widget.TextView, android.view.View
    public final void onMeasure(int i9, int i10) {
        int i11;
        boolean z = !TextUtils.isEmpty(getText());
        if (z && (i11 = this.H) >= 0) {
            super.setPadding(i11, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i9, i10);
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int measuredWidth = getMeasuredWidth();
        int i12 = this.G;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i12) : i12;
        if (mode != 1073741824 && i12 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i10);
        }
        if (z || this.A == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.A.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b bVar;
        if (this.f610y.hasSubMenu() && (bVar = this.C) != null && bVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.F != z) {
            this.F = z;
            q qVar = this.f610y;
            if (qVar != null) {
                o oVar = qVar.f5117n;
                oVar.f5087k = true;
                oVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.A = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i9 = this.I;
            if (intrinsicWidth > i9) {
                intrinsicHeight = (int) (intrinsicHeight * (i9 / intrinsicWidth));
                intrinsicWidth = i9;
            }
            if (intrinsicHeight > i9) {
                intrinsicWidth = (int) (intrinsicWidth * (i9 / intrinsicHeight));
            } else {
                i9 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i9);
        }
        setCompoundDrawables(drawable, null, null, null);
        f();
    }

    public void setItemInvoker(i.n nVar) {
        this.B = nVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i9, int i10, int i11, int i12) {
        this.H = i9;
        super.setPadding(i9, i10, i11, i12);
    }

    public void setPopupCallback(c cVar) {
        this.D = cVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.z = charSequence;
        f();
    }
}
