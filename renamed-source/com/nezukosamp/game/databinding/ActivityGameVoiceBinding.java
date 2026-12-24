// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityGameVoiceBinding {
    public final Guideline guideline;
    private final ConstraintLayout rootView;
    public final ImageButton voiceButton;
    public final ConstraintLayout voiceLayout;

    private ActivityGameVoiceBinding(ConstraintLayout constraintLayout, Guideline guideline, ImageButton imageButton, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.guideline = guideline;
        this.voiceButton = imageButton;
        this.voiceLayout = constraintLayout2;
    }

    public static ActivityGameVoiceBinding bind(View view) {
        int i9 = R.id.guideline;
        Guideline guideline = (Guideline) l.h(view, i9);
        if (guideline != null) {
            i9 = R.id.voice_button;
            ImageButton imageButton = (ImageButton) l.h(view, i9);
            if (imageButton != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new ActivityGameVoiceBinding(constraintLayout, guideline, imageButton, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static ActivityGameVoiceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGameVoiceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_game_voice, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
