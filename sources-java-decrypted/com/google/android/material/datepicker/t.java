package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class t implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f3378s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ v f3379t;

    public t(v vVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f3379t = vVar;
        this.f3378s = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j5) {
        MaterialCalendarGridView materialCalendarGridView = this.f3378s;
        s sVarA = materialCalendarGridView.a();
        if (i9 < sVarA.a() || i9 > sVarA.c()) {
            return;
        }
        y3.z zVar = this.f3379t.f3383t;
        long jLongValue = materialCalendarGridView.a().getItem(i9).longValue();
        Object obj = zVar.f10818t;
        if (jLongValue < ((e) ((m) obj).f3352o0.f3327u).f3334s) {
            return;
        }
        ((m) obj).getClass();
        throw null;
    }
}
