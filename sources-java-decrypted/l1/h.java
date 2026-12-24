package l1;

import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final void a(Paint paint, CharSequence charSequence, int i9, int i10, Rect rect) {
        v4.d.m(paint, "paint");
        v4.d.m(charSequence, "text");
        v4.d.m(rect, "rect");
        paint.getTextBounds(charSequence, i9, i10, rect);
    }
}
