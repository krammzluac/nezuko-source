package w0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w extends c0.a {
    public static b k(v vVar) {
        if (vVar instanceof b) {
            return (b) vVar;
        }
        throw new IllegalStateException("Cannot only insert VNode into Group".toString());
    }

    @Override // c0.e
    public final void b(int i9, Object obj) {
        v4.d.m((v) obj, "instance");
    }

    @Override // c0.e
    public final void f(int i9, Object obj) {
        v vVar = (v) obj;
        v4.d.m(vVar, "instance");
        b bVarK = k((v) this.f2380c);
        bVarK.getClass();
        ArrayList arrayList = bVarK.f9418c;
        if (i9 < arrayList.size()) {
            arrayList.set(i9, vVar);
        } else {
            arrayList.add(vVar);
        }
        vVar.d(bVarK.f9423h);
        bVarK.c();
    }

    @Override // c0.e
    public final void h(int i9, int i10, int i11) {
        b bVarK = k((v) this.f2380c);
        ArrayList arrayList = bVarK.f9418c;
        int i12 = 0;
        if (i9 > i10) {
            while (i12 < i11) {
                v vVar = (v) arrayList.get(i9);
                arrayList.remove(i9);
                arrayList.add(i10, vVar);
                i10++;
                i12++;
            }
        } else {
            while (i12 < i11) {
                v vVar2 = (v) arrayList.get(i9);
                arrayList.remove(i9);
                arrayList.add(i10 - 1, vVar2);
                i12++;
            }
        }
        bVarK.c();
    }

    @Override // c0.e
    public final void i(int i9, int i10) {
        k((v) this.f2380c).e(i9, i10);
    }

    @Override // c0.a
    public final void j() {
        b bVarK = k((v) this.f2378a);
        bVarK.e(0, bVarK.f9418c.size());
    }
}
