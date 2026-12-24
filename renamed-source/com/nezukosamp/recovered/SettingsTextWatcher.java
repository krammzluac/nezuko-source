// [reconstructed] Original obfuscated name: w6.i
// [reconstructed] Recovered name: com.nezukosamp.recovered.SettingsTextWatcher (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: string sama `font_size/chat_posx/...`; `addTextChangedListener(new i(this,i9))` x5
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package com.nezukosamp.recovered;

import android.content.SharedPreferences;
import android.text.Editable;
import android.text.TextWatcher;
import com.nezukosamp.launcher.ui.fragment.SettingsPageFragment;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class SettingsTextWatcher implements TextWatcher {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10442s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ SettingsPageFragment f10443t;

    public /* synthetic */ SettingsTextWatcher(SettingsPageFragment settingsPageFragment, int i9) {
        this.f10442s = i9;
        this.f10443t = settingsPageFragment;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        int i12 = this.f10442s;
        SettingsPageFragment settingsPageFragment = this.f10443t;
        switch (i12) {
            case 0:
                SharedPreferences.Editor editorEdit = settingsPageFragment.J0.edit();
                String strA = r6."font_size";
                Editable text = settingsPageFragment.E0.getText();
                Objects.requireNonNull(text);
                editorEdit.putFloat(strA, text.toString().equals(r6."") ? 16.0f : Float.parseFloat(settingsPageFragment.E0.getText().toString()));
                editorEdit.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                break;
            case 1:
                Editable text2 = settingsPageFragment.F0.getText();
                Objects.requireNonNull(text2);
                int i13 = Integer.parseInt(text2.toString().equals(r6."") ? r6."100" : settingsPageFragment.F0.getText().toString());
                SharedPreferences.Editor editorEdit2 = settingsPageFragment.J0.edit();
                editorEdit2.putInt(r6."chat_posx", i13);
                editorEdit2.apply();
                com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", i13);
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                break;
            case 2:
                Editable text3 = settingsPageFragment.G0.getText();
                Objects.requireNonNull(text3);
                int i14 = Integer.parseInt(text3.toString().equals(r6."") ? r6."10" : settingsPageFragment.G0.getText().toString());
                SharedPreferences.Editor editorEdit3 = settingsPageFragment.J0.edit();
                editorEdit3.putInt(r6."chat_posy", i14);
                editorEdit3.apply();
                com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", i14);
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                break;
            case 3:
                SharedPreferences.Editor editorEdit4 = settingsPageFragment.J0.edit();
                String strA2 = r6."chat_sizex";
                Editable text4 = settingsPageFragment.H0.getText();
                Objects.requireNonNull(text4);
                editorEdit4.putInt(strA2, Integer.parseInt(text4.toString().equals(r6."") ? r6."400" : settingsPageFragment.H0.getText().toString()));
                editorEdit4.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                break;
            default:
                SharedPreferences.Editor editorEdit5 = settingsPageFragment.J0.edit();
                String strA3 = r6."chat_sizey";
                Editable text5 = settingsPageFragment.I0.getText();
                Objects.requireNonNull(text5);
                editorEdit5.putInt(strA3, Integer.parseInt(text5.toString().equals(r6."") ? r6."150" : settingsPageFragment.I0.getText().toString()));
                editorEdit5.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                break;
        }
    }
}
