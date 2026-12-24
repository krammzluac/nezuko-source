package n5;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import com.nezukosamp.game.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import r2.k0;
import r2.y0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends ProgressBar {
    public final b A;
    public final b B;
    public final c C;
    public final c D;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p f6688s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f6689t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f6690u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f6691v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f6692w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public a f6693x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f6694y;
    public int z;

    public d(Context context, AttributeSet attributeSet) {
        int iM;
        super(w5.a.a(context, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_ProgressIndicator), attributeSet, R.attr.linearProgressIndicatorStyle);
        this.f6694y = false;
        this.z = 4;
        this.A = new b(this, 0);
        this.B = new b(this, 1);
        this.C = new c(this, 0);
        this.D = new c(this, 1);
        Context context2 = getContext();
        p pVar = new p();
        pVar.f6697c = new int[0];
        int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        int[] iArr = y4.a.f10819a;
        m5.k.a(context2, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        m5.k.b(context2, attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        pVar.f6695a = c6.n(context2, typedArrayObtainStyledAttributes, 8, dimensionPixelSize);
        pVar.f6696b = Math.min(c6.n(context2, typedArrayObtainStyledAttributes, 7, 0), pVar.f6695a / 2);
        pVar.f6699e = typedArrayObtainStyledAttributes.getInt(4, 0);
        pVar.f6700f = typedArrayObtainStyledAttributes.getInt(1, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(2)) {
            pVar.f6697c = new int[]{i8.d.z(context2, R.attr.colorPrimary, -1)};
        } else if (typedArrayObtainStyledAttributes.peekValue(2).type != 1) {
            pVar.f6697c = new int[]{typedArrayObtainStyledAttributes.getColor(2, -1)};
        } else {
            int[] intArray = context2.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(2, -1));
            pVar.f6697c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            iM = typedArrayObtainStyledAttributes.getColor(6, -1);
        } else {
            pVar.f6698d = pVar.f6697c[0];
            TypedArray typedArrayObtainStyledAttributes2 = context2.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
            float f9 = typedArrayObtainStyledAttributes2.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes2.recycle();
            iM = i8.d.m(pVar.f6698d, (int) (f9 * 255.0f));
        }
        pVar.f6698d = iM;
        typedArrayObtainStyledAttributes.recycle();
        int[] iArr2 = y4.a.f10828j;
        m5.k.a(context2, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        m5.k.b(context2, attributeSet, iArr2, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr2, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        pVar.f6736g = typedArrayObtainStyledAttributes3.getInt(0, 1);
        pVar.f6737h = typedArrayObtainStyledAttributes3.getInt(1, 0);
        typedArrayObtainStyledAttributes3.recycle();
        pVar.a();
        pVar.f6738i = pVar.f6737h == 1;
        this.f6688s = pVar;
        m5.k.a(context2, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        m5.k.b(context2, attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes4 = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        typedArrayObtainStyledAttributes4.getInt(5, -1);
        this.f6692w = Math.min(typedArrayObtainStyledAttributes4.getInt(3, -1), 1000);
        typedArrayObtainStyledAttributes4.recycle();
        this.f6693x = new a();
        this.f6691v = true;
    }

    private j getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().D;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().D;
    }

    public void a(int i9, boolean z) {
        if (!isIndeterminate()) {
            super.setProgress(i9);
            if (getProgressDrawable() == null || z) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.f6689t = i9;
            this.f6690u = z;
            this.f6694y = true;
            if (getIndeterminateDrawable().isVisible()) {
                a aVar = this.f6693x;
                ContentResolver contentResolver = getContext().getContentResolver();
                aVar.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != 0.0f) {
                    getIndeterminateDrawable().E.q();
                    return;
                }
            }
            this.C.a(getIndeterminateDrawable());
        }
    }

    public final boolean b() {
        WeakHashMap weakHashMap = y0.f7923a;
        if (k0.b(this) && getWindowVisibility() == 0) {
            View view = this;
            while (view.getVisibility() == 0) {
                Object parent = view.getParent();
                if (parent == null) {
                    if (getWindowVisibility() == 0) {
                    }
                } else if (parent instanceof View) {
                    view = (View) parent;
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f6688s.f6700f;
    }

    public int[] getIndicatorColor() {
        return this.f6688s.f6697c;
    }

    public int getShowAnimationBehavior() {
        return this.f6688s.f6699e;
    }

    public int getTrackColor() {
        return this.f6688s.f6698d;
    }

    public int getTrackCornerRadius() {
        return this.f6688s.f6696b;
    }

    public int getTrackThickness() {
        return this.f6688s.f6695a;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().E.p(this.C);
        }
        g progressDrawable = getProgressDrawable();
        c cVar = this.D;
        if (progressDrawable != null) {
            g progressDrawable2 = getProgressDrawable();
            if (progressDrawable2.f6708x == null) {
                progressDrawable2.f6708x = new ArrayList();
            }
            if (!progressDrawable2.f6708x.contains(cVar)) {
                progressDrawable2.f6708x.add(cVar);
            }
        }
        if (getIndeterminateDrawable() != null) {
            k indeterminateDrawable = getIndeterminateDrawable();
            if (indeterminateDrawable.f6708x == null) {
                indeterminateDrawable.f6708x = new ArrayList();
            }
            if (!indeterminateDrawable.f6708x.contains(cVar)) {
                indeterminateDrawable.f6708x.add(cVar);
            }
        }
        if (b()) {
            if (this.f6692w > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.B);
        removeCallbacks(this.A);
        ((i) getCurrentDrawable()).c(false, false, false);
        k indeterminateDrawable = getIndeterminateDrawable();
        c cVar = this.D;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().e(cVar);
            getIndeterminateDrawable().E.u();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().e(cVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i9, int i10) {
        try {
            j currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i9), ((p) ((l) currentDrawingDelegate).f6710a).f6695a < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i10) : ((p) ((l) currentDrawingDelegate).f6710a).f6695a + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i9) {
        super.onVisibilityChanged(view, i9);
        boolean z = i9 == 0;
        if (this.f6691v) {
            ((i) getCurrentDrawable()).c(b(), false, z);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        if (this.f6691v) {
            ((i) getCurrentDrawable()).c(b(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(a aVar) {
        this.f6693x = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f6705u = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f6705u = aVar;
        }
    }

    public void setHideAnimationBehavior(int i9) {
        this.f6688s.f6700f = i9;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        try {
            if (z == isIndeterminate()) {
                return;
            }
            i iVar = (i) getCurrentDrawable();
            if (iVar != null) {
                iVar.c(false, false, false);
            }
            super.setIndeterminate(z);
            i iVar2 = (i) getCurrentDrawable();
            if (iVar2 != null) {
                iVar2.c(b(), false, false);
            }
            if ((iVar2 instanceof k) && b()) {
                ((k) iVar2).E.s();
            }
            this.f6694y = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof k)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((i) drawable).c(false, false, false);
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{i8.d.z(getContext(), R.attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f6688s.f6697c = iArr;
        getIndeterminateDrawable().E.o();
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i9) {
        if (isIndeterminate()) {
            return;
        }
        a(i9, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof g)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            g gVar = (g) drawable;
            gVar.c(false, false, false);
            super.setProgressDrawable(gVar);
            gVar.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
        }
    }

    public void setShowAnimationBehavior(int i9) {
        this.f6688s.f6699e = i9;
        invalidate();
    }

    public void setTrackColor(int i9) {
        p pVar = this.f6688s;
        if (pVar.f6698d != i9) {
            pVar.f6698d = i9;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i9) {
        p pVar = this.f6688s;
        if (pVar.f6696b != i9) {
            pVar.f6696b = Math.min(i9, pVar.f6695a / 2);
        }
    }

    public void setTrackThickness(int i9) {
        p pVar = this.f6688s;
        if (pVar.f6695a != i9) {
            pVar.f6695a = i9;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i9) {
        if (i9 != 0 && i9 != 4 && i9 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.z = i9;
    }

    @Override // android.widget.ProgressBar
    public k getIndeterminateDrawable() {
        return (k) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public g getProgressDrawable() {
        return (g) super.getProgressDrawable();
    }
}
