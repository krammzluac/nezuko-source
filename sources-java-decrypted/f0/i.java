package f0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import w4.c6;
import z6.k;

/* JADX INFO: loaded from: classes.dex */
public final class i extends c implements e0.b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final i f4319t = new i(new Object[0]);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object[] f4320s;

    public i(Object[] objArr) {
        this.f4320s = objArr;
    }

    @Override // java.util.List, e0.d
    public final e0.d add(int i9, Object obj) {
        Object[] objArr = this.f4320s;
        v4.d.o(i9, objArr.length);
        if (i9 == objArr.length) {
            return add(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            k.F(objArr, objArr2, 0, i9, 6);
            k.D(i9 + 1, i9, objArr.length, objArr, objArr2);
            objArr2[i9] = obj;
            return new i(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        v4.d.l(objArrCopyOf, "copyOf(this, size)");
        k.D(i9 + 1, i9, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i9] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new e(objArr.length + 1, 0, objArrCopyOf, objArr3);
    }

    @Override // f0.c, java.util.Collection, java.util.List, e0.d
    public final e0.d addAll(Collection collection) {
        v4.d.m(collection, "elements");
        Object[] objArr = this.f4320s;
        if (collection.size() + objArr.length > 32) {
            f fVarM = m();
            fVarM.addAll(collection);
            return fVarM.f();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new i(objArrCopyOf);
    }

    @Override // z6.a
    public final int b() {
        return this.f4320s.length;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        v4.d.i(i9, b());
        return this.f4320s[i9];
    }

    @Override // z6.d, java.util.List
    public final int indexOf(Object obj) {
        return k.J(this.f4320s, obj);
    }

    @Override // e0.d
    public final e0.d k(b bVar) {
        Object[] objArr = this.f4320s;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i9 = 0; i9 < length2; i9++) {
            Object obj = objArr[i9];
            if (((Boolean) bVar.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    v4.d.l(objArrCopyOf, "copyOf(this, size)");
                    z = true;
                    length = i9;
                }
            } else if (z) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        if (length == 0) {
            return f4319t;
        }
        v4.d.m(objArrCopyOf, "<this>");
        c6.f(length, objArrCopyOf.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArrCopyOf, 0, length);
        v4.d.l(objArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
        return new i(objArrCopyOfRange);
    }

    @Override // e0.d
    public final e0.d l(int i9) {
        Object[] objArr = this.f4320s;
        v4.d.i(i9, objArr.length);
        if (objArr.length == 1) {
            return f4319t;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
        k.D(i9, i9 + 1, objArr.length, objArr, objArrCopyOf);
        return new i(objArrCopyOf);
    }

    @Override // z6.d, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f4320s;
        v4.d.m(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i9 = length - 1;
                if (objArr[length] == null) {
                    return length;
                }
                if (i9 < 0) {
                    return -1;
                }
                length = i9;
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 < 0) {
                return -1;
            }
            while (true) {
                int i10 = length2 - 1;
                if (v4.d.c(obj, objArr[length2])) {
                    return length2;
                }
                if (i10 < 0) {
                    return -1;
                }
                length2 = i10;
            }
        }
    }

    @Override // z6.d, java.util.List
    public final ListIterator listIterator(int i9) {
        v4.d.o(i9, b());
        return new d(i9, b(), this.f4320s);
    }

    @Override // e0.d
    public final f m() {
        return new f(this, null, this.f4320s, 0);
    }

    @Override // z6.d, java.util.List, e0.d
    public final e0.d set(int i9, Object obj) {
        v4.d.i(i9, b());
        Object[] objArr = this.f4320s;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        v4.d.l(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i9] = obj;
        return new i(objArrCopyOf);
    }

    @Override // java.util.Collection, java.util.List, e0.d
    public final e0.d add(Object obj) {
        Object[] objArr = this.f4320s;
        if (objArr.length < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
            v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[objArr.length] = obj;
            return new i(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new e(objArr.length + 1, 0, objArr, objArr2);
    }
}
