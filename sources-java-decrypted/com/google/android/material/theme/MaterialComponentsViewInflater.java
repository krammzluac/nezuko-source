package com.google.android.material.theme;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textview.MaterialTextView;
import com.nezukosamp.game.R;
import d.f0;
import g5.b;
import j.f1;
import j.h0;
import j.q;
import j.s;
import j.t;
import m5.k;
import o5.a;
import v2.c;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends f0 {
    @Override // d.f0
    public final q a(Context context, AttributeSet attributeSet) {
        return new MaterialAutoCompleteTextView(context, attributeSet);
    }

    @Override // d.f0
    public final s b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // d.f0
    public final t c(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // d.f0
    public final h0 d(Context context, AttributeSet attributeSet) {
        a aVar = new a(w5.a.a(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = aVar.getContext();
        TypedArray typedArrayE = k.e(context2, attributeSet, y4.a.f10837s, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayE.hasValue(0)) {
            c.c(aVar, c6.l(context2, typedArrayE, 0));
        }
        aVar.f6865x = typedArrayE.getBoolean(1, false);
        typedArrayE.recycle();
        return aVar;
    }

    @Override // d.f0
    public final f1 e(Context context, AttributeSet attributeSet) {
        return new MaterialTextView(context, attributeSet);
    }
}
