// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.nezukosamp.game.R;
import com.nezukosamp.game.ui.widgets.DirectInputView;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityGameKeyboardBinding {
    public final ImageButton keyboardButtonNext;
    public final ImageButton keyboardButtonOk;
    public final ImageButton keyboardButtonPrev;
    public final ImageButton keyboardButtonSlash;
    public final DirectInputView keyboardInput;
    public final LinearLayout keyboardInputLayout;
    public final RelativeLayout keyboardLayout;
    private final RelativeLayout rootView;

    private ActivityGameKeyboardBinding(RelativeLayout relativeLayout, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, DirectInputView directInputView, LinearLayout linearLayout, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.keyboardButtonNext = imageButton;
        this.keyboardButtonOk = imageButton2;
        this.keyboardButtonPrev = imageButton3;
        this.keyboardButtonSlash = imageButton4;
        this.keyboardInput = directInputView;
        this.keyboardInputLayout = linearLayout;
        this.keyboardLayout = relativeLayout2;
    }

    public static ActivityGameKeyboardBinding bind(View view) {
        int i9 = R.id.keyboard_button_next;
        ImageButton imageButton = (ImageButton) l.h(view, i9);
        if (imageButton != null) {
            i9 = R.id.keyboard_button_ok;
            ImageButton imageButton2 = (ImageButton) l.h(view, i9);
            if (imageButton2 != null) {
                i9 = R.id.keyboard_button_prev;
                ImageButton imageButton3 = (ImageButton) l.h(view, i9);
                if (imageButton3 != null) {
                    i9 = R.id.keyboard_button_slash;
                    ImageButton imageButton4 = (ImageButton) l.h(view, i9);
                    if (imageButton4 != null) {
                        i9 = R.id.keyboard_input;
                        DirectInputView directInputView = (DirectInputView) l.h(view, i9);
                        if (directInputView != null) {
                            i9 = R.id.keyboard_input_layout;
                            LinearLayout linearLayout = (LinearLayout) l.h(view, i9);
                            if (linearLayout != null) {
                                RelativeLayout relativeLayout = (RelativeLayout) view;
                                return new ActivityGameKeyboardBinding(relativeLayout, imageButton, imageButton2, imageButton3, imageButton4, directInputView, linearLayout, relativeLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static ActivityGameKeyboardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGameKeyboardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_game_keyboard, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
