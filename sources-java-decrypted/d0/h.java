package d0;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import z6.k;

/* JADX INFO: loaded from: classes.dex */
public final class h implements RandomAccess {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object[] f3807s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public e f3808t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3809u;

    public final void a(int i9, Object obj) {
        i(this.f3809u + 1);
        Object[] objArr = this.f3807s;
        int i10 = this.f3809u;
        if (i9 != i10) {
            k.D(i9 + 1, i9, i10, objArr, objArr);
        }
        objArr[i9] = obj;
        this.f3809u++;
    }

    public final void b(Object obj) {
        i(this.f3809u + 1);
        Object[] objArr = this.f3807s;
        int i9 = this.f3809u;
        objArr[i9] = obj;
        this.f3809u = i9 + 1;
    }

    public final void d(int i9, h hVar) {
        v4.d.m(hVar, "elements");
        if (hVar.j()) {
            return;
        }
        i(this.f3809u + hVar.f3809u);
        Object[] objArr = this.f3807s;
        int i10 = this.f3809u;
        if (i9 != i10) {
            k.D(hVar.f3809u + i9, i9, i10, objArr, objArr);
        }
        k.D(i9, 0, hVar.f3809u, hVar.f3807s, objArr);
        this.f3809u += hVar.f3809u;
    }

    public final boolean e(int i9, Collection collection) {
        v4.d.m(collection, "elements");
        int i10 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        i(collection.size() + this.f3809u);
        Object[] objArr = this.f3807s;
        if (i9 != this.f3809u) {
            k.D(collection.size() + i9, i9, this.f3809u, objArr, objArr);
        }
        for (Object obj : collection) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                v4.d.p0();
                throw null;
            }
            objArr[i10 + i9] = obj;
            i10 = i11;
        }
        this.f3809u = collection.size() + this.f3809u;
        return true;
    }

    public final List f() {
        e eVar = this.f3808t;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(this);
        this.f3808t = eVar2;
        return eVar2;
    }

    public final void g() {
        Object[] objArr = this.f3807s;
        int i9 = this.f3809u;
        while (true) {
            i9--;
            if (-1 >= i9) {
                this.f3809u = 0;
                return;
            }
            objArr[i9] = null;
        }
    }

    public final boolean h(Object obj) {
        int i9 = this.f3809u - 1;
        if (i9 >= 0) {
            for (int i10 = 0; !v4.d.c(this.f3807s[i10], obj); i10++) {
                if (i10 != i9) {
                }
            }
            return true;
        }
        return false;
    }

    public final void i(int i9) {
        Object[] objArr = this.f3807s;
        if (objArr.length < i9) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i9, objArr.length * 2));
            v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
            this.f3807s = objArrCopyOf;
        }
    }

    public final boolean j() {
        return this.f3809u == 0;
    }

    public final boolean k() {
        return this.f3809u != 0;
    }

    public final boolean l(Object obj) {
        int i9;
        int i10 = this.f3809u;
        if (i10 <= 0) {
            i9 = -1;
            break;
        }
        Object[] objArr = this.f3807s;
        i9 = 0;
        while (!v4.d.c(obj, objArr[i9])) {
            i9++;
            if (i9 >= i10) {
                i9 = -1;
                break;
            }
        }
        if (i9 < 0) {
            return false;
        }
        m(i9);
        return true;
    }

    public final Object m(int i9) {
        Object[] objArr = this.f3807s;
        Object obj = objArr[i9];
        int i10 = this.f3809u;
        if (i9 != i10 - 1) {
            k.D(i9, i9 + 1, i10, objArr, objArr);
        }
        int i11 = this.f3809u - 1;
        this.f3809u = i11;
        objArr[i11] = null;
        return obj;
    }

    public final void n(int i9, int i10) {
        if (i10 > i9) {
            int i11 = this.f3809u;
            if (i10 < i11) {
                Object[] objArr = this.f3807s;
                k.D(i9, i10, i11, objArr, objArr);
            }
            int i12 = this.f3809u;
            int i13 = i12 - (i10 - i9);
            int i14 = i12 - 1;
            if (i13 <= i14) {
                int i15 = i13;
                while (true) {
                    this.f3807s[i15] = null;
                    if (i15 == i14) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f3809u = i13;
        }
    }
}
