package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l7 f3014c = new l7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f3016b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u6 f3015a = new u6();

    public final n7 a(Class cls) {
        g7 g7Var;
        o6 o6Var;
        s7 s7Var;
        u5 u5Var;
        z6 z6Var;
        n7 n7VarL;
        f7 f7Var;
        Class cls2;
        Charset charset = e6.f2811a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f3016b;
        n7 n7Var = (n7) concurrentHashMap.get(cls);
        if (n7Var != null) {
            return n7Var;
        }
        u6 u6Var = this.f3015a;
        u6Var.getClass();
        Class cls3 = p7.f3094a;
        if (!c6.class.isAssignableFrom(cls) && (cls2 = p7.f3094a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        b7 b7VarB = u6Var.f3166a.b(cls);
        m7 m7Var = (m7) b7VarB;
        if ((m7Var.f3033d & 2) == 2) {
            boolean zIsAssignableFrom = c6.class.isAssignableFrom(cls);
            c7 c7Var = m7Var.f3030a;
            if (zIsAssignableFrom) {
                f7Var = new f7(p7.f3096c, v5.f3183a, c7Var);
            } else {
                s7 s7Var2 = p7.f3095b;
                u5 u5Var2 = v5.f3184b;
                if (u5Var2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                f7Var = new f7(s7Var2, u5Var2, c7Var);
            }
            n7VarL = f7Var;
        } else {
            if (c6.class.isAssignableFrom(cls)) {
                if (w6.f3197a[q.i.e(m7Var.b())] != 1) {
                    g7Var = i7.f2956b;
                    o6Var = o6.f3077b;
                    s7Var = p7.f3096c;
                    u5Var = v5.f3183a;
                } else {
                    g7Var = i7.f2956b;
                    o6Var = o6.f3077b;
                    s7Var = p7.f3096c;
                    u5Var = null;
                }
                z6Var = y6.f3224b;
            } else if (w6.f3197a[q.i.e(m7Var.b())] != 1) {
                g7Var = i7.f2955a;
                o6Var = o6.f3076a;
                s7 s7Var3 = p7.f3095b;
                u5Var = v5.f3184b;
                if (u5Var == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                z6Var = y6.f3223a;
                s7Var = s7Var3;
            } else {
                g7Var = i7.f2955a;
                o6Var = o6.f3076a;
                s7Var = p7.f3095b;
                u5Var = null;
                z6Var = y6.f3223a;
            }
            n7VarL = e7.l(b7VarB, g7Var, o6Var, s7Var, u5Var, z6Var);
        }
        n7 n7Var2 = (n7) concurrentHashMap.putIfAbsent(cls, n7VarL);
        return n7Var2 != null ? n7Var2 : n7VarL;
    }
}
