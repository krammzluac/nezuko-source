package j;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import com.google.android.gms.internal.measurement.r4;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class f1 extends TextView implements v2.x, v2.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final r f5349s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e1 f5350t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final r4 f5351u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public z f5352v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5353w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Future f5354x;

    public f1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private z getEmojiTextViewHelper() {
        if (this.f5352v == null) {
            this.f5352v = new z(this);
        }
        return this.f5352v;
    }

    public final void c() {
        Future future = this.f5354x;
        if (future == null) {
            return;
        }
        try {
            this.f5354x = null;
            a2.a.v(future.get());
            if (Build.VERSION.SDK_INT >= 29) {
                throw null;
            }
            q4.a.Y(this);
            throw null;
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r rVar = this.f5349s;
        if (rVar != null) {
            rVar.a();
        }
        e1 e1Var = this.f5350t;
        if (e1Var != null) {
            e1Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (v2.b.f9140r) {
            return super.getAutoSizeMaxTextSize();
        }
        e1 e1Var = this.f5350t;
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
        e1 e1Var = this.f5350t;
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
        e1 e1Var = this.f5350t;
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
        e1 e1Var = this.f5350t;
        return e1Var != null ? e1Var.f5341i.f5419f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (v2.b.f9140r) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        e1 e1Var = this.f5350t;
        if (e1Var != null) {
            return e1Var.f5341i.f5414a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return q4.a.I0(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        r rVar = this.f5349s;
        if (rVar != null) {
            return rVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r rVar = this.f5349s;
        if (rVar != null) {
            return rVar.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f5350t.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f5350t.e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        c();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        r4 r4Var;
        if (Build.VERSION.SDK_INT >= 28 || (r4Var = this.f5351u) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) r4Var.f3124u;
        return textClassifier == null ? w0.a((TextView) r4Var.f3123t) : textClassifier;
    }

    public p2.c getTextMetricsParamsCompat() {
        return q4.a.Y(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f5350t.getClass();
        if (Build.VERSION.SDK_INT < 30 && inputConnectionOnCreateInputConnection != null) {
            u2.c.a(editorInfo, getText());
        }
        j7.h.s(this, editorInfo, inputConnectionOnCreateInputConnection);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        super.onLayout(z, i9, i10, i11, i12);
        e1 e1Var = this.f5350t;
        if (e1Var == null || v2.b.f9140r) {
            return;
        }
        e1Var.f5341i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i9, int i10) {
        c();
        super.onMeasure(i9, i10);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        super.onTextChanged(charSequence, i9, i10, i11);
        e1 e1Var = this.f5350t;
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
        e1 e1Var = this.f5350t;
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
        e1 e1Var = this.f5350t;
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
        e1 e1Var = this.f5350t;
        if (e1Var != null) {
            e1Var.j(i9);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r rVar = this.f5349s;
        if (rVar != null) {
            rVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        r rVar = this.f5349s;
        if (rVar != null) {
            rVar.g(i9);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        e1 e1Var = this.f5350t;
        if (e1Var != null) {
            e1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        e1 e1Var = this.f5350t;
        if (e1Var != null) {
            e1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i9, int i10, int i11, int i12) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i9 != 0 ? j7.h.n(context, i9) : null, i10 != 0 ? j7.h.n(context, i10) : null, i11 != 0 ? j7.h.n(context, i11) : null, i12 != 0 ? j7.h.n(context, i12) : null);
        e1 e1Var = this.f5350t;
        if (e1Var != null) {
            e1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i9, int i10, int i11, int i12) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i9 != 0 ? j7.h.n(context, i9) : null, i10 != 0 ? j7.h.n(context, i10) : null, i11 != 0 ? j7.h.n(context, i11) : null, i12 != 0 ? j7.h.n(context, i12) : null);
        e1 e1Var = this.f5350t;
        if (e1Var != null) {
            e1Var.b();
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

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i9) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i9);
        } else {
            q4.a.x0(this, i9);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i9) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i9);
        } else {
            q4.a.y0(this, i9);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i9) {
        s4.h.m(i9);
        int fontMetricsInt = getPaint().getFontMetricsInt(null);
        if (i9 != fontMetricsInt) {
            setLineSpacing(i9 - fontMetricsInt, 1.0f);
        }
    }

    public void setPrecomputedText(p2.d dVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        q4.a.Y(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r rVar = this.f5349s;
        if (rVar != null) {
            rVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r rVar = this.f5349s;
        if (rVar != null) {
            rVar.j(mode);
        }
    }

    @Override // v2.x
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        e1 e1Var = this.f5350t;
        e1Var.k(colorStateList);
        e1Var.b();
    }

    @Override // v2.x
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        e1 e1Var = this.f5350t;
        e1Var.l(mode);
        e1Var.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i9) {
        super.setTextAppearance(context, i9);
        e1 e1Var = this.f5350t;
        if (e1Var != null) {
            e1Var.g(context, i9);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        r4 r4Var;
        if (Build.VERSION.SDK_INT >= 28 || (r4Var = this.f5351u) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            r4Var.f3124u = textClassifier;
        }
    }

    public void setTextFuture(Future<p2.d> future) {
        this.f5354x = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(p2.c cVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        int i9 = Build.VERSION.SDK_INT;
        TextDirectionHeuristic textDirectionHeuristic2 = cVar.f7058b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i10 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i10 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i10 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i10 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i10 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i10 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i10 = 7;
            }
        }
        v2.q.h(this, i10);
        TextPaint textPaint = cVar.f7057a;
        if (i9 >= 23) {
            getPaint().set(textPaint);
            v2.r.e(this, cVar.f7059c);
            v2.r.h(this, cVar.f7060d);
        } else {
            float textScaleX = textPaint.getTextScaleX();
            getPaint().set(textPaint);
            if (textScaleX == getTextScaleX()) {
                setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            setTextScaleX(textScaleX);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i9, float f9) {
        boolean z = v2.b.f9140r;
        if (z) {
            super.setTextSize(i9, f9);
            return;
        }
        e1 e1Var = this.f5350t;
        if (e1Var == null || z) {
            return;
        }
        m1 m1Var = e1Var.f5341i;
        if (m1Var.f()) {
            return;
        }
        m1Var.g(i9, f9);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i9) {
        Typeface typefaceCreate;
        if (this.f5353w) {
            return;
        }
        if (typeface == null || i9 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            d.g0 g0Var = k2.g.f5905a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i9);
        }
        this.f5353w = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i9);
        } finally {
            this.f5353w = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        s3.a(context);
        this.f5353w = false;
        r3.a(this, getContext());
        r rVar = new r(this);
        this.f5349s = rVar;
        rVar.e(attributeSet, i9);
        e1 e1Var = new e1(this);
        this.f5350t = e1Var;
        e1Var.f(attributeSet, i9);
        e1Var.b();
        this.f5351u = new r4(this);
        getEmojiTextViewHelper().b(attributeSet, i9);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        e1 e1Var = this.f5350t;
        if (e1Var != null) {
            e1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        e1 e1Var = this.f5350t;
        if (e1Var != null) {
            e1Var.b();
        }
    }
}
