package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements androidx.activity.result.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f1301b;

    public /* synthetic */ a0(k0 k0Var, int i9) {
        this.f1300a = i9;
        this.f1301b = k0Var;
    }

    public final void a(androidx.activity.result.b bVar) {
        int i9 = this.f1300a;
        k0 k0Var = this.f1301b;
        switch (i9) {
            case 2:
                g0 g0Var = (g0) k0Var.C.pollFirst();
                if (g0Var != null) {
                    String str = g0Var.f1357s;
                    r rVarH = k0Var.f1373c.h(str);
                    if (rVarH != null) {
                        rVarH.m(g0Var.f1358t, bVar.f572s, bVar.f573t);
                    } else {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
                    }
                } else {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                }
                break;
            default:
                g0 g0Var2 = (g0) k0Var.C.pollFirst();
                if (g0Var2 != null) {
                    String str2 = g0Var2.f1357s;
                    r rVarH2 = k0Var.f1373c.h(str2);
                    if (rVarH2 != null) {
                        rVarH2.m(g0Var2.f1358t, bVar.f572s, bVar.f573t);
                    } else {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str2);
                    }
                } else {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                }
                break;
        }
    }

    public final void b(Object obj) {
        switch (this.f1300a) {
            case 0:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    iArr[i9] = ((Boolean) arrayList.get(i9)).booleanValue() ? 0 : -1;
                }
                k0 k0Var = this.f1301b;
                g0 g0Var = (g0) k0Var.C.pollFirst();
                if (g0Var == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    String str = g0Var.f1357s;
                    if (k0Var.f1373c.h(str) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                    }
                }
                break;
            case 1:
            default:
                a((androidx.activity.result.b) obj);
                break;
            case 2:
                a((androidx.activity.result.b) obj);
                break;
        }
    }
}
