// [reconstructed] Original obfuscated name: w6.d
// [reconstructed] Recovered name: com.nezukosamp.recovered.SettingsCheckboxLambda (confidence: Tinggi (synthetic))
// [reconstructed] Evidence: string `aml_scripts`, `monet_scripts`, `modloader`, `modify_files`, `voice_chat`, `display_fps`, `cleo_scripts`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package com.nezukosamp.recovered;

import android.content.SharedPreferences;
import android.widget.CompoundButton;
import recovered.androidx.recyclerview.widget.AlertDialogBuilderRecyclerView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.chip.Chip;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import com.nezukosamp.launcher.ui.fragment.SettingsPageFragment;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SettingsCheckboxLambda implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10435b;

    public /* synthetic */ SettingsCheckboxLambda(int i9, Object obj) {
        this.f10434a = i9;
        this.f10435b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i9 = this.f10434a;
        Object obj = this.f10435b;
        switch (i9) {
            case 0:
                SettingsPageFragment settingsPageFragment = (SettingsPageFragment) obj;
                SharedPreferences.Editor editorEdit = settingsPageFragment.J0.edit();
                editorEdit.putBoolean(r6."aml_scripts", z);
                editorEdit.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                break;
            case 1:
                SettingsPageFragment settingsPageFragment2 = (SettingsPageFragment) obj;
                SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                editorEdit2.putBoolean(r6."monet_scripts", z);
                editorEdit2.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                break;
            case 2:
                SettingsPageFragment settingsPageFragment3 = (SettingsPageFragment) obj;
                SharedPreferences.Editor editorEdit3 = settingsPageFragment3.J0.edit();
                editorEdit3.putBoolean(r6."modloader", z);
                editorEdit3.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment3.e());
                break;
            case 3:
                SettingsPageFragment settingsPageFragment4 = (SettingsPageFragment) obj;
                if (z) {
                    int i10 = SettingsPageFragment.K0;
                    p0 p0Var = new p0(settingsPageFragment4.B());
                    p0Var.n(r6."Warning:");
                    p0Var.k(r6."If you enable this feature, the launcher will not ask you for update game files anymore. So if you face any crash, disable this option and update game files!");
                    p0Var.m(r6."Ok", new h(1));
                    p0Var.o();
                }
                SharedPreferences.Editor editorEdit4 = settingsPageFragment4.J0.edit();
                editorEdit4.putBoolean(r6."modify_files", z);
                editorEdit4.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment4.e());
                break;
            case 4:
                SettingsPageFragment settingsPageFragment5 = (SettingsPageFragment) obj;
                SharedPreferences.Editor editorEdit5 = settingsPageFragment5.J0.edit();
                editorEdit5.putBoolean(r6."new_interface", z);
                editorEdit5.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment5.e());
                break;
            case 5:
                SettingsPageFragment settingsPageFragment6 = (SettingsPageFragment) obj;
                SharedPreferences.Editor editorEdit6 = settingsPageFragment6.J0.edit();
                editorEdit6.putBoolean(r6."system_keyboard", z);
                editorEdit6.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment6.e());
                break;
            case 6:
                SettingsPageFragment settingsPageFragment7 = (SettingsPageFragment) obj;
                SharedPreferences.Editor editorEdit7 = settingsPageFragment7.J0.edit();
                editorEdit7.putBoolean(r6."timestamp", z);
                editorEdit7.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment7.e());
                break;
            case 7:
                SettingsPageFragment settingsPageFragment8 = (SettingsPageFragment) obj;
                SharedPreferences.Editor editorEdit8 = settingsPageFragment8.J0.edit();
                editorEdit8.putBoolean(r6."fullscreen", z);
                editorEdit8.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment8.e());
                break;
            case NezukoMenu.$stable /* 8 */:
                SettingsPageFragment settingsPageFragment9 = (SettingsPageFragment) obj;
                SharedPreferences.Editor editorEdit9 = settingsPageFragment9.J0.edit();
                editorEdit9.putBoolean(r6."fast_connect", z);
                editorEdit9.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment9.e());
                break;
            case 9:
                SettingsPageFragment settingsPageFragment10 = (SettingsPageFragment) obj;
                SharedPreferences.Editor editorEdit10 = settingsPageFragment10.J0.edit();
                editorEdit10.putBoolean(r6."voice_chat", z);
                editorEdit10.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment10.e());
                break;
            case 10:
                SettingsPageFragment settingsPageFragment11 = (SettingsPageFragment) obj;
                SharedPreferences.Editor editorEdit11 = settingsPageFragment11.J0.edit();
                editorEdit11.putBoolean(r6."display_fps", z);
                editorEdit11.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment11.e());
                break;
            case 11:
                SettingsPageFragment settingsPageFragment12 = (SettingsPageFragment) obj;
                SharedPreferences.Editor editorEdit12 = settingsPageFragment12.J0.edit();
                editorEdit12.putBoolean(r6."cleo_scripts", z);
                editorEdit12.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment12.e());
                break;
            default:
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = ((Chip) obj).A;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z);
                }
                break;
        }
    }
}
