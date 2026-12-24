package r2;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class j2 extends v1.u {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Window f7861w;

    public j2(Window window, View view) {
        this.f7861w = window;
    }

    public final void m(int i9) {
        View decorView = this.f7861w.getDecorView();
        decorView.setSystemUiVisibility(i9 | decorView.getSystemUiVisibility());
    }

    public final void n(int i9) {
        View decorView = this.f7861w.getDecorView();
        decorView.setSystemUiVisibility((~i9) & decorView.getSystemUiVisibility());
    }
}
