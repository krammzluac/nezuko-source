package com.nvidia.devtech;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.view.Display;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.nezukosamp.game.SAMP;
import com.nezukosamp.game.ui.UI;
import d.p;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL11;

/* JADX INFO: loaded from: classes.dex */
public abstract class NvEventQueueActivity extends p implements SensorEventListener {
    private static final int EGL_CONTEXT_CLIENT_VERSION = 12440;
    private static final int EGL_OPENGL_ES2_BIT = 4;
    private static final int EGL_OPENGL_ES3_BIT = 64;
    private static final int EGL_RENDERABLE_TYPE = 12352;
    protected SurfaceHolder holder;
    SharedPreferences prefs;
    protected SurfaceView view;
    protected Handler handler = null;
    protected boolean paused = false;
    protected boolean wantsMultitouch = false;
    protected boolean supportPauseResume = true;
    protected boolean wantsAccelerometer = false;
    protected SensorManager mSensorManager = null;
    protected int mSensorDelay = 1;
    protected Display display = null;
    EGL10 egl = null;
    GL11 gl = null;
    private boolean ranInit = false;
    protected EGLSurface eglSurface = null;
    protected EGLDisplay eglDisplay = null;
    protected EGLContext eglContext = null;
    protected EGLConfig eglConfig = null;
    protected SurfaceHolder cachedSurfaceHolder = null;
    private int surfaceWidth = 0;
    private int surfaceHeight = 0;
    protected boolean GetGLExtensions = false;
    public boolean HasGLExtensions = false;
    protected boolean IsShowingKeyboard = false;
    protected boolean ResumeEventDone = false;
    int SwapBufferSkip = 0;
    boolean Use2Touches = false;
    boolean capsLockOn = false;
    public boolean delaySetContentView = false;
    public String glExtensions = null;
    protected String glRenderer = null;
    protected String glVendor = null;
    protected String glVersion = null;
    public boolean isNativeApp = false;
    protected boolean isShieldTV = false;
    protected int maxDisplayHeight = 1080;
    protected int maxDisplayWidth = 1920;
    protected boolean viewIsActive = false;
    boolean waitingForResume = false;
    private int savedBS = 0;
    private int currentBS = 0;
    protected ImageView customCursorImageView = null;
    protected boolean isCustomCursorVisible = false;
    protected boolean isUsingMouse = false;
    protected float virtualCursorX = -1.0f;
    protected float virtualCursorY = -1.0f;
    private boolean isSoftKeyboardActive = false;
    public float cursorSensitivity = 1.0f;
    protected int redSize = 5;
    protected int greenSize = 6;
    protected int blueSize = 5;
    protected int alphaSize = 0;
    protected int stencilSize = 0;
    protected int depthSize = 16;
    protected int[] configAttrs = null;
    protected int[] contextAttrs = null;

    public static class RawData {
        public byte[] data;
        public int length;
    }

    public static class RawTexture extends RawData {
        public int height;
        public int width;
    }

    public class gSurfaceView extends SurfaceView {
        private boolean active;
        private final Editable cmdContent;
        private final Editable dialogContent;
        private boolean isDialogMode;
        NvEventQueueActivity myActivity;

        public gSurfaceView(Context context) {
            super(context);
            this.myActivity = null;
            this.dialogContent = Editable.Factory.getInstance().newEditable("");
            this.cmdContent = Editable.Factory.getInstance().newEditable("");
            this.isDialogMode = false;
            this.active = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Editable getActiveContent() {
            return this.isDialogMode ? this.dialogContent : this.cmdContent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void processEnter() {
            UI ui;
            Editable activeContent = getActiveContent();
            NvEventQueueActivity nvEventQueueActivity = this.myActivity;
            if ((nvEventQueueActivity instanceof SAMP) && (ui = ((SAMP) nvEventQueueActivity).ui) != null) {
                ui._keyboardSend(activeContent.toString());
            }
            clearInputBuffer();
            setActive(false);
        }

        public void clearInputBuffer() {
            Editable activeContent = getActiveContent();
            activeContent.clear();
            Selection.setSelection(activeContent, 0);
            NvEventQueueActivity.this.sendDirectInputText("", 0);
        }

        public boolean handleKeyEvent(KeyEvent keyEvent) {
            int unicodeChar;
            int length;
            if (!this.active) {
                return false;
            }
            Editable activeContent = getActiveContent();
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 67) {
                    if (activeContent.length() > 0) {
                        int selectionStart = Selection.getSelectionStart(activeContent);
                        int selectionEnd = Selection.getSelectionEnd(activeContent);
                        if (selectionStart <= 0 || selectionStart != selectionEnd) {
                            if (selectionStart < 0 || selectionEnd < 0 || selectionStart == selectionEnd) {
                                activeContent.delete(activeContent.length() - 1, activeContent.length());
                                length = activeContent.length();
                            } else {
                                activeContent.delete(Math.min(selectionStart, selectionEnd), Math.max(selectionStart, selectionEnd));
                                length = Math.min(selectionStart, selectionEnd);
                            }
                            Selection.setSelection(activeContent, length);
                        } else {
                            int i9 = selectionStart - 1;
                            activeContent.delete(i9, selectionStart);
                            Selection.setSelection(activeContent, i9);
                        }
                        NvEventQueueActivity.this.sendDirectInputText(activeContent.toString(), Selection.getSelectionStart(activeContent));
                    }
                    return true;
                }
                if (keyCode == 66 || keyCode == 160) {
                    processEnter();
                    return true;
                }
                if (keyCode != 24 && keyCode != 25 && keyCode != NvEventQueueActivity.EGL_OPENGL_ES2_BIT && keyCode != 111 && (unicodeChar = keyEvent.getUnicodeChar(keyEvent.getMetaState())) != 0 && !Character.isISOControl(unicodeChar)) {
                    int selectionStart2 = Selection.getSelectionStart(activeContent);
                    if (selectionStart2 < 0) {
                        selectionStart2 = activeContent.length();
                    }
                    activeContent.insert(selectionStart2, String.valueOf((char) unicodeChar));
                    Selection.setSelection(activeContent, selectionStart2 + 1);
                    NvEventQueueActivity.this.sendDirectInputText(activeContent.toString(), Selection.getSelectionStart(activeContent));
                    return true;
                }
            }
            return false;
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
            return new BaseInputConnection(this, true) { // from class: com.nvidia.devtech.NvEventQueueActivity.gSurfaceView.1
                @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
                public boolean commitText(CharSequence charSequence, int i9) {
                    Editable activeContent = gSurfaceView.this.getActiveContent();
                    boolean zCommitText = super.commitText(charSequence, i9);
                    if (gSurfaceView.this.active) {
                        NvEventQueueActivity.this.sendDirectInputText(activeContent.toString(), Selection.getSelectionStart(activeContent));
                    }
                    return zCommitText;
                }

                @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
                public boolean deleteSurroundingText(int i9, int i10) {
                    Editable activeContent = gSurfaceView.this.getActiveContent();
                    boolean zDeleteSurroundingText = super.deleteSurroundingText(i9, i10);
                    if (gSurfaceView.this.active) {
                        NvEventQueueActivity.this.sendDirectInputText(activeContent.toString(), Selection.getSelectionStart(activeContent));
                    }
                    return zDeleteSurroundingText;
                }

                @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
                public boolean finishComposingText() {
                    Editable activeContent = gSurfaceView.this.getActiveContent();
                    boolean zFinishComposingText = super.finishComposingText();
                    if (gSurfaceView.this.active) {
                        NvEventQueueActivity.this.sendDirectInputText(activeContent.toString(), Selection.getSelectionStart(activeContent));
                    }
                    return zFinishComposingText;
                }

                @Override // android.view.inputmethod.BaseInputConnection
                public Editable getEditable() {
                    return gSurfaceView.this.getActiveContent();
                }

                @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
                public boolean performEditorAction(int i9) {
                    if (!gSurfaceView.this.active) {
                        return super.performEditorAction(i9);
                    }
                    gSurfaceView.this.processEnter();
                    return true;
                }

                @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
                public boolean sendKeyEvent(KeyEvent keyEvent) {
                    int keyCode;
                    if (!gSurfaceView.this.active) {
                        return super.sendKeyEvent(keyEvent);
                    }
                    if (keyEvent.getAction() != 0 || ((keyCode = keyEvent.getKeyCode()) != 66 && keyCode != 160)) {
                        return super.sendKeyEvent(keyEvent);
                    }
                    gSurfaceView.this.processEnter();
                    return true;
                }

                @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
                public boolean setComposingText(CharSequence charSequence, int i9) {
                    Editable activeContent = gSurfaceView.this.getActiveContent();
                    boolean composingText = super.setComposingText(charSequence, i9);
                    if (gSurfaceView.this.active) {
                        NvEventQueueActivity.this.sendDirectInputText(activeContent.toString(), Selection.getSelectionStart(activeContent));
                    }
                    return composingText;
                }
            };
        }

