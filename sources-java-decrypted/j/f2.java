package j;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public abstract class f2 {
    public static int a(PopupWindow popupWindow, View view, int i9, boolean z) {
        return popupWindow.getMaxAvailableHeight(view, i9, z);
    }
}
