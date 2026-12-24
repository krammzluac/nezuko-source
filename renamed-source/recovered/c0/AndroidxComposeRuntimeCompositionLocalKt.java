// [reconstructed] Original obfuscated name: c0.e0
// [reconstructed] Recovered name: recovered.c0.AndroidxComposeRuntimeCompositionLocalKt (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `compositionLocalMap`, `providerValues`, `rememberManager`, `goo.gle/compose-feedback`; pemakaian `e0.z(value,policy)`=mutableStateOf, `e0.C(...)`=rememberUpdatedState, `e0.r(...)`=compositionLocalOf, `e0.H(changed)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.c0;

import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidxComposeRuntimeCompositionLocalKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l1 f2458a = new l1("provider");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l1 f2459b = new l1("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l1 f2460c = new l1("compositionLocalMap");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l1 f2461d = new l1("providerValues");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l1 f2462e = new l1("providers");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l1 f2463f = new l1("reference");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final w0 f2464g = new w0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f2465h = 0;

    public static final void A(kotlin.jvm.functions.Function1 cVar, kotlin.jvm.functions.Function1 cVar2, kotlin.jvm.functions.Function0 aVar) {
        recovered.g4.FirebaseInstallationsGMSBucket bVar = p2.f2583a;
        recovered.v4.DiDalamnyaXLong.m(cVar, "start");
        recovered.v4.DiDalamnyaXLong.m(cVar2, "done");
        recovered.g4.FirebaseInstallationsGMSBucket bVar2 = p2.f2584b;
        d0.h hVar = (d0.h) bVar2.s();
        if (hVar == null) {
            hVar = new d0.h();
            hVar.f3807s = new y6.e[16];
            hVar.f3809u = 0;
            bVar2.B(hVar);
        }
        try {
            hVar.b(new y6.e(cVar, cVar2));
            aVar.invoke();
        } finally {
            hVar.m(hVar.f3809u - 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c3 A[ADDED_TO_REGION, LOOP:1: B:37:0x00c3->B:46:0x00f9, LOOP_START, PHI: r1
      0x00c3: PHI (r1v8 int) = (r1v6 int), (r1v9 int) binds: [B:36:0x00c1, B:46:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    public static final o B(m mVar) {
        int[] iArr;
        Object obj;
        d0 d0Var = (d0) mVar;
        d0Var.U(-1165786124);
        d0Var.S(206, f2463f);
        if (d0Var.L) {
            l2.u(d0Var.F);
        }
        Object objA = d0Var.A();
        n nVar = objA instanceof n ? (n) objA : null;
        if (nVar == null) {
            nVar = new n(new o(d0Var, d0Var.M, d0Var.f2444p));
            d0Var.e0(nVar);
        }
        e0.e eVar = d0Var.H;
        if (eVar == null) {
            boolean z = d0Var.L;
            l1 l1Var = f2460c;
            if (z && d0Var.G) {
                int iY = d0Var.F.f2555s;
                while (true) {
                    if (iY > 0) {
                        l2 l2Var = d0Var.F;
                        if (l2Var.f2538b[l2Var.p(iY) * 5] == 202) {
                            l2 l2Var2 = d0Var.F;
                            int iP = l2Var2.p(iY);
                            if (h(l2Var2.f2538b, iP)) {
                                Object[] objArr = l2Var2.f2539c;
                                int[] iArr2 = l2Var2.f2538b;
                                int i9 = iP * 5;
                                obj = objArr[s(iArr2[i9 + 1] >> 30) + iArr2[i9 + 4]];
                            } else {
                                obj = null;
                            }
                            if (recovered.v4.DiDalamnyaXLong.c(obj, l1Var)) {
                                l2 l2Var3 = d0Var.F;
                                int iP2 = l2Var3.p(iY);
                                Object obj2 = g(l2Var3.f2538b, iP2) ? l2Var3.f2539c[l2Var3.d(l2Var3.f2538b, iP2)] : l.f2533s;
                                recovered.v4.DiDalamnyaXLong.k(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
                                eVar = (e0.e) obj2;
                            }
                        }
                        l2 l2Var4 = d0Var.F;
                        iY = l2Var4.y(l2Var4.f2538b, iY);
                    } else {
                        if (d0Var.D.f2493c > 0) {
                            while (iL > 0) {
                                h2 h2Var = d0Var.D;
                                iArr = h2Var.f2492b;
                                if (iArr[iL * 5] != 202) {
                                }
                            }
                        }
                        eVar = d0Var.f2448t;
                    }
                    d0Var.H = eVar;
                }
            } else {
                if (d0Var.D.f2493c > 0) {
                    for (int iL = d0Var.D.f2499i; iL > 0; iL = l(d0Var.D.f2492b, iL)) {
                        h2 h2Var2 = d0Var.D;
                        iArr = h2Var2.f2492b;
                        if (iArr[iL * 5] != 202 && recovered.v4.DiDalamnyaXLong.c(h2Var2.i(iArr, iL), l1Var)) {
                            e0.e eVar2 = (e0.e) ((SparseArray) d0Var.f2449u.f3661t).get(iL);
                            if (eVar2 == null) {
                                h2 h2Var3 = d0Var.D;
                                Object objB = h2Var3.b(h2Var3.f2492b, iL);
                                recovered.v4.DiDalamnyaXLong.k(objB, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
                                eVar2 = (e0.e) objB;
                            }
                            d0Var.H = eVar2;
                            eVar = eVar2;
                        }
                    }
                }
                eVar = d0Var.f2448t;
                d0Var.H = eVar;
            }
        }
        o oVar = nVar.f2560a;
        oVar.getClass();
        recovered.v4.DiDalamnyaXLong.m(eVar, "scope");
        oVar.f2572e.a(eVar);
        d0Var.q(false);
        d0Var.q(false);
        return oVar;
    }

    public static final j1 C(Object obj, m mVar) {
        d0 d0Var = (d0) mVar;
        d0Var.U(-1058319986);
        d0Var.U(-492369756);
        Object objA = d0Var.A();
        if (objA == l.f2533s) {
            objA = z(obj, v2.f2645a);
            d0Var.e0(objA);
        }
        d0Var.q(false);
        j1 j1Var = (j1) objA;
        ((n2) j1Var).a(obj);
        d0Var.q(false);
        return j1Var;
    }

    public static final void D(l2 l2Var, i0 i0Var) {
        u1 u1Var;
        j0 j0Var;
        recovered.v4.DiDalamnyaXLong.m(l2Var, "<this>");
        recovered.v4.DiDalamnyaXLong.m(i0Var, "rememberManager");
        int iG = l2Var.g(l2Var.f2538b, l2Var.p(l2Var.f2554r));
        int[] iArr = l2Var.f2538b;
        int i9 = l2Var.f2554r;
        k2 k2Var = new k2(iG, l2Var.g(iArr, l2Var.p(l2Var.q(i9) + i9)), l2Var);
        while (k2Var.hasNext()) {
            Object next = k2Var.next();
            if (next instanceof j) {
                j jVar = (j) next;
                recovered.v4.DiDalamnyaXLong.m(jVar, "instance");
                ArrayList arrayList = i0Var.f2509f;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    i0Var.f2509f = arrayList;
                }
                arrayList.add(jVar);
            }
            if (next instanceof d2) {
                i0Var.d((d2) next);
            }
            if ((next instanceof u1) && (j0Var = (u1Var = (u1) next).f2630b) != null) {
                j0Var.F = true;
                u1Var.f2630b = null;
                u1Var.f2634f = null;
                u1Var.f2635g = null;
            }
        }
        l2Var.A();
    }

    public static final void E(boolean z) {
        if (z) {
            return;
        }
        q("Check failed".toString());
        throw null;
    }

    public static final int F(ArrayList arrayList, int i9, int i10) {
        int size = arrayList.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int i13 = ((d) arrayList.get(i12)).f2428a;
            if (i13 < 0) {
                i13 += i10;
            }
            int iV = recovered.v4.DiDalamnyaXLong.v(i13, i9);
            if (iV < 0) {
                i11 = i12 + 1;
            } else {
                if (iV <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final void G(m mVar, Object obj, kotlin.jvm.functions.Function2 eVar) {
        recovered.v4.DiDalamnyaXLong.m(eVar, "block");
        d0 d0Var = (d0) mVar;
        if (d0Var.L || !recovered.v4.DiDalamnyaXLong.c(d0Var.A(), obj)) {
            d0Var.e0(obj);
            p pVar = new p(eVar, obj);
            if (d0Var.L) {
                d0Var.K.add(pVar);
                return;
            }
            d0Var.E();
            d0Var.B();
            d0Var.H(pVar);
        }
    }

    public static final int H(int i9) {
        int i10 = 306783378 & i9;
        int i11 = 613566756 & i9;
        return (i9 & (-920350135)) | (i11 >> 1) | i10 | ((i10 << 1) & i11);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a0 A[DONT_INVERT, LOOP:1: B:28:0x00a0->B:37:0x00d4, LOOP_START, PHI: r0
      0x00a0: PHI (r0v19 int) = (r0v17 int), (r0v20 int) binds: [B:27:0x009e, B:37:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x0186  */
    /* JADX WARN: Code duplicated, block: B:61:0x0192  */
    /* JADX WARN: Code duplicated, block: B:68:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.noderecovered.s.CoroutineGestureSlider2tils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(t1[] t1VarArr, kotlin.jvm.functions.Function2 eVar, m mVar, int i9) {
        e0.e eVarD0;
        boolean z;
        u1 u1VarS;
        int[] iArr;
        Object obj;
        recovered.v4.DiDalamnyaXLong.m(t1VarArr, "values");
        recovered.v4.DiDalamnyaXLong.m(eVar, "content");
        d0 d0Var = (d0) mVar;
        d0Var.V(-1390796515);
        e0.e eVar2 = d0Var.H;
        Object obj2 = f2460c;
        d.g0 g0Var = d0Var.f2449u;
        if (eVar2 == null) {
            int iL = d0Var.D.f2499i;
            if (d0Var.L && d0Var.G) {
                int iY = d0Var.F.f2555s;
                while (true) {
                    if (iY > 0) {
                        l2 l2Var = d0Var.F;
                        if (l2Var.f2538b[l2Var.p(iY) * 5] == 202) {
                            l2 l2Var2 = d0Var.F;
                            int iP = l2Var2.p(iY);
                            if (h(l2Var2.f2538b, iP)) {
                                Object[] objArr = l2Var2.f2539c;
                                int[] iArr2 = l2Var2.f2538b;
                                int i10 = iP * 5;
                                obj = objArr[s(iArr2[i10 + 1] >> 30) + iArr2[i10 + 4]];
                            } else {
                                obj = null;
                            }
                            if (recovered.v4.DiDalamnyaXLong.c(obj, obj2)) {
                                l2 l2Var3 = d0Var.F;
                                int iP2 = l2Var3.p(iY);
                                Object obj3 = g(l2Var3.f2538b, iP2) ? l2Var3.f2539c[l2Var3.d(l2Var3.f2538b, iP2)] : l.f2533s;
                                recovered.v4.DiDalamnyaXLong.k(obj3, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
                                eVar2 = (e0.e) obj3;
                            }
                        }
                        l2 l2Var4 = d0Var.F;
                        iY = l2Var4.y(l2Var4.f2538b, iY);
                    } else {
                        if (d0Var.D.f2493c > 0) {
                            while (true) {
                                if (iL > 0) {
                                    h2 h2Var = d0Var.D;
                                    iArr = h2Var.f2492b;
                                    if (iArr[iL * 5] == 202) {
                                    }
                                    iL = l(d0Var.D.f2492b, iL);
                                }
                            }
                        }
                        eVar2 = d0Var.f2448t;
                    }
                    d0Var.H = eVar2;
                }
            } else {
                if (d0Var.D.f2493c > 0) {
                    while (true) {
                        if (iL > 0) {
                            h2 h2Var2 = d0Var.D;
                            iArr = h2Var2.f2492b;
                            if (iArr[iL * 5] == 202 || !recovered.v4.DiDalamnyaXLong.c(h2Var2.i(iArr, iL), obj2)) {
                                iL = l(d0Var.D.f2492b, iL);
                            } else {
                                e0.e eVar3 = (e0.e) ((SparseArray) g0Var.f3661t).get(iL);
                                if (eVar3 == null) {
                                    h2 h2Var3 = d0Var.D;
                                    Object objB = h2Var3.b(h2Var3.f2492b, iL);
                                    recovered.v4.DiDalamnyaXLong.k(objB, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
                                    eVar3 = (e0.e) objB;
                                }
                                d0Var.H = eVar3;
                                eVar2 = eVar3;
                            }
                        }
                    }
                }
                eVar2 = d0Var.f2448t;
                d0Var.H = eVar2;
            }
        }
        d0Var.S(201, f2459b);
        d0Var.S(203, f2461d);
        s.c0 c0Var = new s.c0(t1VarArr, 3, eVar2);
        recovererecovered.d.HandlerAppCompatDialogHandler7.CoroutinesCollectionsSocket.e(2, c0Var);
        e0.e eVar4 = (e0.e) c0Var.invoke((Object) d0Var, (Object) 1);
        d0Var.q(false);
        if (!d0Var.L) {
            h2 h2Var4 = d0Var.D;
            Object objG = h2Var4.g(h2Var4.f2497g, 0);
            recovered.v4.DiDalamnyaXLong.k(objG, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
            e0.e eVar5 = (e0.e) objG;
            h2 h2Var5 = d0Var.D;
            Object objG2 = h2Var5.g(h2Var5.f2497g, 1);
            recovered.v4.DiDalamnyaXLong.k(objG2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>{ androidx.compose.runtime.ComposerKt.CompositionLocalMap }");
            e0.e eVar6 = (e0.e) objG2;
            if (d0Var.x() && recovered.v4.DiDalamnyaXLong.c(eVar6, eVar4)) {
                d0Var.f2440l = d0Var.D.k() + d0Var.f2440l;
                eVarD0 = eVar5;
            } else {
                eVarD0 = d0Var.d0(eVar2, eVar4);
                z = !recovered.v4.DiDalamnyaXLong.c(eVarD0, eVar5);
            }
            if (z && !d0Var.L) {
                ((SparseArray) g0Var.f3661t).put(d0Var.D.f2497g, eVarD0);
            }
            boolean z8 = d0Var.f2450v;
            a1 a1Var = d0Var.f2451w;
            a1Var.b(z8 ? 1 : 0);
            d0Var.f2450v = z;
            d0Var.H = eVarD0;
            d0Var.Q(202, 0, obj2, eVarD0);
            eVar.invoke(d0Var, Integer.valueOf((i9 >> 3) & 14));
            d0Var.q(false);
            d0Var.q(false);
            d0Var.f2450v = a1Var.a() != 0;
            d0Var.H = null;
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new u.p(i9, 4, t1VarArr, eVar);
        }
        eVarD0 = d0Var.d0(eVar2, eVar4);
        d0Var.G = true;
        z = false;
        if (z) {
            ((SparseArray) g0Var.f3661t).put(d0Var.D.f2497g, eVarD0);
        }
        boolean z9 = d0Var.f2450v;
        a1 a1Var2 = d0Var.f2451w;
        a1Var2.b(z9 ? 1 : 0);
        d0Var.f2450v = z;
        d0Var.H = eVarD0;
        d0Var.Q(202, 0, obj2, eVarD0);
        eVar.invoke(d0Var, Integer.valueOf((i9 >> 3) & 14));
        d0Var.q(false);
        d0Var.q(false);
        d0Var.f2450v = a1Var2.a() != 0;
        d0Var.H = null;
        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new u.p(i9, 4, t1VarArr, eVar);
    }

    public static final void b(Object obj, kotlin.jvm.functions.Function1 cVar, m mVar) {
        recovered.v4.DiDalamnyaXLong.m(cVar, "effect");
        d0 d0Var = (d0) mVar;
        d0Var.U(-1371986847);
        d0Var.U(1157296644);
        boolean zE = d0Var.e(obj);
        Object objA = d0Var.A();
        if (zE || objA == l.f2533s) {
            d0Var.e0(new u0(cVar));
        }
        d0Var.q(false);
        d0Var.q(false);
    }

    public static final void c(Object obj, kotlin.jvm.functions.Function2 eVar, m mVar) {
        recovered.v4.DiDalamnyaXLong.m(eVar, "block");
        d0 d0Var = (d0) mVar;
        d0Var.U(1179185413);
        c7.j jVarF = d0Var.f2430b.f();
        d0Var.U(1157296644);
        boolean zE = d0Var.e(obj);
        Object objA = d0Var.A();
        if (zE || objA == l.f2533s) {
            d0Var.e0(new f1(jVarF, eVar));
        }
        d0Var.q(false);
        d0Var.q(false);
    }

    public static final void d(Object obj, Object obj2, kotlin.jvm.functions.Function2 eVar, m mVar) {
        d0 d0Var = (d0) mVar;
        d0Var.U(590241125);
        c7.j jVarF = d0Var.f2430b.f();
        d0Var.U(511388516);
        boolean zE = d0Var.e(obj) | d0Var.e(obj2);
        Object objA = d0Var.A();
        if (zE || objA == l.f2533s) {
            d0Var.e0(new f1(jVarF, eVar));
        }
        d0Var.q(false);
        d0Var.q(false);
    }

    public static final boolean e(int[] iArr, int i9) {
        return (iArr[(i9 * 5) + 1] & 67108864) != 0;
    }

    public static final int f(int[] iArr, int i9) {
        return iArr[(i9 * 5) + 3];
    }

    public static final boolean g(int[] iArr, int i9) {
        return (iArr[(i9 * 5) + 1] & 268435456) != 0;
    }

    public static final boolean h(int[] iArr, int i9) {
        return (iArr[(i9 * 5) + 1] & 536870912) != 0;
    }

    public static final boolean i(int[] iArr, int i9) {
        return (iArr[(i9 * 5) + 1] & 1073741824) != 0;
    }

    public static final int j(ArrayList arrayList, int i9, int i10) {
        int iF = F(arrayList, i9, i10);
        return iF >= 0 ? iF : -(iF + 1);
    }

    public static final int k(int[] iArr, int i9) {
        return iArr[(i9 * 5) + 1] & 67108863;
    }

    public static final int l(int[] iArr, int i9) {
        return iArr[(i9 * 5) + 2];
    }

    public static final void m(int i9, int i10, ArrayList arrayList) {
        int iU = u(i9, arrayList);
        if (iU < 0) {
            iU = -(iU + 1);
        }
        while (iU < arrayList.size() && ((b1) arrayList.get(iU)).f2399b < i10) {
            arrayList.remove(iU);
        }
    }

    public static final int n(int[] iArr, int i9) {
        int i10 = i9 * 5;
        return s(iArr[i10 + 1] >> 28) + iArr[i10 + 4];
    }

    public static final void o(int i9, int i10, int[] iArr) {
        E(i10 >= 0);
        iArr[(i9 * 5) + 3] = i10;
    }

    public static final void p(int i9, int i10, int[] iArr) {
        E(i10 >= 0 && i10 < 67108863);
        int i11 = (i9 * 5) + 1;
        iArr[i11] = i10 | (iArr[i11] & (-67108864));
    }

    public static final void q(String str) {
        recovered.v4.DiDalamnyaXLong.m(str, "message");
        throw new k(recovered.a2.StringBuilderConstraintLayoutCompose.o("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static x0 r(kotlin.jvm.functions.Function0 aVar) {
        v2 v2Var = v2.f2645a;
        recovered.v4.DiDalamnyaXLong.m(aVar, "defaultFactory");
        return new x0(v2Var, aVar);
    }

    public static final int s(int i9) {
        switch (i9) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static final x7.e t(m mVar) {
        c7.k kVar = c7.k.f2744s;
        recovered.v4.DiDalamnyaXLong.m(mVar, "composer");
        s7.v vVar = s7.v.f8670t;
        c7.j jVarF = ((d0) mVar).f2430b.f();
        return recovererecovered.d.HandlerAppCompatDialogHandler7.CoroutinesCollectionsSocket.a(jVarF.H(new s7.a1((s7.x0) jVarF.f(vVar))).H(kVar));
    }

    public static final int u(int i9, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            int iV = recovered.v4.DiDalamnyaXLong.v(((b1) arrayList.get(i11)).f2399b, i9);
            if (iV < 0) {
                i10 = i11 + 1;
            } else {
                if (iV <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final h1 v(c7.j jVar) {
        recovered.v4.DiDalamnyaXLong.m(jVar, "<this>");
        h1 h1Var = (h1) jVar.f(l.f2534t);
        if (h1Var != null) {
            return h1Var;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.".toString());
    }

    public static final void w() {
        throw new IllegalStateException("Invalid applier".toString());
    }

    public static final void x(d0 d0Var, kotlin.jvm.functions.Function2 eVar) {
        recovered.v4.DiDalamnyaXLong.m(d0Var, "composer");
        recovered.v4.DiDalamnyaXLong.m(eVar, "composable");
        recovererecovered.d.HandlerAppCompatDialogHandler7.CoroutinesCollectionsSocket.e(2, eVar);
        eVar.invoke(d0Var, 1);
    }

    public static final l0.s y() {
        l0.s sVar = new l0.s();
        sVar.f6223s = new l0.r(f0.i.f4319t);
        return sVar;
    }

    public static final m1 z(Object obj, o2 o2Var) {
        recovered.v4.DiDalamnyaXLong.m(o2Var, "policy");
        int i9 = c.f2421a;
        return new m1(obj, o2Var);
    }
}
