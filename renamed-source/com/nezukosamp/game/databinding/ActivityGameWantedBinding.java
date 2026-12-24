// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityGameWantedBinding {
    private final FrameLayout rootView;
    public final ImageView star1;
    public final ImageView star2;
    public final ImageView star3;
    public final ImageView star4;
    public final ImageView star5;
    public final ImageView star6;
    public final FrameLayout wantedLayout;
    public final RelativeLayout wantedStarsLayout;

    private ActivityGameWantedBinding(FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, FrameLayout frameLayout2, RelativeLayout relativeLayout) {
        this.rootView = frameLayout;
        this.star1 = imageView;
        this.star2 = imageView2;
        this.star3 = imageView3;
        this.star4 = imageView4;
        this.star5 = imageView5;
        this.star6 = imageView6;
        thirecovered.s.TapGestureDetectorKtantedLayout = frameLayout2;
        thirecovered.s.TapGestureDetectorKtantedStarsLayout = relativeLayout;
    }

    public static ActivityGameWantedBinding bind(View view) {
        int i9 = R.id.star_1;
        ImageView imageView = (ImageView) l.h(view, i9);
        if (imageView != null) {
            i9 = R.id.star_2;
            ImageView imageView2 = (ImageView) l.h(view, i9);
            if (imageView2 != null) {
                i9 = R.id.star_3;
                ImageView imageView3 = (ImageView) l.h(view, i9);
                if (imageView3 != null) {
                    i9 = R.id.star_4;
                    ImageView imageView4 = (ImageView) l.h(view, i9);
                    if (imageView4 != null) {
                        i9 = R.id.star_5;
                        ImageView imageView5 = (ImageView) l.h(view, i9);
                        if (imageView5 != null) {
                            i9 = R.id.star_6;
                            ImageView imageView6 = (ImageView) l.h(view, i9);
                            if (imageView6 != null) {
                                FrameLayout frameLayout = (FrameLayout) view;
                                i9 = R.id.wanted_stars_layout;
                                RelativeLayout relativeLayout = (RelativeLayout) l.h(view, i9);
                                if (relativeLayout != null) {
                                    return new ActivityGameWantedBinding(frameLayout, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, frameLayout, relativeLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static ActivityGameWantedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGameWantedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_game_wanted, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
