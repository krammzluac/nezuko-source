package j;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* JADX INFO: loaded from: classes.dex */
public class s extends Button implements v2.b, v2.x {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final r f5491s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e1 f5492t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public z f5493u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        s3.a(context);
        r3.a(this, getContext());
        r rVar = new r(this);
        this.f5491s = rVar;
        rVar.e(attributeSet, i9);
        e1 e1Var = new e1(this);
        this.f5492t = e1Var;
        e1Var.f(attributeSet, i9);
        e1Var.b();
        getEmojiTextViewHelper().b(attributeSet, i9);
    }

    private z getEmojiTextViewHelper() {
        if (this.f5493u == null) {
            this.f5493u = new z(this);
        }
        return this.f5493u;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r rVar = this.f5491s;
        if (rVar != null) {
            rVar.a();
        }
        e1 e1Var = this.f5492t;
        if (e1Var != null) {
            e1Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (v2.b.f9140r) {
            return super.getAutoSizeMaxTextSize();
        }
        e1 e1Var = this.f5492t;
        if (e1Var != null) {
            return Math.round(e1Var.f5341i.f5418e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (v2.b.f9140r) {
            return super.getAutoSizeMinTextSize();
        }
        e1 e1Var = this.f5492t;
        if (e1Var != null) {
            return Math.round(e1Var.f5341i.f5417d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (v2.b.f9140r) {
            return super.getAutoSizeStepGranularity();
        }
        e1 e1Var = this.f5492t;
        if (e1Var != null) {
            return Math.round(e1Var.f5341i.f5416c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (v2.b.f9140r) {
            return super.getAutoSizeTextAvailableSizes();
        }
        e1 e1Var = this.f5492t;
        return e1Var != null ? e1Var.f5341i.f5419f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (v2.b.f9140r) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        e1 e1Var = this.f5492t;
        if (e1Var != null) {
            return e1Var.f5341i.f5414a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return q4.a.I0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        r rVar = this.f5491s;
        if (rVar != null) {
            return rVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r rVar = this.f5491s;
        if (rVar != null) {
            return rVar.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f5492t.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f5492t.e();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        super.onLayout(z, i9, i10, i11, i12);
        e1 e1Var = this.f5492t;
        if (e1Var == null || v2.b.f9140r) {
            return;
        }
        e1Var.f5341i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        super.onTextChanged(charSequence, i9, i10, i11);
        e1 e1Var = this.f5492t;
        if (e1Var == null || v2.b.f9140r) {
            return;
        }
        m1 m1Var = e1Var.f5341i;
        if (m1Var.f()) {
            m1Var.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i9, int i10, int i11, int i12) {
        if (v2.b.f9140r) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i9, i10, i11, i12);
            return;
        }
        e1 e1Var = this.f5492t;
        if (e1Var != null) {
            e1Var.h(i9, i10, i11, i12);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i9) {
        if (v2.b.f9140r) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i9);
            return;
        }
        e1 e1Var = this.f5492t;
        if (e1Var != null) {
            e1Var.i(iArr, i9);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i9) {
        if (v2.b.f9140r) {
            super.setAutoSizeTextTypeWithDefaults(i9);
            return;
        }
        e1 e1Var = this.f5492t;
        if (e1Var != null) {
            e1Var.j(i9);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r rVar = this.f5491s;
        if (rVar != null) {
            rVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        r rVar = this.f5491s;
        if (rVar != null) {
            rVar.g(i9);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(q4.a.K0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        e1 e1Var = this.f5492t;
        if (e1Var != null) {
            e1Var.f5333a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r rVar = this.f5491s;
        if (rVar != null) {
            rVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r rVar = this.f5491s;
        if (rVar != null) {
            rVar.j(mode);
        }
    }

    @Override // v2.x
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        e1 e1Var = this.f5492t;
        e1Var.k(colorStateList);
        e1Var.b();
    }

    @Override // v2.x
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        e1 e1Var = this.f5492t;
        e1Var.l(mode);
        e1Var.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i9) {
        super.setTextAppearance(context, i9);
        e1 e1Var = this.f5492t;
        if (e1Var != null) {
            e1Var.g(context, i9);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i9, float f9) {
        boolean z = v2.b.f9140r;
        if (z) {
            super.setTextSize(i9, f9);
            return;
        }
        e1 e1Var = this.f5492t;
        if (e1Var == null || z) {
            return;
        }
        m1 m1Var = e1Var.f5341i;
        if (m1Var.f()) {
            return;
        }
        m1Var.g(i9, f9);
    }
}
