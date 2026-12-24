package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import com.nezukosamp.game.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import r2.j2;
import r2.k0;
import r2.k2;
import r2.l1;
import r2.l2;
import r2.m1;
import r2.m2;
import r2.n0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class p<S> extends androidx.fragment.app.m {
    public final LinkedHashSet C0;
    public final LinkedHashSet D0;
    public int E0;
    public w F0;
    public c G0;
    public m H0;
    public int I0;
    public CharSequence J0;
    public boolean K0;
    public int L0;
    public int M0;
    public CharSequence N0;
    public int O0;
    public CharSequence P0;
    public TextView Q0;
    public CheckableImageButton R0;
    public s5.g S0;
    public Button T0;
    public boolean U0;
    public CharSequence V0;
    public CharSequence W0;

    public p() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.C0 = new LinkedHashSet();
        this.D0 = new LinkedHashSet();
    }

    public static int M(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarC = y.c();
        calendarC.set(5, 1);
        Calendar calendarB = y.b(calendarC);
        calendarB.get(2);
        calendarB.get(1);
        int maximum = calendarB.getMaximum(7);
        calendarB.getActualMaximum(5);
        calendarB.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean N(Context context, int i9) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(v4.d.h0(R.attr.materialCalendarStyle, context, m.class.getCanonicalName()).data, new int[]{i9});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    @Override // androidx.fragment.app.m
    public final Dialog J() {
        Context contextC = C();
        C();
        int i9 = this.E0;
        if (i9 == 0) {
            L();
            throw null;
        }
        Dialog dialog = new Dialog(contextC, i9);
        Context context = dialog.getContext();
        this.K0 = N(context, android.R.attr.windowFullscreen);
        int i10 = v4.d.h0(R.attr.colorSurface, context, p.class.getCanonicalName()).data;
        s5.g gVar = new s5.g(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        this.S0 = gVar;
        gVar.j(context);
        this.S0.m(ColorStateList.valueOf(i10));
        s5.g gVar2 = this.S0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = y0.f7923a;
        gVar2.l(n0.i(decorView));
        return dialog;
    }

    public final void L() {
        a2.a.s(this.f1464x.getParcelable("DATE_SELECTOR_KEY"));
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.r
    public final void o(Bundle bundle) {
        super.o(bundle);
        if (bundle == null) {
            bundle = this.f1464x;
        }
        this.E0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        a2.a.s(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.G0 = (c) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        a2.a.s(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.I0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.J0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.L0 = bundle.getInt("INPUT_MODE_KEY");
        this.M0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.N0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.O0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.P0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        CharSequence text = this.J0;
        if (text == null) {
            text = C().getResources().getText(this.I0);
        }
        this.V0 = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.W0 = text;
    }

    @Override // androidx.fragment.app.m, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.C0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.m, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.D0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.X;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.r
    public final View p(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindViewById;
        LinearLayout.LayoutParams layoutParams;
        View viewInflate = layoutInflater.inflate(this.K0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.K0) {
            viewFindViewById = viewInflate.findViewById(R.id.mtrl_calendar_frame);
            layoutParams = new LinearLayout.LayoutParams(M(context), -2);
        } else {
            viewFindViewById = viewInflate.findViewById(R.id.mtrl_calendar_main_pane);
            layoutParams = new LinearLayout.LayoutParams(M(context), -1);
        }
        viewFindViewById.setLayoutParams(layoutParams);
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = y0.f7923a;
        k0.f(textView, 1);
        this.R0 = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.Q0 = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.R0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.R0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, j7.h.n(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], j7.h.n(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.R0.setChecked(this.L0 != 0);
        y0.p(this.R0, null);
        CheckableImageButton checkableImageButton2 = this.R0;
        this.R0.setContentDescription(checkableImageButton2.getContext().getString(checkableImageButton2.isChecked() ? R.string.mtrl_picker_toggle_to_calendar_input_mode : R.string.mtrl_picker_toggle_to_text_input_mode));
        this.R0.setOnClickListener(new o(this));
        this.T0 = (Button) viewInflate.findViewById(R.id.confirm_button);
        L();
        throw null;
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.r
    public final void v(Bundle bundle) {
        super.v(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.E0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        c cVar = this.G0;
        a aVar = new a();
        int i9 = a.f3322b;
        int i10 = a.f3322b;
        long j5 = cVar.f3325s.f3371x;
        long j9 = cVar.f3326t.f3371x;
        aVar.f3323a = Long.valueOf(cVar.f3328v.f3371x);
        int i11 = cVar.f3329w;
        m mVar = this.H0;
        r rVar = mVar == null ? null : mVar.f3353p0;
        if (rVar != null) {
            aVar.f3323a = Long.valueOf(rVar.f3371x);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", cVar.f3327u);
        r rVarB = r.b(j5);
        r rVarB2 = r.b(j9);
        b bVar = (b) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l9 = aVar.f3323a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new c(rVarB, rVarB2, bVar, l9 == null ? null : r.b(l9.longValue()), i11));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.I0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.J0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.M0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.N0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.O0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.P0);
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.r
    public final void w() {
        w qVar;
        v1.u k2Var;
        v1.u m2Var;
        v1.u k2Var2;
        v1.u m2Var2;
        super.w();
        Window window = K().getWindow();
        if (this.K0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.S0);
            if (!this.U0) {
                View viewFindViewById = D().findViewById(R.id.fullscreen_header);
                Integer numValueOf = viewFindViewById.getBackground() instanceof ColorDrawable ? Integer.valueOf(((ColorDrawable) viewFindViewById.getBackground()).getColor()) : null;
                int i9 = Build.VERSION.SDK_INT;
                boolean z = false;
                boolean z8 = numValueOf == null || numValueOf.intValue() == 0;
                int iZ = i8.d.z(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z8) {
                    numValueOf = Integer.valueOf(iZ);
                }
                Integer numValueOf2 = Integer.valueOf(iZ);
                if (i9 >= 30) {
                    m1.a(window, false);
                } else {
                    l1.a(window, false);
                }
                int iE = i9 < 23 ? k2.a.e(i8.d.z(window.getContext(), android.R.attr.statusBarColor, -16777216), 128) : 0;
                int iE2 = i9 < 27 ? k2.a.e(i8.d.z(window.getContext(), android.R.attr.navigationBarColor, -16777216), 128) : 0;
                window.setStatusBarColor(iE);
                window.setNavigationBarColor(iE2);
                boolean z9 = i8.d.G(iE) || (iE == 0 && i8.d.G(numValueOf.intValue()));
                View decorView = window.getDecorView();
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 30) {
                    m2Var = new m2(window);
                } else {
                    if (i10 >= 26) {
                        k2Var = new l2(window, decorView);
                    } else {
                        k2Var = i10 >= 23 ? new k2(window, decorView) : new j2(window, decorView);
                    }
                    m2Var = k2Var;
                }
                m2Var.i(z9);
                boolean zG = i8.d.G(numValueOf2.intValue());
                if (i8.d.G(iE2) || (iE2 == 0 && zG)) {
                    z = true;
                }
                View decorView2 = window.getDecorView();
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 30) {
                    m2Var2 = new m2(window);
                } else {
                    if (i11 >= 26) {
                        k2Var2 = new l2(window, decorView2);
                    } else {
                        k2Var2 = i11 >= 23 ? new k2(window, decorView2) : new j2(window, decorView2);
                    }
                    m2Var2 = k2Var2;
                }
                m2Var2.g(z);
                int paddingTop = viewFindViewById.getPaddingTop();
                int i12 = viewFindViewById.getLayoutParams().height;
                androidx.activity.result.j jVar = new androidx.activity.result.j();
                jVar.f593v = this;
                jVar.f590s = i12;
                jVar.f592u = viewFindViewById;
                jVar.f591t = paddingTop;
                WeakHashMap weakHashMap = y0.f7923a;
                n0.u(viewFindViewById, jVar);
                this.U0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = C().getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.S0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new i5.a(K(), rect));
        }
        C();
        int i13 = this.E0;
        if (i13 == 0) {
            L();
            throw null;
        }
        L();
        c cVar = this.G0;
        m mVar = new m();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i13);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", cVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", cVar.f3328v);
        mVar.G(bundle);
        this.H0 = mVar;
        boolean zIsChecked = this.R0.isChecked();
        if (zIsChecked) {
            L();
            c cVar2 = this.G0;
            qVar = new q();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i13);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", cVar2);
            qVar.G(bundle2);
        } else {
            qVar = this.H0;
        }
        this.F0 = qVar;
        this.Q0.setText((zIsChecked && C().getResources().getConfiguration().orientation == 2) ? this.W0 : this.V0);
        L();
        e();
        throw null;
    }

    @Override // androidx.fragment.app.m, androidx.fragment.app.r
    public final void x() {
        this.F0.f3385m0.clear();
        super.x();
    }
}
