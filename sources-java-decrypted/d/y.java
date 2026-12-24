package d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.ia;
import w4.j5;
import w4.o5;
import w4.p4;

/* JADX INFO: loaded from: classes.dex */
public final class y extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3785a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3786b;

    public y(z zVar) {
        this.f3786b = zVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        p4 p4Var;
        String str;
        int i9 = this.f3785a;
        Object obj = this.f3786b;
        switch (i9) {
            case 0:
                ((z) obj).f();
                break;
            default:
                if (intent != null) {
                    String action = intent.getAction();
                    if (action != null) {
                        o5 o5Var = (o5) obj;
                        if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
                            ia.a();
                            if (o5Var.f10047g.A(null, w4.y.F0)) {
                                p4 p4Var2 = o5Var.f10049i;
                                o5.i(p4Var2);
                                p4Var2.f10090n.d("App receiver notified triggers are available");
                                j5 j5Var = o5Var.f10050j;
                                o5.i(j5Var);
                                j5Var.x(new androidx.activity.f(14, o5Var));
                                break;
                            }
                        } else {
                            p4Var = o5Var.f10049i;
                            o5.i(p4Var);
                            str = "App receiver called with unknown action";
                        }
                    } else {
                        p4Var = ((o5) obj).f10049i;
                        o5.i(p4Var);
                        str = "App receiver called with null action";
                    }
                } else {
                    p4Var = ((o5) obj).f10049i;
                    o5.i(p4Var);
                    str = "App receiver called with null intent";
                }
                p4Var.f10085i.d(str);
                break;
        }
    }

    public y(o5 o5Var) {
        this.f3786b = o5Var;
    }
}
