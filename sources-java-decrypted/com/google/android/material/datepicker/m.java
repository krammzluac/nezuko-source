package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e0;
import androidx.recyclerview.widget.k1;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class m<S> extends w {

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final /* synthetic */ int f3350y0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f3351n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public c f3352o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public r f3353p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f3354q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public d f3355r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public RecyclerView f3356s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public RecyclerView f3357t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public View f3358u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public View f3359v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public View f3360w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public View f3361x0;

    public final void I(r rVar) {
        RecyclerView recyclerView;
        h hVar;
        v vVar = (v) this.f3357t0.getAdapter();
        int iD = vVar.f3382s.f3325s.d(rVar);
        int iD2 = iD - vVar.f3382s.f3325s.d(this.f3353p0);
        boolean z = Math.abs(iD2) > 3;
        boolean z8 = iD2 > 0;
        this.f3353p0 = rVar;
        if (z && z8) {
            this.f3357t0.b0(iD - 3);
            recyclerView = this.f3357t0;
            hVar = new h(this, iD);
        } else if (z) {
            this.f3357t0.b0(iD + 3);
            recyclerView = this.f3357t0;
            hVar = new h(this, iD);
        } else {
            recyclerView = this.f3357t0;
            hVar = new h(this, iD);
        }
        recyclerView.post(hVar);
    }

    public final void J(int i9) {
        this.f3354q0 = i9;
        if (i9 == 2) {
            this.f3356s0.getLayoutManager().k0(this.f3353p0.f3368u - ((a0) this.f3356s0.getAdapter()).f3324s.f3352o0.f3325s.f3368u);
            this.f3360w0.setVisibility(0);
            this.f3361x0.setVisibility(8);
            this.f3358u0.setVisibility(8);
            this.f3359v0.setVisibility(8);
            return;
        }
        if (i9 == 1) {
            this.f3360w0.setVisibility(8);
            this.f3361x0.setVisibility(0);
            this.f3358u0.setVisibility(0);
            this.f3359v0.setVisibility(0);
            I(this.f3353p0);
        }
    }

    @Override // androidx.fragment.app.r
    public final void o(Bundle bundle) {
        super.o(bundle);
        if (bundle == null) {
            bundle = this.f1464x;
        }
        this.f3351n0 = bundle.getInt("THEME_RES_ID_KEY");
        a2.a.s(bundle.getParcelable("GRID_SELECTOR_KEY"));
        this.f3352o0 = (c) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        a2.a.s(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.f3353p0 = (r) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.r
    public final View p(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i9;
        int i10;
        e0 e0Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(e(), this.f3351n0);
        this.f3355r0 = new d(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        r rVar = this.f3352o0.f3325s;
        int i11 = 1;
        int i12 = 0;
        if (p.N(contextThemeWrapper, R.attr.windowFullscreen)) {
            i9 = com.nezukosamp.game.R.layout.mtrl_calendar_vertical;
            i10 = 1;
        } else {
            i9 = com.nezukosamp.game.R.layout.mtrl_calendar_horizontal;
            i10 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i9, viewGroup, false);
        Resources resources = C().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.nezukosamp.game.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.nezukosamp.game.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.nezukosamp.game.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.nezukosamp.game.R.dimen.mtrl_calendar_days_of_week_height);
        int i13 = s.f3373v;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.nezukosamp.game.R.dimen.mtrl_calendar_month_vertical_padding) * (i13 - 1)) + (resources.getDimensionPixelSize(com.nezukosamp.game.R.dimen.mtrl_calendar_day_height) * i13) + resources.getDimensionPixelOffset(com.nezukosamp.game.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.nezukosamp.game.R.id.mtrl_calendar_days_of_week);
        y0.p(gridView, new i(this, i12));
        int i14 = this.f3352o0.f3329w;
        gridView.setAdapter((ListAdapter) (i14 > 0 ? new f(i14) : new f()));
        gridView.setNumColumns(rVar.f3369v);
        gridView.setEnabled(false);
        this.f3357t0 = (RecyclerView) viewInflate.findViewById(com.nezukosamp.game.R.id.mtrl_calendar_months);
        e();
        this.f3357t0.setLayoutManager(new j(this, i10, i10));
        this.f3357t0.setTag("MONTHS_VIEW_GROUP_TAG");
        v vVar = new v(contextThemeWrapper, this.f3352o0, new y3.z(17, this));
        this.f3357t0.setAdapter(vVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.nezukosamp.game.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) viewInflate.findViewById(com.nezukosamp.game.R.id.mtrl_calendar_year_selector_frame);
        this.f3356s0 = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.f3356s0.setLayoutManager(new GridLayoutManager(integer));
            this.f3356s0.setAdapter(new a0(this));
            this.f3356s0.g(new k(this));
        }
        if (viewInflate.findViewById(com.nezukosamp.game.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.nezukosamp.game.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            int i15 = 2;
            y0.p(materialButton, new i(this, i15));
            View viewFindViewById = viewInflate.findViewById(com.nezukosamp.game.R.id.month_navigation_previous);
            this.f3358u0 = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.nezukosamp.game.R.id.month_navigation_next);
            this.f3359v0 = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f3360w0 = viewInflate.findViewById(com.nezukosamp.game.R.id.mtrl_calendar_year_selector_frame);
            this.f3361x0 = viewInflate.findViewById(com.nezukosamp.game.R.id.mtrl_calendar_day_selector_frame);
            J(1);
            materialButton.setText(this.f3353p0.c());
            this.f3357t0.h(new l(this, vVar, materialButton));
            materialButton.setOnClickListener(new d.d(i15, this));
            this.f3359v0.setOnClickListener(new g(this, vVar, i11));
            this.f3358u0.setOnClickListener(new g(this, vVar, i12));
        }
        if (!p.N(contextThemeWrapper, R.attr.windowFullscreen) && (recyclerView2 = (e0Var = new e0()).f1725a) != (recyclerView = this.f3357t0)) {
            k1 k1Var = e0Var.f1726b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.f1663y0;
                if (arrayList != null) {
                    arrayList.remove(k1Var);
                }
                e0Var.f1725a.setOnFlingListener(null);
            }
            e0Var.f1725a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                e0Var.f1725a.h(k1Var);
                e0Var.f1725a.setOnFlingListener(e0Var);
                new Scroller(e0Var.f1725a.getContext(), new DecelerateInterpolator());
                e0Var.f();
            }
        }
        this.f3357t0.b0(vVar.f3382s.f3325s.d(this.f3353p0));
        y0.p(this.f3357t0, new i(this, i11));
        return viewInflate;
    }

    @Override // androidx.fragment.app.r
    public final void v(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f3351n0);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f3352o0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f3353p0);
    }
}
