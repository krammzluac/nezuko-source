package g1;

import androidx.compose.ui.platform.AndroidComposeView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f4503a = null;

    static {
        f4503a = new f();
    }

    public static final long a(float r8, boolean r9) {
        long r10 = Float.floatToIntBits(r8);
        if (r9 == false) goto L5;
        long r11 = 1;
    L7:
        return (r11 & 4294967295L) | (r10 << 32);
    L5:
        r11 = 0;
        goto L7
    }

    public static final void b(d0.h r8, n0.n r9) {
        d0.h r10 = q(r9).m();
        int r11 = r10.f3809u;
        if (r11 <= 0) goto L7;
        int r12 = r11 - 1;
        Object[] r13 = r10.f3807s;
    L5:
        r8.b(((i0) r13[r12]).P.f4611e);
        r12 = r12 - 1;
        if (r12 >= 0) goto L5;
        return;
    }

    public static final int c(q0 r8, e1.a r9) {
        q0 r10 = r8.Q();
        if (r10 == null) goto L19;
        if (r8.U().c().containsKey(r9) == false) goto L9;
        Integer r11 = (Integer) r8.U().c().get(r9);
        if (r11 != null) goto L20;
        return Integer.MIN_VALUE;
    L20:
        return r11.intValue();
    L9:
        int r12 = r10.P(r9);
        if (r12 == Integer.MIN_VALUE) goto L22;
        r10.f4579w = true;
        r8.f4580x = true;
        r8.Y();
        r10.f4579w = false;
        r8.f4580x = false;
        if ((r9 instanceof e1.k) == false) goto L16;
        long r13 = r10.W();
        int r14 = w1.g.f9610c;
        long r15 = r13 & 4294967295L;
    L21:
        return r12 + ((int) r15);
    L16:
        long r16 = r10.W();
        int r17 = w1.g.f9610c;
        r15 = r16 >> 32;
        goto L21
    L22:
        return Integer.MIN_VALUE;
    L19:
        throw new IllegalStateException(("Child of " + r8 + " cannot be null when calculating alignment line").toString());
    }

    public static final n0.n d(n r8, int r9) {
        n0.n r10 = ((n0.n) r8).f6639s.f6643w;
        if (r10 != null) goto L6;
        return null;
    L6:
        if ((r10.f6641u & r9) == 0) goto L21;
    L8:
        if (r10 == null) goto L22;
        int r11 = r10.f6640t;
        if ((r11 & 2) != 0) goto L23;
        if ((r11 & r9) != 0) goto L16;
        r10 = r10.f6643w;
        goto L8
    L16:
        return r10;
    L23:
        return null;
    L22:
        return null;
    L21:
        return null;
    }

    public static final void e(i0 r8, d0.h r9, g r10) {
        d0.h r11 = r8.m();
        int r12 = r11.f3809u;
        if (r12 <= 0) goto L11;
        Object[] r13 = r11.f3807s;
        int r14 = 0;
    L5:
        i0 r15 = (i0) r13[r14];
        int r16 = r9.f3809u;
        Object r17 = r10.invoke(r15);
        if (r16 > r14) goto L8;
        r9.b(r17);
    L9:
        r14 = r14 + 1;
        if (r14 < r12) goto L5;
    L8:
        Object[] r18 = r9.f3807s;
        Object r19 = r18[r14];
        r18[r14] = r17;
    L11:
        r9.n(r8.i().size(), r9.f3809u);
    }

    public static final ArrayList f(n r8, int r9) {
        n0.n r10 = ((n0.n) r8).f6639s;
        if (r10.B == false) goto L23;
        n0.n r11 = r10.f6642v;
        i0 r12 = q(r8);
        ArrayList r13 = null;
    L5:
        if (r12 == null) goto L21;
        if ((r12.P.f4611e.f6641u & r9) == 0) goto L15;
    L8:
        if (r11 == null) goto L15;
        if ((r11.f6640t & r9) == 0) goto L14;
        if (r13 != null) goto L13;
        r13 = new ArrayList();
    L13:
        r13.add(r11);
    L14:
        r11 = r11.f6642v;
    L15:
        r12 = r12.k();
        if (r12 == null) goto L20;
        x0 r14 = r12.P;
        if (r14 == null) goto L20;
        r11 = r14.f4610d;
    L20:
        r11 = null;
        goto L5
    L21:
        return r13;
    L23:
        throw new IllegalStateException("Check failed.".toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x00fa -> B:53:0x00e0). Please report as a decompilation issue!!! */
    public static final void g(n0.n r8, int r9) {
        if (r8.B == false) goto L78;
        if ((r8.f6640t & 2) == 0) goto L14;
        if ((r8 instanceof a0) == false) goto L14;
        q((a0) r8).s();
        if (r9 != 2) goto L14;
        c1 r10 = p(r8, 2);
        r10.B = true;
        if (r10.Q == null) goto L14;
        r10.t0(null, false);
    L14:
        if ((r8.f6640t & 256) == 0) goto L19;
        if ((r8 instanceof p) == false) goto L19;
        q(r8).s();
    L19:
        if ((r8.f6640t & 4) == 0) goto L24;
        if ((r8 instanceof o) == false) goto L24;
        l((o) r8);
    L24:
        if ((r8.f6640t & 8) == 0) goto L29;
        if ((r8 instanceof q1) == false) goto L29;
        ((AndroidComposeView) r((q1) r8)).y();
    L29:
        if ((r8.f6640t & 64) == 0) goto L36;
        if ((r8 instanceof m1) == false) goto L36;
        p0 r11 = q((m1) r8).Q;
        r11.f4573k.B = true;
        m0 r12 = r11.f4574l;
        if (r12 == null) goto L36;
        r12.E = true;
    L36:
        if ((r8.f6640t & 1024) == 0) goto L43;
        if ((r8 instanceof q0.q) == false) goto L43;
        if (r9 != 2) goto L41;
        r8.m();
        goto L43
    L41:
        q0.g r13 = (q0.g) r(r8).getFocusOwner();
        r13.getClass();
        q0.d r14 = r13.f7351b;
        r14.getClass();
        Set r15 = (Set) r14.f7340t;
        r14.a(r15, (q0.q) r8);
    L43:
        if ((r8.f6640t & 2048) == 0) goto L71;
        if ((r8 instanceof q0.j) == false) goto L71;
        q0.j r16 = (q0.j) r8;
        i.f4507b = null;
        r16.f(i.f4506a);
        if (i.f4507b == null) goto L71;
        if (r9 != 2) goto L69;
        n0.n r17 = ((n0.n) r16).f6639s;
        if (r17.B == false) goto L68;
        d0.h r18 = new d0.h();
        r18.f3807s = new n0.n[16];
        r18.f3809u = 0;
        n0.n r19 = r17.f6643w;
        if (r19 != null) goto L54;
    L53:
        b(r18, r17);
    L56:
        if (r18.k() == false) goto L71;
        r17 = (n0.n) r18.m(r18.f3809u - 1);
        if ((r17.f6641u & 1024) == 0) goto L53;
    L60:
        if (r17 == null) goto L56;
        if ((r17.f6640t & 1024) != 0) goto L64;
        r17 = r17.f6643w;
        goto L60
    L64:
        if ((r17 instanceof q0.q) == false) goto L56;
        q0.g r20 = (q0.g) r(r16).getFocusOwner();
        r20.getClass();
        q0.d r21 = r20.f7351b;
        r21.getClass();
        Set r22 = (Set) r21.f7340t;
        r21.a(r22, (q0.q) r17);
        goto L56
    L54:
        r18.b(r19);
        goto L56
    L68:
        throw new IllegalStateException("Check failed.".toString());
    L69:
        q0.g r23 = (q0.g) r(r8).getFocusOwner();
        r23.getClass();
        q0.d r24 = r23.f7351b;
        r24.getClass();
        r24.a((Set) r24.f7342v, r16);
    L71:
        if ((r8.f6640t & 4096) != 0) goto L73;
        return;
    L73:
        if ((r8 instanceof q0.c) == false) goto L89;
        if (r9 == 2) goto L90;
        q0.e r25 = r(r8).getFocusOwner();
        q0.g r26 = (q0.g) r25;
        r26.getClass();
        q0.d r27 = r26.f7351b;
        r27.getClass();
        Set r28 = (Set) r27.f7341u;
        r27.a(r28, (q0.c) r8);
        return;
    L90:
        return;
    L89:
        return;
    L78:
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final int h(n0.m r8) {
        v4.d.m(r8, "element");
        if ((r8 instanceof e1.m) == false) goto L5;
        int r9 = 3;
    L7:
        if ((r8 instanceof p0.e) == false) goto L10;
        r9 = r9 | 4;
    L10:
        if ((r8 instanceof i1.g) == false) goto L13;
        r9 = r9 | 8;
    L13:
        if ((r8 instanceof b1.v) == false) goto L16;
        r9 = r9 | 16;
    L16:
        if ((r8 instanceof f1.d) == false) goto L18;
    L19:
        r9 = r9 | 32;
    L21:
        if ((r8 instanceof e1.z) == false) goto L24;
        r9 = r9 | 256;
    L24:
        if ((r8 instanceof e1.e0) == false) goto L27;
        r9 = r9 | 64;
    L27:
        if ((r8 instanceof e1.b0) == true) goto L32;
        if ((r8 instanceof e1.c0) == true) goto L32;
        return r9;
    L32:
        return r9 | 128;
    L18:
        if ((r8 instanceof f1.g) == false) goto L21;
    L5:
        r9 = 1;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final i1.f i(q1 r8) {
        v4.d.m(r8, "<this>");
        n0.n r9 = ((n0.n) r8).f6639s.f6643w;
        Object r10 = null;
        if (r9 != null) goto L6;
    L4:
        r9 = null;
    L14:
        if ((r9 instanceof q1) == false) goto L17;
        r10 = r9;
    L17:
        q1 r11 = (q1) r10;
        if (r11 == null) goto L45;
        if (r8.h().f5174u == true) goto L45;
        i1.f r12 = r8.h();
        r12.getClass();
        i1.f r13 = new i1.f();
        r13.f5173t = r12.f5173t;
        r13.f5174u = r12.f5174u;
        LinkedHashMap r14 = r13.f5172s;
        r14.putAll(r12.f5172s);
        i1.f r15 = i(r11);
        v4.d.m(r15, "peer");
        if (r15.f5173t == false) goto L26;
        r13.f5173t = true;
    L26:
        if (r15.f5174u == false) goto L28;
        r13.f5174u = true;
    L28:
        Iterator r16 = r15.f5172s.entrySet().iterator();
    L30:
        if (r16.hasNext() == false) goto L43;
        Map.Entry r17 = (Map.Entry) r16.next();
        i1.q r18 = (i1.q) r17.getKey();
        Object r19 = r17.getValue();
        if (r14.containsKey(r18) == false) goto L33;
        if ((r19 instanceof i1.a) == false) goto L30;
        Object r20 = r14.get(r18);
        v4.d.k(r20, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        i1.a r21 = (i1.a) r20;
        String r22 = r21.f5143a;
        if (r22 != null) goto L39;
        r22 = ((i1.a) r19).f5143a;
    L39:
        y6.a r23 = r21.f5144b;
        if (r23 != null) goto L42;
        r23 = ((i1.a) r19).f5144b;
    L42:
        r14.put(r18, new i1.a(r22, r23));
        goto L30
    L33:
        r14.put(r18, r19);
        goto L30
    L43:
        return r13;
    L45:
        return r8.h();
    L6:
        if ((r9.f6641u & 8) == 0) goto L4;
    L8:
        if (r9 == null) goto L4;
        if ((r9.f6640t & 8) != 0) goto L14;
        r9 = r9.f6643w;
        goto L8
    }

    public static final int j(int[] r8) {
        return Math.min(r8[2] - r8[0], r8[3] - r8[1]);
    }

    public static final boolean k(int r8) {
        if ((r8 & 128) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(o r8) {
        v4.d.m(r8, "<this>");
        if (((n0.n) r8).f6639s.B == false) goto L6;
        p(r8, 1).p0();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean m(n1 r8) {
        v4.d.m(r8, "<this>");
        return ((n0.n) r8).f6639s.B;
    }

    public static final n0.n n(n r8, int r9) {
        v4.d.m(r8, "<this>");
        n0.n r10 = ((n0.n) r8).f6639s;
        if (r10.B == false) goto L22;
        n0.n r11 = r10.f6642v;
        i0 r12 = q(r8);
    L6:
        if (r12 == null) goto L20;
        if ((r12.P.f4611e.f6641u & r9) == 0) goto L14;
    L9:
        if (r11 == null) goto L14;
        if ((r11.f6640t & r9) != 0) goto L12;
        r11 = r11.f6642v;
        goto L9
    L12:
        return r11;
    L14:
        r12 = r12.k();
        if (r12 == null) goto L19;
        x0 r13 = r12.P;
        if (r13 == null) goto L19;
        r11 = r13.f4610d;
    L19:
        r11 = null;
        goto L6
    L20:
        return null;
    L22:
        throw new IllegalStateException("Check failed.".toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o(n0.n r8, i7.a r9) {
        v4.d.m(r8, "<this>");
        v0 r10 = r8.f6644x;
        if (r10 != null) goto L5;
        r10 = new v0((d1) r8);
        r8.f6644x = r10;
    L5:
        r(r8).getSnapshotObserver().a(r10, g.D, r9);
    }

    public static final c1 p(n r8, int r9) {
        v4.d.m(r8, "$this$requireCoordinator");
        c1 r10 = ((n0.n) r8).f6639s.f6645y;
        v4.d.j(r10);
        if (r10.l0() == r8) goto L6;
        return r10;
    L6:
        if (k(r9) == false) goto L9;
        c1 r11 = r10.z;
        v4.d.j(r11);
        return r11;
    L9:
        return r10;
    }

    public static final i0 q(n r8) {
        v4.d.m(r8, "<this>");
        c1 r9 = ((n0.n) r8).f6639s.f6645y;
        if (r9 == null) goto L7;
        return r9.f4491y;
    L7:
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final j1 r(n r8) {
        v4.d.m(r8, "<this>");
        j1 r9 = q(r8).z;
        if (r9 == null) goto L6;
        return r9;
    L6:
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final j1 s(i0 r8) {
        v4.d.m(r8, "<this>");
        j1 r9 = r8.z;
        if (r9 == null) goto L6;
        return r9;
    L6:
        throw new IllegalStateException("LayoutNode should be attached to an owner".toString());
    }
}
