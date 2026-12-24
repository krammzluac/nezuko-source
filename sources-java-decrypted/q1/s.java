package q1;

import android.R;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class s implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f7409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f7412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f7413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7414f;

    public s(y yVar, b0 b0Var, boolean z) {
        v4.d.m(yVar, "initState");
        this.f7409a = b0Var;
        this.f7410b = z;
        this.f7412d = yVar;
        this.f7413e = new ArrayList();
        this.f7414f = true;
    }

    public final void a(f fVar) {
        this.f7411c++;
        try {
            this.f7413e.add(fVar);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i9 = this.f7411c - 1;
        this.f7411c = i9;
        if (i9 == 0) {
            ArrayList arrayList = this.f7413e;
            if (!arrayList.isEmpty()) {
                ArrayList arrayListT0 = z6.o.T0(arrayList);
                b0 b0Var = this.f7409a;
                b0Var.getClass();
                b0Var.f7377a.f7381b.invoke(arrayListT0);
                arrayList.clear();
            }
        }
        return this.f7411c > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.f7414f;
        if (!z) {
            return z;
        }
        this.f7411c++;
        return true;
    }

    public final void c(int i9) {
        sendKeyEvent(new KeyEvent(0, i9));
        sendKeyEvent(new KeyEvent(1, i9));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i9) {
        boolean z = this.f7414f;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f7413e.clear();
        this.f7411c = 0;
        this.f7414f = false;
        b0 b0Var = this.f7409a;
        b0Var.getClass();
        c0 c0Var = b0Var.f7377a;
        int size = c0Var.f7385f.size();
        for (int i9 = 0; i9 < size; i9++) {
            ArrayList arrayList = c0Var.f7385f;
            if (v4.d.c(((WeakReference) arrayList.get(i9)).get(), this)) {
                arrayList.remove(i9);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z = this.f7414f;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i9, Bundle bundle) {
        v4.d.m(inputContentInfo, "inputContentInfo");
        boolean z = this.f7414f;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.f7414f;
        return z ? this.f7410b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i9) {
        boolean z = this.f7414f;
        if (z) {
            a(new c(i9, String.valueOf(charSequence)));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i9, int i10) {
        boolean z = this.f7414f;
        if (!z) {
            return z;
        }
        a(new d(i9, i10));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i9, int i10) {
        boolean z = this.f7414f;
        if (!z) {
            return z;
        }
        a(new e(i9, i10));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.f7414f;
        if (!z) {
            return z;
        }
        a(new g());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i9) {
        y yVar = this.f7412d;
        return TextUtils.getCapsMode(yVar.f7426a.f5765s, k1.y.b(yVar.f7427b), i9);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i9) {
        y yVar = this.f7412d;
        v4.d.m(yVar, "<this>");
        ExtractedText extractedText = new ExtractedText();
        k1.c cVar = yVar.f7426a;
        String str = cVar.f5765s;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j5 = yVar.f7427b;
        extractedText.selectionStart = k1.y.b(j5);
        extractedText.selectionEnd = k1.y.a(j5);
        extractedText.flags = !r7.i.z0(cVar.f5765s, '\n') ? 1 : 0;
        return extractedText;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i9) {
        y yVar = this.f7412d;
        long j5 = yVar.f7427b;
        int i10 = k1.y.f5890c;
        if (((int) (j5 >> 32)) == ((int) (j5 & 4294967295L))) {
            return null;
        }
        v4.d.m(yVar, "<this>");
        k1.c cVar = yVar.f7426a;
        cVar.getClass();
        long j9 = yVar.f7427b;
        return cVar.subSequence(k1.y.b(j9), k1.y.a(j9)).f5765s;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i9, int i10) {
        y yVar = this.f7412d;
        v4.d.m(yVar, "<this>");
        long j5 = yVar.f7427b;
        int iA = k1.y.a(j5);
        int iA2 = k1.y.a(j5) + i9;
        k1.c cVar = yVar.f7426a;
        return cVar.subSequence(iA, Math.min(iA2, cVar.f5765s.length())).f5765s;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i9, int i10) {
        y yVar = this.f7412d;
        v4.d.m(yVar, "<this>");
        long j5 = yVar.f7427b;
        return yVar.f7426a.subSequence(Math.max(0, k1.y.b(j5) - i9), k1.y.b(j5)).f5765s;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i9) {
        int i10;
        boolean z = this.f7414f;
        if (z) {
            z = false;
            switch (i9) {
                case R.id.selectAll:
                    a(new v(0, this.f7412d.f7426a.f5765s.length()));
                    break;
                case R.id.cut:
                    i10 = 277;
                    c(i10);
                    break;
                case R.id.copy:
                    i10 = 278;
                    c(i10);
                    break;
                case R.id.paste:
                    i10 = 279;
                    c(i10);
                    break;
            }
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i9) {
        int i10;
        boolean z = this.f7414f;
        if (z) {
            z = true;
            if (i9 != 0) {
                switch (i9) {
                    case 2:
                        i10 = 2;
                        break;
                    case 3:
                        i10 = 3;
                        break;
                    case 4:
                        i10 = 4;
                        break;
                    case 5:
                        i10 = 6;
                        break;
                    case 6:
                        i10 = 7;
                        break;
                    case 7:
                        i10 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i9);
                        i10 = 1;
                        break;
                }
            } else {
                i10 = 1;
            }
            this.f7409a.f7377a.f7382c.invoke(new h(i10));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.f7414f;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i9) {
        boolean z = this.f7414f;
        if (!z) {
            return z;
        }
        Log.w("RecordingIC", "requestCursorUpdates is not supported");
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        v4.d.m(keyEvent, "event");
        boolean z = this.f7414f;
        if (!z) {
            return z;
        }
        b0 b0Var = this.f7409a;
        b0Var.getClass();
        ((BaseInputConnection) b0Var.f7377a.f7386g.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i9, int i10) {
        boolean z = this.f7414f;
        if (z) {
            a(new t(i9, i10));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i9) {
        boolean z = this.f7414f;
        if (z) {
            a(new u(i9, String.valueOf(charSequence)));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i9, int i10) {
        boolean z = this.f7414f;
        if (!z) {
            return z;
        }
        a(new v(i9, i10));
        return true;
    }
}