        @Override // android.view.View
        public boolean onKeyPreIme(int i9, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0 || i9 != NvEventQueueActivity.EGL_OPENGL_ES2_BIT || !NvEventQueueActivity.this.IsShowingKeyboard) {
                return false;
            }
            this.myActivity.imeClosed();
            return false;
        }

        public void setActive(boolean z) {
            this.active = z;
            Editable activeContent = getActiveContent();
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z) {
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
                    inputMethodManager.restartInput(this);
                }
                clearFocus();
                return;
            }
            setFocusable(true);
            setFocusableInTouchMode(true);
            requestFocus();
            Selection.setSelection(activeContent, activeContent.length());
            if (inputMethodManager != null) {
                inputMethodManager.restartInput(this);
                inputMethodManager.showSoftInput(this, 1);
            }
        }

        public void setCaretPosition(int i9) {
            Editable activeContent = getActiveContent();
            if (activeContent != null) {
                if (i9 < 0) {
                    i9 = 0;
                }
                if (i9 > activeContent.length()) {
                    i9 = activeContent.length();
                }
                Selection.setSelection(activeContent, i9);
            }
        }

        public void setDialogMode(boolean z) {
            this.isDialogMode = z;
            Editable activeContent = getActiveContent();
            Selection.setSelection(activeContent, activeContent.length());
        }

        public void setInputText(String str, int i9) {
            Editable activeContent = getActiveContent();
            if (activeContent != null) {
                activeContent.clear();
                if (str != null) {
                    activeContent.append((CharSequence) str);
                }
                if (i9 < 0) {
                    i9 = activeContent.length();
                }
                if (i9 > activeContent.length()) {
                    i9 = activeContent.length();
                }
                Selection.setSelection(activeContent, i9);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isMouseButtonChanged(int i9) {
        return (this.savedBS & i9) != (i9 & this.currentBS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$DoResumeEvent$6() {
        this.waitingForResume = true;
        while (this.cachedSurfaceHolder == null) {
            mSleep(1000L);
        }
        this.waitingForResume = false;
        resumeEvent();
        this.ResumeEventDone = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$5(int i9) {
        if ((i9 & EGL_OPENGL_ES2_BIT) == 0) {
            hideSystemUI();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCaretPosition$3(int i9) {
        SurfaceView surfaceView = this.view;
        if (surfaceView instanceof gSurfaceView) {
            ((gSurfaceView) surfaceView).setCaretPosition(i9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCursorSize$2(int i9) {
        if (this.customCursorImageView != null) {
            this.customCursorImageView.setLayoutParams(new FrameLayout.LayoutParams(i9, i9));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDialogMode$1(boolean z) {
        SurfaceView surfaceView = this.view;
        if (surfaceView instanceof gSurfaceView) {
            ((gSurfaceView) surfaceView).setDialogMode(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setInputText$4(String str, int i9) {
        SurfaceView surfaceView = this.view;
        if (surfaceView instanceof gSurfaceView) {
            ((gSurfaceView) surfaceView).setInputText(str, i9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showSoftwareKeyboard$0(boolean z) {
        SurfaceView surfaceView = this.view;
        if (surfaceView instanceof gSurfaceView) {
            ((gSurfaceView) surfaceView).setActive(z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    private Bitmap loadCustomCursorBitmap() {
        FileInputStream fileInputStream;
        try {
            File externalFilesDir = getExternalFilesDir(null);
            if (externalFilesDir != null) {
                File file = new File(externalFilesDir, "SAMP/mouse.png");
                if (file.exists() && file.isFile()) {
                    fileInputStream = new FileInputStream(file);
                } else {
                    fileInputStream = null;
                }
            } else {
                fileInputStream = null;
            }
        } catch (Exception unused) {
        }
        if (fileInputStream != null) {
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
                fileInputStream.close();
                if (bitmapDecodeStream != null) {
                    return bitmapDecodeStream;
                }
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean mouseButtonDown(int i9) {
        return (i9 & this.currentBS) != 0;
    }

    public void DoResumeEvent() {
        if (this.waitingForResume) {
            return;
        }
        new Thread(new androidx.activity.b(20, this)).start();
    }

    public void GamepadReportSurfaceCreated(SurfaceHolder surfaceHolder) {
    }

    public int GetDepthBits() {
        return 16;
    }

    public void GetGLExtensions() {
        GL11 gl11;
        if (this.HasGLExtensions || (gl11 = this.gl) == null || this.cachedSurfaceHolder == null) {
            return;
        }
        this.glVendor = gl11.glGetString(7936);
        this.glExtensions = this.gl.glGetString(7939);
        this.glRenderer = this.gl.glGetString(7937);
        this.glVersion = this.gl.glGetString(7938);
        PrintStream printStream = System.out;
        printStream.println("Vendor: " + this.glVendor);
        printStream.println("Extensions " + this.glExtensions);
        printStream.println("Renderer: " + this.glRenderer);
        printStream.println("glVersion: " + this.glVersion);
        if (this.glVendor != null) {
            this.HasGLExtensions = true;
        }
    }

    public View GetMainView() {
        return this.view;
    }

    public boolean InitEGLAndGLES2(int i9) {
        boolean zInitEGL;
        PrintStream printStream = System.out;
        printStream.println("InitEGLAndGLES2");
        if (this.cachedSurfaceHolder == null) {
            printStream.println("InitEGLAndGLES2 failed, cachedSurfaceHolder is null");
            return false;
        }
        if (this.eglContext == null) {
            if (i9 >= 3) {
                try {
                    zInitEGL = initEGL(3, 24);
                } catch (Exception unused) {
                    zInitEGL = false;
                }
                System.out.println("initEGL 3 " + zInitEGL);
            } else {
                zInitEGL = false;
            }
            if (!zInitEGL) {
                this.configAttrs = null;
                try {
                    zInitEGL = initEGL(2, GetDepthBits());
                } catch (Exception unused2) {
                }
                PrintStream printStream2 = System.out;
                printStream2.println("initEGL 2 " + zInitEGL);
                if (!zInitEGL) {
                    zInitEGL = initEGL(2, 16);
                    printStream2.println("initEGL 2 " + zInitEGL);
                }
            }
            if (!zInitEGL) {
                System.out.println("initEGLAndGLES2 failed, core EGL init failure");
                return false;
            }
        }
        PrintStream printStream3 = System.out;
        printStream3.println("Should we create a surface?");
        if (!this.viewIsActive) {
            printStream3.println("Yes! Calling create surface");
            createEGLSurface(this.cachedSurfaceHolder);
            printStream3.println("Done creating surface");
        }
        this.viewIsActive = true;
        this.SwapBufferSkip = 1;
        return true;
    }

    public boolean IsPortrait() {
        return false;
    }

    public native boolean accelerometerEvent(float f9, float f10, float f11);

    public native void cleanup();

    public void cleanupEGL() {
        System.out.println("cleanupEGL");
        destroyEGLSurface();
        EGLDisplay eGLDisplay = this.eglDisplay;
        if (eGLDisplay != null) {
            EGL10 egl10 = this.egl;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        }
        EGLContext eGLContext = this.eglContext;
        if (eGLContext != null) {
            this.egl.eglDestroyContext(this.eglDisplay, eGLContext);
        }
        EGLDisplay eGLDisplay2 = this.eglDisplay;
        if (eGLDisplay2 != null) {
            this.egl.eglTerminate(eGLDisplay2);
        }
        this.eglDisplay = null;
        this.eglContext = null;
        this.eglSurface = null;
        this.ranInit = false;
        this.eglConfig = null;
        this.cachedSurfaceHolder = null;
        this.surfaceWidth = 0;
        this.surfaceHeight = 0;
    }

    public void createEGLSurface(SurfaceHolder surfaceHolder) {
        this.eglSurface = this.egl.eglCreateWindowSurface(this.eglDisplay, this.eglConfig, surfaceHolder, null);
        PrintStream printStream = System.out;
        printStream.println("eglSurface: " + this.eglSurface + ", err: " + this.egl.eglGetError());
        int[] iArr = new int[1];
        this.egl.eglQuerySurface(this.eglDisplay, this.eglSurface, 12375, iArr);
        this.surfaceWidth = iArr[0];
        this.egl.eglQuerySurface(this.eglDisplay, this.eglSurface, 12374, iArr);
        this.surfaceHeight = iArr[0];
        printStream.println("checking glVendor == null?");
        if (this.glVendor == null) {
            printStream.println("Making current and back");
            makeCurrent();
            unMakeCurrent();
        }
        printStream.println("Done. Making current and back");
    }

    public void destroyEGLSurface() {
        EGLDisplay eGLDisplay = this.eglDisplay;
        if (eGLDisplay != null && this.eglSurface != null) {
            EGL10 egl10 = this.egl;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        }
        EGLSurface eGLSurface2 = this.eglSurface;
        if (eGLSurface2 != null) {
            this.egl.eglDestroySurface(this.eglDisplay, eGLSurface2);
        }
        this.eglSurface = null;
    }

    @Override // d.p, h2.m, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        InputDevice device = keyEvent.getDevice();
        boolean z = (keyEvent.getSource() & 8194) == 8194 || (keyEvent.getSource() & 131076) == 131076 || keyEvent.isFromSource(8194) || keyEvent.isFromSource(131076) || (device != null && ((device.getSources() & 8194) == 8194 || (device.getSources() & 131076) == 131076));
        if (device != null && !device.isVirtual() && ((device.getSources() & 257) == 257 || keyEvent.isFromSource(257))) {
            updateMouseUsage(true);
        }
        if (z && (keyEvent.getKeyCode() == EGL_OPENGL_ES2_BIT || keyEvent.getKeyCode() == 3)) {
            return true;
        }
        int action = keyEvent.getAction();
        if (action == 0 || action == 1) {
            boolean z8 = action == 0;
            if (z8 && keyEvent.getRepeatCount() > 0) {
                return super.dispatchKeyEvent(keyEvent);
            }
            try {
                if (onNativeKeyEvent(keyEvent.getKeyCode(), z8, z8 ? keyEvent.getUnicodeChar(keyEvent.getMetaState()) : 0)) {
                    return true;
                }
            } catch (UnsatisfiedLinkError unused) {
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void ensureCustomCursorOnTop() {
        if (this.customCursorImageView == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getWindow().getDecorView();
        if (this.customCursorImageView.getParent() != viewGroup) {
            if (this.customCursorImageView.getParent() != null) {
                ((ViewGroup) this.customCursorImageView.getParent()).removeView(this.customCursorImageView);
            }
            viewGroup.addView(this.customCursorImageView);
        }
        this.customCursorImageView.setTranslationZ(9999.0f);
        this.customCursorImageView.bringToFront();
    }

    public int getOrientation() {
        return getResources().getConfiguration().orientation;
    }

    public boolean getSupportPauseResume() {
        return this.supportPauseResume;
    }

    public int getSurfaceHeight() {
        return this.surfaceHeight;
    }

    public int getSurfaceWidth() {
        return this.surfaceWidth;
    }

    public void hideSystemUI() {
        SurfaceView surfaceView = this.view;
        if (surfaceView != null) {
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    getWindow().setDecorFitsSystemWindows(false);
                    WindowInsetsController insetsController = getWindow().getInsetsController();
                    if (insetsController != null) {
                        insetsController.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                        insetsController.setSystemBarsBehavior(2);
                    }
                } else {
                    surfaceView.setSystemUiVisibility(7942);
                }
            } catch (Exception unused) {
            }
        }
    }

    public native void imeClosed();

    public native boolean init(boolean z);

    public boolean initEGL(int i9, int i10) {
        int i11;
        int iEglGetError;
        int[] iArr;
        if (this.configAttrs == null) {
            this.configAttrs = new int[]{12344};
        }
        int[] iArr2 = this.configAttrs;
        this.configAttrs = new int[iArr2.length + 2];
        int i12 = 0;
        while (true) {
            i11 = 1;
            if (i12 >= iArr2.length - 1) {
                break;
            }
            this.configAttrs[i12] = iArr2[i12];
            i12++;
        }
        int[] iArr3 = this.configAttrs;
        int i13 = i12 + 1;
        iArr3[i12] = EGL_RENDERABLE_TYPE;
        int i14 = i12 + 2;
        if (i9 == 3) {
            iArr3[i13] = EGL_OPENGL_ES3_BIT;
        } else {
            iArr3[i13] = EGL_OPENGL_ES2_BIT;
        }
        iArr3[i14] = 12344;
        this.contextAttrs = new int[]{EGL_CONTEXT_CLIENT_VERSION, 2, 12344};
        if (iArr3 == null) {
            this.configAttrs = new int[]{12344};
        }
        int[] iArr4 = this.configAttrs;
        this.configAttrs = new int[iArr4.length + 12];
        int i15 = 0;
        while (i15 < iArr4.length - 1) {
            this.configAttrs[i15] = iArr4[i15];
            i15++;
        }
        int[] iArr5 = this.configAttrs;
        int i16 = 12324;
        iArr5[i15] = 12324;
        iArr5[i15 + 1] = this.redSize;
        int i17 = 12323;
        iArr5[i15 + 2] = 12323;
        int i18 = i15 + EGL_OPENGL_ES2_BIT;
        iArr5[i15 + 3] = this.greenSize;
        iArr5[i18] = 12322;
        iArr5[i15 + 5] = this.blueSize;
        iArr5[i15 + 6] = 12321;
        iArr5[i15 + 7] = this.alphaSize;
        iArr5[i15 + 8] = 12326;
        iArr5[i15 + 9] = this.stencilSize;
        iArr5[i15 + 10] = 12325;
        iArr5[i15 + 11] = i10;
        iArr5[i15 + 12] = 12344;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.egl = egl10;
        egl10.eglGetError();
        this.eglDisplay = this.egl.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        PrintStream printStream = System.out;
        printStream.println("eglDisplay: " + this.eglDisplay + ", err: " + this.egl.eglGetError());
        boolean zEglInitialize = this.egl.eglInitialize(this.eglDisplay, new int[2]);
        StringBuilder sb = new StringBuilder("EglInitialize returned: ");
        sb.append(zEglInitialize);
        printStream.println(sb.toString());
        if (!zEglInitialize || (iEglGetError = this.egl.eglGetError()) != 12288) {
            return false;
        }
        printStream.println("eglInitialize err: " + iEglGetError);
        EGLConfig[] eGLConfigArr = new EGLConfig[20];
        int[] iArr6 = new int[1];
        this.egl.eglChooseConfig(this.eglDisplay, this.configAttrs, eGLConfigArr, 20, iArr6);
        printStream.println("eglChooseConfig err: " + this.egl.eglGetError());
        printStream.println("num_configs " + iArr6[0]);
        int[] iArr7 = new int[1];
        int i19 = 16777216;
        int i20 = 0;
        while (i20 < iArr6[0]) {
            int i21 = 0;
            while (true) {
                if (i21 >= ((iArr2.length - i11) >> i11)) {
                    this.egl.eglGetConfigAttrib(this.eglDisplay, eGLConfigArr[i20], i16, iArr7);
                    int i22 = iArr7[0];
                    this.egl.eglGetConfigAttrib(this.eglDisplay, eGLConfigArr[i20], i17, iArr7);
                    int i23 = iArr7[0];
                    this.egl.eglGetConfigAttrib(this.eglDisplay, eGLConfigArr[i20], 12322, iArr7);
                    int i24 = iArr7[0];
                    this.egl.eglGetConfigAttrib(this.eglDisplay, eGLConfigArr[i20], 12321, iArr7);
                    int i25 = iArr7[0];
                    this.egl.eglGetConfigAttrib(this.eglDisplay, eGLConfigArr[i20], 12325, iArr7);
                    int i26 = iArr7[0];
                    iArr = iArr2;
                    this.egl.eglGetConfigAttrib(this.eglDisplay, eGLConfigArr[i20], 12326, iArr7);
                    int i27 = iArr7[0];
                    PrintStream printStream2 = System.out;
                    printStream2.println(">>> EGL Config [" + i20 + "] R" + i22 + "G" + i23 + "B" + i24 + "A" + i25 + " D" + i26 + "S" + i27);
                    int iAbs = Math.abs(i27 - this.stencilSize) + ((Math.abs(i25 - this.alphaSize) + (Math.abs(i24 - this.blueSize) + (Math.abs(i23 - this.greenSize) + Math.abs(i22 - this.redSize)))) << 16) + (Math.abs(i26 - i10) << 8);
                    if (iAbs >= i19) {
                        break;
                    }
                    printStream2.println("--------------------------");
                    printStream2.println("New config chosen: " + i20);
                    int i28 = 0;
                    while (true) {
                        int[] iArr8 = this.configAttrs;
                        if (i28 >= ((iArr8.length - 1) >> 1)) {
                            break;
                        }
                        int i29 = i28 * 2;
                        this.egl.eglGetConfigAttrib(this.eglDisplay, eGLConfigArr[i20], iArr8[i29], iArr7);
                        if (iArr7[0] >= this.configAttrs[i29 + 1]) {
                            System.out.println("setting " + i28 + ", matches: " + iArr7[0]);
                        }
                        i28++;
                    }
                    this.eglConfig = eGLConfigArr[i20];
                    i19 = iAbs;
                    break;
                }
                int i30 = i21 * 2;
                this.egl.eglGetConfigAttrib(this.eglDisplay, eGLConfigArr[i20], this.configAttrs[i30], iArr7);
                int i31 = iArr7[0];
                int i32 = this.configAttrs[i30 + 1];
                if ((i31 & i32) != i32) {
                    iArr = iArr2;
                    break;
                }
                i21++;
            }
            i20++;
            iArr2 = iArr;
            i11 = 1;
            i16 = 12324;
            i17 = 12323;
        }
        this.eglContext = this.egl.eglCreateContext(this.eglDisplay, this.eglConfig, EGL10.EGL_NO_CONTEXT, this.contextAttrs);
        System.out.println("eglCreateContext: " + this.egl.eglGetError());
        this.gl = (GL11) this.eglContext.getGL();
        return true;
    }

    public native void jniNvAPKInit(Object obj);

    public native boolean keyEvent(int i9, int i10, int i11, int i12, KeyEvent keyEvent);

    public RawData loadFile(String str) {
        RawData rawData = new RawData();
        InputStream inputStreamOpen = null;
        try {
            try {
                try {
                    inputStreamOpen = new FileInputStream("/data/" + str);
                } catch (Exception unused) {
                    inputStreamOpen = getAssets().open(str);
                }
            } catch (Exception unused2) {
            }
            try {
                int iAvailable = inputStreamOpen.available();
                rawData.length = iAvailable;
                byte[] bArr = new byte[iAvailable];
                rawData.data = bArr;
                inputStreamOpen.read(bArr);
            } catch (IOException unused3) {
                if (inputStreamOpen != null) {
                }
                return rawData;
            }
            try {
                inputStreamOpen.close();
            } catch (Exception unused4) {
            }
            return rawData;
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Exception unused5) {
                }
            }
            throw th;
        }
    }

    public RawTexture loadTexture(String str) {
        InputStream inputStreamOpen;
        RawTexture rawTexture = new RawTexture();
        try {
            try {
                inputStreamOpen = new FileInputStream("/data/" + str);
            } catch (Exception unused) {
                inputStreamOpen = getAssets().open(str);
            }
        } catch (Exception unused2) {
            inputStreamOpen = null;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
            rawTexture.width = bitmapDecodeStream.getWidth();
            rawTexture.height = bitmapDecodeStream.getHeight();
            int width = bitmapDecodeStream.getWidth() * bitmapDecodeStream.getHeight();
            int[] iArr = new int[width];
            bitmapDecodeStream.getPixels(iArr, 0, bitmapDecodeStream.getWidth(), 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
            int[] iArr2 = new int[bitmapDecodeStream.getWidth()];
            int width2 = bitmapDecodeStream.getWidth();
            int height = bitmapDecodeStream.getHeight();
            for (int i9 = 0; i9 < (height >> 1); i9++) {
                int i10 = i9 * width2;
                System.arraycopy(iArr, i10, iArr2, 0, width2);
                int i11 = ((height - 1) - i9) * width2;
                System.arraycopy(iArr, i11, iArr, i10, width2);
                System.arraycopy(iArr2, 0, iArr, i11, width2);
            }
            int i12 = width * EGL_OPENGL_ES2_BIT;
            rawTexture.length = i12;
            rawTexture.data = new byte[i12];
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < height; i15++) {
                int i16 = 0;
                while (i16 < width2) {
                    int i17 = iArr[i13];
                    byte[] bArr = rawTexture.data;
                    bArr[i14] = (byte) ((i17 >> 16) & 255);
                    bArr[i14 + 1] = (byte) ((i17 >> 8) & 255);
                    int i18 = i14 + 3;
                    bArr[i14 + 2] = (byte) (i17 & 255);
                    i14 += EGL_OPENGL_ES2_BIT;
                    bArr[i18] = (byte) ((i17 >> 24) & 255);
                    i16++;
                    i13++;
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        return rawTexture;
    }

    public native void lowMemoryEvent();

    public void mSleep(long j5) {
        try {
            Thread.sleep(j5);
        } catch (InterruptedException unused) {
        }
    }

    public boolean makeCurrent() {
        PrintStream printStream;
        String str;
        EGLContext eGLContext = this.eglContext;
        if (eGLContext == null) {
            printStream = System.out;
            str = "eglContext is NULL";
        } else {
            EGLSurface eGLSurface = this.eglSurface;
            if (eGLSurface != null) {
                if (!this.egl.eglMakeCurrent(this.eglDisplay, eGLSurface, eGLSurface, eGLContext)) {
                    System.out.println("eglMakeCurrent err: " + this.egl.eglGetError());
                    EGL10 egl10 = this.egl;
                    EGLDisplay eGLDisplay = this.eglDisplay;
                    EGLSurface eGLSurface2 = this.eglSurface;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, this.eglContext)) {
                        return false;
                    }
                }
                GetGLExtensions();
                return true;
            }
            printStream = System.out;
            str = "eglSurface is NULL";
        }
        printStream.println(str);
        return false;
    }

    public native void mouseButtonEvent(int i9, boolean z);

    public native void mouseMoveEvent(float f9, float f10);

    public native boolean multiTouchEvent(int i9, int i10, int i11, int i12, int i13, int i14, MotionEvent motionEvent);

    public native boolean multiTouchEvent4(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, MotionEvent motionEvent);

    public void nativeCrashed() {
        PrintStream printStream = System.err;
        printStream.println("nativeCrashed");
        if (this.prefs != null) {
            try {
                printStream.println("saved game was:\n" + this.prefs.getString("savedGame", ""));
            } catch (Exception unused) {
            }
        }
        new RuntimeException("crashed here (native trace should follow after the Java trace)").printStackTrace();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i9) {
    }

    public native void onCaptureStatusChanged(boolean z);

    @Override // androidx.fragment.app.u, androidx.activity.m, h2.m, android.app.Activity
    public void onCreate(Bundle bundle) {
        System.out.println("**** NvEventQueueActivity onCreate");
        NvUtil.getInstance().setActivity(this);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        super.onCreate(bundle);
        if (this.wantsAccelerometer && this.mSensorManager == null) {
            this.mSensorManager = (SensorManager) getSystemService("sensor");
        }
        NvAPKFileHelper.getInstance().setContext(this);
        new NvAPKFile().is = null;
        try {
            jniNvAPKInit(getAssets());
        } catch (UnsatisfiedLinkError unused) {
        }
        this.display = getWindowManager().getDefaultDisplay();
        systemInit();
        hideSystemUI();
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.nvidia.devtech.d
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i9) {
                this.f3587a.lambda$onCreate$5(i9);
            }
        });
    }

    @Override // d.p, androidx.fragment.app.u, android.app.Activity
    public void onDestroy() {
        System.out.println("**** onDestroy");
        if (this.supportPauseResume) {
            quitAndWait();
            finish();
        }
        super.onDestroy();
        systemCleanup();
    }

    @Override // android.app.Activity
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        SurfaceView surfaceView;
        int action;
        boolean z = (motionEvent.getSource() & 8194) == 8194 || (motionEvent.getSource() & 131076) == 131076 || motionEvent.getToolType(0) == 3;
        if (z) {
            updateMouseUsage(true);
        }
        if (!z) {
            return super.onGenericMotionEvent(motionEvent);
        }
        if (motionEvent.getAction() == 8) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int i9 = axisValue > 0.0f ? 92 : 93;
                onNativeKeyEvent(i9, true, 0);
                onNativeKeyEvent(i9, false, 0);
            }
            return true;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 23) {
            return true;
        }
        this.currentBS = motionEvent.getButtonState();
        if (this.isCustomCursorVisible && ((action = motionEvent.getAction()) == 2 || action == 7)) {
            this.virtualCursorX = motionEvent.getX();
            this.virtualCursorY = motionEvent.getY();
            SurfaceView surfaceView2 = this.view;
            if (surfaceView2 != null && surfaceView2.getWidth() > 0 && this.view.getHeight() > 0) {
                this.virtualCursorX = Math.max(0.0f, Math.min(this.virtualCursorX, this.view.getWidth() - 10));
                this.virtualCursorY = Math.max(0.0f, Math.min(this.virtualCursorY, this.view.getHeight() - 10));
            }
            if (this.customCursorImageView != null) {
                ensureCustomCursorOnTop();
                this.customCursorImageView.setX(this.virtualCursorX);
                this.customCursorImageView.setY(this.virtualCursorY);
            }
            updateCursorPos(this.virtualCursorX, this.virtualCursorY);
        } else if (i10 < 26 || (surfaceView = this.view) == null || !surfaceView.hasPointerCapture() || !(motionEvent.getAction() == 2 || motionEvent.getAction() == 7)) {
            if (isMouseButtonChanged(1)) {
                boolean zMouseButtonDown = mouseButtonDown(1);
                mouseButtonEvent(0, zMouseButtonDown);
                touchEvent(!zMouseButtonDown ? 1 : 0, (int) motionEvent.getX(), (int) motionEvent.getY(), motionEvent);
            }
            if (isMouseButtonChanged(2)) {
                mouseButtonEvent(1, mouseButtonDown(2));
            }
            if (isMouseButtonChanged(EGL_OPENGL_ES2_BIT)) {
                mouseButtonEvent(2, mouseButtonDown(EGL_OPENGL_ES2_BIT));
            }
        } else {
            float axisValue2 = motionEvent.getAxisValue(27);
            float axisValue3 = motionEvent.getAxisValue(28);
            if (axisValue2 == 0.0f && axisValue3 == 0.0f) {
                axisValue2 = motionEvent.getX();
                axisValue3 = motionEvent.getY();
            }
            if (axisValue2 != 0.0f || axisValue3 != 0.0f) {
                mouseMoveEvent(axisValue2, axisValue3);
            }
        }
        this.savedBS = this.currentBS;
        return true;
    }

    @Override // d.p, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i9, KeyEvent keyEvent) {
        int i10 = i9 == 111 ? EGL_OPENGL_ES2_BIT : i9;
        if (i10 == 24 || i10 == 25) {
            return super.onKeyDown(i10, keyEvent);
        }
        boolean zOnKeyDown = false;
        if (i10 == 89 || i10 == 85 || i10 == 90) {
            return false;
        }
        if (i10 != 82 && i10 != EGL_OPENGL_ES2_BIT) {
            zOnKeyDown = super.onKeyDown(i10, keyEvent);
        }
        if (zOnKeyDown) {
            return zOnKeyDown;
        }
        SurfaceView surfaceView = this.view;
        if ((surfaceView instanceof gSurfaceView) && ((gSurfaceView) surfaceView).handleKeyEvent(keyEvent)) {
            return true;
        }
        return keyEvent(keyEvent.getAction(), i10, keyEvent.getUnicodeChar(), keyEvent.getMetaState(), keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i9, KeyEvent keyEvent) {
        int i10 = i9 == 111 ? EGL_OPENGL_ES2_BIT : i9;
        if (i10 == 115) {
            boolean zIsCapsLockOn = keyEvent.isCapsLockOn();
            this.capsLockOn = zIsCapsLockOn;
            keyEvent(zIsCapsLockOn ? 3 : EGL_OPENGL_ES2_BIT, 115, 0, 0, keyEvent);
        }
        if (i10 == 89 || i10 == 85 || i10 == 90) {
            return false;
        }
        if (super.onKeyUp(i10, keyEvent)) {
            return true;
        }
        return keyEvent(keyEvent.getAction(), i10, keyEvent.getUnicodeChar(), keyEvent.getMetaState(), keyEvent);
    }

    public native boolean onNativeKeyEvent(int i9, boolean z, int i10);

    @Override // androidx.fragment.app.u, android.app.Activity
    public void onPause() {
        PrintStream printStream = System.out;
        printStream.println("**** onPause");
        super.onPause();
        if (this.supportPauseResume) {
            printStream.println("java is invoking pauseEvent(), this will block until\nthe client calls NVEventPauseProcessed");
            if (this.ResumeEventDone) {
                pauseEvent();
            }
            printStream.println("pauseEvent() returned");
        } else {
            quitAndWait();
            finish();
        }
        this.paused = true;
    }

    @Override // android.app.Activity
    public void onRestart() {
        System.out.println("**** onRestart");
        super.onRestart();
    }

    @Override // androidx.fragment.app.u, android.app.Activity
    public void onResume() {
        System.out.println("**** onResume");
        super.onResume();
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null) {
            sensorManager.registerListener(this, sensorManager.getDefaultSensor(1), this.mSensorDelay);
        }
        this.paused = false;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            float[] fArr = sensorEvent.values;
            accelerometerEvent(fArr[0], fArr[1], fArr[2]);
        }
    }

    @Override // d.p, androidx.fragment.app.u, android.app.Activity
    public void onStop() {
        System.out.println("**** onStop");
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 8194) == 8194 || motionEvent.getToolType(0) == 3) {
            updateMouseUsage(true);
            return false;
        }
        updateMouseUsage(false);
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            return zOnTouchEvent;
        }
        if (!this.wantsMultitouch) {
            return touchEvent(motionEvent.getAction(), (int) motionEvent.getX(), (int) motionEvent.getY(), motionEvent);
        }
        int pointerCount = motionEvent.getPointerCount();
        int i9 = 0;
        int x8 = 0;
        int y8 = 0;
        int x9 = 0;
        int y9 = 0;
        for (int i10 = 0; i10 < pointerCount; i10++) {
            if (motionEvent.getPointerId(i10) < 2) {
                if (i9 == 0) {
                    i9++;
                    x8 = (int) motionEvent.getX(i10);
                    y8 = (int) motionEvent.getY(i10);
                } else if (i9 == 1) {
                    i9++;
                    x9 = (int) motionEvent.getX(i10);
                    y9 = (int) motionEvent.getY(i10);
                }
            }
        }
        return multiTouchEvent(motionEvent.getAction(), i9, x8, y8, x9, y9, motionEvent);
    }

    public native void pauseEvent();

    public native void quitAndWait();

    public void resetVirtualCursorPosition() {
        runOnUiThread(new Runnable() { // from class: com.nvidia.devtech.NvEventQueueActivity.2
            @Override // java.lang.Runnable
            public void run() {
                NvEventQueueActivity nvEventQueueActivity = NvEventQueueActivity.this;
                nvEventQueueActivity.virtualCursorX = -1.0f;
                nvEventQueueActivity.virtualCursorY = -1.0f;
            }
        });
    }

    public native void resumeEvent();

    public void sendDirectInputText(String str, int i9) {
        UI ui;
        if (!(this instanceof SAMP) || (ui = ((SAMP) this).ui) == null) {
            return;
        }
        ui._sendDirectInput(str, i9);
    }

    public void setCaretPosition(int i9) {
        runOnUiThread(new b(this, i9, 1));
    }

    public void setCursorSensitivity(float f9) {
        this.cursorSensitivity = f9;
    }

    public void setCursorSize(int i9) {
        runOnUiThread(new b(this, i9, 0));
    }

    public void setDialogMode(boolean z) {
        runOnUiThread(new c(this, z, 0));
    }

    public void setGameWindowSize(int i9, int i10) {
        if ((!IsPortrait() || i9 <= i10) && (IsPortrait() || i10 <= i9)) {
            setWindowSize(i9, i10);
        } else {
            setWindowSize(i10, i9);
        }
    }

    public void setInputText(String str, int i9) {
        runOnUiThread(new r3.a(this, str, i9));
    }

    public void setPointerCapture(final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.nvidia.devtech.NvEventQueueActivity.3
            @Override // java.lang.Runnable
            public void run() {
                SurfaceView surfaceView;
                NvEventQueueActivity nvEventQueueActivity;
                SurfaceView surfaceView2;
                NvEventQueueActivity nvEventQueueActivity2;
                float height;
                boolean z8 = !z;
                if (z8) {
                    NvEventQueueActivity nvEventQueueActivity3 = NvEventQueueActivity.this;
                    if (!nvEventQueueActivity3.isCustomCursorVisible) {
                        if (nvEventQueueActivity3.virtualCursorX <= 0.0f || nvEventQueueActivity3.virtualCursorY <= 0.0f) {
                            SurfaceView surfaceView3 = nvEventQueueActivity3.view;
                            if (surfaceView3 == null || surfaceView3.getWidth() <= 0 || NvEventQueueActivity.this.view.getHeight() <= 0) {
                                nvEventQueueActivity2 = NvEventQueueActivity.this;
                                height = 500.0f;
                                nvEventQueueActivity2.virtualCursorX = 500.0f;
                            } else {
                                NvEventQueueActivity nvEventQueueActivity4 = NvEventQueueActivity.this;
                                nvEventQueueActivity4.virtualCursorX = nvEventQueueActivity4.view.getWidth() / 2.0f;
                                nvEventQueueActivity2 = NvEventQueueActivity.this;
                                height = nvEventQueueActivity2.view.getHeight() / 2.0f;
                            }
                            nvEventQueueActivity2.virtualCursorY = height;
                        }
                        NvEventQueueActivity nvEventQueueActivity5 = NvEventQueueActivity.this;
                        ImageView imageView = nvEventQueueActivity5.customCursorImageView;
                        if (imageView != null) {
                            imageView.setX(nvEventQueueActivity5.virtualCursorX);
                            NvEventQueueActivity nvEventQueueActivity6 = NvEventQueueActivity.this;
                            nvEventQueueActivity6.customCursorImageView.setY(nvEventQueueActivity6.virtualCursorY);
                        }
                        NvEventQueueActivity nvEventQueueActivity7 = NvEventQueueActivity.this;
                        nvEventQueueActivity7.updateCursorPos(nvEventQueueActivity7.virtualCursorX, nvEventQueueActivity7.virtualCursorY);
                    }
                }
                NvEventQueueActivity nvEventQueueActivity8 = NvEventQueueActivity.this;
                nvEventQueueActivity8.isCustomCursorVisible = z8;
                ImageView imageView2 = nvEventQueueActivity8.customCursorImageView;
                if (imageView2 != null) {
                    imageView2.setVisibility((z8 && nvEventQueueActivity8.isUsingMouse) ? 0 : 8);
                    NvEventQueueActivity nvEventQueueActivity9 = NvEventQueueActivity.this;
                    if (nvEventQueueActivity9.isCustomCursorVisible && nvEventQueueActivity9.isUsingMouse) {
                        nvEventQueueActivity9.ensureCustomCursorOnTop();
                    }
                }
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 24 && (surfaceView2 = (nvEventQueueActivity = NvEventQueueActivity.this).view) != null) {
                    surfaceView2.setPointerIcon(PointerIcon.getSystemIcon(nvEventQueueActivity, 0));
                }
                NvEventQueueActivity.this.onCaptureStatusChanged(z);
                if (i9 < 26 || (surfaceView = NvEventQueueActivity.this.view) == null || surfaceView.hasPointerCapture()) {
                    return;
                }
                NvEventQueueActivity.this.view.requestPointerCapture();
            }
        });
    }

    public void setSoftKeyboardActive(boolean z) {
        this.isSoftKeyboardActive = z;
        setPointerCapture(!this.isCustomCursorVisible);
    }

    public native void setWindowSize(int i9, int i10);

    public void showSoftwareKeyboard(boolean z) {
        runOnUiThread(new c(this, z, 1));
    }

    public void showSystemUI() {
        SurfaceView surfaceView = this.view;
        if (surfaceView != null) {
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    getWindow().setDecorFitsSystemWindows(false);
                    WindowInsetsController insetsController = getWindow().getInsetsController();
                    if (insetsController != null && insetsController.getSystemBarsBehavior() != 2) {
                        insetsController.show(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                        insetsController.setSystemBarsBehavior(2);
                    }
                } else {
                    surfaceView.setSystemUiVisibility(1792);
                }
            } catch (Exception unused) {
            }
        }
    }

    public boolean swapBuffers() {
        PrintStream printStream;
        String str;
        int i9 = this.SwapBufferSkip;
        if (i9 > 0) {
            this.SwapBufferSkip = i9 - 1;
            System.out.println("swapBuffer wait");
            return true;
        }
        EGLSurface eGLSurface = this.eglSurface;
        if (eGLSurface == null) {
            printStream = System.out;
            str = "eglSurface is NULL";
        } else {
            if (this.egl.eglSwapBuffers(this.eglDisplay, eGLSurface)) {
                return true;
            }
            printStream = System.out;
            str = "eglSwapBufferrr: " + this.egl.eglGetError();
        }
        printStream.println(str);
        return false;
    }

    public void systemCleanup() {
        if (this.ranInit) {
            cleanup();
        }
        cleanupEGL();
    }

    public boolean systemInit() {
        System.out.println("In systemInit");
        if (!this.GetGLExtensions && this.supportPauseResume) {
            init(false);
        }
        gSurfaceView gsurfaceview = new gSurfaceView(this);
        this.view = gsurfaceview;
        gsurfaceview.myActivity = this;
        gsurfaceview.setFocusable(true);
        this.view.setFocusableInTouchMode(true);
        this.view.setBackgroundColor(0);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26) {
            this.view.setDefaultFocusHighlightEnabled(false);
        }
        this.view.requestFocus();
        if (i9 >= 26) {
            this.view.requestPointerCapture();
            this.view.setOnCapturedPointerListener(new View.OnCapturedPointerListener() { // from class: com.nvidia.devtech.NvEventQueueActivity.4
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // android.view.View.OnCapturedPointerListener
                public boolean onCapturedPointer(View view, MotionEvent motionEvent) {
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 23) {
                        view.requestUnbufferedDispatch(motionEvent);
                    }
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 8) {
                        float axisValue = motionEvent.getAxisValue(9);
                        if (axisValue != 0.0f) {
                            int i11 = axisValue > 0.0f ? 92 : 93;
                            NvEventQueueActivity.this.onNativeKeyEvent(i11, true, 0);
                            NvEventQueueActivity.this.onNativeKeyEvent(i11, false, 0);
                        }
                        return true;
                    }
                    if (i10 >= 23) {
                        NvEventQueueActivity.this.currentBS = motionEvent.getButtonState();
                        if (NvEventQueueActivity.this.isMouseButtonChanged(1)) {
                            boolean zMouseButtonDown = NvEventQueueActivity.this.mouseButtonDown(1);
                            NvEventQueueActivity.this.mouseButtonEvent(0, zMouseButtonDown);
                            NvEventQueueActivity nvEventQueueActivity = NvEventQueueActivity.this;
                            if (nvEventQueueActivity.isCustomCursorVisible) {
                                nvEventQueueActivity.touchEvent(!zMouseButtonDown ? 1 : 0, (int) nvEventQueueActivity.virtualCursorX, (int) nvEventQueueActivity.virtualCursorY, motionEvent);
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                long jUptimeMillis2 = SystemClock.uptimeMillis();
                                int i12 = !zMouseButtonDown ? 1 : 0;
                                NvEventQueueActivity nvEventQueueActivity2 = NvEventQueueActivity.this;
                                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis2, i12, nvEventQueueActivity2.virtualCursorX, nvEventQueueActivity2.virtualCursorY, 0);
                                motionEventObtain.setSource(4098);
                                NvEventQueueActivity.this.getWindow().getDecorView().dispatchTouchEvent(motionEventObtain);
                                motionEventObtain.recycle();
                            } else {
                                nvEventQueueActivity.touchEvent(!zMouseButtonDown ? 1 : 0, view.getWidth() / 2, view.getHeight() / 2, motionEvent);
                            }
                        }
                        if (NvEventQueueActivity.this.isMouseButtonChanged(2)) {
                            boolean zMouseButtonDown2 = NvEventQueueActivity.this.mouseButtonDown(2);
                            NvEventQueueActivity.this.mouseButtonEvent(1, zMouseButtonDown2);
                            NvEventQueueActivity nvEventQueueActivity3 = NvEventQueueActivity.this;
                            if (nvEventQueueActivity3.isCustomCursorVisible) {
                                nvEventQueueActivity3.touchEvent(!zMouseButtonDown2 ? 1 : 0, (int) nvEventQueueActivity3.virtualCursorX, (int) nvEventQueueActivity3.virtualCursorY, motionEvent);
                                long jUptimeMillis3 = SystemClock.uptimeMillis();
                                long jUptimeMillis4 = SystemClock.uptimeMillis();
                                int i13 = !zMouseButtonDown2 ? 1 : 0;
                                NvEventQueueActivity nvEventQueueActivity4 = NvEventQueueActivity.this;
                                MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis3, jUptimeMillis4, i13, nvEventQueueActivity4.virtualCursorX, nvEventQueueActivity4.virtualCursorY, 0);
                                motionEventObtain2.setSource(4098);
                                NvEventQueueActivity.this.getWindow().getDecorView().dispatchTouchEvent(motionEventObtain2);
                                motionEventObtain2.recycle();
                            }
                        }
                        if (NvEventQueueActivity.this.isMouseButtonChanged(NvEventQueueActivity.EGL_OPENGL_ES2_BIT)) {
                            NvEventQueueActivity nvEventQueueActivity5 = NvEventQueueActivity.this;
                            nvEventQueueActivity5.mouseButtonEvent(2, nvEventQueueActivity5.mouseButtonDown(NvEventQueueActivity.EGL_OPENGL_ES2_BIT));
                        }
                        NvEventQueueActivity nvEventQueueActivity6 = NvEventQueueActivity.this;
                        nvEventQueueActivity6.savedBS = nvEventQueueActivity6.currentBS;
                        if (actionMasked == 11 || actionMasked == 12) {
                            return true;
                        }
                    }
                    if (actionMasked != 2 && actionMasked != 7) {
                        return true;
                    }
                    float axisValue2 = motionEvent.getAxisValue(27);
                    float axisValue3 = motionEvent.getAxisValue(28);
                    if (axisValue2 == 0.0f && axisValue3 == 0.0f) {
                        axisValue2 = motionEvent.getX();
                        axisValue3 = motionEvent.getY();
                    }
                    NvEventQueueActivity nvEventQueueActivity7 = NvEventQueueActivity.this;
                    if (nvEventQueueActivity7.isCustomCursorVisible) {
                        float f9 = nvEventQueueActivity7.virtualCursorX;
                        float f10 = nvEventQueueActivity7.cursorSensitivity;
                        nvEventQueueActivity7.virtualCursorX = (axisValue2 * f10) + f9;
                        nvEventQueueActivity7.virtualCursorY = (axisValue3 * f10) + nvEventQueueActivity7.virtualCursorY;
                        if (view.getWidth() > 0 && view.getHeight() > 0) {
                            NvEventQueueActivity nvEventQueueActivity8 = NvEventQueueActivity.this;
                            nvEventQueueActivity8.virtualCursorX = Math.max(0.0f, Math.min(nvEventQueueActivity8.virtualCursorX, view.getWidth() - 10));
                            NvEventQueueActivity nvEventQueueActivity9 = NvEventQueueActivity.this;
                            nvEventQueueActivity9.virtualCursorY = Math.max(0.0f, Math.min(nvEventQueueActivity9.virtualCursorY, view.getHeight() - 10));
                        }
                        NvEventQueueActivity nvEventQueueActivity10 = NvEventQueueActivity.this;
                        if (nvEventQueueActivity10.customCursorImageView != null) {
                            nvEventQueueActivity10.ensureCustomCursorOnTop();
                            NvEventQueueActivity nvEventQueueActivity11 = NvEventQueueActivity.this;
                            nvEventQueueActivity11.customCursorImageView.setX(nvEventQueueActivity11.virtualCursorX);
                            NvEventQueueActivity nvEventQueueActivity12 = NvEventQueueActivity.this;
                            nvEventQueueActivity12.customCursorImageView.setY(nvEventQueueActivity12.virtualCursorY);
                        }
                        NvEventQueueActivity nvEventQueueActivity13 = NvEventQueueActivity.this;
                        nvEventQueueActivity13.updateCursorPos(nvEventQueueActivity13.virtualCursorX, nvEventQueueActivity13.virtualCursorY);
                        if (NvEventQueueActivity.this.mouseButtonDown(2) || NvEventQueueActivity.this.mouseButtonDown(1)) {
                            long jUptimeMillis5 = SystemClock.uptimeMillis();
                            long jUptimeMillis6 = SystemClock.uptimeMillis();
                            NvEventQueueActivity nvEventQueueActivity14 = NvEventQueueActivity.this;
                            MotionEvent motionEventObtain3 = MotionEvent.obtain(jUptimeMillis5, jUptimeMillis6, 2, nvEventQueueActivity14.virtualCursorX, nvEventQueueActivity14.virtualCursorY, 0);
                            motionEventObtain3.setSource(4098);
                            NvEventQueueActivity.this.getWindow().getDecorView().dispatchTouchEvent(motionEventObtain3);
                            motionEventObtain3.recycle();
                        }
                    } else if (axisValue2 != 0.0f || axisValue3 != 0.0f) {
                        nvEventQueueActivity7.mouseMoveEvent(axisValue2, axisValue3);
                    }
                    return true;
                }
            });
        }
        SurfaceHolder holder = this.view.getHolder();
        this.holder = holder;
        holder.setKeepScreenOn(true);
        if (this.isShieldTV) {
            this.holder.setFixedSize(this.maxDisplayWidth, this.maxDisplayHeight);
        }
        this.holder.addCallback(new SurfaceHolder.Callback() { // from class: com.nvidia.devtech.NvEventQueueActivity.5
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
                System.out.println("Surface changed: " + i11 + ", " + i12);
                NvEventQueueActivity.this.surfaceWidth = i11;
                NvEventQueueActivity.this.surfaceHeight = i12;
                NvEventQueueActivity nvEventQueueActivity = NvEventQueueActivity.this;
                nvEventQueueActivity.setGameWindowSize(nvEventQueueActivity.surfaceWidth, NvEventQueueActivity.this.surfaceHeight);
                NvEventQueueActivity.this.hideSystemUI();
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                NvEventQueueActivity nvEventQueueActivity = NvEventQueueActivity.this;
                boolean z = nvEventQueueActivity.cachedSurfaceHolder == null;
                nvEventQueueActivity.cachedSurfaceHolder = surfaceHolder;
                if (!z && nvEventQueueActivity.ResumeEventDone) {
                    nvEventQueueActivity.resumeEvent();
                }
                NvEventQueueActivity.this.ranInit = true;
                NvEventQueueActivity nvEventQueueActivity2 = NvEventQueueActivity.this;
                if (!nvEventQueueActivity2.supportPauseResume) {
                    nvEventQueueActivity2.init(nvEventQueueActivity2.GetGLExtensions);
                }
                System.out.println("surfaceCreated: w:" + NvEventQueueActivity.this.surfaceWidth + ", h:" + NvEventQueueActivity.this.surfaceHeight);
                NvEventQueueActivity nvEventQueueActivity3 = NvEventQueueActivity.this;
                nvEventQueueActivity3.setGameWindowSize(nvEventQueueActivity3.surfaceWidth, NvEventQueueActivity.this.surfaceHeight);
                NvEventQueueActivity nvEventQueueActivity4 = NvEventQueueActivity.this;
                if (nvEventQueueActivity4.GetGLExtensions && nvEventQueueActivity4.supportPauseResume && z) {
                    nvEventQueueActivity4.init(true);
                }
                if (z) {
                    NvEventQueueActivity.this.GamepadReportSurfaceCreated(surfaceHolder);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                NvEventQueueActivity.this.pauseEvent();
                NvEventQueueActivity.this.destroyEGLSurface();
                NvEventQueueActivity.this.viewIsActive = false;
            }
        });
        if (!this.delaySetContentView) {
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.addView(this.view, new FrameLayout.LayoutParams(-1, -1));
            ImageView imageView = new ImageView(this);
            this.customCursorImageView = imageView;
            imageView.setClickable(false);
            this.customCursorImageView.setFocusable(false);
            Bitmap bitmapLoadCustomCursorBitmap = loadCustomCursorBitmap();
            if (bitmapLoadCustomCursorBitmap == null) {
                bitmapLoadCustomCursorBitmap = Bitmap.createBitmap(32, 32, Bitmap.Config.ARGB_8888);
                bitmapLoadCustomCursorBitmap.eraseColor(-65536);
            }
            this.customCursorImageView.setImageBitmap(bitmapLoadCustomCursorBitmap);
            this.customCursorImageView.setLayoutParams(new FrameLayout.LayoutParams(32, 32));
            this.customCursorImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.customCursorImageView.setVisibility(8);
            setContentView(frameLayout);
            ensureCustomCursorOnTop();
            setContentView(frameLayout);
        }
        return true;
    }

    public native boolean touchEvent(int i9, int i10, int i11, MotionEvent motionEvent);

    public boolean unMakeCurrent() {
        EGL10 egl10 = this.egl;
        EGLDisplay eGLDisplay = this.eglDisplay;
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        if (egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT)) {
            return true;
        }
        System.out.println("egl(Un)MakeCurrent err: " + this.egl.eglGetError());
        return false;
    }

    public native void updateCursorPos(float f9, float f10);

    public void updateMouseUsage(boolean z) {
        if (this.isUsingMouse != z) {
            this.isUsingMouse = z;
            runOnUiThread(new Runnable() { // from class: com.nvidia.devtech.NvEventQueueActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    NvEventQueueActivity nvEventQueueActivity = NvEventQueueActivity.this;
                    ImageView imageView = nvEventQueueActivity.customCursorImageView;
                    if (imageView != null) {
                        imageView.setVisibility((nvEventQueueActivity.isCustomCursorVisible && nvEventQueueActivity.isUsingMouse) ? 0 : 8);
                        NvEventQueueActivity nvEventQueueActivity2 = NvEventQueueActivity.this;
                        if (nvEventQueueActivity2.isCustomCursorVisible && nvEventQueueActivity2.isUsingMouse) {
                            nvEventQueueActivity2.ensureCustomCursorOnTop();
                        }
                    }
                }
            });
        }
    }
}
