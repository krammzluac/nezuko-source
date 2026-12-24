package s;

import java.util.concurrent.CancellationException;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8189t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f8190u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ c7.j f8191v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i7.e f8192w;

    public o0(c7.j r8, i7.e r9, c7.e r10) {
        this.f8191v = r8;
        this.f8192w = r9;
        super(r10);
    }

    @Override // e7.a
    public final c7.e create(Object r8, c7.e r9) {
        o0 r10 = new o0(this.f8191v, this.f8192w, r9);
        r10.f8190u = r8;
        return r10;
    }

    @Override // i7.e
    public final Object invoke(Object r8, Object r9) {
        return ((o0) create((b1.c0) r8, (c7.e) r9)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [b1.c0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [b1.c0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [i7.e] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v7 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0060 -> B:20:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0081 -> B:20:0x003d). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r9) {
        d7.a r8 = d7.a.f4017s;
        ?? r10 = this.f8189t;
        if (r10 != 0) goto L43;
        c6.w(r9);
        b1.c0 r11 = (b1.c0) this.f8190u;
    L19:
        o0 r12 = this;
        ?? r13 = r11;
    L21:
        if (s7.z.F(r12.f8191v) == false) goto L42;
        ?? r14 = r12.f8192w;     // Catch: CancellationException -> L32
        r12.f8190u = r13;     // Catch: CancellationException -> L32
        r12.f8189t = 1;     // Catch: CancellationException -> L32
        if (r14.invoke(r13, r12) != r8) goto L25;
        return r8;
    L25:
        o0 r15 = r12;
        ?? r16 = r13;
        o0 r17 = r15;
    L46:
        r17.f8190u = r16;     // Catch: CancellationException -> L30
        r17.f8189t = 2;     // Catch: CancellationException -> L30
        if (s7.z.m(r16, r17) != r8) goto L29;
        return r8;
    L29:
        ?? r18 = r16;
        r12 = r17;
        r13 = r18;
    L30:
        e = move-exception;
        ?? r19 = r16;
        r12 = r17;
        e = e;
        ?? r20 = r19;
    L35:
        if (s7.z.F(r12.f8191v) == false) goto L40;
        r12.f8190u = r20;
        r12.f8189t = 3;
        if (s7.z.m(r20, r12) != r8) goto L39;
        return r8;
    L39:
        r13 = r20;
        goto L21
    L40:
        throw e;
    L32:
        e = move-exception;
        r20 = r13;
        e = e;
        goto L35
    L42:
        return y6.l.f10897a;
    L43:
        if (r10 == 1) goto L15;
        if (r10 == 2) goto L10;
        if (r10 != 3) goto L9;
        b1.c0 r21 = (b1.c0) this.f8190u;
        c6.w(r9);
    L12:
        r11 = r21;
        goto L19
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        r21 = (b1.c0) this.f8190u;
        c6.w(r9);     // Catch: CancellationException -> L13
        goto L12
    L15:
        b1.c0 r22 = (b1.c0) this.f8190u;
        c6.w(r9);     // Catch: CancellationException -> L13
        r17 = this;
        r16 = r22;
    L13:
        e = e;
        r20 = r10;
        r12 = this;
        goto L35
    }
}
