package v5;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class u extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EditText f9244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f9245g;

    public u(o oVar, int i9) {
        super(oVar);
        this.f9243e = R.drawable.design_password_eye;
        this.f9245g = new b(2, this);
        if (i9 != 0) {
            this.f9243e = i9;
        }
    }

    @Override // v5.p
    public final void b() {
        q();
    }

    @Override // v5.p
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // v5.p
    public final int d() {
        return this.f9243e;
    }

    @Override // v5.p
    public final View.OnClickListener f() {
        return this.f9245g;
    }

    @Override // v5.p
    public final boolean k() {
        return true;
    }

    @Override // v5.p
    public final boolean l() {
        EditText editText = this.f9244f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // v5.p
    public final void m(EditText editText) {
        this.f9244f = editText;
        q();
    }

    @Override // v5.p
    public final void r() {
        EditText editText = this.f9244f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f9244f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // v5.p
    public final void s() {
        EditText editText = this.f9244f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
