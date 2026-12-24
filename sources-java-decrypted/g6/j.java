package g6;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import f6.p;
import j.d4;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import v5.y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements f6.f, t0.i, y, q6.e, f6.g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4688s;

    public /* synthetic */ j(int i9) {
        this.f4688s = i9;
    }

    @Override // f6.g
    public List a(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // f6.f
    public Object b(d4 d4Var) {
        switch (this.f4688s) {
            case 0:
                return (ScheduledExecutorService) ExecutorsRegistrar.f3507a.get();
            case 1:
                return (ScheduledExecutorService) ExecutorsRegistrar.f3509c.get();
            case 2:
                return (ScheduledExecutorService) ExecutorsRegistrar.f3508b.get();
            case 3:
                p pVar = ExecutorsRegistrar.f3507a;
                return k.f4689s;
            case 4:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(d4Var);
            default:
                Set setG = d4Var.g(q6.a.class);
                q6.c cVar = q6.c.f7457b;
                if (cVar == null) {
                    synchronized (q6.c.class) {
                        try {
                            cVar = q6.c.f7457b;
                            if (cVar == null) {
                                cVar = new q6.c(0);
                                q6.c.f7457b = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return new q6.b(setG, cVar);
        }
    }

    @Override // t0.i
    public double c(double d9) {
        switch (this.f4688s) {
            case 0:
                double d10 = d9 < 0.0d ? -d9 : d9;
                return Math.copySign(d10 >= 0.0031308049535603718d ? (Math.pow(d10, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d10 / 0.07739938080495357d, d9);
            case 1:
                double d11 = d9 < 0.0d ? -d9 : d9;
                return Math.copySign(d11 >= 0.04045d ? Math.pow((0.9478672985781991d * d11) + 0.05213270142180095d, 2.4d) : 0.07739938080495357d * d11, d9);
            default:
                return d9;
        }
    }
}
