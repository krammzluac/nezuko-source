package v7;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class b0 extends w7.b implements v, e, w7.q {
    public long A;
    public long B;
    public int C;
    public int D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f9300w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f9301x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final u7.a f9302y;
    public Object[] z;

    public b0(int i9, int i10, u7.a aVar) {
        this.f9300w = i9;
        this.f9301x = i10;
        this.f9302y = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0081 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x0079, B:34:0x0081, B:38:0x0094, B:41:0x009b, B:42:0x00a1, B:43:0x00a2, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0094 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x0079, B:34:0x0081, B:38:0x0094, B:41:0x009b, B:42:0x00a1, B:43:0x00a2, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4, types: [v7.f] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [w7.b] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [v7.b0] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [v7.f] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [w7.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [v7.d0] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [v7.d0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00b0 -> B:16:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:56:0x0092
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static d7.a m(v7.b0 r8, v7.f r9, c7.e r10) {
        /*
            boolean r0 = r10 instanceof v7.a0
            if (r0 == 0) goto L13
            r0 = r10
            v7.a0 r0 = (v7.a0) r0
            int r1 = r0.f9296y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9296y = r1
            goto L18
        L13:
            v7.a0 r0 = new v7.a0
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f9294w
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f9296y
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L5e
            r8 = 1
            if (r2 == r8) goto L4f
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            s7.x0 r8 = r0.f9293v
            v7.d0 r9 = r0.f9292u
            v7.f r2 = r0.f9291t
            v7.b0 r5 = r0.f9290s
            w4.c6.w(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L76
        L38:
            r8 = move-exception
            goto Lb6
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            s7.x0 r8 = r0.f9293v
            v7.d0 r9 = r0.f9292u
            v7.f r2 = r0.f9291t
            v7.b0 r5 = r0.f9290s
            w4.c6.w(r10)     // Catch: java.lang.Throwable -> L38
            goto L79
        L4f:
            v7.d0 r9 = r0.f9292u
            v7.f r8 = r0.f9291t
            v7.b0 r2 = r0.f9290s
            w4.c6.w(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r2
            goto L6a
        L5b:
            r8 = move-exception
            r5 = r2
            goto Lb6
        L5e:
            w4.c6.w(r10)
            w7.d r10 = r8.f()
            v7.d0 r10 = (v7.d0) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            c7.j r2 = r0.getContext()     // Catch: java.lang.Throwable -> Lb3
            s7.v r5 = s7.v.f8670t     // Catch: java.lang.Throwable -> Lb3
            c7.h r2 = r2.f(r5)     // Catch: java.lang.Throwable -> Lb3
            s7.x0 r2 = (s7.x0) r2     // Catch: java.lang.Throwable -> Lb3
        L76:
            r5 = r8
            r8 = r2
            r2 = r10
        L79:
            java.lang.Object r10 = r5.u(r9)     // Catch: java.lang.Throwable -> L38
            androidx.emoji2.text.r r6 = v7.c0.f9307a     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L92
            r0.f9290s = r5     // Catch: java.lang.Throwable -> L38
            r0.f9291t = r2     // Catch: java.lang.Throwable -> L38
            r0.f9292u = r9     // Catch: java.lang.Throwable -> L38
            r0.f9293v = r8     // Catch: java.lang.Throwable -> L38
            r0.f9296y = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r5.k(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L79
            return r1
        L92:
            if (r8 == 0) goto La2
            boolean r6 = r8.b()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L9b
            goto La2
        L9b:
            s7.g1 r8 = (s7.g1) r8     // Catch: java.lang.Throwable -> L38
            java.util.concurrent.CancellationException r8 = r8.E()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        La2:
            r0.f9290s = r5     // Catch: java.lang.Throwable -> L38
            r0.f9291t = r2     // Catch: java.lang.Throwable -> L38
            r0.f9292u = r9     // Catch: java.lang.Throwable -> L38
            r0.f9293v = r8     // Catch: java.lang.Throwable -> L38
            r0.f9296y = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.e(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L34
            return r1
        Lb3:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb6:
            r5.i(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: v7.b0.m(v7.b0, v7.f, c7.e):d7.a");
    }

    @Override // v7.v
    public final void a() {
        synchronized (this) {
            v(q() + ((long) this.C), this.B, q() + ((long) this.C), q() + ((long) this.C) + ((long) this.D));
        }
    }

    @Override // v7.v
    public final boolean b(Object obj) {
        int i9;
        boolean z;
        c7.e[] eVarArrP = w7.c.f10452a;
        synchronized (this) {
            if (s(obj)) {
                eVarArrP = p(eVarArrP);
                z = true;
            } else {
                z = false;
            }
        }
        for (c7.e eVar : eVarArrP) {
            if (eVar != null) {
                eVar.resumeWith(y6.l.f10897a);
            }
        }
        return z;
    }

    @Override // v7.e
    public final Object c(f fVar, c7.e eVar) {
        return m(this, fVar, eVar);
    }

    @Override // w7.q
    public final e d(c7.j jVar, int i9, u7.a aVar) {
        return c0.d(this, jVar, i9, aVar);
    }

    @Override // v7.f
    public final Object e(Object obj, c7.e eVar) {
        c7.e[] eVarArrP;
        z zVar;
        if (b(obj)) {
            return y6.l.f10897a;
        }
        s7.h hVar = new s7.h(1, v4.d.N(eVar));
        hVar.q();
        c7.e[] eVarArrP2 = w7.c.f10452a;
        synchronized (this) {
            try {
                if (s(obj)) {
                    hVar.resumeWith(y6.l.f10897a);
                    eVarArrP = p(eVarArrP2);
                    zVar = null;
                } else {
                    z zVar2 = new z(this, ((long) (this.C + this.D)) + q(), obj, hVar);
                    o(zVar2);
                    this.D++;
                    if (this.f9301x == 0) {
                        eVarArrP2 = p(eVarArrP2);
                    }
                    eVarArrP = eVarArrP2;
                    zVar = zVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zVar != null) {
            hVar.n(new s7.e(1, zVar));
        }
        for (c7.e eVar2 : eVarArrP) {
            if (eVar2 != null) {
                eVar2.resumeWith(y6.l.f10897a);
            }
        }
        Object objP = hVar.p();
        d7.a aVar = d7.a.f4017s;
        if (objP != aVar) {
            objP = y6.l.f10897a;
        }
        return objP == aVar ? objP : y6.l.f10897a;
    }

    @Override // w7.b
    public final w7.d g() {
        d0 d0Var = new d0();
        d0Var.f9313a = -1L;
        return d0Var;
    }

    @Override // w7.b
    public final w7.d[] h() {
        return new d0[2];
    }

    public final Object k(d0 d0Var, a0 a0Var) {
        s7.h hVar = new s7.h(1, v4.d.N(a0Var));
        hVar.q();
        synchronized (this) {
            if (t(d0Var) < 0) {
                d0Var.f9314b = hVar;
            } else {
                hVar.resumeWith(y6.l.f10897a);
            }
        }
        Object objP = hVar.p();
        return objP == d7.a.f4017s ? objP : y6.l.f10897a;
    }

    public final void l() {
        if (this.f9301x != 0 || this.D > 1) {
            Object[] objArr = this.z;
            v4.d.j(objArr);
            while (this.D > 0) {
                long jQ = q();
                int i9 = this.C;
                int i10 = this.D;
                if (objArr[(objArr.length - 1) & ((int) ((jQ + ((long) (i9 + i10))) - 1))] != c0.f9307a) {
                    return;
                }
                this.D = i10 - 1;
                c0.c(objArr, q() + ((long) (this.C + this.D)), null);
            }
        }
    }

    public final void n() {
        w7.d[] dVarArr;
        Object[] objArr = this.z;
        v4.d.j(objArr);
        c0.c(objArr, q(), null);
        this.C--;
        long jQ = q() + 1;
        if (this.A < jQ) {
            this.A = jQ;
        }
        if (this.B < jQ) {
            if (this.f10449t != 0 && (dVarArr = this.f10448s) != null) {
                for (w7.d dVar : dVarArr) {
                    if (dVar != null) {
                        d0 d0Var = (d0) dVar;
                        long j5 = d0Var.f9313a;
                        if (j5 >= 0 && j5 < jQ) {
                            d0Var.f9313a = jQ;
                        }
                    }
                }
            }
            this.B = jQ;
        }
    }

    public final void o(Object obj) {
        int i9 = this.C + this.D;
        Object[] objArrR = this.z;
        if (objArrR == null) {
            objArrR = r(0, 2, null);
        } else if (i9 >= objArrR.length) {
            objArrR = r(i9, objArrR.length * 2, objArrR);
        }
        c0.c(objArrR, q() + ((long) i9), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [c7.e[]] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final c7.e[] p(c7.e[] eVarArr) {
        w7.d[] dVarArr;
        d0 d0Var;
        s7.h hVar;
        int length = eVarArr.length;
        if (this.f10449t != 0 && (dVarArr = this.f10448s) != null) {
            int length2 = dVarArr.length;
            int i9 = 0;
            while (i9 < length2) {
                w7.d dVar = dVarArr[i9];
                if (dVar == null || (hVar = (d0Var = (d0) dVar).f9314b) == null || t(d0Var) < 0) {
                    eVarArr = eVarArr;
                } else {
                    if (length >= eVarArr.length) {
                        eVarArr = eVarArr;
                        eVarArr = eVarArr;
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) eVarArr, Math.max(2, eVarArr.length * 2));
                        v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
                        eVarArr = objArrCopyOf;
                    }
                    eVarArr = eVarArr;
                    eVarArr = eVarArr;
                    ((c7.e[]) eVarArr)[length] = hVar;
                    d0Var.f9314b = null;
                    length++;
                }
                i9++;
                eVarArr = eVarArr;
            }
            eVarArr = eVarArr;
        }
        return (c7.e[]) eVarArr;
    }

    public final long q() {
        return Math.min(this.B, this.A);
    }

    public final Object[] r(int i9, int i10, Object[] objArr) {
        if (i10 <= 0) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i10];
        this.z = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jQ = q();
        for (int i11 = 0; i11 < i9; i11++) {
            long j5 = ((long) i11) + jQ;
            c0.c(objArr2, j5, objArr[((int) j5) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean s(Object obj) {
        int i9 = this.f10449t;
        int i10 = this.f9300w;
        if (i9 == 0) {
            if (i10 != 0) {
                o(obj);
                int i11 = this.C + 1;
                this.C = i11;
                if (i11 > i10) {
                    n();
                }
                this.B = q() + ((long) this.C);
            }
            return true;
        }
        int i12 = this.C;
        int i13 = this.f9301x;
        if (i12 >= i13 && this.B <= this.A) {
            int iOrdinal = this.f9302y.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal == 2) {
                return true;
            }
        }
        o(obj);
        int i14 = this.C + 1;
        this.C = i14;
        if (i14 > i13) {
            n();
        }
        long jQ = q() + ((long) this.C);
        long j5 = this.A;
        if (((int) (jQ - j5)) > i10) {
            v(j5 + 1, this.B, q() + ((long) this.C), q() + ((long) this.C) + ((long) this.D));
        }
        return true;
    }

    public final long t(d0 d0Var) {
        long j5 = d0Var.f9313a;
        if (j5 < q() + ((long) this.C)) {
            return j5;
        }
        if (this.f9301x <= 0 && j5 <= q() && this.D != 0) {
            return j5;
        }
        return -1L;
    }

    public final Object u(d0 d0Var) {
        Object obj;
        c7.e[] eVarArrW = w7.c.f10452a;
        synchronized (this) {
            long jT = t(d0Var);
            if (jT < 0) {
                obj = c0.f9307a;
            } else {
                long j5 = d0Var.f9313a;
                Object[] objArr = this.z;
                v4.d.j(objArr);
                Object obj2 = objArr[((int) jT) & (objArr.length - 1)];
                if (obj2 instanceof z) {
                    obj2 = ((z) obj2).f9396u;
                }
                d0Var.f9313a = jT + 1;
                Object obj3 = obj2;
                eVarArrW = w(j5);
                obj = obj3;
            }
        }
        for (c7.e eVar : eVarArrW) {
            if (eVar != null) {
                eVar.resumeWith(y6.l.f10897a);
            }
        }
        return obj;
    }

    public final void v(long j5, long j9, long j10, long j11) {
        long jMin = Math.min(j9, j5);
        for (long jQ = q(); jQ < jMin; jQ++) {
            Object[] objArr = this.z;
            v4.d.j(objArr);
            c0.c(objArr, jQ, null);
        }
        this.A = j5;
        this.B = j9;
        this.C = (int) (j10 - jMin);
        this.D = (int) (j11 - j10);
    }

    public final c7.e[] w(long j5) {
        long j9;
        long j10;
        c7.e[] eVarArr;
        long j11;
        w7.d[] dVarArr;
        long j12 = this.B;
        c7.e[] eVarArr2 = w7.c.f10452a;
        if (j5 > j12) {
            return eVarArr2;
        }
        long jQ = q();
        long j13 = ((long) this.C) + jQ;
        int i9 = this.f9301x;
        if (i9 == 0 && this.D > 0) {
            j13++;
        }
        if (this.f10449t != 0 && (dVarArr = this.f10448s) != null) {
            for (w7.d dVar : dVarArr) {
                if (dVar != null) {
                    long j14 = ((d0) dVar).f9313a;
                    if (j14 >= 0 && j14 < j13) {
                        j13 = j14;
                    }
                }
            }
        }
        if (j13 <= this.B) {
            return eVarArr2;
        }
        long jQ2 = q() + ((long) this.C);
        int iMin = this.f10449t > 0 ? Math.min(this.D, i9 - ((int) (jQ2 - j13))) : this.D;
        long j15 = ((long) this.D) + jQ2;
        androidx.emoji2.text.r rVar = c0.f9307a;
        if (iMin > 0) {
            c7.e[] eVarArr3 = new c7.e[iMin];
            Object[] objArr = this.z;
            v4.d.j(objArr);
            long j16 = jQ2;
            int i10 = 0;
            while (true) {
                if (jQ2 >= j15) {
                    j9 = j13;
                    j10 = j15;
                    break;
                }
                j9 = j13;
                Object obj = objArr[((int) jQ2) & (objArr.length - 1)];
                if (obj != rVar) {
                    v4.d.k(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    z zVar = (z) obj;
                    int i11 = i10 + 1;
                    j10 = j15;
                    eVarArr3[i10] = zVar.f9397v;
                    c0.c(objArr, jQ2, rVar);
                    c0.c(objArr, j16, zVar.f9396u);
                    j11 = 1;
                    j16++;
                    if (i11 >= iMin) {
                        break;
                    }
                    i10 = i11;
                } else {
                    j10 = j15;
                    j11 = 1;
                }
                jQ2 += j11;
                j13 = j9;
                j15 = j10;
            }
            eVarArr = eVarArr3;
            jQ2 = j16;
        } else {
            j9 = j13;
            j10 = j15;
            eVarArr = eVarArr2;
        }
        int i12 = (int) (jQ2 - jQ);
        long j17 = this.f10449t == 0 ? jQ2 : j9;
        long jMax = Math.max(this.A, jQ2 - ((long) Math.min(this.f9300w, i12)));
        if (i9 == 0 && jMax < j10) {
            Object[] objArr2 = this.z;
            v4.d.j(objArr2);
            if (v4.d.c(objArr2[((int) jMax) & (objArr2.length - 1)], rVar)) {
                jQ2++;
                jMax++;
            }
        }
        v(jMax, j17, jQ2, j10);
        l();
        return (eVarArr.length == 0) ^ true ? p(eVarArr) : eVarArr;
    }
}
