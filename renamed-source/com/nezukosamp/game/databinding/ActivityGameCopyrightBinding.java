// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityGameCopyrightBinding {
    public final MaterialTextView ahahaha;
    public final MaterialTextView ahahaha2;
    public final RelativeLayout copyrightLayout;
    private final RelativeLayout rootView;

    private ActivityGameCopyrightBinding(RelativeLayout relativeLayout, MaterialTextView materialTextView, MaterialTextView materialTextView2, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.ahahaha = materialTextView;
        this.ahahaha2 = materialTextView2;
        this.copyrightLayout = relativeLayout2;
    }

    public static ActivityGameCopyrightBinding bind(View view) {
        int i9 = R.id.ahahaha;
        MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
        if (materialTextView != null) {
            i9 = R.id.ahahaha2;
            MaterialTextView materialTextView2 = (MaterialTextView) l.h(view, i9);
            if (materialTextView2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                return new ActivityGameCopyrightBinding(relativeLayout, materialTextView, materialTextView2, relativeLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static ActivityGameCopyrightBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGameCopyrightBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_game_copyright, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
