package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.g0;
import androidx.recyclerview.widget.h1;
import com.nezukosamp.game.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends g0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final m f3324s;

    public a0(m mVar) {
        this.f3324s = mVar;
    }

    @Override // androidx.recyclerview.widget.g0
    public final int getItemCount() {
        return this.f3324s.f3352o0.f3330x;
    }

    @Override // androidx.recyclerview.widget.g0
    public final void onBindViewHolder(h1 h1Var, int i9) {
        z zVar = (z) h1Var;
        m mVar = this.f3324s;
        int i10 = mVar.f3352o0.f3325s.f3368u + i9;
        zVar.f3387a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i10)));
        TextView textView = zVar.f3387a;
        Context context = textView.getContext();
        textView.setContentDescription(y.c().get(1) == i10 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i10)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i10)));
        d dVar = mVar.f3355r0;
        if (y.c().get(1) == i10) {
            j.r rVar = dVar.f3333b;
        } else {
            j.r rVar2 = dVar.f3332a;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.g0
    public final h1 onCreateViewHolder(ViewGroup viewGroup, int i9) {
        return new z((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
