package h8;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class o extends d8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f4951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f4952f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f4953g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, p pVar, f0 f0Var) {
        super(str, true);
        this.f4951e = pVar;
        this.f4953g = f0Var;
    }

    @Override // d8.a
    public final long a() {
        long jA;
        int i9;
        a0[] a0VarArr;
        p pVar = this.f4951e;
        boolean z = this.f4952f;
        f0 f0Var = this.f4953g;
        pVar.getClass();
        v4.d.m(f0Var, "settings");
        j7.s sVar = new j7.s();
        synchronized (pVar.f4955t.Q) {
            synchronized (pVar.f4955t) {
                try {
                    f0 f0Var2 = pVar.f4955t.K;
                    if (!z) {
                        f0 f0Var3 = new f0();
                        f0Var3.b(f0Var2);
                        f0Var3.b(f0Var);
                        f0Var = f0Var3;
                    }
                    sVar.f5715s = f0Var;
                    jA = ((long) f0Var.a()) - ((long) f0Var2.a());
                    if (jA == 0 || pVar.f4955t.f4972u.isEmpty()) {
                        a0VarArr = null;
                    } else {
                        Object[] array = pVar.f4955t.f4972u.values().toArray(new a0[0]);
                        if (array == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        a0VarArr = (a0[]) array;
                    }
                    u uVar = pVar.f4955t;
                    f0 f0Var4 = (f0) sVar.f5715s;
                    uVar.getClass();
                    v4.d.m(f0Var4, "<set-?>");
                    uVar.K = f0Var4;
                    pVar.f4955t.C.c(new l(pVar.f4955t.f4973v + " onSettings", pVar, sVar), 0L);
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                pVar.f4955t.Q.a((f0) sVar.f5715s);
            } catch (IOException e9) {
                pVar.f4955t.b(e9);
            }
        }
        if (a0VarArr == null) {
            return -1L;
        }
        for (a0 a0Var : a0VarArr) {
            synchronized (a0Var) {
                a0Var.f4865d += jA;
                if (jA > 0) {
                    a0Var.notifyAll();
                }
            }
        }
        return -1L;
    }
}
