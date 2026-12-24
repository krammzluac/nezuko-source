package a2;

import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public float A;
    public final int[] B;
    public float C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public final d H;
    public final d I;
    public final d J;
    public final d K;
    public final d L;
    public final d M;
    public final d N;
    public final d O;
    public final d[] P;
    public final ArrayList Q;
    public final boolean[] R;
    public e S;
    public int T;
    public int U;
    public float V;
    public int W;
    public int X;
    public int Y;
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f168a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b2.c f169b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f170b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b2.c f171c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f172c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f174d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Object f176e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f178f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public String f180g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f182h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f184i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f185j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final float[] f186j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f187k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final e[] f188k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f189l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final e[] f190l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f191m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f192m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f193n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f194n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f195o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final int[] f196o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f197p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f198q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f199r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f200s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f201t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f202u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f203v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f204w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f205x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f206y;
    public int z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f167a = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b2.k f173d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b2.m f175e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f177f = {true, true};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f179g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f181h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f183i = -1;

    public e() {
        new HashMap();
        this.f185j = false;
        this.f187k = false;
        this.f189l = false;
        this.f191m = false;
        this.f193n = -1;
        this.f195o = -1;
        this.f197p = 0;
        this.f198q = 0;
        this.f199r = 0;
        this.f200s = new int[2];
        this.f201t = 0;
        this.f202u = 0;
        this.f203v = 1.0f;
        this.f204w = 0;
        this.f205x = 0;
        this.f206y = 1.0f;
        this.z = -1;
        this.A = 1.0f;
        this.B = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.C = 0.0f;
        this.D = false;
        this.E = false;
        this.F = 0;
        this.G = 0;
        d dVar = new d(this, 2);
        this.H = dVar;
        d dVar2 = new d(this, 3);
        this.I = dVar2;
        d dVar3 = new d(this, 4);
        this.J = dVar3;
        d dVar4 = new d(this, 5);
        this.K = dVar4;
        d dVar5 = new d(this, 6);
        this.L = dVar5;
        d dVar6 = new d(this, 8);
        this.M = dVar6;
        d dVar7 = new d(this, 9);
        this.N = dVar7;
        d dVar8 = new d(this, 7);
        this.O = dVar8;
        this.P = new d[]{dVar, dVar3, dVar2, dVar4, dVar5, dVar8};
        ArrayList arrayList = new ArrayList();
        this.Q = arrayList;
        this.R = new boolean[2];
        this.f196o0 = new int[]{1, 1};
        this.S = null;
        this.T = 0;
        this.U = 0;
        this.V = 0.0f;
        this.W = -1;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.f172c0 = 0.5f;
        this.f174d0 = 0.5f;
        this.f178f0 = 0;
        this.f180g0 = null;
        this.f182h0 = 0;
        this.f184i0 = 0;
        this.f186j0 = new float[]{-1.0f, -1.0f};
        this.f188k0 = new e[]{null, null};
        this.f190l0 = new e[]{null, null};
        this.f192m0 = -1;
        this.f194n0 = -1;
        arrayList.add(dVar);
        arrayList.add(dVar2);
        arrayList.add(dVar3);
        arrayList.add(dVar4);
        arrayList.add(dVar6);
        arrayList.add(dVar7);
        arrayList.add(dVar8);
        arrayList.add(dVar5);
    }

    public void A() {
        this.H.j();
        this.I.j();
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.S = null;
        this.C = 0.0f;
        this.T = 0;
        this.U = 0;
        this.V = 0.0f;
        this.W = -1;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.f168a0 = 0;
        this.f170b0 = 0;
        this.f172c0 = 0.5f;
        this.f174d0 = 0.5f;
        int[] iArr = this.f196o0;
        iArr[0] = 1;
        iArr[1] = 1;
        this.f176e0 = null;
        this.f178f0 = 0;
        this.f182h0 = 0;
        this.f184i0 = 0;
        float[] fArr = this.f186j0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f193n = -1;
        this.f195o = -1;
        int[] iArr2 = this.B;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.f198q = 0;
        this.f199r = 0;
        this.f203v = 1.0f;
        this.f206y = 1.0f;
        this.f202u = Integer.MAX_VALUE;
        this.f205x = Integer.MAX_VALUE;
        this.f201t = 0;
        this.f204w = 0;
        this.z = -1;
        this.A = 1.0f;
        boolean[] zArr = this.f177f;
        zArr[0] = true;
        zArr[1] = true;
        this.E = false;
        boolean[] zArr2 = this.R;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f179g = true;
        int[] iArr3 = this.f200s;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.f181h = -1;
        this.f183i = -1;
    }

    public final void B() {
        e eVar = this.S;
        if (eVar != null && (eVar instanceof f)) {
            ((f) eVar).getClass();
        }
        ArrayList arrayList = this.Q;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((d) arrayList.get(i9)).j();
        }
    }

    public final void C() {
        this.f185j = false;
        this.f187k = false;
        this.f189l = false;
        this.f191m = false;
        ArrayList arrayList = this.Q;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            d dVar = (d) arrayList.get(i9);
            dVar.f160c = false;
            dVar.f159b = 0;
        }
    }

    public void D(h.h hVar) {
        this.H.k();
        this.I.k();
        this.J.k();
        this.K.k();
        this.L.k();
        this.O.k();
        this.M.k();
        this.N.k();
    }

    public final void E(int i9) {
        this.Z = i9;
        this.D = i9 > 0;
    }

    public final void F(int i9, int i10) {
        if (this.f185j) {
            return;
        }
        this.H.l(i9);
        this.J.l(i10);
        this.X = i9;
        this.T = i10 - i9;
        this.f185j = true;
    }

    public final void G(int i9, int i10) {
        if (this.f187k) {
            return;
        }
        this.I.l(i9);
        this.K.l(i10);
        this.Y = i9;
        this.U = i10 - i9;
        if (this.D) {
            this.L.l(i9 + this.Z);
        }
        this.f187k = true;
    }

    public final void H(int i9) {
        this.U = i9;
        int i10 = this.f170b0;
        if (i9 < i10) {
            this.U = i10;
        }
    }

    public final void I(int i9) {
        this.f196o0[0] = i9;
    }

    public final void J(int i9) {
        this.f196o0[1] = i9;
    }

    public final void K(int i9) {
        this.T = i9;
        int i10 = this.f168a0;
        if (i9 < i10) {
            this.T = i10;
        }
    }

    public void L(boolean z, boolean z8) {
        int i9;
        int i10;
        b2.k kVar = this.f173d;
        boolean z9 = z & kVar.f2306g;
        b2.m mVar = this.f175e;
        boolean z10 = z8 & mVar.f2306g;
        int i11 = kVar.f2307h.f2273g;
        int i12 = mVar.f2307h.f2273g;
        int i13 = kVar.f2308i.f2273g;
        int i14 = mVar.f2308i.f2273g;
        int i15 = i14 - i12;
        if (i13 - i11 < 0 || i15 < 0 || i11 == Integer.MIN_VALUE || i11 == Integer.MAX_VALUE || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE) {
            i13 = 0;
            i14 = 0;
            i11 = 0;
            i12 = 0;
        }
        int i16 = i13 - i11;
        int i17 = i14 - i12;
        if (z9) {
            this.X = i11;
        }
        if (z10) {
            this.Y = i12;
        }
        if (this.f178f0 == 8) {
            this.T = 0;
            this.U = 0;
            return;
        }
        int[] iArr = this.f196o0;
        if (z9) {
            if (iArr[0] == 1 && i16 < (i10 = this.T)) {
                i16 = i10;
            }
            this.T = i16;
            int i18 = this.f168a0;
            if (i16 < i18) {
                this.T = i18;
            }
        }
        if (z10) {
            if (iArr[1] == 1 && i17 < (i9 = this.U)) {
                i17 = i9;
            }
            this.U = i17;
            int i19 = this.f170b0;
            if (i17 < i19) {
                this.U = i19;
            }
        }
    }

    public void M(y1.d dVar, boolean z) {
        int i9;
        int i10;
        b2.m mVar;
        b2.k kVar;
        d dVar2 = this.H;
        dVar.getClass();
        int iN = y1.d.n(dVar2);
        int iN2 = y1.d.n(this.I);
        int iN3 = y1.d.n(this.J);
        int iN4 = y1.d.n(this.K);
        if (z && (kVar = this.f173d) != null) {
            b2.f fVar = kVar.f2307h;
            if (fVar.f2276j) {
                b2.f fVar2 = kVar.f2308i;
                if (fVar2.f2276j) {
                    iN = fVar.f2273g;
                    iN3 = fVar2.f2273g;
                }
            }
        }
        if (z && (mVar = this.f175e) != null) {
            b2.f fVar3 = mVar.f2307h;
            if (fVar3.f2276j) {
                b2.f fVar4 = mVar.f2308i;
                if (fVar4.f2276j) {
                    iN2 = fVar3.f2273g;
                    iN4 = fVar4.f2273g;
                }
            }
        }
        int i11 = iN4 - iN2;
        if (iN3 - iN < 0 || i11 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i12 = iN3 - iN;
        int i13 = iN4 - iN2;
        this.X = iN;
        this.Y = iN2;
        if (this.f178f0 == 8) {
            this.T = 0;
            this.U = 0;
            return;
        }
        int[] iArr = this.f196o0;
        int i14 = iArr[0];
        if (i14 == 1 && i12 < (i10 = this.T)) {
            i12 = i10;
        }
        if (iArr[1] == 1 && i13 < (i9 = this.U)) {
            i13 = i9;
        }
        this.T = i12;
        this.U = i13;
        int i15 = this.f170b0;
        if (i13 < i15) {
            this.U = i15;
        }
        int i16 = this.f168a0;
        if (i12 < i16) {
            this.T = i16;
        }
        int i17 = this.f202u;
        if (i17 > 0 && i14 == 3) {
            this.T = Math.min(this.T, i17);
        }
        int i18 = this.f205x;
        if (i18 > 0 && iArr[1] == 3) {
            this.U = Math.min(this.U, i18);
        }
        int i19 = this.T;
        if (i12 != i19) {
            this.f181h = i19;
        }
        int i20 = this.U;
        if (i13 != i20) {
            this.f183i = i20;
        }
    }

    public final void b(f fVar, y1.d dVar, HashSet hashSet, int i9, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            l.a(fVar, dVar, this);
            hashSet.remove(this);
            c(dVar, fVar.S(64));
        }
        if (i9 == 0) {
            HashSet hashSet2 = this.H.f158a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).f161d.b(fVar, dVar, hashSet, i9, true);
                }
            }
            HashSet hashSet3 = this.J.f158a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).f161d.b(fVar, dVar, hashSet, i9, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.I.f158a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((d) it3.next()).f161d.b(fVar, dVar, hashSet, i9, true);
            }
        }
        HashSet hashSet5 = this.K.f158a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((d) it4.next()).f161d.b(fVar, dVar, hashSet, i9, true);
            }
        }
        HashSet hashSet6 = this.L.f158a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((d) it5.next()).f161d.b(fVar, dVar, hashSet, i9, true);
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20061. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public void c(y1.d r63, boolean r64) {
        /*
            Method dump skipped, instruction units count: 2006
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.e.c(y1.d, boolean):void");
    }

    public boolean d() {
        return this.f178f0 != 8;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0193  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x01b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x01d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x035f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:220:0x0368  */
    /* JADX WARN: Code duplicated, block: B:222:0x036e  */
    /* JADX WARN: Code duplicated, block: B:223:0x0370 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:228:0x0381  */
    /* JADX WARN: Code duplicated, block: B:230:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:233:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:242:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:243:0x03e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:251:0x0402  */
    /* JADX WARN: Code duplicated, block: B:253:0x0406 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:261:0x0419  */
    /* JADX WARN: Code duplicated, block: B:264:0x041f  */
    /* JADX WARN: Code duplicated, block: B:265:0x0421 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:268:0x0427 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:273:0x0430  */
    /* JADX WARN: Code duplicated, block: B:275:0x0434  */
    /* JADX WARN: Code duplicated, block: B:278:0x043a  */
    /* JADX WARN: Code duplicated, block: B:280:0x043e  */
    /* JADX WARN: Code duplicated, block: B:282:0x0442  */
    /* JADX WARN: Code duplicated, block: B:283:0x0444  */
    /* JADX WARN: Code duplicated, block: B:286:0x044c  */
    /* JADX WARN: Code duplicated, block: B:288:0x0452 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:292:0x045a  */
    /* JADX WARN: Code duplicated, block: B:293:0x045c  */
    /* JADX WARN: Code duplicated, block: B:296:0x046e  */
    /* JADX WARN: Code duplicated, block: B:298:0x0473  */
    /* JADX WARN: Code duplicated, block: B:299:0x0478  */
    /* JADX WARN: Code duplicated, block: B:301:0x047b  */
    /* JADX WARN: Code duplicated, block: B:303:0x0481 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:310:0x0494  */
    /* JADX WARN: Code duplicated, block: B:315:0x04a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:323:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:354:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    public final void e(y1.d dVar, boolean z, boolean z8, boolean z9, boolean z10, y1.g gVar, y1.g gVar2, int i9, boolean z11, d dVar2, d dVar3, int i10, int i11, int i12, int i13, float f9, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, int i14, int i15, int i16, int i17, float f10, boolean z17) {
        int iMin;
        int i18;
        int i19;
        y1.g gVarK;
        y1.g gVarK2;
        char c9;
        char c10;
        d dVar4;
        y1.g gVar3;
        int i20;
        int i21;
        int i22;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        y1.g gVar4;
        boolean z23;
        y1.g gVar5;
        e eVar;
        int iMax;
        int iE;
        int i23;
        int iMin2;
        int i24;
        HashSet hashSet;
        int i25;
        boolean z24;
        int i26;
        int i27;
        int i28;
        int i29;
        boolean z25;
        boolean z26;
        int i30;
        int i31 = i16;
        int i32 = i17;
        y1.g gVarK3 = dVar.k(dVar2);
        y1.g gVarK4 = dVar.k(dVar3);
        y1.g gVarK5 = dVar.k(dVar2.f163f);
        y1.g gVarK6 = dVar.k(dVar3.f163f);
        boolean zH = dVar2.h();
        boolean zH2 = dVar3.h();
        boolean zH3 = this.O.h();
        int i33 = zH2 ? (zH ? 1 : 0) + 1 : zH ? 1 : 0;
        if (zH3) {
            i33++;
        }
        int i34 = i33;
        int i35 = z12 ? 3 : i14;
        if (i9 == 0) {
            throw null;
        }
        int i36 = i9 - 1;
        boolean z27 = (i36 == 0 || i36 == 1 || i36 != 2 || i35 == 4) ? false : true;
        int i37 = this.f181h;
        boolean z28 = z27;
        if (i37 != -1 && z) {
            this.f181h = -1;
            i11 = i37;
            z28 = false;
        }
        int i38 = this.f183i;
        if (i38 == -1 || z) {
            i38 = i11;
        } else {
            this.f183i = -1;
            z28 = false;
        }
        int i39 = i38;
        if (this.f178f0 == 8) {
            iMin = 0;
            z28 = false;
        } else {
            iMin = i39;
        }
        if (z17) {
            if (!zH && !zH2 && !zH3) {
                dVar.d(gVarK3, i10);
            } else if (zH && !zH2) {
                i18 = 8;
                dVar.e(gVarK3, gVarK5, dVar2.e(), 8);
            }
            i18 = 8;
        } else {
            i18 = 8;
        }
        if (z28) {
            if (i34 == 2 || z12 || !(i35 == 1 || i35 == 0)) {
                if (i31 == -2) {
                    i31 = iMin;
                }
                if (i32 == -2) {
                    i32 = iMin;
                }
                if (iMin > 0 && i35 != 1) {
                    iMin = 0;
                }
                if (i31 > 0) {
                    dVar.f(gVarK4, gVarK3, i31, 8);
                    iMin = Math.max(iMin, i31);
                }
                if (i32 > 0) {
                    if (!z8 || i35 != 1) {
                        dVar.g(gVarK4, gVarK3, i32, 8);
                    }
                    iMin = Math.min(iMin, i32);
                }
                if (i35 == 1) {
                    if (z8) {
                        dVar.e(gVarK4, gVarK3, iMin, 8);
                    } else {
                        dVar.e(gVarK4, gVarK3, iMin, 5);
                        dVar.g(gVarK4, gVarK3, iMin, 8);
                    }
                } else if (i35 == 2) {
                    int i40 = dVar2.f162e;
                    if (i40 == 3 || i40 == 5) {
                        gVarK = dVar.k(this.S.j(3));
                        gVarK2 = dVar.k(this.S.j(5));
                    } else {
                        gVarK = dVar.k(this.S.j(2));
                        gVarK2 = dVar.k(this.S.j(4));
                    }
                    y1.c cVarL = dVar.l();
                    cVarL.f10709d.g(gVarK4, -1.0f);
                    cVarL.f10709d.g(gVarK3, 1.0f);
                    cVarL.f10709d.g(gVarK2, f10);
                    cVarL.f10709d.g(gVarK, -f10);
                    dVar.c(cVarL);
                    if (z8) {
                        z28 = false;
                    }
                    i19 = i31;
                } else {
                    i34 = i34 == true ? 1 : 0;
                    i19 = i31;
                    z10 = true;
                }
            } else {
                int iMax2 = Math.max(i31, iMin);
                if (i32 > 0) {
                    iMax2 = Math.min(i32, iMax2);
                }
                dVar.e(gVarK4, gVarK3, iMax2, 8);
                z10 = z10;
                i34 = i34 == true ? 1 : 0;
                i19 = i31;
                z28 = false;
            }
            if (z17) {
                c9 = 1;
                c10 = 2;
            } else {
                if (z14) {
                    if (!zH || zH2 || zH3) {
                        if (zH || zH2) {
                            if (zH && zH2) {
                                dVar.e(gVarK4, gVar3, -dVar3.e(), 8);
                                if (z8) {
                                    gVar3 = gVarK6;
                                    dVar.f(gVarK3, gVar, 0, 5);
                                }
                            } else {
                                gVar3 = gVarK6;
                                if (!zH && zH2) {
                                    e eVar2 = dVar2.f163f.f161d;
                                    dVar3 = dVar3;
                                    e eVar3 = dVar3.f163f.f161d;
                                    e eVar4 = this.S;
                                    int i41 = 6;
                                    if (z28) {
                                        if (i35 == 0) {
                                            if (i32 != 0 || i19 != 0) {
                                                i28 = 5;
                                                i29 = 5;
                                                z25 = true;
                                                z26 = false;
                                                z18 = true;
                                            } else if (gVarK5.f10740x && gVar3.f10740x) {
                                                dVar.e(gVarK3, gVarK5, dVar2.e(), 8);
                                                dVar.e(gVarK4, gVar3, -dVar3.e(), 8);
                                                return;
                                            } else {
                                                i28 = 8;
                                                i29 = 8;
                                                z25 = false;
                                                z26 = true;
                                                z18 = false;
                                            }
                                            if ((eVar2 instanceof b) || (eVar3 instanceof b)) {
                                                i20 = i28;
                                                i35 = i35;
                                                z19 = z25;
                                                z20 = z26;
                                                i21 = 6;
                                                i22 = 4;
                                            } else {
                                                i20 = i28;
                                                z19 = z25;
                                                z20 = z26;
                                                i21 = 6;
                                                i22 = i29;
                                                i35 = i35;
                                            }
                                        } else {
                                            if (i35 == 2) {
                                                if ((eVar2 instanceof b) || (eVar3 instanceof b)) {
                                                    i20 = 5;
                                                } else {
                                                    i35 = i35;
                                                    i20 = 5;
                                                    i21 = 6;
                                                    i22 = 5;
                                                }
                                                z18 = true;
                                                z19 = true;
                                                z20 = false;
                                            } else {
                                                if (i35 == 1) {
                                                    i20 = 8;
                                                } else if (i35 == 3) {
                                                    i35 = i35;
                                                    if (this.z == -1) {
                                                        gVar2 = gVar2;
                                                        i20 = 8;
                                                        if (z15) {
                                                            i21 = z8 ? 5 : 4;
                                                        } else {
                                                            i21 = 8;
                                                        }
                                                    } else if (z12) {
                                                        if (i15 == 2 || i15 == 1) {
                                                            i20 = 5;
                                                            i27 = 4;
                                                        } else {
                                                            i20 = 8;
                                                            i27 = 5;
                                                        }
                                                        i22 = i27;
                                                        i21 = 6;
                                                        z18 = true;
                                                        z19 = true;
                                                        z20 = true;
                                                    } else {
                                                        if (i32 > 0) {
                                                            gVar2 = gVar2;
                                                            i20 = 5;
                                                            i21 = 6;
                                                        } else {
                                                            if (i32 != 0 || i19 != 0) {
                                                                i20 = 5;
                                                            } else if (z15) {
                                                                i20 = (eVar2 == eVar4 || eVar3 == eVar4) ? 5 : 4;
                                                            } else {
                                                                gVar2 = gVar2;
                                                                i20 = 5;
                                                                i21 = 6;
                                                                i22 = 8;
                                                            }
                                                            i21 = 6;
                                                            i22 = 4;
                                                        }
                                                        z18 = true;
                                                        z19 = true;
                                                        z20 = true;
                                                    }
                                                    i22 = 5;
                                                    z18 = true;
                                                    z19 = true;
                                                    z20 = true;
                                                } else {
                                                    i20 = 5;
                                                    i21 = 6;
                                                    i22 = 4;
                                                    z18 = false;
                                                    z19 = false;
                                                }
                                                if (z18 || gVarK5 != gVar3 || eVar2 == eVar4) {
                                                    z21 = z18;
                                                    z22 = true;
                                                } else {
                                                    z22 = false;
                                                    z21 = false;
                                                }
                                                if (z19) {
                                                    if (z28 && !z13 && !z15 && gVarK5 == gVar && gVar3 == gVar2) {
                                                        z23 = false;
                                                        i26 = 8;
                                                        i25 = 8;
                                                        z24 = false;
                                                    } else {
                                                        i25 = i21;
                                                        z24 = z22;
                                                        z23 = z8;
                                                        i26 = i20;
                                                    }
                                                    gVar4 = gVarK4;
                                                    dVar.b(gVarK3, gVarK5, dVar2.e(), f9, gVar3, gVarK4, dVar3.e(), i25);
                                                    i20 = i26;
                                                    z22 = z24;
                                                } else {
                                                    gVar4 = gVarK4;
                                                    z23 = z8;
                                                }
                                                if (this.f178f0 != 8 && ((hashSet = dVar3.f158a) == null || hashSet.size() <= 0)) {
                                                    return;
                                                }
                                                gVar5 = gVar3;
                                                if (z21) {
                                                    if (z23 && gVarK5 != gVar5 && !z28 && ((eVar2 instanceof b) || (eVar3 instanceof b))) {
                                                        i20 = 6;
                                                    }
                                                    dVar.f(gVarK3, gVarK5, dVar2.e(), i20);
                                                    gVarK4 = gVar4;
                                                    dVar.g(gVarK4, gVar5, -dVar3.e(), i20);
                                                } else {
                                                    gVarK4 = gVar4;
                                                }
                                                if (z23 || !z16 || (eVar2 instanceof b) || (eVar3 instanceof b)) {
                                                    eVar = eVar4;
                                                } else {
                                                    eVar = eVar4;
                                                    if (eVar3 != eVar) {
                                                        i20 = 6;
                                                        iMax = 6;
                                                        z22 = true;
                                                    }
                                                    if (z22) {
                                                        if (z20 && (!z15 || z9)) {
                                                            if (eVar2 != eVar && eVar3 != eVar) {
                                                                i41 = iMax;
                                                            }
                                                            if ((eVar2 instanceof i) || (eVar3 instanceof i)) {
                                                                i41 = 5;
                                                            }
                                                            if ((eVar2 instanceof b) || (eVar3 instanceof b)) {
                                                                i41 = 5;
                                                            }
                                                            if (z15) {
                                                                i24 = 5;
                                                            } else {
                                                                i24 = i41;
                                                            }
                                                            iMax = Math.max(i24, iMax);
                                                        }
                                                        if (z23) {
                                                            iMin2 = Math.min(i20, iMax);
                                                            if (z12 || z15 || !(eVar2 == eVar || eVar3 == eVar)) {
                                                                i23 = iMin2;
                                                            } else {
                                                                i23 = 4;
                                                            }
                                                        } else {
                                                            i23 = iMax;
                                                        }
                                                        dVar.e(gVarK3, gVarK5, dVar2.e(), i23);
                                                        dVar.e(gVarK4, gVar5, -dVar3.e(), i23);
                                                    }
                                                    if (z23) {
                                                        if (gVar == gVarK5) {
                                                            iE = dVar2.e();
                                                        } else {
                                                            iE = 0;
                                                        }
                                                        if (gVarK5 != gVar) {
                                                            dVar.f(gVarK3, gVar, iE, 5);
                                                        }
                                                    }
                                                    if (!z23 && z28 && i12 == 0 && i19 == 0) {
                                                        if (z28 && i35 == 3) {
                                                            dVar.f(gVarK4, gVarK3, 0, 8);
                                                        } else {
                                                            dVar.f(gVarK4, gVarK3, 0, 5);
                                                        }
                                                    }
                                                }
                                                iMax = i22;
                                                if (z22) {
                                                    if (z20) {
                                                        if (eVar2 != eVar) {
                                                            i41 = iMax;
                                                        }
                                                        if (eVar2 instanceof i) {
                                                            i41 = 5;
                                                        } else {
                                                            i41 = 5;
                                                        }
                                                        if (eVar2 instanceof b) {
                                                            i41 = 5;
                                                        } else {
                                                            i41 = 5;
                                                        }
                                                        if (z15) {
                                                            i24 = 5;
                                                        } else {
                                                            i24 = i41;
                                                        }
                                                        iMax = Math.max(i24, iMax);
                                                    }
                                                    if (z23) {
                                                        iMin2 = Math.min(i20, iMax);
                                                        if (z12) {
                                                            i23 = iMin2;
                                                        } else {
                                                            i23 = iMin2;
                                                        }
                                                    } else {
                                                        i23 = iMax;
                                                    }
                                                    dVar.e(gVarK3, gVarK5, dVar2.e(), i23);
                                                    dVar.e(gVarK4, gVar5, -dVar3.e(), i23);
                                                }
                                                if (z23) {
                                                    if (gVar == gVarK5) {
                                                        iE = dVar2.e();
                                                    } else {
                                                        iE = 0;
                                                    }
                                                    if (gVarK5 != gVar) {
                                                        dVar.f(gVarK3, gVar, iE, 5);
                                                    }
                                                }
                                                if (!z23) {
                                                }
                                            }
                                            i21 = 6;
                                            i22 = 4;
                                            z18 = true;
                                            z19 = true;
                                            z20 = false;
                                        }
                                        gVar2 = gVar2;
                                        if (z18) {
                                            z21 = z18;
                                            z22 = true;
                                        } else {
                                            z21 = z18;
                                            z22 = true;
                                        }
                                        if (z19) {
                                            if (z28) {
                                                i25 = i21;
                                                z24 = z22;
                                                z23 = z8;
                                                i26 = i20;
                                            } else {
                                                i25 = i21;
                                                z24 = z22;
                                                z23 = z8;
                                                i26 = i20;
                                            }
                                            gVar4 = gVarK4;
                                            dVar.b(gVarK3, gVarK5, dVar2.e(), f9, gVar3, gVarK4, dVar3.e(), i25);
                                            i20 = i26;
                                            z22 = z24;
                                        } else {
                                            gVar4 = gVarK4;
                                            z23 = z8;
                                        }
                                        if (this.f178f0 != 8) {
                                        }
                                        gVar5 = gVar3;
                                        if (z21) {
                                            if (z23) {
                                                i20 = 6;
                                            }
                                            dVar.f(gVarK3, gVarK5, dVar2.e(), i20);
                                            gVarK4 = gVar4;
                                            dVar.g(gVarK4, gVar5, -dVar3.e(), i20);
                                        } else {
                                            gVarK4 = gVar4;
                                        }
                                        if (z23) {
                                            eVar = eVar4;
                                            iMax = i22;
                                        } else {
                                            eVar = eVar4;
                                            iMax = i22;
                                        }
                                        if (z22) {
                                            if (z20) {
                                                if (eVar2 != eVar) {
                                                    i41 = iMax;
                                                }
                                                if (eVar2 instanceof i) {
                                                    i41 = 5;
                                                } else {
                                                    i41 = 5;
                                                }
                                                if (eVar2 instanceof b) {
                                                    i41 = 5;
                                                } else {
                                                    i41 = 5;
                                                }
                                                if (z15) {
                                                    i24 = 5;
                                                } else {
                                                    i24 = i41;
                                                }
                                                iMax = Math.max(i24, iMax);
                                            }
                                            if (z23) {
                                                iMin2 = Math.min(i20, iMax);
                                                if (z12) {
                                                    i23 = iMin2;
                                                } else {
                                                    i23 = iMin2;
                                                }
                                            } else {
                                                i23 = iMax;
                                            }
                                            dVar.e(gVarK3, gVarK5, dVar2.e(), i23);
                                            dVar.e(gVarK4, gVar5, -dVar3.e(), i23);
                                        }
                                        if (z23) {
                                            if (gVar == gVarK5) {
                                                iE = dVar2.e();
                                            } else {
                                                iE = 0;
                                            }
                                            if (gVarK5 != gVar) {
                                                dVar.f(gVarK3, gVar, iE, 5);
                                            }
                                        }
                                        if (!z23) {
                                        }
                                    } else {
                                        if (gVarK5.f10740x && gVar3.f10740x) {
                                            dVar.b(gVarK3, gVarK5, dVar2.e(), f9, gVar3, gVarK4, dVar3.e(), 8);
                                            if (z8 && z10) {
                                                int iE2 = dVar3.f163f != null ? dVar3.e() : 0;
                                                if (gVar3 != gVar2) {
                                                    dVar.f(gVar2, gVarK4, iE2, 5);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        i20 = 5;
                                        i21 = 6;
                                        i22 = 4;
                                        z18 = true;
                                        z19 = true;
                                    }
                                    z20 = false;
                                    if (z18) {
                                        z21 = z18;
                                        z22 = true;
                                    } else {
                                        z21 = z18;
                                        z22 = true;
                                    }
                                    if (z19) {
                                        if (z28) {
                                            i25 = i21;
                                            z24 = z22;
                                            z23 = z8;
                                            i26 = i20;
                                        } else {
                                            i25 = i21;
                                            z24 = z22;
                                            z23 = z8;
                                            i26 = i20;
                                        }
                                        gVar4 = gVarK4;
                                        dVar.b(gVarK3, gVarK5, dVar2.e(), f9, gVar3, gVarK4, dVar3.e(), i25);
                                        i20 = i26;
                                        z22 = z24;
                                    } else {
                                        gVar4 = gVarK4;
                                        z23 = z8;
                                    }
                                    if (this.f178f0 != 8) {
                                    }
                                    gVar5 = gVar3;
                                    if (z21) {
                                        if (z23) {
                                            i20 = 6;
                                        }
                                        dVar.f(gVarK3, gVarK5, dVar2.e(), i20);
                                        gVarK4 = gVar4;
                                        dVar.g(gVarK4, gVar5, -dVar3.e(), i20);
                                    } else {
                                        gVarK4 = gVar4;
                                    }
                                    if (z23) {
                                        eVar = eVar4;
                                        iMax = i22;
                                    } else {
                                        eVar = eVar4;
                                        iMax = i22;
                                    }
                                    if (z22) {
                                        if (z20) {
                                            if (eVar2 != eVar) {
                                                i41 = iMax;
                                            }
                                            if (eVar2 instanceof i) {
                                                i41 = 5;
                                            } else {
                                                i41 = 5;
                                            }
                                            if (eVar2 instanceof b) {
                                                i41 = 5;
                                            } else {
                                                i41 = 5;
                                            }
                                            if (z15) {
                                                i24 = 5;
                                            } else {
                                                i24 = i41;
                                            }
                                            iMax = Math.max(i24, iMax);
                                        }
                                        if (z23) {
                                            iMin2 = Math.min(i20, iMax);
                                            if (z12) {
                                                i23 = iMin2;
                                            } else {
                                                i23 = iMin2;
                                            }
                                        } else {
                                            i23 = iMax;
                                        }
                                        dVar.e(gVarK3, gVarK5, dVar2.e(), i23);
                                        dVar.e(gVarK4, gVar5, -dVar3.e(), i23);
                                    }
                                    if (z23) {
                                        if (gVar == gVarK5) {
                                            iE = dVar2.e();
                                        } else {
                                            iE = 0;
                                        }
                                        if (gVarK5 != gVar) {
                                            dVar.f(gVarK3, gVar, iE, 5);
                                        }
                                    }
                                    if (!z23) {
                                    }
                                }
                                i30 = 5;
                            }
                            gVar3 = gVarK6;
                            gVar5 = gVar3;
                        } else {
                            z23 = z8;
                            dVar3 = dVar3;
                            gVarK4 = gVarK4;
                            z10 = z10;
                            i30 = (z8 && (dVar2.f163f.f161d instanceof b)) ? 8 : 5;
                            gVar5 = gVarK6;
                        }
                        if (z23 || !z10) {
                            return;
                        }
                        int iE3 = dVar3.f163f != null ? dVar3.e() : 0;
                        if (gVar5 != gVar2) {
                            dVar.f(gVar2, gVarK4, iE3, i30);
                            return;
                        }
                        return;
                    }
                    gVar5 = gVarK6;
                    z23 = z8;
                    i30 = 5;
                    if (z23) {
                        return;
                    } else {
                        return;
                    }
                }
                c10 = 2;
                c9 = 1;
            }
            if (i34 >= c10 && z8 && z10) {
                dVar.f(gVarK3, gVar, 0, 8);
                d dVar5 = this.L;
                boolean z29 = z || dVar5.f163f == null;
                if (!z && (dVar4 = dVar5.f163f) != null) {
                    e eVar5 = dVar4.f161d;
                    if (eVar5.V == 0.0f) {
                        return;
                    }
                    int[] iArr = eVar5.f196o0;
                    if (iArr[0] != 3 || iArr[c9] != 3) {
                        return;
                    }
                } else if (!z29) {
                    return;
                }
                dVar.f(gVar2, gVarK4, 0, 8);
                return;
            }
            return;
        }
        if (z11) {
            dVar.e(gVarK4, gVarK3, 0, 3);
            if (i12 > 0) {
                dVar.f(gVarK4, gVarK3, i12, i18);
            }
            if (i13 < Integer.MAX_VALUE) {
                dVar.g(gVarK4, gVarK3, i13, i18);
            }
        } else {
            dVar.e(gVarK4, gVarK3, iMin, i18);
        }
        i19 = i31;
        if (z17) {
            c9 = 1;
            c10 = 2;
        } else {
            if (z14) {
                if (zH) {
                    if (zH) {
                    }
                    if (zH) {
                        gVar3 = gVarK6;
                        if (!zH) {
                        }
                        gVar3 = gVarK6;
                        gVar5 = gVar3;
                        z23 = z8;
                    } else {
                        gVar3 = gVarK6;
                        if (!zH) {
                        }
                        gVar3 = gVarK6;
                        gVar5 = gVar3;
                        z23 = z8;
                    }
                    i30 = 5;
                } else {
                    if (zH) {
                    }
                    if (zH) {
                        gVar3 = gVarK6;
                        if (!zH) {
                        }
                        gVar3 = gVarK6;
                        gVar5 = gVar3;
                        z23 = z8;
                    } else {
                        gVar3 = gVarK6;
                        if (!zH) {
                        }
                        gVar3 = gVarK6;
                        gVar5 = gVar3;
                        z23 = z8;
                    }
                    i30 = 5;
                }
                if (z23) {
                    return;
                } else {
                    return;
                }
            }
            c10 = 2;
            c9 = 1;
        }
        if (i34 >= c10) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x015f A[PHI: r11 r13
      0x015f: PHI (r11v3 a2.d) = (r11v2 a2.d), (r11v5 a2.d) binds: [B:84:0x018a, B:75:0x015d] A[DONT_GENERATE, DONT_INLINE]
      0x015f: PHI (r13v6 a2.d) = (r13v5 a2.d), (r13v8 a2.d) binds: [B:84:0x018a, B:75:0x015d] A[DONT_GENERATE, DONT_INLINE]] */
    public final void f(int i9, e eVar, int i10, int i11) {
        d dVarF;
        d dVarJ;
        d dVarJ2;
        d dVarJ3;
        boolean z;
        if (i9 == 7) {
            if (i10 == 7) {
                d dVarJ4 = j(2);
                d dVarJ5 = j(4);
                d dVarJ6 = j(3);
                d dVarJ7 = j(5);
                boolean z8 = true;
                if ((dVarJ4 == null || !dVarJ4.h()) && (dVarJ5 == null || !dVarJ5.h())) {
                    f(2, eVar, 2, 0);
                    f(4, eVar, 4, 0);
                    z = true;
                } else {
                    z = false;
                }
                if ((dVarJ6 == null || !dVarJ6.h()) && (dVarJ7 == null || !dVarJ7.h())) {
                    f(3, eVar, 3, 0);
                    f(5, eVar, 5, 0);
                } else {
                    z8 = false;
                }
                if (z && z8) {
                    dVarJ2 = j(7);
                    dVarJ3 = eVar.j(7);
                } else if (z) {
                    dVarJ2 = j(8);
                    dVarJ3 = eVar.j(8);
                } else {
                    if (!z8) {
                        return;
                    }
                    dVarJ2 = j(9);
                    dVarJ3 = eVar.j(9);
                }
            } else {
                if (i10 == 2 || i10 == 4) {
                    f(2, eVar, i10, 0);
                    f(4, eVar, i10, 0);
                } else {
                    if (i10 != 3 && i10 != 5) {
                        return;
                    }
                    f(3, eVar, i10, 0);
                    f(5, eVar, i10, 0);
                }
                dVarJ2 = j(7);
                dVarJ3 = eVar.j(i10);
            }
        } else if (i9 == 8 && (i10 == 2 || i10 == 4)) {
            d dVarJ8 = j(2);
            dVarJ3 = eVar.j(i10);
            d dVarJ9 = j(4);
            dVarJ8.a(dVarJ3, 0);
            dVarJ9.a(dVarJ3, 0);
            dVarJ2 = j(8);
        } else {
            if (i9 == 9 && (i10 == 3 || i10 == 5)) {
                d dVarJ10 = eVar.j(i10);
                j(3).a(dVarJ10, 0);
                j(5).a(dVarJ10, 0);
                j(9).a(dVarJ10, 0);
                return;
            }
            if (i9 == 8 && i10 == 8) {
                j(2).a(eVar.j(2), 0);
                j(4).a(eVar.j(4), 0);
                dVarJ2 = j(8);
            } else {
                if (i9 != 9 || i10 != 9) {
                    d dVarJ11 = j(i9);
                    d dVarJ12 = eVar.j(i10);
                    if (dVarJ11.i(dVarJ12)) {
                        if (i9 == 6) {
                            d dVarJ13 = j(3);
                            d dVarJ14 = j(5);
                            if (dVarJ13 != null) {
                                dVarJ13.j();
                            }
                            if (dVarJ14 != null) {
                                dVarJ14.j();
                            }
                        } else if (i9 == 3 || i9 == 5) {
                            d dVarJ15 = j(6);
                            if (dVarJ15 != null) {
                                dVarJ15.j();
                            }
                            d dVarJ16 = j(7);
                            if (dVarJ16.f163f != dVarJ12) {
                                dVarJ16.j();
                            }
                            dVarF = j(i9).f();
                            dVarJ = j(9);
                            if (dVarJ.h()) {
                                dVarF.j();
                                dVarJ.j();
                            }
                        } else if (i9 == 2 || i9 == 4) {
                            d dVarJ17 = j(7);
                            if (dVarJ17.f163f != dVarJ12) {
                                dVarJ17.j();
                            }
                            dVarF = j(i9).f();
                            dVarJ = j(8);
                            if (dVarJ.h()) {
                                dVarF.j();
                                dVarJ.j();
                            }
                        }
                        dVarJ11.a(dVarJ12, i11);
                        return;
                    }
                    return;
                }
                j(3).a(eVar.j(3), 0);
                j(5).a(eVar.j(5), 0);
                dVarJ2 = j(9);
            }
            dVarJ3 = eVar.j(i10);
        }
        dVarJ2.a(dVarJ3, 0);
    }

    public final void g(d dVar, d dVar2, int i9) {
        if (dVar.f161d == this) {
            f(dVar.f162e, dVar2.f161d, dVar2.f162e, i9);
        }
    }

    public final void h(y1.d dVar) {
        dVar.k(this.H);
        dVar.k(this.I);
        dVar.k(this.J);
        dVar.k(this.K);
        if (this.Z > 0) {
            dVar.k(this.L);
        }
    }

    public final void i() {
        if (this.f173d == null) {
            b2.k kVar = new b2.k(this);
            kVar.f2307h.f2271e = 4;
            kVar.f2308i.f2271e = 5;
            kVar.f2305f = 0;
            this.f173d = kVar;
        }
        if (this.f175e == null) {
            b2.m mVar = new b2.m(this);
            b2.f fVar = new b2.f(mVar);
            mVar.f2284k = fVar;
            mVar.f2285l = null;
            mVar.f2307h.f2271e = 6;
            mVar.f2308i.f2271e = 7;
            fVar.f2271e = 8;
            mVar.f2305f = 1;
            this.f175e = mVar;
        }
    }

    public d j(int i9) {
        if (i9 == 0) {
            throw null;
        }
        switch (i9 - 1) {
            case 0:
                return null;
            case 1:
                return this.H;
            case 2:
                return this.I;
            case 3:
                return this.J;
            case 4:
                return this.K;
            case 5:
                return this.L;
            case 6:
                return this.O;
            case 7:
                return this.M;
            case NezukoMenu.$stable /* 8 */:
                return this.N;
            default:
                throw new AssertionError(a.y(i9));
        }
    }

    public final int k(int i9) {
        int[] iArr = this.f196o0;
        if (i9 == 0) {
            return iArr[0];
        }
        if (i9 == 1) {
            return iArr[1];
        }
        return 0;
    }

    public final int l() {
        if (this.f178f0 == 8) {
            return 0;
        }
        return this.U;
    }

    public final e m(int i9) {
        d dVar;
        d dVar2;
        if (i9 != 0) {
            if (i9 == 1 && (dVar2 = (dVar = this.K).f163f) != null && dVar2.f163f == dVar) {
                return dVar2.f161d;
            }
            return null;
        }
        d dVar3 = this.J;
        d dVar4 = dVar3.f163f;
        if (dVar4 == null || dVar4.f163f != dVar3) {
            return null;
        }
        return dVar4.f161d;
    }

    public final e n(int i9) {
        d dVar;
        d dVar2;
        if (i9 != 0) {
            if (i9 == 1 && (dVar2 = (dVar = this.I).f163f) != null && dVar2.f163f == dVar) {
                return dVar2.f161d;
            }
            return null;
        }
        d dVar3 = this.H;
        d dVar4 = dVar3.f163f;
        if (dVar4 == null || dVar4.f163f != dVar3) {
            return null;
        }
        return dVar4.f161d;
    }

    public final int o() {
        if (this.f178f0 == 8) {
            return 0;
        }
        return this.T;
    }

    public final int p() {
        e eVar = this.S;
        return (eVar == null || !(eVar instanceof f)) ? this.X : ((f) eVar).f213w0 + this.X;
    }

    public final int q() {
        e eVar = this.S;
        return (eVar == null || !(eVar instanceof f)) ? this.Y : ((f) eVar).f214x0 + this.Y;
    }

    public final boolean r(int i9) {
        if (i9 == 0) {
            return (this.H.f163f != null ? 1 : 0) + (this.J.f163f != null ? 1 : 0) < 2;
        }
        return ((this.I.f163f != null ? 1 : 0) + (this.K.f163f != null ? 1 : 0)) + (this.L.f163f != null ? 1 : 0) < 2;
    }

    public final boolean s(int i9, int i10) {
        d dVar;
        d dVar2;
        d dVar3;
        d dVar4;
        if (i9 == 0) {
            d dVar5 = this.H;
            d dVar6 = dVar5.f163f;
            if (dVar6 != null && dVar6.f160c && (dVar4 = (dVar3 = this.J).f163f) != null && dVar4.f160c) {
                return (dVar4.d() - dVar3.e()) - (dVar5.e() + dVar5.f163f.d()) >= i10;
            }
        } else {
            d dVar7 = this.I;
            d dVar8 = dVar7.f163f;
            if (dVar8 != null && dVar8.f160c && (dVar2 = (dVar = this.K).f163f) != null && dVar2.f160c) {
                return (dVar2.d() - dVar.e()) - (dVar7.e() + dVar7.f163f.d()) >= i10;
            }
        }
        return false;
    }

    public final void t(int i9, e eVar, int i10, int i11, int i12) {
        j(i9).b(eVar.j(i10), i11, i12, true);
    }

    public String toString() {
        StringBuilder sbR = a.r("");
        sbR.append(this.f180g0 != null ? a.q(new StringBuilder("id: "), this.f180g0, " ") : "");
        sbR.append("(");
        sbR.append(this.X);
        sbR.append(", ");
        sbR.append(this.Y);
        sbR.append(") - (");
        sbR.append(this.T);
        sbR.append(" x ");
        sbR.append(this.U);
        sbR.append(")");
        return sbR.toString();
    }

    public final boolean u(int i9) {
        d dVar;
        d dVar2;
        int i10 = i9 * 2;
        d[] dVarArr = this.P;
        d dVar3 = dVarArr[i10];
        d dVar4 = dVar3.f163f;
        return (dVar4 == null || dVar4.f163f == dVar3 || (dVar2 = (dVar = dVarArr[i10 + 1]).f163f) == null || dVar2.f163f != dVar) ? false : true;
    }

    public final boolean v() {
        d dVar = this.H;
        d dVar2 = dVar.f163f;
        if (dVar2 != null && dVar2.f163f == dVar) {
            return true;
        }
        d dVar3 = this.J;
        d dVar4 = dVar3.f163f;
        return dVar4 != null && dVar4.f163f == dVar3;
    }

    public final boolean w() {
        d dVar = this.I;
        d dVar2 = dVar.f163f;
        if (dVar2 != null && dVar2.f163f == dVar) {
            return true;
        }
        d dVar3 = this.K;
        d dVar4 = dVar3.f163f;
        return dVar4 != null && dVar4.f163f == dVar3;
    }

    public final boolean x() {
        return this.f179g && this.f178f0 != 8;
    }

    public boolean y() {
        return this.f185j || (this.H.f160c && this.J.f160c);
    }

    public boolean z() {
        return this.f187k || (this.I.f160c && this.K.f160c);
    }
}
