package androidx.fragment.app;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class j implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ m f1366s;

    public j(m mVar) {
        this.f1366s = mVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m mVar = this.f1366s;
        Dialog dialog = mVar.f1407x0;
        if (dialog != null) {
            mVar.onCancel(dialog);
        }
    }
}
