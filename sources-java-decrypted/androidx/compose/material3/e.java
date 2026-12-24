package androidx.compose.material3;

import c0.t2;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import r.y1;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t2 f773a = new t2(d.f751t);

    public static final long a(long j5, c0.m mVar) {
        long j9;
        c0.d0 d0Var = (c0.d0) mVar;
        c cVar = (c) d0Var.k(f773a);
        v4.d.m(cVar, "$this$contentColorFor");
        if (s0.r.c(j5, cVar.a())) {
            j9 = ((s0.r) cVar.f726b.getValue()).f8404a;
        } else if (s0.r.c(j5, ((s0.r) cVar.f730f.getValue()).f8404a)) {
            j9 = ((s0.r) cVar.f731g.getValue()).f8404a;
        } else if (s0.r.c(j5, ((s0.r) cVar.f734j.getValue()).f8404a)) {
            j9 = ((s0.r) cVar.f735k.getValue()).f8404a;
        } else if (s0.r.c(j5, ((s0.r) cVar.f738n.getValue()).f8404a)) {
            j9 = ((s0.r) cVar.f739o.getValue()).f8404a;
        } else if (s0.r.c(j5, ((s0.r) cVar.f747w.getValue()).f8404a)) {
            j9 = ((s0.r) cVar.f748x.getValue()).f8404a;
        } else if (s0.r.c(j5, cVar.b())) {
            j9 = ((s0.r) cVar.f741q.getValue()).f8404a;
        } else if (s0.r.c(j5, ((s0.r) cVar.f742r.getValue()).f8404a)) {
            j9 = ((s0.r) cVar.f743s.getValue()).f8404a;
        } else if (s0.r.c(j5, ((s0.r) cVar.f727c.getValue()).f8404a)) {
            j9 = ((s0.r) cVar.f728d.getValue()).f8404a;
        } else if (s0.r.c(j5, ((s0.r) cVar.f732h.getValue()).f8404a)) {
            j9 = ((s0.r) cVar.f733i.getValue()).f8404a;
        } else if (s0.r.c(j5, ((s0.r) cVar.f736l.getValue()).f8404a)) {
            j9 = ((s0.r) cVar.f737m.getValue()).f8404a;
        } else if (s0.r.c(j5, ((s0.r) cVar.f749y.getValue()).f8404a)) {
            j9 = ((s0.r) cVar.z.getValue()).f8404a;
        } else {
            j9 = s0.r.c(j5, ((s0.r) cVar.f745u.getValue()).f8404a) ? ((s0.r) cVar.f746v.getValue()).f8404a : s0.r.f8402g;
        }
        return j9 != s0.r.f8402g ? j9 : ((s0.r) d0Var.k(f.f775a)).f8404a;
    }

    public static final long b(c cVar, float f9) {
        v4.d.m(cVar, "$this$surfaceColorAtElevation");
        if (w1.d.a(f9, 0)) {
            return cVar.b();
        }
        return androidx.compose.ui.graphics.a.f(s0.r.b(((s0.r) cVar.f744t.getValue()).f8404a, ((((float) Math.log(f9 + 1)) * 4.5f) + 2.0f) / 100.0f), cVar.b());
    }

    public static final long c(int i9, c0.m mVar) {
        y1.m(i9, "<this>");
        c cVar = (c) ((c0.d0) mVar).k(f773a);
        v4.d.m(cVar, "<this>");
        if (i9 == 0) {
            throw null;
        }
        switch (i9 - 1) {
            case 0:
                return ((s0.r) cVar.f738n.getValue()).f8404a;
            case 1:
                return ((s0.r) cVar.f747w.getValue()).f8404a;
            case 2:
                return ((s0.r) cVar.f749y.getValue()).f8404a;
            case 3:
                return ((s0.r) cVar.f746v.getValue()).f8404a;
            case 4:
                return ((s0.r) cVar.f729e.getValue()).f8404a;
            case 5:
                return ((s0.r) cVar.f745u.getValue()).f8404a;
            case 6:
                return ((s0.r) cVar.f739o.getValue()).f8404a;
            case 7:
                return ((s0.r) cVar.f748x.getValue()).f8404a;
            case NezukoMenu.$stable /* 8 */:
                return ((s0.r) cVar.z.getValue()).f8404a;
            case 9:
                return ((s0.r) cVar.f726b.getValue()).f8404a;
            case 10:
                return ((s0.r) cVar.f728d.getValue()).f8404a;
            case 11:
                return ((s0.r) cVar.f731g.getValue()).f8404a;
            case 12:
                return ((s0.r) cVar.f733i.getValue()).f8404a;
            case 13:
                return ((s0.r) cVar.f741q.getValue()).f8404a;
            case 14:
                return ((s0.r) cVar.f743s.getValue()).f8404a;
            case 15:
                return ((s0.r) cVar.f735k.getValue()).f8404a;
            case 16:
                return ((s0.r) cVar.f737m.getValue()).f8404a;
            case 17:
                return ((s0.r) cVar.A.getValue()).f8404a;
            case 18:
                return ((s0.r) cVar.B.getValue()).f8404a;
            case 19:
                return cVar.a();
            case 20:
                return ((s0.r) cVar.f727c.getValue()).f8404a;
            case 21:
                return ((s0.r) cVar.C.getValue()).f8404a;
            case 22:
                return ((s0.r) cVar.f730f.getValue()).f8404a;
            case 23:
                return ((s0.r) cVar.f732h.getValue()).f8404a;
            case 24:
                return cVar.b();
            case 25:
                return ((s0.r) cVar.f744t.getValue()).f8404a;
            case 26:
                return ((s0.r) cVar.f742r.getValue()).f8404a;
            case 27:
                return ((s0.r) cVar.f734j.getValue()).f8404a;
            case 28:
                return ((s0.r) cVar.f736l.getValue()).f8404a;
            default:
                throw new androidx.fragment.app.q();
        }
    }
}
