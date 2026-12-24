package v5;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import com.nezukosamp.game.R;
import j.f1;
import java.util.ArrayList;
import java.util.WeakHashMap;
import r2.i0;
import r2.k0;
import r2.y0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public ColorStateList A;
    public Typeface B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f9218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f9219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f9220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f9221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextInputLayout f9222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f9223i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9224j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f9225k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Animator f9226l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f9227m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9228n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9229o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f9230p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f9231q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public f1 f9232r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f9233s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f9234t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9235u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f9236v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f9237w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f9238x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public f1 f9239y;
    public int z;

    public s(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f9221g = context;
        this.f9222h = textInputLayout;
        this.f9227m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f9215a = i8.d.V(context, R.attr.motionDurationShort4, 217);
        this.f9216b = i8.d.V(context, R.attr.motionDurationMedium4, 167);
        this.f9217c = i8.d.V(context, R.attr.motionDurationShort4, 167);
        this.f9218d = i8.d.W(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, z4.a.f11082d);
        LinearInterpolator linearInterpolator = z4.a.f11079a;
        this.f9219e = i8.d.W(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f9220f = i8.d.W(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(TextView textView, int i9) {
        if (this.f9223i == null && this.f9225k == null) {
            Context context = this.f9221g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f9223i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f9223i;
            TextInputLayout textInputLayout = this.f9222h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f9225k = new FrameLayout(context);
            this.f9223i.addView(this.f9225k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i9 == 0 || i9 == 1) {
            this.f9225k.setVisibility(0);
            this.f9225k.addView(textView);
        } else {
            this.f9223i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f9223i.setVisibility(0);
        this.f9224j++;
    }

    public final void b() {
        if (this.f9223i != null) {
            TextInputLayout textInputLayout = this.f9222h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f9221g;
                boolean zQ = c6.q(context);
                LinearLayout linearLayout = this.f9223i;
                WeakHashMap weakHashMap = y0.f7923a;
                int iF = i0.f(editText);
                if (zQ) {
                    iF = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zQ) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int iE = i0.e(editText);
                if (zQ) {
                    iE = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                i0.k(linearLayout, iF, dimensionPixelSize, iE, 0);
            }
        }
    }

    public final void c() {
        Animator animator = this.f9226l;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z, TextView textView, int i9, int i10, int i11) {
        if (textView == null || !z) {
            return;
        }
        if (i9 == i11 || i9 == i10) {
            boolean z8 = i11 == i9;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z8 ? 1.0f : 0.0f);
            int i12 = this.f9217c;
            objectAnimatorOfFloat.setDuration(z8 ? this.f9216b : i12);
            objectAnimatorOfFloat.setInterpolator(z8 ? this.f9219e : this.f9220f);
            if (i9 == i11 && i10 != 0) {
                objectAnimatorOfFloat.setStartDelay(i12);
            }
            arrayList.add(objectAnimatorOfFloat);
            if (i11 != i9 || i10 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f9227m, 0.0f);
            objectAnimatorOfFloat2.setDuration(this.f9215a);
            objectAnimatorOfFloat2.setInterpolator(this.f9218d);
            objectAnimatorOfFloat2.setStartDelay(i12);
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    public final TextView e(int i9) {
        if (i9 == 1) {
            return this.f9232r;
        }
        if (i9 != 2) {
            return null;
        }
        return this.f9239y;
    }

    public final void f() {
        this.f9230p = null;
        c();
        if (this.f9228n == 1) {
            this.f9229o = (!this.f9238x || TextUtils.isEmpty(this.f9237w)) ? 0 : 2;
        }
        i(this.f9228n, this.f9229o, h(this.f9232r, ""));
    }

    public final void g(TextView textView, int i9) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f9223i;
        if (linearLayout == null) {
            return;
        }
        if ((i9 == 0 || i9 == 1) && (frameLayout = this.f9225k) != null) {
            frameLayout.removeView(textView);
        } else {
            linearLayout.removeView(textView);
        }
        int i10 = this.f9224j - 1;
        this.f9224j = i10;
        LinearLayout linearLayout2 = this.f9223i;
        if (i10 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean h(TextView textView, CharSequence charSequence) {
        WeakHashMap weakHashMap = y0.f7923a;
        TextInputLayout textInputLayout = this.f9222h;
        return k0.c(textInputLayout) && textInputLayout.isEnabled() && !(this.f9229o == this.f9228n && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    public final void i(int i9, int i10, boolean z) {
        TextView textViewE;
        TextView textViewE2;
        if (i9 == i10) {
            return;
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f9226l = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f9238x, this.f9239y, 2, i9, i10);
            d(arrayList, this.f9231q, this.f9232r, 1, i9, i10);
            v4.d.a0(animatorSet, arrayList);
            animatorSet.addListener(new q(this, i10, e(i9), i9, e(i10)));
            animatorSet.start();
        } else if (i9 != i10) {
            if (i10 != 0 && (textViewE2 = e(i10)) != null) {
                textViewE2.setVisibility(0);
                textViewE2.setAlpha(1.0f);
            }
            if (i9 != 0 && (textViewE = e(i9)) != null) {
                textViewE.setVisibility(4);
                if (i9 == 1) {
                    textViewE.setText((CharSequence) null);
                }
            }
            this.f9228n = i10;
        }
        TextInputLayout textInputLayout = this.f9222h;
        textInputLayout.q();
        textInputLayout.t(z, false);
        textInputLayout.w();
    }
}
