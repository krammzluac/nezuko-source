// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import com.nezukosamp.recovered.SettingsHelper;

/* JADX INFO: loaded from: classes.dex */
public class Copyright {
    public Copyright(Activity activity) {
        activity.addContentView((RelativeLayout) activity.getLayoutInflater().inflate(R.layout.activity_game_copyright, (ViewGroup) null), new RelativeLayout.LayoutParams(-1, -1));
        MaterialTextView materialTextView = (MaterialTextView) activity.findViewById(R.id.ahahaha);
        MaterialTextView materialTextView2 = (MaterialTextView) activity.findViewById(R.id.ahahaha2);
        materialTextView.setText(r6."1.0.3");
        materialTextView2.setText(e.f10627d);
    }
}
