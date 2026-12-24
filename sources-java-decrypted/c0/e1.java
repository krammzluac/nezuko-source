package c0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Collection f2470e;

    public e1() {
        this.f2466a = 0;
        this.f2468c = new Object();
        this.f2469d = new ArrayList();
        this.f2470e = new ArrayList();
        this.f2467b = true;
    }

    public final void a(g1.i0 i0Var) {
        v4.d.m(i0Var, "node");
        if (!i0Var.u()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (this.f2467b) {
            Object obj = this.f2468c;
            Integer num = (Integer) ((Map) ((y6.c) obj).getValue()).get(i0Var);
            if (num == null) {
                ((Map) ((y6.c) obj).getValue()).put(i0Var, Integer.valueOf(i0Var.A));
            } else {
                if (num.intValue() != i0Var.A) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
        ((g1.r1) this.f2470e).add(i0Var);
    }

    public final boolean b() {
        boolean z;
        synchronized (this.f2468c) {
            z = this.f2467b;
        }
        return z;
    }

    public final boolean c(g1.i0 i0Var) {
        v4.d.m(i0Var, "node");
        if (!i0Var.u()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean zRemove = ((g1.r1) this.f2470e).remove(i0Var);
        if (this.f2467b) {
            Integer num = (Integer) ((Map) ((y6.c) this.f2468c).getValue()).remove(i0Var);
            if (zRemove) {
                int i9 = i0Var.A;
                if (num == null || num.intValue() != i9) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            } else if (num != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        return zRemove;
    }

    public final String toString() {
        switch (this.f2466a) {
            case 1:
                String string = ((g1.r1) this.f2470e).toString();
                v4.d.l(string, "set.toString()");
                return string;
            default:
                return super.toString();
        }
    }

    public e1(int i9) {
        this.f2466a = 1;
        this.f2467b = false;
        this.f2468c = v4.d.R(g1.k.f4529t);
        this.f2469d = new v(1);
        Comparator comparator = (Comparator) this.f2469d;
        v4.d.m(comparator, "comparator");
        this.f2470e = new g1.r1(comparator);
    }
}
