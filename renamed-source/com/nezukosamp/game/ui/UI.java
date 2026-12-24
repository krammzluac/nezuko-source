// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import recovered.androidx.activity.RunnableMergedBanyakLibrary;
import com.nezukosamp.game.SAMP;
import com.nezukosamp.game.ui.widgets.ButtonPanel;
import com.nezukosamp.game.ui.widgets.Chat;
import com.nezukosamp.game.ui.widgets.Dialog;
import com.nezukosamp.game.ui.widgets.HeightProvider;
import com.nezukosamp.game.ui.widgets.Keyboard;
import com.nezukosamp.game.ui.widgets.Scoreboard;
import com.nezukosamp.game.ui.widgets.WantedLevel;
import com.nezukosamp.recovered.StringDecryptor;
import t6.c;
import t6.d;
import t6.g;

/* JADX INFO: loaded from: classes.dex */
public class UI implements ButtonPanel.Listener, Dialog.Listener, Scoreboard.Listener, Keyboard.Listener, Chat.Listener, HeightProvider.Listener {
    private static final String TAG = "UI";
    private ButtonPanel buttonPanel;
    private Dialog dialog;
    private Keyboard keyboard;
    private final SAMP samp;
    private Scoreboard scoreboard;
    private WantedLevel wantedLevel;
    private Chat chat = null;
    private HeightProvider heightProvider = null;

    public interface Listener {
        void _keyboardSend(String str);
    }

    public UI(SAMP samp) {
        this.samp = samp;
    }

