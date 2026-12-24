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
public final class LayoutServerInfoBinding {
    public final MaterialButton connectButton;
    public final MaterialButton deleteButton;
    public final MaterialDivider divider;
    public final TextInputLayout nicknameInput;
    public final TextInputEditText nicknameInputText;
    public final TextInputLayout passwordInput;
    public final TextInputEditText passwordInputText;
    private final ConstraintLayout rootView;
    public final MaterialTextView serverAddress;
    public final MaterialTextView serverGamemode;
    public final MaterialTextView serverLanguage;
    public final MaterialTextView serverName;
    public final MaterialTextView serverPlayers;

    private LayoutServerInfoBinding(ConstraintLayout constraintLayout, MaterialButton materialButton, MaterialButton materialButton2, MaterialDivider materialDivider, TextInputLayout textInputLayout, TextInputEditText textInputEditText, TextInputLayout textInputLayout2, TextInputEditText textInputEditText2, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialTextView materialTextView4, MaterialTextView materialTextView5) {
        this.rootView = constraintLayout;
        this.connectButton = materialButton;
        this.deleteButton = materialButton2;
        this.divider = materialDivider;
        this.nicknameInput = textInputLayout;
        this.nicknameInputText = textInputEditText;
        this.passwordInput = textInputLayout2;
        this.passwordInputText = textInputEditText2;
        this.serverAddress = materialTextView;
        this.serverGamemode = materialTextView2;
        this.serverLanguage = materialTextView3;
        this.serverName = materialTextView4;
        this.serverPlayers = materialTextView5;
    }

    public static LayoutServerInfoBinding bind(View view) {
        int i9 = R.id.connect_button;
        MaterialButton materialButton = (MaterialButton) l.h(view, i9);
        if (materialButton != null) {
            i9 = R.id.delete_button;
            MaterialButton materialButton2 = (MaterialButton) l.h(view, i9);
            if (materialButton2 != null) {
                i9 = R.id.divider;
                MaterialDivider materialDivider = (MaterialDivider) l.h(view, i9);
                if (materialDivider != null) {
                    i9 = R.id.nickname_input;
                    TextInputLayout textInputLayout = (TextInputLayout) l.h(view, i9);
                    if (textInputLayout != null) {
                        i9 = R.id.nickname_input_text;
                        TextInputEditText textInputEditText = (TextInputEditText) l.h(view, i9);
                        if (textInputEditText != null) {
                            i9 = R.iandroidx.appcompat.app.AppCompatActivityassword_input;
                            TextInputLayout textInputLayout2 = (TextInputLayout) l.h(view, i9);
                            if (textInputLayout2 != null) {
                                i9 = R.iandroidx.appcompat.app.AppCompatActivityassword_input_text;
                                TextInputEditText textInputEditText2 = (TextInputEditText) l.h(view, i9);
                                if (textInputEditText2 != null) {
                                    i9 = R.id.server_address;
                                    MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
                                    if (materialTextView != null) {
                                        i9 = R.id.server_gamemode;
                                        MaterialTextView materialTextView2 = (MaterialTextView) l.h(view, i9);
                                        if (materialTextView2 != null) {
                                            i9 = R.id.server_language;
                                            MaterialTextView materialTextView3 = (MaterialTextView) l.h(view, i9);
                                            if (materialTextView3 != null) {
                                                i9 = R.id.server_name;
                                                MaterialTextView materialTextView4 = (MaterialTextView) l.h(view, i9);
                                                if (materialTextView4 != null) {
                                                    i9 = R.id.server_players;
                                                    MaterialTextView materialTextView5 = (MaterialTextView) l.h(view, i9);
                                                    if (materialTextView5 != null) {
                                                        return new LayoutServerInfoBinding((ConstraintLayout) view, materialButton, materialButton2, materialDivider, textInputLayout, textInputEditText, textInputLayout2, textInputEditText2, materialTextView, materialTextView2, materialTextView3, materialTextView4, materialTextView5);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static LayoutServerInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutServerInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_server_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
