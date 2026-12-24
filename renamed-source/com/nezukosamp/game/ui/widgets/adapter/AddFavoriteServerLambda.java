// [reconstructed] Original obfuscated name: com.nezukosamp.game.ui.widgets.adapter.a
// [reconstructed] Recovered name: com.nezukosamp.game.ui.widgets.adapter.AddFavoriteServerLambda (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: string `:7777`, `Successfully added server to favorites.`, `Invalid host. (Use format HOST:PORT or HOST)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.adapter;

import android.text.Editable;
import android.view.View;
import android.widget.Toast;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textfield.TextInputEditText;
import com.nezukosamp.launcher.ui.fragment.FavoriteServersFragment;
import androidx.appcompat.app.AppCompatDialog;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.nezukosamp.recovered.SettingsHelper;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AddFavoriteServerLambda implements View.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3515s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f3516t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f3517u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f3518v;

    public /* synthetic */ AddFavoriteServerLambda(Object obj, Object obj2, Object obj3, int i9) {
        this.f3515s = i9;
        this.f3516t = obj;
        this.f3517u = obj2;
        this.f3518v = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i9 = this.f3515s;
        Object obj = this.f3518v;
        Object obj2 = this.f3517u;
        Object obj3 = this.f3516t;
        switch (i9) {
            case 0:
                ((ScoreboardAdapter) obj3).lambda$onBindViewHolder$0((ScoreboardAdapter.ViewHolder) obj2, (ScoreboardAdapter.PlayerData) obj, view);
                break;
            default:
                FavoriteServersFragment favoriteServersFragment = (FavoriteServersFragment) obj3;
                TextInputEditText textInputEditText = (TextInputEditText) obj2;
                m mVar = (m) obj;
                int i10 = FavoriteServersFragment.f3557p0;
                favoriteServersFragment.getClass();
                Editable text = textInputEditText.getText();
                Objects.requireNonNull(text);
                textInputEditText.setText(text.toString().replace(r6."\n", r6.""));
                Pattern patternCompile = Pattern.compile(r6."^(((?!-)[A-Za-z0-9-]{1,63}(?<!-)\\.)+[A-Za-z]{2,6}|localhost|(([0-9]{1,3}\\.){3})[0-9]{1,3}):[0-9]{1,5}$");
                Pattern patternCompile2 = Pattern.compile(r6."^(((?!-)[A-Za-z0-9-]{1,63}(?<!-)\\.)+[A-Za-z]{2,6}|localhost|(([0-9]{1,3}\\.){3})[0-9]{1,3})$");
                Editable text2 = textInputEditText.getText();
                Objects.requireNonNull(text2);
                Matcher matcher = patternCompile.matcher(text2.toString());
                Matcher matcher2 = patternCompile2.matcher(textInputEditText.getText().toString());
                if (matcher.find() || matcher2.find()) {
                    if (!textInputEditText.getText().toString().contains(r6.":")) {
                        textInputEditText.setText(textInputEditText.getText().toString() + r6.":7777");
                    }
                    try {
                        if (e.a(textInputEditText.getText().toString())) {
                            Toaskotlinx.coroutines.sync.MutexImplakeText(favoriteServersFragment.c(), r6."Successfully added server to favorites.", 1).show();
                            mVar.dismiss();
                            favoriteServersFragment.I();
                        } else {
                            Toaskotlinx.coroutines.sync.MutexImplakeText(favoriteServersFragment.c(), r6."Server is already in favorites list.", 1).show();
                        }
                    } catch (Exception e9) {
                        e9.printStackTrace();
                        return;
                    }
                } else {
                    Toaskotlinx.coroutines.sync.MutexImplakeText(favoriteServersFragment.c(), r6."Invalid host. (Use format HOST:PORT or HOST)", 1).show();
                }
                break;
        }
    }
}
