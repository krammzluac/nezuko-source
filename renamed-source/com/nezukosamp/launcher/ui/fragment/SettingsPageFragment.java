// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.launcher.ui.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import recovered.androidx.recyclerview.widget.AlertDialogBuilderRecyclerView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.button.MaterialButton;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.materialswitch.MaterialSwitch;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textfield.MaterialAutoCompleteTextView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textfield.TextInputEditText;
import com.nezukosamp.game.R;
import com.nezukosamp.launcher.SplashActivity;
import com.nezukosamp.launcher.ui.fragment.SettingsPageFragment;
import java.io.File;
import com.nezukosamp.recovered.StringDecryptor;
import com.nezukosamp.recovered.SettingsCheckboxLambda;
import com.nezukosamp.recovered.SettingsTextWatcher;
import com.nezukosamp.recovered.SettingsHelper;

/* JADX INFO: loaded from: classes.dex */
public class SettingsPageFragment extends r {
    public static final /* synthetic */ int K0 = 0;
    public MaterialButton A0;
    public MaterialButton B0;
    public MaterialButton C0;
    public MaterialButton D0;
    public TextInputEditText E0;
    public TextInputEditText F0;
    public TextInputEditText G0;
    public TextInputEditText H0;
    public TextInputEditText I0;
    public SharedPreferences J0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public MaterialAutoCompleteTextView f3567m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public MaterialSwitch f3568n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public MaterialSwitch f3569o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public MaterialSwitch f3570p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public MaterialSwitch f3571q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public MaterialSwitch f3572r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public MaterialSwitch f3573s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public MaterialSwitch f3574t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public MaterialSwitch f3575u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public MaterialSwitch f3576v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public MaterialSwitch f3577w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public MaterialSwitch f3578x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public MaterialSwitch f3579y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public MaterialButton f3580z0;

    public final void I() {
        this.f3573s0.setChecked(this.J0.getBoolean("new_interface", false));
        this.f3574t0.setChecked(this.J0.getBoolean("system_keyboard", true));
        this.f3569o0.setChecked(this.J0.getBoolean("timestamp", false));
        this.f3570p0.setChecked(this.J0.getBoolean("fullscreen", false));
        this.f3572r0.setChecked(this.J0.getBoolean("display_fps", false));
        this.f3568n0.setChecked(this.J0.getBoolean("voice_chat", false));
        this.f3571q0.setChecked(this.J0.getBoolean("fast_connect", false));
        this.f3575u0.setChecked(this.J0.getBoolean("cleo_scripts", false));
        this.f3576v0.setChecked(this.J0.getBoolean("aml_scripts", false));
        this.f3577w0.setChecked(this.J0.getBoolean("monet_scripts", false));
        this.f3578x0.setChecked(this.J0.getBoolean("modloader", false));
        this.f3579y0.setChecked(this.J0.getBoolean("modify_files", true));
        this.f3580z0.setChecked(this.J0.getString("files_type", "none").equals("full"));
        this.A0.setChecked(this.J0.getString("files_type", "none").equals("lite"));
        this.B0.setChecked(false);
        this.C0.setText(String.valueOf(e.e(10, "page_size")));
        this.D0.setChecked(false);
        this.E0.setText(String.valueOf(this.J0.getFloat("font_size", 16.0f)));
        float fD = e.d("chat_posx", 350.0f);
        float fD2 = e.d("chat_posy", 10.0f);
        this.F0.setText(String.valueOf((int) fD));
        this.G0.setText(String.valueOf((int) fD2));
        this.H0.setText(String.valueOf(this.J0.getInt("chat_sizex", 400)));
        this.I0.setText(String.valueOf(this.J0.getInt("chat_sizey", 150)));
    }

