package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.nezukosamp.game.R;
import j.x2;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {
    public final int A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f620s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f621t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View f622u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f623v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Drawable f624w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Drawable f625x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f626y;
    public boolean z;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.b bVar = new j.b(this);
        WeakHashMap weakHashMap = y0.f7923a;
        h0.q(this, bVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.f2353a);
        boolean z = false;
        this.f623v = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f624w = typedArrayObtainStyledAttributes.getDrawable(2);
        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f626y = true;
            this.f625x = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f626y ? !(this.f623v != null || this.f624w != null) : this.f625x == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f623v;
        if (drawable != null && drawable.isStateful()) {
            this.f623v.setState(getDrawableState());
        }
        Drawable drawable2 = this.f624w;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f624w.setState(getDrawableState());
        }
        Drawable drawable3 = this.f625x;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f625x.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f623v;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f624w;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f625x;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f621t = findViewById(R.id.action_bar);
        this.f622u = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f620s || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        boolean z8;
        Drawable drawable;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z, i9, i10, i11, i12);
        if (this.f626y) {
            Drawable drawable2 = this.f625x;
            if (drawable2 == null) {
                return;
            } else {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        } else {
            if (this.f623v != null) {
                if (this.f621t.getVisibility() == 0) {
                    drawable = this.f623v;
                    left = this.f621t.getLeft();
                    top = this.f621t.getTop();
                    right = this.f621t.getRight();
                    view = this.f621t;
                } else {
                    View view2 = this.f622u;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f623v.setBounds(0, 0, 0, 0);
                    } else {
                        drawable = this.f623v;
                        left = this.f622u.getLeft();
                        top = this.f622u.getTop();
                        right = this.f622u.getRight();
                        view = this.f622u;
                    }
                    z8 = true;
                }
                drawable.setBounds(left, top, right, view.getBottom());
                z8 = true;
            } else {
                z8 = false;
            }
            this.z = false;
            if (!z8) {
                return;
            }
        }
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        int i11;
        if (this.f621t == null && View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE && (i11 = this.A) >= 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(i11, View.MeasureSpec.getSize(i10)), Integer.MIN_VALUE);
        }
        super.onMeasure(i9, i10);
        if (this.f621t == null) {
            return;
        }
        View.MeasureSpec.getMode(i10);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f623v;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f623v);
        }
        this.f623v = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f621t;
            if (view != null) {
                this.f623v.setBounds(view.getLeft(), this.f621t.getTop(), this.f621t.getRight(), this.f621t.getBottom());
            }
        }
        boolean z = false;
        if (!this.f626y ? !(this.f623v != null || this.f624w != null) : this.f625x == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f625x;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f625x);
        }
        this.f625x = drawable;
        boolean z = this.f626y;
        boolean z8 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z && (drawable2 = this.f625x) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z ? !(this.f623v != null || this.f624w != null) : this.f625x == null) {
            z8 = true;
        }
        setWillNotDraw(z8);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f624w;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f624w);
        }
        this.f624w = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.z && this.f624w != null) {
                throw null;
            }
        }
        boolean z = false;
        if (!this.f626y ? !(this.f623v != null || this.f624w != null) : this.f625x == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(x2 x2Var) {
    }

    public void setTransitioning(boolean z) {
        this.f620s = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
        super.setVisibility(i9);
        boolean z = i9 == 0;
        Drawable drawable = this.f623v;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f624w;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f625x;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f623v;
        boolean z = this.f626y;
        return (drawable == drawable2 && !z) || (drawable == this.f624w && this.z) || ((drawable == this.f625x && z) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i9) {
        if (i9 != 0) {
            return super.startActionModeForChild(view, callback, i9);
        }
        return null;
    }
}
