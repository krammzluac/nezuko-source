package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.nezukosamp.game.R;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j.r f3332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j.r f3333b;

    public d(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(v4.d.h0(R.attr.materialCalendarStyle, context, m.class.getCanonicalName()).data, y4.a.f10832n);
        j.r.b(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        j.r.b(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
        j.r.b(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        j.r.b(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        ColorStateList colorStateListL = c6.l(context, typedArrayObtainStyledAttributes, 6);
        this.f3332a = j.r.b(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        j.r.b(context, typedArrayObtainStyledAttributes.getResourceId(7, 0));
        this.f3333b = j.r.b(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        new Paint().setColor(colorStateListL.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
