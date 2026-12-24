package u3;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import androidx.fragment.app.q;
import com.nezukosamp.game.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile a f8967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f8968e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f8971c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f8970b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f8969a = new HashMap();

    public a(Context context) {
        this.f8971c = context.getApplicationContext();
    }

    public static a c(Context context) {
        if (f8967d == null) {
            synchronized (f8968e) {
                try {
                    if (f8967d == null) {
                        f8967d = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f8967d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f8971c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = this.f8970b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e9) {
                throw new q(e9);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object objB;
        if (q4.a.d0()) {
            try {
                Trace.beginSection(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        HashMap map = this.f8969a;
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                b bVar = (b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class> listA = bVar.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                objB = bVar.b(this.f8971c);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new q(th2);
            }
        }
        Trace.endSection();
        return objB;
    }
}
