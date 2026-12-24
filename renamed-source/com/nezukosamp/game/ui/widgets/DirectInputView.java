// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes.dex */
public class DirectInputView extends View {
    private boolean active;
    private final StringBuilder inputBuffer;
    private OnInputListener listener;

    public interface OnInputListener {
        void onEnterPressed(String str);

        void onTextCommitted(String str);

        void onTextUpdated(String str);
    }

    public DirectInputView(Context context) {
        super(context);
        this.inputBuffer = new StringBuilder();
        this.active = false;
        init();
    }

    private void init() {
        setFocusable(false);
        setFocusableInTouchMode(false);
    }

    public void clearText() {
        this.inputBuffeandroidx.compose.foundation.BorderStrokeetLength(0);
        OnInputListener onInputListener = this.listener;
        if (onInputListener != null) {
            onInputListener.onTextUpdated("");
        }
    }

    public String getText() {
        return this.inputBuffer.toString();
    }

    public boolean handleKeyEvent(KeyEvent keyEvent) {
        int unicodeChar;
        if (this.active && keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 67) {
                if (this.inputBuffer.length() > 0) {
                    StringBuilder sb = this.inputBuffer;
                    sb.deleteCharAt(sb.length() - 1);
                    OnInputListener onInputListener = this.listener;
                    if (onInputListener != null) {
                        onInputListener.onTextUpdated(this.inputBuffer.toString());
                    }
                }
                return true;
            }
            if (keyCode == 66 || keyCode == 160) {
                OnInputListener onInputListener2 = this.listener;
                if (onInputListener2 != null) {
                    onInputListener2.onEnterPressed(this.inputBuffer.toString());
                }
                return true;
            }
            if (keyCode != 24 && keyCode != 25 && keyCode != 4 && keyCode != 111 && (unicodeChar = keyEvent.getUnicodeChar(keyEvent.getMetaState())) != 0 && !Character.isISOControl(unicodeChar)) {
                this.inputBuffer.append((char) unicodeChar);
                OnInputListener onInputListener3 = this.listener;
                if (onInputListener3 != null) {
                    onInputListener3.onTextUpdated(this.inputBuffer.toString());
                }
                return true;
            }
        }
        return false;
    }

    public void hideKeyboard() {
        this.active = false;
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            inputMethodManager.restartInput(this);
        }
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        return this.active;
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (!this.active) {
            return null;
        }
        editorInfo.inputType = 1;
        editorInfo.imeOptions = 301989894;
        return new BaseInputConnection(this, false) { // from class: com.nezukosamp.game.ui.widgets.DirectInputView.1
            @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
            public boolean commitText(CharSequence charSequence, int i9) {
                if (!DirectInputView.this.active) {
                    return super.commitText(charSequence, i9);
                }
                if (charSequence == null) {
                    return true;
                }
                DirectInputView.this.inputBuffer.append(charSequence);
                if (DirectInputView.this.listener == null) {
                    return true;
                }
                DirectInputView.this.listener.onTextUpdated(DirectInputView.this.inputBuffer.toString());
                DirectInputView.this.listener.onTextCommitted(charSequence.toString());
                return true;
            }

            @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
            public boolean deleteSurroundingText(int i9, int i10) {
                if (!DirectInputView.this.active) {
                    return super.deleteSurroundingText(i9, i10);
                }
                if (i9 <= 0 || DirectInputView.this.inputBuffer.length() <= 0) {
                    return true;
                }
                DirectInputView.this.inputBuffer.delete(DirectInputView.this.inputBuffer.length() - Math.min(i9, DirectInputView.this.inputBuffer.length()), DirectInputView.this.inputBuffer.length());
                if (DirectInputView.this.listener == null) {
                    return true;
                }
                DirectInputView.this.listener.onTextUpdated(DirectInputView.this.inputBuffer.toString());
                return true;
            }

            @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
            public boolean sendKeyEvent(KeyEvent keyEvent) {
                if (!DirectInputView.this.active) {
                    return supeandroidx.compose.foundation.BorderStrokeendKeyEvent(keyEvent);
                }
                if (keyEvent.getAction() == 0) {
                    if (keyEvent.getKeyCode() == 67) {
                        if (DirectInputView.this.inputBuffer.length() > 0) {
                            DirectInputView.this.inputBuffer.deleteCharAt(DirectInputView.this.inputBuffer.length() - 1);
                            if (DirectInputView.this.listener != null) {
                                DirectInputView.this.listener.onTextUpdated(DirectInputView.this.inputBuffer.toString());
                            }
                        }
                        return true;
                    }
                    if (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160) {
                        if (DirectInputView.this.listener != null) {
                            DirectInputView.this.listener.onEnterPressed(DirectInputView.this.inputBuffer.toString());
                        }
                        return true;
                    }
                }
                return supeandroidx.compose.foundation.BorderStrokeendKeyEvent(keyEvent);
            }
        };
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i9, KeyEvent keyEvent) {
        return handleKeyEvent(keyEvent) || super.onKeyDown(i9, keyEvent);
    }

    public void setOnInputListener(OnInputListener onInputListener) {
        this.listener = onInputListener;
    }

    public void setText(String str) {
        this.inputBuffeandroidx.compose.foundation.BorderStrokeetLength(0);
        if (str != null) {
            this.inputBuffer.append(str);
        }
        OnInputListener onInputListener = this.listener;
        if (onInputListener != null) {
            onInputListener.onTextUpdated(this.inputBuffer.toString());
        }
    }

    public void showKeyboard() {
        this.active = true;
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.restartInput(this);
            inputMethodManageandroidx.compose.foundation.BorderStrokehowSoftInput(this, 1);
        }
    }

    public DirectInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.inputBuffer = new StringBuilder();
        this.active = false;
        init();
    }

    public DirectInputView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.inputBuffer = new StringBuilder();
        this.active = false;
        init();
    }
}
