package r2;

/* JADX INFO: loaded from: classes.dex */
public abstract class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i2 f7930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k2.c[] f7931b;

    public z1() {
        this(new i2());
    }

    public final void a() {
        k2.c[] cVarArr = this.f7931b;
        if (cVarArr != null) {
            k2.c cVarF = cVarArr[s4.h.O(1)];
            k2.c cVarF2 = this.f7931b[s4.h.O(2)];
            i2 i2Var = this.f7930a;
            if (cVarF2 == null) {
                cVarF2 = i2Var.f7859a.f(2);
            }
            if (cVarF == null) {
                cVarF = i2Var.f7859a.f(1);
            }
            g(k2.c.a(cVarF, cVarF2));
            k2.c cVar = this.f7931b[s4.h.O(16)];
            if (cVar != null) {
                f(cVar);
            }
            k2.c cVar2 = this.f7931b[s4.h.O(32)];
            if (cVar2 != null) {
                d(cVar2);
            }
            k2.c cVar3 = this.f7931b[s4.h.O(64)];
            if (cVar3 != null) {
                h(cVar3);
            }
        }
    }

    public abstract i2 b();

    public void c(int i9, k2.c cVar) {
        if (this.f7931b == null) {
            this.f7931b = new k2.c[9];
        }
        for (int i10 = 1; i10 <= 256; i10 <<= 1) {
            if ((i9 & i10) != 0) {
                this.f7931b[s4.h.O(i10)] = cVar;
            }
        }
    }

    public void d(k2.c cVar) {
    }

    public abstract void e(k2.c cVar);

    public void f(k2.c cVar) {
    }

    public abstract void g(k2.c cVar);

    public void h(k2.c cVar) {
    }

    public z1(i2 i2Var) {
        this.f7930a = i2Var;
    }
}
