// [reconstructed] Original obfuscated name: j7.v
// [reconstructed] Recovered name: recovered.j7.CoroutinesCollectionsSocket (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `kotlin.collections.MutableCollection`, `Scope cannot be cancelled because it does not have a job:`, `getsockname failed`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.j7;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Logger;
import s7.a1;
import s7.d0;
import s7.f0;
import s7.g0;
import s7.h0;
import s7.h1;
import s7.i1;
import s7.n1;
import s7.p0;
import s7.q1;
import s7.t1;
import s7.u0;
import s7.x0;
import kotlinx.coroutines.CoroutineScope;
import recovered.s7.KBCoroutinesJobChannel;
import recovered.w4.FirebaseAnalyticsAndroidXDrawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class CoroutinesCollectionsSocket {
    public static final x7.e a(c7.j jVar) {
        if (jVar.f(s7.v.f8670t) == null) {
            jVar = jVar.H(new a1(null));
        }
        return new x7.e(jVar);
    }

    public static Collection b(AbstractCollection abstractCollection) {
        if (!(abstractCollection instanceof k7.a) || (abstractCollection instanceof k7.b)) {
            return abstractCollection;
        }
        v(abstractCollection, "kotlin.collections.MutableCollection");
        throw null;
    }

    public static Map c(AbstractMap abstractMap) {
        if (!(abstractMap instanceof k7.a) || (abstractMap instanceof k7.d)) {
            return abstractMap;
        }
        v(abstractMap, "kotlin.collections.MutableMap");
        throw null;
    }

    public static d0 d(x7.e eVar, kotlin.jvm.functions.Function2 eVar2) {
        d0 d0Var = new d0(recovered.v4.DiDalamnyaXLong.W(eVar, c7.k.f2744s), true);
        d0Var.f0(1, d0Var, eVar2);
        return d0Var;
    }

    public static void e(int i9, Object obj) {
        int arity;
        if (obj != null) {
            if (obj instanceof y6.a) {
                if (obj instanceof f) {
                    arity = ((f) obj).getArity();
                } else if (obj instanceof kotlin.jvm.functions.Function0) {
                    arity = 0;
                } else if (obj instanceof kotlin.jvm.functions.Function1) {
                    arity = 1;
                } else if (obj instanceof kotlin.jvm.functions.Function2) {
                    arity = 2;
                } else if (obj instanceof kotlin.jvm.functions.Function3) {
                    arity = 3;
                } else if (obj instanceof i7.g) {
                    arity = 4;
                } else if (obj instanceof i7.h) {
                    arity = 5;
                } else {
                    boolean z = obj instanceof recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal;
                    if (z) {
                        arity = 6;
                    } else if (z) {
                        arity = 7;
                    } else if (z) {
                        arity = 8;
                    } else if (z) {
                        arity = 9;
                    } else if (z) {
                        arity = 10;
                    } else if (z) {
                        arity = 11;
                    } else if (z) {
                        arity = 13;
                    } else if (z) {
                        arity = 14;
                    } else if (z) {
                        arity = 15;
                    } else if (z) {
                        arity = 16;
                    } else if (z) {
                        arity = 17;
                    } else if (z) {
                        arity = 18;
                    } else if (z) {
                        arity = 19;
                    } else if (z) {
                        arity = 20;
                    } else {
                        arity = z ? 21 : -1;
                    }
                }
                if (arity == i9) {
                    return;
                }
            }
            v(obj, "kotlin.jvm.functions.Function" + i9);
            throw null;
        }
    }

    public static void f(y yVar) {
        x0 x0Var = (x0) yVar.l().f(s7.v.f8670t);
        if (x0Var != null) {
            x0Var.a(null);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + yVar).toString());
        }
    }

    public static final void g(u7.p pVar, Throwable th) {
        CancellationException cancellationException = null;
        if (th != null) {
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationException == null) {
                cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                cancellationException.initCause(th);
            }
        }
        pVar.a(cancellationException);
    }

    public static final Object h(kotlin.jvm.functions.Function2 eVar, kotlin.coroutines.Continuation eVar2) {
        x7.u uVar = new x7.u(eVar2, eVar2.getContext());
        return z.K(uVar, uVar, eVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002e, B:24:0x0053, B:28:0x0068, B:30:0x0070, B:20:0x0046, B:23:0x004d), top: B:42:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0082 -> B:14:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object i(v7.f r6, u7.n r7, boolean r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof v7.h
            if (r0 == 0) goto L13
            r0 = r9
            v7.h r0 = (v7.h) r0
            int r1 = r0.f9328x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9328x = r1
            goto L18
        L13:
            v7.h r0 = new v7.h
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f9327w
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s
            int r2 = r0.f9328x
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            boolean r8 = r0.f9326v
            u7.b r6 = r0.f9325u
            u7.p r7 = r0.f9324t
            v7.f r2 = r0.f9323s
            recovered.w4.FirebaseAnalyticsAndroidXDrawable.w(r9)     // Catch: java.lang.Throwable -> L34
        L31:
            r9 = r6
            r6 = r2
            goto L53
        L34:
            r6 = move-exception
            goto L8e
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            boolean r8 = r0.f9326v
            u7.b r6 = r0.f9325u
            u7.p r7 = r0.f9324t
            v7.f r2 = r0.f9323s
            recovered.w4.FirebaseAnalyticsAndroidXDrawable.w(r9)     // Catch: java.lang.Throwable -> L34
            goto L68
        L4a:
            recovered.w4.FirebaseAnalyticsAndroidXDrawable.w(r9)
            u7.g r9 = r7.f9056v     // Catch: java.lang.Throwable -> L34
            u7.b r9 = r9.iterator()     // Catch: java.lang.Throwable -> L34
        L53:
            r0.f9323s = r6     // Catch: java.lang.Throwable -> L34
            r0.f9324t = r7     // Catch: java.lang.Throwable -> L34
            r0.f9325u = r9     // Catch: java.lang.Throwable -> L34
            r0.f9326v = r8     // Catch: java.lang.Throwable -> L34
            r0.f9328x = r4     // Catch: java.lang.Throwable -> L34
            java.lang.Object r2 = r9.b(r0)     // Catch: java.lang.Throwable -> L34
            if (r2 != r1) goto L64
            return r1
        L64:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L68:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L34
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L34
            if (r9 == 0) goto L85
            java.lang.Object r9 = r6.c()     // Catch: java.lang.Throwable -> L34
            r0.f9323s = r2     // Catch: java.lang.Throwable -> L34
            r0.f9324t = r7     // Catch: java.lang.Throwable -> L34
            r0.f9325u = r6     // Catch: java.lang.Throwable -> L34
            r0.f9326v = r8     // Catch: java.lang.Throwable -> L34
            r0.f9328x = r3     // Catch: java.lang.Throwable -> L34
            java.lang.Object r9 = r2.e(r9, r0)     // Catch: java.lang.Throwable -> L34
            if (r9 != r1) goto L31
            return r1
        L85:
            if (r8 == 0) goto L8b
            r6 = 0
            g(r7, r6)
        L8b:
            kotlin.Unit r6 = kotlin.Unit.f10897a
            return r6
        L8e:
            throw r6     // Catch: java.lang.Throwable -> L8f
        L8f:
            r9 = move-exception
            if (r8 == 0) goto L95
            g(r7, r6)
        L95:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: recovererecovered.d.HandlerAppCompatDialogHandler7.CoroutinesCollectionsSocket.i(v7.f, u7.n, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final x7.v j(Object obj) {
        if (obj != x7.a.f10635b) {
            return (x7.v) obj;
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static final boolean k(y yVar) {
        x0 x0Var = (x0) yVar.l().f(s7.v.f8670t);
        if (x0Var != null) {
            return x0Var.b();
        }
        return true;
    }

    public static final boolean l(AssertionError assertionError) {
        String message;
        Logger logger = m8.l.f6577a;
        return (assertionError.getCause() == null || (message = assertionError.getMessage()) == null || !r7.i.A0(message, "getsockname failed")) ? false : true;
    }

    public static final boolean m(int i9) {
        return i9 == 1 || i9 == 2;
    }

    public static final boolean n(Object obj) {
        return obj == x7.a.f10635b;
    }

    public static n1 o(y yVar, t7.c cVar, int i9, kotlin.jvm.functions.Function2 eVar, int i10) {
        c7.j jVar = cVar;
        if ((i10 & 1) != 0) {
            jVar = c7.k.f2744s;
        }
        if ((i10 & 2) != 0) {
            i9 = 1;
        }
        c7.j jVarW = recovered.v4.DiDalamnyaXLong.W(yVar, jVar);
        n1 h1Var = i9 == 2 ? new h1(jVarW, eVar) : new n1(jVarW, true);
        h1Var.f0(i9, h1Var, eVar);
        return h1Var;
    }

    public static final Object p(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final Object q(Object obj) {
        return obj instanceof s7.p ? c6.i(((s7.p) obj).f8648a) : obj;
    }

    public static final void r(g0 g0Var, kotlin.coroutines.Continuation eVar, boolean z) {
        Object objH = g0Var.h();
        Throwable thE = g0Var.e(objH);
        Object objI = thE != null ? c6.i(thE) : g0Var.f(objH);
        if (!z) {
            eVar.resumeWith(objI);
            return;
        }
        recovered.v4.DiDalamnyaXLong.k(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        x7.h hVar = (x7.h) eVar;
        kotlin.coroutines.Continuation eVar2 = hVar.f10650w;
        c7.j context = eVar2.getContext();
        Object objE = x7.a.e(context, hVar.f10652y);
        t1 t1VarW0 = objE != x7.a.f10639f ? recovered.v4.DiDalamnyaXLong.w0(eVar2, context, objE) : null;
        try {
            eVar2.resumeWith(objI);
        } finally {
            if (t1VarW0 == null || t1VarW0.g0()) {
                x7.a.b(context, objE);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0027 A[PHI: r2 r3 r6
      0x0027: PHI (r2v10 s7.p0) = (r2v4 s7.p0), (r2v11 s7.p0) binds: [B:15:0x0046, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r3v2 y7.d) = (r3v1 y7.d), (r3v3 y7.d) binds: [B:15:0x0046, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r6v7 c7.j) = (r6v1 c7.j), (r6v10 c7.j) binds: [B:15:0x0046, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object s(i1 i1Var, kotlin.jvm.functions.Function2 eVar) throws Throwable {
        p0 p0VarA;
        c7.j jVarG;
        y7.d dVar;
        Thread threadCurrentThread = Thread.currentThread();
        c7.f fVar = c7.f.f2742s;
        c7.g gVar = (c7.g) i1Var.f(fVar);
        c7.k kVar = c7.k.f2744s;
        if (gVar == null) {
            p0VarA = q1.a();
            jVarG = recovered.v4.DiDalamnyaXLong.G(kVar, c6.u(i1Var, p0VarA), true);
            dVar = h0.f8626a;
            if (jVarG != dVar && jVarG.f(fVar) == null) {
                jVarG = jVarG.H(dVar);
            }
        } else {
            if (gVar instanceof p0) {
            }
            p0VarA = (p0) q1.f8655a.get();
            jVarG = recovered.v4.DiDalamnyaXLong.G(kVar, i1Var, true);
            dVar = h0.f8626a;
            if (jVarG != dVar && jVarG.f(fVar) == null) {
                jVarG = jVarG.H(dVar);
            }
        }
        s7.c cVar = new s7.c(jVarG, threadCurrentThread, p0VarA);
        cVar.f0(1, cVar, eVar);
        p0 p0Var = cVar.f8604w;
        if (p0Var != null) {
            int i9 = p0.f8649x;
            p0Var.N(false);
        }
        while (!Threarecovered.d.AndroidxAppcompatAppAlertDialognterrupted()) {
            try {
                long jP = p0Var != null ? p0Var.P() : Long.MAX_VALUE;
                if (!(cVar.M() instanceof u0)) {
                    if (p0Var != null) {
                        int i10 = p0.f8649x;
                        p0Var.K(false);
                    }
                    Object objM = z.M(cVar.M());
                    s7.p pVar = objM instanceof s7.p ? (s7.p) objM : null;
                    if (pVar == null) {
                        return objM;
                    }
                    throw pVar.f8648a;
                }
                LockSupport.parkNanos(cVar, jP);
            } catch (Throwable th) {
                if (p0Var != null) {
                    int i11 = p0.f8649x;
                    p0Var.K(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        cVar.r(interruptedException);
        throw interruptedException;
    }

    public static final m8.b t(Socket socket) throws IOException {
        Logger logger = m8.l.f6577a;
        e8.h hVar = new e8.h(socket);
        OutputStream outputStream = socket.getOutputStream();
        recovered.v4.DiDalamnyaXLong.l(outputStream, "getOutputStream()");
        return new m8.b(hVar, new m8.b(outputStream, hVar));
    }

    public static final m8.c u(Socket socket) throws IOException {
        Logger logger = m8.l.f6577a;
        e8.h hVar = new e8.h(socket);
        InputStream inputStream = socket.getInputStream();
        recovered.v4.DiDalamnyaXLong.l(inputStream, "getInputStream()");
        return new m8.c(hVar, new m8.c(inputStream, hVar));
    }

    public static void CoroutinesCollectionsSocket(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        recovered.v4.DiDalamnyaXLong.i0(v.class.getName(), classCastException);
        throw classCastException;
    }

    public static final Object w(c7.h hVar, kotlin.jvm.functions.Function2 eVar, kotlin.coroutines.Continuation eVar2) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        c7.j context = eVar2.getContext();
        c7.j jVarH = !((Boolean) hVar.y(Boolean.FALSE, s7.r.f8657u)).booleanValue() ? context.H(hVar) : recovered.v4.DiDalamnyaXLong.G(context, hVar, false);
        z.y(jVarH);
        if (jVarH == context) {
            x7.u uVar = new x7.u(eVar2, jVarH);
            return z.K(uVar, uVar, eVar);
        }
        c7.f fVar = c7.f.f2742s;
        if (recovered.v4.DiDalamnyaXLong.c(jVarH.f(fVar), context.f(fVar))) {
            t1 t1Var = new t1(eVar2, jVarH);
            c7.j jVar = t1Var.f8598u;
            Object objE = x7.a.e(jVar, null);
            try {
                return z.K(t1Var, t1Var, eVar);
            } finally {
                x7.a.b(jVar, objE);
            }
        }
        f0 f0Var = new f0(eVar2, jVarH);
        recovered.v4.DiDalamnyaXLong.k0(eVar, f0Var, f0Var);
        do {
            atomicIntegerFieldUpdater = f0.f8614w;
            int i9 = atomicIntegerFieldUpdater.get(f0Var);
            if (i9 != 0) {
                if (i9 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                Object objM = z.M(f0Var.M());
                if (objM instanceof s7.p) {
                    throw ((s7.p) objM).f8648a;
                }
                return objM;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(f0Var, 0, 1));
        return kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s;
    }
}
