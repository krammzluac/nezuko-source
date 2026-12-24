package k3;

import android.os.Bundle;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@m0("navigation")
public class z extends n0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o0 f6071c;

    public z(o0 o0Var) {
        v4.d.m(o0Var, "navigatorProvider");
        this.f6071c = o0Var;
    }

    @Override // k3.n0
    public final w a() {
        return new y(this);
    }

    @Override // k3.n0
    public final void d(List list, c0 c0Var) {
        String strValueOf;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            y yVar = (y) kVar.f5985t;
            int i9 = yVar.D;
            String str = yVar.F;
            if (i9 == 0 && str == null) {
                StringBuilder sb = new StringBuilder("no start destination defined via app:startDestination for ");
                int i10 = yVar.z;
                if (i10 != 0) {
                    strValueOf = yVar.f6063u;
                    if (strValueOf == null) {
                        strValueOf = String.valueOf(i10);
                    }
                } else {
                    strValueOf = "the root navigation";
                }
                sb.append(strValueOf);
                throw new IllegalStateException(sb.toString().toString());
            }
            w wVarP = str != null ? yVar.p(str, false) : yVar.o(i9, false);
            if (wVarP == null) {
                if (yVar.E == null) {
                    String strValueOf2 = yVar.F;
                    if (strValueOf2 == null) {
                        strValueOf2 = String.valueOf(yVar.D);
                    }
                    yVar.E = strValueOf2;
                }
                String str2 = yVar.E;
                v4.d.j(str2);
                throw new IllegalArgumentException(a2.a.o("navigation destination ", str2, " is not a direct child of this NavGraph"));
            }
            n0 n0VarB = this.f6071c.b(wVarP.f6061s);
            n nVarB = b();
            Bundle bundleD = wVarP.d(kVar.f5986u);
            a0 a0Var = nVarB.f6016h;
            n0VarB.d(v4.d.T(v1.s.i(a0Var.f5916a, wVarP, bundleD, a0Var.e(), a0Var.f5930o)), c0Var);
        }
    }
}
