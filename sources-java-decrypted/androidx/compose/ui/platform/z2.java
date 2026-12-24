package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class z2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u7.b f1159s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1160t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f1161u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ ContentResolver f1162v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Uri f1163w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ a3 f1164x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ u7.g f1165y;
    public final /* synthetic */ Context z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(ContentResolver contentResolver, Uri uri, a3 a3Var, u7.g gVar, Context context, c7.e eVar) {
        super(2, eVar);
        this.f1162v = contentResolver;
        this.f1163w = uri;
        this.f1164x = a3Var;
        this.f1165y = gVar;
        this.z = context;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        z2 z2Var = new z2(this.f1162v, this.f1163w, this.f1164x, this.f1165y, this.z, eVar);
        z2Var.f1161u = obj;
        return z2Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((z2) create((v7.f) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f A[Catch: all -> 0x0084, TRY_LEAVE, TryCatch #0 {all -> 0x0084, blocks: (B:19:0x0047, B:23:0x0057, B:25:0x005f), top: B:35:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0082 -> B:35:0x0047). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            d7.a r0 = d7.a.f4017s
            int r1 = r9.f1160t
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            u7.b r1 = r9.f1159s
            java.lang.Object r4 = r9.f1161u
            v7.f r4 = (v7.f) r4
            w4.c6.w(r10)     // Catch: java.lang.Throwable -> L17
            r10 = r4
            goto L46
        L17:
            r10 = move-exception
            r4 = r9
            goto L90
        L1b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L23:
            u7.b r1 = r9.f1159s
            java.lang.Object r4 = r9.f1161u
            v7.f r4 = (v7.f) r4
            w4.c6.w(r10)     // Catch: java.lang.Throwable -> L17
            r5 = r4
            r4 = r9
            goto L57
        L2f:
            w4.c6.w(r10)
            java.lang.Object r10 = r9.f1161u
            v7.f r10 = (v7.f) r10
            android.content.ContentResolver r1 = r9.f1162v
            android.net.Uri r4 = r9.f1163w
            r5 = 0
            androidx.compose.ui.platform.a3 r6 = r9.f1164x
            r1.registerContentObserver(r4, r5, r6)
            u7.g r1 = r9.f1165y     // Catch: java.lang.Throwable -> L17
            u7.b r1 = r1.iterator()     // Catch: java.lang.Throwable -> L17
        L46:
            r4 = r9
        L47:
            r4.f1161u = r10     // Catch: java.lang.Throwable -> L84
            r4.f1159s = r1     // Catch: java.lang.Throwable -> L84
            r4.f1160t = r3     // Catch: java.lang.Throwable -> L84
            java.lang.Object r5 = r1.b(r4)     // Catch: java.lang.Throwable -> L84
            if (r5 != r0) goto L54
            return r0
        L54:
            r8 = r5
            r5 = r10
            r10 = r8
        L57:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L84
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L84
            if (r10 == 0) goto L86
            r1.c()     // Catch: java.lang.Throwable -> L84
            android.content.Context r10 = r4.z     // Catch: java.lang.Throwable -> L84
            android.content.ContentResolver r10 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L84
            java.lang.String r6 = "animator_duration_scale"
            r7 = 1065353216(0x3f800000, float:1.0)
            float r10 = android.provider.Settings.Global.getFloat(r10, r6, r7)     // Catch: java.lang.Throwable -> L84
            java.lang.Float r6 = new java.lang.Float     // Catch: java.lang.Throwable -> L84
            r6.<init>(r10)     // Catch: java.lang.Throwable -> L84
            r4.f1161u = r5     // Catch: java.lang.Throwable -> L84
            r4.f1159s = r1     // Catch: java.lang.Throwable -> L84
            r4.f1160t = r2     // Catch: java.lang.Throwable -> L84
            java.lang.Object r10 = r5.e(r6, r4)     // Catch: java.lang.Throwable -> L84
            if (r10 != r0) goto L82
            return r0
        L82:
            r10 = r5
            goto L47
        L84:
            r10 = move-exception
            goto L90
        L86:
            android.content.ContentResolver r10 = r4.f1162v
            androidx.compose.ui.platform.a3 r0 = r4.f1164x
            r10.unregisterContentObserver(r0)
            y6.l r10 = y6.l.f10897a
            return r10
        L90:
            android.content.ContentResolver r0 = r4.f1162v
            androidx.compose.ui.platform.a3 r1 = r4.f1164x
            r0.unregisterContentObserver(r1)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.z2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
