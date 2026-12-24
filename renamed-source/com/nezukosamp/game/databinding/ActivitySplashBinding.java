// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.opengl.GLSurfaceView;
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
public final class ActivitySplashBinding {
    public final MaterialTextView ahahaha;
    public final ShapeableImageView icon;
    public final MaterialTextView infoText;
    public final LinearProgressIndicator progressBar;
    private final ConstraintLayout rootView;
    public final MaterialTextView secondTitleText;
    public final GLSurfaceView surface;
    public final MaterialTextView titleText;

    private ActivitySplashBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, ShapeableImageView shapeableImageView, MaterialTextView materialTextView2, LinearProgressIndicator linearProgressIndicator, MaterialTextView materialTextView3, GLSurfaceView gLSurfaceView, MaterialTextView materialTextView4) {
        this.rootView = constraintLayout;
        this.ahahaha = materialTextView;
        this.icon = shapeableImageView;
        this.infoText = materialTextView2;
        this.progressBar = linearProgressIndicator;
        this.secondTitleText = materialTextView3;
        this.surface = gLSurfaceView;
        this.titleText = materialTextView4;
    }

    public static ActivitySplashBinding bind(View view) {
        int i9 = R.id.ahahaha;
        MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
        if (materialTextView != null) {
            i9 = R.irecovered.d.AndroidxAppcompatAppAlertDialogcon;
            ShapeableImageView shapeableImageView = (ShapeableImageView) l.h(view, i9);
            if (shapeableImageView != null) {
                i9 = R.irecovered.d.AndroidxAppcompatAppAlertDialognfo_text;
                MaterialTextView materialTextView2 = (MaterialTextView) l.h(view, i9);
                if (materialTextView2 != null) {
                    i9 = R.iandroidx.appcompat.app.AppCompatActivityrogressBar;
                    LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) l.h(view, i9);
                    if (linearProgressIndicator != null) {
                        i9 = R.id.second_title_text;
                        MaterialTextView materialTextView3 = (MaterialTextView) l.h(view, i9);
                        if (materialTextView3 != null) {
                            i9 = R.id.surface;
                            GLSurfaceView gLSurfaceView = (GLSurfaceView) l.h(view, i9);
                            if (gLSurfaceView != null) {
                                i9 = R.id.title_text;
                                MaterialTextView materialTextView4 = (MaterialTextView) l.h(view, i9);
                                if (materialTextView4 != null) {
                                    return new ActivitySplashBinding((ConstraintLayout) view, materialTextView, shapeableImageView, materialTextView2, linearProgressIndicator, materialTextView3, gLSurfaceView, materialTextView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static ActivitySplashBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivitySplashBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_splash, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
