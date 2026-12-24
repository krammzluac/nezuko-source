package v7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends w7.b implements w, e, w7.q {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f9372x = AtomicReferenceFieldUpdater.newUpdater(p0.class, Object.class, "_state");
    private volatile Object _state;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f9373w;

    public p0(Object obj) {
        this._state = obj;
    }

    @Override // v7.v
    public final void a() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // v7.v
    public final boolean b(Object obj) {
        k(obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00f5 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:29:0x0080, B:31:0x0088, B:34:0x008f, B:35:0x0095, B:37:0x0098, B:48:0x00bf, B:51:0x00d2, B:52:0x00ea, B:58:0x00fe, B:55:0x00f5, B:57:0x00fb, B:39:0x009e, B:43:0x00a5, B:21:0x0053, B:24:0x005f, B:27:0x0070), top: B:65:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:? A[LOOP:0: B:52:0x00ea->B:70:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00d1 -> B:29:0x0080). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // v7.e
    public final java.lang.Object c(v7.f r19, c7.e r20) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v7.p0.c(v7.f, c7.e):java.lang.Object");
    }

    @Override // w7.q
    public final e d(c7.j jVar, int i9, u7.a aVar) {
        return (((i9 < 0 || i9 >= 2) && i9 != -2) || aVar != u7.a.f9017t) ? c0.d(this, jVar, i9, aVar) : this;
    }

    @Override // v7.f
    public final Object e(Object obj, c7.e eVar) {
        k(obj);
        return y6.l.f10897a;
    }

    @Override // w7.b
    public final w7.d g() {
        return new q0();
    }

    @Override // v7.n0
    public final Object getValue() {
        androidx.emoji2.text.r rVar = w7.c.f10453b;
        Object obj = f9372x.get(this);
        if (obj == rVar) {
            return null;
        }
        return obj;
    }

    @Override // w7.b
    public final w7.d[] h() {
        return new q0[2];
    }

    public final void k(Object obj) {
        if (obj == null) {
            obj = w7.c.f10453b;
        }
        l(null, obj);
    }

    public final boolean l(Object obj, Object obj2) {
        int i9;
        w7.d[] dVarArr;
        androidx.emoji2.text.r rVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9372x;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !v4.d.c(obj3, obj)) {
                return false;
            }
            if (v4.d.c(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i10 = this.f9373w;
            if ((i10 & 1) != 0) {
                this.f9373w = i10 + 2;
                return true;
            }
            int i11 = i10 + 1;
            this.f9373w = i11;
            w7.d[] dVarArr2 = this.f10448s;
            while (true) {
                q0[] q0VarArr = (q0[]) dVarArr2;
                if (q0VarArr != null) {
                    for (q0 q0Var : q0VarArr) {
                        if (q0Var != null) {
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = q0.f9376a;
                                Object obj4 = atomicReferenceFieldUpdater2.get(q0Var);
                                if (obj4 == null || obj4 == (rVar = c0.f9309c)) {
                                    break;
                                }
                                androidx.emoji2.text.r rVar2 = c0.f9308b;
                                if (obj4 != rVar2) {
                                    do {
                                        if (atomicReferenceFieldUpdater2.compareAndSet(q0Var, obj4, rVar2)) {
                                            ((s7.h) obj4).resumeWith(y6.l.f10897a);
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater2.get(q0Var) == obj4);
                                } else {
                                    do {
                                        if (atomicReferenceFieldUpdater2.compareAndSet(q0Var, obj4, rVar)) {
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater2.get(q0Var) == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i9 = this.f9373w;
                    if (i9 == i11) {
                        this.f9373w = i11 + 1;
                        return true;
                    }
                    dVarArr = this.f10448s;
                }
                dVarArr2 = dVarArr;
                i11 = i9;
            }
        }
    }
}