    @Override // androidx.fragment.app.Fragment
    public final View p(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        final int i9 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_settings_page, viewGroup, false);
        this.J0 = B().getSharedPreferences("samp_settings", 0);
        this.f3567m0 = (MaterialAutoCompleteTextView) viewInflate.findViewById(R.id.samp_version);
        String[] strArr = {"0.3.7", "0.3.7-R4"};
        this.f3567m0.setAdapter(new ArrayAdapter(C(), R.layout.layout_setting_samp_version, strArr));
        this.f3567m0.setText((CharSequence) strArr[this.J0.getInt("samp_version", 0)], false);
        this.f3568n0 = (MaterialSwitch) viewInflate.findViewById(R.id.voice_switch);
        this.f3569o0 = (MaterialSwitch) viewInflate.findViewById(R.id.timestamp_switch);
        this.f3570p0 = (MaterialSwitch) viewInflate.findViewById(R.id.fullscreen_switch);
        this.f3571q0 = (MaterialSwitch) viewInflate.findViewById(R.id.fastconnect_switch);
        this.f3572r0 = (MaterialSwitch) viewInflate.findViewById(R.id.displayfps_switch);
        this.f3573s0 = (MaterialSwitch) viewInflate.findViewById(R.id.newinterface_switch);
        this.f3574t0 = (MaterialSwitch) viewInflate.findViewById(R.id.systemkeyboard_switch);
        this.f3575u0 = (MaterialSwitch) viewInflate.findViewById(R.id.cleo_switch);
        this.f3576v0 = (MaterialSwitch) viewInflate.findViewById(R.id.aml_switch);
        this.f3577w0 = (MaterialSwitch) viewInflate.findViewById(R.iandroidx.appcompat.app.AppCompatDialogonet_switch);
        this.f3578x0 = (MaterialSwitch) viewInflate.findViewById(R.iandroidx.appcompat.app.AppCompatDialogodloader_switch);
        this.f3579y0 = (MaterialSwitch) viewInflate.findViewById(R.iandroidx.appcompat.app.AppCompatDialogodify_switch);
        this.f3580z0 = (MaterialButton) viewInflate.findViewById(R.id.data_full);
        this.A0 = (MaterialButton) viewInflate.findViewById(R.id.data_lite);
        this.B0 = (MaterialButton) viewInflate.findViewById(R.id.chat_minus);
        this.C0 = (MaterialButton) viewInflate.findViewById(R.id.chat_strings);
        this.D0 = (MaterialButton) viewInflate.findViewById(R.id.chat_plus);
        this.E0 = (TextInputEditText) viewInflate.findViewById(R.id.fontsize);
        this.F0 = (TextInputEditText) viewInflate.findViewById(R.id.chatposx);
        this.G0 = (TextInputEditText) viewInflate.findViewById(R.id.chatposy);
        this.H0 = (TextInputEditText) viewInflate.findViewById(R.id.chatsizex);
        this.I0 = (TextInputEditText) viewInflate.findViewById(R.id.chatsizey);
        ((MaterialButton) viewInflate.findViewById(R.id.restore_button)).setOnClickListener(new View.OnClickListener(this) { // from class: w6.c

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public final /* synthetic */ SettingsPageFragment f10433t;

            {
                this.f10433t = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10 = i9;
                final int i11 = 1;
                final int i12 = 0;
                final SettingsPageFragment settingsPageFragment = this.f10433t;
                switch (i10) {
                    case 0:
                        int i13 = SettingsPageFragment.K0;
                        p0 p0Var = new p0(settingsPageFragment.B());
                        p0Var.n(r6."Settings:");
                        p0Var.k(r6."Are you sure you want to restore to default settings? (This action will not delete your game files)");
                        final int i14 = 2;
                        p0Var.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i15) {
                                int i16 = i14;
                                SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                switch (i16) {
                                    case 0:
                                        SharedPreferences.Editor editorEdit = settingsPageFragment2.J0.edit();
                                        editorEdit.putString(r6."files_type", r6."full");
                                        editorEdit.apply();
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                        dialogInterface.dismiss();
                                        settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                        settingsPageFragment2.B().finish();
                                        break;
                                    case 1:
                                        settingsPageFragment2.f3580z0.setChecked(false);
                                        dialogInterface.dismiss();
                                        break;
                                    case 2:
                                        int i17 = SettingsPageFragment.K0;
                                        Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                        Context contextC = settingsPageFragment2.C();
                                        File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                        System.out.println(r6."restoreSettings");
                                        SharedPreferences.Editor editorEdit2 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                        editorEdit2.putString(r6."nick_name", r6."samp_player");
                                        editorEdit2.putInt(r6."samp_version", 0);
                                        editorEdit2.putBoolean(r6."new_interface", false);
                                        editorEdit2.putBoolean(r6."system_keyboard", true);
                                        editorEdit2.putBoolean(r6."timestamp", false);
                                        editorEdit2.putBoolean(r6."fullscreen", false);
                                        editorEdit2.putBoolean(r6."fast_connect", false);
                                        editorEdit2.putBoolean(r6."voice_chat", false);
                                        editorEdit2.putBoolean(r6."display_fps", false);
                                        editorEdit2.putBoolean(r6."cleo_scripts", false);
                                        editorEdit2.putBoolean(r6."aml_scripts", false);
                                        editorEdit2.putBoolean(r6."monet_scripts", false);
                                        editorEdit2.putBoolean(r6."modloader", false);
                                        editorEdit2.putBoolean(r6."modify_files", true);
                                        editorEdit2.putInt(r6."fps_limit", 60);
                                        editorEdit2.putInt(r6."chat_strings", 5);
                                        editorEdit2.putFloat(r6."font_size", 16.0f);
                                        editorEdit2.putInt(r6."chat_posx", 100);
                                        editorEdit2.putInt(r6."chat_posy", 10);
                                        editorEdit2.putInt(r6."chat_sizex", 400);
                                        editorEdit2.putInt(r6."chat_sizey", 150);
                                        editorEdit2.putInt(r6."cursor_key", 106);
                                        editorEdit2.apply();
                                        com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                        com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                        com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                        com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                        settingsPageFragment2.I();
                                        dialogInterface.dismiss();
                                        break;
                                    case 3:
                                        SharedPreferences.Editor editorEdit3 = settingsPageFragment2.J0.edit();
                                        editorEdit3.putString(r6."files_type", r6."lite");
                                        editorEdit3.apply();
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                        dialogInterface.dismiss();
                                        settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                        settingsPageFragment2.B().finish();
                                        break;
                                    default:
                                        settingsPageFragment2.A0.setChecked(false);
                                        dialogInterface.dismiss();
                                        break;
                                }
                            }
                        });
                        p0Var.l(r6."No", new h(i12));
                        p0Var.o();
                        break;
                    case 1:
                        if (!settingsPageFragment.J0.getString(r6."files_type", r6."none").equals(r6."full")) {
                            p0 p0Var2 = new p0(settingsPageFragment.B());
                            p0Var2.n(r6."Warning:");
                            p0Var2.k(r6."Are you sure you want to change the game files to full? (2.3GB)");
                            p0Var2.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i15) {
                                    int i16 = i12;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i16) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit = settingsPageFragment2.J0.edit();
                                            editorEdit.putString(r6."files_type", r6."full");
                                            editorEdit.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i17 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit2 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit2.putString(r6."nick_name", r6."samp_player");
                                            editorEdit2.putInt(r6."samp_version", 0);
                                            editorEdit2.putBoolean(r6."new_interface", false);
                                            editorEdit2.putBoolean(r6."system_keyboard", true);
                                            editorEdit2.putBoolean(r6."timestamp", false);
                                            editorEdit2.putBoolean(r6."fullscreen", false);
                                            editorEdit2.putBoolean(r6."fast_connect", false);
                                            editorEdit2.putBoolean(r6."voice_chat", false);
                                            editorEdit2.putBoolean(r6."display_fps", false);
                                            editorEdit2.putBoolean(r6."cleo_scripts", false);
                                            editorEdit2.putBoolean(r6."aml_scripts", false);
                                            editorEdit2.putBoolean(r6."monet_scripts", false);
                                            editorEdit2.putBoolean(r6."modloader", false);
                                            editorEdit2.putBoolean(r6."modify_files", true);
                                            editorEdit2.putInt(r6."fps_limit", 60);
                                            editorEdit2.putInt(r6."chat_strings", 5);
                                            editorEdit2.putFloat(r6."font_size", 16.0f);
                                            editorEdit2.putInt(r6."chat_posx", 100);
                                            editorEdit2.putInt(r6."chat_posy", 10);
                                            editorEdit2.putInt(r6."chat_sizex", 400);
                                            editorEdit2.putInt(r6."chat_sizey", 150);
                                            editorEdit2.putInt(r6."cursor_key", 106);
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit3 = settingsPageFragment2.J0.edit();
                                            editorEdit3.putString(r6."files_type", r6."lite");
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var2.l(r6."No", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i15) {
                                    int i16 = i11;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i16) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit = settingsPageFragment2.J0.edit();
                                            editorEdit.putString(r6."files_type", r6."full");
                                            editorEdit.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i17 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit2 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit2.putString(r6."nick_name", r6."samp_player");
                                            editorEdit2.putInt(r6."samp_version", 0);
                                            editorEdit2.putBoolean(r6."new_interface", false);
                                            editorEdit2.putBoolean(r6."system_keyboard", true);
                                            editorEdit2.putBoolean(r6."timestamp", false);
                                            editorEdit2.putBoolean(r6."fullscreen", false);
                                            editorEdit2.putBoolean(r6."fast_connect", false);
                                            editorEdit2.putBoolean(r6."voice_chat", false);
                                            editorEdit2.putBoolean(r6."display_fps", false);
                                            editorEdit2.putBoolean(r6."cleo_scripts", false);
                                            editorEdit2.putBoolean(r6."aml_scripts", false);
                                            editorEdit2.putBoolean(r6."monet_scripts", false);
                                            editorEdit2.putBoolean(r6."modloader", false);
                                            editorEdit2.putBoolean(r6."modify_files", true);
                                            editorEdit2.putInt(r6."fps_limit", 60);
                                            editorEdit2.putInt(r6."chat_strings", 5);
                                            editorEdit2.putFloat(r6."font_size", 16.0f);
                                            editorEdit2.putInt(r6."chat_posx", 100);
                                            editorEdit2.putInt(r6."chat_posy", 10);
                                            editorEdit2.putInt(r6."chat_sizex", 400);
                                            editorEdit2.putInt(r6."chat_sizey", 150);
                                            editorEdit2.putInt(r6."cursor_key", 106);
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit3 = settingsPageFragment2.J0.edit();
                                            editorEdit3.putString(r6."files_type", r6."lite");
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var2.o();
                        } else {
                            settingsPageFragment.f3580z0.setChecked(true);
                        }
                        break;
                    case 2:
                        if (!settingsPageFragment.J0.getString(r6."files_type", r6."none").equals(r6."lite")) {
                            p0 p0Var3 = new p0(settingsPageFragment.B());
                            p0Var3.n(r6."Warning:");
                            p0Var3.k(r6."Are you sure you want to change the game files to lite? (900MB)");
                            final int i15 = 3;
                            p0Var3.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i16) {
                                    int i17 = i15;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i17) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit = settingsPageFragment2.J0.edit();
                                            editorEdit.putString(r6."files_type", r6."full");
                                            editorEdit.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i18 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit2 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit2.putString(r6."nick_name", r6."samp_player");
                                            editorEdit2.putInt(r6."samp_version", 0);
                                            editorEdit2.putBoolean(r6."new_interface", false);
                                            editorEdit2.putBoolean(r6."system_keyboard", true);
                                            editorEdit2.putBoolean(r6."timestamp", false);
                                            editorEdit2.putBoolean(r6."fullscreen", false);
                                            editorEdit2.putBoolean(r6."fast_connect", false);
                                            editorEdit2.putBoolean(r6."voice_chat", false);
                                            editorEdit2.putBoolean(r6."display_fps", false);
                                            editorEdit2.putBoolean(r6."cleo_scripts", false);
                                            editorEdit2.putBoolean(r6."aml_scripts", false);
                                            editorEdit2.putBoolean(r6."monet_scripts", false);
                                            editorEdit2.putBoolean(r6."modloader", false);
                                            editorEdit2.putBoolean(r6."modify_files", true);
                                            editorEdit2.putInt(r6."fps_limit", 60);
                                            editorEdit2.putInt(r6."chat_strings", 5);
                                            editorEdit2.putFloat(r6."font_size", 16.0f);
                                            editorEdit2.putInt(r6."chat_posx", 100);
                                            editorEdit2.putInt(r6."chat_posy", 10);
                                            editorEdit2.putInt(r6."chat_sizex", 400);
                                            editorEdit2.putInt(r6."chat_sizey", 150);
                                            editorEdit2.putInt(r6."cursor_key", 106);
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit3 = settingsPageFragment2.J0.edit();
                                            editorEdit3.putString(r6."files_type", r6."lite");
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            final int i16 = 4;
                            p0Var3.l(r6."No", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i17) {
                                    int i18 = i16;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i18) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit = settingsPageFragment2.J0.edit();
                                            editorEdit.putString(r6."files_type", r6."full");
                                            editorEdit.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i19 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit2 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit2.putString(r6."nick_name", r6."samp_player");
                                            editorEdit2.putInt(r6."samp_version", 0);
                                            editorEdit2.putBoolean(r6."new_interface", false);
                                            editorEdit2.putBoolean(r6."system_keyboard", true);
                                            editorEdit2.putBoolean(r6."timestamp", false);
                                            editorEdit2.putBoolean(r6."fullscreen", false);
                                            editorEdit2.putBoolean(r6."fast_connect", false);
                                            editorEdit2.putBoolean(r6."voice_chat", false);
                                            editorEdit2.putBoolean(r6."display_fps", false);
                                            editorEdit2.putBoolean(r6."cleo_scripts", false);
                                            editorEdit2.putBoolean(r6."aml_scripts", false);
                                            editorEdit2.putBoolean(r6."monet_scripts", false);
                                            editorEdit2.putBoolean(r6."modloader", false);
                                            editorEdit2.putBoolean(r6."modify_files", true);
                                            editorEdit2.putInt(r6."fps_limit", 60);
                                            editorEdit2.putInt(r6."chat_strings", 5);
                                            editorEdit2.putFloat(r6."font_size", 16.0f);
                                            editorEdit2.putInt(r6."chat_posx", 100);
                                            editorEdit2.putInt(r6."chat_posy", 10);
                                            editorEdit2.putInt(r6."chat_sizex", 400);
                                            editorEdit2.putInt(r6."chat_sizey", 150);
                                            editorEdit2.putInt(r6."cursor_key", 106);
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit3 = settingsPageFragment2.J0.edit();
                                            editorEdit3.putString(r6."files_type", r6."lite");
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var3.o();
                        } else {
                            settingsPageFragment.A0.setChecked(true);
                        }
                        break;
                    case 3:
                        settingsPageFragment.B0.setChecked(false);
                        int i17 = Integer.parseInt(settingsPageFragment.C0.getText().toString());
                        if (i17 > 5) {
                            int i18 = i17 - 1;
                            settingsPageFragment.C0.setText(String.valueOf(i18));
                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(i18, r6."page_size");
                            SharedPreferences.Editor editorEdit = settingsPageFragment.J0.edit();
                            editorEdit.putInt(r6."chat_strings", i18);
                            editorEdit.apply();
                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                            break;
                        }
                        break;
                    default:
                        settingsPageFragment.D0.setChecked(false);
                        int i19 = Integer.parseInt(settingsPageFragment.C0.getText().toString());
                        if (i19 < 20) {
                            int i20 = i19 + 1;
                            settingsPageFragment.C0.setText(String.valueOf(i20));
                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(i20, r6."page_size");
                            SharedPreferences.Editor editorEdit2 = settingsPageFragment.J0.edit();
                            editorEdit2.putInt(r6."chat_strings", i20);
                            editorEdit2.apply();
                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                            break;
                        }
                        break;
                }
            }
        });
        float fD = e.d("chat_posx", 350.0f);
        float fD2 = e.d("chat_posy", 10.0f);
        int iE = e.e(10, "page_size");
        SharedPreferences.Editor editorEdit = this.J0.edit();
        editorEdit.putInt("chat_posx", (int) fD);
        editorEdit.putInt("chat_posy", (int) fD2);
        editorEdit.putInt("chat_strings", iE);
        editorEdit.apply();
        I();
        this.f3567m0.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: w6.f
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i10, long j5) {
                SettingsPageFragment settingsPageFragment = this.f10438s;
                SharedPreferences.Editor editorEdit2 = settingsPageFragment.J0.edit();
                editorEdit2.putInt(r6."samp_version", i10);
                editorEdit2.apply();
                com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
            }
        });
        final int i10 = 4;
        this.f3573s0.setOnCheckedChangeListener(new d(i10, this));
        this.f3574t0.setOnCheckedChangeListener(new d(5, this));
        this.f3569o0.setOnCheckedChangeListener(new d(6, this));
        this.f3570p0.setOnCheckedChangeListener(new d(7, this));
        this.f3571q0.setOnCheckedChangeListener(new d(8, this));
        this.f3568n0.setOnCheckedChangeListener(new d(9, this));
        this.f3572r0.setOnCheckedChangeListener(new d(10, this));
        this.f3575u0.setOnCheckedChangeListener(new d(11, this));
        this.f3576v0.setOnCheckedChangeListener(new d(i9, this));
        final int i11 = 1;
        this.f3577w0.setOnCheckedChangeListener(new d(i11, this));
        final int i12 = 2;
        this.f3578x0.setOnCheckedChangeListener(new d(i12, this));
        final int i13 = 3;
        this.f3579y0.setOnCheckedChangeListener(new d(i13, this));
        this.f3580z0.setOnClickListener(new View.OnClickListener(this) { // from class: w6.c

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public final /* synthetic */ SettingsPageFragment f10433t;

            {
                this.f10433t = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i11;
                final int i15 = 1;
                final int i16 = 0;
                final SettingsPageFragment settingsPageFragment = this.f10433t;
                switch (i14) {
                    case 0:
                        int i17 = SettingsPageFragment.K0;
                        p0 p0Var = new p0(settingsPageFragment.B());
                        p0Var.n(r6."Settings:");
                        p0Var.k(r6."Are you sure you want to restore to default settings? (This action will not delete your game files)");
                        final int i18 = 2;
                        p0Var.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i19) {
                                int i110 = i18;
                                SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                switch (i110) {
                                    case 0:
                                        SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                        editorEdit2.putString(r6."files_type", r6."full");
                                        editorEdit2.apply();
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                        dialogInterface.dismiss();
                                        settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                        settingsPageFragment2.B().finish();
                                        break;
                                    case 1:
                                        settingsPageFragment2.f3580z0.setChecked(false);
                                        dialogInterface.dismiss();
                                        break;
                                    case 2:
                                        int i111 = SettingsPageFragment.K0;
                                        Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                        Context contextC = settingsPageFragment2.C();
                                        File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                        System.out.println(r6."restoreSettings");
                                        SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                        editorEdit3.putString(r6."nick_name", r6."samp_player");
                                        editorEdit3.putInt(r6."samp_version", 0);
                                        editorEdit3.putBoolean(r6."new_interface", false);
                                        editorEdit3.putBoolean(r6."system_keyboard", true);
                                        editorEdit3.putBoolean(r6."timestamp", false);
                                        editorEdit3.putBoolean(r6."fullscreen", false);
                                        editorEdit3.putBoolean(r6."fast_connect", false);
                                        editorEdit3.putBoolean(r6."voice_chat", false);
                                        editorEdit3.putBoolean(r6."display_fps", false);
                                        editorEdit3.putBoolean(r6."cleo_scripts", false);
                                        editorEdit3.putBoolean(r6."aml_scripts", false);
                                        editorEdit3.putBoolean(r6."monet_scripts", false);
                                        editorEdit3.putBoolean(r6."modloader", false);
                                        editorEdit3.putBoolean(r6."modify_files", true);
                                        editorEdit3.putInt(r6."fps_limit", 60);
                                        editorEdit3.putInt(r6."chat_strings", 5);
                                        editorEdit3.putFloat(r6."font_size", 16.0f);
                                        editorEdit3.putInt(r6."chat_posx", 100);
                                        editorEdit3.putInt(r6."chat_posy", 10);
                                        editorEdit3.putInt(r6."chat_sizex", 400);
                                        editorEdit3.putInt(r6."chat_sizey", 150);
                                        editorEdit3.putInt(r6."cursor_key", 106);
                                        editorEdit3.apply();
                                        com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                        com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                        com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                        com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                        settingsPageFragment2.I();
                                        dialogInterface.dismiss();
                                        break;
                                    case 3:
                                        SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                        editorEdit4.putString(r6."files_type", r6."lite");
                                        editorEdit4.apply();
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                        dialogInterface.dismiss();
                                        settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                        settingsPageFragment2.B().finish();
                                        break;
                                    default:
                                        settingsPageFragment2.A0.setChecked(false);
                                        dialogInterface.dismiss();
                                        break;
                                }
                            }
                        });
                        p0Var.l(r6."No", new h(i16));
                        p0Var.o();
                        break;
                    case 1:
                        if (!settingsPageFragment.J0.getString(r6."files_type", r6."none").equals(r6."full")) {
                            p0 p0Var2 = new p0(settingsPageFragment.B());
                            p0Var2.n(r6."Warning:");
                            p0Var2.k(r6."Are you sure you want to change the game files to full? (2.3GB)");
                            p0Var2.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i19) {
                                    int i110 = i16;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i110) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i111 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var2.l(r6."No", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i19) {
                                    int i110 = i15;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i110) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i111 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var2.o();
                        } else {
                            settingsPageFragment.f3580z0.setChecked(true);
                        }
                        break;
                    case 2:
                        if (!settingsPageFragment.J0.getString(r6."files_type", r6."none").equals(r6."lite")) {
                            p0 p0Var3 = new p0(settingsPageFragment.B());
                            p0Var3.n(r6."Warning:");
                            p0Var3.k(r6."Are you sure you want to change the game files to lite? (900MB)");
                            final int i19 = 3;
                            p0Var3.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i110) {
                                    int i111 = i19;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i111) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i112 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            final int i110 = 4;
                            p0Var3.l(r6."No", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                    int i112 = i110;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i112) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i113 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var3.o();
                        } else {
                            settingsPageFragment.A0.setChecked(true);
                        }
                        break;
                    case 3:
                        settingsPageFragment.B0.setChecked(false);
                        int i111 = Integer.parseInt(settingsPageFragment.C0.getText().toString());
                        if (i111 > 5) {
                            int i112 = i111 - 1;
                            settingsPageFragment.C0.setText(String.valueOf(i112));
                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(i112, r6."page_size");
                            SharedPreferences.Editor editorEdit2 = settingsPageFragment.J0.edit();
                            editorEdit2.putInt(r6."chat_strings", i112);
                            editorEdit2.apply();
                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                            break;
                        }
                        break;
                    default:
                        settingsPageFragment.D0.setChecked(false);
                        int i113 = Integer.parseInt(settingsPageFragment.C0.getText().toString());
                        if (i113 < 20) {
                            int i20 = i113 + 1;
                            settingsPageFragment.C0.setText(String.valueOf(i20));
                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(i20, r6."page_size");
                            SharedPreferences.Editor editorEdit3 = settingsPageFragment.J0.edit();
                            editorEdit3.putInt(r6."chat_strings", i20);
                            editorEdit3.apply();
                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                            break;
                        }
                        break;
                }
            }
        });
        this.A0.setOnClickListener(new View.OnClickListener(this) { // from class: w6.c

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public final /* synthetic */ SettingsPageFragment f10433t;

            {
                this.f10433t = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i12;
                final int i15 = 1;
                final int i16 = 0;
                final SettingsPageFragment settingsPageFragment = this.f10433t;
                switch (i14) {
                    case 0:
                        int i17 = SettingsPageFragment.K0;
                        p0 p0Var = new p0(settingsPageFragment.B());
                        p0Var.n(r6."Settings:");
                        p0Var.k(r6."Are you sure you want to restore to default settings? (This action will not delete your game files)");
                        final int i18 = 2;
                        p0Var.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i111) {
                                int i112 = i18;
                                SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                switch (i112) {
                                    case 0:
                                        SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                        editorEdit2.putString(r6."files_type", r6."full");
                                        editorEdit2.apply();
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                        dialogInterface.dismiss();
                                        settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                        settingsPageFragment2.B().finish();
                                        break;
                                    case 1:
                                        settingsPageFragment2.f3580z0.setChecked(false);
                                        dialogInterface.dismiss();
                                        break;
                                    case 2:
                                        int i113 = SettingsPageFragment.K0;
                                        Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                        Context contextC = settingsPageFragment2.C();
                                        File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                        System.out.println(r6."restoreSettings");
                                        SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                        editorEdit3.putString(r6."nick_name", r6."samp_player");
                                        editorEdit3.putInt(r6."samp_version", 0);
                                        editorEdit3.putBoolean(r6."new_interface", false);
                                        editorEdit3.putBoolean(r6."system_keyboard", true);
                                        editorEdit3.putBoolean(r6."timestamp", false);
                                        editorEdit3.putBoolean(r6."fullscreen", false);
                                        editorEdit3.putBoolean(r6."fast_connect", false);
                                        editorEdit3.putBoolean(r6."voice_chat", false);
                                        editorEdit3.putBoolean(r6."display_fps", false);
                                        editorEdit3.putBoolean(r6."cleo_scripts", false);
                                        editorEdit3.putBoolean(r6."aml_scripts", false);
                                        editorEdit3.putBoolean(r6."monet_scripts", false);
                                        editorEdit3.putBoolean(r6."modloader", false);
                                        editorEdit3.putBoolean(r6."modify_files", true);
                                        editorEdit3.putInt(r6."fps_limit", 60);
                                        editorEdit3.putInt(r6."chat_strings", 5);
                                        editorEdit3.putFloat(r6."font_size", 16.0f);
                                        editorEdit3.putInt(r6."chat_posx", 100);
                                        editorEdit3.putInt(r6."chat_posy", 10);
                                        editorEdit3.putInt(r6."chat_sizex", 400);
                                        editorEdit3.putInt(r6."chat_sizey", 150);
                                        editorEdit3.putInt(r6."cursor_key", 106);
                                        editorEdit3.apply();
                                        com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                        com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                        com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                        com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                        settingsPageFragment2.I();
                                        dialogInterface.dismiss();
                                        break;
                                    case 3:
                                        SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                        editorEdit4.putString(r6."files_type", r6."lite");
                                        editorEdit4.apply();
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                        dialogInterface.dismiss();
                                        settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                        settingsPageFragment2.B().finish();
                                        break;
                                    default:
                                        settingsPageFragment2.A0.setChecked(false);
                                        dialogInterface.dismiss();
                                        break;
                                }
                            }
                        });
                        p0Var.l(r6."No", new h(i16));
                        p0Var.o();
                        break;
                    case 1:
                        if (!settingsPageFragment.J0.getString(r6."files_type", r6."none").equals(r6."full")) {
                            p0 p0Var2 = new p0(settingsPageFragment.B());
                            p0Var2.n(r6."Warning:");
                            p0Var2.k(r6."Are you sure you want to change the game files to full? (2.3GB)");
                            p0Var2.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                    int i112 = i16;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i112) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i113 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var2.l(r6."No", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                    int i112 = i15;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i112) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i113 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var2.o();
                        } else {
                            settingsPageFragment.f3580z0.setChecked(true);
                        }
                        break;
                    case 2:
                        if (!settingsPageFragment.J0.getString(r6."files_type", r6."none").equals(r6."lite")) {
                            p0 p0Var3 = new p0(settingsPageFragment.B());
                            p0Var3.n(r6."Warning:");
                            p0Var3.k(r6."Are you sure you want to change the game files to lite? (900MB)");
                            final int i19 = 3;
                            p0Var3.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                    int i112 = i19;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i112) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i113 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            final int i110 = 4;
                            p0Var3.l(r6."No", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                    int i112 = i110;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i112) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i113 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var3.o();
                        } else {
                            settingsPageFragment.A0.setChecked(true);
                        }
                        break;
                    case 3:
                        settingsPageFragment.B0.setChecked(false);
                        int i111 = Integer.parseInt(settingsPageFragment.C0.getText().toString());
                        if (i111 > 5) {
                            int i112 = i111 - 1;
                            settingsPageFragment.C0.setText(String.valueOf(i112));
                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(i112, r6."page_size");
                            SharedPreferences.Editor editorEdit2 = settingsPageFragment.J0.edit();
                            editorEdit2.putInt(r6."chat_strings", i112);
                            editorEdit2.apply();
                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                            break;
                        }
                        break;
                    default:
                        settingsPageFragment.D0.setChecked(false);
                        int i113 = Integer.parseInt(settingsPageFragment.C0.getText().toString());
                        if (i113 < 20) {
                            int i20 = i113 + 1;
                            settingsPageFragment.C0.setText(String.valueOf(i20));
                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(i20, r6."page_size");
                            SharedPreferences.Editor editorEdit3 = settingsPageFragment.J0.edit();
                            editorEdit3.putInt(r6."chat_strings", i20);
                            editorEdit3.apply();
                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                            break;
                        }
                        break;
                }
            }
        });
        this.B0.setOnClickListener(new View.OnClickListener(this) { // from class: w6.c

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public final /* synthetic */ SettingsPageFragment f10433t;

            {
                this.f10433t = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i13;
                final int i15 = 1;
                final int i16 = 0;
                final SettingsPageFragment settingsPageFragment = this.f10433t;
                switch (i14) {
                    case 0:
                        int i17 = SettingsPageFragment.K0;
                        p0 p0Var = new p0(settingsPageFragment.B());
                        p0Var.n(r6."Settings:");
                        p0Var.k(r6."Are you sure you want to restore to default settings? (This action will not delete your game files)");
                        final int i18 = 2;
                        p0Var.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i111) {
                                int i112 = i18;
                                SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                switch (i112) {
                                    case 0:
                                        SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                        editorEdit2.putString(r6."files_type", r6."full");
                                        editorEdit2.apply();
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                        dialogInterface.dismiss();
                                        settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                        settingsPageFragment2.B().finish();
                                        break;
                                    case 1:
                                        settingsPageFragment2.f3580z0.setChecked(false);
                                        dialogInterface.dismiss();
                                        break;
                                    case 2:
                                        int i113 = SettingsPageFragment.K0;
                                        Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                        Context contextC = settingsPageFragment2.C();
                                        File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                        System.out.println(r6."restoreSettings");
                                        SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                        editorEdit3.putString(r6."nick_name", r6."samp_player");
                                        editorEdit3.putInt(r6."samp_version", 0);
                                        editorEdit3.putBoolean(r6."new_interface", false);
                                        editorEdit3.putBoolean(r6."system_keyboard", true);
                                        editorEdit3.putBoolean(r6."timestamp", false);
                                        editorEdit3.putBoolean(r6."fullscreen", false);
                                        editorEdit3.putBoolean(r6."fast_connect", false);
                                        editorEdit3.putBoolean(r6."voice_chat", false);
                                        editorEdit3.putBoolean(r6."display_fps", false);
                                        editorEdit3.putBoolean(r6."cleo_scripts", false);
                                        editorEdit3.putBoolean(r6."aml_scripts", false);
                                        editorEdit3.putBoolean(r6."monet_scripts", false);
                                        editorEdit3.putBoolean(r6."modloader", false);
                                        editorEdit3.putBoolean(r6."modify_files", true);
                                        editorEdit3.putInt(r6."fps_limit", 60);
                                        editorEdit3.putInt(r6."chat_strings", 5);
                                        editorEdit3.putFloat(r6."font_size", 16.0f);
                                        editorEdit3.putInt(r6."chat_posx", 100);
                                        editorEdit3.putInt(r6."chat_posy", 10);
                                        editorEdit3.putInt(r6."chat_sizex", 400);
                                        editorEdit3.putInt(r6."chat_sizey", 150);
                                        editorEdit3.putInt(r6."cursor_key", 106);
                                        editorEdit3.apply();
                                        com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                        com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                        com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                        com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                        settingsPageFragment2.I();
                                        dialogInterface.dismiss();
                                        break;
                                    case 3:
                                        SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                        editorEdit4.putString(r6."files_type", r6."lite");
                                        editorEdit4.apply();
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                        dialogInterface.dismiss();
                                        settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                        settingsPageFragment2.B().finish();
                                        break;
                                    default:
                                        settingsPageFragment2.A0.setChecked(false);
                                        dialogInterface.dismiss();
                                        break;
                                }
                            }
                        });
                        p0Var.l(r6."No", new h(i16));
                        p0Var.o();
                        break;
                    case 1:
                        if (!settingsPageFragment.J0.getString(r6."files_type", r6."none").equals(r6."full")) {
                            p0 p0Var2 = new p0(settingsPageFragment.B());
                            p0Var2.n(r6."Warning:");
                            p0Var2.k(r6."Are you sure you want to change the game files to full? (2.3GB)");
                            p0Var2.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                    int i112 = i16;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i112) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i113 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var2.l(r6."No", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                    int i112 = i15;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i112) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i113 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var2.o();
                        } else {
                            settingsPageFragment.f3580z0.setChecked(true);
                        }
                        break;
                    case 2:
                        if (!settingsPageFragment.J0.getString(r6."files_type", r6."none").equals(r6."lite")) {
                            p0 p0Var3 = new p0(settingsPageFragment.B());
                            p0Var3.n(r6."Warning:");
                            p0Var3.k(r6."Are you sure you want to change the game files to lite? (900MB)");
                            final int i19 = 3;
                            p0Var3.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                    int i112 = i19;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i112) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i113 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            final int i110 = 4;
                            p0Var3.l(r6."No", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                    int i112 = i110;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i112) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i113 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var3.o();
                        } else {
                            settingsPageFragment.A0.setChecked(true);
                        }
                        break;
                    case 3:
                        settingsPageFragment.B0.setChecked(false);
                        int i111 = Integer.parseInt(settingsPageFragment.C0.getText().toString());
                        if (i111 > 5) {
                            int i112 = i111 - 1;
                            settingsPageFragment.C0.setText(String.valueOf(i112));
                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(i112, r6."page_size");
                            SharedPreferences.Editor editorEdit2 = settingsPageFragment.J0.edit();
                            editorEdit2.putInt(r6."chat_strings", i112);
                            editorEdit2.apply();
                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                            break;
                        }
                        break;
                    default:
                        settingsPageFragment.D0.setChecked(false);
                        int i113 = Integer.parseInt(settingsPageFragment.C0.getText().toString());
                        if (i113 < 20) {
                            int i20 = i113 + 1;
                            settingsPageFragment.C0.setText(String.valueOf(i20));
                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(i20, r6."page_size");
                            SharedPreferences.Editor editorEdit3 = settingsPageFragment.J0.edit();
                            editorEdit3.putInt(r6."chat_strings", i20);
                            editorEdit3.apply();
                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                            break;
                        }
                        break;
                }
            }
        });
        this.D0.setOnClickListener(new View.OnClickListener(this) { // from class: w6.c

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public final /* synthetic */ SettingsPageFragment f10433t;

            {
                this.f10433t = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i10;
                final int i15 = 1;
                final int i16 = 0;
                final SettingsPageFragment settingsPageFragment = this.f10433t;
                switch (i14) {
                    case 0:
                        int i17 = SettingsPageFragment.K0;
                        p0 p0Var = new p0(settingsPageFragment.B());
                        p0Var.n(r6."Settings:");
                        p0Var.k(r6."Are you sure you want to restore to default settings? (This action will not delete your game files)");
                        final int i18 = 2;
                        p0Var.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i111) {
                                int i112 = i18;
                                SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                switch (i112) {
                                    case 0:
                                        SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                        editorEdit2.putString(r6."files_type", r6."full");
                                        editorEdit2.apply();
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                        dialogInterface.dismiss();
                                        settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                        settingsPageFragment2.B().finish();
                                        break;
                                    case 1:
                                        settingsPageFragment2.f3580z0.setChecked(false);
                                        dialogInterface.dismiss();
                                        break;
                                    case 2:
                                        int i113 = SettingsPageFragment.K0;
                                        Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                        Context contextC = settingsPageFragment2.C();
                                        File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                        System.out.println(r6."restoreSettings");
                                        SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                        editorEdit3.putString(r6."nick_name", r6."samp_player");
                                        editorEdit3.putInt(r6."samp_version", 0);
                                        editorEdit3.putBoolean(r6."new_interface", false);
                                        editorEdit3.putBoolean(r6."system_keyboard", true);
                                        editorEdit3.putBoolean(r6."timestamp", false);
                                        editorEdit3.putBoolean(r6."fullscreen", false);
                                        editorEdit3.putBoolean(r6."fast_connect", false);
                                        editorEdit3.putBoolean(r6."voice_chat", false);
                                        editorEdit3.putBoolean(r6."display_fps", false);
                                        editorEdit3.putBoolean(r6."cleo_scripts", false);
                                        editorEdit3.putBoolean(r6."aml_scripts", false);
                                        editorEdit3.putBoolean(r6."monet_scripts", false);
                                        editorEdit3.putBoolean(r6."modloader", false);
                                        editorEdit3.putBoolean(r6."modify_files", true);
                                        editorEdit3.putInt(r6."fps_limit", 60);
                                        editorEdit3.putInt(r6."chat_strings", 5);
                                        editorEdit3.putFloat(r6."font_size", 16.0f);
                                        editorEdit3.putInt(r6."chat_posx", 100);
                                        editorEdit3.putInt(r6."chat_posy", 10);
                                        editorEdit3.putInt(r6."chat_sizex", 400);
                                        editorEdit3.putInt(r6."chat_sizey", 150);
                                        editorEdit3.putInt(r6."cursor_key", 106);
                                        editorEdit3.apply();
                                        com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                        com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                        com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                        com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                        settingsPageFragment2.I();
                                        dialogInterface.dismiss();
                                        break;
                                    case 3:
                                        SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                        editorEdit4.putString(r6."files_type", r6."lite");
                                        editorEdit4.apply();
                                        com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                        dialogInterface.dismiss();
                                        settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                        settingsPageFragment2.B().finish();
                                        break;
                                    default:
                                        settingsPageFragment2.A0.setChecked(false);
                                        dialogInterface.dismiss();
                                        break;
                                }
                            }
                        });
                        p0Var.l(r6."No", new h(i16));
                        p0Var.o();
                        break;
                    case 1:
                        if (!settingsPageFragment.J0.getString(r6."files_type", r6."none").equals(r6."full")) {
                            p0 p0Var2 = new p0(settingsPageFragment.B());
                            p0Var2.n(r6."Warning:");
                            p0Var2.k(r6."Are you sure you want to change the game files to full? (2.3GB)");
                            p0Var2.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                    int i112 = i16;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i112) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i113 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var2.l(r6."No", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                    int i112 = i15;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i112) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i113 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var2.o();
                        } else {
                            settingsPageFragment.f3580z0.setChecked(true);
                        }
                        break;
                    case 2:
                        if (!settingsPageFragment.J0.getString(r6."files_type", r6."none").equals(r6."lite")) {
                            p0 p0Var3 = new p0(settingsPageFragment.B());
                            p0Var3.n(r6."Warning:");
                            p0Var3.k(r6."Are you sure you want to change the game files to lite? (900MB)");
                            final int i19 = 3;
                            p0Var3.m(r6."Yes", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                    int i112 = i19;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i112) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i113 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            final int i110 = 4;
                            p0Var3.l(r6."No", new DialogInterface.OnClickListener() { // from class: w6.g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                    int i112 = i110;
                                    SettingsPageFragment settingsPageFragment2 = settingsPageFragment;
                                    switch (i112) {
                                        case 0:
                                            SharedPreferences.Editor editorEdit2 = settingsPageFragment2.J0.edit();
                                            editorEdit2.putString(r6."files_type", r6."full");
                                            editorEdit2.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        case 1:
                                            settingsPageFragment2.f3580z0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                        case 2:
                                            int i113 = SettingsPageFragment.K0;
                                            Toaskotlinx.coroutines.sync.MutexImplakeText(settingsPageFragment2.e(), r6."Successfully restored to default settings.", 1).show();
                                            Context contextC = settingsPageFragment2.C();
                                            File file = com.nezukosamp.recovered.SettingsHelper.gameDataDir;
                                            System.out.println(r6."restoreSettings");
                                            SharedPreferences.Editor editorEdit3 = contextC.getSharedPreferences(r6."samp_settings", 0).edit();
                                            editorEdit3.putString(r6."nick_name", r6."samp_player");
                                            editorEdit3.putInt(r6."samp_version", 0);
                                            editorEdit3.putBoolean(r6."new_interface", false);
                                            editorEdit3.putBoolean(r6."system_keyboard", true);
                                            editorEdit3.putBoolean(r6."timestamp", false);
                                            editorEdit3.putBoolean(r6."fullscreen", false);
                                            editorEdit3.putBoolean(r6."fast_connect", false);
                                            editorEdit3.putBoolean(r6."voice_chat", false);
                                            editorEdit3.putBoolean(r6."display_fps", false);
                                            editorEdit3.putBoolean(r6."cleo_scripts", false);
                                            editorEdit3.putBoolean(r6."aml_scripts", false);
                                            editorEdit3.putBoolean(r6."monet_scripts", false);
                                            editorEdit3.putBoolean(r6."modloader", false);
                                            editorEdit3.putBoolean(r6."modify_files", true);
                                            editorEdit3.putInt(r6."fps_limit", 60);
                                            editorEdit3.putInt(r6."chat_strings", 5);
                                            editorEdit3.putFloat(r6."font_size", 16.0f);
                                            editorEdit3.putInt(r6."chat_posx", 100);
                                            editorEdit3.putInt(r6."chat_posy", 10);
                                            editorEdit3.putInt(r6."chat_sizex", 400);
                                            editorEdit3.putInt(r6."chat_sizey", 150);
                                            editorEdit3.putInt(r6."cursor_key", 106);
                                            editorEdit3.apply();
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posx", 350.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putFloatSetting(r6."chat_posy", 10.0f);
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(10, r6."page_size");
                                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(106, r6."cursor_key");
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(contextC);
                                            settingsPageFragment2.I();
                                            dialogInterface.dismiss();
                                            break;
                                        case 3:
                                            SharedPreferences.Editor editorEdit4 = settingsPageFragment2.J0.edit();
                                            editorEdit4.putString(r6."files_type", r6."lite");
                                            editorEdit4.apply();
                                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment2.e());
                                            dialogInterface.dismiss();
                                            settingsPageFragment2.H(new Intent(settingsPageFragment2.e(), (Class<?>) SplashActivity.class));
                                            settingsPageFragment2.B().finish();
                                            break;
                                        default:
                                            settingsPageFragment2.A0.setChecked(false);
                                            dialogInterface.dismiss();
                                            break;
                                    }
                                }
                            });
                            p0Var3.o();
                        } else {
                            settingsPageFragment.A0.setChecked(true);
                        }
                        break;
                    case 3:
                        settingsPageFragment.B0.setChecked(false);
                        int i111 = Integer.parseInt(settingsPageFragment.C0.getText().toString());
                        if (i111 > 5) {
                            int i112 = i111 - 1;
                            settingsPageFragment.C0.setText(String.valueOf(i112));
                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(i112, r6."page_size");
                            SharedPreferences.Editor editorEdit2 = settingsPageFragment.J0.edit();
                            editorEdit2.putInt(r6."chat_strings", i112);
                            editorEdit2.apply();
                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                            break;
                        }
                        break;
                    default:
                        settingsPageFragment.D0.setChecked(false);
                        int i113 = Integer.parseInt(settingsPageFragment.C0.getText().toString());
                        if (i113 < 20) {
                            int i20 = i113 + 1;
                            settingsPageFragment.C0.setText(String.valueOf(i20));
                            com.nezukosamp.recovered.SettingsHelper.putIntSetting(i20, r6."page_size");
                            SharedPreferences.Editor editorEdit3 = settingsPageFragment.J0.edit();
                            editorEdit3.putInt(r6."chat_strings", i20);
                            editorEdit3.apply();
                            com.nezukosamp.recovered.SettingsHelper.syncSettingsToJson(settingsPageFragment.e());
                            break;
                        }
                        break;
                }
            }
        });
        this.E0.setOnEditorActionListener(new com.nezukosamp.recovered.DialogSettingsEditorActionLambda(i9, this));
        this.E0.addTextChangedListener(new i(this, i9));
        this.F0.setOnEditorActionListener(new com.nezukosamp.recovered.DialogSettingsEditorActionLambda(i11, this));
        this.F0.addTextChangedListener(new i(this, i11));
        this.G0.setOnEditorActionListener(new com.nezukosamp.recovered.DialogSettingsEditorActionLambda(i12, this));
        this.G0.addTextChangedListener(new i(this, i12));
        this.H0.setOnEditorActionListener(new com.nezukosamp.recovered.DialogSettingsEditorActionLambda(i13, this));
        this.H0.addTextChangedListener(new i(this, i13));
        this.I0.setOnEditorActionListener(new com.nezukosamp.recovered.DialogSettingsEditorActionLambda(i10, this));
        this.I0.addTextChangedListener(new i(this, i10));
        return viewInflate;
    }
}
