package com.google.android.material.datepicker;

import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h1;
import com.nezukosamp.game.R;
import java.util.WeakHashMap;
import r2.d0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class u extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f3380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MaterialCalendarGridView f3381b;

    public u(LinearLayout linearLayout, boolean z) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.f3380a = textView;
        WeakHashMap weakHashMap = y0.f7923a;
        new d0(R.id.tag_accessibility_heading, 3).b(textView, Boolean.TRUE);
        this.f3381b = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (z) {
            return;
        }
        textView.setVisibility(8);
    }
}
