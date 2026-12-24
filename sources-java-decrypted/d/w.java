package d;

import android.content.Context;
import android.os.Build;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Window.Callback {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Window.Callback f3776s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i0 f3777t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3778u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3779v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3780w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ c0 f3781x;

    public w(c0 c0Var, Window.Callback callback) {
        this.f3781x = c0Var;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f3776s = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.f3778u = true;
            callback.onContentChanged();
        } finally {
            this.f3778u = false;
        }
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f3776s.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f3776s.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void onAttachedToWindow() {
        this.f3776s.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f3776s.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.f3779v;
        Window.Callback callback = this.f3776s;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.f3781x.t(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (this.f3776s.dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        c0 c0Var = this.f3781x;
        c0Var.z();
        b bVar = c0Var.z;
        if (bVar != null && bVar.i(keyCode, keyEvent)) {
            return true;
        }
        b0 b0Var = c0Var.X;
        if (b0Var != null && c0Var.D(b0Var, keyEvent.getKeyCode(), keyEvent)) {
            b0 b0Var2 = c0Var.X;
            if (b0Var2 == null) {
                return true;
            }
            b0Var2.f3604l = true;
            return true;
        }
        if (c0Var.X == null) {
            b0 b0VarY = c0Var.y(0);
            c0Var.E(b0VarY, keyEvent);
            boolean zD = c0Var.D(b0VarY, keyEvent.getKeyCode(), keyEvent);
            b0VarY.f3603k = false;
            if (zD) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f3776s.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f3776s.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f3776s.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void onDetachedFromWindow() {
        this.f3776s.onDetachedFromWindow();
    }

    public final boolean f(int i9, Menu menu) {
        return this.f3776s.onMenuOpened(i9, menu);
    }

    public final void g(int i9, Menu menu) {
        this.f3776s.onPanelClosed(i9, menu);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void onPointerCaptureChanged(boolean z) {
        h.q.a(this.f3776s, z);
    }

    public final void i(List list, Menu menu, int i9) {
        h.p.a(this.f3776s, list, menu, i9);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f3776s.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void onWindowFocusChanged(boolean z) {
        this.f3776s.onWindowFocusChanged(z);
    }

    public final h.i l(ActionMode.Callback callback) {
        c0 c0Var = this.f3781x;
        Context context = c0Var.f3630v;
        h.h hVar = new h.h();
        hVar.f4734b = context;
        hVar.f4733a = callback;
        hVar.f4735c = new ArrayList();
        hVar.f4736d = new o.k();
        h.c cVarL = c0Var.l(hVar);
        if (cVarL != null) {
            return hVar.i(cVarL);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f3778u) {
            this.f3776s.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i9, Menu menu) {
        if (i9 != 0 || (menu instanceof i.o)) {
            return this.f3776s.onCreatePanelMenu(i9, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i9) {
        i0 i0Var = this.f3777t;
        if (i0Var != null) {
            View view = i9 == 0 ? new View(i0Var.f3682s.f3689a.f5594a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.f3776s.onCreatePanelView(i9);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i9, MenuItem menuItem) {
        return this.f3776s.onMenuItemSelected(i9, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i9, Menu menu) {
        f(i9, menu);
        c0 c0Var = this.f3781x;
        if (i9 == 108) {
            c0Var.z();
            b bVar = c0Var.z;
            if (bVar != null) {
                bVar.c(true);
            }
        } else {
            c0Var.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i9, Menu menu) {
        if (this.f3780w) {
            this.f3776s.onPanelClosed(i9, menu);
            return;
        }
        g(i9, menu);
        c0 c0Var = this.f3781x;
        if (i9 == 108) {
            c0Var.z();
            b bVar = c0Var.z;
            if (bVar != null) {
                bVar.c(false);
                return;
            }
            return;
        }
        if (i9 != 0) {
            c0Var.getClass();
            return;
        }
        b0 b0VarY = c0Var.y(i9);
        if (b0VarY.f3605m) {
            c0Var.r(b0VarY, false);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i9, View view, Menu menu) {
        i.o oVar = menu instanceof i.o ? (i.o) menu : null;
        if (i9 == 0 && oVar == null) {
            return false;
        }
        if (oVar != null) {
            oVar.f5100x = true;
        }
        i0 i0Var = this.f3777t;
        if (i0Var != null && i9 == 0) {
            k0 k0Var = i0Var.f3682s;
            if (!k0Var.f3692d) {
                k0Var.f3689a.f5605l = true;
                k0Var.f3692d = true;
            }
        }
        boolean zOnPreparePanel = this.f3776s.onPreparePanel(i9, view, menu);
        if (oVar != null) {
            oVar.f5100x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i9) {
        i.o oVar = this.f3781x.y(0).f3600h;
        if (oVar != null) {
            i(list, oVar, i9);
        } else {
            i(list, menu, i9);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f3776s.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        if (Build.VERSION.SDK_INT >= 23) {
            return null;
        }
        this.f3781x.getClass();
        return l(callback);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return h.o.a(this.f3776s, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i9) {
        this.f3781x.getClass();
        if (i9 != 0) {
            return h.o.b(this.f3776s, callback, i9);
        }
        return l(callback);
    }
}
