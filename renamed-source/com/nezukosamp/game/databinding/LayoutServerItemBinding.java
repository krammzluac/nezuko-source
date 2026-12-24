// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.imageview.ShapeableImageView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutServerItemBinding {
    private final ConstraintLayout rootView;
    public final MaterialTextView serverAddress;
    public final MaterialTextView serverGamemode;
    public final ConstraintLayout serverItem;
    public final ConstraintLayout serverLayout;
    public final MaterialTextView serverName;
    public final ShapeableImageView serverPassword;
    public final MaterialTextView serverPlayers;

    private LayoutServerItemBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, MaterialTextView materialTextView2, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, MaterialTextView materialTextView3, ShapeableImageView shapeableImageView, MaterialTextView materialTextView4) {
        this.rootView = constraintLayout;
        this.serverAddress = materialTextView;
        this.serverGamemode = materialTextView2;
        this.serverItem = constraintLayout2;
        this.serverLayout = constraintLayout3;
        this.serverName = materialTextView3;
        this.serverPassword = shapeableImageView;
        this.serverPlayers = materialTextView4;
    }

    public static LayoutServerItemBinding bind(View view) {
        int i9 = R.id.server_address;
        MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
        if (materialTextView != null) {
            i9 = R.id.server_gamemode;
            MaterialTextView materialTextView2 = (MaterialTextView) l.h(view, i9);
            if (materialTextView2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i9 = R.id.server_layout;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) l.h(view, i9);
                if (constraintLayout2 != null) {
                    i9 = R.id.server_name;
                    MaterialTextView materialTextView3 = (MaterialTextView) l.h(view, i9);
                    if (materialTextView3 != null) {
                        i9 = R.id.server_password;
                        ShapeableImageView shapeableImageView = (ShapeableImageView) l.h(view, i9);
                        if (shapeableImageView != null) {
                            i9 = R.id.server_players;
                            MaterialTextView materialTextView4 = (MaterialTextView) l.h(view, i9);
                            if (materialTextView4 != null) {
                                return new LayoutServerItemBinding(constraintLayout, materialTextView, materialTextView2, constraintLayout, constraintLayout2, materialTextView3, shapeableImageView, materialTextView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static LayoutServerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutServerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_server_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
