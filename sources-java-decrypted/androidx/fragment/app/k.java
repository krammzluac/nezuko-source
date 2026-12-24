package androidx.fragment.app;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class k implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ m f1370s;

    public k(m mVar) {
        this.f1370s = mVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        m mVar = this.f1370s;
        Dialog dialog = mVar.f1407x0;
        if (dialog != null) {
            mVar.onDismiss(dialog);
        }
    }
}
