// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.button.MaterialButton;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.divider.MaterialDivider;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.imageview.ShapeableImageView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentInformationPageBinding {
    public final MaterialTextView community;
    public final MaterialButton discordButton;
    public final MaterialDivider divider;
    public final ShapeableImageView icon;
    public final ConstraintLayout mainLayout;
    private final ConstraintLayout rootView;
    public final MaterialTextView secondTitleText;
    public final MaterialTextView titleText;
    public final MaterialButton webButton;

    private FragmentInformationPageBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, MaterialButton materialButton, MaterialDivider materialDivider, ShapeableImageView shapeableImageView, ConstraintLayout constraintLayout2, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialButton materialButton2) {
        this.rootView = constraintLayout;
        this.community = materialTextView;
        this.discordButton = materialButton;
        this.divider = materialDivider;
        this.icon = shapeableImageView;
        this.mainLayout = constraintLayout2;
        this.secondTitleText = materialTextView2;
        this.titleText = materialTextView3;
        thirecovered.s.TapGestureDetectorKtebButton = materialButton2;
    }

    public static FragmentInformationPageBinding bind(View view) {
        int i9 = R.id.community;
        MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
        if (materialTextView != null) {
            i9 = R.id.discord_button;
            MaterialButton materialButton = (MaterialButton) l.h(view, i9);
            if (materialButton != null) {
                i9 = R.id.divider;
                MaterialDivider materialDivider = (MaterialDivider) l.h(view, i9);
                if (materialDivider != null) {
                    i9 = R.irecovered.d.AndroidxAppcompatAppAlertDialogcon;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) l.h(view, i9);
                    if (shapeableImageView != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i9 = R.id.second_title_text;
                        MaterialTextView materialTextView2 = (MaterialTextView) l.h(view, i9);
                        if (materialTextView2 != null) {
                            i9 = R.id.title_text;
                            MaterialTextView materialTextView3 = (MaterialTextView) l.h(view, i9);
                            if (materialTextView3 != null) {
                                i9 = R.id.web_button;
                                MaterialButton materialButton2 = (MaterialButton) l.h(view, i9);
                                if (materialButton2 != null) {
                                    return new FragmentInformationPageBinding(constraintLayout, materialTextView, materialButton, materialDivider, shapeableImageView, constraintLayout, materialTextView2, materialTextView3, materialButton2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static FragmentInformationPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentInformationPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_information_page, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
