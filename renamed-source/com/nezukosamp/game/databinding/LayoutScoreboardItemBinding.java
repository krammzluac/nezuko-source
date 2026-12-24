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
public final class LayoutScoreboardItemBinding {
    public final ConstraintLayout layoutScoreboardItem;
    public final MaterialTextView playerId;
    public final MaterialTextView playerName;
    public final MaterialTextView playerPing;
    public final MaterialTextView playerScore;
    private final ConstraintLayout rootView;
    public final ShapeableImageView rowBg;

    private LayoutScoreboardItemBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialTextView materialTextView4, ShapeableImageView shapeableImageView) {
        this.rootView = constraintLayout;
        this.layoutScoreboardItem = constraintLayout2;
        this.playerId = materialTextView;
        this.playerName = materialTextView2;
        this.playerPing = materialTextView3;
        this.playerScore = materialTextView4;
        this.rowBg = shapeableImageView;
    }

    public static LayoutScoreboardItemBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i9 = R.iandroidx.appcompat.app.AppCompatActivitylayer_id;
        MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
        if (materialTextView != null) {
            i9 = R.iandroidx.appcompat.app.AppCompatActivitylayer_name;
            MaterialTextView materialTextView2 = (MaterialTextView) l.h(view, i9);
            if (materialTextView2 != null) {
                i9 = R.iandroidx.appcompat.app.AppCompatActivitylayer_ping;
                MaterialTextView materialTextView3 = (MaterialTextView) l.h(view, i9);
                if (materialTextView3 != null) {
                    i9 = R.iandroidx.appcompat.app.AppCompatActivitylayer_score;
                    MaterialTextView materialTextView4 = (MaterialTextView) l.h(view, i9);
                    if (materialTextView4 != null) {
                        i9 = R.id.row_bg;
                        ShapeableImageView shapeableImageView = (ShapeableImageView) l.h(view, i9);
                        if (shapeableImageView != null) {
                            return new LayoutScoreboardItemBinding(constraintLayout, constraintLayout, materialTextView, materialTextView2, materialTextView3, materialTextView4, shapeableImageView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static LayoutScoreboardItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutScoreboardItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_scoreboard_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
