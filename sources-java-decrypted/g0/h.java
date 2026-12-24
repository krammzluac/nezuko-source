package g0;

import java.util.Iterator;
import java.util.Map;
import w0.a1;
import w0.c1;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Iterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4450s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Iterator f4451t;

    public h(e eVar) {
        v4.d.m(eVar, "builder");
        o[] oVarArr = new o[8];
        for (int i9 = 0; i9 < 8; i9++) {
            oVarArr[i9] = new q(this);
        }
        this.f4451t = new f(eVar, oVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i9 = this.f4450s;
        Iterator it = this.f4451t;
        switch (i9) {
            case 0:
                return ((f) it).f4437u;
            default:
                return it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i9 = this.f4450s;
        Iterator it = this.f4451t;
        switch (i9) {
            case 0:
                return (Map.Entry) ((f) it).next();
            default:
                return (c1) it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4450s) {
            case 0:
                ((f) this.f4451t).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public h(a1 a1Var) {
        this.f4451t = a1Var.B.iterator();
    }
}
