package s;

import androidx.compose.ui.platform.AndroidComposeView;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class t extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8238s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f8239t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(int i9, Object obj) {
        super(2);
        this.f8238s = i9;
        this.f8239t = obj;
    }

    public final long a(long j5, w1.i iVar) {
        int i9 = this.f8238s;
        Object obj = this.f8239t;
        switch (i9) {
            case 1:
                v4.d.m(iVar, "<anonymous parameter 1>");
                return a6.b.c(0, i8.d.X((1 + ((n0.f) ((n0.c) obj)).f6630a) * (((int) (j5 & 4294967295L)) / 2.0f)));
            case 2:
                v4.d.m(iVar, "layoutDirection");
                return ((n0.g) ((n0.d) obj)).a(0L, j5, iVar);
            default:
                v4.d.m(iVar, "layoutDirection");
                return a6.b.c(((n0.e) ((n0.b) obj)).a((int) (j5 >> 32), iVar), 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c8  */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x004d, please report this as an issue */
    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        Collection collectionM0;
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f8238s;
        s7.x0 x0Var = null;
        Object obj3 = this.f8239t;
        switch (i9) {
            case 0:
                b1.q qVar = (b1.q) obj;
                float fFloatValue = ((Number) obj2).floatValue();
                v4.d.m(qVar, "change");
                qVar.a();
                ((j7.p) obj3).f5712s = fFloatValue;
                return lVar;
            case 1:
                return new w1.g(a(((w1.h) obj).f9612a, (w1.i) obj2));
            case 2:
                return new w1.g(a(((w1.h) obj).f9612a, (w1.i) obj2));
            case 3:
                return new w1.g(a(((w1.h) obj).f9612a, (w1.i) obj2));
            case 4:
                Collection collection = (Set) obj;
                v4.d.m(collection, "applied");
                v4.d.m((l0.i) obj2, "<anonymous parameter 1>");
                l0.z zVar = (l0.z) obj3;
                while (true) {
                    AtomicReference atomicReference = zVar.f6247b;
                    Object obj4 = atomicReference.get();
                    if (obj4 == null) {
                        collectionM0 = collection;
                    } else if (obj4 instanceof Set) {
                        collectionM0 = v4.d.U((Set) obj4, collection);
                    } else {
                        if (!(obj4 instanceof List)) {
                            c0.e0.q("Unexpected notification");
                            throw null;
                        }
                        collectionM0 = z6.o.M0(v4.d.T(collection), (Collection) obj4);
                    }
                    do {
                        if (atomicReference.compareAndSet(obj4, collectionM0)) {
                            if (l0.z.a(zVar)) {
                                zVar.f6246a.invoke(new r.j0(4, zVar));
                            }
                            return lVar;
                        }
                    } while (atomicReference.get() == obj4);
                }
                break;
            case 5:
                n0.o oVar = (n0.o) obj;
                n0.o oVarR = (n0.m) obj2;
                v4.d.m(oVar, "acc");
                v4.d.m(oVarR, "element");
                if (oVarR instanceof n0.j) {
                    i7.f fVar = ((n0.j) oVarR).f6636t;
                    v4.d.k(fVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                    j7.v.e(3, fVar);
                    c0.m mVar = (c0.m) obj3;
                    oVarR = j7.h.r(mVar, (n0.o) fVar.invoke(n0.l.f6638s, mVar, 0));
                }
                return oVar.c(oVarR);
            case 6:
                c0.m mVar2 = (c0.m) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    c0.d0 d0Var = (c0.d0) mVar2;
                    if (d0Var.x()) {
                        d0Var.P();
                    } else {
                        ((androidx.compose.ui.platform.a) obj3).a(mVar2, 8);
                    }
                } else {
                    ((androidx.compose.ui.platform.a) obj3).a(mVar2, 8);
                }
                return lVar;
            case 7:
                v4.d.m((q1.m) obj, "factory");
                v4.d.m((q1.o) obj2, "platformTextInput");
                AndroidComposeView androidComposeView = (AndroidComposeView) obj3;
                v4.d.m(androidComposeView, "view");
                q1.c0 c0Var = new q1.c0(androidComposeView);
                return new q1.a((q1.a0) androidx.compose.ui.platform.t.K.invoke(c0Var), c0Var);
            default:
                int iIntValue = ((Number) obj).intValue();
                c7.h hVar = (c7.h) obj2;
                c7.i key = hVar.getKey();
                c7.h hVarF = ((w7.u) obj3).f10492t.f(key);
                if (key != s7.v.f8670t) {
                    return Integer.valueOf(hVar != hVarF ? Integer.MIN_VALUE : iIntValue + 1);
                }
                s7.x0 x0Var2 = (s7.x0) hVarF;
                s7.x0 parent = (s7.x0) hVar;
                while (parent != null) {
                    if (parent == x0Var2 || !(parent instanceof x7.u)) {
                        x0Var = parent;
                        if (x0Var == x0Var2) {
                            if (x0Var2 != null) {
                                iIntValue++;
                            }
                            return Integer.valueOf(iIntValue);
                        }
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + x0Var + ", expected child of " + x0Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    s7.k kVar = (s7.k) s7.g1.f8621t.get((s7.g1) parent);
                    parent = kVar != null ? kVar.getParent() : null;
                }
                if (x0Var == x0Var2) {
                    if (x0Var2 != null) {
                        iIntValue++;
                    }
                    return Integer.valueOf(iIntValue);
                }
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + x0Var + ", expected child of " + x0Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
        }
    }
}
