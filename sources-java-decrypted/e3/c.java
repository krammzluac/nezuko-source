package e3;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.fragment.app.r;
import java.util.Set;
import q1.j;
import z6.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f4176a = b.f4173c;

    public static b a(r rVar) {
        while (rVar != null) {
            if (rVar.L != null && rVar.C) {
                rVar.g();
            }
            rVar = rVar.N;
        }
        return f4176a;
    }

    public static void b(b bVar, e eVar) {
        r rVar = eVar.f4177s;
        String name = rVar.getClass().getName();
        a aVar = a.f4167s;
        Set set = bVar.f4174a;
        if (set.contains(aVar)) {
            Log.d("FragmentStrictMode", "Policy violation in ".concat(name), eVar);
        }
        if (set.contains(a.f4168t)) {
            j jVar = new j(name, 3, eVar);
            if (rVar.L != null && rVar.C) {
                Handler handler = rVar.g().f1390t.B;
                v4.d.l(handler, "fragment.parentFragmentManager.host.handler");
                if (!v4.d.c(handler.getLooper(), Looper.myLooper())) {
                    handler.post(jVar);
                    return;
                }
            }
            jVar.run();
        }
    }

    public static void c(e eVar) {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(eVar.f4177s.getClass().getName()), eVar);
        }
    }

    public static final void d(r rVar, String str) {
        v4.d.m(rVar, "fragment");
        v4.d.m(str, "previousFragmentId");
        d dVar = new d(rVar, "Attempting to reuse fragment " + rVar + " with previous ID " + str);
        c(dVar);
        b bVarA = a(rVar);
        if (bVarA.f4174a.contains(a.f4169u) && e(bVarA, rVar.getClass(), d.class)) {
            b(bVarA, dVar);
        }
    }

    public static boolean e(b bVar, Class cls, Class cls2) {
        Set set = (Set) bVar.f4175b.get(cls.getName());
        if (set == null) {
            return true;
        }
        if (v4.d.c(cls2.getSuperclass(), e.class) || !o.C0(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
