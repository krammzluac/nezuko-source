package c0;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class q2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Set f2596s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i7.c f2597t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public u7.g f2598u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public l0.f f2599v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f2600w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2601x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public /* synthetic */ Object f2602y;
    public final /* synthetic */ i7.a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(i7.a aVar, c7.e eVar) {
        super(2, eVar);
        this.z = aVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        q2 q2Var = new q2(this.z, eVar);
        q2Var.f2602y = obj;
        return q2Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((q2) create((v7.f) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[LOOP:2: B:54:0x0108->B:115:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x010e A[Catch: all -> 0x0027, TryCatch #3 {all -> 0x0027, blocks: (B:8:0x0021, B:34:0x00bd, B:37:0x00d2, B:39:0x00d7, B:41:0x00e1, B:61:0x011c, B:65:0x0126, B:68:0x012d, B:72:0x0145, B:74:0x014e, B:84:0x016e, B:85:0x0171, B:44:0x00e8, B:45:0x00ec, B:47:0x00f2, B:50:0x00fd, B:53:0x0104, B:54:0x0108, B:56:0x010e, B:15:0x0040, B:18:0x0056, B:25:0x008e, B:29:0x00a3, B:92:0x017c, B:93:0x017f, B:26:0x0098, B:28:0x00a0, B:89:0x0177, B:90:0x017a, B:69:0x013a, B:71:0x0142, B:81:0x0169, B:82:0x016c), top: B:105:0x000b, inners: #4, #5 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x012b -> B:78:0x0164). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x014c -> B:78:0x0164). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0163 -> B:78:0x0164). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c0.q2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
