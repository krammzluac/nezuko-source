package y3;

import android.view.ViewGroup;
import com.nezukosamp.game.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f10808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f10809c;

    static {
        a aVar = new a();
        aVar.Q = false;
        aVar.I(new h(2));
        aVar.I(new f());
        aVar.I(new h(1));
        f10807a = aVar;
        f10808b = new ThreadLocal();
        f10809c = new ArrayList();
    }

    public static void a(ViewGroup viewGroup, r rVar) {
        ArrayList arrayList = f10809c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap weakHashMap = y0.f7923a;
        if (r2.k0.c(viewGroup)) {
            arrayList.add(viewGroup);
            if (rVar == null) {
                rVar = f10807a;
            }
            r rVarClone = rVar.clone();
            ArrayList arrayList2 = (ArrayList) b().getOrDefault(viewGroup, null);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((r) it.next()).v(viewGroup);
                }
            }
            if (rVarClone != null) {
                rVarClone.i(viewGroup, true);
            }
            a2.a.v(viewGroup.getTag(R.id.transition_current_scene));
            viewGroup.setTag(R.id.transition_current_scene, null);
            if (rVarClone != null) {
                t tVar = new t();
                tVar.f10805s = rVarClone;
                tVar.f10806t = viewGroup;
                viewGroup.addOnAttachStateChangeListener(tVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(tVar);
            }
        }
    }

    public static o.b b() {
        o.b bVar;
        ThreadLocal threadLocal = f10808b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (bVar = (o.b) weakReference.get()) != null) {
            return bVar;
        }
        o.b bVar2 = new o.b();
        threadLocal.set(new WeakReference(bVar2));
        return bVar2;
    }
}
