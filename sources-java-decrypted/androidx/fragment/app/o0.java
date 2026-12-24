package androidx.fragment.app;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends androidx.lifecycle.t0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n0 f1420j = new n0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1424g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f1421d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f1422e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f1423f = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1425h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1426i = false;

    public o0(boolean z) {
        this.f1424g = z;
    }

    @Override // androidx.lifecycle.t0
    public final void b() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f1425h = true;
    }

    public final void d(r rVar) {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + rVar);
        }
        e(rVar.f1463w);
    }

    public final void e(String str) {
        HashMap map = this.f1422e;
        o0 o0Var = (o0) map.get(str);
        if (o0Var != null) {
            o0Var.b();
            map.remove(str);
        }
        HashMap map2 = this.f1423f;
        androidx.lifecycle.y0 y0Var = (androidx.lifecycle.y0) map2.get(str);
        if (y0Var != null) {
            y0Var.a();
            map2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o0.class != obj.getClass()) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f1421d.equals(o0Var.f1421d) && this.f1422e.equals(o0Var.f1422e) && this.f1423f.equals(o0Var.f1423f);
    }

    public final void f(r rVar) {
        if (this.f1426i) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f1421d.remove(rVar.f1463w) == null || !Log.isLoggable("FragmentManager", 2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + rVar);
        }
    }

    public final int hashCode() {
        return this.f1423f.hashCode() + ((this.f1422e.hashCode() + (this.f1421d.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f1421d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f1422e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f1423f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
