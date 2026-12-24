package j2;

import android.content.res.ColorStateList;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static int a(Resources resources, int i9, Resources.Theme theme) {
        return resources.getColor(i9, theme);
    }

    public static ColorStateList b(Resources resources, int i9, Resources.Theme theme) {
        return resources.getColorStateList(i9, theme);
    }
}
