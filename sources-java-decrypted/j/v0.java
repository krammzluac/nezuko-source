package j;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends Spinner {
    public static final int[] A = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final r f5528s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Context f5529t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final k f5530u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public SpinnerAdapter f5531v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f5532w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final u0 f5533x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5534y;
    public final Rect z;

    /* JADX WARN: Code duplicated, block: B:26:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    public v0(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        int i9;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, com.nezukosamp.game.R.attr.spinnerStyle);
        this.z = new Rect();
        r3.a(this, getContext());
        int[] iArr = c.a.f2374v;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, com.nezukosamp.game.R.attr.spinnerStyle, 0);
        this.f5528s = new r(this);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f5529t = new h.f(context, resourceId);
        } else {
            this.f5529t = context;
        }
        int i10 = -1;
        TypedArray typedArray = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, A, com.nezukosamp.game.R.attr.spinnerStyle, 0);
            try {
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i10 = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e9) {
                    e = e9;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    i9 = 1;
                    if (i10 != 0) {
                        p0 p0Var = new p0(this);
                        this.f5533x = p0Var;
                        p0Var.f5437u = typedArrayObtainStyledAttributes2.getString(2);
                    } else if (i10 == 1) {
                        s0 s0Var = new s0(this, this.f5529t, attributeSet);
                        d.e eVarY = d.e.y(this.f5529t, attributeSet, iArr, com.nezukosamp.game.R.attr.spinnerStyle);
                        this.f5534y = ((TypedArray) eVarY.f3640u).getLayoutDimension(3, -2);
                        s0Var.m(eVarY.m(1));
                        s0Var.V = typedArrayObtainStyledAttributes2.getString(2);
                        eVarY.z();
                        this.f5533x = s0Var;
                        this.f5530u = new k(this, this, s0Var, i9);
                    }
                    textArray = typedArrayObtainStyledAttributes2.getTextArray(0);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(com.nezukosamp.game.R.layout.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                    this.f5532w = true;
                    spinnerAdapter = this.f5531v;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.f5531v = null;
                    }
                    this.f5528s.e(attributeSet, com.nezukosamp.game.R.attr.spinnerStyle);
                }
            } catch (Throwable th) {
                th = th;
                typedArray = typedArrayObtainStyledAttributes;
                if (typedArray != null) {
                    typedArray.recycle();
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray != null) {
                typedArray.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        i9 = 1;
        if (i10 != 0) {
            p0 p0Var2 = new p0(this);
            this.f5533x = p0Var2;
            p0Var2.f5437u = typedArrayObtainStyledAttributes2.getString(2);
        } else if (i10 == 1) {
            s0 s0Var2 = new s0(this, this.f5529t, attributeSet);
            d.e eVarY2 = d.e.y(this.f5529t, attributeSet, iArr, com.nezukosamp.game.R.attr.spinnerStyle);
            this.f5534y = ((TypedArray) eVarY2.f3640u).getLayoutDimension(3, -2);
            s0Var2.m(eVarY2.m(1));
            s0Var2.V = typedArrayObtainStyledAttributes2.getString(2);
            eVarY2.z();
            this.f5533x = s0Var2;
            this.f5530u = new k(this, this, s0Var2, i9);
        }
        textArray = typedArrayObtainStyledAttributes2.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(com.nezukosamp.game.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        typedArrayObtainStyledAttributes2.recycle();
        this.f5532w = true;
        spinnerAdapter = this.f5531v;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f5531v = null;
        }
        this.f5528s.e(attributeSet, com.nezukosamp.game.R.attr.spinnerStyle);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i9 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i9) {
                view = null;
                i9 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.z;
        drawable.getPadding(rect);
        return iMax2 + rect.left + rect.right;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r rVar = this.f5528s;
        if (rVar != null) {
            rVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        u0 u0Var = this.f5533x;
        return u0Var != null ? u0Var.c() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        u0 u0Var = this.f5533x;
        return u0Var != null ? u0Var.f() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f5533x != null ? this.f5534y : super.getDropDownWidth();
    }

    public final u0 getInternalPopup() {
        return this.f5533x;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        u0 u0Var = this.f5533x;
        return u0Var != null ? u0Var.g() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f5529t;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        u0 u0Var = this.f5533x;
        return u0Var != null ? u0Var.h() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        r rVar = this.f5528s;
        if (rVar != null) {
            return rVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r rVar = this.f5528s;
        if (rVar != null) {
            return rVar.d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u0 u0Var = this.f5533x;
        if (u0Var == null || !u0Var.b()) {
            return;
        }
        u0Var.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.f5533x == null || View.MeasureSpec.getMode(i9) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i9)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        t0 t0Var = (t0) parcelable;
        super.onRestoreInstanceState(t0Var.getSuperState());
        if (!t0Var.f5499s || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new i.e(2, this));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        t0 t0Var = new t0(super.onSaveInstanceState());
        u0 u0Var = this.f5533x;
        t0Var.f5499s = u0Var != null && u0Var.b();
        return t0Var;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k kVar = this.f5530u;
        if (kVar == null || !kVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        u0 u0Var = this.f5533x;
        if (u0Var == null) {
            return super.performClick();
        }
        if (u0Var.b()) {
            return true;
        }
        this.f5533x.d(n0.b(this), n0.a(this));
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r rVar = this.f5528s;
        if (rVar != null) {
            rVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        r rVar = this.f5528s;
        if (rVar != null) {
            rVar.g(i9);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i9) {
        u0 u0Var = this.f5533x;
        if (u0Var == null) {
            super.setDropDownHorizontalOffset(i9);
        } else {
            u0Var.p(i9);
            u0Var.a(i9);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i9) {
        u0 u0Var = this.f5533x;
        if (u0Var != null) {
            u0Var.n(i9);
        } else {
            super.setDropDownVerticalOffset(i9);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i9) {
        if (this.f5533x != null) {
            this.f5534y = i9;
        } else {
            super.setDropDownWidth(i9);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        u0 u0Var = this.f5533x;
        if (u0Var != null) {
            u0Var.m(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i9) {
        setPopupBackgroundDrawable(j7.h.n(getPopupContext(), i9));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        u0 u0Var = this.f5533x;
        if (u0Var != null) {
            u0Var.j(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r rVar = this.f5528s;
        if (rVar != null) {
            rVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r rVar = this.f5528s;
        if (rVar != null) {
            rVar.j(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f5532w) {
            this.f5531v = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        u0 u0Var = this.f5533x;
        if (u0Var != null) {
            Context context = this.f5529t;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            q0 q0Var = new q0();
            q0Var.f5445s = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                q0Var.f5446t = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && Build.VERSION.SDK_INT >= 23 && a0.b0.y(spinnerAdapter)) {
                o0.a(a0.b0.g(spinnerAdapter), theme);
            }
            u0Var.o(q0Var);
        }
    }
}
