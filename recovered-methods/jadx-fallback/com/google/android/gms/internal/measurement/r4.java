package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class r4 implements com.google.android.gms.internal.measurement.q4, n2.c, com.google.android.gms.internal.measurement.c0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static com.google.android.gms.internal.measurement.r4 f3121v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3122s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public java.lang.Object f3123t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public java.lang.Object f3124u;

    public r4(int r5) {
            r4 = this;
            r4.f3122s = r5
            r0 = 2
            if (r5 == r0) goto L87
            r1 = 0
            r2 = 4
            if (r5 == r2) goto L6d
            r3 = 8
            if (r5 == r3) goto L1e
            r0 = 14
            if (r5 == r0) goto L1a
            r4.<init>()
            r5 = 0
            r4.f3123t = r5
            r4.f3124u = r5
            return
        L1a:
            r4.<init>()
            return
        L1e:
            r4.<init>()
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r4.f3123t = r5
            com.google.android.gms.internal.measurement.s r5 = new com.google.android.gms.internal.measurement.s
            r3 = 6
            r5.<init>(r3)
            r4.f3124u = r5
            com.google.android.gms.internal.measurement.s r5 = new com.google.android.gms.internal.measurement.s
            r5.<init>(r1)
            r4.l(r5)
            com.google.android.gms.internal.measurement.s r5 = new com.google.android.gms.internal.measurement.s
            r1 = 1
            r5.<init>(r1)
            r4.l(r5)
            com.google.android.gms.internal.measurement.s r5 = new com.google.android.gms.internal.measurement.s
            r5.<init>(r0)
            r4.l(r5)
            com.google.android.gms.internal.measurement.s r5 = new com.google.android.gms.internal.measurement.s
            r0 = 3
            r5.<init>(r0)
            r4.l(r5)
            com.google.android.gms.internal.measurement.s r5 = new com.google.android.gms.internal.measurement.s
            r5.<init>(r2)
            r4.l(r5)
            com.google.android.gms.internal.measurement.s r5 = new com.google.android.gms.internal.measurement.s
            r0 = 5
            r5.<init>(r0)
            r4.l(r5)
            com.google.android.gms.internal.measurement.s r5 = new com.google.android.gms.internal.measurement.s
            r0 = 7
            r5.<init>(r0)
            r4.l(r5)
            return
        L6d:
            r4.<init>()
            d0.h r5 = new d0.h
            r0 = 16
            java.lang.ref.Reference[] r0 = new java.lang.ref.Reference[r0]
            r5.<init>()
            r5.f3807s = r0
            r5.f3809u = r1
            r4.f3123t = r5
            java.lang.ref.ReferenceQueue r5 = new java.lang.ref.ReferenceQueue
            r5.<init>()
            r4.f3124u = r5
            return
        L87:
            r4.<init>()
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            r4.f3123t = r5
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            r4.f3124u = r5
            return
    }

    public r4(int r2, int r3) {
            r1 = this;
            r1.<init>()
            r0 = 5
            r1.f3122s = r0
            int[] r2 = new int[]{r2, r3}
            r1.f3123t = r2
            r2 = 2
            float[] r2 = new float[r2]
            r2 = {x0016: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            r1.f3124u = r2
            return
    }

    public r4(int r2, int r3, int r4) {
            r1 = this;
            r1.<init>()
            r0 = 5
            r1.f3122s = r0
            int[] r2 = new int[]{r2, r3, r4}
            r1.f3123t = r2
            r2 = 3
            float[] r2 = new float[r2]
            r2 = {x0016: FILL_ARRAY_DATA , data: [0, 1056964608, 1065353216} // fill-array
            r1.f3124u = r2
            return
    }

    public /* synthetic */ r4(int r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.f3122s = r1
            r0.f3124u = r2
            return
    }

    public r4(android.content.Context r4) {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f3122s = r0
            r3.f3123t = r4
            com.google.android.gms.internal.measurement.s4 r0 = new com.google.android.gms.internal.measurement.s4
            r1 = 0
            r0.<init>(r1)
            r3.f3124u = r0
            android.content.ContentResolver r4 = r4.getContentResolver()
            android.net.Uri r0 = com.google.android.gms.internal.measurement.g4.f2896a
            java.lang.Object r1 = r3.f3124u
            android.database.ContentObserver r1 = (android.database.ContentObserver) r1
            r2 = 1
            r4.registerContentObserver(r0, r2, r1)
            return
    }

    public r4(android.widget.TextView r2) {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f3122s = r0
            r2.getClass()
            r1.f3123t = r2
            return
    }

    public r4(f5.b r3, f5.b r4) {
            r2 = this;
            r2.<init>()
            r0 = 13
            r2.f3122s = r0
            r0 = 0
            r3.getClass()
            r1 = 0
            r4.getClass()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L18
            r2.f3123t = r3
            r2.f3124u = r4
            return
        L18:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>()
            throw r3
    }

    public r4(g1.v r2) {
            r1 = this;
            r1.<init>()
            r0 = 3
            r1.f3122s = r0
            java.lang.String r0 = "rootCoordinates"
            v4.d.m(r2, r0)
            r1.f3123t = r2
            b1.h r2 = new b1.h
            r2.<init>()
            r1.f3124u = r2
            return
    }

    public /* synthetic */ r4(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.<init>()
            r0.f3122s = r2
            r0.f3123t = r1
            r0.f3124u = r3
            return
    }

    public /* synthetic */ r4(java.lang.Object r1, java.lang.Object r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f3122s = r3
            r0.f3124u = r1
            r0.f3123t = r2
            return
    }

    public r4(java.util.ArrayList r5, java.util.ArrayList r6) {
            r4 = this;
            r4.<init>()
            r0 = 5
            r4.f3122s = r0
            int r0 = r5.size()
            int[] r1 = new int[r0]
            r4.f3123t = r1
            float[] r1 = new float[r0]
            r4.f3124u = r1
            r1 = 0
        L13:
            if (r1 >= r0) goto L38
            java.lang.Object r2 = r4.f3123t
            int[] r2 = (int[]) r2
            java.lang.Object r3 = r5.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r2[r1] = r3
            java.lang.Object r2 = r4.f3124u
            float[] r2 = (float[]) r2
            java.lang.Object r3 = r6.get(r1)
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            r2[r1] = r3
            int r1 = r1 + 1
            goto L13
        L38:
            return
    }

    public static synchronized void m() {
            java.lang.Class<com.google.android.gms.internal.measurement.r4> r0 = com.google.android.gms.internal.measurement.r4.class
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.r4 r1 = com.google.android.gms.internal.measurement.r4.f3121v     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L26
            java.lang.Object r2 = r1.f3123t     // Catch: java.lang.Throwable -> L24
            r3 = r2
            android.content.Context r3 = (android.content.Context) r3     // Catch: java.lang.Throwable -> L24
            if (r3 == 0) goto L26
            java.lang.Object r1 = r1.f3124u     // Catch: java.lang.Throwable -> L24
            android.database.ContentObserver r1 = (android.database.ContentObserver) r1     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L26
            android.content.Context r2 = (android.content.Context) r2     // Catch: java.lang.Throwable -> L24
            android.content.ContentResolver r1 = r2.getContentResolver()     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.measurement.r4 r2 = com.google.android.gms.internal.measurement.r4.f3121v     // Catch: java.lang.Throwable -> L24
            java.lang.Object r2 = r2.f3124u     // Catch: java.lang.Throwable -> L24
            android.database.ContentObserver r2 = (android.database.ContentObserver) r2     // Catch: java.lang.Throwable -> L24
            r1.unregisterContentObserver(r2)     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r1 = move-exception
            goto L2b
        L26:
            r1 = 0
            com.google.android.gms.internal.measurement.r4.f3121v = r1     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)
            return
        L2b:
            monitor-exit(r0)
            throw r1
    }

    @Override // com.google.android.gms.internal.measurement.c0
    public final h.h a(com.google.android.gms.internal.measurement.n r3) {
            r2 = this;
            java.lang.Object r0 = r2.f3123t
            h.h r0 = (h.h) r0
            h.h r0 = r0.x()
            java.lang.Object r1 = r2.f3124u
            java.lang.String r1 = (java.lang.String) r1
            r0.z(r1, r3)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.q4
    public final java.lang.Object b(java.lang.String r5) {
            r4 = this;
            java.lang.Object r0 = r4.f3123t
            android.content.Context r0 = (android.content.Context) r0
            r1 = 0
            if (r0 == 0) goto L4d
            boolean r2 = com.google.android.gms.internal.measurement.l4.a()
            if (r2 == 0) goto L14
            boolean r0 = com.google.android.gms.internal.measurement.l4.b(r0)
            if (r0 != 0) goto L14
            goto L4d
        L14:
            com.google.android.gms.internal.measurement.r4 r0 = new com.google.android.gms.internal.measurement.r4     // Catch: java.lang.NullPointerException -> L2f java.lang.SecurityException -> L31 java.lang.IllegalStateException -> L33
            r2 = 10
            r0.<init>(r4, r2, r5)     // Catch: java.lang.NullPointerException -> L2f java.lang.SecurityException -> L31 java.lang.IllegalStateException -> L33
            java.lang.Object r0 = r0.k()     // Catch: java.lang.SecurityException -> L20 java.lang.NullPointerException -> L2f java.lang.IllegalStateException -> L33
            goto L2b
        L20:
            long r2 = android.os.Binder.clearCallingIdentity()     // Catch: java.lang.NullPointerException -> L2f java.lang.SecurityException -> L31 java.lang.IllegalStateException -> L33
            java.lang.Object r0 = r0.k()     // Catch: java.lang.Throwable -> L35
            android.os.Binder.restoreCallingIdentity(r2)     // Catch: java.lang.NullPointerException -> L2f java.lang.SecurityException -> L31 java.lang.IllegalStateException -> L33
        L2b:
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NullPointerException -> L2f java.lang.SecurityException -> L31 java.lang.IllegalStateException -> L33
            r1 = r0
            goto L4d
        L2f:
            r0 = move-exception
            goto L3a
        L31:
            r0 = move-exception
            goto L3a
        L33:
            r0 = move-exception
            goto L3a
        L35:
            r0 = move-exception
            android.os.Binder.restoreCallingIdentity(r2)     // Catch: java.lang.NullPointerException -> L2f java.lang.SecurityException -> L31 java.lang.IllegalStateException -> L33
            throw r0     // Catch: java.lang.NullPointerException -> L2f java.lang.SecurityException -> L31 java.lang.IllegalStateException -> L33
        L3a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to read GServices for: "
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            java.lang.String r2 = "GservicesLoader"
            android.util.Log.e(r2, r5, r0)
        L4d:
            return r1
    }

    public final void c(long r13, g1.s r15) {
            r12 = this;
            java.lang.String r0 = "pointerInputNodes"
            v4.d.m(r15, r0)
            java.lang.Object r0 = r12.f3124u
            b1.h r0 = (b1.h) r0
            int r1 = r15.f4588v
            r2 = 1
            r3 = 0
            r4 = 0
            r5 = 1
        Lf:
            if (r4 >= r1) goto L6b
            java.lang.Object[] r6 = r15.f4585s
            r6 = r6[r4]
            g1.n1 r6 = (g1.n1) r6
            if (r5 == 0) goto L53
            d0.h r7 = r0.f2197a
            int r8 = r7.f3809u
            if (r8 <= 0) goto L34
            java.lang.Object[] r7 = r7.f3807s
            r9 = 0
        L22:
            r10 = r7[r9]
            r11 = r10
            b1.g r11 = (b1.g) r11
            g1.n1 r11 = r11.f2185b
            boolean r11 = v4.d.c(r11, r6)
            if (r11 == 0) goto L30
            goto L35
        L30:
            int r9 = r9 + 1
            if (r9 < r8) goto L22
        L34:
            r10 = 0
        L35:
            b1.g r10 = (b1.g) r10
            if (r10 == 0) goto L52
            r10.f2191h = r2
            b1.p r0 = new b1.p
            r0.<init>(r13)
            d0.h r6 = r10.f2186c
            boolean r0 = r6.h(r0)
            if (r0 != 0) goto L50
            b1.p r0 = new b1.p
            r0.<init>(r13)
            r6.b(r0)
        L50:
            r0 = r10
            goto L68
        L52:
            r5 = 0
        L53:
            b1.g r7 = new b1.g
            r7.<init>(r6)
            b1.p r6 = new b1.p
            r6.<init>(r13)
            d0.h r8 = r7.f2186c
            r8.b(r6)
            d0.h r0 = r0.f2197a
            r0.b(r7)
            r0 = r7
        L68:
            int r4 = r4 + 1
            goto Lf
        L6b:
            return
    }

    public final void d() {
            r2 = this;
        L0:
            java.lang.Object r0 = r2.f3124u
            java.lang.ref.ReferenceQueue r0 = (java.lang.ref.ReferenceQueue) r0
            java.lang.ref.Reference r0 = r0.poll()
            if (r0 == 0) goto L11
            java.lang.Object r1 = r2.f3123t
            d0.h r1 = (d0.h) r1
            r1.l(r0)
        L11:
            if (r0 != 0) goto L0
            return
    }

    public final boolean e(b1.d r5, boolean r6) {
            r4 = this;
            java.lang.Object r0 = r4.f3124u
            b1.h r0 = (b1.h) r0
            java.lang.Object r1 = r5.f2161t
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r2 = r4.f3123t
            e1.l r2 = (e1.l) r2
            boolean r0 = r0.a(r1, r2, r5, r6)
            r2 = 0
            if (r0 != 0) goto L14
            return r2
        L14:
            java.lang.Object r0 = r4.f3124u
            b1.h r0 = (b1.h) r0
            java.lang.Object r3 = r4.f3123t
            e1.l r3 = (e1.l) r3
            boolean r6 = r0.e(r1, r3, r5, r6)
            java.lang.Object r0 = r4.f3124u
            b1.h r0 = (b1.h) r0
            boolean r5 = r0.d(r5)
            if (r5 != 0) goto L2c
            if (r6 == 0) goto L2d
        L2c:
            r2 = 1
        L2d:
            return r2
    }

    public final java.io.File f() {
            r4 = this;
            java.lang.String r0 = "PersistedInstallation."
            java.lang.Object r1 = r4.f3123t
            java.io.File r1 = (java.io.File) r1
            if (r1 != 0) goto L43
            monitor-enter(r4)
            java.lang.Object r1 = r4.f3123t     // Catch: java.lang.Throwable -> L3d
            java.io.File r1 = (java.io.File) r1     // Catch: java.lang.Throwable -> L3d
            if (r1 != 0) goto L3f
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r2 = r4.f3124u     // Catch: java.lang.Throwable -> L3d
            a6.g r2 = (a6.g) r2     // Catch: java.lang.Throwable -> L3d
            r2.a()     // Catch: java.lang.Throwable -> L3d
            android.content.Context r2 = r2.f342a     // Catch: java.lang.Throwable -> L3d
            java.io.File r2 = r2.getFilesDir()     // Catch: java.lang.Throwable -> L3d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3d
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r0 = r4.f3124u     // Catch: java.lang.Throwable -> L3d
            a6.g r0 = (a6.g) r0     // Catch: java.lang.Throwable -> L3d
            java.lang.String r0 = r0.c()     // Catch: java.lang.Throwable -> L3d
            r3.append(r0)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r0 = ".json"
            r3.append(r0)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L3d
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L3d
            r4.f3123t = r1     // Catch: java.lang.Throwable -> L3d
            goto L3f
        L3d:
            r0 = move-exception
            goto L41
        L3f:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3d
            goto L43
        L41:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3d
            throw r0
        L43:
            java.lang.Object r0 = r4.f3123t
            java.io.File r0 = (java.io.File) r0
            return r0
    }

    public final void g(m6.a r5) {
            r4 = this;
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L77
            r0.<init>()     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "Fid"
            java.lang.String r2 = r5.f6529a     // Catch: java.lang.Throwable -> L77
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "Status"
            m6.c r2 = r5.f6530b     // Catch: java.lang.Throwable -> L77
            int r2 = r2.ordinal()     // Catch: java.lang.Throwable -> L77
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "AuthToken"
            java.lang.String r2 = r5.f6531c     // Catch: java.lang.Throwable -> L77
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "RefreshToken"
            java.lang.String r2 = r5.f6532d     // Catch: java.lang.Throwable -> L77
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "TokenCreationEpochInSecs"
            long r2 = r5.f6534f     // Catch: java.lang.Throwable -> L77
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "ExpiresInSecs"
            long r2 = r5.f6533e     // Catch: java.lang.Throwable -> L77
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "FisError"
            java.lang.String r5 = r5.f6535g     // Catch: java.lang.Throwable -> L77
            r0.put(r1, r5)     // Catch: java.lang.Throwable -> L77
            java.lang.String r5 = "PersistedInstallation"
            java.lang.String r1 = "tmp"
            java.lang.Object r2 = r4.f3124u     // Catch: java.lang.Throwable -> L77
            a6.g r2 = (a6.g) r2     // Catch: java.lang.Throwable -> L77
            r2.a()     // Catch: java.lang.Throwable -> L77
            android.content.Context r2 = r2.f342a     // Catch: java.lang.Throwable -> L77
            java.io.File r2 = r2.getFilesDir()     // Catch: java.lang.Throwable -> L77
            java.io.File r5 = java.io.File.createTempFile(r5, r1, r2)     // Catch: java.lang.Throwable -> L77
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L77
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L77
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L77
            java.lang.String r2 = "UTF-8"
            byte[] r0 = r0.getBytes(r2)     // Catch: java.lang.Throwable -> L77
            r1.write(r0)     // Catch: java.lang.Throwable -> L77
            r1.close()     // Catch: java.lang.Throwable -> L77
            java.io.File r0 = r4.f()     // Catch: java.lang.Throwable -> L77
            boolean r5 = r5.renameTo(r0)     // Catch: java.lang.Throwable -> L77
            if (r5 == 0) goto L6f
            goto L77
        L6f:
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> L77
            java.lang.String r0 = "unable to rename the tmpfile to PersistedInstallation"
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L77
            throw r5     // Catch: java.lang.Throwable -> L77
        L77:
            return
    }

    public final m6.a h() {
            r13 = this;
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 16384(0x4000, float:2.2959E-41)
            byte[] r2 = new byte[r1]
            r3 = 0
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L35
            java.io.File r5 = r13.f()     // Catch: java.lang.Throwable -> L35
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L35
        L13:
            int r5 = r4.read(r2, r3, r1)     // Catch: java.lang.Throwable -> L26
            if (r5 >= 0) goto L28
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L26
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L26
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L26
            r4.close()     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L35
            goto L3a
        L26:
            r0 = move-exception
            goto L2c
        L28:
            r0.write(r2, r3, r5)     // Catch: java.lang.Throwable -> L26
            goto L13
        L2c:
            r4.close()     // Catch: java.lang.Throwable -> L30
            goto L34
        L30:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L35
        L34:
            throw r0     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L35
        L35:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
        L3a:
            java.lang.String r0 = "Fid"
            r2 = 0
            java.lang.String r0 = r1.optString(r0, r2)
            java.lang.String r4 = "Status"
            int r3 = r1.optInt(r4, r3)
            java.lang.String r4 = "AuthToken"
            java.lang.String r4 = r1.optString(r4, r2)
            java.lang.String r5 = "RefreshToken"
            java.lang.String r5 = r1.optString(r5, r2)
            java.lang.String r6 = "TokenCreationEpochInSecs"
            r7 = 0
            long r9 = r1.optLong(r6, r7)
            java.lang.String r6 = "ExpiresInSecs"
            long r11 = r1.optLong(r6, r7)
            java.lang.String r6 = "FisError"
            java.lang.String r1 = r1.optString(r6, r2)
            int r2 = m6.a.f6528h
            j.d4 r2 = new j.d4
            r2.<init>()
            java.lang.Long r6 = java.lang.Long.valueOf(r7)
            r2.f5329f = r6
            m6.c r6 = m6.c.f6539s
            r2.h(r6)
            java.lang.Long r6 = java.lang.Long.valueOf(r7)
            r2.f5328e = r6
            r2.f5324a = r0
            m6.c[] r0 = m6.c.values()
            r0 = r0[r3]
            r2.h(r0)
            r2.f5326c = r4
            r2.f5327d = r5
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            r2.f5329f = r0
            java.lang.Long r0 = java.lang.Long.valueOf(r11)
            r2.f5328e = r0
            r2.f5330g = r1
            m6.a r0 = r2.f()
            return r0
    }

    public final void i(a0.a r3) {
            r2 = this;
            java.lang.String r0 = "indicationInstance"
            v4.d.m(r3, r0)
            java.lang.Object r0 = r2.f3123t
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r3)
            a0.s r0 = (a0.s) r0
            if (r0 == 0) goto L1b
            java.lang.Object r1 = r2.f3124u
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r0 = r1.remove(r0)
            a0.a r0 = (a0.a) r0
        L1b:
            java.lang.Object r0 = r2.f3123t
            java.util.Map r0 = (java.util.Map) r0
            r0.remove(r3)
            return
    }

    public final com.google.android.gms.internal.measurement.n j(h.h r13, com.google.android.gms.internal.measurement.n r14) {
            r12 = this;
            com.google.android.gms.internal.measurement.z5.w(r13)
            boolean r0 = r14 instanceof com.google.android.gms.internal.measurement.q
            if (r0 == 0) goto Lce6
            com.google.android.gms.internal.measurement.q r14 = (com.google.android.gms.internal.measurement.q) r14
            java.util.ArrayList r0 = r14.f3102t
            java.lang.Object r1 = r12.f3123t
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r14 = r14.f3101s
            boolean r1 = r1.containsKey(r14)
            if (r1 == 0) goto L22
            java.lang.Object r1 = r12.f3123t
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r1 = r1.get(r14)
            com.google.android.gms.internal.measurement.u r1 = (com.google.android.gms.internal.measurement.u) r1
            goto L26
        L22:
            java.lang.Object r1 = r12.f3124u
            com.google.android.gms.internal.measurement.s r1 = (com.google.android.gms.internal.measurement.s) r1
        L26:
            com.google.android.gms.internal.measurement.s r1 = (com.google.android.gms.internal.measurement.s) r1
            int r2 = r1.f3134b
            r3 = 2
            r4 = 0
            r5 = 1
            java.lang.String r6 = "break"
            java.lang.String r7 = "return"
            r8 = 3
            r9 = 0
            switch(r2) {
                case 0: goto Lb21;
                case 1: goto Labd;
                case 2: goto L8b7;
                case 3: goto L83c;
                case 4: goto L59f;
                case 5: goto L3ff;
                case 6: goto L3c1;
                default: goto L36;
            }
        L36:
            int[] r2 = com.google.android.gms.internal.measurement.e0.f2804a
            com.google.android.gms.internal.measurement.f0 r6 = com.google.android.gms.internal.measurement.z5.q(r14)
            int r6 = r6.ordinal()
            r2 = r2[r6]
            switch(r2) {
                case 1: goto L365;
                case 2: goto L2f4;
                case 3: goto L2bb;
                case 4: goto L253;
                case 5: goto L22d;
                case 6: goto L1f8;
                case 7: goto L15a;
                case 8: goto L15a;
                case 9: goto L151;
                case 10: goto Le6;
                case 11: goto L92;
                case 12: goto L8c;
                case 13: goto L49;
                default: goto L45;
            }
        L45:
            r1.a(r14)
            throw r4
        L49:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.B0
            com.google.android.gms.internal.measurement.z5.D(r14, r5, r0)
            java.util.Iterator r14 = r0.iterator()
        L52:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L88
            java.lang.Object r0 = r14.next()
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r13.u(r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.p
            if (r1 == 0) goto L70
            java.lang.String r0 = r0.f()
            com.google.android.gms.internal.measurement.t r1 = com.google.android.gms.internal.measurement.n.f3039c
            r13.z(r0, r1)
            goto L52
        L70:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Object[] r14 = new java.lang.Object[r5]
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getCanonicalName()
            r14[r9] = r0
            java.lang.String r0 = "Expected string for var name. got %s"
            java.lang.String r14 = java.lang.String.format(r0, r14)
            r13.<init>(r14)
            throw r13
        L88:
            com.google.android.gms.internal.measurement.t r13 = com.google.android.gms.internal.measurement.n.f3039c
            goto Lce5
        L8c:
            com.google.android.gms.internal.measurement.f0 r13 = com.google.android.gms.internal.measurement.f0.A0
            com.google.android.gms.internal.measurement.z5.v(r13, r9, r0)
            goto L88
        L92:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2866z0
            com.google.android.gms.internal.measurement.z5.v(r14, r5, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r13 = r13.u(r14)
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.t
            if (r14 == 0) goto La8
            java.lang.String r13 = "undefined"
            goto Lce
        La8:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.f
            if (r14 == 0) goto Laf
            java.lang.String r13 = "boolean"
            goto Lce
        Laf:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.g
            if (r14 == 0) goto Lb6
            java.lang.String r13 = "number"
            goto Lce
        Lb6:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.p
            if (r14 == 0) goto Lbd
            java.lang.String r13 = "string"
            goto Lce
        Lbd:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.o
            if (r14 == 0) goto Lc4
            java.lang.String r13 = "function"
            goto Lce
        Lc4:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.q
            if (r14 != 0) goto Ld6
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.h
            if (r14 != 0) goto Ld6
            java.lang.String r13 = "object"
        Lce:
            com.google.android.gms.internal.measurement.p r14 = new com.google.android.gms.internal.measurement.p
            r14.<init>(r13)
        Ld3:
            r13 = r14
            goto Lce5
        Ld6:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r0[r9] = r13
            java.lang.String r13 = "Unsupported value type %s in typeof"
            java.lang.String r13 = java.lang.String.format(r13, r0)
            r14.<init>(r13)
            throw r14
        Le6:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2859v0
            com.google.android.gms.internal.measurement.z5.v(r14, r8, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            com.google.android.gms.internal.measurement.n r1 = r13.u(r1)
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r13 = r13.u(r0)
            com.google.android.gms.internal.measurement.t r0 = com.google.android.gms.internal.measurement.n.f3039c
            if (r14 == r0) goto L137
            com.google.android.gms.internal.measurement.l r0 = com.google.android.gms.internal.measurement.n.f3040d
            if (r14 == r0) goto L137
            boolean r0 = r14 instanceof com.google.android.gms.internal.measurement.e
            if (r0 == 0) goto L128
            boolean r0 = r1 instanceof com.google.android.gms.internal.measurement.g
            if (r0 == 0) goto L128
            com.google.android.gms.internal.measurement.e r14 = (com.google.android.gms.internal.measurement.e) r14
            java.lang.Double r0 = r1.i()
            int r0 = r0.intValue()
            r14.u(r0, r13)
            goto Lce5
        L128:
            boolean r0 = r14 instanceof com.google.android.gms.internal.measurement.i
            if (r0 == 0) goto Lce5
            com.google.android.gms.internal.measurement.i r14 = (com.google.android.gms.internal.measurement.i) r14
            java.lang.String r0 = r1.f()
            r14.n(r0, r13)
            goto Lce5
        L137:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r1 = r1.f()
            r0[r9] = r1
            java.lang.String r14 = r14.f()
            r0[r5] = r14
            java.lang.String r14 = "Can't set property %s of %s"
            java.lang.String r14 = java.lang.String.format(r14, r0)
            r13.<init>(r14)
            throw r13
        L151:
            com.google.android.gms.internal.measurement.f0 r13 = com.google.android.gms.internal.measurement.f0.f2848n0
            com.google.android.gms.internal.measurement.z5.v(r13, r9, r0)
            com.google.android.gms.internal.measurement.l r13 = com.google.android.gms.internal.measurement.n.f3040d
            goto Lce5
        L15a:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2835a0
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Object r0 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r13 = r13.u(r0)
            boolean r0 = r14 instanceof com.google.android.gms.internal.measurement.e
            if (r0 == 0) goto L18d
            boolean r0 = com.google.android.gms.internal.measurement.z5.F(r13)
            if (r0 == 0) goto L18d
            com.google.android.gms.internal.measurement.e r14 = (com.google.android.gms.internal.measurement.e) r14
            java.lang.Double r13 = r13.i()
            int r13 = r13.intValue()
            com.google.android.gms.internal.measurement.n r13 = r14.p(r13)
            goto Lce5
        L18d:
            boolean r0 = r14 instanceof com.google.android.gms.internal.measurement.i
            if (r0 == 0) goto L19d
            com.google.android.gms.internal.measurement.i r14 = (com.google.android.gms.internal.measurement.i) r14
            java.lang.String r13 = r13.f()
            com.google.android.gms.internal.measurement.n r13 = r14.b(r13)
            goto Lce5
        L19d:
            boolean r0 = r14 instanceof com.google.android.gms.internal.measurement.p
            if (r0 == 0) goto L88
            java.lang.String r0 = r13.f()
            java.lang.String r1 = "length"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1c1
            com.google.android.gms.internal.measurement.g r13 = new com.google.android.gms.internal.measurement.g
            java.lang.String r14 = r14.f()
            int r14 = r14.length()
            double r0 = (double) r14
            java.lang.Double r14 = java.lang.Double.valueOf(r0)
            r13.<init>(r14)
            goto Lce5
        L1c1:
            boolean r0 = com.google.android.gms.internal.measurement.z5.F(r13)
            if (r0 == 0) goto L88
            java.lang.Double r0 = r13.i()
            double r0 = r0.doubleValue()
            java.lang.String r2 = r14.f()
            int r2 = r2.length()
            double r2 = (double) r2
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L88
            com.google.android.gms.internal.measurement.p r0 = new com.google.android.gms.internal.measurement.p
            java.lang.String r14 = r14.f()
            java.lang.Double r13 = r13.i()
            int r13 = r13.intValue()
            char r13 = r14.charAt(r13)
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r0.<init>(r13)
        L1f5:
            r13 = r0
            goto Lce5
        L1f8:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.Y
            com.google.android.gms.internal.measurement.z5.v(r14, r5, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            boolean r0 = r14 instanceof com.google.android.gms.internal.measurement.p
            if (r0 == 0) goto L215
            java.lang.String r14 = r14.f()
            com.google.android.gms.internal.measurement.n r13 = r13.w(r14)
            goto Lce5
        L215:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.Class r14 = r14.getClass()
            java.lang.String r14 = r14.getCanonicalName()
            r0[r9] = r14
            java.lang.String r14 = "Expected string for get var. got %s"
            java.lang.String r14 = java.lang.String.format(r14, r0)
            r13.<init>(r14)
            throw r13
        L22d:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.P
            com.google.android.gms.internal.measurement.z5.D(r14, r5, r0)
            com.google.android.gms.internal.measurement.t r14 = com.google.android.gms.internal.measurement.n.f3039c
        L234:
            int r1 = r0.size()
            if (r9 >= r1) goto Ld3
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            boolean r1 = r14 instanceof com.google.android.gms.internal.measurement.h
            if (r1 != 0) goto L24b
            int r9 = r9 + 1
            goto L234
        L24b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "ControlValue cannot be in an expression list"
            r13.<init>(r14)
            throw r13
        L253:
            boolean r14 = r0.isEmpty()
            if (r14 == 0) goto L260
            com.google.android.gms.internal.measurement.m r13 = new com.google.android.gms.internal.measurement.m
            r13.<init>()
            goto Lce5
        L260:
            int r14 = r0.size()
            int r14 = r14 % r3
            if (r14 != 0) goto L2a3
            com.google.android.gms.internal.measurement.m r14 = new com.google.android.gms.internal.measurement.m
            r14.<init>()
        L26c:
            int r1 = r0.size()
            int r1 = r1 - r5
            if (r9 >= r1) goto Ld3
            java.lang.Object r1 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            com.google.android.gms.internal.measurement.n r1 = r13.u(r1)
            int r2 = r9 + 1
            java.lang.Object r2 = r0.get(r2)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.n) r2
            com.google.android.gms.internal.measurement.n r2 = r13.u(r2)
            boolean r3 = r1 instanceof com.google.android.gms.internal.measurement.h
            if (r3 != 0) goto L29b
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.h
            if (r3 != 0) goto L29b
            java.lang.String r1 = r1.f()
            r14.n(r1, r2)
            int r9 = r9 + 2
            goto L26c
        L29b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "Failed to evaluate map entry"
            r13.<init>(r14)
            throw r13
        L2a3:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Object[] r14 = new java.lang.Object[r5]
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r14[r9] = r0
            java.lang.String r0 = "CREATE_OBJECT requires an even number of arguments, found %s"
            java.lang.String r14 = java.lang.String.format(r0, r14)
            r13.<init>(r14)
            throw r13
        L2bb:
            boolean r14 = r0.isEmpty()
            if (r14 == 0) goto L2c8
            com.google.android.gms.internal.measurement.e r13 = new com.google.android.gms.internal.measurement.e
            r13.<init>()
            goto Lce5
        L2c8:
            com.google.android.gms.internal.measurement.e r14 = new com.google.android.gms.internal.measurement.e
            r14.<init>()
            java.util.Iterator r0 = r0.iterator()
        L2d1:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Ld3
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            com.google.android.gms.internal.measurement.n r1 = r13.u(r1)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.h
            if (r2 != 0) goto L2ec
            int r2 = r9 + 1
            r14.u(r9, r1)
            r9 = r2
            goto L2d1
        L2ec:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "Failed to evaluate array element"
            r13.<init>(r14)
            throw r13
        L2f4:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.H
            com.google.android.gms.internal.measurement.z5.D(r14, r3, r0)
            int r14 = r0.size()
            int r14 = r14 % r3
            if (r14 != 0) goto L34d
            r14 = 0
        L301:
            int r1 = r0.size()
            int r1 = r1 - r5
            if (r14 >= r1) goto L88
            java.lang.Object r1 = r0.get(r14)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            com.google.android.gms.internal.measurement.n r1 = r13.u(r1)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.p
            if (r2 == 0) goto L335
            java.lang.String r1 = r1.f()
            int r2 = r14 + 1
            java.lang.Object r2 = r0.get(r2)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.n) r2
            com.google.android.gms.internal.measurement.n r2 = r13.u(r2)
            r13.z(r1, r2)
            java.lang.Object r2 = r13.f4736d
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.put(r1, r3)
            int r14 = r14 + 2
            goto L301
        L335:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Object[] r14 = new java.lang.Object[r5]
            java.lang.Class r0 = r1.getClass()
            java.lang.String r0 = r0.getCanonicalName()
            r14[r9] = r0
            java.lang.String r0 = "Expected string for const name. got %s"
            java.lang.String r14 = java.lang.String.format(r0, r14)
            r13.<init>(r14)
            throw r13
        L34d:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Object[] r14 = new java.lang.Object[r5]
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r14[r9] = r0
            java.lang.String r0 = "CONST requires an even number of arguments, found %s"
            java.lang.String r14 = java.lang.String.format(r0, r14)
            r13.<init>(r14)
            throw r13
        L365:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2860w
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            boolean r1 = r14 instanceof com.google.android.gms.internal.measurement.p
            if (r1 == 0) goto L3a9
            java.lang.String r1 = r14.f()
            boolean r1 = r13.A(r1)
            if (r1 == 0) goto L395
            java.lang.Object r0 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r13.u(r0)
            java.lang.String r14 = r14.f()
            r13.B(r14, r0)
            goto L1f5
        L395:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.String r14 = r14.f()
            r0[r9] = r14
            java.lang.String r14 = "Attempting to assign undefined value %s"
            java.lang.String r14 = java.lang.String.format(r14, r0)
            r13.<init>(r14)
            throw r13
        L3a9:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.Class r14 = r14.getClass()
            java.lang.String r14 = r14.getCanonicalName()
            r0[r9] = r14
            java.lang.String r14 = "Expected string for assign var. got %s"
            java.lang.String r14 = java.lang.String.format(r14, r0)
            r13.<init>(r14)
            throw r13
        L3c1:
            if (r14 == 0) goto L3ef
            boolean r1 = r14.isEmpty()
            if (r1 != 0) goto L3ef
            boolean r1 = r13.A(r14)
            if (r1 == 0) goto L3ef
            com.google.android.gms.internal.measurement.n r1 = r13.w(r14)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.j
            if (r2 == 0) goto L3df
            com.google.android.gms.internal.measurement.j r1 = (com.google.android.gms.internal.measurement.j) r1
            com.google.android.gms.internal.measurement.n r13 = r1.c(r13, r0)
            goto Lce5
        L3df:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r0[r9] = r14
            java.lang.String r14 = "Function %s is not defined"
            java.lang.String r14 = java.lang.String.format(r14, r0)
            r13.<init>(r14)
            throw r13
        L3ef:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r0[r9] = r14
            java.lang.String r14 = "Command not found: %s"
            java.lang.String r14 = java.lang.String.format(r14, r0)
            r13.<init>(r14)
            throw r13
        L3ff:
            int[] r2 = com.google.android.gms.internal.measurement.d0.f2787a
            com.google.android.gms.internal.measurement.f0 r6 = com.google.android.gms.internal.measurement.z5.q(r14)
            int r6 = r6.ordinal()
            r2 = r2[r6]
            r6 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            switch(r2) {
                case 1: goto L546;
                case 2: goto L511;
                case 3: goto L4dc;
                case 4: goto L4a6;
                case 5: goto L482;
                case 6: goto L46a;
                case 7: goto L46a;
                case 8: goto L45b;
                case 9: goto L45b;
                case 10: goto L414;
                default: goto L410;
            }
        L410:
            r1.a(r14)
            throw r4
        L414:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2861w0
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Object r0 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r13 = r13.u(r0)
            java.lang.Double r13 = r13.i()
            double r0 = r13.doubleValue()
            double r0 = r0 * r6
            java.lang.Double r13 = java.lang.Double.valueOf(r0)
            if (r13 != 0) goto L443
            r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            java.lang.Double r13 = java.lang.Double.valueOf(r0)
        L443:
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r14 = r14.i()
            double r1 = r14.doubleValue()
            double r13 = r13.doubleValue()
            double r13 = r13 + r1
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r0.<init>(r13)
            goto L1f5
        L45b:
            com.google.android.gms.internal.measurement.z5.x(r14, r5, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r13 = r13.u(r14)
            goto Lce5
        L46a:
            com.google.android.gms.internal.measurement.z5.x(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Object r0 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            r13.u(r0)
            goto Ld3
        L482:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2845k0
            com.google.android.gms.internal.measurement.z5.v(r14, r5, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r13 = r13.u(r14)
            com.google.android.gms.internal.measurement.g r14 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r13 = r13.i()
            double r0 = r13.doubleValue()
            double r0 = r0 * r6
            java.lang.Double r13 = java.lang.Double.valueOf(r0)
            r14.<init>(r13)
            goto Ld3
        L4a6:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2844j0
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Double r14 = r14.i()
            double r1 = r14.doubleValue()
            java.lang.Object r14 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r13 = r13.u(r14)
            java.lang.Double r13 = r13.i()
            double r13 = r13.doubleValue()
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            double r1 = r1 * r13
            java.lang.Double r13 = java.lang.Double.valueOf(r1)
            r0.<init>(r13)
            goto L1f5
        L4dc:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2843i0
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Double r14 = r14.i()
            double r1 = r14.doubleValue()
            java.lang.Object r14 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r13 = r13.u(r14)
            java.lang.Double r13 = r13.i()
            double r13 = r13.doubleValue()
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            double r1 = r1 % r13
            java.lang.Double r13 = java.lang.Double.valueOf(r1)
            r0.<init>(r13)
            goto L1f5
        L511:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.N
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Double r14 = r14.i()
            double r1 = r14.doubleValue()
            java.lang.Object r14 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r13 = r13.u(r14)
            java.lang.Double r13 = r13.i()
            double r13 = r13.doubleValue()
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            double r1 = r1 / r13
            java.lang.Double r13 = java.lang.Double.valueOf(r1)
            r0.<init>(r13)
            goto L1f5
        L546:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2854t
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Object r0 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r13 = r13.u(r0)
            boolean r0 = r14 instanceof com.google.android.gms.internal.measurement.i
            if (r0 != 0) goto L58c
            boolean r0 = r14 instanceof com.google.android.gms.internal.measurement.p
            if (r0 != 0) goto L58c
            boolean r0 = r13 instanceof com.google.android.gms.internal.measurement.i
            if (r0 != 0) goto L58c
            boolean r0 = r13 instanceof com.google.android.gms.internal.measurement.p
            if (r0 == 0) goto L570
            goto L58c
        L570:
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r14 = r14.i()
            double r1 = r14.doubleValue()
            java.lang.Double r13 = r13.i()
            double r13 = r13.doubleValue()
            double r13 = r13 + r1
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r0.<init>(r13)
            goto L1f5
        L58c:
            com.google.android.gms.internal.measurement.p r0 = new com.google.android.gms.internal.measurement.p
            java.lang.String r14 = r14.f()
            java.lang.String r13 = r13.f()
            java.lang.String r13 = a2.a.n(r14, r13)
            r0.<init>(r13)
            goto L1f5
        L59f:
            int[] r2 = com.google.android.gms.internal.measurement.b0.f2765a
            com.google.android.gms.internal.measurement.f0 r10 = com.google.android.gms.internal.measurement.z5.q(r14)
            int r10 = r10.ordinal()
            r2 = r2[r10]
            r10 = 9
            r11 = 4
            switch(r2) {
                case 1: goto L803;
                case 2: goto L7ca;
                case 3: goto L788;
                case 4: goto L6e8;
                case 5: goto L6af;
                case 6: goto L676;
                case 7: goto L638;
                case 8: goto L5b5;
                default: goto L5b1;
            }
        L5b1:
            r1.a(r14)
            throw r4
        L5b5:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.C0
            com.google.android.gms.internal.measurement.z5.v(r14, r11, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            java.lang.Object r2 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.n) r2
            java.lang.Object r0 = r0.get(r8)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r13.u(r0)
            com.google.android.gms.internal.measurement.n r2 = r13.u(r2)
            java.lang.Boolean r2 = r2.a()
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L604
            r2 = r0
            com.google.android.gms.internal.measurement.e r2 = (com.google.android.gms.internal.measurement.e) r2
            com.google.android.gms.internal.measurement.n r2 = r13.t(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.h
            if (r3 == 0) goto L604
            com.google.android.gms.internal.measurement.h r2 = (com.google.android.gms.internal.measurement.h) r2
            java.lang.String r3 = r2.f2908t
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L634
            java.lang.String r3 = r2.f2908t
            boolean r3 = r7.equals(r3)
            if (r3 == 0) goto L604
        L601:
            r13 = r2
            goto Lce5
        L604:
            com.google.android.gms.internal.measurement.n r2 = r13.u(r14)
            java.lang.Boolean r2 = r2.a()
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L634
            r2 = r0
            com.google.android.gms.internal.measurement.e r2 = (com.google.android.gms.internal.measurement.e) r2
            com.google.android.gms.internal.measurement.n r2 = r13.t(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.h
            if (r3 == 0) goto L630
            com.google.android.gms.internal.measurement.h r2 = (com.google.android.gms.internal.measurement.h) r2
            java.lang.String r3 = r2.f2908t
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L634
            java.lang.String r3 = r2.f2908t
            boolean r3 = r7.equals(r3)
            if (r3 == 0) goto L630
            goto L601
        L630:
            r13.u(r1)
            goto L604
        L634:
            com.google.android.gms.internal.measurement.t r13 = com.google.android.gms.internal.measurement.n.f3039c
            goto Lce5
        L638:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.X
            com.google.android.gms.internal.measurement.z5.v(r14, r8, r0)
            java.lang.Object r14 = r0.get(r9)
            boolean r14 = r14 instanceof com.google.android.gms.internal.measurement.p
            if (r14 == 0) goto L66e
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            java.lang.String r14 = r14.f()
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            com.google.android.gms.internal.measurement.n r1 = r13.u(r1)
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r13.u(r0)
            com.google.android.gms.internal.measurement.r4 r2 = new com.google.android.gms.internal.measurement.r4
            r2.<init>(r13, r10, r14)
        L668:
            com.google.android.gms.internal.measurement.n r13 = com.google.android.gms.internal.measurement.s.e(r2, r1, r0)
            goto Lce5
        L66e:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_OF_LET must be a string"
            r13.<init>(r14)
            throw r13
        L676:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.W
            com.google.android.gms.internal.measurement.z5.v(r14, r8, r0)
            java.lang.Object r14 = r0.get(r9)
            boolean r14 = r14 instanceof com.google.android.gms.internal.measurement.p
            if (r14 == 0) goto L6a7
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            java.lang.String r14 = r14.f()
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            com.google.android.gms.internal.measurement.n r1 = r13.u(r1)
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r13.u(r0)
            com.google.android.gms.internal.measurement.a0 r2 = new com.google.android.gms.internal.measurement.a0
            r2.<init>(r13, r14, r9)
            goto L668
        L6a7:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_OF_CONST must be a string"
            r13.<init>(r14)
            throw r13
        L6af:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.V
            com.google.android.gms.internal.measurement.z5.v(r14, r8, r0)
            java.lang.Object r14 = r0.get(r9)
            boolean r14 = r14 instanceof com.google.android.gms.internal.measurement.p
            if (r14 == 0) goto L6e0
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            java.lang.String r14 = r14.f()
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            com.google.android.gms.internal.measurement.n r1 = r13.u(r1)
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r13.u(r0)
            com.google.android.gms.internal.measurement.a0 r2 = new com.google.android.gms.internal.measurement.a0
            r2.<init>(r13, r14, r5)
            goto L668
        L6e0:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_OF must be a string"
            r13.<init>(r14)
            throw r13
        L6e8:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.U
            com.google.android.gms.internal.measurement.z5.v(r14, r11, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            boolean r1 = r14 instanceof com.google.android.gms.internal.measurement.e
            if (r1 == 0) goto L780
            com.google.android.gms.internal.measurement.e r14 = (com.google.android.gms.internal.measurement.e) r14
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            java.lang.Object r2 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.n) r2
            java.lang.Object r0 = r0.get(r8)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r13.u(r0)
            h.h r3 = r13.x()
            r4 = 0
        L718:
            int r5 = r14.r()
            if (r4 >= r5) goto L730
            com.google.android.gms.internal.measurement.n r5 = r14.p(r4)
            java.lang.String r5 = r5.f()
            com.google.android.gms.internal.measurement.n r8 = r13.w(r5)
            r3.B(r5, r8)
            int r4 = r4 + 1
            goto L718
        L730:
            com.google.android.gms.internal.measurement.n r4 = r13.u(r1)
            java.lang.Boolean r4 = r4.a()
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L634
            r4 = r0
            com.google.android.gms.internal.measurement.e r4 = (com.google.android.gms.internal.measurement.e) r4
            com.google.android.gms.internal.measurement.n r4 = r13.t(r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.h
            if (r5 == 0) goto L75e
            com.google.android.gms.internal.measurement.h r4 = (com.google.android.gms.internal.measurement.h) r4
            java.lang.String r5 = r4.f2908t
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto L634
            java.lang.String r5 = r4.f2908t
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L75e
            r13 = r4
            goto Lce5
        L75e:
            h.h r4 = r13.x()
            r5 = 0
        L763:
            int r8 = r14.r()
            if (r5 >= r8) goto L77b
            com.google.android.gms.internal.measurement.n r8 = r14.p(r5)
            java.lang.String r8 = r8.f()
            com.google.android.gms.internal.measurement.n r10 = r3.w(r8)
            r4.B(r8, r10)
            int r5 = r5 + 1
            goto L763
        L77b:
            r4.u(r2)
            r3 = r4
            goto L730
        L780:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Initializer variables in FOR_LET must be an ArrayList"
            r13.<init>(r14)
            throw r13
        L788:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.T
            com.google.android.gms.internal.measurement.z5.v(r14, r8, r0)
            java.lang.Object r14 = r0.get(r9)
            boolean r14 = r14 instanceof com.google.android.gms.internal.measurement.p
            if (r14 == 0) goto L7c2
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            java.lang.String r14 = r14.f()
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            com.google.android.gms.internal.measurement.n r1 = r13.u(r1)
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r13.u(r0)
            com.google.android.gms.internal.measurement.r4 r2 = new com.google.android.gms.internal.measurement.r4
            r2.<init>(r13, r10, r14)
        L7b8:
            java.util.Iterator r13 = r1.g()
            com.google.android.gms.internal.measurement.n r13 = com.google.android.gms.internal.measurement.s.b(r2, r13, r0)
            goto Lce5
        L7c2:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_IN_LET must be a string"
            r13.<init>(r14)
            throw r13
        L7ca:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.S
            com.google.android.gms.internal.measurement.z5.v(r14, r8, r0)
            java.lang.Object r14 = r0.get(r9)
            boolean r14 = r14 instanceof com.google.android.gms.internal.measurement.p
            if (r14 == 0) goto L7fb
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            java.lang.String r14 = r14.f()
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            com.google.android.gms.internal.measurement.n r1 = r13.u(r1)
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r13.u(r0)
            com.google.android.gms.internal.measurement.a0 r2 = new com.google.android.gms.internal.measurement.a0
            r2.<init>(r13, r14, r9)
            goto L7b8
        L7fb:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_IN_CONST must be a string"
            r13.<init>(r14)
            throw r13
        L803:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.R
            com.google.android.gms.internal.measurement.z5.v(r14, r8, r0)
            java.lang.Object r14 = r0.get(r9)
            boolean r14 = r14 instanceof com.google.android.gms.internal.measurement.p
            if (r14 == 0) goto L834
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            java.lang.String r14 = r14.f()
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            com.google.android.gms.internal.measurement.n r1 = r13.u(r1)
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r13.u(r0)
            com.google.android.gms.internal.measurement.a0 r2 = new com.google.android.gms.internal.measurement.a0
            r2.<init>(r13, r14, r5)
            goto L7b8
        L834:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Variable name in FOR_IN must be a string"
            r13.<init>(r14)
            throw r13
        L83c:
            int[] r2 = com.google.android.gms.internal.measurement.z.f3236a
            com.google.android.gms.internal.measurement.f0 r6 = com.google.android.gms.internal.measurement.z5.q(r14)
            int r6 = r6.ordinal()
            r2 = r2[r6]
            if (r2 == r5) goto L89c
            if (r2 == r3) goto L879
            if (r2 != r8) goto L875
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2849o0
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Boolean r1 = r14.a()
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L869
            goto Ld3
        L869:
            java.lang.Object r14 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r13 = r13.u(r14)
            goto Lce5
        L875:
            r1.a(r14)
            throw r4
        L879:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2846l0
            com.google.android.gms.internal.measurement.z5.v(r14, r5, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r13 = r13.u(r14)
            com.google.android.gms.internal.measurement.f r14 = new com.google.android.gms.internal.measurement.f
            java.lang.Boolean r13 = r13.a()
            boolean r13 = r13.booleanValue()
            r13 = r13 ^ r5
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            r14.<init>(r13)
            goto Ld3
        L89c:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2856u
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Boolean r1 = r14.a()
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L869
            goto Ld3
        L8b7:
            int[] r2 = com.google.android.gms.internal.measurement.y.f3219a
            com.google.android.gms.internal.measurement.f0 r10 = com.google.android.gms.internal.measurement.z5.q(r14)
            int r10 = r10.ordinal()
            r2 = r2[r10]
            switch(r2) {
                case 1: goto La60;
                case 2: goto La56;
                case 3: goto La4d;
                case 4: goto La31;
                case 5: goto La31;
                case 6: goto La28;
                case 7: goto La14;
                case 8: goto La0e;
                case 9: goto L9c2;
                case 10: goto L9bb;
                case 11: goto L99b;
                case 12: goto L8f4;
                case 13: goto L8ca;
                default: goto L8c6;
            }
        L8c6:
            r1.a(r14)
            throw r4
        L8ca:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2865y0
            com.google.android.gms.internal.measurement.z5.v(r14, r8, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Boolean r14 = r14.a()
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L8ef
            java.lang.Object r14 = r0.get(r5)
        L8e7:
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r13 = r13.u(r14)
            goto Lce5
        L8ef:
            java.lang.Object r14 = r0.get(r3)
            goto L8e7
        L8f4:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2863x0
            com.google.android.gms.internal.measurement.z5.v(r14, r8, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            com.google.android.gms.internal.measurement.n r1 = r13.u(r1)
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r13.u(r0)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.e
            if (r2 == 0) goto L993
            boolean r2 = r0 instanceof com.google.android.gms.internal.measurement.e
            if (r2 == 0) goto L98b
            com.google.android.gms.internal.measurement.e r1 = (com.google.android.gms.internal.measurement.e) r1
            com.google.android.gms.internal.measurement.e r0 = (com.google.android.gms.internal.measurement.e) r0
            r2 = 0
        L924:
            int r3 = r1.r()
            if (r9 >= r3) goto L957
            if (r2 != 0) goto L93a
            com.google.android.gms.internal.measurement.n r3 = r1.p(r9)
            com.google.android.gms.internal.measurement.n r3 = r13.u(r3)
            boolean r3 = r14.equals(r3)
            if (r3 == 0) goto L954
        L93a:
            com.google.android.gms.internal.measurement.n r2 = r0.p(r9)
            com.google.android.gms.internal.measurement.n r2 = r13.u(r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.h
            if (r3 == 0) goto L953
            r13 = r2
            com.google.android.gms.internal.measurement.h r13 = (com.google.android.gms.internal.measurement.h) r13
            java.lang.String r13 = r13.f2908t
            boolean r13 = r13.equals(r6)
            if (r13 != 0) goto L987
            goto L601
        L953:
            r2 = 1
        L954:
            int r9 = r9 + 1
            goto L924
        L957:
            int r14 = r1.r()
            int r14 = r14 + r5
            int r2 = r0.r()
            if (r14 != r2) goto L987
            int r14 = r1.r()
            com.google.android.gms.internal.measurement.n r14 = r0.p(r14)
            com.google.android.gms.internal.measurement.n r13 = r13.u(r14)
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.h
            if (r14 == 0) goto L987
            r14 = r13
            com.google.android.gms.internal.measurement.h r14 = (com.google.android.gms.internal.measurement.h) r14
            java.lang.String r14 = r14.f2908t
            boolean r0 = r14.equals(r7)
            if (r0 != 0) goto Lce5
            java.lang.String r0 = "continue"
            boolean r14 = r14.equals(r0)
            if (r14 == 0) goto L987
            goto Lce5
        L987:
            com.google.android.gms.internal.measurement.t r13 = com.google.android.gms.internal.measurement.n.f3039c
            goto Lce5
        L98b:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Malformed SWITCH statement, case statements are not a list"
            r13.<init>(r14)
            throw r13
        L993:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Malformed SWITCH statement, cases are not a list"
            r13.<init>(r14)
            throw r13
        L99b:
            boolean r14 = r0.isEmpty()
            if (r14 == 0) goto L9a5
            com.google.android.gms.internal.measurement.h r13 = com.google.android.gms.internal.measurement.n.f3043g
            goto Lce5
        L9a5:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2857u0
            com.google.android.gms.internal.measurement.z5.v(r14, r5, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r13 = r13.u(r14)
            com.google.android.gms.internal.measurement.h r14 = new com.google.android.gms.internal.measurement.h
            r14.<init>(r7, r13)
            goto Ld3
        L9bb:
            com.google.android.gms.internal.measurement.e r13 = new com.google.android.gms.internal.measurement.e
            r13.<init>(r0)
            goto Lce5
        L9c2:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2840f0
            com.google.android.gms.internal.measurement.z5.D(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            com.google.android.gms.internal.measurement.n r1 = r13.u(r1)
            int r2 = r0.size()
            if (r2 <= r3) goto L9eb
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r4 = r13.u(r0)
        L9eb:
            com.google.android.gms.internal.measurement.t r0 = com.google.android.gms.internal.measurement.n.f3039c
            java.lang.Boolean r14 = r14.a()
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L9fe
            com.google.android.gms.internal.measurement.e r1 = (com.google.android.gms.internal.measurement.e) r1
            com.google.android.gms.internal.measurement.n r13 = r13.t(r1)
            goto La08
        L9fe:
            if (r4 == 0) goto La07
            com.google.android.gms.internal.measurement.e r4 = (com.google.android.gms.internal.measurement.e) r4
            com.google.android.gms.internal.measurement.n r13 = r13.t(r4)
            goto La08
        La07:
            r13 = r0
        La08:
            boolean r14 = r13 instanceof com.google.android.gms.internal.measurement.h
            if (r14 == 0) goto L1f5
            goto Lce5
        La0e:
            com.google.android.gms.internal.measurement.o r13 = com.google.android.gms.internal.measurement.s.c(r13, r0)
            goto Lce5
        La14:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.M
            com.google.android.gms.internal.measurement.z5.D(r14, r3, r0)
            com.google.android.gms.internal.measurement.o r14 = com.google.android.gms.internal.measurement.s.c(r13, r0)
            java.lang.String r0 = r14.f2963s
            if (r0 != 0) goto La23
            java.lang.String r0 = ""
        La23:
            r13.B(r0, r14)
            goto Ld3
        La28:
            com.google.android.gms.internal.measurement.f0 r13 = com.google.android.gms.internal.measurement.f0.F
            com.google.android.gms.internal.measurement.z5.v(r13, r9, r0)
            com.google.android.gms.internal.measurement.h r13 = com.google.android.gms.internal.measurement.n.f3041e
            goto Lce5
        La31:
            boolean r14 = r0.isEmpty()
            if (r14 != 0) goto L987
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            boolean r0 = r14 instanceof com.google.android.gms.internal.measurement.e
            if (r0 == 0) goto L987
            com.google.android.gms.internal.measurement.e r14 = (com.google.android.gms.internal.measurement.e) r14
        La47:
            com.google.android.gms.internal.measurement.n r13 = r13.t(r14)
            goto Lce5
        La4d:
            com.google.android.gms.internal.measurement.f0 r13 = com.google.android.gms.internal.measurement.f0.F
            com.google.android.gms.internal.measurement.z5.v(r13, r9, r0)
            com.google.android.gms.internal.measurement.h r13 = com.google.android.gms.internal.measurement.n.f3042f
            goto Lce5
        La56:
            h.h r13 = r13.x()
            com.google.android.gms.internal.measurement.e r14 = new com.google.android.gms.internal.measurement.e
            r14.<init>(r0)
            goto La47
        La60:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2858v
            com.google.android.gms.internal.measurement.z5.v(r14, r8, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Object r1 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.n) r1
            com.google.android.gms.internal.measurement.n r1 = r13.u(r1)
            java.lang.String r1 = r1.f()
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r0 = r13.u(r0)
            boolean r2 = r0 instanceof com.google.android.gms.internal.measurement.e
            if (r2 == 0) goto Laa5
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto La9d
            com.google.android.gms.internal.measurement.e r0 = (com.google.android.gms.internal.measurement.e) r0
            java.util.ArrayList r0 = r0.x()
            com.google.android.gms.internal.measurement.n r13 = r14.o(r1, r13, r0)
            goto Lce5
        La9d:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Function name for apply is undefined"
            r13.<init>(r14)
            throw r13
        Laa5:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.Object[] r14 = new java.lang.Object[r5]
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getCanonicalName()
            r14[r9] = r0
            java.lang.String r0 = "Function arguments for Apply are not a list found %s"
            java.lang.String r14 = java.lang.String.format(r0, r14)
            r13.<init>(r14)
            throw r13
        Labd:
            com.google.android.gms.internal.measurement.f0 r2 = com.google.android.gms.internal.measurement.z5.q(r14)
            java.lang.String r2 = r2.name()
            com.google.android.gms.internal.measurement.z5.x(r2, r3, r0)
            java.lang.Object r2 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.n) r2
            com.google.android.gms.internal.measurement.n r2 = r13.u(r2)
            java.lang.Object r0 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r13 = r13.u(r0)
            int[] r0 = com.google.android.gms.internal.measurement.x.f3204a
            com.google.android.gms.internal.measurement.f0 r3 = com.google.android.gms.internal.measurement.z5.q(r14)
            int r3 = r3.ordinal()
            r0 = r0[r3]
            switch(r0) {
                case 1: goto Lb13;
                case 2: goto Lb0e;
                case 3: goto Lb09;
                case 4: goto Lb04;
                case 5: goto Laff;
                case 6: goto Lafa;
                case 7: goto Laf5;
                case 8: goto Laef;
                default: goto Laeb;
            }
        Laeb:
            r1.a(r14)
            throw r4
        Laef:
            boolean r13 = com.google.android.gms.internal.measurement.s.d(r2, r13)
        Laf3:
            r13 = r13 ^ r5
            goto Lb17
        Laf5:
            boolean r13 = com.google.android.gms.internal.measurement.s.g(r2, r13)
            goto Lb17
        Lafa:
            boolean r13 = com.google.android.gms.internal.measurement.s.f(r2, r13)
            goto Lb17
        Laff:
            boolean r13 = com.google.android.gms.internal.measurement.z5.z(r2, r13)
            goto Laf3
        Lb04:
            boolean r13 = com.google.android.gms.internal.measurement.z5.z(r2, r13)
            goto Lb17
        Lb09:
            boolean r13 = com.google.android.gms.internal.measurement.s.g(r13, r2)
            goto Lb17
        Lb0e:
            boolean r13 = com.google.android.gms.internal.measurement.s.f(r13, r2)
            goto Lb17
        Lb13:
            boolean r13 = com.google.android.gms.internal.measurement.s.d(r2, r13)
        Lb17:
            if (r13 == 0) goto Lb1d
            com.google.android.gms.internal.measurement.f r13 = com.google.android.gms.internal.measurement.n.f3044h
            goto Lce5
        Lb1d:
            com.google.android.gms.internal.measurement.f r13 = com.google.android.gms.internal.measurement.n.f3045i
            goto Lce5
        Lb21:
            int[] r2 = com.google.android.gms.internal.measurement.v.f3171a
            com.google.android.gms.internal.measurement.f0 r6 = com.google.android.gms.internal.measurement.z5.q(r14)
            int r6 = r6.ordinal()
            r2 = r2[r6]
            r6 = 31
            switch(r2) {
                case 1: goto Lca7;
                case 2: goto Lc65;
                case 3: goto Lc3d;
                case 4: goto Lbff;
                case 5: goto Lbbd;
                case 6: goto Lb74;
                case 7: goto Lb36;
                default: goto Lb32;
            }
        Lb32:
            r1.a(r14)
            throw r4
        Lb36:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.D
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Double r14 = r14.i()
            double r1 = r14.doubleValue()
            int r14 = com.google.android.gms.internal.measurement.z5.B(r1)
            java.lang.Object r0 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r13 = r13.u(r0)
            java.lang.Double r13 = r13.i()
            double r0 = r13.doubleValue()
            int r13 = com.google.android.gms.internal.measurement.z5.B(r0)
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            r13 = r13 ^ r14
            double r13 = (double) r13
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r0.<init>(r13)
            goto L1f5
        Lb74:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.C
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Double r14 = r14.i()
            double r1 = r14.doubleValue()
            int r14 = com.google.android.gms.internal.measurement.z5.B(r1)
            long r1 = (long) r14
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            java.lang.Object r14 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r13 = r13.u(r14)
            java.lang.Double r13 = r13.i()
            double r13 = r13.doubleValue()
            int r13 = com.google.android.gms.internal.measurement.z5.B(r13)
            long r13 = (long) r13
            long r13 = r13 & r6
            int r14 = (int) r13
            com.google.android.gms.internal.measurement.g r13 = new com.google.android.gms.internal.measurement.g
            long r0 = r1 >>> r14
            double r0 = (double) r0
            java.lang.Double r14 = java.lang.Double.valueOf(r0)
            r13.<init>(r14)
            goto Lce5
        Lbbd:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.B
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Double r14 = r14.i()
            double r1 = r14.doubleValue()
            int r14 = com.google.android.gms.internal.measurement.z5.B(r1)
            java.lang.Object r0 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r13 = r13.u(r0)
            java.lang.Double r13 = r13.i()
            double r0 = r13.doubleValue()
            int r13 = com.google.android.gms.internal.measurement.z5.B(r0)
            long r0 = (long) r13
            long r0 = r0 & r6
            int r13 = (int) r0
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            int r13 = r14 >> r13
            double r13 = (double) r13
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r0.<init>(r13)
            goto L1f5
        Lbff:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.A
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Double r14 = r14.i()
            double r1 = r14.doubleValue()
            int r14 = com.google.android.gms.internal.measurement.z5.B(r1)
            java.lang.Object r0 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r13 = r13.u(r0)
            java.lang.Double r13 = r13.i()
            double r0 = r13.doubleValue()
            int r13 = com.google.android.gms.internal.measurement.z5.B(r0)
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            r13 = r13 | r14
            double r13 = (double) r13
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r0.<init>(r13)
            goto L1f5
        Lc3d:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.z
            com.google.android.gms.internal.measurement.z5.v(r14, r5, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r13 = r13.u(r14)
            java.lang.Double r13 = r13.i()
            double r13 = r13.doubleValue()
            int r13 = com.google.android.gms.internal.measurement.z5.B(r13)
            com.google.android.gms.internal.measurement.g r14 = new com.google.android.gms.internal.measurement.g
            int r13 = ~r13
            double r0 = (double) r13
            java.lang.Double r13 = java.lang.Double.valueOf(r0)
            r14.<init>(r13)
            goto Ld3
        Lc65:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2864y
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Double r14 = r14.i()
            double r1 = r14.doubleValue()
            int r14 = com.google.android.gms.internal.measurement.z5.B(r1)
            java.lang.Object r0 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r13 = r13.u(r0)
            java.lang.Double r13 = r13.i()
            double r0 = r13.doubleValue()
            int r13 = com.google.android.gms.internal.measurement.z5.B(r0)
            long r0 = (long) r13
            long r0 = r0 & r6
            int r13 = (int) r0
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            int r13 = r14 << r13
            double r13 = (double) r13
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r0.<init>(r13)
            goto L1f5
        Lca7:
            com.google.android.gms.internal.measurement.f0 r14 = com.google.android.gms.internal.measurement.f0.f2862x
            com.google.android.gms.internal.measurement.z5.v(r14, r3, r0)
            java.lang.Object r14 = r0.get(r9)
            com.google.android.gms.internal.measurement.n r14 = (com.google.android.gms.internal.measurement.n) r14
            com.google.android.gms.internal.measurement.n r14 = r13.u(r14)
            java.lang.Double r14 = r14.i()
            double r1 = r14.doubleValue()
            int r14 = com.google.android.gms.internal.measurement.z5.B(r1)
            java.lang.Object r0 = r0.get(r5)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.n) r0
            com.google.android.gms.internal.measurement.n r13 = r13.u(r0)
            java.lang.Double r13 = r13.i()
            double r0 = r13.doubleValue()
            int r13 = com.google.android.gms.internal.measurement.z5.B(r0)
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            r13 = r13 & r14
            double r13 = (double) r13
            java.lang.Double r13 = java.lang.Double.valueOf(r13)
            r0.<init>(r13)
            goto L1f5
        Lce5:
            return r13
        Lce6:
            return r14
    }

    public final java.lang.Object k() {
            r10 = this;
            java.lang.Object r0 = r10.f3123t
            com.google.android.gms.internal.measurement.r4 r0 = (com.google.android.gms.internal.measurement.r4) r0
            java.lang.Object r1 = r10.f3124u
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f3123t
            android.content.Context r0 = (android.content.Context) r0
            android.content.ContentResolver r0 = r0.getContentResolver()
            com.google.android.gms.internal.measurement.i4 r2 = com.google.android.gms.internal.measurement.h4.f2918a
            com.google.android.gms.internal.measurement.k4 r2 = (com.google.android.gms.internal.measurement.k4) r2
            if (r0 == 0) goto L129
            monitor-enter(r2)
            java.util.HashMap r3 = r2.f2976b     // Catch: java.lang.Throwable -> L40
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L43
            java.util.concurrent.atomic.AtomicBoolean r3 = r2.f2975a     // Catch: java.lang.Throwable -> L40
            r3.set(r5)     // Catch: java.lang.Throwable -> L40
            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.lang.Throwable -> L40
            r6 = 16
            r7 = 1065353216(0x3f800000, float:1.0)
            r3.<init>(r6, r7)     // Catch: java.lang.Throwable -> L40
            r2.f2976b = r3     // Catch: java.lang.Throwable -> L40
            java.lang.Object r3 = new java.lang.Object     // Catch: java.lang.Throwable -> L40
            r3.<init>()     // Catch: java.lang.Throwable -> L40
            r2.f2981g = r3     // Catch: java.lang.Throwable -> L40
            android.net.Uri r3 = com.google.android.gms.internal.measurement.g4.f2896a     // Catch: java.lang.Throwable -> L40
            androidx.compose.ui.platform.a3 r6 = new androidx.compose.ui.platform.a3     // Catch: java.lang.Throwable -> L40
            r7 = 3
            r6.<init>(r2, r7)     // Catch: java.lang.Throwable -> L40
            r0.registerContentObserver(r3, r4, r6)     // Catch: java.lang.Throwable -> L40
            goto L6d
        L40:
            r0 = move-exception
            goto L127
        L43:
            java.util.concurrent.atomic.AtomicBoolean r3 = r2.f2975a     // Catch: java.lang.Throwable -> L40
            boolean r3 = r3.getAndSet(r5)     // Catch: java.lang.Throwable -> L40
            if (r3 == 0) goto L6d
            java.util.HashMap r3 = r2.f2976b     // Catch: java.lang.Throwable -> L40
            r3.clear()     // Catch: java.lang.Throwable -> L40
            java.util.HashMap r3 = r2.f2977c     // Catch: java.lang.Throwable -> L40
            r3.clear()     // Catch: java.lang.Throwable -> L40
            java.util.HashMap r3 = r2.f2978d     // Catch: java.lang.Throwable -> L40
            r3.clear()     // Catch: java.lang.Throwable -> L40
            java.util.HashMap r3 = r2.f2979e     // Catch: java.lang.Throwable -> L40
            r3.clear()     // Catch: java.lang.Throwable -> L40
            java.util.HashMap r3 = r2.f2980f     // Catch: java.lang.Throwable -> L40
            r3.clear()     // Catch: java.lang.Throwable -> L40
            java.lang.Object r3 = new java.lang.Object     // Catch: java.lang.Throwable -> L40
            r3.<init>()     // Catch: java.lang.Throwable -> L40
            r2.f2981g = r3     // Catch: java.lang.Throwable -> L40
            r2.f2982h = r5     // Catch: java.lang.Throwable -> L40
        L6d:
            java.lang.Object r3 = r2.f2981g     // Catch: java.lang.Throwable -> L40
            java.util.HashMap r6 = r2.f2976b     // Catch: java.lang.Throwable -> L40
            boolean r6 = r6.containsKey(r1)     // Catch: java.lang.Throwable -> L40
            r7 = 0
            if (r6 == 0) goto L86
            java.util.HashMap r0 = r2.f2976b     // Catch: java.lang.Throwable -> L40
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L40
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L83
            r7 = r0
        L83:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L40
            goto L126
        L86:
            java.lang.String[] r6 = r2.f2983i     // Catch: java.lang.Throwable -> L40
            int r8 = r6.length     // Catch: java.lang.Throwable -> L40
        L89:
            if (r5 >= r8) goto Lff
            r9 = r6[r5]     // Catch: java.lang.Throwable -> L40
            boolean r9 = r1.startsWith(r9)     // Catch: java.lang.Throwable -> L40
            if (r9 == 0) goto Lfc
            boolean r3 = r2.f2982h     // Catch: java.lang.Throwable -> L40
            if (r3 != 0) goto L83
            java.lang.String[] r3 = r2.f2983i     // Catch: java.lang.Throwable -> L40
            com.google.android.gms.internal.measurement.q0 r5 = r2.f2984j     // Catch: java.lang.Throwable -> L40 com.google.android.gms.internal.measurement.m4 -> Le8
            r5.getClass()     // Catch: java.lang.Throwable -> L40 com.google.android.gms.internal.measurement.m4 -> Le8
            java.util.HashMap r0 = com.google.android.gms.internal.measurement.q0.c(r0, r3)     // Catch: java.lang.Throwable -> L40 com.google.android.gms.internal.measurement.m4 -> Le8
            boolean r3 = r0.isEmpty()     // Catch: java.lang.Throwable -> L40
            if (r3 != 0) goto Ld0
            java.util.Set r3 = r0.keySet()     // Catch: java.lang.Throwable -> L40
            java.util.HashMap r5 = r2.f2977c     // Catch: java.lang.Throwable -> L40
            java.util.Set r5 = r5.keySet()     // Catch: java.lang.Throwable -> L40
            r3.removeAll(r5)     // Catch: java.lang.Throwable -> L40
            java.util.HashMap r5 = r2.f2978d     // Catch: java.lang.Throwable -> L40
            java.util.Set r5 = r5.keySet()     // Catch: java.lang.Throwable -> L40
            r3.removeAll(r5)     // Catch: java.lang.Throwable -> L40
            java.util.HashMap r5 = r2.f2979e     // Catch: java.lang.Throwable -> L40
            java.util.Set r5 = r5.keySet()     // Catch: java.lang.Throwable -> L40
            r3.removeAll(r5)     // Catch: java.lang.Throwable -> L40
            java.util.HashMap r5 = r2.f2980f     // Catch: java.lang.Throwable -> L40
            java.util.Set r5 = r5.keySet()     // Catch: java.lang.Throwable -> L40
            r3.removeAll(r5)     // Catch: java.lang.Throwable -> L40
        Ld0:
            boolean r3 = r0.isEmpty()     // Catch: java.lang.Throwable -> L40
            if (r3 != 0) goto Le6
            java.util.HashMap r3 = r2.f2976b     // Catch: java.lang.Throwable -> L40
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L40
            if (r3 == 0) goto Le1
            r2.f2976b = r0     // Catch: java.lang.Throwable -> L40
            goto Le6
        Le1:
            java.util.HashMap r3 = r2.f2976b     // Catch: java.lang.Throwable -> L40
            r3.putAll(r0)     // Catch: java.lang.Throwable -> L40
        Le6:
            r2.f2982h = r4     // Catch: java.lang.Throwable -> L40
        Le8:
            java.util.HashMap r0 = r2.f2976b     // Catch: java.lang.Throwable -> L40
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L83
            java.util.HashMap r0 = r2.f2976b     // Catch: java.lang.Throwable -> L40
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L40
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L83
            r7 = r0
            goto L83
        Lfc:
            int r5 = r5 + 1
            goto L89
        Lff:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L40
            com.google.android.gms.internal.measurement.q0 r4 = r2.f2984j     // Catch: com.google.android.gms.internal.measurement.m4 -> L126
            r4.getClass()     // Catch: com.google.android.gms.internal.measurement.m4 -> L126
            java.lang.String r0 = com.google.android.gms.internal.measurement.q0.b(r0, r1)     // Catch: com.google.android.gms.internal.measurement.m4 -> L126
            if (r0 == 0) goto L112
            boolean r4 = r0.equals(r7)
            if (r4 == 0) goto L112
            r0 = r7
        L112:
            monitor-enter(r2)
            java.lang.Object r4 = r2.f2981g     // Catch: java.lang.Throwable -> L11d
            if (r3 != r4) goto L11f
            java.util.HashMap r3 = r2.f2976b     // Catch: java.lang.Throwable -> L11d
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L11d
            goto L11f
        L11d:
            r0 = move-exception
            goto L124
        L11f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11d
            if (r0 == 0) goto L126
            r7 = r0
            goto L126
        L124:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11d
            throw r0
        L126:
            return r7
        L127:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L40
            throw r0
        L129:
            r2.getClass()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "ContentResolver needed with GservicesDelegateSupplier.init()"
            r0.<init>(r1)
            throw r0
    }

    public final void l(com.google.android.gms.internal.measurement.s r4) {
            r3 = this;
            java.util.ArrayList r0 = r4.f3162a
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.measurement.f0 r1 = (com.google.android.gms.internal.measurement.f0) r1
            java.lang.String r1 = r1.toString()
            java.lang.Object r2 = r3.f3123t
            java.util.Map r2 = (java.util.Map) r2
            r2.put(r1, r4)
            goto L6
        L1e:
            return
    }

    @Override // n2.c
    public final void n() {
            r1 = this;
            java.lang.Object r0 = r1.f3123t
            y3.r r0 = (y3.r) r0
            r0.d()
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            int r0 = r2.f3122s
            switch(r0) {
                case 6: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = super.toString()
            return r0
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Bounds{lower="
            r0.<init>(r1)
            java.lang.Object r1 = r2.f3123t
            k2.c r1 = (k2.c) r1
            r0.append(r1)
            java.lang.String r1 = " upper="
            r0.append(r1)
            java.lang.Object r1 = r2.f3124u
            k2.c r1 = (k2.c) r1
            r0.append(r1)
            java.lang.String r1 = "}"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
