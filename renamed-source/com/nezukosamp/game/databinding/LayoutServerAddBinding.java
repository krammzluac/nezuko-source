// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.button.MaterialButton;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.divider.MaterialDivider;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textfield.TextInputEditText;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textfield.TextInputLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutServerAddBinding {
    public final MaterialButton addServer;
    public final MaterialTextView addServerTitle;
    public final TextInputLayout addressInput;
    public final TextInputEditText addressInputText;
    public final MaterialDivider divider;
    private final ConstraintLayout rootView;

    private LayoutServerAddBinding(ConstraintLayout constraintLayout, MaterialButton materialButton, MaterialTextView materialTextView, TextInputLayout textInputLayout, TextInputEditText textInputEditText, MaterialDivider materialDivider) {
        this.rootView = constraintLayout;
        this.addServer = materialButton;
        this.addServerTitle = materialTextView;
        this.addressInput = textInputLayout;
        this.addressInputText = textInputEditText;
        this.divider = materialDivider;
    }

    public static LayoutServerAddBinding bind(View view) {
        int i9 = R.id.add_server;
        MaterialButton materialButton = (MaterialButton) l.h(view, i9);
        if (materialButton != null) {
            i9 = R.id.add_server_title;
            MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
            if (materialTextView != null) {
                i9 = R.id.address_input;
                TextInputLayout textInputLayout = (TextInputLayout) l.h(view, i9);
                if (textInputLayout != null) {
                    i9 = R.id.address_input_text;
                    TextInputEditText textInputEditText = (TextInputEditText) l.h(view, i9);
                    if (textInputEditText != null) {
                        i9 = R.id.divider;
                        MaterialDivider materialDivider = (MaterialDivider) l.h(view, i9);
                        if (materialDivider != null) {
                            return new LayoutServerAddBinding((ConstraintLayout) view, materialButton, materialTextView, textInputLayout, textInputEditText, materialDivider);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static LayoutServerAddBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutServerAddBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_server_add, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
