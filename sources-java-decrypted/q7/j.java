package q7;

import j7.v;
import java.util.Iterator;
import r.j0;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends v {
    public static g x(Iterator it) {
        v4.d.m(it, "<this>");
        z6.n nVar = new z6.n(2, it);
        return nVar instanceof a ? nVar : new a(nVar);
    }

    public static g y(Object obj, i7.c cVar) {
        return obj == null ? d.f7465a : new m(new j0(25, obj), cVar);
    }
}
