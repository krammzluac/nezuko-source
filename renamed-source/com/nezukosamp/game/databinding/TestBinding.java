// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class TestBinding {
    private final ConstraintLayout rootView;

    private TestBinding(ConstraintLayout constraintLayout) {
        this.rootView = constraintLayout;
    }

    public static TestBinding bind(View view) {
        if (view != null) {
            return new TestBinding((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static TestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.test, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
