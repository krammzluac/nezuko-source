package com.nezukosamp.game.ui.widgets;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.google.android.material.textview.MaterialTextView;
import com.nezukosamp.game.R;
import x6.e;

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
