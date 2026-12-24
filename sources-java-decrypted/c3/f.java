package c3;

import a0.a0;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.emoji2.text.l;
import v1.u;

/* JADX INFO: loaded from: classes.dex */
public final class f implements KeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyListener f2701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f2702b;

    public f(KeyListener keyListener) {
        u uVar = new u();
        this.f2701a = keyListener;
        this.f2702b = uVar;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i9) {
        this.f2701a.clearMetaKeyState(view, editable, i9);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f2701a.getInputType();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i9, KeyEvent keyEvent) {
        boolean zA;
        this.f2702b.getClass();
        Object obj = l.f1230j;
        if (i9 != 67) {
            if (i9 == 112) {
                zA = a0.a(editable, keyEvent, true);
            }
            if (this.f2701a.onKeyDown(view, editable, i9, keyEvent)) {
                return true;
            }
            return false;
        }
        zA = a0.a(editable, keyEvent, false);
        if (zA) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            return true;
        }
        if (this.f2701a.onKeyDown(view, editable, i9, keyEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f2701a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i9, KeyEvent keyEvent) {
        return this.f2701a.onKeyUp(view, editable, i9, keyEvent);
    }
}
