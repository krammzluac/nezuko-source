package i;

import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public final class y implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ a0 f5140s;

    public y(a0 a0Var) {
        this.f5140s = a0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f5140s.c();
    }
}
