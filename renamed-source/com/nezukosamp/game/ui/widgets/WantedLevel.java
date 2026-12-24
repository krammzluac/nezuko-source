// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets;

import android.app.Activity;
import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.nezukosamp.game.R;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes.dex */
public class WantedLevel {
    private final c0 star_1;
    private final c0 star_2;
    private final c0 star_3;
    private final c0 star_4;
    private final c0 star_5;
    private final c0 star_6;
    private final FrameLayout wanted_layout;
    private int wanted_level = 0;
    private final RelativeLayout wanted_stars_layout;

    public WantedLevel(Activity activity) {
        FrameLayout frameLayout = (FrameLayout) activity.getLayoutInflater().inflate(R.layout.activity_game_wanted, (ViewGroup) null);
        thirecovered.s.TapGestureDetectorKtanted_layout = frameLayout;
        activity.addContentView(frameLayout, new androidx.constraintlayout.widget.ConstraintLayout_LayoutParams(-1, -1));
        thirecovered.s.TapGestureDetectorKtanted_stars_layout = (RelativeLayout) frameLayout.findViewById(R.id.wanted_stars_layout);
        this.star_1 = (c0) frameLayout.findViewById(R.id.star_1);
        this.star_2 = (c0) frameLayout.findViewById(R.id.star_2);
        this.star_3 = (c0) frameLayout.findViewById(R.id.star_3);
        this.star_4 = (c0) frameLayout.findViewById(R.id.star_4);
        this.star_5 = (c0) frameLayout.findViewById(R.id.star_5);
        this.star_6 = (c0) frameLayout.findViewById(R.id.star_6);
        show(false);
    }

    public void setLevel(int i9) {
        thirecovered.s.TapGestureDetectorKtanted_level = i9;
    }

    public void show(boolean z) {
        thirecovered.s.TapGestureDetectorKtanted_layout.setVisibility(z ? 0 : 8);
        if (thirecovered.s.TapGestureDetectorKtanted_level <= 0) {
            thirecovered.s.TapGestureDetectorKtanted_stars_layout.setVisibility(8);
            return;
        }
        thirecovered.s.TapGestureDetectorKtanted_stars_layout.setVisibility(0);
        this.star_1.setColorFilter(Color.parseColor(com.nezukosamp.recovered.StringDecryptor.decryptString(thirecovered.s.TapGestureDetectorKtanted_level >= 6 ? -81011819528528L : -81183618220368L)));
        this.star_2.setColorFilter(Color.parseColor(com.nezukosamp.recovered.StringDecryptor.decryptString(thirecovered.s.TapGestureDetectorKtanted_level >= 5 ? -81217977958736L : -81114898743632L)));
        this.star_3.setColorFilter(Color.parseColor(com.nezukosamp.recovered.StringDecryptor.decryptString(thirecovered.s.TapGestureDetectorKtanted_level >= 4 ? -81149258482000L : -81321057173840L)));
        this.star_4.setColorFilter(Color.parseColor(com.nezukosamp.recovered.StringDecryptor.decryptString(thirecovered.s.TapGestureDetectorKtanted_level >= 3 ? -81355416912208L : -81252337697104L)));
        this.star_5.setColorFilter(Color.parseColor(com.nezukosamp.recovered.StringDecryptor.decryptString(thirecovered.s.TapGestureDetectorKtanted_level >= 2 ? -81286697435472L : -79259472871760L)));
        this.star_6.setColorFilter(Color.parseColor(com.nezukosamp.recovered.StringDecryptor.decryptString(thirecovered.s.TapGestureDetectorKtanted_level >= 1 ? -79293832610128L : -79190753395024L)));
    }
}
