package r;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class t1 extends e7.i implements i7.e {
    public final /* synthetic */ i7.e A;
    public final /* synthetic */ Object B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public z7.a f7719s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f7720t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f7721u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public u1 f7722v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f7723w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public /* synthetic */ Object f7724x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ int f7725y;
    public final /* synthetic */ u1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(int i9, u1 u1Var, i7.e eVar, Object obj, c7.e eVar2) {
        super(2, eVar2);
        this.f7725y = i9;
        this.z = u1Var;
        this.A = eVar;
        this.B = obj;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        t1 t1Var = new t1(this.f7725y, this.z, this.A, this.B, eVar);
        t1Var.f7724x = obj;
        return t1Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((t1) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        u1 u1Var;
        Object obj2;
        s1 s1Var;
        z7.a aVar;
        i7.e eVar;
        s1 s1Var2;
        u1 u1Var2;
        Throwable th;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        d7.a aVar2 = d7.a.f4017s;
        ?? r8 = this.f7723w;
        try {
            try {
                if (r8 == 0) {
                    c6.w(obj);
                    c7.h hVarF = ((s7.y) this.f7724x).l().f(s7.v.f8670t);
                    v4.d.j(hVarF);
                    s1 s1Var3 = new s1(this.f7725y, (s7.x0) hVarF);
                    loop2: while (true) {
                        u1Var = this.z;
                        AtomicReference atomicReference3 = u1Var.f7733a;
                        s1 s1Var4 = (s1) atomicReference3.get();
                        if (s1Var4 != null && q.i.b(s1Var3.f7714a, s1Var4.f7714a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(s1Var4, s1Var3)) {
                                if (s1Var4 != null) {
                                    s1Var4.f7715b.a(null);
                                }
                                this.f7724x = s1Var3;
                                z7.d dVar = u1Var.f7734b;
                                this.f7719s = dVar;
                                i7.e eVar2 = this.A;
                                this.f7720t = eVar2;
                                Object obj3 = this.B;
                                this.f7721u = obj3;
                                this.f7722v = u1Var;
                                this.f7723w = 1;
                                if (dVar.d(null, this) != aVar2) {
                                    obj2 = obj3;
                                    s1Var = s1Var3;
                                    aVar = dVar;
                                    eVar = eVar2;
                                    break loop2;
                                }
                                return aVar2;
                            }
                        } while (atomicReference3.get() == s1Var4);
                    }
                } else {
                    if (r8 != 1) {
                        if (r8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        u1Var2 = (u1) this.f7720t;
                        aVar = this.f7719s;
                        s1Var2 = (s1) this.f7724x;
                        try {
                            c6.w(obj);
                            atomicReference2 = u1Var2.f7733a;
                            while (!atomicReference2.compareAndSet(s1Var2, null) && atomicReference2.get() == s1Var2) {
                            }
                            ((z7.d) aVar).e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = u1Var2.f7733a;
                            while (!atomicReference.compareAndSet(s1Var2, null)) {
                            }
                            throw th;
                        }
                    }
                    u1 u1Var3 = this.f7722v;
                    obj2 = this.f7721u;
                    eVar = (i7.e) this.f7720t;
                    z7.a aVar3 = this.f7719s;
                    s1Var = (s1) this.f7724x;
                    c6.w(obj);
                    u1Var = u1Var3;
                    aVar = aVar3;
                }
                this.f7724x = s1Var;
                this.f7719s = aVar;
                this.f7720t = u1Var;
                this.f7721u = null;
                this.f7722v = null;
                this.f7723w = 2;
                Object objInvoke = eVar.invoke(obj2, this);
                if (objInvoke == aVar2) {
                    return aVar2;
                }
                u1Var2 = u1Var;
                obj = objInvoke;
                s1Var2 = s1Var;
                atomicReference2 = u1Var2.f7733a;
                while (!atomicReference2.compareAndSet(s1Var2, null)) {
                }
                ((z7.d) aVar).e(null);
                return obj;
            } catch (Throwable th3) {
                s1Var2 = s1Var;
                u1Var2 = u1Var;
                th = th3;
                atomicReference = u1Var2.f7733a;
                while (!atomicReference.compareAndSet(s1Var2, null) && atomicReference.get() == s1Var2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((z7.d) r8).e(null);
            throw th4;
        }
    }
}
