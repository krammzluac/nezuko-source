package androidx.compose.ui.draw;

import androidx.compose.ui.platform.p1;
import androidx.fragment.app.n0;
import e1.i;
import n0.g;
import n0.l;
import n0.o;
import s0.d0;
import s0.s;
import s0.u;
import s0.z;
import v4.d;
import x.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final o a(o oVar, float f9) {
        d.m(oVar, "<this>");
        return f9 == 1.0f ? oVar : androidx.compose.ui.graphics.a.h(oVar, f9, null, true, 126971);
    }

    public static final o b(o oVar, d0 d0Var) {
        d.m(oVar, "<this>");
        d.m(d0Var, "shape");
        return androidx.compose.ui.graphics.a.h(oVar, 0.0f, d0Var, true, 124927);
    }

    public static final o c(o oVar, h hVar) {
        d.m(oVar, "<this>");
        return oVar.c(new DrawBehindElement(hVar));
    }

    public static o d(o oVar, v0.a aVar, s sVar) {
        n0 n0Var = i.f4106a;
        g gVar = n0.a.f6623u;
        d.m(oVar, "<this>");
        d.m(aVar, "painter");
        return oVar.c(new PainterModifierNodeElement(aVar, true, gVar, n0Var, 1.0f, sVar));
    }

    public static o e(o oVar, float f9, d0 d0Var, int i9) {
        boolean z;
        if ((i9 & 2) != 0) {
            d0Var = z.f8414a;
        }
        d0 d0Var2 = d0Var;
        if ((i9 & 4) != 0) {
            z = Float.compare(f9, (float) 0) > 0;
        } else {
            z = false;
        }
        long j5 = (i9 & 8) != 0 ? u.f8409a : 0L;
        long j9 = (i9 & 16) != 0 ? u.f8409a : 0L;
        d.m(oVar, "$this$shadow");
        d.m(d0Var2, "shape");
        if (Float.compare(f9, 0) <= 0 && !z) {
            return oVar;
        }
        o oVarG = androidx.compose.ui.graphics.a.g(l.f6638s, new p0.i(f9, d0Var2, z, j5, j9));
        d.m(oVarG, "wrapped");
        p1 p1Var = new p1();
        return oVar.c(p1Var).c(oVarG).c(p1Var.f1062t);
    }
}
