package androidx.fragment.app;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class l extends i8.l {
    public final /* synthetic */ m A;
    public final /* synthetic */ i8.l z;

    public l(m mVar, o oVar) {
        this.A = mVar;
        this.z = oVar;
    }

    @Override // i8.l
    public final View q(int i9) {
        i8.l lVar = this.z;
        if (lVar.t()) {
            return lVar.q(i9);
        }
        Dialog dialog = this.A.f1407x0;
        if (dialog != null) {
            return dialog.findViewById(i9);
        }
        return null;
    }

    @Override // i8.l
    public final boolean t() {
        return this.z.t() || this.A.B0;
    }
}
