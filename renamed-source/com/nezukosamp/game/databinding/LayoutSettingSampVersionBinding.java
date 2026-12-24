// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutSettingSampVersionBinding {
    private final MaterialTextView rootView;

    private LayoutSettingSampVersionBinding(MaterialTextView materialTextView) {
        this.rootView = materialTextView;
    }

    public static LayoutSettingSampVersionBinding bind(View view) {
        if (view != null) {
            return new LayoutSettingSampVersionBinding((MaterialTextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static LayoutSettingSampVersionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutSettingSampVersionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_setting_samp_version, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MaterialTextView getRoot() {
        return this.rootView;
    }
}
