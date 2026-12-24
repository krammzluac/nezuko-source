package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class z6 {
    public static x6 a(Object obj, Object obj2) {
        x6 x6Var = (x6) obj;
        x6 x6Var2 = (x6) obj2;
        if (!x6Var2.isEmpty()) {
            if (!x6Var.f3214s) {
                if (x6Var.isEmpty()) {
                    x6Var = new x6();
                } else {
                    x6 x6Var3 = new x6(x6Var);
                    x6Var3.f3214s = true;
                    x6Var = x6Var3;
                }
            }
            x6Var.b();
            if (!x6Var2.isEmpty()) {
                x6Var.putAll(x6Var2);
            }
        }
        return x6Var;
    }

    public static void b(Object obj) {
        a2.a.v(obj);
        throw new NoSuchMethodError();
    }

    public static void c(Object obj, Object obj2) {
        x6 x6Var = (x6) obj;
        a2.a.v(obj2);
        if (x6Var.isEmpty()) {
            return;
        }
        Iterator it = x6Var.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }

    public static x6 d() {
        x6 x6Var = x6.f3213t;
        if (x6Var.isEmpty()) {
            return new x6();
        }
        x6 x6Var2 = new x6(x6Var);
        x6Var2.f3214s = true;
        return x6Var2;
    }

    public static void e(Object obj) {
        ((x6) obj).f3214s = false;
    }

    public static x6 f(Object obj) {
        return (x6) obj;
    }

    public static boolean g(Object obj) {
        return !((x6) obj).f3214s;
    }
}
