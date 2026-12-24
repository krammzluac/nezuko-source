package s0;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f8396a = new q();

    public final void a(Canvas canvas, boolean z) {
        v4.d.m(canvas, "canvas");
        if (z) {
            canvas.enableZ();
        } else {
            canvas.disableZ();
        }
    }
}
