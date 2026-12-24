package a2;

import b2.n;
import b2.o;
import b2.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f extends m {
    public c[] A0;
    public c[] B0;
    public int C0;
    public boolean D0;
    public boolean E0;
    public WeakReference F0;
    public WeakReference G0;
    public WeakReference H0;
    public WeakReference I0;
    public final HashSet J0;
    public final b2.b K0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final d.e f207q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final b2.e f208r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f209s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public n f210t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f211u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final y1.d f212v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f213w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f214x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f215y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f216z0;

    public f() {
        this.f254p0 = new ArrayList();
        this.f207q0 = new d.e(this);
        b2.e eVar = new b2.e();
        eVar.f2260b = true;
        eVar.f2261c = true;
        eVar.f2263e = new ArrayList();
        new ArrayList();
        eVar.f2264f = null;
        eVar.f2265g = new b2.b();
        eVar.f2266h = new ArrayList();
        eVar.f2259a = this;
        eVar.f2262d = this;
        this.f208r0 = eVar;
        this.f210t0 = null;
        this.f211u0 = false;
        this.f212v0 = new y1.d();
        this.f215y0 = 0;
        this.f216z0 = 0;
        this.A0 = new c[4];
        this.B0 = new c[4];
        this.C0 = 257;
        this.D0 = false;
        this.E0 = false;
        this.F0 = null;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = new HashSet();
        this.K0 = new b2.b();
    }

    public static void R(e eVar, n nVar, b2.b bVar) {
        int i9;
        int i10;
        if (nVar == null) {
            return;
        }
        if (eVar.f178f0 == 8 || (eVar instanceof i) || (eVar instanceof b)) {
            bVar.f2251e = 0;
            bVar.f2252f = 0;
            return;
        }
        int[] iArr = eVar.f196o0;
        bVar.f2247a = iArr[0];
        bVar.f2248b = iArr[1];
        bVar.f2249c = eVar.o();
        bVar.f2250d = eVar.l();
        bVar.f2255i = false;
        bVar.f2256j = 0;
        boolean z = bVar.f2247a == 3;
        boolean z8 = bVar.f2248b == 3;
        boolean z9 = z && eVar.V > 0.0f;
        boolean z10 = z8 && eVar.V > 0.0f;
        if (z && eVar.r(0) && eVar.f198q == 0 && !z9) {
            bVar.f2247a = 2;
            if (z8 && eVar.f199r == 0) {
                bVar.f2247a = 1;
            }
            z = false;
        }
        if (z8 && eVar.r(1) && eVar.f199r == 0 && !z10) {
            bVar.f2248b = 2;
            if (z && eVar.f198q == 0) {
                bVar.f2248b = 1;
            }
            z8 = false;
        }
        if (eVar.y()) {
            bVar.f2247a = 1;
            z = false;
        }
        if (eVar.z()) {
            bVar.f2248b = 1;
            z8 = false;
        }
        int[] iArr2 = eVar.f200s;
        if (z9) {
            if (iArr2[0] == 4) {
                bVar.f2247a = 1;
            } else if (!z8) {
                if (bVar.f2248b == 1) {
                    i10 = bVar.f2250d;
                } else {
                    bVar.f2247a = 2;
                    nVar.b(eVar, bVar);
                    i10 = bVar.f2252f;
                }
                bVar.f2247a = 1;
                bVar.f2249c = (int) (eVar.V * i10);
            }
        }
        if (z10) {
            if (iArr2[1] == 4) {
                bVar.f2248b = 1;
            } else if (!z) {
                if (bVar.f2247a == 1) {
                    i9 = bVar.f2249c;
                } else {
                    bVar.f2248b = 2;
                    nVar.b(eVar, bVar);
                    i9 = bVar.f2251e;
                }
                bVar.f2248b = 1;
                bVar.f2250d = eVar.W == -1 ? (int) (i9 / eVar.V) : (int) (eVar.V * i9);
            }
        }
        nVar.b(eVar, bVar);
        eVar.K(bVar.f2251e);
        eVar.H(bVar.f2252f);
        eVar.D = bVar.f2254h;
        eVar.E(bVar.f2253g);
        bVar.f2256j = 0;
    }

    @Override // a2.m, a2.e
    public final void A() {
        this.f212v0.t();
        this.f213w0 = 0;
        this.f214x0 = 0;
        super.A();
    }

    @Override // a2.e
    public final void L(boolean z, boolean z8) {
        super.L(z, z8);
        int size = this.f254p0.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((e) this.f254p0.get(i9)).L(z, z8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:349:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:352:0x05df  */
    /* JADX WARN: Code duplicated, block: B:360:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:361:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:367:0x0612  */
    /* JADX WARN: Code duplicated, block: B:373:0x062b  */
    /* JADX WARN: Code duplicated, block: B:376:0x0631  */
    /* JADX WARN: Code duplicated, block: B:378:0x0639 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:380:0x0642  */
    /* JADX WARN: Code duplicated, block: B:381:0x0647  */
    /* JADX WARN: Code duplicated, block: B:386:0x0655  */
    /* JADX WARN: Code duplicated, block: B:390:0x0660  */
    /* JADX WARN: Code duplicated, block: B:393:0x066b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:395:0x0671  */
    /* JADX WARN: Code duplicated, block: B:398:0x0679  */
    /* JADX WARN: Code duplicated, block: B:402:0x0680  */
    /* JADX WARN: Code duplicated, block: B:405:0x068a  */
    /* JADX WARN: Code duplicated, block: B:407:0x0696  */
    /* JADX WARN: Code duplicated, block: B:411:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:414:0x06b8 A[Catch: Exception -> 0x06c6, LOOP:12: B:413:0x06b6->B:414:0x06b8, LOOP_END, TryCatch #7 {Exception -> 0x06c6, blocks: (B:412:0x06aa, B:414:0x06b8, B:418:0x06cd), top: B:556:0x06aa }] */
    /* JADX WARN: Code duplicated, block: B:423:0x06da A[Catch: Exception -> 0x0705, TRY_LEAVE, TryCatch #9 {Exception -> 0x0705, blocks: (B:421:0x06d4, B:423:0x06da), top: B:560:0x06d4 }] */
    /* JADX WARN: Code duplicated, block: B:435:0x0709  */
    /* JADX WARN: Code duplicated, block: B:438:0x070f A[Catch: Exception -> 0x06fb, TRY_ENTER, TryCatch #3 {Exception -> 0x06fb, blocks: (B:427:0x06f4, B:438:0x070f, B:440:0x0715, B:443:0x0735, B:445:0x073b, B:449:0x0753), top: B:548:0x06f4 }] */
    /* JADX WARN: Code duplicated, block: B:443:0x0735 A[Catch: Exception -> 0x06fb, TRY_ENTER, TryCatch #3 {Exception -> 0x06fb, blocks: (B:427:0x06f4, B:438:0x070f, B:440:0x0715, B:443:0x0735, B:445:0x073b, B:449:0x0753), top: B:548:0x06f4 }] */
    /* JADX WARN: Code duplicated, block: B:455:0x0762 A[Catch: Exception -> 0x078d, TryCatch #1 {Exception -> 0x078d, blocks: (B:436:0x070b, B:441:0x0731, B:453:0x075e, B:455:0x0762, B:457:0x0768), top: B:544:0x070b }] */
    /* JADX WARN: Code duplicated, block: B:471:0x0791  */
    /* JADX WARN: Code duplicated, block: B:473:0x0796 A[PHI: r21 r22 r24
      0x0796: PHI (r21v4 boolean) = (r21v10 boolean), (r21v19 boolean) binds: [B:477:0x07b3, B:472:0x0793] A[DONT_GENERATE, DONT_INLINE]
      0x0796: PHI (r22v3 java.lang.Object) = (r22v5 java.lang.Object), (r22v11 java.lang.Object) binds: [B:477:0x07b3, B:472:0x0793] A[DONT_GENERATE, DONT_INLINE]
      0x0796: PHI (r24v3 a2.d) = (r24v5 a2.d), (r24v12 a2.d) binds: [B:477:0x07b3, B:472:0x0793] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:481:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:483:0x07df  */
    /* JADX WARN: Code duplicated, block: B:485:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:488:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:490:0x07f6 A[LOOP:13: B:489:0x07f4->B:490:0x07f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:494:0x0809 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:509:0x086f  */
    /* JADX WARN: Code duplicated, block: B:512:0x0881  */
    /* JADX WARN: Code duplicated, block: B:513:0x088c  */
    /* JADX WARN: Code duplicated, block: B:516:0x089f  */
    /* JADX WARN: Code duplicated, block: B:517:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:519:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:521:0x08b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:527:0x08c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:532:0x08de  */
    /* JADX WARN: Code duplicated, block: B:534:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:535:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:539:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:560:0x06d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x069b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0123  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v17 */
    @Override // a2.m
    public final void N() {
        int iL;
        Object[] objArr;
        Object obj;
        int i9;
        int i10;
        int i11;
        d dVar;
        y1.d dVar2;
        int i12;
        boolean z;
        boolean z8;
        char c9;
        boolean z9;
        int i13;
        int i14;
        boolean z10;
        int i15;
        boolean z11;
        boolean z12;
        int i16;
        boolean z13;
        boolean zS;
        int size;
        int i17;
        boolean z14;
        e eVar;
        boolean z15;
        int iMax;
        ?? r8;
        boolean z16;
        int iMax2;
        boolean z17;
        int i18;
        int i19;
        int i20;
        WeakReference weakReference;
        d dVar3;
        WeakReference weakReference2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        Object obj2;
        e eVar2;
        int i21;
        int i22;
        int i23;
        char c10;
        o oVar;
        o oVar2;
        int i24;
        int iO;
        int i25;
        int iB;
        o oVar3;
        o oVar4;
        Object obj3;
        int i26;
        int[] iArr;
        boolean[] zArr = l.f253a;
        this.X = 0;
        this.Y = 0;
        this.D0 = false;
        this.E0 = false;
        int size2 = this.f254p0.size();
        int iMax3 = Math.max(0, o());
        int iMax4 = Math.max(0, l());
        int[] iArr2 = this.f196o0;
        int i27 = iArr2[1];
        int i28 = iArr2[0];
        int i29 = this.f209s0;
        d dVar4 = this.I;
        d dVar5 = this.H;
        if (i29 == 0 && l.b(this.C0, 1)) {
            n nVar = this.f210t0;
            int i30 = iArr2[0];
            int i31 = iArr2[1];
            C();
            ArrayList arrayList = this.f254p0;
            int size3 = arrayList.size();
            for (int i32 = 0; i32 < size3; i32++) {
                ((e) arrayList.get(i32)).C();
            }
            boolean z18 = this.f211u0;
            if (i30 == 1) {
                F(0, o());
            } else {
                dVar5.l(0);
                this.X = 0;
            }
            int i33 = 0;
            boolean z19 = false;
            boolean z20 = false;
            while (i33 < size3) {
                d dVar6 = dVar5;
                e eVar3 = (e) arrayList.get(i33);
                int i34 = iMax4;
                if (eVar3 instanceof i) {
                    i iVar = (i) eVar3;
                    iArr = iArr2;
                    if (iVar.f249t0 == 1) {
                        int iO2 = iVar.f246q0;
                        if (iO2 == -1) {
                            if (iVar.f247r0 != -1 && y()) {
                                iO2 = o() - iVar.f247r0;
                            } else if (y()) {
                                iO2 = (int) ((iVar.f245p0 * o()) + 0.5f);
                            }
                            iVar.N(iO2);
                        } else {
                            iVar.N(iO2);
                        }
                        z19 = true;
                    }
                } else {
                    iArr = iArr2;
                    if ((eVar3 instanceof b) && ((b) eVar3).P() == 0) {
                        z20 = true;
                    }
                }
                i33++;
                iMax4 = i34;
                dVar5 = dVar6;
                iArr2 = iArr;
            }
            iL = iMax4;
            objArr = iArr2;
            obj = dVar5;
            if (z19) {
                for (int i35 = 0; i35 < size3; i35++) {
                    e eVar4 = (e) arrayList.get(i35);
                    if (eVar4 instanceof i) {
                        i iVar2 = (i) eVar4;
                        if (iVar2.f249t0 == 1) {
                            b2.h.b(0, iVar2, nVar, z18);
                        }
                    }
                }
            }
            b2.h.b(0, this, nVar, z18);
            if (z20) {
                for (int i36 = 0; i36 < size3; i36++) {
                    e eVar5 = (e) arrayList.get(i36);
                    if (eVar5 instanceof b) {
                        b bVar = (b) eVar5;
                        if (bVar.P() == 0 && bVar.O()) {
                            b2.h.b(1, bVar, nVar, z18);
                        }
                    }
                }
            }
            if (i31 == 1) {
                G(0, l());
            } else {
                dVar4.l(0);
                this.Y = 0;
            }
            boolean z21 = false;
            boolean z22 = false;
            for (int i37 = 0; i37 < size3; i37++) {
                e eVar6 = (e) arrayList.get(i37);
                if (eVar6 instanceof i) {
                    i iVar3 = (i) eVar6;
                    if (iVar3.f249t0 == 0) {
                        int iL2 = iVar3.f246q0;
                        if (iL2 == -1) {
                            if (iVar3.f247r0 != -1 && z()) {
                                iL2 = l() - iVar3.f247r0;
                            } else if (z()) {
                                iL2 = (int) ((iVar3.f245p0 * l()) + 0.5f);
                            }
                            iVar3.N(iL2);
                        } else {
                            iVar3.N(iL2);
                        }
                        z21 = true;
                    }
                } else if ((eVar6 instanceof b) && ((b) eVar6).P() == 1) {
                    z22 = true;
                }
            }
            if (z21) {
                for (int i38 = 0; i38 < size3; i38++) {
                    e eVar7 = (e) arrayList.get(i38);
                    if (eVar7 instanceof i) {
                        i iVar4 = (i) eVar7;
                        if (iVar4.f249t0 == 0) {
                            b2.h.g(1, iVar4, nVar);
                        }
                    }
                }
            }
            b2.h.g(0, this, nVar);
            if (z22) {
                for (int i39 = 0; i39 < size3; i39++) {
                    e eVar8 = (e) arrayList.get(i39);
                    if (eVar8 instanceof b) {
                        b bVar2 = (b) eVar8;
                        if (bVar2.P() == 1 && bVar2.O()) {
                            b2.h.g(1, bVar2, nVar);
                        }
                    }
                }
            }
            for (int i40 = 0; i40 < size3; i40++) {
                e eVar9 = (e) arrayList.get(i40);
                if (eVar9.x() && b2.h.a(eVar9)) {
                    R(eVar9, nVar, b2.h.f2280a);
                    if (!(eVar9 instanceof i)) {
                        i26 = 0;
                        b2.h.b(0, eVar9, nVar, z18);
                    } else if (((i) eVar9).f249t0 == 0) {
                        i26 = 0;
                    } else {
                        b2.h.b(0, eVar9, nVar, z18);
                    }
                    b2.h.g(i26, eVar9, nVar);
                }
            }
            for (int i41 = 0; i41 < size2; i41++) {
                e eVar10 = (e) this.f254p0.get(i41);
                if (eVar10.x() && !(eVar10 instanceof i) && !(eVar10 instanceof b) && !(eVar10 instanceof h) && !eVar10.E) {
                    int iK = eVar10.k(0);
                    int iK2 = eVar10.k(1);
                    if (iK != 3 || eVar10.f198q == 1 || iK2 != 3 || eVar10.f199r == 1) {
                        R(eVar10, this.f210t0, new b2.b());
                    }
                }
            }
        } else {
            iL = iMax4;
            objArr = iArr2;
            obj = dVar5;
        }
        y1.d dVar7 = this.f212v0;
        if (size2 <= 2 || !((i28 == 2 || i27 == 2) && l.b(this.C0, 1024))) {
            i9 = iMax3;
            i10 = size2;
            i11 = i27;
            dVar = dVar4;
            dVar2 = dVar7;
            i12 = i28;
        } else {
            n nVar2 = this.f210t0;
            ArrayList arrayList2 = this.f254p0;
            int size4 = arrayList2.size();
            int i42 = 0;
            while (true) {
                if (i42 < size4) {
                    e eVar11 = (e) arrayList2.get(i42);
                    char c11 = objArr[0];
                    char c12 = objArr[1];
                    int[] iArr3 = eVar11.f196o0;
                    dVar = dVar4;
                    if (a6.b.L(c11, c12, iArr3[0], iArr3[1]) && !(eVar11 instanceof h)) {
                        i42++;
                        dVar4 = dVar;
                    } else {
                        i21 = iMax3;
                        i10 = size2;
                        i22 = i27;
                        i23 = i28;
                        dVar2 = dVar7;
                    }
                } else {
                    dVar = dVar4;
                    int i43 = 0;
                    ArrayList arrayList3 = null;
                    ArrayList<k> arrayList4 = null;
                    ArrayList arrayList5 = null;
                    ArrayList<k> arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    while (i43 < size4) {
                        int i44 = size2;
                        e eVar12 = (e) arrayList2.get(i43);
                        int i45 = i27;
                        char c13 = objArr[0];
                        int i46 = iMax3;
                        char c14 = objArr[1];
                        int i47 = i28;
                        int[] iArr4 = eVar12.f196o0;
                        y1.d dVar8 = dVar7;
                        if (!a6.b.L(c13, c14, iArr4[0], iArr4[1])) {
                            R(eVar12, nVar2, this.K0);
                        }
                        boolean z23 = eVar12 instanceof i;
                        if (z23) {
                            i iVar5 = (i) eVar12;
                            if (iVar5.f249t0 == 0) {
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                }
                                arrayList5.add(iVar5);
                            }
                            if (iVar5.f249t0 == 1) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(iVar5);
                            }
                        }
                        if (eVar12 instanceof k) {
                            if (eVar12 instanceof b) {
                                b bVar3 = (b) eVar12;
                                if (bVar3.P() == 0) {
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                    }
                                    arrayList4.add(bVar3);
                                }
                                int iP = bVar3.P();
                                obj3 = bVar3;
                                if (iP == 1) {
                                    if (arrayList6 == null) {
                                        arrayList6 = new ArrayList();
                                        obj3 = bVar3;
                                    }
                                }
                            } else {
                                k kVar = (k) eVar12;
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList4.add(kVar);
                                obj3 = kVar;
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                    obj3 = kVar;
                                }
                            }
                            arrayList6.add(obj3);
                        }
                        if (eVar12.H.f163f == null && eVar12.J.f163f == null && !z23 && !(eVar12 instanceof b)) {
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                            }
                            arrayList7.add(eVar12);
                        }
                        if (eVar12.I.f163f == null && eVar12.K.f163f == null && eVar12.L.f163f == null && !z23 && !(eVar12 instanceof b)) {
                            if (arrayList8 == null) {
                                arrayList8 = new ArrayList();
                            }
                            arrayList8.add(eVar12);
                        }
                        i43++;
                        i27 = i45;
                        size2 = i44;
                        iMax3 = i46;
                        i28 = i47;
                        dVar7 = dVar8;
                    }
                    i21 = iMax3;
                    y1.d dVar9 = dVar7;
                    i10 = size2;
                    i22 = i27;
                    i23 = i28;
                    ArrayList<o> arrayList9 = new ArrayList();
                    if (arrayList3 != null) {
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            a6.b.p((i) it.next(), 0, arrayList9, null);
                        }
                    }
                    int i48 = 0;
                    o oVar5 = null;
                    if (arrayList4 != null) {
                        for (k kVar2 : arrayList4) {
                            o oVarP = a6.b.p(kVar2, i48, arrayList9, oVar5);
                            kVar2.N(i48, oVarP, arrayList9);
                            oVarP.a(arrayList9);
                            i48 = 0;
                            oVar5 = null;
                        }
                    }
                    HashSet hashSet = j(2).f158a;
                    if (hashSet != null) {
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            a6.b.p(((d) it2.next()).f161d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet2 = j(4).f158a;
                    if (hashSet2 != null) {
                        Iterator it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            a6.b.p(((d) it3.next()).f161d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet3 = j(7).f158a;
                    if (hashSet3 != null) {
                        Iterator it4 = hashSet3.iterator();
                        while (it4.hasNext()) {
                            a6.b.p(((d) it4.next()).f161d, 0, arrayList9, null);
                        }
                    }
                    o oVar6 = null;
                    if (arrayList7 != null) {
                        Iterator it5 = arrayList7.iterator();
                        while (it5.hasNext()) {
                            a6.b.p((e) it5.next(), 0, arrayList9, null);
                        }
                    }
                    if (arrayList5 != null) {
                        Iterator it6 = arrayList5.iterator();
                        while (it6.hasNext()) {
                            a6.b.p((i) it6.next(), 1, arrayList9, null);
                        }
                    }
                    int i49 = 1;
                    if (arrayList6 != null) {
                        for (k kVar3 : arrayList6) {
                            o oVarP2 = a6.b.p(kVar3, i49, arrayList9, oVar6);
                            kVar3.N(i49, oVarP2, arrayList9);
                            oVarP2.a(arrayList9);
                            i49 = 1;
                            oVar6 = null;
                        }
                    }
                    HashSet hashSet4 = j(3).f158a;
                    if (hashSet4 != null) {
                        Iterator it7 = hashSet4.iterator();
                        while (it7.hasNext()) {
                            a6.b.p(((d) it7.next()).f161d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet5 = j(6).f158a;
                    if (hashSet5 != null) {
                        Iterator it8 = hashSet5.iterator();
                        while (it8.hasNext()) {
                            a6.b.p(((d) it8.next()).f161d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet6 = j(5).f158a;
                    if (hashSet6 != null) {
                        Iterator it9 = hashSet6.iterator();
                        while (it9.hasNext()) {
                            a6.b.p(((d) it9.next()).f161d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet7 = j(7).f158a;
                    if (hashSet7 != null) {
                        Iterator it10 = hashSet7.iterator();
                        while (it10.hasNext()) {
                            a6.b.p(((d) it10.next()).f161d, 1, arrayList9, null);
                        }
                    }
                    if (arrayList8 != null) {
                        Iterator it11 = arrayList8.iterator();
                        while (it11.hasNext()) {
                            a6.b.p((e) it11.next(), 1, arrayList9, null);
                        }
                    }
                    for (int i50 = 0; i50 < size4; i50++) {
                        e eVar13 = (e) arrayList2.get(i50);
                        int[] iArr5 = eVar13.f196o0;
                        if (iArr5[0] == 3 && iArr5[1] == 3) {
                            int i51 = eVar13.f192m0;
                            int size5 = arrayList9.size();
                            int i52 = 0;
                            while (true) {
                                if (i52 >= size5) {
                                    oVar3 = null;
                                    break;
                                }
                                oVar3 = (o) arrayList9.get(i52);
                                if (i51 == oVar3.f2296b) {
                                    break;
                                } else {
                                    i52++;
                                }
                            }
                            int i53 = eVar13.f194n0;
                            int size6 = arrayList9.size();
                            int i54 = 0;
                            while (true) {
                                if (i54 >= size6) {
                                    oVar4 = null;
                                    break;
                                }
                                oVar4 = (o) arrayList9.get(i54);
                                if (i53 == oVar4.f2296b) {
                                    break;
                                } else {
                                    i54++;
                                }
                            }
                            if (oVar3 != null && oVar4 != null) {
                                oVar3.c(0, oVar4);
                                oVar4.f2297c = 2;
                                arrayList9.remove(oVar3);
                            }
                        }
                    }
                    if (arrayList9.size() > 1) {
                        if (objArr[0] == 2) {
                            int i55 = 0;
                            oVar = null;
                            for (o oVar7 : arrayList9) {
                                if (oVar7.f2297c != 1) {
                                    y1.d dVar10 = dVar9;
                                    int iB2 = oVar7.b(dVar10, 0);
                                    if (iB2 > i55) {
                                        oVar = oVar7;
                                        i55 = iB2;
                                    }
                                    dVar9 = dVar10;
                                }
                            }
                            dVar2 = dVar9;
                            c10 = 1;
                            if (oVar != null) {
                                I(1);
                                K(i55);
                            }
                            if (objArr[c10] == 2) {
                                i25 = 0;
                                oVar2 = null;
                                for (o oVar8 : arrayList9) {
                                    if (oVar8.f2297c != 0 && (iB = oVar8.b(dVar2, 1)) > i25) {
                                        oVar2 = oVar8;
                                        i25 = iB;
                                    }
                                }
                                if (oVar2 != null) {
                                    J(1);
                                    H(i25);
                                } else {
                                    oVar2 = null;
                                }
                            } else {
                                oVar2 = null;
                            }
                            if (oVar == null || oVar2 != null) {
                                i12 = i23;
                                if (i12 == 2) {
                                    i24 = i21;
                                    if (i24 < o() || i24 <= 0) {
                                        iO = o();
                                    } else {
                                        K(i24);
                                        this.D0 = true;
                                    }
                                    i11 = i22;
                                    if (i11 == 2) {
                                        iL = iL;
                                        if (iL < l() || iL <= 0) {
                                            iL = l();
                                        } else {
                                            H(iL);
                                            this.E0 = true;
                                        }
                                    } else {
                                        iL = iL;
                                    }
                                    i9 = iO;
                                    z = true;
                                } else {
                                    i24 = i21;
                                }
                                iO = i24;
                                i11 = i22;
                                if (i11 == 2) {
                                    iL = iL;
                                    if (iL < l()) {
                                        iL = l();
                                    } else {
                                        iL = l();
                                    }
                                } else {
                                    iL = iL;
                                }
                                i9 = iO;
                                z = true;
                            }
                            if (!S(64) || S(128)) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            dVar2.getClass();
                            dVar2.f10719g = false;
                            if (this.C0 == 0 && z8) {
                                c9 = 1;
                                dVar2.f10719g = true;
                            } else {
                                c9 = 1;
                            }
                            ArrayList arrayList10 = this.f254p0;
                            if (objArr[0] != 2 || objArr[c9] == 2) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            this.f215y0 = 0;
                            this.f216z0 = 0;
                            i13 = i10;
                            for (i14 = 0; i14 < i13; i14++) {
                                eVar2 = (e) this.f254p0.get(i14);
                                if (eVar2 instanceof m) {
                                    ((m) eVar2).N();
                                }
                            }
                            boolean zS2 = S(64);
                            z10 = z;
                            i15 = 0;
                            z11 = true;
                            while (z11) {
                                i16 = i15 + 1;
                                try {
                                    dVar2.t();
                                    this.f215y0 = 0;
                                    this.f216z0 = 0;
                                    h(dVar2);
                                    for (i20 = 0; i20 < i13; i20++) {
                                        ((e) this.f254p0.get(i20)).h(dVar2);
                                    }
                                    P(dVar2);
                                    try {
                                        weakReference = this.F0;
                                        if (weakReference != null) {
                                            try {
                                                if (weakReference.get() != null) {
                                                    d dVar11 = (d) this.F0.get();
                                                    dVar3 = dVar;
                                                    try {
                                                        y1.g gVarK = dVar2.k(dVar3);
                                                        y1.d dVar12 = this.f212v0;
                                                        z13 = z10;
                                                        dVar = dVar3;
                                                        try {
                                                            dVar12.f(dVar12.k(dVar11), gVarK, 0, 5);
                                                            this.F0 = null;
                                                        } catch (Exception e9) {
                                                            e = e9;
                                                            z11 = true;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            if (z11) {
                                                                zArr[2] = false;
                                                                zS = S(64);
                                                                M(dVar2, zS);
                                                                size = this.f254p0.size();
                                                                i17 = 0;
                                                                z14 = false;
                                                                while (i17 < size) {
                                                                    eVar = (e) this.f254p0.get(i17);
                                                                    eVar.M(dVar2, zS);
                                                                    boolean z24 = zS;
                                                                    int i56 = size;
                                                                    if (eVar.f181h == -1) {
                                                                        z14 = true;
                                                                    } else {
                                                                        z14 = true;
                                                                    }
                                                                    i17++;
                                                                    zS = z24;
                                                                    size = i56;
                                                                }
                                                            } else {
                                                                M(dVar2, zS2);
                                                                for (i19 = 0; i19 < i13; i19++) {
                                                                    ((e) this.f254p0.get(i19)).M(dVar2, zS2);
                                                                }
                                                                z14 = false;
                                                            }
                                                            if (z9) {
                                                                z15 = z9;
                                                            } else {
                                                                z15 = z9;
                                                            }
                                                            iMax = Math.max(this.f168a0, o());
                                                            if (iMax > o()) {
                                                                K(iMax);
                                                                r8 = 1;
                                                                objArr[0] = 1;
                                                                z14 = true;
                                                                z16 = true;
                                                            } else {
                                                                r8 = 1;
                                                                z16 = z13;
                                                            }
                                                            iMax2 = Math.max(this.f170b0, l());
                                                            if (iMax2 > l()) {
                                                                H(iMax2);
                                                                objArr[r8] = r8;
                                                                z17 = true;
                                                                z14 = true;
                                                            } else {
                                                                z17 = z16;
                                                            }
                                                            if (z17) {
                                                                if (objArr[0] == 2) {
                                                                    this.D0 = r8;
                                                                    objArr[0] = r8;
                                                                    K(i9);
                                                                    z17 = true;
                                                                    z14 = true;
                                                                }
                                                                if (objArr[r8] != 2) {
                                                                }
                                                                if (i16 > i18) {
                                                                    z11 = false;
                                                                } else {
                                                                    z11 = z14;
                                                                }
                                                                z10 = z17;
                                                                i15 = i16;
                                                                z9 = z15;
                                                            }
                                                            i18 = 8;
                                                            if (i16 > i18) {
                                                                z11 = false;
                                                            } else {
                                                                z11 = z14;
                                                            }
                                                            z10 = z17;
                                                            i15 = i16;
                                                            z9 = z15;
                                                        }
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        z13 = z10;
                                                        dVar = dVar3;
                                                    }
                                                } else {
                                                    z13 = z10;
                                                }
                                                try {
                                                    weakReference2 = this.H0;
                                                    if (weakReference2 != null && weakReference2.get() != null) {
                                                        d dVar13 = (d) this.H0.get();
                                                        y1.g gVarK2 = dVar2.k(this.K);
                                                        y1.d dVar14 = this.f212v0;
                                                        dVar14.f(gVarK2, dVar14.k(dVar13), 0, 5);
                                                        this.H0 = null;
                                                    }
                                                    weakReference3 = this.G0;
                                                    if (weakReference3 != null && weakReference3.get() != null) {
                                                        d dVar15 = (d) this.G0.get();
                                                        obj2 = obj;
                                                        try {
                                                            y1.g gVarK3 = dVar2.k(obj2);
                                                            y1.d dVar16 = this.f212v0;
                                                            obj = obj2;
                                                            dVar16.f(dVar16.k(dVar15), gVarK3, 0, 5);
                                                            this.G0 = null;
                                                        } catch (Exception e11) {
                                                            e = e11;
                                                            obj = obj2;
                                                            z11 = true;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            if (z11) {
                                                                M(dVar2, zS2);
                                                                while (i19 < i13) {
                                                                    ((e) this.f254p0.get(i19)).M(dVar2, zS2);
                                                                }
                                                                z14 = false;
                                                            }
                                                            if (z9) {
                                                                z15 = z9;
                                                            } else {
                                                                z15 = z9;
                                                            }
                                                            iMax = Math.max(this.f168a0, o());
                                                            if (iMax > o()) {
                                                                K(iMax);
                                                                r8 = 1;
                                                                objArr[0] = 1;
                                                                z14 = true;
                                                                z16 = true;
                                                            } else {
                                                                r8 = 1;
                                                                z16 = z13;
                                                            }
                                                            iMax2 = Math.max(this.f170b0, l());
                                                            if (iMax2 > l()) {
                                                                H(iMax2);
                                                                objArr[r8] = r8;
                                                                z17 = true;
                                                                z14 = true;
                                                            } else {
                                                                z17 = z16;
                                                            }
                                                            if (z17) {
                                                                if (objArr[0] == 2) {
                                                                    this.D0 = r8;
                                                                    objArr[0] = r8;
                                                                    K(i9);
                                                                    z17 = true;
                                                                    z14 = true;
                                                                }
                                                                if (objArr[r8] != 2) {
                                                                }
                                                                if (i16 > i18) {
                                                                    z11 = false;
                                                                } else {
                                                                    z11 = z14;
                                                                }
                                                                z10 = z17;
                                                                i15 = i16;
                                                                z9 = z15;
                                                            }
                                                            i18 = 8;
                                                            if (i16 > i18) {
                                                                z11 = false;
                                                            } else {
                                                                z11 = z14;
                                                            }
                                                            z10 = z17;
                                                            i15 = i16;
                                                            z9 = z15;
                                                        }
                                                    }
                                                    weakReference4 = this.I0;
                                                    if (weakReference4 == null && weakReference4.get() != null) {
                                                        d dVar17 = (d) this.I0.get();
                                                        y1.g gVarK4 = dVar2.k(this.J);
                                                        try {
                                                            y1.d dVar18 = this.f212v0;
                                                            try {
                                                                dVar18.f(gVarK4, dVar18.k(dVar17), 0, 5);
                                                                try {
                                                                    this.I0 = null;
                                                                } catch (Exception e12) {
                                                                    e = e12;
                                                                    z11 = true;
                                                                    e.printStackTrace();
                                                                    System.out.println("EXCEPTION : " + e);
                                                                    if (z11) {
                                                                        M(dVar2, zS2);
                                                                        while (i19 < i13) {
                                                                            ((e) this.f254p0.get(i19)).M(dVar2, zS2);
                                                                        }
                                                                        z14 = false;
                                                                    }
                                                                    if (z9) {
                                                                        z15 = z9;
                                                                    } else {
                                                                        z15 = z9;
                                                                    }
                                                                    iMax = Math.max(this.f168a0, o());
                                                                    if (iMax > o()) {
                                                                        K(iMax);
                                                                        r8 = 1;
                                                                        objArr[0] = 1;
                                                                        z14 = true;
                                                                        z16 = true;
                                                                    } else {
                                                                        r8 = 1;
                                                                        z16 = z13;
                                                                    }
                                                                    iMax2 = Math.max(this.f170b0, l());
                                                                    if (iMax2 > l()) {
                                                                        H(iMax2);
                                                                        objArr[r8] = r8;
                                                                        z17 = true;
                                                                        z14 = true;
                                                                    } else {
                                                                        z17 = z16;
                                                                    }
                                                                    if (z17) {
                                                                        if (objArr[0] == 2) {
                                                                            this.D0 = r8;
                                                                            objArr[0] = r8;
                                                                            K(i9);
                                                                            z17 = true;
                                                                            z14 = true;
                                                                        }
                                                                        if (objArr[r8] != 2) {
                                                                        }
                                                                        if (i16 > i18) {
                                                                            z11 = false;
                                                                        } else {
                                                                            z11 = z14;
                                                                        }
                                                                        z10 = z17;
                                                                        i15 = i16;
                                                                        z9 = z15;
                                                                    }
                                                                    i18 = 8;
                                                                    if (i16 > i18) {
                                                                        z11 = false;
                                                                    } else {
                                                                        z11 = z14;
                                                                    }
                                                                    z10 = z17;
                                                                    i15 = i16;
                                                                    z9 = z15;
                                                                }
                                                            } catch (Exception e13) {
                                                                e = e13;
                                                            }
                                                        } catch (Exception e14) {
                                                            e = e14;
                                                            z11 = true;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            if (z11) {
                                                                zArr[2] = false;
                                                                zS = S(64);
                                                                M(dVar2, zS);
                                                                size = this.f254p0.size();
                                                                i17 = 0;
                                                                z14 = false;
                                                                while (i17 < size) {
                                                                    eVar = (e) this.f254p0.get(i17);
                                                                    eVar.M(dVar2, zS);
                                                                    boolean z25 = zS;
                                                                    int i57 = size;
                                                                    if (eVar.f181h == -1) {
                                                                        z14 = true;
                                                                    } else {
                                                                        z14 = true;
                                                                    }
                                                                    i17++;
                                                                    zS = z25;
                                                                    size = i57;
                                                                }
                                                            } else {
                                                                M(dVar2, zS2);
                                                                while (i19 < i13) {
                                                                    ((e) this.f254p0.get(i19)).M(dVar2, zS2);
                                                                }
                                                                z14 = false;
                                                            }
                                                            if (z9) {
                                                                z15 = z9;
                                                            } else {
                                                                z15 = z9;
                                                            }
                                                            iMax = Math.max(this.f168a0, o());
                                                            if (iMax > o()) {
                                                                K(iMax);
                                                                r8 = 1;
                                                                objArr[0] = 1;
                                                                z14 = true;
                                                                z16 = true;
                                                            } else {
                                                                r8 = 1;
                                                                z16 = z13;
                                                            }
                                                            iMax2 = Math.max(this.f170b0, l());
                                                            if (iMax2 > l()) {
                                                                H(iMax2);
                                                                objArr[r8] = r8;
                                                                z17 = true;
                                                                z14 = true;
                                                            } else {
                                                                z17 = z16;
                                                            }
                                                            if (z17) {
                                                                if (objArr[0] == 2) {
                                                                    this.D0 = r8;
                                                                    objArr[0] = r8;
                                                                    K(i9);
                                                                    z17 = true;
                                                                    z14 = true;
                                                                }
                                                                if (objArr[r8] != 2) {
                                                                }
                                                                if (i16 > i18) {
                                                                    z11 = false;
                                                                } else {
                                                                    z11 = z14;
                                                                }
                                                                z10 = z17;
                                                                i15 = i16;
                                                                z9 = z15;
                                                            }
                                                            i18 = 8;
                                                            if (i16 > i18) {
                                                                z11 = false;
                                                            } else {
                                                                z11 = z14;
                                                            }
                                                            z10 = z17;
                                                            i15 = i16;
                                                            z9 = z15;
                                                        }
                                                    }
                                                    dVar2.p();
                                                } catch (Exception e15) {
                                                    e = e15;
                                                }
                                            } catch (Exception e16) {
                                                e = e16;
                                                z13 = z10;
                                            }
                                            zArr[2] = false;
                                            zS = S(64);
                                            M(dVar2, zS);
                                            size = this.f254p0.size();
                                            i17 = 0;
                                            z14 = false;
                                            while (i17 < size) {
                                                eVar = (e) this.f254p0.get(i17);
                                                eVar.M(dVar2, zS);
                                                boolean z26 = zS;
                                                int i58 = size;
                                                if (eVar.f181h == -1 || eVar.f183i != -1) {
                                                    z14 = true;
                                                }
                                                i17++;
                                                zS = z26;
                                                size = i58;
                                            }
                                        } else {
                                            z13 = z10;
                                            weakReference2 = this.H0;
                                            if (weakReference2 != null) {
                                                d dVar19 = (d) this.H0.get();
                                                y1.g gVarK5 = dVar2.k(this.K);
                                                y1.d dVar110 = this.f212v0;
                                                dVar110.f(gVarK5, dVar110.k(dVar19), 0, 5);
                                                this.H0 = null;
                                            }
                                            weakReference3 = this.G0;
                                            if (weakReference3 != null) {
                                                d dVar111 = (d) this.G0.get();
                                                obj2 = obj;
                                                y1.g gVarK6 = dVar2.k(obj2);
                                                y1.d dVar112 = this.f212v0;
                                                obj = obj2;
                                                dVar112.f(dVar112.k(dVar111), gVarK6, 0, 5);
                                                this.G0 = null;
                                            }
                                            weakReference4 = this.I0;
                                            if (weakReference4 == null) {
                                            }
                                            dVar2.p();
                                            zArr[2] = false;
                                            zS = S(64);
                                            M(dVar2, zS);
                                            size = this.f254p0.size();
                                            i17 = 0;
                                            z14 = false;
                                            while (i17 < size) {
                                                eVar = (e) this.f254p0.get(i17);
                                                eVar.M(dVar2, zS);
                                                boolean z27 = zS;
                                                int i59 = size;
                                                if (eVar.f181h == -1) {
                                                    z14 = true;
                                                } else {
                                                    z14 = true;
                                                }
                                                i17++;
                                                zS = z27;
                                                size = i59;
                                            }
                                        }
                                    } catch (Exception e17) {
                                        e = e17;
                                        z13 = z10;
                                    }
                                } catch (Exception e18) {
                                    e = e18;
                                    z13 = z10;
                                }
                                if (z9 || i16 >= 8 || !zArr[2]) {
                                    z15 = z9;
                                } else {
                                    int i60 = 0;
                                    int iMax5 = 0;
                                    int iMax6 = 0;
                                    while (i60 < i13) {
                                        e eVar14 = (e) this.f254p0.get(i60);
                                        iMax6 = Math.max(iMax6, eVar14.o() + eVar14.X);
                                        iMax5 = Math.max(iMax5, eVar14.l() + eVar14.Y);
                                        i60++;
                                        z9 = z9;
                                    }
                                    z15 = z9;
                                    int iMax7 = Math.max(this.f168a0, iMax6);
                                    int iMax8 = Math.max(this.f170b0, iMax5);
                                    if (i12 == 2 && o() < iMax7) {
                                        K(iMax7);
                                        objArr[0] = 2;
                                        z14 = true;
                                        z13 = true;
                                    }
                                    if (i11 == 2 && l() < iMax8) {
                                        H(iMax8);
                                        objArr[1] = 2;
                                        z14 = true;
                                        z13 = true;
                                    }
                                }
                                iMax = Math.max(this.f168a0, o());
                                if (iMax > o()) {
                                    K(iMax);
                                    r8 = 1;
                                    objArr[0] = 1;
                                    z14 = true;
                                    z16 = true;
                                } else {
                                    r8 = 1;
                                    z16 = z13;
                                }
                                iMax2 = Math.max(this.f170b0, l());
                                if (iMax2 > l()) {
                                    H(iMax2);
                                    objArr[r8] = r8;
                                    z17 = true;
                                    z14 = true;
                                } else {
                                    z17 = z16;
                                }
                                if (z17) {
                                    if (objArr[0] == 2 && i9 > 0 && o() > i9) {
                                        this.D0 = r8;
                                        objArr[0] = r8;
                                        K(i9);
                                        z17 = true;
                                        z14 = true;
                                    }
                                    if (objArr[r8] != 2 && iL > 0 && l() > iL) {
                                        this.E0 = r8;
                                        objArr[r8] = r8;
                                        H(iL);
                                        z17 = true;
                                        i18 = 8;
                                        z14 = true;
                                    }
                                    if (i16 > i18) {
                                        z11 = false;
                                    } else {
                                        z11 = z14;
                                    }
                                    z10 = z17;
                                    i15 = i16;
                                    z9 = z15;
                                }
                                i18 = 8;
                                if (i16 > i18) {
                                    z11 = false;
                                } else {
                                    z11 = z14;
                                }
                                z10 = z17;
                                i15 = i16;
                                z9 = z15;
                            }
                            z12 = z10;
                            this.f254p0 = arrayList10;
                            if (z12) {
                                objArr[0] = i12;
                                objArr[1] = i11;
                            }
                            D(dVar2.f10724l);
                        }
                        dVar2 = dVar9;
                        c10 = 1;
                        oVar = null;
                        if (objArr[c10] == 2) {
                            i25 = 0;
                            oVar2 = null;
                            while (r0.hasNext()) {
                                if (oVar8.f2297c != 0) {
                                    oVar2 = oVar8;
                                    i25 = iB;
                                }
                            }
                            if (oVar2 != null) {
                                J(1);
                                H(i25);
                            } else {
                                oVar2 = null;
                            }
                        } else {
                            oVar2 = null;
                        }
                        if (oVar == null) {
                        }
                        i12 = i23;
                        if (i12 == 2) {
                            i24 = i21;
                            if (i24 < o()) {
                            }
                            iO = o();
                            i11 = i22;
                            if (i11 == 2) {
                                iL = iL;
                                if (iL < l()) {
                                    iL = l();
                                } else {
                                    iL = l();
                                }
                            } else {
                                iL = iL;
                            }
                            i9 = iO;
                            z = true;
                            if (S(64)) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            dVar2.getClass();
                            dVar2.f10719g = false;
                            if (this.C0 == 0) {
                                c9 = 1;
                            } else {
                                c9 = 1;
                            }
                            ArrayList arrayList11 = this.f254p0;
                            if (objArr[0] != 2) {
                                z9 = true;
                            } else {
                                z9 = true;
                            }
                            this.f215y0 = 0;
                            this.f216z0 = 0;
                            i13 = i10;
                            while (i14 < i13) {
                                eVar2 = (e) this.f254p0.get(i14);
                                if (eVar2 instanceof m) {
                                    ((m) eVar2).N();
                                }
                            }
                            boolean zS3 = S(64);
                            z10 = z;
                            i15 = 0;
                            z11 = true;
                            while (z11) {
                                i16 = i15 + 1;
                                dVar2.t();
                                this.f215y0 = 0;
                                this.f216z0 = 0;
                                h(dVar2);
                                while (i20 < i13) {
                                    ((e) this.f254p0.get(i20)).h(dVar2);
                                }
                                P(dVar2);
                                weakReference = this.F0;
                                if (weakReference != null) {
                                    if (weakReference.get() != null) {
                                        d dVar113 = (d) this.F0.get();
                                        dVar3 = dVar;
                                        y1.g gVarK7 = dVar2.k(dVar3);
                                        y1.d dVar114 = this.f212v0;
                                        z13 = z10;
                                        dVar = dVar3;
                                        dVar114.f(dVar114.k(dVar113), gVarK7, 0, 5);
                                        this.F0 = null;
                                    } else {
                                        z13 = z10;
                                    }
                                    weakReference2 = this.H0;
                                    if (weakReference2 != null) {
                                        d dVar115 = (d) this.H0.get();
                                        y1.g gVarK8 = dVar2.k(this.K);
                                        y1.d dVar116 = this.f212v0;
                                        dVar116.f(gVarK8, dVar116.k(dVar115), 0, 5);
                                        this.H0 = null;
                                    }
                                    weakReference3 = this.G0;
                                    if (weakReference3 != null) {
                                        d dVar117 = (d) this.G0.get();
                                        obj2 = obj;
                                        y1.g gVarK9 = dVar2.k(obj2);
                                        y1.d dVar118 = this.f212v0;
                                        obj = obj2;
                                        dVar118.f(dVar118.k(dVar117), gVarK9, 0, 5);
                                        this.G0 = null;
                                    }
                                    weakReference4 = this.I0;
                                    if (weakReference4 == null) {
                                    }
                                    dVar2.p();
                                    zArr[2] = false;
                                    zS = S(64);
                                    M(dVar2, zS);
                                    size = this.f254p0.size();
                                    i17 = 0;
                                    z14 = false;
                                    while (i17 < size) {
                                        eVar = (e) this.f254p0.get(i17);
                                        eVar.M(dVar2, zS);
                                        boolean z28 = zS;
                                        int i510 = size;
                                        if (eVar.f181h == -1) {
                                            z14 = true;
                                        } else {
                                            z14 = true;
                                        }
                                        i17++;
                                        zS = z28;
                                        size = i510;
                                    }
                                } else {
                                    z13 = z10;
                                    weakReference2 = this.H0;
                                    if (weakReference2 != null) {
                                        d dVar119 = (d) this.H0.get();
                                        y1.g gVarK10 = dVar2.k(this.K);
                                        y1.d dVar1110 = this.f212v0;
                                        dVar1110.f(gVarK10, dVar1110.k(dVar119), 0, 5);
                                        this.H0 = null;
                                    }
                                    weakReference3 = this.G0;
                                    if (weakReference3 != null) {
                                        d dVar1111 = (d) this.G0.get();
                                        obj2 = obj;
                                        y1.g gVarK11 = dVar2.k(obj2);
                                        y1.d dVar1112 = this.f212v0;
                                        obj = obj2;
                                        dVar1112.f(dVar1112.k(dVar1111), gVarK11, 0, 5);
                                        this.G0 = null;
                                    }
                                    weakReference4 = this.I0;
                                    if (weakReference4 == null) {
                                    }
                                    dVar2.p();
                                    zArr[2] = false;
                                    zS = S(64);
                                    M(dVar2, zS);
                                    size = this.f254p0.size();
                                    i17 = 0;
                                    z14 = false;
                                    while (i17 < size) {
                                        eVar = (e) this.f254p0.get(i17);
                                        eVar.M(dVar2, zS);
                                        boolean z29 = zS;
                                        int i511 = size;
                                        if (eVar.f181h == -1) {
                                            z14 = true;
                                        } else {
                                            z14 = true;
                                        }
                                        i17++;
                                        zS = z29;
                                        size = i511;
                                    }
                                }
                                if (z9) {
                                    z15 = z9;
                                } else {
                                    z15 = z9;
                                }
                                iMax = Math.max(this.f168a0, o());
                                if (iMax > o()) {
                                    K(iMax);
                                    r8 = 1;
                                    objArr[0] = 1;
                                    z14 = true;
                                    z16 = true;
                                } else {
                                    r8 = 1;
                                    z16 = z13;
                                }
                                iMax2 = Math.max(this.f170b0, l());
                                if (iMax2 > l()) {
                                    H(iMax2);
                                    objArr[r8] = r8;
                                    z17 = true;
                                    z14 = true;
                                } else {
                                    z17 = z16;
                                }
                                if (z17) {
                                    if (objArr[0] == 2) {
                                        this.D0 = r8;
                                        objArr[0] = r8;
                                        K(i9);
                                        z17 = true;
                                        z14 = true;
                                    }
                                    if (objArr[r8] != 2) {
                                    }
                                    if (i16 > i18) {
                                        z11 = false;
                                    } else {
                                        z11 = z14;
                                    }
                                    z10 = z17;
                                    i15 = i16;
                                    z9 = z15;
                                }
                                i18 = 8;
                                if (i16 > i18) {
                                    z11 = false;
                                } else {
                                    z11 = z14;
                                }
                                z10 = z17;
                                i15 = i16;
                                z9 = z15;
                            }
                            z12 = z10;
                            this.f254p0 = arrayList11;
                            if (z12) {
                                objArr[0] = i12;
                                objArr[1] = i11;
                            }
                            D(dVar2.f10724l);
                        }
                        i24 = i21;
                        iO = i24;
                        i11 = i22;
                        if (i11 == 2) {
                            iL = iL;
                            if (iL < l()) {
                                iL = l();
                            } else {
                                iL = l();
                            }
                        } else {
                            iL = iL;
                        }
                        i9 = iO;
                        z = true;
                        if (S(64)) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        dVar2.getClass();
                        dVar2.f10719g = false;
                        if (this.C0 == 0) {
                            c9 = 1;
                        } else {
                            c9 = 1;
                        }
                        ArrayList arrayList12 = this.f254p0;
                        if (objArr[0] != 2) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        this.f215y0 = 0;
                        this.f216z0 = 0;
                        i13 = i10;
                        while (i14 < i13) {
                            eVar2 = (e) this.f254p0.get(i14);
                            if (eVar2 instanceof m) {
                                ((m) eVar2).N();
                            }
                        }
                        boolean zS4 = S(64);
                        z10 = z;
                        i15 = 0;
                        z11 = true;
                        while (z11) {
                            i16 = i15 + 1;
                            dVar2.t();
                            this.f215y0 = 0;
                            this.f216z0 = 0;
                            h(dVar2);
                            while (i20 < i13) {
                                ((e) this.f254p0.get(i20)).h(dVar2);
                            }
                            P(dVar2);
                            weakReference = this.F0;
                            if (weakReference != null) {
                                if (weakReference.get() != null) {
                                    d dVar1113 = (d) this.F0.get();
                                    dVar3 = dVar;
                                    y1.g gVarK12 = dVar2.k(dVar3);
                                    y1.d dVar1114 = this.f212v0;
                                    z13 = z10;
                                    dVar = dVar3;
                                    dVar1114.f(dVar1114.k(dVar1113), gVarK12, 0, 5);
                                    this.F0 = null;
                                } else {
                                    z13 = z10;
                                }
                                weakReference2 = this.H0;
                                if (weakReference2 != null) {
                                    d dVar1115 = (d) this.H0.get();
                                    y1.g gVarK13 = dVar2.k(this.K);
                                    y1.d dVar1116 = this.f212v0;
                                    dVar1116.f(gVarK13, dVar1116.k(dVar1115), 0, 5);
                                    this.H0 = null;
                                }
                                weakReference3 = this.G0;
                                if (weakReference3 != null) {
                                    d dVar1117 = (d) this.G0.get();
                                    obj2 = obj;
                                    y1.g gVarK14 = dVar2.k(obj2);
                                    y1.d dVar1118 = this.f212v0;
                                    obj = obj2;
                                    dVar1118.f(dVar1118.k(dVar1117), gVarK14, 0, 5);
                                    this.G0 = null;
                                }
                                weakReference4 = this.I0;
                                if (weakReference4 == null) {
                                }
                                dVar2.p();
                                zArr[2] = false;
                                zS = S(64);
                                M(dVar2, zS);
                                size = this.f254p0.size();
                                i17 = 0;
                                z14 = false;
                                while (i17 < size) {
                                    eVar = (e) this.f254p0.get(i17);
                                    eVar.M(dVar2, zS);
                                    boolean z210 = zS;
                                    int i512 = size;
                                    if (eVar.f181h == -1) {
                                        z14 = true;
                                    } else {
                                        z14 = true;
                                    }
                                    i17++;
                                    zS = z210;
                                    size = i512;
                                }
                            } else {
                                z13 = z10;
                                weakReference2 = this.H0;
                                if (weakReference2 != null) {
                                    d dVar1119 = (d) this.H0.get();
                                    y1.g gVarK15 = dVar2.k(this.K);
                                    y1.d dVar11110 = this.f212v0;
                                    dVar11110.f(gVarK15, dVar11110.k(dVar1119), 0, 5);
                                    this.H0 = null;
                                }
                                weakReference3 = this.G0;
                                if (weakReference3 != null) {
                                    d dVar11111 = (d) this.G0.get();
                                    obj2 = obj;
                                    y1.g gVarK16 = dVar2.k(obj2);
                                    y1.d dVar11112 = this.f212v0;
                                    obj = obj2;
                                    dVar11112.f(dVar11112.k(dVar11111), gVarK16, 0, 5);
                                    this.G0 = null;
                                }
                                weakReference4 = this.I0;
                                if (weakReference4 == null) {
                                }
                                dVar2.p();
                                zArr[2] = false;
                                zS = S(64);
                                M(dVar2, zS);
                                size = this.f254p0.size();
                                i17 = 0;
                                z14 = false;
                                while (i17 < size) {
                                    eVar = (e) this.f254p0.get(i17);
                                    eVar.M(dVar2, zS);
                                    boolean z211 = zS;
                                    int i513 = size;
                                    if (eVar.f181h == -1) {
                                        z14 = true;
                                    } else {
                                        z14 = true;
                                    }
                                    i17++;
                                    zS = z211;
                                    size = i513;
                                }
                            }
                            if (z9) {
                                z15 = z9;
                            } else {
                                z15 = z9;
                            }
                            iMax = Math.max(this.f168a0, o());
                            if (iMax > o()) {
                                K(iMax);
                                r8 = 1;
                                objArr[0] = 1;
                                z14 = true;
                                z16 = true;
                            } else {
                                r8 = 1;
                                z16 = z13;
                            }
                            iMax2 = Math.max(this.f170b0, l());
                            if (iMax2 > l()) {
                                H(iMax2);
                                objArr[r8] = r8;
                                z17 = true;
                                z14 = true;
                            } else {
                                z17 = z16;
                            }
                            if (z17) {
                                if (objArr[0] == 2) {
                                    this.D0 = r8;
                                    objArr[0] = r8;
                                    K(i9);
                                    z17 = true;
                                    z14 = true;
                                }
                                if (objArr[r8] != 2) {
                                }
                                if (i16 > i18) {
                                    z11 = false;
                                } else {
                                    z11 = z14;
                                }
                                z10 = z17;
                                i15 = i16;
                                z9 = z15;
                            }
                            i18 = 8;
                            if (i16 > i18) {
                                z11 = false;
                            } else {
                                z11 = z14;
                            }
                            z10 = z17;
                            i15 = i16;
                            z9 = z15;
                        }
                        z12 = z10;
                        this.f254p0 = arrayList12;
                        if (z12) {
                            objArr[0] = i12;
                            objArr[1] = i11;
                        }
                        D(dVar2.f10724l);
                    }
                    dVar2 = dVar9;
                }
                i11 = i22;
                i9 = i21;
                i12 = i23;
            }
        }
        z = false;
        if (S(64)) {
            z8 = true;
        } else {
            z8 = true;
        }
        dVar2.getClass();
        dVar2.f10719g = false;
        if (this.C0 == 0) {
            c9 = 1;
        } else {
            c9 = 1;
        }
        ArrayList arrayList13 = this.f254p0;
        if (objArr[0] != 2) {
            z9 = true;
        } else {
            z9 = true;
        }
        this.f215y0 = 0;
        this.f216z0 = 0;
        i13 = i10;
        while (i14 < i13) {
            eVar2 = (e) this.f254p0.get(i14);
            if (eVar2 instanceof m) {
                ((m) eVar2).N();
            }
        }
        boolean zS5 = S(64);
        z10 = z;
        i15 = 0;
        z11 = true;
        while (z11) {
            i16 = i15 + 1;
            dVar2.t();
            this.f215y0 = 0;
            this.f216z0 = 0;
            h(dVar2);
            while (i20 < i13) {
                ((e) this.f254p0.get(i20)).h(dVar2);
            }
            P(dVar2);
            weakReference = this.F0;
            if (weakReference != null) {
                if (weakReference.get() != null) {
                    d dVar11113 = (d) this.F0.get();
                    dVar3 = dVar;
                    y1.g gVarK17 = dVar2.k(dVar3);
                    y1.d dVar11114 = this.f212v0;
                    z13 = z10;
                    dVar = dVar3;
                    dVar11114.f(dVar11114.k(dVar11113), gVarK17, 0, 5);
                    this.F0 = null;
                } else {
                    z13 = z10;
                }
                weakReference2 = this.H0;
                if (weakReference2 != null) {
                    d dVar11115 = (d) this.H0.get();
                    y1.g gVarK18 = dVar2.k(this.K);
                    y1.d dVar11116 = this.f212v0;
                    dVar11116.f(gVarK18, dVar11116.k(dVar11115), 0, 5);
                    this.H0 = null;
                }
                weakReference3 = this.G0;
                if (weakReference3 != null) {
                    d dVar11117 = (d) this.G0.get();
                    obj2 = obj;
                    y1.g gVarK19 = dVar2.k(obj2);
                    y1.d dVar11118 = this.f212v0;
                    obj = obj2;
                    dVar11118.f(dVar11118.k(dVar11117), gVarK19, 0, 5);
                    this.G0 = null;
                }
                weakReference4 = this.I0;
                if (weakReference4 == null) {
                }
                dVar2.p();
                zArr[2] = false;
                zS = S(64);
                M(dVar2, zS);
                size = this.f254p0.size();
                i17 = 0;
                z14 = false;
                while (i17 < size) {
                    eVar = (e) this.f254p0.get(i17);
                    eVar.M(dVar2, zS);
                    boolean z212 = zS;
                    int i514 = size;
                    if (eVar.f181h == -1) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    i17++;
                    zS = z212;
                    size = i514;
                }
            } else {
                z13 = z10;
                weakReference2 = this.H0;
                if (weakReference2 != null) {
                    d dVar11119 = (d) this.H0.get();
                    y1.g gVarK110 = dVar2.k(this.K);
                    y1.d dVar111110 = this.f212v0;
                    dVar111110.f(gVarK110, dVar111110.k(dVar11119), 0, 5);
                    this.H0 = null;
                }
                weakReference3 = this.G0;
                if (weakReference3 != null) {
                    d dVar111111 = (d) this.G0.get();
                    obj2 = obj;
                    y1.g gVarK111 = dVar2.k(obj2);
                    y1.d dVar111112 = this.f212v0;
                    obj = obj2;
                    dVar111112.f(dVar111112.k(dVar111111), gVarK111, 0, 5);
                    this.G0 = null;
                }
                weakReference4 = this.I0;
                if (weakReference4 == null) {
                }
                dVar2.p();
                zArr[2] = false;
                zS = S(64);
                M(dVar2, zS);
                size = this.f254p0.size();
                i17 = 0;
                z14 = false;
                while (i17 < size) {
                    eVar = (e) this.f254p0.get(i17);
                    eVar.M(dVar2, zS);
                    boolean z213 = zS;
                    int i515 = size;
                    if (eVar.f181h == -1) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    i17++;
                    zS = z213;
                    size = i515;
                }
            }
            if (z9) {
                z15 = z9;
            } else {
                z15 = z9;
            }
            iMax = Math.max(this.f168a0, o());
            if (iMax > o()) {
                K(iMax);
                r8 = 1;
                objArr[0] = 1;
                z14 = true;
                z16 = true;
            } else {
                r8 = 1;
                z16 = z13;
            }
            iMax2 = Math.max(this.f170b0, l());
            if (iMax2 > l()) {
                H(iMax2);
                objArr[r8] = r8;
                z17 = true;
                z14 = true;
            } else {
                z17 = z16;
            }
            if (z17) {
                if (objArr[0] == 2) {
                    this.D0 = r8;
                    objArr[0] = r8;
                    K(i9);
                    z17 = true;
                    z14 = true;
                }
                if (objArr[r8] != 2) {
                }
                if (i16 > i18) {
                    z11 = false;
                } else {
                    z11 = z14;
                }
                z10 = z17;
                i15 = i16;
                z9 = z15;
            }
            i18 = 8;
            if (i16 > i18) {
                z11 = false;
            } else {
                z11 = z14;
            }
            z10 = z17;
            i15 = i16;
            z9 = z15;
        }
        z12 = z10;
        this.f254p0 = arrayList13;
        if (z12) {
            objArr[0] = i12;
            objArr[1] = i11;
        }
        D(dVar2.f10724l);
    }

    public final void O(int i9, e eVar) {
        if (i9 == 0) {
            int i10 = this.f215y0 + 1;
            c[] cVarArr = this.B0;
            if (i10 >= cVarArr.length) {
                this.B0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
            }
            c[] cVarArr2 = this.B0;
            int i11 = this.f215y0;
            cVarArr2[i11] = new c(eVar, 0, this.f211u0);
            this.f215y0 = i11 + 1;
            return;
        }
        if (i9 == 1) {
            int i12 = this.f216z0 + 1;
            c[] cVarArr3 = this.A0;
            if (i12 >= cVarArr3.length) {
                this.A0 = (c[]) Arrays.copyOf(cVarArr3, cVarArr3.length * 2);
            }
            c[] cVarArr4 = this.A0;
            int i13 = this.f216z0;
            cVarArr4[i13] = new c(eVar, 1, this.f211u0);
            this.f216z0 = i13 + 1;
        }
    }

    public final void P(y1.d dVar) {
        boolean zS = S(64);
        c(dVar, zS);
        int size = this.f254p0.size();
        boolean z = false;
        for (int i9 = 0; i9 < size; i9++) {
            e eVar = (e) this.f254p0.get(i9);
            boolean[] zArr = eVar.R;
            zArr[0] = false;
            zArr[1] = false;
            if (eVar instanceof b) {
                z = true;
            }
        }
        if (z) {
            for (int i10 = 0; i10 < size; i10++) {
                e eVar2 = (e) this.f254p0.get(i10);
                if (eVar2 instanceof b) {
                    b bVar = (b) eVar2;
                    for (int i11 = 0; i11 < bVar.f252q0; i11++) {
                        e eVar3 = bVar.f251p0[i11];
                        if (bVar.f138s0 || eVar3.d()) {
                            int i12 = bVar.f137r0;
                            if (i12 == 0 || i12 == 1) {
                                eVar3.R[0] = true;
                            } else if (i12 == 2 || i12 == 3) {
                                eVar3.R[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.J0;
        hashSet.clear();
        for (int i13 = 0; i13 < size; i13++) {
            e eVar4 = (e) this.f254p0.get(i13);
            eVar4.getClass();
            boolean z8 = eVar4 instanceof h;
            if (z8 || (eVar4 instanceof i)) {
                if (z8) {
                    hashSet.add(eVar4);
                } else {
                    eVar4.c(dVar, zS);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                h hVar = (h) ((e) it.next());
                for (int i14 = 0; i14 < hVar.f252q0; i14++) {
                    if (hashSet.contains(hVar.f251p0[i14])) {
                        hVar.c(dVar, zS);
                        hashSet.remove(hVar);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((e) it2.next()).c(dVar, zS);
                }
                hashSet.clear();
            }
        }
        if (y1.d.f10711p) {
            HashSet<e> hashSet2 = new HashSet();
            for (int i15 = 0; i15 < size; i15++) {
                e eVar5 = (e) this.f254p0.get(i15);
                eVar5.getClass();
                if (!(eVar5 instanceof h) && !(eVar5 instanceof i)) {
                    hashSet2.add(eVar5);
                }
            }
            b(this, dVar, hashSet2, this.f196o0[0] == 2 ? 0 : 1, false);
            for (e eVar6 : hashSet2) {
                l.a(this, dVar, eVar6);
                eVar6.c(dVar, zS);
            }
        } else {
            for (int i16 = 0; i16 < size; i16++) {
                e eVar7 = (e) this.f254p0.get(i16);
                if (eVar7 instanceof f) {
                    int[] iArr = eVar7.f196o0;
                    int i17 = iArr[0];
                    int i18 = iArr[1];
                    if (i17 == 2) {
                        eVar7.I(1);
                    }
                    if (i18 == 2) {
                        eVar7.J(1);
                    }
                    eVar7.c(dVar, zS);
                    if (i17 == 2) {
                        eVar7.I(i17);
                    }
                    if (i18 == 2) {
                        eVar7.J(i18);
                    }
                } else {
                    l.a(this, dVar, eVar7);
                    if (!(eVar7 instanceof h) && !(eVar7 instanceof i)) {
                        eVar7.c(dVar, zS);
                    }
                }
            }
        }
        if (this.f215y0 > 0) {
            s4.h.f(this, dVar, null, 0);
        }
        if (this.f216z0 > 0) {
            s4.h.f(this, dVar, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    public final boolean Q(int i9, boolean z) {
        boolean z8;
        b2.g gVar;
        int iL;
        boolean z9 = true;
        boolean z10 = z & true;
        b2.e eVar = this.f208r0;
        f fVar = eVar.f2259a;
        int iK = fVar.k(0);
        int iK2 = fVar.k(1);
        int iP = fVar.p();
        int iQ = fVar.q();
        ArrayList<p> arrayList = eVar.f2263e;
        if (z10 && (iK == 2 || iK2 == 2)) {
            for (p pVar : arrayList) {
                if (pVar.f2305f == i9 && !pVar.k()) {
                    z10 = false;
                    break;
                }
            }
            if (i9 == 0) {
                if (z10 && iK == 2) {
                    fVar.I(1);
                    fVar.K(eVar.d(fVar, 0));
                    gVar = fVar.f173d.f2304e;
                    iL = fVar.o();
                    gVar.d(iL);
                }
            } else if (z10 && iK2 == 2) {
                fVar.J(1);
                fVar.H(eVar.d(fVar, 1));
                gVar = fVar.f175e.f2304e;
                iL = fVar.l();
                gVar.d(iL);
            }
        }
        int[] iArr = fVar.f196o0;
        if (i9 == 0) {
            int i10 = iArr[0];
            if (i10 == 1 || i10 == 4) {
                int iO = fVar.o() + iP;
                fVar.f173d.f2308i.d(iO);
                fVar.f173d.f2304e.d(iO - iP);
                z8 = true;
            } else {
                z8 = false;
            }
        } else {
            int i11 = iArr[1];
            if (i11 == 1 || i11 == 4) {
                int iL2 = fVar.l() + iQ;
                fVar.f175e.f2308i.d(iL2);
                fVar.f175e.f2304e.d(iL2 - iQ);
                z8 = true;
            } else {
                z8 = false;
            }
        }
        eVar.g();
        for (p pVar2 : arrayList) {
            if (pVar2.f2305f == i9 && (pVar2.f2301b != fVar || pVar2.f2306g)) {
                pVar2.e();
            }
        }
        for (p pVar3 : arrayList) {
            if (pVar3.f2305f == i9 && (z8 || pVar3.f2301b != fVar)) {
                if (!pVar3.f2307h.f2276j || !pVar3.f2308i.f2276j || (!(pVar3 instanceof b2.c) && !pVar3.f2304e.f2276j)) {
                    z9 = false;
                    break;
                }
            }
        }
        fVar.I(iK);
        fVar.J(iK2);
        return z9;
    }

    public final boolean S(int i9) {
        return (this.C0 & i9) == i9;
    }
}
