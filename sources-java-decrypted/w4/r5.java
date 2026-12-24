package w4;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.x8;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r5 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10132s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ u7 f10133t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ q5 f10134u;

    public /* synthetic */ r5(q5 q5Var, u7 u7Var, int i9) {
        this.f10132s = i9;
        this.f10133t = u7Var;
        this.f10134u = q5Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i9 = this.f10132s;
        u7 u7Var = this.f10133t;
        q5 q5Var = this.f10134u;
        switch (i9) {
            case 0:
                q5Var.f10110a.W();
                q5Var.f10110a.M(u7Var);
                break;
            case 1:
                q5Var.f10110a.W();
                y7 y7Var = q5Var.f10110a;
                y7Var.f().o();
                y7Var.X();
                q4.a.r(u7Var.f10216s);
                y7Var.k(u7Var);
                break;
            case 2:
                q5Var.f10110a.W();
                q5Var.f10110a.O(u7Var);
                break;
            default:
                q5Var.f10110a.W();
                y7 y7Var2 = q5Var.f10110a;
                y7Var2.f().o();
                y7Var2.X();
                q4.a.r(u7Var.f10216s);
                x8.a();
                f fVarQ = y7Var2.Q();
                h4 h4Var = y.M0;
                a6 a6VarF = a6.f(fVarQ.A(null, h4Var) ? u7Var.S : 100, u7Var.N);
                String str = u7Var.f10216s;
                a6 a6VarF2 = y7Var2.F(str);
                y7Var2.e().f10090n.b(str, a6VarF, "Setting consent, package, consent");
                y7Var2.r(str, a6VarF);
                if (a6VarF.l(a6VarF2, (z5[]) a6VarF.f9686a.keySet().toArray(new z5[0]))) {
                    y7Var2.O(u7Var);
                }
                x8.a();
                if (y7Var2.Q().A(null, h4Var)) {
                    q qVarC = q.c(u7Var.T);
                    if (!q.f10100f.equals(qVarC)) {
                        y7Var2.e().f10090n.b(str, qVarC, "Setting DMA consent. package, consent");
                        String str2 = u7Var.f10216s;
                        y7Var2.f().o();
                        y7Var2.X();
                        x8.a();
                        boolean zA = y7Var2.Q().A(null, y.Q0);
                        HashMap map = y7Var2.C;
                        if (!zA) {
                            map.put(str2, qVarC);
                            l lVar = y7Var2.f10383c;
                            y7.w(lVar);
                            lVar.M(str2, qVarC);
                            break;
                        } else {
                            y5 y5VarD = q.b(100, y7Var2.d(str2)).d();
                            map.put(str2, qVarC);
                            l lVar2 = y7Var2.f10383c;
                            y7.w(lVar2);
                            lVar2.M(str2, qVarC);
                            y5 y5VarD2 = q.b(100, y7Var2.d(str2)).d();
                            y7Var2.f().o();
                            y7Var2.X();
                            if (y5VarD == y5.f10371u && y5VarD2 == y5.f10372v) {
                                y7Var2.e().f10090n.c(str2, "Generated _dcu event for");
                                Bundle bundle = new Bundle();
                                l lVar3 = y7Var2.f10383c;
                                y7.w(lVar3);
                                if (lVar3.G(y7Var2.Z(), str2, 1L, false, false, false, false, false, false).f9995f < y7Var2.Q().t(str2, y.X)) {
                                    bundle.putLong("_r", 1L);
                                    l lVar4 = y7Var2.f10383c;
                                    y7.w(lVar4);
                                    y7Var2.e().f10090n.b(str2, Long.valueOf(lVar4.G(y7Var2.Z(), str2, 1L, false, false, false, false, false, true).f9995f), "_dcu realtime event count");
                                }
                                y7Var2.G.a(str2, "_dcu", bundle);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
