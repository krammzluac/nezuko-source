// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.button.MaterialButton;
import com.nezukosamp.game.R;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;

/* JADX INFO: loaded from: classes.dex */
public class ButtonPanel {
    private final MaterialButton button_2;
    private final MaterialButton button_alt;
    private final MaterialButton button_c;
    private final MaterialButton button_esc;
    private final MaterialButton button_extend;
    private final MaterialButton button_f;
    private final MaterialButton button_g;
    private final MaterialButton button_h;
    private final MaterialButton button_n;
    private final MaterialButton button_spc;
    private final MaterialButton button_tab;
    private final MaterialButton button_y;
    private final ConstraintLayout buttonpanel_layout;
    private boolean extended = true;
    private Listener listener;

    public interface Listener {
        void _sendButtonPanelKey(int i9);
    }

    public ButtonPanel(Activity activity, final Listener listener) {
        this.listener = listener;
        ConstraintLayout constraintLayout = (ConstraintLayout) activity.getLayoutInflater().inflate(R.layout.activity_game_buttonpanel, (ViewGroup) null);
        this.buttonpanel_layout = constraintLayout;
        activity.addContentView(constraintLayout, new androidx.constraintlayout.widget.ConstraintLayout_LayoutParams(-1, -1));
        MaterialButton materialButton = (MaterialButton) constraintLayout.findViewById(R.id.button_extend);
        this.button_extend = materialButton;
        MaterialButton materialButton2 = (MaterialButton) constraintLayout.findViewById(R.id.button_esc);
        this.button_esc = materialButton2;
        MaterialButton materialButton3 = (MaterialButton) constraintLayout.findViewById(R.id.button_tab);
        this.button_tab = materialButton3;
        MaterialButton materialButton4 = (MaterialButton) constraintLayout.findViewById(R.id.button_alt);
        this.button_alt = materialButton4;
        MaterialButton materialButton5 = (MaterialButton) constraintLayout.findViewById(R.id.button_spc);
        this.button_spc = materialButton5;
        MaterialButton materialButton6 = (MaterialButton) constraintLayout.findViewById(R.id.button_f);
        this.button_f = materialButton6;
        MaterialButton materialButton7 = (MaterialButton) constraintLayout.findViewById(R.id.button_h);
        this.button_h = materialButton7;
        MaterialButton materialButton8 = (MaterialButton) constraintLayout.findViewById(R.id.button_2);
        this.button_2 = materialButton8;
        MaterialButton materialButton9 = (MaterialButton) constraintLayout.findViewById(R.id.button_y);
        this.button_y = materialButton9;
        MaterialButton materialButton10 = (MaterialButton) constraintLayout.findViewById(R.id.button_n);
        this.button_n = materialButton10;
        MaterialButton materialButton11 = (MaterialButton) constraintLayout.findViewById(R.id.button_c);
        this.button_c = materialButton11;
        MaterialButton materialButton12 = (MaterialButton) constraintLayout.findViewById(R.id.button_g);
        this.button_g = materialButton12;
        final int i9 = 3;
        materialButton.setOnClickListener(new v5.b(i9, this));
        final int i10 = 2;
        materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.nezukosamp.game.ui.widgets.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                ButtonPanel.Listener listener2 = listener;
                switch (i11) {
                    case 0:
                        listener2._sendButtonPanelKey(10);
                        break;
                    case 1:
                        listener2._sendButtonPanelKey(11);
                        break;
                    case 2:
                        listener2._sendButtonPanelKey(1);
                        break;
                    case 3:
                        listener2._sendButtonPanelKey(2);
                        break;
                    case 4:
                        listener2._sendButtonPanelKey(3);
                        break;
                    case 5:
                        listener2._sendButtonPanelKey(4);
                        break;
                    case 6:
                        listener2._sendButtonPanelKey(5);
                        break;
                    case 7:
                        listener2._sendButtonPanelKey(6);
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        listener2._sendButtonPanelKey(7);
                        break;
                    case 9:
                        listener2._sendButtonPanelKey(8);
                        break;
                    default:
                        listener2._sendButtonPanelKey(9);
                        break;
                }
            }
        });
        materialButton3.setOnClickListener(new View.OnClickListener() { // from class: com.nezukosamp.game.ui.widgets.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i9;
                ButtonPanel.Listener listener2 = listener;
                switch (i11) {
                    case 0:
                        listener2._sendButtonPanelKey(10);
                        break;
                    case 1:
                        listener2._sendButtonPanelKey(11);
                        break;
                    case 2:
                        listener2._sendButtonPanelKey(1);
                        break;
                    case 3:
                        listener2._sendButtonPanelKey(2);
                        break;
                    case 4:
                        listener2._sendButtonPanelKey(3);
                        break;
                    case 5:
                        listener2._sendButtonPanelKey(4);
                        break;
                    case 6:
                        listener2._sendButtonPanelKey(5);
                        break;
                    case 7:
                        listener2._sendButtonPanelKey(6);
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        listener2._sendButtonPanelKey(7);
                        break;
                    case 9:
                        listener2._sendButtonPanelKey(8);
                        break;
                    default:
                        listener2._sendButtonPanelKey(9);
                        break;
                }
            }
        });
        final int i11 = 4;
        materialButton4.setOnClickListener(new View.OnClickListener() { // from class: com.nezukosamp.game.ui.widgets.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = i11;
                ButtonPanel.Listener listener2 = listener;
                switch (i12) {
                    case 0:
                        listener2._sendButtonPanelKey(10);
                        break;
                    case 1:
                        listener2._sendButtonPanelKey(11);
                        break;
                    case 2:
                        listener2._sendButtonPanelKey(1);
                        break;
                    case 3:
                        listener2._sendButtonPanelKey(2);
                        break;
                    case 4:
                        listener2._sendButtonPanelKey(3);
                        break;
                    case 5:
                        listener2._sendButtonPanelKey(4);
                        break;
                    case 6:
                        listener2._sendButtonPanelKey(5);
                        break;
                    case 7:
                        listener2._sendButtonPanelKey(6);
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        listener2._sendButtonPanelKey(7);
                        break;
                    case 9:
                        listener2._sendButtonPanelKey(8);
                        break;
                    default:
                        listener2._sendButtonPanelKey(9);
                        break;
                }
            }
        });
        final int i12 = 5;
        materialButton5.setOnClickListener(new View.OnClickListener() { // from class: com.nezukosamp.game.ui.widgets.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i13 = i12;
                ButtonPanel.Listener listener2 = listener;
                switch (i13) {
                    case 0:
                        listener2._sendButtonPanelKey(10);
                        break;
                    case 1:
                        listener2._sendButtonPanelKey(11);
                        break;
                    case 2:
                        listener2._sendButtonPanelKey(1);
                        break;
                    case 3:
                        listener2._sendButtonPanelKey(2);
                        break;
                    case 4:
                        listener2._sendButtonPanelKey(3);
                        break;
                    case 5:
                        listener2._sendButtonPanelKey(4);
                        break;
                    case 6:
                        listener2._sendButtonPanelKey(5);
                        break;
                    case 7:
                        listener2._sendButtonPanelKey(6);
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        listener2._sendButtonPanelKey(7);
                        break;
                    case 9:
                        listener2._sendButtonPanelKey(8);
                        break;
                    default:
                        listener2._sendButtonPanelKey(9);
                        break;
                }
            }
        });
        final int i13 = 6;
        materialButton6.setOnClickListener(new View.OnClickListener() { // from class: com.nezukosamp.game.ui.widgets.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i14 = i13;
                ButtonPanel.Listener listener2 = listener;
                switch (i14) {
                    case 0:
                        listener2._sendButtonPanelKey(10);
                        break;
                    case 1:
                        listener2._sendButtonPanelKey(11);
                        break;
                    case 2:
                        listener2._sendButtonPanelKey(1);
                        break;
                    case 3:
                        listener2._sendButtonPanelKey(2);
                        break;
                    case 4:
                        listener2._sendButtonPanelKey(3);
                        break;
                    case 5:
                        listener2._sendButtonPanelKey(4);
                        break;
                    case 6:
                        listener2._sendButtonPanelKey(5);
                        break;
                    case 7:
                        listener2._sendButtonPanelKey(6);
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        listener2._sendButtonPanelKey(7);
                        break;
                    case 9:
                        listener2._sendButtonPanelKey(8);
                        break;
                    default:
                        listener2._sendButtonPanelKey(9);
                        break;
                }
            }
        });
        final int i14 = 7;
        materialButton7.setOnClickListener(new View.OnClickListener() { // from class: com.nezukosamp.game.ui.widgets.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i15 = i14;
                ButtonPanel.Listener listener2 = listener;
                switch (i15) {
                    case 0:
                        listener2._sendButtonPanelKey(10);
                        break;
                    case 1:
                        listener2._sendButtonPanelKey(11);
                        break;
                    case 2:
                        listener2._sendButtonPanelKey(1);
                        break;
                    case 3:
                        listener2._sendButtonPanelKey(2);
                        break;
                    case 4:
                        listener2._sendButtonPanelKey(3);
                        break;
                    case 5:
                        listener2._sendButtonPanelKey(4);
                        break;
                    case 6:
                        listener2._sendButtonPanelKey(5);
                        break;
                    case 7:
                        listener2._sendButtonPanelKey(6);
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        listener2._sendButtonPanelKey(7);
                        break;
                    case 9:
                        listener2._sendButtonPanelKey(8);
                        break;
                    default:
                        listener2._sendButtonPanelKey(9);
                        break;
                }
            }
        });
        final int i15 = 8;
        materialButton8.setOnClickListener(new View.OnClickListener() { // from class: com.nezukosamp.game.ui.widgets.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i16 = i15;
                ButtonPanel.Listener listener2 = listener;
                switch (i16) {
                    case 0:
                        listener2._sendButtonPanelKey(10);
                        break;
                    case 1:
                        listener2._sendButtonPanelKey(11);
                        break;
                    case 2:
                        listener2._sendButtonPanelKey(1);
                        break;
                    case 3:
                        listener2._sendButtonPanelKey(2);
                        break;
                    case 4:
                        listener2._sendButtonPanelKey(3);
                        break;
                    case 5:
                        listener2._sendButtonPanelKey(4);
                        break;
                    case 6:
                        listener2._sendButtonPanelKey(5);
                        break;
                    case 7:
                        listener2._sendButtonPanelKey(6);
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        listener2._sendButtonPanelKey(7);
                        break;
                    case 9:
                        listener2._sendButtonPanelKey(8);
                        break;
                    default:
                        listener2._sendButtonPanelKey(9);
                        break;
                }
            }
        });
        final int i16 = 9;
        materialButton9.setOnClickListener(new View.OnClickListener() { // from class: com.nezukosamp.game.ui.widgets.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i17 = i16;
                ButtonPanel.Listener listener2 = listener;
                switch (i17) {
                    case 0:
                        listener2._sendButtonPanelKey(10);
                        break;
                    case 1:
                        listener2._sendButtonPanelKey(11);
                        break;
                    case 2:
                        listener2._sendButtonPanelKey(1);
                        break;
                    case 3:
                        listener2._sendButtonPanelKey(2);
                        break;
                    case 4:
                        listener2._sendButtonPanelKey(3);
                        break;
                    case 5:
                        listener2._sendButtonPanelKey(4);
                        break;
                    case 6:
                        listener2._sendButtonPanelKey(5);
                        break;
                    case 7:
                        listener2._sendButtonPanelKey(6);
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        listener2._sendButtonPanelKey(7);
                        break;
                    case 9:
                        listener2._sendButtonPanelKey(8);
                        break;
                    default:
                        listener2._sendButtonPanelKey(9);
                        break;
                }
            }
        });
        final int i17 = 10;
        materialButton10.setOnClickListener(new View.OnClickListener() { // from class: com.nezukosamp.game.ui.widgets.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i18 = i17;
                ButtonPanel.Listener listener2 = listener;
                switch (i18) {
                    case 0:
                        listener2._sendButtonPanelKey(10);
                        break;
                    case 1:
                        listener2._sendButtonPanelKey(11);
                        break;
                    case 2:
                        listener2._sendButtonPanelKey(1);
                        break;
                    case 3:
                        listener2._sendButtonPanelKey(2);
                        break;
                    case 4:
                        listener2._sendButtonPanelKey(3);
                        break;
                    case 5:
                        listener2._sendButtonPanelKey(4);
                        break;
                    case 6:
                        listener2._sendButtonPanelKey(5);
                        break;
                    case 7:
                        listener2._sendButtonPanelKey(6);
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        listener2._sendButtonPanelKey(7);
                        break;
                    case 9:
                        listener2._sendButtonPanelKey(8);
                        break;
                    default:
                        listener2._sendButtonPanelKey(9);
                        break;
                }
            }
        });
        final int i18 = 0;
        materialButton11.setOnClickListener(new View.OnClickListener() { // from class: com.nezukosamp.game.ui.widgets.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i19 = i18;
                ButtonPanel.Listener listener2 = listener;
                switch (i19) {
                    case 0:
                        listener2._sendButtonPanelKey(10);
                        break;
                    case 1:
                        listener2._sendButtonPanelKey(11);
                        break;
                    case 2:
                        listener2._sendButtonPanelKey(1);
                        break;
                    case 3:
                        listener2._sendButtonPanelKey(2);
                        break;
                    case 4:
                        listener2._sendButtonPanelKey(3);
                        break;
                    case 5:
                        listener2._sendButtonPanelKey(4);
                        break;
                    case 6:
                        listener2._sendButtonPanelKey(5);
                        break;
                    case 7:
                        listener2._sendButtonPanelKey(6);
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        listener2._sendButtonPanelKey(7);
                        break;
                    case 9:
                        listener2._sendButtonPanelKey(8);
                        break;
                    default:
                        listener2._sendButtonPanelKey(9);
                        break;
                }
            }
        });
        final int i19 = 1;
        materialButton12.setOnClickListener(new View.OnClickListener() { // from class: com.nezukosamp.game.ui.widgets.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i110 = i19;
                ButtonPanel.Listener listener2 = listener;
                switch (i110) {
                    case 0:
                        listener2._sendButtonPanelKey(10);
                        break;
                    case 1:
                        listener2._sendButtonPanelKey(11);
                        break;
                    case 2:
                        listener2._sendButtonPanelKey(1);
                        break;
                    case 3:
                        listener2._sendButtonPanelKey(2);
                        break;
                    case 4:
                        listener2._sendButtonPanelKey(3);
                        break;
                    case 5:
                        listener2._sendButtonPanelKey(4);
                        break;
                    case 6:
                        listener2._sendButtonPanelKey(5);
                        break;
                    case 7:
                        listener2._sendButtonPanelKey(6);
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        listener2._sendButtonPanelKey(7);
                        break;
                    case 9:
                        listener2._sendButtonPanelKey(8);
                        break;
                    default:
                        listener2._sendButtonPanelKey(9);
                        break;
                }
            }
        });
        show(false);
        extend(false);
    }

    private void extend(boolean z) {
        this.extended = z;
        this.button_extend.setText(com.nezukosamp.recovered.StringDecryptor.decryptString(z ? -80453473780048L : -80466358681936L));
        this.button_esc.setVisibility(z ? 0 : 8);
        this.button_tab.setVisibility(z ? 0 : 8);
        this.button_alt.setVisibility(z ? 0 : 8);
        this.button_spc.setVisibility(z ? 0 : 8);
        this.button_f.setVisibility(z ? 0 : 8);
        this.button_h.setVisibility(z ? 0 : 8);
        this.button_2.setVisibility(z ? 0 : 8);
        this.button_y.setVisibility(z ? 0 : 8);
        this.button_n.setVisibility(z ? 0 : 8);
        this.button_c.setVisibility(z ? 0 : 8);
        this.button_g.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        extend(!this.extended);
    }

    public boolean isVisible() {
        return this.buttonpanel_layout.getVisibility() == 0;
    }

    public void show(boolean z) {
        this.buttonpanel_layout.setVisibility(z ? 0 : 8);
    }
}
