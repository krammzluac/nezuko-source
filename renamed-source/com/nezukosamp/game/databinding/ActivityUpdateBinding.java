// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.imageview.ShapeableImageView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.progressindicator.LinearProgressIndicator;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityUpdateBinding {
    public final MaterialTextView ahahaha;
    public final MaterialTextView filename;
    public final ShapeableImageView icon;
    public final MaterialTextView infoText;
    public final MaterialTextView progress;
    public final LinearProgressIndicator progressBar;
    private final ConstraintLayout rootView;
    public final MaterialTextView secondTitleText;
    public final MaterialTextView size;
    public final MaterialTextView titleText;
    public final MaterialTextView updateState;

    private ActivityUpdateBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, MaterialTextView materialTextView2, ShapeableImageView shapeableImageView, MaterialTextView materialTextView3, MaterialTextView materialTextView4, LinearProgressIndicator linearProgressIndicator, MaterialTextView materialTextView5, MaterialTextView materialTextView6, MaterialTextView materialTextView7, MaterialTextView materialTextView8) {
        this.rootView = constraintLayout;
        this.ahahaha = materialTextView;
        this.filename = materialTextView2;
        this.icon = shapeableImageView;
        this.infoText = materialTextView3;
        this.progress = materialTextView4;
        this.progressBar = linearProgressIndicator;
        this.secondTitleText = materialTextView5;
        this.size = materialTextView6;
        this.titleText = materialTextView7;
        thirecovered.s.CoroutineGestureSlider2pdateState = materialTextView8;
    }

    public static ActivityUpdateBinding bind(View view) {
        int i9 = R.id.ahahaha;
        MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
        if (materialTextView != null) {
            i9 = R.id.filename;
            MaterialTextView materialTextView2 = (MaterialTextView) l.h(view, i9);
            if (materialTextView2 != null) {
                i9 = R.irecovered.d.AndroidxAppcompatAppAlertDialogcon;
                ShapeableImageView shapeableImageView = (ShapeableImageView) l.h(view, i9);
                if (shapeableImageView != null) {
                    i9 = R.irecovered.d.AndroidxAppcompatAppAlertDialognfo_text;
                    MaterialTextView materialTextView3 = (MaterialTextView) l.h(view, i9);
                    if (materialTextView3 != null) {
                        i9 = R.iandroidx.appcompat.app.AppCompatActivityrogress;
                        MaterialTextView materialTextView4 = (MaterialTextView) l.h(view, i9);
                        if (materialTextView4 != null) {
                            i9 = R.iandroidx.appcompat.app.AppCompatActivityrogressBar;
                            LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) l.h(view, i9);
                            if (linearProgressIndicator != null) {
                                i9 = R.id.second_title_text;
                                MaterialTextView materialTextView5 = (MaterialTextView) l.h(view, i9);
                                if (materialTextView5 != null) {
                                    i9 = R.id.size;
                                    MaterialTextView materialTextView6 = (MaterialTextView) l.h(view, i9);
                                    if (materialTextView6 != null) {
                                        i9 = R.id.title_text;
                                        MaterialTextView materialTextView7 = (MaterialTextView) l.h(view, i9);
                                        if (materialTextView7 != null) {
                                            i9 = R.id.update_state;
                                            MaterialTextView materialTextView8 = (MaterialTextView) l.h(view, i9);
                                            if (materialTextView8 != null) {
                                                return new ActivityUpdateBinding((ConstraintLayout) view, materialTextView, materialTextView2, shapeableImageView, materialTextView3, materialTextView4, linearProgressIndicator, materialTextView5, materialTextView6, materialTextView7, materialTextView8);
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

    public static ActivityUpdateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityUpdateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_update, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
