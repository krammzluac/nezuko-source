// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.button.MaterialButton;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.button.MaterialButtonToggleGroup;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.divider.MaterialDivider;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.materialswitch.MaterialSwitch;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textfield.MaterialAutoCompleteTextView;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textfield.TextInputEditText;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textfield.TextInputLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textview.MaterialTextView;
import com.nezukosamp.game.R;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.DatabindingParcelZipOkHttp;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentSettingsPageBinding {
    public final MaterialSwitch amlSwitch;
    public final MaterialButton chatMinus;
    public final MaterialButton chatPlus;
    public final MaterialButton chatStrings;
    public final TextInputEditText chatposx;
    public final TextInputLayout chatposxLayout;
    public final TextInputEditText chatposy;
    public final TextInputLayout chatposyLayout;
    public final TextInputEditText chatsizex;
    public final TextInputLayout chatsizexLayout;
    public final TextInputEditText chatsizey;
    public final TextInputLayout chatsizeyLayout;
    public final MaterialButtonToggleGroup chatstringsLayout;
    public final MaterialTextView chatstringsTitle;
    public final MaterialSwitch cleoSwitch;
    public final MaterialButton dataFull;
    public final MaterialButton dataLite;
    public final MaterialButtonToggleGroup datatypeLayout;
    public final MaterialTextView datatypeTitle;
    public final MaterialSwitch displayfpsSwitch;
    public final MaterialSwitch fastconnectSwitch;
    public final TextInputEditText fontsize;
    public final TextInputLayout fontsizeLayout;
    public final MaterialTextView fontsizeTitle;
    public final MaterialSwitch fullscreenSwitch;
    public final MaterialSwitch modifySwitch;
    public final MaterialSwitch modloaderSwitch;
    public final MaterialSwitch monetSwitch;
    public final MaterialSwitch newinterfaceSwitch;
    public final MaterialButton restoreButton;
    private final FrameLayout rootView;
    public final MaterialAutoCompleteTextView sampVersion;
    public final RelativeLayout sampVersionLayout;
    public final TextInputLayout sampVersionSelector;
    public final MaterialTextView sampVersionText;
    public final MaterialSwitch systemkeyboardSwitch;
    public final MaterialSwitch timestampSwitch;
    public final MaterialTextView title;
    public final MaterialDivider titleDivider;
    public final MaterialSwitch voiceSwitch;

    private FragmentSettingsPageBinding(FrameLayout frameLayout, MaterialSwitch materialSwitch, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, TextInputEditText textInputEditText, TextInputLayout textInputLayout, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, TextInputEditText textInputEditText3, TextInputLayout textInputLayout3, TextInputEditText textInputEditText4, TextInputLayout textInputLayout4, MaterialButtonToggleGroup materialButtonToggleGroup, MaterialTextView materialTextView, MaterialSwitch materialSwitch2, MaterialButton materialButton4, MaterialButton materialButton5, MaterialButtonToggleGroup materialButtonToggleGroup2, MaterialTextView materialTextView2, MaterialSwitch materialSwitch3, MaterialSwitch materialSwitch4, TextInputEditText textInputEditText5, TextInputLayout textInputLayout5, MaterialTextView materialTextView3, MaterialSwitch materialSwitch5, MaterialSwitch materialSwitch6, MaterialSwitch materialSwitch7, MaterialSwitch materialSwitch8, MaterialSwitch materialSwitch9, MaterialButton materialButton6, MaterialAutoCompleteTextView materialAutoCompleteTextView, RelativeLayout relativeLayout, TextInputLayout textInputLayout6, MaterialTextView materialTextView4, MaterialSwitch materialSwitch10, MaterialSwitch materialSwitch11, MaterialTextView materialTextView5, MaterialDivider materialDivider, MaterialSwitch materialSwitch12) {
        this.rootView = frameLayout;
        this.amlSwitch = materialSwitch;
        this.chatMinus = materialButton;
        this.chatPlus = materialButton2;
        this.chatStrings = materialButton3;
        this.chatposx = textInputEditText;
        this.chatposxLayout = textInputLayout;
        this.chatposy = textInputEditText2;
        this.chatposyLayout = textInputLayout2;
        this.chatsizex = textInputEditText3;
        this.chatsizexLayout = textInputLayout3;
        this.chatsizey = textInputEditText4;
        this.chatsizeyLayout = textInputLayout4;
        this.chatstringsLayout = materialButtonToggleGroup;
        this.chatstringsTitle = materialTextView;
        this.cleoSwitch = materialSwitch2;
        this.dataFull = materialButton4;
        this.dataLite = materialButton5;
        this.datatypeLayout = materialButtonToggleGroup2;
        this.datatypeTitle = materialTextView2;
        this.displayfpsSwitch = materialSwitch3;
        this.fastconnectSwitch = materialSwitch4;
        this.fontsize = textInputEditText5;
        this.fontsizeLayout = textInputLayout5;
        this.fontsizeTitle = materialTextView3;
        this.fullscreenSwitch = materialSwitch5;
        this.modifySwitch = materialSwitch6;
        this.modloaderSwitch = materialSwitch7;
        this.monetSwitch = materialSwitch8;
        this.newinterfaceSwitch = materialSwitch9;
        this.restoreButton = materialButton6;
        this.sampVersion = materialAutoCompleteTextView;
        this.sampVersionLayout = relativeLayout;
        this.sampVersionSelector = textInputLayout6;
        this.sampVersionText = materialTextView4;
        this.systemkeyboardSwitch = materialSwitch10;
        this.timestampSwitch = materialSwitch11;
        this.title = materialTextView5;
        this.titleDivider = materialDivider;
        this.voiceSwitch = materialSwitch12;
    }

    public static FragmentSettingsPageBinding bind(View view) {
        int i9 = R.id.aml_switch;
        MaterialSwitch materialSwitch = (MaterialSwitch) l.h(view, i9);
        if (materialSwitch != null) {
            i9 = R.id.chat_minus;
            MaterialButton materialButton = (MaterialButton) l.h(view, i9);
            if (materialButton != null) {
                i9 = R.id.chat_plus;
                MaterialButton materialButton2 = (MaterialButton) l.h(view, i9);
                if (materialButton2 != null) {
                    i9 = R.id.chat_strings;
                    MaterialButton materialButton3 = (MaterialButton) l.h(view, i9);
                    if (materialButton3 != null) {
                        i9 = R.id.chatposx;
                        TextInputEditText textInputEditText = (TextInputEditText) l.h(view, i9);
                        if (textInputEditText != null) {
                            i9 = R.id.chatposx_layout;
                            TextInputLayout textInputLayout = (TextInputLayout) l.h(view, i9);
                            if (textInputLayout != null) {
                                i9 = R.id.chatposy;
                                TextInputEditText textInputEditText2 = (TextInputEditText) l.h(view, i9);
                                if (textInputEditText2 != null) {
                                    i9 = R.id.chatposy_layout;
                                    TextInputLayout textInputLayout2 = (TextInputLayout) l.h(view, i9);
                                    if (textInputLayout2 != null) {
                                        i9 = R.id.chatsizex;
                                        TextInputEditText textInputEditText3 = (TextInputEditText) l.h(view, i9);
                                        if (textInputEditText3 != null) {
                                            i9 = R.id.chatsizex_layout;
                                            TextInputLayout textInputLayout3 = (TextInputLayout) l.h(view, i9);
                                            if (textInputLayout3 != null) {
                                                i9 = R.id.chatsizey;
                                                TextInputEditText textInputEditText4 = (TextInputEditText) l.h(view, i9);
                                                if (textInputEditText4 != null) {
                                                    i9 = R.id.chatsizey_layout;
                                                    TextInputLayout textInputLayout4 = (TextInputLayout) l.h(view, i9);
                                                    if (textInputLayout4 != null) {
                                                        i9 = R.id.chatstrings_layout;
                                                        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) l.h(view, i9);
                                                        if (materialButtonToggleGroup != null) {
                                                            i9 = R.id.chatstrings_title;
                                                            MaterialTextView materialTextView = (MaterialTextView) l.h(view, i9);
                                                            if (materialTextView != null) {
                                                                i9 = R.id.cleo_switch;
                                                                MaterialSwitch materialSwitch2 = (MaterialSwitch) l.h(view, i9);
                                                                if (materialSwitch2 != null) {
                                                                    i9 = R.id.data_full;
                                                                    MaterialButton materialButton4 = (MaterialButton) l.h(view, i9);
                                                                    if (materialButton4 != null) {
                                                                        i9 = R.id.data_lite;
                                                                        MaterialButton materialButton5 = (MaterialButton) l.h(view, i9);
                                                                        if (materialButton5 != null) {
                                                                            i9 = R.id.datatype_layout;
                                                                            MaterialButtonToggleGroup materialButtonToggleGroup2 = (MaterialButtonToggleGroup) l.h(view, i9);
                                                                            if (materialButtonToggleGroup2 != null) {
                                                                                i9 = R.id.datatype_title;
                                                                                MaterialTextView materialTextView2 = (MaterialTextView) l.h(view, i9);
                                                                                if (materialTextView2 != null) {
                                                                                    i9 = R.id.displayfps_switch;
                                                                                    MaterialSwitch materialSwitch3 = (MaterialSwitch) l.h(view, i9);
                                                                                    if (materialSwitch3 != null) {
                                                                                        i9 = R.id.fastconnect_switch;
                                                                                        MaterialSwitch materialSwitch4 = (MaterialSwitch) l.h(view, i9);
                                                                                        if (materialSwitch4 != null) {
                                                                                            i9 = R.id.fontsize;
                                                                                            TextInputEditText textInputEditText5 = (TextInputEditText) l.h(view, i9);
                                                                                            if (textInputEditText5 != null) {
                                                                                                i9 = R.id.fontsize_layout;
                                                                                                TextInputLayout textInputLayout5 = (TextInputLayout) l.h(view, i9);
                                                                                                if (textInputLayout5 != null) {
                                                                                                    i9 = R.id.fontsize_title;
                                                                                                    MaterialTextView materialTextView3 = (MaterialTextView) l.h(view, i9);
                                                                                                    if (materialTextView3 != null) {
                                                                                                        i9 = R.id.fullscreen_switch;
                                                                                                        MaterialSwitch materialSwitch5 = (MaterialSwitch) l.h(view, i9);
                                                                                                        if (materialSwitch5 != null) {
                                                                                                            i9 = R.iandroidx.appcompat.app.AppCompatDialogodify_switch;
                                                                                                            MaterialSwitch materialSwitch6 = (MaterialSwitch) l.h(view, i9);
                                                                                                            if (materialSwitch6 != null) {
                                                                                                                i9 = R.iandroidx.appcompat.app.AppCompatDialogodloader_switch;
                                                                                                                MaterialSwitch materialSwitch7 = (MaterialSwitch) l.h(view, i9);
                                                                                                                if (materialSwitch7 != null) {
                                                                                                                    i9 = R.iandroidx.appcompat.app.AppCompatDialogonet_switch;
                                                                                                                    MaterialSwitch materialSwitch8 = (MaterialSwitch) l.h(view, i9);
                                                                                                                    if (materialSwitch8 != null) {
                                                                                                                        i9 = R.id.newinterface_switch;
                                                                                                                        MaterialSwitch materialSwitch9 = (MaterialSwitch) l.h(view, i9);
                                                                                                                        if (materialSwitch9 != null) {
                                                                                                                            i9 = R.id.restore_button;
                                                                                                                            MaterialButton materialButton6 = (MaterialButton) l.h(view, i9);
                                                                                                                            if (materialButton6 != null) {
                                                                                                                                i9 = R.id.samp_version;
                                                                                                                                MaterialAutoCompleteTextView materialAutoCompleteTextView = (MaterialAutoCompleteTextView) l.h(view, i9);
                                                                                                                                if (materialAutoCompleteTextView != null) {
                                                                                                                                    i9 = R.id.samp_version_layout;
                                                                                                                                    RelativeLayout relativeLayout = (RelativeLayout) l.h(view, i9);
                                                                                                                                    if (relativeLayout != null) {
                                                                                                                                        i9 = R.id.samp_version_selector;
                                                                                                                                        TextInputLayout textInputLayout6 = (TextInputLayout) l.h(view, i9);
                                                                                                                                        if (textInputLayout6 != null) {
                                                                                                                                            i9 = R.id.samp_version_text;
                                                                                                                                            MaterialTextView materialTextView4 = (MaterialTextView) l.h(view, i9);
                                                                                                                                            if (materialTextView4 != null) {
                                                                                                                                                i9 = R.id.systemkeyboard_switch;
                                                                                                                                                MaterialSwitch materialSwitch10 = (MaterialSwitch) l.h(view, i9);
                                                                                                                                                if (materialSwitch10 != null) {
                                                                                                                                                    i9 = R.id.timestamp_switch;
                                                                                                                                                    MaterialSwitch materialSwitch11 = (MaterialSwitch) l.h(view, i9);
                                                                                                                                                    if (materialSwitch11 != null) {
                                                                                                                                                        i9 = R.id.title;
                                                                                                                                                        MaterialTextView materialTextView5 = (MaterialTextView) l.h(view, i9);
                                                                                                                                                        if (materialTextView5 != null) {
                                                                                                                                                            i9 = R.id.title_divider;
                                                                                                                                                            MaterialDivider materialDivider = (MaterialDivider) l.h(view, i9);
                                                                                                                                                            if (materialDivider != null) {
                                                                                                                                                                i9 = R.id.voice_switch;
                                                                                                                                                                MaterialSwitch materialSwitch12 = (MaterialSwitch) l.h(view, i9);
                                                                                                                                                                if (materialSwitch12 != null) {
                                                                                                                                                                    return new FragmentSettingsPageBinding((FrameLayout) view, materialSwitch, materialButton, materialButton2, materialButton3, textInputEditText, textInputLayout, textInputEditText2, textInputLayout2, textInputEditText3, textInputLayout3, textInputEditText4, textInputLayout4, materialButtonToggleGroup, materialTextView, materialSwitch2, materialButton4, materialButton5, materialButtonToggleGroup2, materialTextView2, materialSwitch3, materialSwitch4, textInputEditText5, textInputLayout5, materialTextView3, materialSwitch5, materialSwitch6, materialSwitch7, materialSwitch8, materialSwitch9, materialButton6, materialAutoCompleteTextView, relativeLayout, textInputLayout6, materialTextView4, materialSwitch10, materialSwitch11, materialTextView5, materialDivider, materialSwitch12);
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
    }

    public static FragmentSettingsPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentSettingsPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_settings_page, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
