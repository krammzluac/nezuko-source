package a2;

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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f167a;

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

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b2.k f173d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f174d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b2.m f175e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Object f176e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f177f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f178f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f179g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public String f180g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f181h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f182h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f183i;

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

    public e() {
        this.f167a = false;
        this.f173d = null;
        this.f175e = null;
        this.f177f = new boolean[]{true, true};
        this.f179g = true;
        this.f181h = -1;
        this.f183i = -1;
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
        d r8 = new d(this, 2);
        this.H = r8;
        d r9 = new d(this, 3);
        this.I = r9;
        d r10 = new d(this, 4);
        this.J = r10;
        d r12 = new d(this, 5);
        this.K = r12;
        d r14 = new d(this, 6);
        this.L = r14;
        d r11 = new d(this, 8);
        this.M = r11;
        d r13 = new d(this, 9);
        this.N = r13;
        d r15 = new d(this, 7);
        this.O = r15;
        this.P = new d[]{r8, r10, r9, r12, r14, r15};
        ArrayList r16 = new ArrayList();
        this.Q = r16;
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
        r16.add(r8);
        r16.add(r9);
        r16.add(r10);
        r16.add(r12);
        r16.add(r11);
        r16.add(r13);
        r16.add(r15);
        r16.add(r14);
    }

    public void A() {
        j();
        j();
        j();
        j();
        j();
        j();
        j();
        j();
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
        int[] r8 = this.f196o0;
        r8[0] = 1;
        r8[1] = 1;
        this.f176e0 = null;
        this.f178f0 = 0;
        this.f182h0 = 0;
        this.f184i0 = 0;
        float[] r9 = this.f186j0;
        r9[0] = -1.0f;
        r9[1] = -1.0f;
        this.f193n = -1;
        this.f195o = -1;
        int[] r10 = this.B;
        r10[0] = Integer.MAX_VALUE;
        r10[1] = Integer.MAX_VALUE;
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
        boolean[] r11 = this.f177f;
        r11[0] = true;
        r11[1] = true;
        this.E = false;
        boolean[] r12 = this.R;
        r12[0] = false;
        r12[1] = false;
        this.f179g = true;
        int[] r13 = this.f200s;
        r13[0] = 0;
        r13[1] = 0;
        this.f181h = -1;
        this.f183i = -1;
    }

    public final void B() {
        e r8 = this.S;
        if (r8 != null) goto L5;
    L7:
        ArrayList r9 = this.Q;
        int r10 = r9.size();
        int r11 = 0;
    L8:
        if (r11 >= r10) goto L10;
        ((d) r9.get(r11)).j();
        r11 = r11 + 1;
        goto L8
    L10:
        return;
    L5:
        if ((r8 instanceof f) == false) goto L7;
        ((f) r8).getClass();
        goto L7
    }

    public final void C() {
        this.f185j = false;
        this.f187k = false;
        this.f189l = false;
        this.f191m = false;
        ArrayList r8 = this.Q;
        int r9 = r8.size();
        int r10 = 0;
    L3:
        if (r10 >= r9) goto L5;
        d r11 = (d) r8.get(r10);
        r11.f160c = false;
        r11.f159b = 0;
        r10 = r10 + 1;
        goto L3
    }

    public void D(h.h r8) {
        k();
        k();
        k();
        k();
        k();
        k();
        k();
        k();
    }

    public final void E(int r8) {
        this.Z = r8;
        if (r8 <= 0) goto L5;
        boolean r9 = true;
    L6:
        this.D = r9;
        return;
    L5:
        r9 = false;
        goto L6
    }

    public final void F(int r8, int r9) {
        if (this.f185j == false) goto L5;
        return;
    L5:
        l(r8);
        l(r9);
        this.X = r8;
        this.T = r9 - r8;
        this.f185j = true;
    }

    public final void G(int r8, int r9) {
        if (this.f187k == false) goto L5;
        return;
    L5:
        l(r8);
        l(r9);
        this.Y = r8;
        this.U = r9 - r8;
        if (this.D == false) goto L8;
        int r10 = r8 + this.Z;
        l(r10);
    L8:
        this.f187k = true;
    }

    public final void H(int r8) {
        this.U = r8;
        int r9 = this.f170b0;
        if (r8 >= r9) goto L6;
        this.U = r9;
        return;
    }

    public final void I(int r8) {
        this.f196o0[0] = r8;
    }

    public final void J(int r8) {
        this.f196o0[1] = r8;
    }

    public final void K(int r8) {
        this.T = r8;
        int r9 = this.f168a0;
        if (r8 >= r9) goto L6;
        this.T = r9;
        return;
    }

    public void L(boolean r8, boolean r9) {
        b2.k r10 = this.f173d;
        boolean r11 = r8 & r10.f2306g;
        b2.m r12 = this.f175e;
        boolean r13 = r9 & r12.f2306g;
        int r14 = r10.f2307h.f2273g;
        int r15 = r12.f2307h.f2273g;
        int r16 = r10.f2308i.f2273g;
        int r17 = r12.f2308i.f2273g;
        int r18 = r17 - r15;
        if ((r16 - r14) < 0) goto L15;
        if (r18 < 0) goto L15;
        if (r14 == Integer.MIN_VALUE) goto L15;
        if (r14 == Integer.MAX_VALUE) goto L15;
        if (r15 == Integer.MIN_VALUE) goto L15;
        if (r15 == Integer.MAX_VALUE) goto L15;
        if (r16 == Integer.MIN_VALUE) goto L15;
        if (r16 == Integer.MAX_VALUE) goto L15;
        if (r17 == Integer.MIN_VALUE) goto L15;
        if (r17 == Integer.MAX_VALUE) goto L15;
    L16:
        int r19 = r16 - r14;
        int r20 = r17 - r15;
        if (r11 == false) goto L19;
        this.X = r14;
    L19:
        if (r13 == false) goto L22;
        this.Y = r15;
    L22:
        if (this.f178f0 != 8) goto L25;
        this.T = 0;
        this.U = 0;
        return;
    L25:
        int[] r21 = this.f196o0;
        if (r11 == true) goto L28;
    L35:
        if (r13 == true) goto L37;
        return;
    L37:
        if (r21[1] != 1) goto L41;
        int r22 = this.U;
        if (r20 >= r22) goto L41;
        r20 = r22;
    L41:
        this.U = r20;
        int r23 = this.f170b0;
        if (r20 >= r23) goto L46;
        this.U = r23;
        return;
    L46:
        return;
    L28:
        if (r21[0] != 1) goto L32;
        int r24 = this.T;
        if (r19 >= r24) goto L32;
        r19 = r24;
    L32:
        this.T = r19;
        int r25 = this.f168a0;
        if (r19 >= r25) goto L35;
        this.T = r25;
    L15:
        r16 = 0;
        r17 = 0;
        r14 = 0;
        r15 = 0;
        goto L16
    }

    public void M(y1.d r8, boolean r9) {
        d r10 = this.H;
        r8.getClass();
        int r11 = y1.d.n(r10);
        int r12 = y1.d.n(this.I);
        int r13 = y1.d.n(this.J);
        int r14 = y1.d.n(this.K);
        if (r9 == false) goto L11;
        b2.k r15 = this.f173d;
        if (r15 == null) goto L11;
        b2.f r16 = r15.f2307h;
        if (r16.f2276j == false) goto L11;
        b2.f r17 = r15.f2308i;
        if (r17.f2276j == false) goto L11;
        r11 = r16.f2273g;
        r13 = r17.f2273g;
    L11:
        if (r9 == false) goto L19;
        b2.m r18 = this.f175e;
        if (r18 == null) goto L19;
        b2.f r19 = r18.f2307h;
        if (r19.f2276j == false) goto L19;
        b2.f r20 = r18.f2308i;
        if (r20.f2276j == false) goto L19;
        r12 = r19.f2273g;
        r14 = r20.f2273g;
    L19:
        int r21 = r14 - r12;
        if ((r13 - r11) < 0) goto L32;
        if (r21 < 0) goto L32;
        if (r11 == Integer.MIN_VALUE) goto L32;
        if (r11 == Integer.MAX_VALUE) goto L32;
        if (r12 == Integer.MIN_VALUE) goto L32;
        if (r12 == Integer.MAX_VALUE) goto L32;
        if (r13 == Integer.MIN_VALUE) goto L32;
        if (r13 == Integer.MAX_VALUE) goto L32;
        if (r14 == Integer.MIN_VALUE) goto L32;
        if (r14 == Integer.MAX_VALUE) goto L32;
    L33:
        int r22 = r13 - r11;
        int r23 = r14 - r12;
        this.X = r11;
        this.Y = r12;
        if (this.f178f0 != 8) goto L36;
        this.T = 0;
        this.U = 0;
        return;
    L36:
        int[] r24 = this.f196o0;
        int r25 = r24[0];
        if (r25 != 1) goto L42;
        int r26 = this.T;
        if (r22 >= r26) goto L42;
        r22 = r26;
    L42:
        if (r24[1] != 1) goto L46;
        int r27 = this.U;
        if (r23 >= r27) goto L46;
        r23 = r27;
    L46:
        this.T = r22;
        this.U = r23;
        int r28 = this.f170b0;
        if (r23 >= r28) goto L49;
        this.U = r28;
    L49:
        int r29 = this.f168a0;
        if (r22 >= r29) goto L52;
        this.T = r29;
    L52:
        int r30 = this.f202u;
        if (r30 <= 0) goto L56;
        if (r25 != 3) goto L56;
        this.T = Math.min(this.T, r30);
    L56:
        int r31 = this.f205x;
        if (r31 > 0) goto L59;
    L61:
        int r32 = this.T;
        if (r22 == r32) goto L64;
        this.f181h = r32;
    L64:
        int r33 = this.U;
        if (r23 == r33) goto L69;
        this.f183i = r33;
        return;
    L69:
        return;
    L59:
        if (r24[1] != 3) goto L61;
        this.U = Math.min(this.U, r31);
    L32:
        r11 = 0;
        r12 = 0;
        r13 = 0;
        r14 = 0;
        goto L33
    }

    public final void b(f r8, y1.d r9, HashSet r10, int r11, boolean r12) {
        if (r12 == true) goto L4;
    L7:
        if (r11 != 0) goto L20;
        HashSet r13 = this.H.f158a;
        if (r13 == null) goto L14;
        Iterator r14 = r13.iterator();
    L12:
        if (r14.hasNext() == false) goto L14;
        ((d) r14.next()).f161d.b(r8, r9, r10, r11, true);
    L14:
        HashSet r15 = this.J.f158a;
        if (r15 == null) goto L42;
        Iterator r16 = r15.iterator();
    L18:
        if (r16.hasNext() == false) goto L52;
        ((d) r16.next()).f161d.b(r8, r9, r10, r11, true);
        goto L18
    L52:
        return;
    L42:
        return;
    L20:
        HashSet r17 = this.I.f158a;
        if (r17 == null) goto L26;
        Iterator r18 = r17.iterator();
    L24:
        if (r18.hasNext() == false) goto L26;
        ((d) r18.next()).f161d.b(r8, r9, r10, r11, true);
    L26:
        HashSet r19 = this.K.f158a;
        if (r19 == null) goto L32;
        Iterator r110 = r19.iterator();
    L30:
        if (r110.hasNext() == false) goto L32;
        ((d) r110.next()).f161d.b(r8, r9, r10, r11, true);
    L32:
        HashSet r111 = this.L.f158a;
        if (r111 == null) goto L51;
        Iterator r112 = r111.iterator();
    L36:
        if (r112.hasNext() == false) goto L53;
        ((d) r112.next()).f161d.b(r8, r9, r10, r11, true);     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        throw th;
    L53:
        return;
    L51:
        return;
    L4:
        if (r10.contains(this) == true) goto L6;
        return;
    L6:
        l.a(r8, r9, this);
        r10.remove(this);
        c(r9, r8.S(64));
        goto L7
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20061. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public void c(y1.d r63, boolean r64) {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0004: IGET (r0v0 ?? I:a2.d) = (r62v0 'this' a2.e A[IMMUTABLE_TYPE, THIS]) A[DECLARE_VAR] a2.e.H a2.d in method: a2.e.c(y1.d, boolean):void, file: classes.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:348)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.ArgType.getPrimitiveType()" because "type" is null
            	at jadx.core.codegen.ClassGen.useType(ClassGen.java:564)
            	at jadx.core.codegen.InsnGen.useType(InsnGen.java:269)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:166)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:159)
            	at jadx.core.codegen.InsnGen.assignVar(InsnGen.java:152)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:299)
            	... 11 more
            */
        /*
            Method dump skipped, instruction units count: 2006
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.e.c(y1.d, boolean):void");
    }

    public boolean d() {
        if (this.f178f0 == 8) goto L5;
        return true;
    L5:
        return false;
    }

    public final void e(y1.d r29, boolean r30, boolean r31, boolean r32, boolean r33, y1.g r34, y1.g r35, int r36, boolean r37, d r38, d r39, int r40, int r41, int r42, int r43, float r44, boolean r45, boolean r46, boolean r47, boolean r48, boolean r49, int r50, int r51, int r52, int r53, float r54, boolean r55) {
        int r8 = r52;
        int r9 = r53;
        y1.g r10 = r29.k(r38);
        y1.g r11 = r29.k(r39);
        y1.g r12 = r29.k(r38.f163f);
        y1.g r13 = r29.k(r39.f163f);
        boolean r16 = r38.h();
        boolean r17 = r39.h();
        boolean r14 = h();
        if (r17 == false) goto L5;
        int r18 = (r16 ? 1 : 0) + 1;
    L6:
        if (r14 == false) goto L8;
        r18 = r18 + 1;
    L8:
        int r15 = r18;
        if (r45 == false) goto L11;
        int r19 = 3;
    L12:
        if (r36 == 0) goto L349;
        int r20 = r36 - 1;
        if (r20 != 0) goto L16;
    L19:
        boolean r21 = false;
    L23:
        int r110 = this.f181h;
        boolean r22 = r21;
        if (r110 == (-1)) goto L27;
        if (r30 == false) goto L27;
        this.f181h = -1;
        r41 = r110;
        r22 = false;
    L27:
        int r111 = this.f183i;
        if (r111 == (-1)) goto L31;
        if (r30 == true) goto L31;
        this.f183i = -1;
        r22 = false;
    L32:
        int r410 = r111;
        if (this.f178f0 != 8) goto L35;
        int r23 = 0;
        r22 = false;
    L36:
        if (r55 == false) goto L41;
        if (r16 == true) goto L42;
        if (r17 == true) goto L42;
        if (r14 == true) goto L42;
        r29.d(r10, r40);
    L42:
        if (r16 == false) goto L41;
        if (r17 == true) goto L41;
        int r112 = 8;
        r29.e(r10, r12, r38.e(), 8);
    L45:
        if (r22 == true) goto L57;
        if (r37 == false) goto L53;
        r29.e(r11, r10, 0, 3);
        if (r42 <= 0) goto L51;
        r29.f(r11, r10, r42, r112);
    L51:
        if (r43 >= Integer.MAX_VALUE) goto L55;
        r29.g(r11, r10, r43, r112);
    L55:
        int r113 = r8;
    L102:
        if (r55 == false) goto L323;
        if (r47 == false) goto L105;
        char r24 = 2;
        char r27 = 1;
    L324:
        if (r15 >= r24) goto L357;
        if (r31 == false) goto L358;
        if (r33 == false) goto L359;
        r29.f(r10, r34, 0, 8);
        d r25 = this.L;
        if (r30 == false) goto L330;
    L333:
        boolean r114 = true;
    L334:
        if (r30 == true) goto L344;
        d r26 = r25.f163f;
        if (r26 == null) goto L344;
        e r28 = r26.f161d;
        if (r28.V == 0.0f) goto L360;
        int[] r56 = r28.f196o0;
        if (r56[0] == 3) goto L342;
        return;
    L342:
        if (r56[r27] == 3) goto L346;
        return;
    L346:
        r29.f(r35, r11, 0, 8);
        return;
    L360:
        return;
    L344:
        if (r114 == true) goto L346;
        return;
    L330:
        if (r25.f163f == null) goto L333;
        r114 = false;
        goto L334
    L359:
        return;
    L358:
        return;
    L357:
        return;
    L105:
        if (r16 == true) goto L110;
        if (r17 == true) goto L110;
        if (r14 == true) goto L110;
        y1.g r57 = r13;
    L313:
        boolean r115 = r31;
    L312:
        int r116 = 5;
    L314:
        if (r115 == false) goto L354;
        if (r33 == true) goto L317;
        return;
    L317:
        if (r39.f163f == null) goto L319;
        int r58 = r39.e();
    L320:
        if (r57 == r35) goto L356;
        r29.f(r35, r11, r58, r116);
        return;
    L356:
        return;
    L319:
        r58 = 0;
        goto L320
    L354:
        return;
    L110:
        if (r16 == false) goto L119;
        if (r17 == true) goto L119;
        e r59 = r38.f163f.f161d;
        if (r31 == true) goto L115;
    L117:
        int r60 = 5;
    L118:
        r115 = r31;
        r39 = r39;
        r11 = r11;
        r33 = r33;
        r116 = r60;
        r57 = r13;
        goto L314
    L115:
        if ((r59 instanceof b) == false) goto L117;
        r60 = 8;
    L119:
        if (r16 == true) goto L125;
        if (r17 == false) goto L125;
        y1.g r61 = r13;
        r29.e(r11, r61, -r39.e(), 8);
        if (r31 == false) goto L124;
        r29.f(r10, r34, 0, 5);
    L124:
        r57 = r61;
    L125:
        r61 = r13;
        if (r16 == false) goto L124;
        if (r17 == false) goto L124;
        e r62 = r38.f163f.f161d;
        r39 = r39;
        e r63 = r39.f163f.f161d;
        e r117 = this.S;
        int r118 = 6;
        if (r22 == false) goto L202;
        if (r19 != 0) goto L150;
        if (r9 != 0) goto L140;
        if (r113 != 0) goto L140;
        if (r12.f10740x == true) goto L136;
    L139:
        int r310 = 8;
        int r119 = 8;
        boolean r120 = false;
        boolean r121 = true;
        boolean r210 = false;
    L142:
        if ((r62 instanceof b) == false) goto L144;
    L148:
        int r64 = r310;
        r19 = r19;
        boolean r211 = r120;
        boolean r212 = r121;
        int r122 = 6;
        int r123 = 4;
    L147:
        r35 = r35;
    L216:
        if (r210 == false) goto L220;
        if (r12 != r61) goto L220;
        if (r62 == r117) goto L220;
        boolean r213 = false;
        boolean r214 = false;
    L221:
        if (r211 == false) goto L230;
        if (r22 == true) goto L228;
        if (r46 == true) goto L228;
        if (r48 == true) goto L228;
        if (r12 != r34) goto L228;
        if (r61 != r35) goto L228;
        r115 = false;
        int r215 = 8;
        int r216 = 8;
        boolean r217 = false;
    L229:
        y1.g r218 = r11;
        r29.b(r10, r12, r38.e(), r44, r61, r11, r39.e(), r216);
        r64 = r215;
        r213 = r217;
    L232:
        if (this.f178f0 != 8) goto L240;
        HashSet r65 = r39.f158a;
        if (r65 != null) goto L237;
        return;
    L237:
        if (r65.size() > 0) goto L240;
        return;
    L240:
        r57 = r61;
        if (r214 == false) goto L251;
        if (r115 == false) goto L250;
        if (r12 == r57) goto L250;
        if (r22 == true) goto L250;
        if ((r62 instanceof b) == false) goto L248;
    L249:
        r64 = 6;
        goto L250
    L248:
        if ((r63 instanceof b) == true) goto L249;
    L250:
        r29.f(r10, r12, r38.e(), r64);
        r11 = r218;
        r29.g(r11, r57, -r39.e(), r64);
    L252:
        if (r115 == false) goto L261;
        if (r49 == false) goto L261;
        if ((r62 instanceof b) == true) goto L261;
        if ((r63 instanceof b) == true) goto L261;
        e r66 = r117;
        if (r63 == r66) goto L262;
        r64 = 6;
        int r67 = 6;
        r213 = true;
    L263:
        if (r213 == false) goto L295;
        if (r212 == false) goto L285;
        if (r48 == false) goto L267;
        if (r32 == false) goto L285;
    L267:
        if (r62 == r66) goto L272;
        if (r63 == r66) goto L272;
        r118 = r67;
    L272:
        if ((r62 instanceof i) == false) goto L274;
    L275:
        r118 = 5;
    L277:
        if ((r62 instanceof b) == false) goto L279;
    L280:
        r118 = 5;
    L281:
        if (r48 == false) goto L283;
        int r68 = 5;
    L284:
        r67 = Math.max(r68, r67);
        goto L285
    L283:
        r68 = r118;
        goto L284
    L279:
        if ((r63 instanceof b) == false) goto L281;
    L274:
        if ((r63 instanceof i) == false) goto L277;
    L285:
        if (r115 == false) goto L293;
        int r69 = Math.min(r64, r67);
        if (r45 == false) goto L292;
        if (r48 == true) goto L292;
        if (r62 == r66) goto L291;
        if (r63 != r66) goto L292;
    L291:
        int r124 = 4;
    L294:
        r29.e(r10, r12, r38.e(), r124);
        r29.e(r11, r57, -r39.e(), r124);
    L292:
        r124 = r69;
        goto L294
    L293:
        r124 = r67;
    L295:
        if (r115 == true) goto L297;
    L302:
        if (r115 == false) goto L312;
        if (r22 == false) goto L312;
        if (r42 != 0) goto L312;
        if (r113 != 0) goto L312;
        if (r22 == true) goto L308;
    L311:
        r29.f(r11, r10, 0, 5);
        goto L312
    L308:
        if (r19 != 3) goto L311;
        r29.f(r11, r10, 0, 8);
        goto L312
    L297:
        if (r34 != r12) goto L299;
        int r70 = r38.e();
    L300:
        if (r12 == r34) goto L302;
        r29.f(r10, r34, r70, 5);
        goto L302
    L299:
        r70 = 0;
    L262:
        r67 = r123;
    L261:
        r66 = r117;
        goto L262
    L251:
        r11 = r218;
    L228:
        r216 = r122;
        r217 = r213;
        r115 = r31;
        r215 = r64;
        goto L229
    L230:
        r218 = r11;
        r115 = r31;
    L220:
        r214 = r210;
        r213 = true;
        goto L221
    L144:
        if ((r63 instanceof b) == true) goto L148;
        r64 = r310;
        r211 = r120;
        r212 = r121;
        r122 = 6;
        r123 = r119;
        r19 = r19;
        goto L147
    L136:
        if (r61.f10740x == false) goto L139;
        r29.e(r10, r12, r38.e(), 8);
        r29.e(r11, r61, -r39.e(), 8);
        return;
    L140:
        r310 = 5;
        r119 = 5;
        r120 = true;
        r121 = false;
        r210 = true;
        goto L142
    L150:
        if (r19 != 2) goto L161;
        if ((r62 instanceof b) == false) goto L154;
    L158:
        r64 = 5;
    L159:
        r122 = 6;
        r123 = 4;
    L157:
        r210 = true;
        r211 = true;
        r212 = false;
        goto L147
    L154:
        if ((r63 instanceof b) == true) goto L158;
        r19 = r19;
        r64 = 5;
        r122 = 6;
        r123 = 5;
        goto L157
    L161:
        if (r19 != 1) goto L164;
        r64 = 8;
        goto L159
    L164:
        if (r19 != 3) goto L199;
        r19 = r19;
        if (this.z != (-1)) goto L175;
        r35 = r35;
        r64 = 8;
        if (r48 == false) goto L174;
        if (r31 == false) goto L173;
        r122 = 5;
    L171:
        r123 = 5;
    L172:
        r210 = true;
        r211 = true;
        r212 = true;
        goto L216
    L173:
        r122 = 4;
        goto L171
    L174:
        r122 = 8;
        goto L171
    L175:
        if (r45 == false) goto L186;
        if (r51 == 2) goto L183;
        if (r51 == 1) goto L183;
        r64 = 8;
        int r125 = 5;
    L184:
        r123 = r125;
        r122 = 6;
        r210 = true;
        r211 = true;
        r212 = true;
    L183:
        r64 = 5;
        r125 = 4;
        goto L184
    L186:
        if (r9 <= 0) goto L188;
        r35 = r35;
        r64 = 5;
        r122 = 6;
        goto L171
    L188:
        if (r9 != 0) goto L198;
        if (r113 != 0) goto L198;
        if (r48 == true) goto L192;
        r35 = r35;
        r64 = 5;
        r122 = 6;
        r123 = 8;
        goto L172
    L192:
        if (r62 == r117) goto L195;
        if (r63 == r117) goto L195;
        r64 = 4;
    L197:
        r122 = 6;
        r123 = 4;
    L195:
        r64 = 5;
    L198:
        r64 = 5;
        goto L197
    L199:
        r64 = 5;
        r122 = 6;
        r123 = 4;
        r210 = false;
        r211 = false;
    L200:
        r212 = false;
        goto L216
    L202:
        if (r12.f10740x == true) goto L204;
    L215:
        r64 = 5;
        r122 = 6;
        r123 = 4;
        r210 = true;
        r211 = true;
        goto L200
    L204:
        if (r61.f10740x == false) goto L215;
        r29.b(r10, r12, r38.e(), r44, r61, r11, r39.e(), 8);
        if (r31 == false) goto L350;
        if (r33 == true) goto L209;
        return;
    L209:
        if (r39.f163f == null) goto L211;
        int r126 = r39.e();
    L212:
        if (r61 == r35) goto L352;
        r29.f(r35, r11, r126, 5);
        return;
    L352:
        return;
    L211:
        r126 = 0;
        goto L212
    L350:
        return;
    L323:
        r27 = 1;
        r24 = 2;
        goto L324
    L53:
        r29.e(r11, r10, r23, r112);
        goto L55
    L57:
        if (r15 == 2) goto L67;
        if (r45 == true) goto L67;
        if (r19 == 1) goto L62;
        if (r19 != 0) goto L67;
    L62:
        int r71 = Math.max(r8, r23);
        if (r9 <= 0) goto L65;
        r71 = Math.min(r9, r71);
    L65:
        r29.e(r11, r10, r71, 8);
        r33 = r33;
        r15 = r15 == true ? 1 : 0;
        r113 = r8;
        r22 = false;
    L67:
        if (r8 != (-2)) goto L69;
        r8 = r23;
    L69:
        if (r9 != (-2)) goto L71;
        r9 = r23;
    L71:
        if (r23 <= 0) goto L76;
        if (r19 == 1) goto L76;
        r23 = 0;
    L76:
        if (r8 <= 0) goto L79;
        r29.f(r11, r10, r8, 8);
        r23 = Math.max(r23, r8);
    L79:
        if (r9 <= 0) goto L85;
        if (r31 == false) goto L83;
        if (r19 != 1) goto L83;
    L84:
        r23 = Math.min(r23, r9);
    L83:
        r29.g(r11, r10, r9, 8);
    L85:
        if (r19 != 1) goto L90;
        if (r31 == false) goto L88;
        r29.e(r11, r10, r23, 8);
        goto L55
    L88:
        r29.e(r11, r10, r23, 5);
        r29.g(r11, r10, r23, 8);
        goto L55
    L90:
        if (r19 != 2) goto L101;
        int r72 = r38.f162e;
        if (r72 == 3) goto L96;
        if (r72 == 5) goto L96;
        y1.g r73 = r29.k(this.S.j(2));
        y1.g r74 = r29.k(this.S.j(4));
    L97:
        y1.c r127 = r29.l();
        r127.f10709d.g(r11, -1.0f);
        r127.f10709d.g(r10, 1.0f);
        r127.f10709d.g(r74, r54);
        r127.f10709d.g(r73, -r54);
        r29.c(r127);
        if (r31 == false) goto L55;
        r22 = false;
    L96:
        r73 = r29.k(this.S.j(3));
        r74 = r29.k(this.S.j(5));
        goto L97
    L101:
        r15 = r15 == true ? 1 : 0;
        r113 = r8;
        r33 = true;
    L41:
        r112 = 8;
        goto L45
    L35:
        r23 = r410;
    L31:
        r111 = r41;
        goto L32
    L16:
        if (r20 == 1) goto L19;
        if (r20 != 2) goto L19;
        if (r19 == 4) goto L19;
        r21 = true;
        goto L23
    L349:
        throw null;
    L11:
        r19 = r50;
        goto L12
    L5:
        r18 = r16 ? 1 : 0;
        goto L6
    }

    public final void f(int r11, e r12, int r13, int r14) {
        if (r11 != 7) goto L43;
        if (r13 != 7) goto L29;
        d r15 = j(2);
        d r16 = j(4);
        d r17 = j(3);
        d r8 = j(5);
        boolean r9 = true;
        if (r15 != null) goto L8;
    L9:
        if (r16 != null) goto L11;
    L13:
        f(2, r12, 2, 0);
        f(4, r12, 4, 0);
        boolean r18 = true;
    L14:
        if (r17 != null) goto L16;
    L17:
        if (r8 != null) goto L19;
    L21:
        f(3, r12, 3, 0);
        f(5, r12, 5, 0);
    L22:
        if (r18 == false) goto L25;
        if (r9 == false) goto L25;
        d r19 = j(7);
        d r110 = r12.j(7);
    L37:
        r19.a(r110, 0);
        return;
    L25:
        if (r18 == false) goto L27;
        r19 = j(8);
        r110 = r12.j(8);
        goto L37
    L27:
        if (r9 == false) goto L90;
        r19 = j(9);
        r110 = r12.j(9);
        goto L37
    L90:
        return;
    L19:
        if (r8.h() == false) goto L21;
    L20:
        r9 = false;
        goto L22
    L16:
        if (r17.h() == true) goto L20;
    L11:
        if (r16.h() == false) goto L13;
    L12:
        r18 = false;
        goto L14
    L8:
        if (r15.h() == true) goto L12;
    L29:
        if (r13 == 2) goto L38;
        if (r13 == 4) goto L38;
        if (r13 == 3) goto L34;
        if (r13 == 5) goto L34;
        return;
    L34:
        f(3, r12, r13, 0);
        f(5, r12, r13, 0);
    L35:
        r19 = j(7);
    L36:
        r110 = r12.j(r13);
    L38:
        f(2, r12, r13, 0);
        f(4, r12, r13, 0);     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        throw th;
    L43:
        if (r11 != 8) goto L47;
        if (r13 == 2) goto L46;
        if (r13 != 4) goto L47;
    L46:
        d r111 = j(2);
        r110 = r12.j(r13);
        d r112 = j(4);
        r111.a(r110, 0);
        r112.a(r110, 0);
        r19 = j(8);
    L47:
        if (r11 != 9) goto L51;
        if (r13 == 3) goto L50;
        if (r13 != 5) goto L51;
    L50:
        d r113 = r12.j(r13);
        j(3).a(r113, 0);
        j(5).a(r113, 0);
        j(9).a(r113, 0);
        return;
    L51:
        if (r11 != 8) goto L54;
        if (r13 != 8) goto L54;
        j(2).a(r12.j(2), 0);
        j(4).a(r12.j(4), 0);
        r19 = j(8);
    L54:
        if (r11 != 9) goto L57;
        if (r13 != 9) goto L57;
        j(3).a(r12.j(3), 0);
        j(5).a(r12.j(5), 0);
        r19 = j(9);
    L57:
        d r10 = j(r11);
        d r114 = r12.j(r13);
        if (r10.i(r114) == true) goto L60;
        return;
    L60:
        if (r11 != 6) goto L66;
        d r115 = j(3);
        d r116 = j(5);
        if (r115 == null) goto L64;
        r115.j();
    L64:
        if (r116 == null) goto L86;
        r116.j();
    L86:
        r10.a(r114, r14);
        return;
    L66:
        if (r11 == 3) goto L77;
        if (r11 == 5) goto L77;
        if (r11 == 2) goto L71;
        if (r11 != 4) goto L86;
    L71:
        d r117 = j(7);
        if (r117.f163f == r114) goto L74;
        r117.j();
    L74:
        d r118 = j(r11).f();
        d r119 = j(8);
        if (r119.h() == false) goto L86;
    L76:
        r118.j();
        r119.j();
    L77:
        d r120 = j(6);
        if (r120 == null) goto L80;
        r120.j();
    L80:
        d r121 = j(7);
        if (r121.f163f == r114) goto L83;
        r121.j();
    L83:
        r118 = j(r11).f();
        r119 = j(9);
        if (r119.h() == false) goto L86;
        goto L86
    }

    public final void g(d r8, d r9, int r10) {
        if (r8.f161d != this) goto L6;
        e r11 = r9.f161d;
        f(r8.f162e, r11, r9.f162e, r10);
        return;
    }

    public final void h(y1.d r8) {
        r8.k(this.H);
        r8.k(this.I);
        r8.k(this.J);
        r8.k(this.K);
        if (this.Z <= 0) goto L6;
        r8.k(this.L);
        return;
    }

    public final void i() {
        if (this.f173d != null) goto L6;
        b2.k r8 = new b2.k(this);
        r8.f2307h.f2271e = 4;
        r8.f2308i.f2271e = 5;
        r8.f2305f = 0;
        this.f173d = r8;
    L6:
        if (this.f175e != null) goto L9;
        b2.m r9 = new b2.m(this);
        b2.f r10 = new b2.f(r9);
        r9.f2284k = r10;
        r9.f2285l = null;
        r9.f2307h.f2271e = 6;
        r9.f2308i.f2271e = 7;
        r10.f2271e = 8;
        r9.f2305f = 1;
        this.f175e = r9;
        return;
    }

    public d j(int r8) {
        if (r8 != 0) goto L5;
        throw null;
    L5:
        switch((r8 - 1)) {
            case 0: goto L24;
            case 1: goto L23;
            case 2: goto L21;
            case 3: goto L19;
            case 4: goto L17;
            case 5: goto L15;
            case 6: goto L13;
            case 7: goto L11;
            case 8: goto L9;
            default: goto L7;
        };
    L24:
        return null;
    L7:
        throw new AssertionError(a.y(r8));
    L9:
        return this.N;
    L11:
        return this.M;
    L13:
        return this.O;
    L15:
        return this.L;
    L17:
        return this.K;
    L19:
        return this.J;
    L21:
        return this.I;
    L23:
        return this.H;
    }

    public final int k(int r8) {
        int[] r9 = this.f196o0;
        if (r8 != 0) goto L7;
        return r9[0];
    L7:
        if (r8 == 1) goto L9;
        return 0;
    L9:
        return r9[1];
    }

    public final int l() {
        if (this.f178f0 != 8) goto L7;
        return 0;
    L7:
        return this.U;
    }

    public final e m(int r8) {
        if (r8 != 0) goto L10;
        d r9 = this.J;
        d r10 = r9.f163f;
        if (r10 != null) goto L6;
        return null;
    L6:
        if (r10.f163f == r9) goto L8;
        return null;
    L8:
        return r10.f161d;
    L10:
        if (r8 != 1) goto L20;
        d r11 = this.K;
        d r12 = r11.f163f;
        if (r12 != null) goto L14;
        return null;
    L14:
        if (r12.f163f == r11) goto L16;
        return null;
    L16:
        return r12.f161d;
    L20:
        return null;
    }

    public final e n(int r8) {
        if (r8 != 0) goto L10;
        d r9 = this.H;
        d r10 = r9.f163f;
        if (r10 != null) goto L6;
        return null;
    L6:
        if (r10.f163f == r9) goto L8;
        return null;
    L8:
        return r10.f161d;
    L10:
        if (r8 != 1) goto L20;
        d r11 = this.I;
        d r12 = r11.f163f;
        if (r12 != null) goto L14;
        return null;
    L14:
        if (r12.f163f == r11) goto L16;
        return null;
    L16:
        return r12.f161d;
    L20:
        return null;
    }

    public final int o() {
        if (this.f178f0 != 8) goto L7;
        return 0;
    L7:
        return this.T;
    }

    public final int p() {
        e r8 = this.S;
        if (r8 == null) goto L9;
        if ((r8 instanceof f) == false) goto L9;
        return ((f) r8).f213w0 + this.X;
    L9:
        return this.X;
    }

    public final int q() {
        e r8 = this.S;
        if (r8 == null) goto L9;
        if ((r8 instanceof f) == false) goto L9;
        return ((f) r8).f214x0 + this.Y;
    L9:
        return this.Y;
    }

    public final boolean r(int r8) {
        if (r8 != 0) goto L17;
        if (this.H.f163f == null) goto L7;
        int r9 = 1;
    L9:
        if (this.J.f163f == null) goto L11;
        int r10 = 1;
    L13:
        if ((r9 + r10) >= 2) goto L32;
        return true;
    L32:
        return false;
    L11:
        r10 = 0;
        goto L13
    L7:
        r9 = 0;
        goto L9
    L17:
        if (this.I.f163f == null) goto L19;
        int r11 = 1;
    L21:
        if (this.K.f163f == null) goto L23;
        int r12 = 1;
    L24:
        int r13 = r11 + r12;
        if (this.L.f163f == null) goto L27;
        int r14 = 1;
    L29:
        if ((r13 + r14) >= 2) goto L33;
        return true;
    L33:
        return false;
    L27:
        r14 = 0;
        goto L29
    L23:
        r12 = 0;
        goto L24
    L19:
        r11 = 0;
        goto L21
    }

    public final boolean s(int r8, int r9) {
        if (r8 != 0) goto L17;
        d r10 = this.H;
        d r11 = r10.f163f;
        if (r11 != null) goto L7;
    L30:
        return false;
    L7:
        if (r11.f160c == false) goto L30;
        d r12 = this.J;
        d r13 = r12.f163f;
        if (r13 == null) goto L30;
        if (r13.f160c == false) goto L30;
        int r14 = r13.d() - r12.e();
        int r15 = r10.f163f.d();
        if ((r14 - (r10.e() + r15)) >= r9) goto L31;
        return false;
    L31:
        return true;
    L17:
        d r16 = this.I;
        d r17 = r16.f163f;
        if (r17 == null) goto L30;
        if (r17.f160c == false) goto L30;
        d r18 = this.K;
        d r19 = r18.f163f;
        if (r19 == null) goto L30;
        if (r19.f160c == false) goto L30;
        int r20 = r19.d() - r18.e();
        int r21 = r16.f163f.d();
        if ((r20 - (r16.e() + r21)) >= r9) goto L32;
        return false;
    L32:
        return true;
    }

    public final void t(int r8, e r9, int r10, int r11, int r12) {
        j(r8).b(r9.j(r10), r11, r12, true);
    }

    public String toString() {
        String r8 = "";
        StringBuilder r9 = a.r("");
        if (this.f180g0 == null) goto L5;
        r8 = a.q(new StringBuilder("id: "), this.f180g0, " ");
    L5:
        r9.append(r8);
        r9.append("(");
        r9.append(this.X);
        r9.append(", ");
        r9.append(this.Y);
        r9.append(") - (");
        r9.append(this.T);
        r9.append(" x ");
        r9.append(this.U);
        r9.append(")");
        return r9.toString();
    }

    public final boolean u(int r8) {
        int r9 = r8 * 2;
        d[] r10 = this.P;
        d r11 = r10[r9];
        d r12 = r11.f163f;
        if (r12 != null) goto L5;
    L11:
        return false;
    L5:
        if (r12.f163f == r11) goto L11;
        d r13 = r10[r9 + 1];
        d r14 = r13.f163f;
        if (r14 == null) goto L11;
        if (r14.f163f != r13) goto L11;
        return true;
    }

    public final boolean v() {
        d r8 = this.H;
        d r9 = r8.f163f;
        if (r9 != null) goto L5;
    L6:
        d r10 = this.J;
        d r11 = r10.f163f;
        if (r11 != null) goto L9;
        return false;
    L9:
        if (r11.f163f != r10) goto L15;
        return true;
    L15:
        return false;
    L5:
        if (r9.f163f != r8) goto L6;
        return true;
    }

    public final boolean w() {
        d r8 = this.I;
        d r9 = r8.f163f;
        if (r9 != null) goto L5;
    L6:
        d r10 = this.K;
        d r11 = r10.f163f;
        if (r11 != null) goto L9;
        return false;
    L9:
        if (r11.f163f != r10) goto L15;
        return true;
    L15:
        return false;
    L5:
        if (r9.f163f != r8) goto L6;
        return true;
    }

    public final boolean x() {
        if (this.f179g == true) goto L5;
    L7:
        return false;
    L5:
        if (this.f178f0 == 8) goto L7;
        return true;
    }

    public boolean y() {
        if (this.f185j == false) goto L5;
    L10:
        return true;
    L5:
        if (this.H.f160c == true) goto L7;
    L9:
        return false;
    L7:
        if (this.J.f160c == false) goto L9;
        goto L9
    }

    public boolean z() {
        if (this.f187k == false) goto L5;
    L10:
        return true;
    L5:
        if (this.I.f160c == true) goto L7;
    L9:
        return false;
    L7:
        if (this.K.f160c == false) goto L9;
        goto L9
    }
}
