package p;

import c0.m1;
import c0.v2;
import java.util.Map;
import q.f1;
import q.g1;
import q.h1;
import q.o1;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g1 f6995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m1 f6996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q.m0 f6997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q.m0 f6998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q.m0 f6999e;

    static {
        u uVar = u.f6977t;
        u uVar2 = u.f6978u;
        g1 g1Var = h1.f7191a;
        f6995a = new g1(uVar, uVar2);
        f6996b = c0.e0.z(Float.valueOf(1.0f), v2.f2645a);
        f6997c = i8.d.Y(400.0f, null, 5);
        int i9 = w1.g.f9610c;
        Map map = o1.f7267a;
        f6998d = i8.d.Y(400.0f, new w1.g(a6.b.c(1, 1)), 1);
        f6999e = i8.d.Y(400.0f, new w1.h(q4.a.e(1, 1)), 1);
    }

    public static z a(f1 f1Var, int i9) {
        q.z zVarY = f1Var;
        if ((i9 & 1) != 0) {
            zVarY = i8.d.Y(400.0f, null, 5);
        }
        v4.d.m(zVarY, "animationSpec");
        return new z(new o0(new f0(0.0f, zVarY), null, 14));
    }

    public static a0 b(f1 f1Var, int i9) {
        q.z zVarY = f1Var;
        if ((i9 & 1) != 0) {
            zVarY = i8.d.Y(400.0f, null, 5);
        }
        v4.d.m(zVarY, "animationSpec");
        return new a0(new o0(new f0(0.0f, zVarY), null, 14));
    }
}
