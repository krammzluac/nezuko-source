package q;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public z7.a f7180s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f7181t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public h0 f7182u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7183v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public /* synthetic */ Object f7184w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f7185x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ h0 f7186y;
    public final /* synthetic */ i7.c z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(int i9, h0 h0Var, i7.c cVar, c7.e eVar) {
        super(2, eVar);
        this.f7185x = i9;
        this.f7186y = h0Var;
        this.z = cVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        g0 g0Var = new g0(this.f7185x, this.f7186y, this.z, eVar);
        g0Var.f7184w = obj;
        return g0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g0) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        h0 h0Var;
        i7.c cVar;
        f0 f0Var;
        z7.a aVar;
        z7.a aVar2;
        f0 f0Var2;
        h0 h0Var2;
        Throwable th;
        AtomicReference atomicReference;
        z7.a aVar3;
        AtomicReference atomicReference2;
        d7.a aVar4 = d7.a.f4017s;
        ?? r8 = this.f7183v;
        try {
            try {
                if (r8 == 0) {
                    c6.w(obj);
                    c7.h hVarF = ((s7.y) this.f7184w).l().f(s7.v.f8670t);
                    v4.d.j(hVarF);
                    f0 f0Var3 = new f0(this.f7185x, (s7.x0) hVarF);
                    loop2: while (true) {
                        h0Var = this.f7186y;
                        AtomicReference atomicReference3 = h0Var.f7189a;
                        f0 f0Var4 = (f0) atomicReference3.get();
                        if (f0Var4 != null && i.b(f0Var3.f7174a, f0Var4.f7174a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(f0Var4, f0Var3)) {
                                if (f0Var4 != null) {
                                    f0Var4.f7175b.a(null);
                                }
                                this.f7184w = f0Var3;
                                z7.d dVar = h0Var.f7190b;
                                this.f7180s = dVar;
                                i7.c cVar2 = this.z;
                                this.f7181t = cVar2;
                                this.f7182u = h0Var;
                                this.f7183v = 1;
                                if (dVar.d(null, this) != aVar4) {
                                    cVar = cVar2;
                                    f0Var = f0Var3;
                                    aVar = dVar;
                                    break loop2;
                                }
                                return aVar4;
                            }
                        } while (atomicReference3.get() == f0Var4);
                    }
                } else {
                    if (r8 != 1) {
                        if (r8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        h0Var2 = (h0) this.f7181t;
                        z7.a aVar5 = this.f7180s;
                        f0Var2 = (f0) this.f7184w;
                        try {
                            c6.w(obj);
                            aVar3 = aVar5;
                            atomicReference2 = h0Var2.f7189a;
                            while (!atomicReference2.compareAndSet(f0Var2, null) && atomicReference2.get() == f0Var2) {
                            }
                            ((z7.d) aVar3).e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = h0Var2.f7189a;
                            while (!atomicReference.compareAndSet(f0Var2, null)) {
                            }
                            throw th;
                        }
                    }
                    h0 h0Var3 = this.f7182u;
                    cVar = (i7.c) this.f7181t;
                    z7.a aVar6 = this.f7180s;
                    f0Var = (f0) this.f7184w;
                    c6.w(obj);
                    h0Var = h0Var3;
                    aVar = aVar6;
                }
                this.f7184w = f0Var;
                this.f7180s = aVar2;
                this.f7181t = h0Var;
                this.f7182u = null;
                this.f7183v = 2;
                Object objInvoke = cVar.invoke(this);
                if (objInvoke == aVar4) {
                    return aVar4;
                }
                h0Var2 = h0Var;
                obj = objInvoke;
                f0Var2 = f0Var;
                aVar3 = aVar2;
                atomicReference2 = h0Var2.f7189a;
                while (!atomicReference2.compareAndSet(f0Var2, null)) {
                }
                ((z7.d) aVar3).e(null);
                return obj;
            } catch (Throwable th3) {
                f0Var2 = f0Var;
                h0Var2 = h0Var;
                th = th3;
                atomicReference = h0Var2.f7189a;
                while (!atomicReference.compareAndSet(f0Var2, null) && atomicReference.get() == f0Var2) {
                }
                throw th;
            }
            aVar2 = aVar;
        } catch (Throwable th4) {
            ((z7.d) r8).e(null);
            throw th4;
        }
    }
}
