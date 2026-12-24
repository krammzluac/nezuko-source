package v5;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import com.nezukosamp.game.R;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f9184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AutoCompleteTextView f9185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f9186i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f9187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f6.a f9188k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9189l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9190m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9191n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f9192o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AccessibilityManager f9193p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f9194q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f9195r;

    public l(o oVar) {
        super(oVar);
        int i9 = 1;
        this.f9186i = new b(i9, this);
        this.f9187j = new c(this, i9);
        this.f9188k = new f6.a(2, this);
        this.f9192o = Long.MAX_VALUE;
        this.f9183f = i8.d.V(oVar.getContext(), R.attr.motionDurationShort3, 67);
        this.f9182e = i8.d.V(oVar.getContext(), R.attr.motionDurationShort3, 50);
        this.f9184g = i8.d.W(oVar.getContext(), R.attr.motionEasingLinearInterpolator, z4.a.f11079a);
    }

    @Override // v5.p
    public final void a() {
        if (this.f9193p.isTouchExplorationEnabled() && this.f9185h.getInputType() != 0 && !this.f9208d.hasFocus()) {
            this.f9185h.dismissDropDown();
        }
        this.f9185h.post(new androidx.activity.b(15, this));
    }

    @Override // v5.p
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // v5.p
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // v5.p
    public final View.OnFocusChangeListener e() {
        return this.f9187j;
    }

    @Override // v5.p
    public final View.OnClickListener f() {
        return this.f9186i;
    }

    @Override // v5.p
    public final s2.d h() {
        return this.f9188k;
    }

    @Override // v5.p
    public final boolean i(int i9) {
        return i9 != 0;
    }

    @Override // v5.p
    public final boolean j() {
        return this.f9189l;
    }

    @Override // v5.p
    public final boolean l() {
        return this.f9191n;
    }

    @Override // v5.p
    public final void m(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f9185h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new View.OnTouchListener() { // from class: v5.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                l lVar = this.f9180s;
                lVar.getClass();
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - lVar.f9192o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        lVar.f9190m = false;
                    }
                    lVar.u();
                    lVar.f9190m = true;
                    lVar.f9192o = System.currentTimeMillis();
                }
                return false;
            }
        });
        this.f9185h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: v5.k
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                l lVar = this.f9181a;
                lVar.f9190m = true;
                lVar.f9192o = System.currentTimeMillis();
                lVar.t(false);
            }
        });
        this.f9185h.setThreshold(0);
        TextInputLayout textInputLayout = this.f9205a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (editText.getInputType() == 0 && this.f9193p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = y0.f7923a;
            h0.s(this.f9208d, 2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // v5.p
    public final void n(s2.k kVar) {
        if (this.f9185h.getInputType() == 0) {
            kVar.i(Spinner.class.getName());
        }
        int i9 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = kVar.f8467a;
        if (i9 < 26) {
            Bundle extras = accessibilityNodeInfo.getExtras();
            if (extras == null || (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & 4) != 4) {
                return;
            }
        } else if (!accessibilityNodeInfo.isShowingHintText()) {
            return;
        }
        kVar.l(null);
    }

    @Override // v5.p
    public final void o(AccessibilityEvent accessibilityEvent) {
        if (this.f9193p.isEnabled() && this.f9185h.getInputType() == 0) {
            boolean z = accessibilityEvent.getEventType() == 32768 && this.f9191n && !this.f9185h.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z) {
                u();
                this.f9190m = true;
                this.f9192o = System.currentTimeMillis();
            }
        }
    }

    @Override // v5.p
    public final void r() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f9184g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f9183f);
        int i9 = 1;
        valueAnimatorOfFloat.addUpdateListener(new e5.b(i9, this));
        this.f9195r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.f9182e);
        valueAnimatorOfFloat2.addUpdateListener(new e5.b(i9, this));
        this.f9194q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new j.d(7, this));
        this.f9193p = (AccessibilityManager) this.f9207c.getSystemService("accessibility");
    }

    @Override // v5.p
    public final void s() {
        AutoCompleteTextView autoCompleteTextView = this.f9185h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f9185h.setOnDismissListener(null);
        }
    }

    public final void t(boolean z) {
        if (this.f9191n != z) {
            this.f9191n = z;
            this.f9195r.cancel();
            this.f9194q.start();
        }
    }

    public final void u() {
        if (this.f9185h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f9192o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.f9190m = false;
        }
        if (this.f9190m) {
            this.f9190m = false;
            return;
        }
        t(!this.f9191n);
        if (!this.f9191n) {
            this.f9185h.dismissDropDown();
        } else {
            this.f9185h.requestFocus();
            this.f9185h.showDropDown();
        }
    }
}
