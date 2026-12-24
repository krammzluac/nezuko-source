package k3;

import androidx.lifecycle.t0;
import androidx.lifecycle.y0;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r extends t0 implements l0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.fragment.app.n0 f6037e = new androidx.fragment.app.n0(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f6038d = new LinkedHashMap();

    @Override // androidx.lifecycle.t0
    public final void b() {
        LinkedHashMap linkedHashMap = this.f6038d;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((y0) it.next()).a();
        }
        linkedHashMap.clear();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} ViewModelStores (");
        Iterator it = this.f6038d.keySet().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        String string = sb.toString();
        v4.d.l(string, "sb.toString()");
        return string;
    }
}
