package androidx.compose.ui.platform;

import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class w0 implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f1133a;

    public w0(ViewConfiguration viewConfiguration) {
        this.f1133a = viewConfiguration;
    }

    @Override // androidx.compose.ui.platform.h2
    public final float a() {
        return this.f1133a.getScaledTouchSlop();
    }

    @Override // androidx.compose.ui.platform.h2
    public final long b() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // androidx.compose.ui.platform.h2
    public final void c() {
    }

    @Override // androidx.compose.ui.platform.h2
    public final long d() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // androidx.compose.ui.platform.h2
    public final long e() {
        float f9 = 48;
        return s4.h.c(f9, f9);
    }
}
