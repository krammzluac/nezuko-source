package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.a0;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import androidx.lifecycle.p;
import androidx.lifecycle.t;
import androidx.lifecycle.v;
import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Random f582a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f583b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f584c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f585d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f586e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient HashMap f587f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f588g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f589h = new Bundle();

    public final boolean a(int i9, int i10, Intent intent) {
        c cVar;
        String str = (String) this.f583b.get(Integer.valueOf(i9));
        if (str == null) {
            return false;
        }
        f fVar = (f) this.f587f.get(str);
        if (fVar == null || (cVar = fVar.f578a) == null || !this.f586e.contains(str)) {
            this.f588g.remove(str);
            this.f589h.putParcelable(str, new b(intent, i10));
            return true;
        }
        ((a0) cVar).b(fVar.f579b.c(intent, i10));
        this.f586e.remove(str);
        return true;
    }

    public abstract void b(int i9, b.a aVar, Object obj);

    public final e c(final String str, v vVar, final b.a aVar, final c cVar) {
        p lifecycle = vVar.getLifecycle();
        x xVar = (x) lifecycle;
        if (xVar.f1608c.compareTo(o.f1576v) >= 0) {
            throw new IllegalStateException("LifecycleOwner " + vVar + " is attempting to register while current state is " + xVar.f1608c + ". LifecycleOwners must call register before they are STARTED.");
        }
        e(str);
        HashMap map = this.f585d;
        g gVar = (g) map.get(str);
        if (gVar == null) {
            gVar = new g(lifecycle);
        }
        t tVar = new t() { // from class: androidx.activity.result.ActivityResultRegistry$1
            @Override // androidx.lifecycle.t
            public final void f(v vVar2, n nVar) {
                boolean zEquals = n.ON_START.equals(nVar);
                String str2 = str;
                h hVar = this.f570v;
                if (!zEquals) {
                    if (n.ON_STOP.equals(nVar)) {
                        hVar.f587f.remove(str2);
                        return;
                    } else {
                        if (n.ON_DESTROY.equals(nVar)) {
                            hVar.f(str2);
                            return;
                        }
                        return;
                    }
                }
                HashMap map2 = hVar.f587f;
                b.a aVar2 = aVar;
                c cVar2 = cVar;
                map2.put(str2, new f(aVar2, cVar2));
                HashMap map3 = hVar.f588g;
                if (map3.containsKey(str2)) {
                    Object obj = map3.get(str2);
                    map3.remove(str2);
                    ((a0) cVar2).b(obj);
                }
                Bundle bundle = hVar.f589h;
                b bVar = (b) bundle.getParcelable(str2);
                if (bVar != null) {
                    bundle.remove(str2);
                    ((a0) cVar2).b(aVar2.c(bVar.f573t, bVar.f572s));
                }
            }
        };
        gVar.f580a.a(tVar);
        gVar.f581b.add(tVar);
        map.put(str, gVar);
        return new e(this, str, aVar, 0);
    }

    public final e d(String str, b.a aVar, a0 a0Var) {
        e(str);
        this.f587f.put(str, new f(aVar, a0Var));
        HashMap map = this.f588g;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            map.remove(str);
            a0Var.b(obj);
        }
        Bundle bundle = this.f589h;
        b bVar = (b) bundle.getParcelable(str);
        if (bVar != null) {
            bundle.remove(str);
            a0Var.b(aVar.c(bVar.f573t, bVar.f572s));
        }
        return new e(this, str, aVar, 1);
    }

    public final void e(String str) {
        HashMap map = this.f584c;
        if (((Integer) map.get(str)) != null) {
            return;
        }
        int iNextInt = this.f582a.nextInt(2147418112);
        while (true) {
            int i9 = iNextInt + 65536;
            HashMap map2 = this.f583b;
            if (!map2.containsKey(Integer.valueOf(i9))) {
                map2.put(Integer.valueOf(i9), str);
                map.put(str, Integer.valueOf(i9));
                return;
            }
            iNextInt = this.f582a.nextInt(2147418112);
        }
    }

    public final void f(String str) {
        Integer num;
        if (!this.f586e.contains(str) && (num = (Integer) this.f584c.remove(str)) != null) {
            this.f583b.remove(num);
        }
        this.f587f.remove(str);
        HashMap map = this.f588g;
        if (map.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + map.get(str));
            map.remove(str);
        }
        Bundle bundle = this.f589h;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + bundle.getParcelable(str));
            bundle.remove(str);
        }
        HashMap map2 = this.f585d;
        g gVar = (g) map2.get(str);
        if (gVar != null) {
            ArrayList arrayList = gVar.f581b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                gVar.f580a.b((t) it.next());
            }
            arrayList.clear();
            map2.remove(str);
        }
    }
}
