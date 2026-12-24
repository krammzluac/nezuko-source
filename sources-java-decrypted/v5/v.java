package v5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.nezukosamp.game.R;
import j.f1;
import java.util.WeakHashMap;
import r2.i0;
import r2.k0;
import r2.y0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class v extends LinearLayout {
    public View.OnLongClickListener A;
    public boolean B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextInputLayout f9246s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final f1 f9247t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f9248u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final CheckableImageButton f9249v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ColorStateList f9250w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public PorterDuff.Mode f9251x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f9252y;
    public ImageView.ScaleType z;

    public v(TextInputLayout textInputLayout, d.e eVar) {
        CharSequence charSequenceU;
        super(textInputLayout.getContext());
        this.f9246s = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f9249v = checkableImageButton;
        if (Build.VERSION.SDK_INT <= 22) {
            Context context = checkableImageButton.getContext();
            int iApplyDimension = (int) TypedValue.applyDimension(1, 4, checkableImageButton.getContext().getResources().getDisplayMetrics());
            int[] iArr = q5.d.f7451a;
            checkableImageButton.setBackground(q5.c.b(context, iApplyDimension));
        }
        f1 f1Var = new f1(getContext(), null);
        this.f9247t = f1Var;
        if (c6.q(getContext())) {
            r2.m.g((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        View.OnLongClickListener onLongClickListener = this.A;
        checkableImageButton.setOnClickListener(null);
        v4.d.j0(checkableImageButton, onLongClickListener);
        this.A = null;
        checkableImageButton.setOnLongClickListener(null);
        v4.d.j0(checkableImageButton, null);
        if (eVar.v(67)) {
            this.f9250w = c6.m(getContext(), eVar, 67);
        }
        if (eVar.v(68)) {
            this.f9251x = v4.d.Z(eVar.q(68, -1), null);
        }
        if (eVar.v(64)) {
            a(eVar.m(64));
            if (eVar.v(63) && checkableImageButton.getContentDescription() != (charSequenceU = eVar.u(63))) {
                checkableImageButton.setContentDescription(charSequenceU);
            }
            checkableImageButton.setCheckable(eVar.i(62, true));
        }
        int iL = eVar.l(65, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (iL < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (iL != this.f9252y) {
            this.f9252y = iL;
            checkableImageButton.setMinimumWidth(iL);
            checkableImageButton.setMinimumHeight(iL);
        }
        if (eVar.v(66)) {
            ImageView.ScaleType scaleTypeX = v4.d.x(eVar.q(66, -1));
            this.z = scaleTypeX;
            checkableImageButton.setScaleType(scaleTypeX);
        }
        f1Var.setVisibility(8);
        f1Var.setId(R.id.textinput_prefix_text);
        f1Var.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = y0.f7923a;
        k0.f(f1Var, 1);
        q4.a.z0(f1Var, eVar.s(58, 0));
        if (eVar.v(59)) {
            f1Var.setTextColor(eVar.j(59));
        }
        CharSequence charSequenceU2 = eVar.u(57);
        this.f9248u = TextUtils.isEmpty(charSequenceU2) ? null : charSequenceU2;
        f1Var.setText(charSequenceU2);
        d();
        addView(checkableImageButton);
        addView(f1Var);
    }

    public final void a(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f9249v;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f9250w;
            PorterDuff.Mode mode = this.f9251x;
            TextInputLayout textInputLayout = this.f9246s;
            v4.d.b(textInputLayout, checkableImageButton, colorStateList, mode);
            b(true);
            v4.d.c0(textInputLayout, checkableImageButton, this.f9250w);
            return;
        }
        b(false);
        View.OnLongClickListener onLongClickListener = this.A;
        checkableImageButton.setOnClickListener(null);
        v4.d.j0(checkableImageButton, onLongClickListener);
        this.A = null;
        checkableImageButton.setOnLongClickListener(null);
        v4.d.j0(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void b(boolean z) {
        CheckableImageButton checkableImageButton = this.f9249v;
        if ((checkableImageButton.getVisibility() == 0) != z) {
            checkableImageButton.setVisibility(z ? 0 : 8);
            c();
            d();
        }
    }

    public final void c() {
        int iF;
        EditText editText = this.f9246s.f3470v;
        if (editText == null) {
            return;
        }
        if (this.f9249v.getVisibility() == 0) {
            iF = 0;
        } else {
            WeakHashMap weakHashMap = y0.f7923a;
            iF = i0.f(editText);
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = y0.f7923a;
        i0.k(this.f9247t, iF, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void d() {
        int i9 = (this.f9248u == null || this.B) ? 8 : 0;
        setVisibility((this.f9249v.getVisibility() == 0 || i9 == 0) ? 0 : 8);
        this.f9247t.setVisibility(i9);
        this.f9246s.p();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        c();
    }
}
