package b1;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0.h f2197a;

    public h() {
        d0.h hVar = new d0.h();
        hVar.f3807s = new g[16];
        hVar.f3809u = 0;
        this.f2197a = hVar;
    }

    public boolean a(Map map, e1.l lVar, d dVar, boolean z) {
        v4.d.m(map, "changes");
        v4.d.m(lVar, "parentCoordinates");
        d0.h hVar = this.f2197a;
        int i9 = hVar.f3809u;
        if (i9 <= 0) {
            return false;
        }
        Object[] objArr = hVar.f3807s;
        int i10 = 0;
        boolean z8 = false;
        do {
            z8 = ((g) objArr[i10]).a(map, lVar, dVar, z) || z8;
            i10++;
        } while (i10 < i9);
        return z8;
    }

    public void b(d dVar) {
        d0.h hVar = this.f2197a;
        int i9 = hVar.f3809u;
        while (true) {
            i9--;
            if (-1 >= i9) {
                return;
            }
            if (((g) hVar.f3807s[i9]).f2186c.j()) {
                hVar.m(i9);
            }
        }
    }

    public void c() {
        d0.h hVar = this.f2197a;
        int i9 = hVar.f3809u;
        if (i9 > 0) {
            Object[] objArr = hVar.f3807s;
            int i10 = 0;
            do {
                ((g) objArr[i10]).c();
                i10++;
            } while (i10 < i9);
        }
    }

    public boolean d(d dVar) {
        d0.h hVar = this.f2197a;
        int i9 = hVar.f3809u;
        boolean z = false;
        if (i9 > 0) {
            Object[] objArr = hVar.f3807s;
            int i10 = 0;
            boolean z8 = false;
            do {
                z8 = ((g) objArr[i10]).d(dVar) || z8;
                i10++;
            } while (i10 < i9);
            z = z8;
        }
        b(dVar);
        return z;
    }

    public boolean e(Map map, e1.l lVar, d dVar, boolean z) {
        v4.d.m(map, "changes");
        v4.d.m(lVar, "parentCoordinates");
        d0.h hVar = this.f2197a;
        int i9 = hVar.f3809u;
        if (i9 <= 0) {
            return false;
        }
        Object[] objArr = hVar.f3807s;
        int i10 = 0;
        boolean z8 = false;
        do {
            z8 = ((g) objArr[i10]).e(map, lVar, dVar, z) || z8;
            i10++;
        } while (i10 < i9);
        return z8;
    }

    public final void f() {
        int i9 = 0;
        while (true) {
            d0.h hVar = this.f2197a;
            if (i9 >= hVar.f3809u) {
                return;
            }
            g gVar = (g) hVar.f3807s[i9];
            if (g1.h.m(gVar.f2185b)) {
                i9++;
                gVar.f();
            } else {
                hVar.m(i9);
                gVar.c();
            }
        }
    }
}
