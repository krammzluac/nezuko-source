package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import j.f1;
import v4.d;
import w4.c6;
import w5.a;

/* JADX INFO: loaded from: classes.dex */
public class MaterialTextView extends f1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialTextView(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.textViewStyle, 0), attributeSet, R.attr.textViewStyle);
        Context context2 = getContext();
        if (d.g0(context2, com.nezukosamp.game.R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = y4.a.f10841w;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
            int[] iArr2 = {1, 2};
            int iN = -1;
            for (int i9 = 0; i9 < 2 && iN < 0; i9++) {
                iN = c6.n(context2, typedArrayObtainStyledAttributes, iArr2[i9], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iN != -1) {
                return;
            }
            TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
            typedArrayObtainStyledAttributes2.recycle();
            if (resourceId != -1) {
                TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, y4.a.f10840v);
                Context context3 = getContext();
                int[] iArr3 = {1, 2};
                int iN2 = -1;
                for (int i10 = 0; i10 < 2 && iN2 < 0; i10++) {
                    iN2 = c6.n(context3, typedArrayObtainStyledAttributes3, iArr3[i10], -1);
                }
                typedArrayObtainStyledAttributes3.recycle();
                if (iN2 >= 0) {
                    setLineHeight(iN2);
                }
            }
        }
    }

    @Override // j.f1, android.widget.TextView
    public final void setTextAppearance(Context context, int i9) {
        super.setTextAppearance(context, i9);
        if (d.g0(context, com.nezukosamp.game.R.attr.textAppearanceLineHeightEnabled, true)) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i9, y4.a.f10840v);
            Context context2 = getContext();
            int[] iArr = {1, 2};
            int iN = -1;
            for (int i10 = 0; i10 < 2 && iN < 0; i10++) {
                iN = c6.n(context2, typedArrayObtainStyledAttributes, iArr[i10], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iN >= 0) {
                setLineHeight(iN);
            }
        }
    }
}
