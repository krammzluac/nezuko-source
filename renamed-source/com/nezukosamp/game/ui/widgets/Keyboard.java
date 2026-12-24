// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets;

import android.app.Activity;
import com.nvidia.devtech.NvEventQueueActivity;

/* JADX INFO: loaded from: classes.dex */
public class Keyboard {
    private final Activity activity;
    private final Listener listener;
    private boolean visible = false;

    public interface Listener {
        void _keyboardSend(String str);

        void _sendDirectInput(String str, int i9);
    }

    public Keyboard(Activity activity, Listener listener) {
        this.activity = activity;
        this.listener = listener;
        show(false);
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void onHeightChanged(int i9) {
    }

    public void show(boolean z) {
        this.visible = z;
        Activity activity = this.activity;
        if (activity instanceof NvEventQueueActivity) {
            ((NvEventQueueActivity) activity).showSoftwareKeyboard(z);
            try {
                ((NvEventQueueActivity) this.activity).setSoftKeyboardActive(z);
            } catch (UnsatisfiedLinkError unused) {
            }
        }
    }
}
