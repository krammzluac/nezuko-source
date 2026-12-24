package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class t2 extends e7.h implements i7.e {
    public final /* synthetic */ i7.f A;
    public final /* synthetic */ i7.c B;
    public final /* synthetic */ i7.c C;
    public final /* synthetic */ i7.c D;
    public final /* synthetic */ x0 E;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f8242t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f8243u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j7.s f8244v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f8245w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8246x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public /* synthetic */ Object f8247y;
    public final /* synthetic */ s7.y z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(s7.y yVar, i7.f fVar, i7.c cVar, i7.c cVar2, i7.c cVar3, x0 x0Var, c7.e eVar) {
        super(eVar);
        this.z = yVar;
        this.A = fVar;
        this.B = cVar;
        this.C = cVar2;
        this.D = cVar3;
        this.E = x0Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        t2 t2Var = new t2(this.z, this.A, this.B, this.C, this.D, this.E, eVar);
        t2Var.f8247y = obj;
        return t2Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((t2) create((b1.c0) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e9 A[Catch: k -> 0x0077, TryCatch #0 {k -> 0x0077, blocks: (B:14:0x0070, B:34:0x00e3, B:36:0x00e9, B:37:0x00ef, B:38:0x00f3), top: B:77:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f3 A[Catch: k -> 0x0077, TRY_LEAVE, TryCatch #0 {k -> 0x0077, blocks: (B:14:0x0070, B:34:0x00e3, B:36:0x00e9, B:37:0x00ef, B:38:0x00f3), top: B:77:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:45:0x0120 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    /* JADX WARN: Code duplicated, block: B:51:0x0134 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0136  */
    /* JADX WARN: Code duplicated, block: B:53:0x0144  */
    /* JADX WARN: Code duplicated, block: B:55:0x016a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x016b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0174  */
    /* JADX WARN: Code duplicated, block: B:61:0x0184  */
    /* JADX WARN: Code duplicated, block: B:63:0x0194  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c6 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4, types: [c7.e, t7.c] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r6v0, types: [i7.f] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        ?? r8;
        b1.c0 c0Var;
        Object objB;
        b1.c0 c0Var2;
        b1.q qVar;
        long jD;
        j7.s sVar;
        Object objH;
        j7.s sVar2;
        b1.c0 c0Var3;
        Object obj2;
        i7.e m2Var;
        int i9;
        Object obj3;
        Object objI;
        j7.s sVar3;
        long j5;
        b1.c0 c0Var4;
        b1.q qVar2;
        Object objH2;
        d7.a aVar = d7.a.f4017s;
        b1.q qVar3 = this.f8246x;
        s7.y yVar = this.z;
        j7.s sVar4 = this.A;
        i7.c cVar = this.D;
        i7.c cVar2 = this.B;
        x0 x0Var = this.E;
        try {
            switch (qVar3) {
                case 0:
                    c6.w(obj);
                    c0Var = (b1.c0) this.f8247y;
                    this.f8247y = c0Var;
                    this.f8246x = 1;
                    objB = w2.b(c0Var, (2 & 1) != 0, (2 & 2) != 0 ? b1.j.f2202t : null, this);
                    if (objB == aVar) {
                        return aVar;
                    }
                    c0Var2 = c0Var;
                    qVar = (b1.q) objB;
                    qVar.a();
                    j7.v.o(yVar, null, 0, new i2(x0Var, null), 3);
                    if (sVar4 != w2.f8300a) {
                        j7.v.o(yVar, null, 0, new j2(sVar4, x0Var, qVar, null), 3);
                    }
                    if (cVar2 != null) {
                        jD = c0Var2.f2159x.f2164t.d();
                    } else {
                        jD = 4611686018427387903L;
                    }
                    sVar = new j7.s();
                    try {
                        k2 k2Var = new k2(null);
                        this.f8247y = c0Var2;
                        this.f8242t = qVar;
                        this.f8243u = sVar;
                        this.f8244v = sVar;
                        this.f8245w = jD;
                        this.f8246x = 2;
                        objH = c0Var2.h(jD, k2Var, this);
                        if (objH == aVar) {
                            return aVar;
                        }
                        sVar2 = sVar;
                        sVar.f5715s = objH;
                        obj2 = sVar2.f5715s;
                        if (obj2 == null) {
                            m2Var = new l2(x0Var, null);
                            i9 = 0;
                        } else {
                            ((b1.q) obj2).a();
                            m2Var = new m2(x0Var, null);
                            i9 = 0;
                        }
                        j7.v.o(yVar, null, i9, m2Var, 3);
                        obj3 = sVar2.f5715s;
                        if (obj3 != null) {
                            if (this.C == null) {
                                this.f8247y = c0Var2;
                                this.f8242t = sVar2;
                                this.f8243u = null;
                                this.f8244v = null;
                                this.f8245w = jD;
                                this.f8246x = 4;
                                e0 e0Var = w2.f8300a;
                                objI = c0Var2.i(c0Var2.f2159x.f2164t.b(), new z1((b1.q) obj3, null), this);
                                if (objI == aVar) {
                                    return aVar;
                                }
                                sVar3 = sVar2;
                                j5 = jD;
                                c0Var4 = c0Var2;
                                qVar2 = (b1.q) objI;
                                if (qVar2 != null) {
                                    j7.v.o(yVar, null, 0, new o2(x0Var, null), 3);
                                    if (sVar4 != w2.f8300a) {
                                        j7.v.o(yVar, null, 0, new p2(sVar4, x0Var, qVar2, null), 3);
                                    }
                                    s2 s2Var = new s2(this.z, this.C, this.D, sVar3, this.E, null);
                                    this.f8247y = c0Var4;
                                    this.f8242t = sVar3;
                                    this.f8243u = qVar2;
                                    this.f8246x = 5;
                                    objH2 = c0Var4.h(j5, s2Var, this);
                                    qVar3 = objH2;
                                    sVar4 = sVar3;
                                    if (objH2 == aVar) {
                                        return aVar;
                                    }
                                } else if (cVar != null) {
                                    cVar.invoke(new r0.c(((b1.q) sVar3.f5715s).f2216c));
                                }
                            } else if (cVar != null) {
                                cVar.invoke(new r0.c(((b1.q) obj3).f2216c));
                            }
                            break;
                        }
                        return y6.l.f10897a;
                    } catch (b1.k unused) {
                        c0Var3 = c0Var2;
                        if (cVar2 != null) {
                            cVar2.invoke(new r0.c(qVar.f2216c));
                        }
                        this.f8247y = c0Var3;
                        this.f8242t = sVar;
                        this.f8243u = null;
                        this.f8244v = null;
                        this.f8245w = jD;
                        this.f8246x = 3;
                        if (w2.a(c0Var3, this) == aVar) {
                            return aVar;
                        }
                        j7.v.o(yVar, null, 0, new n2(x0Var, null), 3);
                        c0Var2 = c0Var3;
                        sVar2 = sVar;
                    }
                    break;
                case 1:
                    c0Var = (b1.c0) this.f8247y;
                    c6.w(obj);
                    objB = obj;
                    c0Var2 = c0Var;
                    qVar = (b1.q) objB;
                    qVar.a();
                    j7.v.o(yVar, null, 0, new i2(x0Var, null), 3);
                    if (sVar4 != w2.f8300a) {
                        j7.v.o(yVar, null, 0, new j2(sVar4, x0Var, qVar, null), 3);
                    }
                    if (cVar2 != null) {
                        jD = c0Var2.f2159x.f2164t.d();
                    } else {
                        jD = 4611686018427387903L;
                    }
                    sVar = new j7.s();
                    k2 k2Var2 = new k2(null);
                    this.f8247y = c0Var2;
                    this.f8242t = qVar;
                    this.f8243u = sVar;
                    this.f8244v = sVar;
                    this.f8245w = jD;
                    this.f8246x = 2;
                    objH = c0Var2.h(jD, k2Var2, this);
                    if (objH == aVar) {
                        return aVar;
                    }
                    sVar2 = sVar;
                    sVar.f5715s = objH;
                    obj2 = sVar2.f5715s;
                    if (obj2 == null) {
                        m2Var = new l2(x0Var, null);
                        i9 = 0;
                    } else {
                        ((b1.q) obj2).a();
                        m2Var = new m2(x0Var, null);
                        i9 = 0;
                    }
                    j7.v.o(yVar, null, i9, m2Var, 3);
                    obj3 = sVar2.f5715s;
                    if (obj3 != null) {
                        if (this.C == null) {
                            this.f8247y = c0Var2;
                            this.f8242t = sVar2;
                            this.f8243u = null;
                            this.f8244v = null;
                            this.f8245w = jD;
                            this.f8246x = 4;
                            e0 e0Var2 = w2.f8300a;
                            objI = c0Var2.i(c0Var2.f2159x.f2164t.b(), new z1((b1.q) obj3, null), this);
                            if (objI == aVar) {
                                return aVar;
                            }
                            sVar3 = sVar2;
                            j5 = jD;
                            c0Var4 = c0Var2;
                            qVar2 = (b1.q) objI;
                            if (qVar2 != null) {
                                j7.v.o(yVar, null, 0, new o2(x0Var, null), 3);
                                if (sVar4 != w2.f8300a) {
                                    j7.v.o(yVar, null, 0, new p2(sVar4, x0Var, qVar2, null), 3);
                                }
                                s2 s2Var2 = new s2(this.z, this.C, this.D, sVar3, this.E, null);
                                this.f8247y = c0Var4;
                                this.f8242t = sVar3;
                                this.f8243u = qVar2;
                                this.f8246x = 5;
                                objH2 = c0Var4.h(j5, s2Var2, this);
                                qVar3 = objH2;
                                sVar4 = sVar3;
                                if (objH2 == aVar) {
                                    return aVar;
                                }
                            } else if (cVar != null) {
                                cVar.invoke(new r0.c(((b1.q) sVar3.f5715s).f2216c));
                            }
                        } else if (cVar != null) {
                            cVar.invoke(new r0.c(((b1.q) obj3).f2216c));
                        }
                        break;
                    }
                    return y6.l.f10897a;
                case 2:
                    jD = this.f8245w;
                    sVar = this.f8244v;
                    sVar2 = (j7.s) this.f8243u;
                    qVar = (b1.q) this.f8242t;
                    c0Var2 = (b1.c0) this.f8247y;
                    try {
                        c6.w(obj);
                        objH = obj;
                        sVar.f5715s = objH;
                        obj2 = sVar2.f5715s;
                        if (obj2 == null) {
                            m2Var = new l2(x0Var, null);
                            i9 = 0;
                        } else {
                            ((b1.q) obj2).a();
                            m2Var = new m2(x0Var, null);
                            i9 = 0;
                        }
                        j7.v.o(yVar, null, i9, m2Var, 3);
                        break;
                    } catch (b1.k unused2) {
                        sVar = sVar2;
                        c0Var3 = c0Var2;
                        if (cVar2 != null) {
                            cVar2.invoke(new r0.c(qVar.f2216c));
                        }
                        this.f8247y = c0Var3;
                        this.f8242t = sVar;
                        this.f8243u = null;
                        this.f8244v = null;
                        this.f8245w = jD;
                        this.f8246x = 3;
                        if (w2.a(c0Var3, this) == aVar) {
                            return aVar;
                        }
                        j7.v.o(yVar, null, 0, new n2(x0Var, null), 3);
                        c0Var2 = c0Var3;
                        sVar2 = sVar;
                    }
                    obj3 = sVar2.f5715s;
                    if (obj3 != null) {
                        if (this.C == null) {
                            this.f8247y = c0Var2;
                            this.f8242t = sVar2;
                            this.f8243u = null;
                            this.f8244v = null;
                            this.f8245w = jD;
                            this.f8246x = 4;
                            e0 e0Var3 = w2.f8300a;
                            objI = c0Var2.i(c0Var2.f2159x.f2164t.b(), new z1((b1.q) obj3, null), this);
                            if (objI == aVar) {
                                return aVar;
                            }
                            sVar3 = sVar2;
                            j5 = jD;
                            c0Var4 = c0Var2;
                            qVar2 = (b1.q) objI;
                            if (qVar2 != null) {
                                j7.v.o(yVar, null, 0, new o2(x0Var, null), 3);
                                if (sVar4 != w2.f8300a) {
                                    j7.v.o(yVar, null, 0, new p2(sVar4, x0Var, qVar2, null), 3);
                                }
                                s2 s2Var3 = new s2(this.z, this.C, this.D, sVar3, this.E, null);
                                this.f8247y = c0Var4;
                                this.f8242t = sVar3;
                                this.f8243u = qVar2;
                                this.f8246x = 5;
                                objH2 = c0Var4.h(j5, s2Var3, this);
                                qVar3 = objH2;
                                sVar4 = sVar3;
                                if (objH2 == aVar) {
                                    return aVar;
                                }
                            } else if (cVar != null) {
                                cVar.invoke(new r0.c(((b1.q) sVar3.f5715s).f2216c));
                            }
                        } else if (cVar != null) {
                            cVar.invoke(new r0.c(((b1.q) obj3).f2216c));
                        }
                        break;
                    }
                    return y6.l.f10897a;
                case 3:
                    jD = this.f8245w;
                    sVar = (j7.s) this.f8242t;
                    c0Var3 = (b1.c0) this.f8247y;
                    c6.w(obj);
                    j7.v.o(yVar, null, 0, new n2(x0Var, null), 3);
                    c0Var2 = c0Var3;
                    sVar2 = sVar;
                    obj3 = sVar2.f5715s;
                    if (obj3 != null) {
                        if (this.C == null) {
                            this.f8247y = c0Var2;
                            this.f8242t = sVar2;
                            this.f8243u = null;
                            this.f8244v = null;
                            this.f8245w = jD;
                            this.f8246x = 4;
                            e0 e0Var4 = w2.f8300a;
                            objI = c0Var2.i(c0Var2.f2159x.f2164t.b(), new z1((b1.q) obj3, null), this);
                            if (objI == aVar) {
                                return aVar;
                            }
                            sVar3 = sVar2;
                            j5 = jD;
                            c0Var4 = c0Var2;
                            qVar2 = (b1.q) objI;
                            if (qVar2 != null) {
                                j7.v.o(yVar, null, 0, new o2(x0Var, null), 3);
                                if (sVar4 != w2.f8300a) {
                                    j7.v.o(yVar, null, 0, new p2(sVar4, x0Var, qVar2, null), 3);
                                }
                                s2 s2Var4 = new s2(this.z, this.C, this.D, sVar3, this.E, null);
                                this.f8247y = c0Var4;
                                this.f8242t = sVar3;
                                this.f8243u = qVar2;
                                this.f8246x = 5;
                                objH2 = c0Var4.h(j5, s2Var4, this);
                                qVar3 = objH2;
                                sVar4 = sVar3;
                                if (objH2 == aVar) {
                                    return aVar;
                                }
                            } else if (cVar != null) {
                                cVar.invoke(new r0.c(((b1.q) sVar3.f5715s).f2216c));
                            }
                        } else if (cVar != null) {
                            cVar.invoke(new r0.c(((b1.q) obj3).f2216c));
                        }
                        break;
                    }
                    return y6.l.f10897a;
                case 4:
                    long j9 = this.f8245w;
                    j7.s sVar5 = (j7.s) this.f8242t;
                    b1.c0 c0Var5 = (b1.c0) this.f8247y;
                    c6.w(obj);
                    sVar3 = sVar5;
                    objI = obj;
                    c0Var4 = c0Var5;
                    j5 = j9;
                    qVar2 = (b1.q) objI;
                    if (qVar2 != null) {
                        j7.v.o(yVar, null, 0, new o2(x0Var, null), 3);
                        if (sVar4 != w2.f8300a) {
                            j7.v.o(yVar, null, 0, new p2(sVar4, x0Var, qVar2, null), 3);
                        }
                        s2 s2Var5 = new s2(this.z, this.C, this.D, sVar3, this.E, null);
                        this.f8247y = c0Var4;
                        this.f8242t = sVar3;
                        this.f8243u = qVar2;
                        this.f8246x = 5;
                        objH2 = c0Var4.h(j5, s2Var5, this);
                        qVar3 = objH2;
                        sVar4 = sVar3;
                        if (objH2 == aVar) {
                            return aVar;
                        }
                        break;
                    } else if (cVar != null) {
                        cVar.invoke(new r0.c(((b1.q) sVar3.f5715s).f2216c));
                    }
                    return y6.l.f10897a;
                case 5:
                    b1.q qVar4 = (b1.q) this.f8243u;
                    j7.s sVar6 = (j7.s) this.f8242t;
                    c0Var4 = (b1.c0) this.f8247y;
                    c6.w(obj);
                    qVar3 = qVar4;
                    sVar4 = sVar6;
                    return y6.l.f10897a;
                case 6:
                    c6.w(obj);
                    r8 = 0;
                    j7.v.o(yVar, r8, 0, new h2(x0Var, r8), 3);
                    return y6.l.f10897a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (b1.k unused3) {
            if (cVar != null) {
                cVar.invoke(new r0.c(((b1.q) sVar4.f5715s).f2216c));
            }
            if (cVar2 != null) {
                cVar2.invoke(new r0.c(qVar3.f2216c));
            }
            r8 = 0;
            this.f8247y = null;
            this.f8242t = null;
            this.f8243u = null;
            this.f8246x = 6;
            if (w2.a(c0Var4, this) == aVar) {
                return aVar;
            }
        }
    }
}
