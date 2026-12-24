package androidx.compose.ui.platform;

import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static final void a(AccessibilityEvent accessibilityEvent, int i9, int i10) {
        v4.d.m(accessibilityEvent, "event");
        accessibilityEvent.setScrollDeltaX(i9);
        accessibilityEvent.setScrollDeltaY(i10);
    }
}
