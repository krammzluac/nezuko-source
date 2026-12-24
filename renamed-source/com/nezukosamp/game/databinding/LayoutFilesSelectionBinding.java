// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.button.MaterialButton;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.divider.MaterialDivider;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutFilesSelectionBinding {
    public final MaterialDivider divider;
    public final MaterialButton fullButton;
    public final MaterialTextView gameFilesSelection;
    public final MaterialButton liteButton;
    private final ConstraintLayout rootView;

    private LayoutFilesSelectionBinding(ConstraintLayout constraintLayout, MaterialDivider materialDivider, MaterialButton materialButton, MaterialTextView materialTextView, MaterialButton materialButton2) {
        this.rootView = constraintLayout;
        this.divider = materialDivider;
        this.fullButton = materialButton;
        this.gameFilesSelection = materialTextView;
        this.liteButton = materialButton2;
    }

    public static LayoutFilesSelectionBinding bind(View view) {
        int i9 = R.id.divider;
        MaterialDivider materialDivider = (MaterialDivider) l.h(view, i9);
        if (materialDivider != null) {
            i9 = R.id.full_button;
            MaterialButton materialButton = (MaterialButton) l.h(view, i9);
            if (materialButton != null) {
                i9 = R.id.game_files_selection;
                MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
                if (materialTextView != null) {
                    i9 = R.id.lite_button;
                    MaterialButton materialButton2 = (MaterialButton) l.h(view, i9);
                    if (materialButton2 != null) {
                        return new LayoutFilesSelectionBinding((ConstraintLayout) view, materialDivider, materialButton, materialTextView, materialButton2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static LayoutFilesSelectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutFilesSelectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_files_selection, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
