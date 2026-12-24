package w4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class w4 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y7 f10261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10263c;

    public w4(y7 y7Var) {
        this.f10261a = y7Var;
    }

    public final void a() {
        y7 y7Var = this.f10261a;
        y7Var.X();
        y7Var.f().o();
        y7Var.f().o();
        if (this.f10262b) {
            y7Var.e().f10090n.d("Unregistering connectivity change receiver");
            this.f10262b = false;
            this.f10263c = false;
            try {
                y7Var.f10392l.f10041a.unregisterReceiver(this);
            } catch (IllegalArgumentException e9) {
                y7Var.e().f10082f.c(e9, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        y7 y7Var = this.f10261a;
        y7Var.X();
        String action = intent.getAction();
        y7Var.e().f10090n.c(action, "NetworkBroadcastReceiver received action");
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            y7Var.e().f10085i.c(action, "NetworkBroadcastReceiver received unknown action");
            return;
        }
        s4 s4Var = y7Var.f10382b;
        y7.w(s4Var);
        boolean zW = s4Var.w();
        if (this.f10263c != zW) {
            this.f10263c = zW;
            y7Var.f().x(new v4(this, zW, 0));
        }
    }
}
