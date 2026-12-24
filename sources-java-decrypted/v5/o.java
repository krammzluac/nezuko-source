package v5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.nezukosamp.game.R;
import j.f1;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import r2.h0;
import r2.i0;
import r2.k0;
import r2.y0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class o extends LinearLayout {
    public static final /* synthetic */ int O = 0;
    public int A;
    public final LinkedHashSet B;
    public ColorStateList C;
    public PorterDuff.Mode D;
    public int E;
    public ImageView.ScaleType F;
    public View.OnLongClickListener G;
    public CharSequence H;
    public final f1 I;
    public boolean J;
    public EditText K;
    public final AccessibilityManager L;
    public s2.d M;
    public final m N;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextInputLayout f9198s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final FrameLayout f9199t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CheckableImageButton f9200u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f9201v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public PorterDuff.Mode f9202w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public View.OnLongClickListener f9203x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CheckableImageButton f9204y;
    public final androidx.activity.result.j z;

    public o(TextInputLayout textInputLayout, d.e eVar) {
        CharSequence charSequenceU;
        super(textInputLayout.getContext());
        this.A = 0;
        this.B = new LinkedHashSet();
        this.N = new m(this);
        n nVar = new n(this);
        this.L = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f9198s = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f9199t = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.f9200u = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.f9204y = checkableImageButtonA2;
        androidx.activity.result.j jVar = new androidx.activity.result.j();
        jVar.f592u = new SparseArray();
        jVar.f593v = this;
        jVar.f590s = eVar.s(26, 0);
        jVar.f591t = eVar.s(50, 0);
        this.z = jVar;
        f1 f1Var = new f1(getContext(), null);
        this.I = f1Var;
        if (eVar.v(36)) {
            this.f9201v = c6.m(getContext(), eVar, 36);
        }
        if (eVar.v(37)) {
            this.f9202w = v4.d.Z(eVar.q(37, -1), null);
        }
        if (eVar.v(35)) {
            h(eVar.m(35));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = y0.f7923a;
        h0.s(checkableImageButtonA, 2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!eVar.v(51)) {
            if (eVar.v(30)) {
                this.C = c6.m(getContext(), eVar, 30);
            }
            if (eVar.v(31)) {
                this.D = v4.d.Z(eVar.q(31, -1), null);
            }
        }
        if (eVar.v(28)) {
            f(eVar.q(28, 0));
            if (eVar.v(25) && checkableImageButtonA2.getContentDescription() != (charSequenceU = eVar.u(25))) {
                checkableImageButtonA2.setContentDescription(charSequenceU);
            }
            checkableImageButtonA2.setCheckable(eVar.i(24, true));
        } else if (eVar.v(51)) {
            if (eVar.v(52)) {
                this.C = c6.m(getContext(), eVar, 52);
            }
            if (eVar.v(53)) {
                this.D = v4.d.Z(eVar.q(53, -1), null);
            }
            f(eVar.i(51, false) ? 1 : 0);
            CharSequence charSequenceU2 = eVar.u(49);
            if (checkableImageButtonA2.getContentDescription() != charSequenceU2) {
                checkableImageButtonA2.setContentDescription(charSequenceU2);
            }
        }
        int iL = eVar.l(27, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (iL < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (iL != this.E) {
            this.E = iL;
            checkableImageButtonA2.setMinimumWidth(iL);
            checkableImageButtonA2.setMinimumHeight(iL);
            checkableImageButtonA.setMinimumWidth(iL);
            checkableImageButtonA.setMinimumHeight(iL);
        }
        if (eVar.v(29)) {
            ImageView.ScaleType scaleTypeX = v4.d.x(eVar.q(29, -1));
            this.F = scaleTypeX;
            checkableImageButtonA2.setScaleType(scaleTypeX);
            checkableImageButtonA.setScaleType(scaleTypeX);
        }
        f1Var.setVisibility(8);
        f1Var.setId(R.id.textinput_suffix_text);
        f1Var.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        k0.f(f1Var, 1);
        q4.a.z0(f1Var, eVar.s(70, 0));
        if (eVar.v(71)) {
            f1Var.setTextColor(eVar.j(71));
        }
        CharSequence charSequenceU3 = eVar.u(69);
        this.H = TextUtils.isEmpty(charSequenceU3) ? null : charSequenceU3;
        f1Var.setText(charSequenceU3);
        m();
        frameLayout.addView(checkableImageButtonA2);
        addView(f1Var);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.f3469u0.add(nVar);
        if (textInputLayout.f3470v != null) {
            nVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new i.f(5, this));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i9) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i9);
        if (Build.VERSION.SDK_INT <= 22) {
            Context context = checkableImageButton.getContext();
            int iApplyDimension = (int) TypedValue.applyDimension(1, 4, checkableImageButton.getContext().getResources().getDisplayMetrics());
            int[] iArr = q5.d.f7451a;
            checkableImageButton.setBackground(q5.c.b(context, iApplyDimension));
        }
        if (c6.q(getContext())) {
            r2.m.h((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    public final p b() {
        int i9 = this.A;
        androidx.activity.result.j jVar = this.z;
        SparseArray sparseArray = (SparseArray) jVar.f592u;
        p fVar = (p) sparseArray.get(i9);
        if (fVar == null) {
            if (i9 != -1) {
                int i10 = 1;
                if (i9 == 0) {
                    fVar = new f((o) jVar.f593v, i10);
                } else if (i9 == 1) {
                    fVar = new u((o) jVar.f593v, jVar.f591t);
                } else if (i9 == 2) {
                    fVar = new e((o) jVar.f593v);
                } else {
                    if (i9 != 3) {
                        throw new IllegalArgumentException(a2.a.k("Invalid end icon mode: ", i9));
                    }
                    fVar = new l((o) jVar.f593v);
                }
            } else {
                fVar = new f((o) jVar.f593v, 0);
            }
            sparseArray.append(i9, fVar);
        }
        return fVar;
    }

    public final boolean c() {
        return this.f9199t.getVisibility() == 0 && this.f9204y.getVisibility() == 0;
    }

    public final boolean d() {
        return this.f9200u.getVisibility() == 0;
    }

    public final void e(boolean z) {
        boolean z8;
        boolean zIsActivated;
        boolean zIsChecked;
        p pVarB = b();
        boolean zK = pVarB.k();
        CheckableImageButton checkableImageButton = this.f9204y;
        boolean z9 = true;
        if (!zK || (zIsChecked = checkableImageButton.isChecked()) == pVarB.l()) {
            z8 = false;
        } else {
            checkableImageButton.setChecked(!zIsChecked);
            z8 = true;
        }
        if (!(pVarB instanceof l) || (zIsActivated = checkableImageButton.isActivated()) == pVarB.j()) {
            z9 = z8;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z || z9) {
            v4.d.c0(this.f9198s, checkableImageButton, this.C);
        }
    }

    public final void f(int i9) {
        if (this.A == i9) {
            return;
        }
        p pVarB = b();
        s2.d dVar = this.M;
        AccessibilityManager accessibilityManager = this.L;
        if (dVar != null && accessibilityManager != null) {
            s2.c.b(accessibilityManager, dVar);
        }
        this.M = null;
        pVarB.s();
        this.A = i9;
        Iterator it = this.B.iterator();
        if (it.hasNext()) {
            a2.a.v(it.next());
            throw null;
        }
        g(i9 != 0);
        p pVarB2 = b();
        int iD = this.z.f590s;
        if (iD == 0) {
            iD = pVarB2.d();
        }
        Drawable drawableN = iD != 0 ? j7.h.n(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.f9204y;
        checkableImageButton.setImageDrawable(drawableN);
        TextInputLayout textInputLayout = this.f9198s;
        if (drawableN != null) {
            v4.d.b(textInputLayout, checkableImageButton, this.C, this.D);
            v4.d.c0(textInputLayout, checkableImageButton, this.C);
        }
        int iC = pVarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(pVarB2.k());
        if (!pVarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i9);
        }
        pVarB2.r();
        s2.d dVarH = pVarB2.h();
        this.M = dVarH;
        if (dVarH != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = y0.f7923a;
            if (k0.b(this)) {
                s2.c.a(accessibilityManager, this.M);
            }
        }
        View.OnClickListener onClickListenerF = pVarB2.f();
        View.OnLongClickListener onLongClickListener = this.G;
        checkableImageButton.setOnClickListener(onClickListenerF);
        v4.d.j0(checkableImageButton, onLongClickListener);
        EditText editText = this.K;
        if (editText != null) {
            pVarB2.m(editText);
            i(pVarB2);
        }
        v4.d.b(textInputLayout, checkableImageButton, this.C, this.D);
        e(true);
    }

    public final void g(boolean z) {
        if (c() != z) {
            this.f9204y.setVisibility(z ? 0 : 8);
            j();
            l();
            this.f9198s.p();
        }
    }

    public final void h(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f9200u;
        checkableImageButton.setImageDrawable(drawable);
        k();
        v4.d.b(this.f9198s, checkableImageButton, this.f9201v, this.f9202w);
    }

    public final void i(p pVar) {
        if (this.K == null) {
            return;
        }
        if (pVar.e() != null) {
            this.K.setOnFocusChangeListener(pVar.e());
        }
        if (pVar.g() != null) {
            this.f9204y.setOnFocusChangeListener(pVar.g());
        }
    }

    public final void j() {
        this.f9199t.setVisibility((this.f9204y.getVisibility() != 0 || d()) ? 8 : 0);
        setVisibility((c() || d() || ((this.H == null || this.J) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void k() {
        CheckableImageButton checkableImageButton = this.f9200u;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f9198s;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.B.f9231q && textInputLayout.m()) ? 0 : 8);
        j();
        l();
        if (this.A != 0) {
            return;
        }
        textInputLayout.p();
    }

    public final void l() {
        int iE;
        TextInputLayout textInputLayout = this.f9198s;
        if (textInputLayout.f3470v == null) {
            return;
        }
        if (c() || d()) {
            iE = 0;
        } else {
            EditText editText = textInputLayout.f3470v;
            WeakHashMap weakHashMap = y0.f7923a;
            iE = i0.e(editText);
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f3470v.getPaddingTop();
        int paddingBottom = textInputLayout.f3470v.getPaddingBottom();
        WeakHashMap weakHashMap2 = y0.f7923a;
        i0.k(this.I, dimensionPixelSize, paddingTop, iE, paddingBottom);
    }

    public final void m() {
        f1 f1Var = this.I;
        int visibility = f1Var.getVisibility();
        int i9 = (this.H == null || this.J) ? 8 : 0;
        if (visibility != i9) {
            b().p(i9 == 0);
        }
        j();
        f1Var.setVisibility(i9);
        this.f9198s.p();
    }
}
