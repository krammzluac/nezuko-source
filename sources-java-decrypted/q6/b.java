package q6;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f7456b;

    public b(Set set, c cVar) {
        this.f7455a = a(set);
        this.f7456b = cVar;
    }

    public static String a(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            sb.append(aVar.f7453a);
            sb.append('/');
            sb.append(aVar.f7454b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }
}
