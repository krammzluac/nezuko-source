// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.imageview.ShapeableImageView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityMainBinding {
    public final MaterialTextView ahahaha;
    public final ShapeableImageView homeButton;
    public final LinearLayout navContainer;
    public final ShapeableImageView playButton;
    private final ConstraintLayout rootView;
    public final ShapeableImageView settingsButton;

    private ActivityMainBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, ShapeableImageView shapeableImageView, LinearLayout linearLayout, ShapeableImageView shapeableImageView2, ShapeableImageView shapeableImageView3) {
        this.rootView = constraintLayout;
        this.ahahaha = materialTextView;
        this.homeButton = shapeableImageView;
        this.navContainer = linearLayout;
        this.playButton = shapeableImageView2;
        this.settingsButton = shapeableImageView3;
    }

    public static ActivityMainBinding bind(View view) {
        int i9 = R.id.ahahaha;
        MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
        if (materialTextView != null) {
            i9 = R.id.home_button;
            ShapeableImageView shapeableImageView = (ShapeableImageView) l.h(view, i9);
            if (shapeableImageView != null) {
                i9 = R.id.navContainer;
                LinearLayout linearLayout = (LinearLayout) l.h(view, i9);
                if (linearLayout != null) {
                    i9 = R.iandroidx.appcompat.app.AppCompatActivitylay_button;
                    ShapeableImageView shapeableImageView2 = (ShapeableImageView) l.h(view, i9);
                    if (shapeableImageView2 != null) {
                        i9 = R.id.settings_button;
                        ShapeableImageView shapeableImageView3 = (ShapeableImageView) l.h(view, i9);
                        if (shapeableImageView3 != null) {
                            return new ActivityMainBinding((ConstraintLayout) view, materialTextView, shapeableImageView, linearLayout, shapeableImageView2, shapeableImageView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static ActivityMainBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityMainBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_main, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
