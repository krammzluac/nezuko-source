package c3;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.emoji2.text.l;
import j.p3;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import v1.u;

/* JADX INFO: loaded from: classes.dex */
public final class a extends u {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final EditText f2691w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final i f2692x;

    public a(EditText editText) {
        this.f2691w = editText;
        i iVar = new i(editText);
        this.f2692x = iVar;
        editText.addTextChangedListener(iVar);
        if (c.f2695b == null) {
            synchronized (c.f2694a) {
                try {
                    if (c.f2695b == null) {
                        c cVar = new c();
                        try {
                            c.f2696c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, c.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        c.f2695b = cVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(c.f2695b);
    }

    public final KeyListener m(KeyListener keyListener) {
        if (keyListener instanceof f) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new f(keyListener);
    }

    public final InputConnection n(InputConnection inputConnection, EditorInfo editorInfo) {
        return inputConnection instanceof d ? inputConnection : new d(this.f2691w, inputConnection, editorInfo);
    }

    public final void o(boolean z) {
        i iVar = this.f2692x;
        if (iVar.f2710v != z) {
            if (iVar.f2709u != null) {
                l lVarA = l.a();
                p3 p3Var = iVar.f2709u;
                lVarA.getClass();
                s4.h.n(p3Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = lVarA.f1232a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    lVarA.f1233b.remove(p3Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            iVar.f2710v = z;
            if (z) {
                i.a(iVar.f2707s, l.a().b());
            }
        }
    }
}
