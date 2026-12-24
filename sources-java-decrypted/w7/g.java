package w7;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements q {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c7.j f10461s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f10462t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final u7.a f10463u;

    public g(c7.j jVar, int i9, u7.a aVar) {
        this.f10461s = jVar;
        this.f10462t = i9;
        this.f10463u = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // w7.q
    public final v7.e d(c7.j jVar, int i9, u7.a aVar) {
        c7.j jVar2 = this.f10461s;
        c7.j jVarH = jVar.H(jVar2);
        u7.a aVar2 = u7.a.f9016s;
        u7.a aVar3 = this.f10463u;
        int i10 = this.f10462t;
        if (aVar == aVar2) {
            if (i10 != -3) {
                if (i9 == -3) {
                    i9 = i10;
                } else if (i10 != -2) {
                    if (i9 == -2) {
                        i9 = i10;
                    } else {
                        i9 += i10;
                        if (i9 < 0) {
                            i9 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            aVar = aVar3;
        }
        return (v4.d.c(jVarH, jVar2) && i9 == i10 && aVar == aVar3) ? this : e(jVarH, i9, aVar);
    }

    public abstract g e(c7.j jVar, int i9, u7.a aVar);

    public v7.e f() {
        return null;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        c7.k kVar = c7.k.f2744s;
        c7.j jVar = this.f10461s;
        if (jVar != kVar) {
            arrayList.add("context=" + jVar);
        }
        int i9 = this.f10462t;
        if (i9 != -3) {
            arrayList.add("capacity=" + i9);
        }
        u7.a aVar = u7.a.f9016s;
        u7.a aVar2 = this.f10463u;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        return getClass().getSimpleName() + '[' + z6.o.I0(arrayList, ", ", null, null, null, 62) + ']';
    }
}
