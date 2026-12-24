package d;

import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import j.v3;

/* JADX INFO: loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3634s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f3635t;

    public /* synthetic */ d(int i9, Object obj) {
        this.f3634s = i9;
        this.f3635t = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message messageObtain = null;
        messageObtain = null;
        int i9 = this.f3634s;
        Object obj = this.f3635t;
        switch (i9) {
            case 0:
                l lVar = (l) obj;
                if ((view == lVar.f3707k && (message2 = lVar.f3709m) != null) || (view == lVar.f3711o && (message2 = lVar.f3713q) != null)) {
                    messageObtain = Message.obtain(message2);
                } else if (view == lVar.f3715s && (message = lVar.f3717u) != null) {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                lVar.K.obtainMessage(1, lVar.f3698b).sendToTarget();
                break;
            case 1:
                v3 v3Var = ((Toolbar) obj).f689h0;
                i.q qVar = v3Var != null ? v3Var.f5540t : null;
                if (qVar != null) {
                    qVar.collapseActionView();
                }
                break;
            default:
                com.google.android.material.datepicker.m mVar = (com.google.android.material.datepicker.m) obj;
                int i10 = mVar.f3354q0;
                if (i10 == 2) {
                    mVar.J(1);
                } else if (i10 == 1) {
                    mVar.J(2);
                }
                break;
        }
    }
}
