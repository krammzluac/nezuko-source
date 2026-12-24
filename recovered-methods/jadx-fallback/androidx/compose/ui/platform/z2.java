package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
public final class z2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u7.b f1159s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1160t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f1161u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ android.content.ContentResolver f1162v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ android.net.Uri f1163w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.a3 f1164x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ u7.g f1165y;
    public final /* synthetic */ android.content.Context z;

    public z2(android.content.ContentResolver r1, android.net.Uri r2, androidx.compose.ui.platform.a3 r3, u7.g r4, android.content.Context r5, c7.e r6) {
            r0 = this;
            r0.f1162v = r1
            r0.f1163w = r2
            r0.f1164x = r3
            r0.f1165y = r4
            r0.z = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // e7.a
    public final c7.e create(java.lang.Object r9, c7.e r10) {
            r8 = this;
            androidx.compose.ui.platform.z2 r7 = new androidx.compose.ui.platform.z2
            android.content.ContentResolver r1 = r8.f1162v
            android.net.Uri r2 = r8.f1163w
            androidx.compose.ui.platform.a3 r3 = r8.f1164x
            u7.g r4 = r8.f1165y
            android.content.Context r5 = r8.z
            r0 = r7
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f1161u = r9
            return r7
    }

    @Override // i7.e
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            v7.f r1 = (v7.f) r1
            c7.e r2 = (c7.e) r2
            c7.e r1 = r0.create(r1, r2)
            androidx.compose.ui.platform.z2 r1 = (androidx.compose.ui.platform.z2) r1
            y6.l r2 = y6.l.f10897a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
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
    }
}
