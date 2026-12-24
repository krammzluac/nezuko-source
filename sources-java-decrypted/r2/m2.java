package r2;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public final class m2 extends v1.u {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final WindowInsetsController f7865w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Window f7866x;

    public m2(Window window) {
        this.f7865w = window.getInsetsController();
        this.f7866x = window;
    }

    @Override // v1.u
    public final void g(boolean z) {
        Window window = this.f7866x;
        WindowInsetsController windowInsetsController = this.f7865w;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            windowInsetsController.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        windowInsetsController.setSystemBarsAppearance(0, 16);
    }

    @Override // v1.u
    public final void i(boolean z) {
        Window window = this.f7866x;
        WindowInsetsController windowInsetsController = this.f7865w;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        windowInsetsController.setSystemBarsAppearance(0, 8);
    }
}
