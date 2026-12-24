// [reconstructed] Original obfuscated name: v6.b
// [reconstructed] Recovered name: com.nezukosamp.recovered.ServerSearchEditorActionLambda (confidence: Sedang (synthetic))
// [reconstructed] Evidence: implements `TextView.OnEditorActionListener`, dipakai widget `c`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package com.nezukosamp.recovered;

import android.view.KeyEvent;
import android.widget.TextView;
import com.nezukosamp.launcher.ui.fragment.FavoriteServersFragment;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ServerSearchEditorActionLambda implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9260a;

    public /* synthetic */ ServerSearchEditorActionLambda(int i9) {
        this.f9260a = i9;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i9, KeyEvent keyEvent) {
        switch (this.f9260a) {
            case 0:
                return i9 == 6 || i9 == 5 || i9 == 0;
            case 1:
                return i9 == 6 || i9 == 5 || i9 == 0;
            default:
                int i10 = FavoriteServersFragment.f3557p0;
                return i9 == 6 || i9 == 5 || i9 == 0;
        }
    }
}
