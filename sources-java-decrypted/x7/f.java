package x7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import r.y1;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Collection f10647a;

    static {
        q7.g gVarX = q7.j.x(y1.j());
        ArrayList arrayList = new ArrayList();
        Iterator it = gVarX.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        f10647a = v4.d.Y(arrayList);
    }
}
