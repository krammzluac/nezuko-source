package i;

import android.content.Context;
import android.view.MenuItem;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5036c;

    public d(int i9) {
        this.f5035b = new float[i9 * 2];
        this.f5036c = new int[i9];
    }

    public static boolean m(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static boolean r(Map map, Collection collection) {
        int size = map.size();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public abstract void c();

    public abstract void d();

    public abstract Object e(int i9, int i10);

    public abstract o.b f();

    public abstract int g();

    public abstract int h(Object obj);

    public abstract int i(Object obj);

    public abstract void j(Object obj, Object obj2);

    public abstract void k(int i9);

    public abstract Object l(int i9, Object obj);

    public final MenuItem n(MenuItem menuItem) {
        if (!(menuItem instanceof m2.b)) {
            return menuItem;
        }
        m2.b bVar = (m2.b) menuItem;
        if (((o.k) this.f5035b) == null) {
            this.f5035b = new o.k();
        }
        MenuItem menuItem2 = (MenuItem) ((o.k) this.f5035b).getOrDefault(bVar, null);
        if (menuItem2 != null) {
            return menuItem2;
        }
        w wVar = new w((Context) this.f5034a, bVar);
        ((o.k) this.f5035b).put(bVar, wVar);
        return wVar;
    }

    public abstract void o();

    public abstract void p(n5.c cVar);

    public abstract void q();

    public abstract void s();

    public final Object[] t(int i9, Object[] objArr) {
        int iG = g();
        if (objArr.length < iG) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), iG);
        }
        for (int i10 = 0; i10 < iG; i10++) {
            objArr[i10] = e(i10, i9);
        }
        if (objArr.length > iG) {
            objArr[iG] = null;
        }
        return objArr;
    }

    public abstract void u();

    public d(Context context) {
        this.f5034a = context;
    }
}