    private void addScoreboardPlayer(final int i9, final String str, final int i10, final int i11, final String str2) {
        Log.i("UI", "**** addScoreboardPlayer " + i9 + " " + str + " " + i10 + " " + i11 + " " + str2);
        this.samp.runOnUiThread(new Runnable() { // from class: t6.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f8808s.lambda$addScoreboardPlayer$5(i9, str, i10, i11, str2);
            }
        });
    }

    private native void keyboardSend(byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addChatMessage$15(SpannableString spannableString) {
        this.chat.addMessage(spannableString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addClientMessage$18(SpannableString spannableString) {
        this.chat.addMessage(spannableString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addDebugMessage$17(SpannableString spannableString) {
        this.chat.addMessage(spannableString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addInfoMessage$16(SpannableString spannableString) {
        this.chat.addMessage(spannableString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addScoreboardPlayer$5(int i9, String str, int i10, int i11, String str2) {
        this.scoreboard.addPlayer(i9, str, i10, i11, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCaretPosition$9(int i9) {
        this.samp.setCaretPosition(i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCursorSensitivity$12(float f9) {
        this.samp.setCursorSensitivity(f9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCursorSize$13(int i9) {
        this.samp.setCursorSize(i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDialogMode$11(boolean z) {
        this.samp.setDialogMode(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setInputText$10(String str, int i9) {
        this.samp.setInputText(str, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setScoreboardStats$4(String str, int i9) {
        this.scoreboard.setStats(str, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setWantedLevel$7(int i9) {
        thirecovered.s.TapGestureDetectorKtantedLevel.setLevel(i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showButtonPanel$0(boolean z) {
        this.buttonPanel.show(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showChat$14() {
        this.chat.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDialog$1(int i9, int i10, String str, String str2, String str3, String str4) {
        this.dialog.show(i9, i10, str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDialogWithoutReset$2(boolean z) {
        this.dialog.showWithoutReset(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showKeyboard$8(boolean z) {
        this.keyboard.show(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showScoreboard$3(boolean z) {
        this.scoreboard.show(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showWantedLevel$6(boolean z) {
        thirecovered.s.TapGestureDetectorKtantedLevel.show(z);
    }

    private native void sendDirectInput(String str, int i9);

    private void setScoreboardStats(String str, int i9) {
        Log.i("UI", "**** setScoreboardStats " + str + " " + i9);
        this.samp.runOnUiThread(new g(this, str, i9, 1));
    }

    private void setWantedLevel(int i9) {
        Log.i("UI", "**** setWantedLevel " + i9);
        this.samp.runOnUiThread(new c(this, i9, 1));
    }

    private void showButtonPanel(boolean z) {
        this.samp.runOnUiThread(new t6.a(this, z, 1));
    }

    private void showChat() {
        Log.i("UI", "**** showChat");
        this.samp.runOnUiThread(new b(17, this));
    }

    private void showDialog(final int i9, final int i10, final String str, final String str2, final String str3, final String str4) {
        Log.i("UI", "**** showDialog " + i9 + " " + str + " " + str2 + " " + str3 + " " + str4);
        this.samp.runOnUiThread(new Runnable() { // from class: t6.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f8822s.lambda$showDialog$1(i9, i10, str, str2, str3, str4);
            }
        });
    }

    private void showDialogWithoutReset(boolean z) {
        Log.i("UI", "**** showDialogWithoutReset " + z);
        this.samp.runOnUiThread(new t6.a(this, z, 2));
    }

    private void showScoreboard(boolean z) {
        Log.i("UI", "**** showScoreboard " + z);
        this.samp.runOnUiThread(new t6.a(this, z, 4));
    }

    private void showWantedLevel(boolean z) {
        this.samp.runOnUiThread(new t6.a(this, z, 0));
    }

    @Override // com.nezukosamp.game.ui.widgets.Chat.Listener
    public void _chatSend(String str) {
    }

    @Override // com.nezukosamp.game.ui.widgets.Keyboard.Listener
    public void _keyboardSend(String str) {
        try {
            keyboardSend(str != null ? str.getBytes() : new byte[0]);
        } catch (Throwable unused) {
        }
        ((Listener) this.samp)._keyboardSend(str);
    }

    @Override // com.nezukosamp.game.ui.widgets.ButtonPanel.Listener
    public void _sendButtonPanelKey(int i9) {
    }

    @Override // com.nezukosamp.game.ui.widgets.Dialog.Listener
    public void _sendDialogResponse(int i9, int i10, int i11, byte[] bArr) {
    }

    @Override // com.nezukosamp.game.ui.widgets.Keyboard.Listener
    public void _sendDirectInput(String str, int i9) {
        try {
            sendDirectInput(str, i9);
        } catch (Throwable unused) {
        }
    }

    @Override // com.nezukosamp.game.ui.widgets.Scoreboard.Listener
    public void _sendScoreboardClick(int i9) {
    }

    public void addChatMessage(String str, String str2, String str3) {
        StringBuilder sbR = recovered.a2.StringBuilderConstraintLayoutCompose.r(str2);
        sbR.append(": ");
        sbR.append(str);
        String string = sbR.toString();
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(str3)), 0, str2.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FFFFFF")), str2.length(), string.length(), 33);
        this.samp.runOnUiThread(new d(this, spannableString, 2));
    }

    public void addClientMessage(String str, String str2) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(str2)), 0, str.length(), 33);
        this.samp.runOnUiThread(new d(this, spannableString, 3));
    }

    public void addDebugMessage(String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#F4A419")), 0, str.length(), 33);
        this.samp.runOnUiThread(new d(this, spannableString, 0));
    }

    public void addInfoMessage(String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#00C8C8")), 0, str.length(), 33);
        this.samp.runOnUiThread(new d(this, spannableString, 1));
    }

    @Override // com.nezukosamp.game.ui.widgets.Chat.Listener
    public void chatShowKeyboard(boolean z) {
    }

    public Keyboard getKeyboard() {
        return this.keyboard;
    }

    public void initializeUI() {
        this.heightProvider = new HeightProvider(this.samp).init(this.samp.GetMainView()).setHeightListener(this);
        this.buttonPanel = new ButtonPanel(this.samp, this);
        this.chat = new Chat(this.samp, this);
        this.dialog = new Dialog(this.samp, this);
        this.scoreboard = new Scoreboard(this.samp, this);
        this.keyboard = new Keyboard(this.samp, this);
        thirecovered.s.TapGestureDetectorKtantedLevel = new WantedLevel(this.samp);
    }

    public boolean isKeyboardVisible() {
        Keyboard keyboard = this.keyboard;
        return keyboard != null && keyboarrecovered.d.AndroidxAppcompatAppAlertDialogsVisible();
    }

    @Override // com.nezukosamp.game.ui.widgets.HeightProvider.Listener
    public void onHeightChanged(int i9, int i10) {
        Keyboard keyboard = this.keyboard;
        if (keyboard != null) {
            keyboard.onHeightChanged(i10);
        }
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.onHeightChanged(i10);
        }
    }

    public void onResume() {
        HeightProvider heightProvider = this.heightProvider;
        if (heightProvider != null) {
            heightProvider.init(this.samp.GetMainView());
        }
    }

    public void setCaretPosition(int i9) {
        this.samp.runOnUiThread(new c(this, i9, 0));
    }

    public void setCursorSensitivity(final float f9) {
        this.samp.runOnUiThread(new Runnable() { // from class: t6.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f8820s.lambda$setCursorSensitivity$12(f9);
            }
        });
    }

    public void setCursorSize(int i9) {
        this.samp.runOnUiThread(new c(this, i9, 2));
    }

    public void setDialogMode(boolean z) {
        this.samp.runOnUiThread(new t6.a(this, z, 5));
    }

    public void setInputText(String str, int i9) {
        this.samp.runOnUiThread(new g(this, str, i9, 0));
    }

    public void showKeyboard(boolean z) {
        Log.i("UI", "**** showKeyboard " + z);
        this.samp.runOnUiThread(new t6.a(this, z, 3));
    }
}
