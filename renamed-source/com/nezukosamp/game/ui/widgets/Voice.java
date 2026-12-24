// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public class Voice {
    private final Listener listener;
    private final ImageButton voice_button;
    private final ConstraintLayout voice_layout;
    private boolean voice_pressed = false;

    public interface Listener {
        void _voicePressed();
    }

    public Voice(Activity activity, Listener listener) {
        this.listener = listener;
        ConstraintLayout constraintLayout = (ConstraintLayout) activity.getLayoutInflater().inflate(R.layout.activity_game_voice, (ViewGroup) null);
        this.voice_layout = constraintLayout;
        activity.addContentView(constraintLayout, new androidx.constraintlayout.widget.ConstraintLayout_LayoutParams(-1, -1));
        ImageButton imageButton = (ImageButton) constraintLayout.findViewById(R.id.voice_button);
        this.voice_button = imageButton;
        imageButton.setOnClickListener(new v5.b(5, this));
        show(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        this.listener._voicePressed();
    }

    public boolean isVisible() {
        return this.voice_layout.getVisibility() == 0;
    }

    public void setRecording(boolean z) {
        this.voice_pressed = z;
        this.voice_button.setColorFilter(z ? -65536 : -16777216);
    }

    public void show(boolean z) {
        this.voice_layout.setVisibility(z ? 0 : 8);
        if (z) {
            return;
        }
        this.voice_pressed = false;
        this.voice_button.setColorFilter(-16777216);
    }
}
