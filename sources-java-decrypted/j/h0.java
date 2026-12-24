package j;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public class h0 extends RadioButton implements v2.w, v2.x {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final v f5361s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final r f5362t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final e1 f5363u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public z f5364v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        s3.a(context);
        r3.a(this, getContext());
        v vVar = new v(this, 1);
        this.f5361s = vVar;
        vVar.c(attributeSet, R.attr.radioButtonStyle);
        r rVar = new r(this);
        this.f5362t = rVar;
        rVar.e(attributeSet, R.attr.radioButtonStyle);
        e1 e1Var = new e1(this);
        this.f5363u = e1Var;
        e1Var.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.radioButtonStyle);
    }

    private z getEmojiTextViewHelper() {
        if (this.f5364v == null) {
            this.f5364v = new z(this);
        }
        return this.f5364v;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r rVar = this.f5362t;
        if (rVar != null) {
            rVar.a();
        }
        e1 e1Var = this.f5363u;
        if (e1Var != null) {
            e1Var.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        v vVar = this.f5361s;
        if (vVar != null) {
            vVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        r rVar = this.f5362t;
        if (rVar != null) {
            return rVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r rVar = this.f5362t;
        if (rVar != null) {
            return rVar.d();
        }
        return null;
    }

    @Override // v2.w
    public ColorStateList getSupportButtonTintList() {
        v vVar = this.f5361s;
        if (vVar != null) {
            return vVar.f5522b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        v vVar = this.f5361s;
        if (vVar != null) {
            return vVar.f5523c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f5363u.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f5363u.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        r rVar = this.f5362t;
        if (rVar != null) {
            rVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        r rVar = this.f5362t;
        if (rVar != null) {
            rVar.g(i9);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i9) {
        setButtonDrawable(j7.h.n(getContext(), i9));
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        e1 e1Var = this.f5363u;
        if (e1Var != null) {
            e1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        e1 e1Var = this.f5363u;
        if (e1Var != null) {
            e1Var.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r rVar = this.f5362t;
        if (rVar != null) {
            rVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r rVar = this.f5362t;
        if (rVar != null) {
            rVar.j(mode);
        }
    }

    @Override // v2.w
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        v vVar = this.f5361s;
        if (vVar != null) {
            vVar.f5522b = colorStateList;
            vVar.f5524d = true;
            vVar.a();
        }
    }

    @Override // v2.w
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        v vVar = this.f5361s;
        if (vVar != null) {
            vVar.f5523c = mode;
            vVar.f5525e = true;
            vVar.a();
        }
    }

    @Override // v2.x
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        e1 e1Var = this.f5363u;
        e1Var.k(colorStateList);
        e1Var.b();
    }

    @Override // v2.x
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        e1 e1Var = this.f5363u;
        e1Var.l(mode);
        e1Var.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        v vVar = this.f5361s;
        if (vVar != null) {
            if (vVar.f5526f) {
                vVar.f5526f = false;
            } else {
                vVar.f5526f = true;
                vVar.a();
            }
        }
    }
}
