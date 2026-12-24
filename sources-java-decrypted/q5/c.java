package q5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import com.nezukosamp.game.R;
import i2.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static Drawable b(Context context, int i9) {
        ColorStateList colorStateListC;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setShape(1);
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) gradientDrawable, i9, i9, i9, i9);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(0);
        TypedValue typedValueF0 = v4.d.f0(context, R.attr.colorControlHighlight);
        if (typedValueF0 != null) {
            int i10 = typedValueF0.resourceId;
            colorStateListC = i10 != 0 ? h.c(context, i10) : ColorStateList.valueOf(typedValueF0.data);
        } else {
            colorStateListC = null;
        }
        if (colorStateListC != null) {
            colorStateListValueOf = colorStateListC;
        }
        return new RippleDrawable(colorStateListValueOf, null, insetDrawable);
    }
}
