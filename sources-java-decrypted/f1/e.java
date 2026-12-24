package f1;

import androidx.compose.ui.platform.AndroidComposeView;
import g1.i0;
import g1.j1;
import r.j0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f4327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0.h f4328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0.h f4329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0.h f4330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0.h f4331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4332f;

    public e(j1 j1Var) {
        v4.d.m(j1Var, "owner");
        this.f4327a = j1Var;
        d0.h hVar = new d0.h();
        hVar.f3807s = new g1.e[16];
        hVar.f3809u = 0;
        this.f4328b = hVar;
        d0.h hVar2 = new d0.h();
        hVar2.f3807s = new c[16];
        hVar2.f3809u = 0;
        this.f4329c = hVar2;
        d0.h hVar3 = new d0.h();
        hVar3.f3807s = new i0[16];
        hVar3.f3809u = 0;
        this.f4330d = hVar3;
        d0.h hVar4 = new d0.h();
        hVar4.f3807s = new c[16];
        hVar4.f3809u = 0;
        this.f4331e = hVar4;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0018 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0069 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0033 -> B:6:0x0018). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0036 -> B:6:0x0018). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static void b(n0.n r5, f1.c r6, java.util.HashSet r7) {
        /*
            n0.n r5 = r5.f6639s
            boolean r0 = r5.B
            if (r0 == 0) goto L6d
            d0.h r0 = new d0.h
            r1 = 16
            n0.n[] r1 = new n0.n[r1]
            r0.<init>()
            r0.f3807s = r1
            r1 = 0
            r0.f3809u = r1
            n0.n r1 = r5.f6643w
            if (r1 != 0) goto L1c
        L18:
            g1.h.b(r0, r5)
            goto L1f
        L1c:
            r0.b(r1)
        L1f:
            boolean r5 = r0.k()
            if (r5 == 0) goto L6c
            int r5 = r0.f3809u
            int r5 = r5 + (-1)
            java.lang.Object r5 = r0.m(r5)
            n0.n r5 = (n0.n) r5
            int r1 = r5.f6641u
            r1 = r1 & 32
            if (r1 == 0) goto L18
            r1 = r5
        L36:
            if (r1 == 0) goto L18
            int r2 = r1.f6640t
            r2 = r2 & 32
            if (r2 == 0) goto L69
            boolean r2 = r1 instanceof f1.f
            if (r2 == 0) goto L69
            r2 = r1
            f1.f r2 = (f1.f) r2
            boolean r3 = r2 instanceof g1.e
            if (r3 == 0) goto L5d
            r3 = r2
            g1.e r3 = (g1.e) r3
            n0.m r4 = r3.C
            boolean r4 = r4 instanceof f1.d
            if (r4 == 0) goto L5d
            java.util.HashSet r3 = r3.F
            boolean r3 = r3.contains(r6)
            if (r3 == 0) goto L5d
            r7.add(r2)
        L5d:
            q4.a r2 = r2.e()
            boolean r2 = r2.H(r6)
            r2 = r2 ^ 1
            if (r2 == 0) goto L1f
        L69:
            n0.n r1 = r1.f6643w
            goto L36
        L6c:
            return
        L6d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Check failed."
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.e.b(n0.n, f1.c, java.util.HashSet):void");
    }

    public final void a() {
        if (this.f4332f) {
            return;
        }
        this.f4332f = true;
        ((AndroidComposeView) this.f4327a).B(new j0(12, this));
    }
}
