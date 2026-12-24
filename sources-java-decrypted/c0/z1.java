package c0;

import java.util.ArrayList;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class z1 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public l0.h f2675s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2676t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f2677u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ b2 f2678v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i7.f f2679w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ h1 f2680x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(b2 b2Var, i7.f fVar, h1 h1Var, c7.e eVar) {
        super(2, eVar);
        this.f2678v = b2Var;
        this.f2679w = fVar;
        this.f2680x = h1Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        z1 z1Var = new z1(this.f2678v, this.f2679w, this.f2680x, eVar);
        z1Var.f2677u = obj;
        return z1Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((z1) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e9 A[Catch: all -> 0x00ec, TryCatch #4 {all -> 0x00ec, blocks: (B:41:0x00e5, B:43:0x00e9, B:46:0x00ee), top: B:76:0x00e5 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0112 A[Catch: all -> 0x0115, TryCatch #2 {all -> 0x0115, blocks: (B:58:0x010e, B:60:0x0112, B:63:0x0117), top: B:72:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:72:0x010e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        v7.p0 p0Var;
        Object obj2;
        h0.b bVar;
        s7.x0 x0Var;
        l0.h hVar;
        b2 b2Var;
        b2 b2Var2;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f2676t;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = this.f2675s;
            x0Var = (s7.x0) this.f2677u;
            try {
                c6.w(obj);
                hVar.a();
                b2Var2 = this.f2678v;
                synchronized (b2Var2.f2404b) {
                    try {
                        if (b2Var2.f2405c == x0Var) {
                            b2Var2.f2405c = null;
                        }
                        b2Var2.v();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                v7.p0 p0Var2 = b2.f2401s;
                s5.e.b(this.f2678v.f2420r);
                return y6.l.f10897a;
            } catch (Throwable th2) {
                th = th2;
                hVar.a();
                b2Var = this.f2678v;
                synchronized (b2Var.f2404b) {
                    try {
                        if (b2Var.f2405c == x0Var) {
                            b2Var.f2405c = null;
                        }
                        b2Var.v();
                        v7.p0 p0Var3 = b2.f2401s;
                        s5.e.b(this.f2678v.f2420r);
                        throw th;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
        c6.w(obj);
        s7.x0 x0VarC = s7.z.C(((s7.y) this.f2677u).l());
        b2.s(this.f2678v, x0VarC);
        l0.h hVarI = j6.d.i(new y1(0, this.f2678v));
        d.g0 g0Var = this.f2678v.f2420r;
        do {
            p0Var = b2.f2401s;
            obj2 = (e0.f) p0Var.getValue();
            bVar = (h0.b) obj2;
            g0.c cVar = bVar.f4788u;
            if (!cVar.containsKey(g0Var)) {
                boolean zIsEmpty = bVar.isEmpty();
                i0.b bVar2 = i0.b.f5142a;
                if (zIsEmpty) {
                    bVar = new h0.b(g0Var, g0Var, cVar.a(g0Var, new h0.a(bVar2, bVar2)));
                } else {
                    Object obj3 = bVar.f4787t;
                    Object obj4 = cVar.get(obj3);
                    v4.d.j(obj4);
                    bVar = new h0.b(bVar.f4786s, g0Var, cVar.a(obj3, new h0.a(((h0.a) obj4).f4783a, g0Var)).a(g0Var, new h0.a(obj3, bVar2)));
                }
            }
            if (obj2 == bVar) {
                break;
            }
            androidx.emoji2.text.r rVar = w7.c.f10453b;
            if (obj2 == null) {
                obj2 = rVar;
            }
        } while (!p0Var.l(obj2, bVar));
        try {
            b2 b2Var3 = this.f2678v;
            synchronized (b2Var3.f2404b) {
                ArrayList arrayList = b2Var3.f2407e;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((j0) ((n0) arrayList.get(i10))).r();
                }
            }
            x1 x1Var = new x1(this.f2679w, this.f2680x, null);
            this.f2677u = x0VarC;
            this.f2675s = hVarI;
            this.f2676t = 1;
            if (j7.v.h(x1Var, this) == aVar) {
                return aVar;
            }
            x0Var = x0VarC;
            hVar = hVarI;
            hVar.a();
            b2Var2 = this.f2678v;
            synchronized (b2Var2.f2404b) {
                if (b2Var2.f2405c == x0Var) {
                    b2Var2.f2405c = null;
                }
                b2Var2.v();
                v7.p0 p0Var4 = b2.f2401s;
                s5.e.b(this.f2678v.f2420r);
                return y6.l.f10897a;
            }
        } catch (Throwable th4) {
            th = th4;
            x0Var = x0VarC;
            hVar = hVarI;
            hVar.a();
            b2Var = this.f2678v;
            synchronized (b2Var.f2404b) {
                if (b2Var.f2405c == x0Var) {
                    b2Var.f2405c = null;
                }
                b2Var.v();
            }
            v7.p0 p0Var5 = b2.f2401s;
            s5.e.b(this.f2678v.f2420r);
            throw th;
        }
    }
}
