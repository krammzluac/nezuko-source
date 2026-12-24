package x7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r.y1;
import s7.i1;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i1 f10673a;

    static {
        String property;
        Object next;
        int i9 = x.f10679a;
        i1 i1VarC = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        q7.g gVarX = q7.j.x(y1.o());
        ArrayList arrayList = new ArrayList();
        Iterator it = gVarX.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        List listY = v4.d.Y(arrayList);
        Iterator it2 = listY.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                int iA = ((p) next).a();
                do {
                    Object next2 = it2.next();
                    int iA2 = ((p) next2).a();
                    if (iA < iA2) {
                        next = next2;
                        iA = iA2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        p pVar = (p) next;
        if (pVar != null) {
            try {
                i1VarC = pVar.c(listY);
            } catch (Throwable unused2) {
                pVar.b();
            }
            if (i1VarC != null) {
                f10673a = i1VarC;
                return;
            }
        }
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }
}
