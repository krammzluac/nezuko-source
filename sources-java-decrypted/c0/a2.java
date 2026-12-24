package c0;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends e7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List f2388s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List f2389t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List f2390u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Set f2391v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Set f2392w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2393x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public /* synthetic */ h1 f2394y;
    public final /* synthetic */ b2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(b2 b2Var, c7.e eVar) {
        super(3, eVar);
        this.z = b2Var;
    }

    public static final void d(List list, List list2, List list3, Set set, Set set2) {
        list.clear();
        list2.clear();
        list3.clear();
        set.clear();
        set2.clear();
    }

    public static final void f(List list, b2 b2Var) {
        list.clear();
        synchronized (b2Var.f2404b) {
            try {
                ArrayList arrayList = b2Var.f2411i;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    a2.a.v(arrayList.get(i9));
                    list.add(null);
                }
                b2Var.f2411i.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        a2 a2Var = new a2(this.z, (c7.e) obj3);
        a2Var.f2394y = (h1) obj2;
        return a2Var.invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x009b  */
    /* JADX WARN: Code duplicated, block: B:19:0x00b0 A[Catch: all -> 0x00d5, TryCatch #0 {, blocks: (B:17:0x00a6, B:19:0x00b0, B:25:0x00be, B:27:0x00ca), top: B:43:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:25:0x00be A[Catch: all -> 0x00d5, TryCatch #0 {, blocks: (B:17:0x00a6, B:19:0x00b0, B:25:0x00be, B:27:0x00ca), top: B:43:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00ca A[Catch: all -> 0x00d5, TRY_LEAVE, TryCatch #0 {, blocks: (B:17:0x00a6, B:19:0x00b0, B:25:0x00be, B:27:0x00ca), top: B:43:0x00a6 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00db  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:38:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x011a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00db -> B:11:0x0076). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x011a -> B:40:0x011e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c0.a2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
