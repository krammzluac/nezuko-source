package q0;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f7365b = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f7366c = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0.h f7367a;

    public l() {
        d0.h hVar = new d0.h();
        hVar.f3807s = new m[16];
        hVar.f3809u = 0;
        this.f7367a = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    /* JADX WARN: Code duplicated, block: B:47:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0062 -> B:15:0x0048). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final boolean a(i7.c r10) {
        /*
            r9 = this;
            java.lang.String r0 = "onFound"
            v4.d.m(r10, r0)
            q0.l r0 = q0.l.f7365b
            boolean r0 = v4.d.c(r9, r0)
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n"
            if (r0 == 0) goto Lad
            q0.l r0 = q0.l.f7366c
            boolean r0 = v4.d.c(r9, r0)
            r0 = r0 ^ r1
            if (r0 == 0) goto La3
            d0.h r0 = r9.f7367a
            boolean r2 = r0.k()
            if (r2 == 0) goto L97
            int r2 = r0.f3809u
            r3 = 0
            if (r2 <= 0) goto L96
            java.lang.Object[] r0 = r0.f3807s
            r4 = 0
            r5 = 0
        L2b:
            r6 = r0[r4]
            q0.m r6 = (q0.m) r6
            n0.n r6 = (n0.n) r6
            n0.n r6 = r6.f6639s
            boolean r7 = r6.B
            if (r7 == 0) goto L8a
            d0.h r7 = new d0.h
            r8 = 16
            n0.n[] r8 = new n0.n[r8]
            r7.<init>()
            r7.f3807s = r8
            r7.f3809u = r3
            n0.n r8 = r6.f6643w
            if (r8 != 0) goto L4c
        L48:
            g1.h.b(r7, r6)
            goto L4f
        L4c:
            r7.b(r8)
        L4f:
            boolean r6 = r7.k()
            if (r6 == 0) goto L84
            int r6 = r7.f3809u
            int r6 = r6 - r1
            java.lang.Object r6 = r7.m(r6)
            n0.n r6 = (n0.n) r6
            int r8 = r6.f6641u
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 != 0) goto L65
            goto L48
        L65:
            if (r6 == 0) goto L4f
            int r8 = r6.f6640t
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L81
            boolean r8 = r6 instanceof q0.q
            if (r8 == 0) goto L4f
            q0.q r6 = (q0.q) r6
            java.lang.Object r6 = r10.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L4f
            r5 = 1
            goto L84
        L81:
            n0.n r6 = r6.f6643w
            goto L65
        L84:
            int r4 = r4 + 1
            if (r4 < r2) goto L2b
            r3 = r5
            goto L96
        L8a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        L96:
            return r3
        L97:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        La3:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = r2.toString()
            r10.<init>(r0)
            throw r10
        Lad:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = r2.toString()
            r10.<init>(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.l.a(i7.c):boolean");
    }
}
