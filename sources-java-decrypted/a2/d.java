package a2;

import b2.o;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f163f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y1.g f166i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet f158a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f164g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f165h = Integer.MIN_VALUE;

    public d(e eVar, int i9) {
        this.f161d = eVar;
        this.f162e = i9;
    }

    public final void a(d dVar, int i9) {
        b(dVar, i9, Integer.MIN_VALUE, false);
    }

    public final boolean b(d dVar, int i9, int i10, boolean z) {
        if (dVar == null) {
            j();
            return true;
        }
        if (!z && !i(dVar)) {
            return false;
        }
        this.f163f = dVar;
        if (dVar.f158a == null) {
            dVar.f158a = new HashSet();
        }
        HashSet hashSet = this.f163f.f158a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f164g = i9;
        this.f165h = i10;
        return true;
    }

    public final void c(int i9, o oVar, ArrayList arrayList) {
        HashSet hashSet = this.f158a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                a6.b.p(((d) it.next()).f161d, i9, arrayList, oVar);
            }
        }
    }

    public final int d() {
        if (this.f160c) {
            return this.f159b;
        }
        return 0;
    }

    public final int e() {
        d dVar;
        if (this.f161d.f178f0 == 8) {
            return 0;
        }
        int i9 = this.f165h;
        return (i9 == Integer.MIN_VALUE || (dVar = this.f163f) == null || dVar.f161d.f178f0 != 8) ? this.f164g : i9;
    }

    public final d f() {
        int i9 = this.f162e;
        int iE = q.i.e(i9);
        e eVar = this.f161d;
        switch (iE) {
            case 0:
            case 5:
            case 6:
            case 7:
            case NezukoMenu.$stable /* 8 */:
                return null;
            case 1:
                return eVar.J;
            case 2:
                return eVar.K;
            case 3:
                return eVar.H;
            case 4:
                return eVar.I;
            default:
                throw new AssertionError(a.y(i9));
        }
    }

    public final boolean g() {
        HashSet hashSet = this.f158a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((d) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f163f != null;
    }

    public final boolean i(d dVar) {
        if (dVar == null) {
            return false;
        }
        int i9 = this.f162e;
        e eVar = dVar.f161d;
        int i10 = dVar.f162e;
        if (i10 == i9) {
            return i9 != 6 || (eVar.D && this.f161d.D);
        }
        switch (q.i.e(i9)) {
            case 0:
            case 7:
            case NezukoMenu.$stable /* 8 */:
                return false;
            case 1:
            case 3:
                boolean z = i10 == 2 || i10 == 4;
                if (eVar instanceof i) {
                    return z || i10 == 8;
                }
                return z;
            case 2:
            case 4:
                boolean z8 = i10 == 3 || i10 == 5;
                if (eVar instanceof i) {
                    return z8 || i10 == 9;
                }
                return z8;
            case 5:
                return (i10 == 2 || i10 == 4) ? false : true;
            case 6:
                return (i10 == 6 || i10 == 8 || i10 == 9) ? false : true;
            default:
                throw new AssertionError(a.y(i9));
        }
    }

    public final void j() {
        HashSet hashSet;
        d dVar = this.f163f;
        if (dVar != null && (hashSet = dVar.f158a) != null) {
            hashSet.remove(this);
            if (this.f163f.f158a.size() == 0) {
                this.f163f.f158a = null;
            }
        }
        this.f158a = null;
        this.f163f = null;
        this.f164g = 0;
        this.f165h = Integer.MIN_VALUE;
        this.f160c = false;
        this.f159b = 0;
    }

    public final void k() {
        y1.g gVar = this.f166i;
        if (gVar == null) {
            this.f166i = new y1.g(1);
        } else {
            gVar.c();
        }
    }

    public final void l(int i9) {
        this.f159b = i9;
        this.f160c = true;
    }

    public final String toString() {
        return this.f161d.f180g0 + ":" + a.y(this.f162e);
    }
}
