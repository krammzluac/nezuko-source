package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Binder;
import android.util.Log;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class r4 implements q4, n2.c, c0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static r4 f3121v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3122s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f3123t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f3124u;

    public r4(int r8) {
        this.f3122s = r8;
        if (r8 != 2) goto L5;
        this.f3123t = new LinkedHashMap();
        this.f3124u = new LinkedHashMap();
        return;
    L5:
        if (r8 != 4) goto L7;
        d0.h r9 = new d0.h();
        r9.f3807s = new Reference[16];
        r9.f3809u = 0;
        this.f3123t = r9;
        this.f3124u = new ReferenceQueue();
        return;
    L7:
        if (r8 != 8) goto L9;
        this.f3123t = new HashMap();
        this.f3124u = new s(6);
        l(new s(0));
        l(new s(1));
        l(new s(2));
        l(new s(3));
        l(new s(4));
        l(new s(5));
        l(new s(7));
        return;
    L9:
        if (r8 == 14) goto L13;
        this.f3123t = null;
        this.f3124u = null;
        return;
    }

    public static synchronized void m() {
        monitor-enter(r4.class);
        r4 r8 = f3121v;     // Catch: Throwable -> L11
        if (r8 == null) goto L13;
        Object r9 = r8.f3123t;     // Catch: Throwable -> L11
        if (((Context) r9) == null) goto L13;
        if (((ContentObserver) r8.f3124u) == null) goto L13;
        ((Context) r9).getContentResolver().unregisterContentObserver((ContentObserver) f3121v.f3124u);     // Catch: Throwable -> L11
    L13:
        f3121v = null;     // Catch: Throwable -> L11
        monitor-exit(r4.class);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.measurement.c0
    public final h.h a(n r8) {
        h.h r9 = ((h.h) this.f3123t).x();
        r9.z((String) this.f3124u, r8);
        return r9;
    }

    @Override // com.google.android.gms.internal.measurement.q4
    public final Object b(String r8) {
        Context r9 = (Context) this.f3123t;
        if (r9 != null) goto L5;
        return null;
    L5:
        if (l4.a() == true) goto L7;
    L27:
        r4 r10 = new r4(this, 10, r8);     // Catch: NullPointerException -> L16 SecurityException -> L18 IllegalStateException -> L20
        Object r11 = r10.k();     // Catch: SecurityException -> L12 NullPointerException -> L16 IllegalStateException -> L20
    L33:
        return (String) r11;
    L12:
        long r12 = Binder.clearCallingIdentity();     // Catch: NullPointerException -> L16 SecurityException -> L18 IllegalStateException -> L20
        r11 = r10.k();     // Catch: Throwable -> L22
        Binder.restoreCallingIdentity(r12);     // Catch: NullPointerException -> L16 SecurityException -> L18 IllegalStateException -> L20
    L22:
        th = move-exception;
        Binder.restoreCallingIdentity(r12);     // Catch: NullPointerException -> L16 SecurityException -> L18 IllegalStateException -> L20
        throw th;     // Catch: NullPointerException -> L16 SecurityException -> L18 IllegalStateException -> L20
    L18:
        e = e;
    L25:
        Log.e("GservicesLoader", "Unable to read GServices for: " + r8, e);
        return null;
    L20:
        e = e;
    L16:
        e = e;
        goto L25
    L7:
        if (l4.b(r9) == true) goto L27;
        return null;
    }

    public final void c(long r13, g1.s r15) {
        v4.d.m(r15, "pointerInputNodes");
        b1.h r8 = (b1.h) this.f3124u;
        int r9 = r15.f4588v;
        int r10 = 0;
        boolean r11 = true;
    L3:
        if (r10 >= r9) goto L24;
        g1.n1 r12 = (g1.n1) r15.f4585s[r10];
        if (r11 == false) goto L22;
        d0.h r14 = r8.f2197a;
        int r16 = r14.f3809u;
        if (r16 <= 0) goto L14;
        Object[] r17 = r14.f3807s;
        int r18 = 0;
    L9:
        Object r19 = r17[r18];
        if (v4.d.c(((b1.g) r19).f2185b, r12) == true) goto L15;
        r18 = r18 + 1;
        if (r18 < r16) goto L9;
    L15:
        b1.g r110 = (b1.g) r19;
        if (r110 == null) goto L21;
        r110.f2191h = true;
        b1.p r20 = new b1.p(r13);
        d0.h r21 = r110.f2186c;
        if (r21.h(r20) == true) goto L20;
        r21.b(new b1.p(r13));
    L20:
        r8 = r110;
    L23:
        r10 = r10 + 1;
        goto L3
    L21:
        r11 = false;
    L14:
        r19 = null;
    L22:
        b1.g r22 = new b1.g(r12);
        b1.p r23 = new b1.p(r13);
        r22.f2186c.b(r23);
        r8.f2197a.b(r22);
        r8 = r22;
        goto L23
    }

    public final void d() {
    L2:
        Reference r8 = ((ReferenceQueue) this.f3124u).poll();
        if (r8 == null) goto L5;
        ((d0.h) this.f3123t).l(r8);
    L5:
        if (r8 != null) goto L2;
    }

    public final boolean e(b1.d r8, boolean r9) {
        b1.h r10 = (b1.h) this.f3124u;
        Map r11 = (Map) r8.f2161t;
        if (r10.a(r11, (e1.l) this.f3123t, r8, r9) == true) goto L5;
        return false;
    L5:
        boolean r12 = ((b1.h) this.f3124u).e(r11, (e1.l) this.f3123t, r8, r9);
        if (((b1.h) this.f3124u).d(r8) == true) goto L8;
        if (r12 == true) goto L8;
        return false;
    L8:
        return true;
    }

    public final File f() {
        if (((File) this.f3123t) != null) goto L15;
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L6:
        if (((File) this.f3123t) != null) goto L10;
        a6.g r8 = (a6.g) this.f3124u;     // Catch: Throwable -> L8
        r8.a();     // Catch: Throwable -> L8
        this.f3123t = new File(r8.f342a.getFilesDir(), "PersistedInstallation." + ((a6.g) this.f3124u).c() + ".json");     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
    L15:
        return (File) this.f3123t;
    }

    public final void g(m6.a r8) {
        JSONObject r9 = new JSONObject();     // Catch: Throwable -> L8
        r9.put("Fid", r8.f6529a);     // Catch: Throwable -> L8
        r9.put("Status", r8.f6530b.ordinal());     // Catch: Throwable -> L8
        r9.put("AuthToken", r8.f6531c);     // Catch: Throwable -> L8
        r9.put("RefreshToken", r8.f6532d);     // Catch: Throwable -> L8
        r9.put("TokenCreationEpochInSecs", r8.f6534f);     // Catch: Throwable -> L8
        r9.put("ExpiresInSecs", r8.f6533e);     // Catch: Throwable -> L8
        r9.put("FisError", r8.f6535g);     // Catch: Throwable -> L8
        a6.g r10 = (a6.g) this.f3124u;     // Catch: Throwable -> L8
        r10.a();     // Catch: Throwable -> L8
        File r11 = File.createTempFile("PersistedInstallation", "tmp", r10.f342a.getFilesDir());     // Catch: Throwable -> L8
        FileOutputStream r12 = new FileOutputStream(r11);     // Catch: Throwable -> L8
        r12.write(r9.toString().getBytes("UTF-8"));     // Catch: Throwable -> L8
        r12.close();     // Catch: Throwable -> L8
        if (r11.renameTo(f()) == false) goto L6;
        return;
    L6:
        throw new IOException("unable to rename the tmpfile to PersistedInstallation");     // Catch: Throwable -> L8
    }

    public final m6.a h() {
        ByteArrayOutputStream r8 = new ByteArrayOutputStream();
        byte[] r9 = new byte[16384];
        FileInputStream r10 = new FileInputStream(f());     // Catch: Throwable -> L18
    L23:
        int r11 = r10.read(r9, 0, 16384);     // Catch: Throwable -> L9
        if (r11 < 0) goto L6;
        r8.write(r9, 0, r11);     // Catch: Throwable -> L9
        goto L23
    L6:
        JSONObject r12 = new JSONObject(r8.toString());     // Catch: Throwable -> L9
        r10.close();     // Catch: Throwable -> L18 Throwable -> L18
    L19:
        String r13 = r12.optString("Fid", null);
        int r14 = r12.optInt("Status", 0);
        String r15 = r12.optString("AuthToken", null);
        String r16 = r12.optString("RefreshToken", null);
        long r17 = r12.optLong("TokenCreationEpochInSecs", 0);
        long r18 = r12.optLong("ExpiresInSecs", 0);
        String r19 = r12.optString("FisError", null);
        int r20 = m6.a.f6528h;
        j.d4 r21 = new j.d4();
        r21.f5329f = 0L;
        r21.h(m6.c.f6539s);
        r21.f5328e = 0L;
        r21.f5324a = r13;
        r21.h(m6.c.values()[r14]);
        r21.f5326c = r15;
        r21.f5327d = r16;
        r21.f5329f = Long.valueOf(r17);
        r21.f5328e = Long.valueOf(r18);
        r21.f5330g = r19;
        return r21.f();
    L9:
        th = move-exception;
        r10.close();     // Catch: Throwable -> L15
    L17:
        throw th;     // Catch: Throwable -> L18 Throwable -> L18
    L15:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L18 Throwable -> L18
    L18:
        r12 = new JSONObject();
        goto L19
    }

    public final void i(a0.a r8) {
        v4.d.m(r8, "indicationInstance");
        a0.s r9 = (a0.s) ((Map) this.f3123t).get(r8);
        if (r9 == null) goto L5;
        a0.a r10 = (a0.a) ((Map) this.f3124u).remove(r9);
    L5:
        ((Map) this.f3123t).remove(r8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [h.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v141, types: [com.google.android.gms.internal.measurement.n] */
    /* JADX WARN: Type inference failed for: r13v182 */
    /* JADX WARN: Type inference failed for: r13v183 */
    /* JADX WARN: Type inference failed for: r13v66, types: [h.h] */
    /* JADX WARN: Type inference failed for: r13v93, types: [com.google.android.gms.internal.measurement.n] */
    /* JADX WARN: Type inference failed for: r14v103, types: [com.google.android.gms.internal.measurement.n] */
    /* JADX WARN: Type inference failed for: r14v109, types: [com.google.android.gms.internal.measurement.f] */
    /* JADX WARN: Type inference failed for: r14v113, types: [com.google.android.gms.internal.measurement.n] */
    /* JADX WARN: Type inference failed for: r14v18, types: [com.google.android.gms.internal.measurement.g] */
    /* JADX WARN: Type inference failed for: r14v195, types: [com.google.android.gms.internal.measurement.g] */
    /* JADX WARN: Type inference failed for: r14v198, types: [com.google.android.gms.internal.measurement.n] */
    /* JADX WARN: Type inference failed for: r14v210 */
    /* JADX WARN: Type inference failed for: r14v234, types: [com.google.android.gms.internal.measurement.e] */
    /* JADX WARN: Type inference failed for: r14v241, types: [com.google.android.gms.internal.measurement.m] */
    /* JADX WARN: Type inference failed for: r14v245 */
    /* JADX WARN: Type inference failed for: r14v289, types: [com.google.android.gms.internal.measurement.p] */
    /* JADX WARN: Type inference failed for: r14v294 */
    /* JADX WARN: Type inference failed for: r14v295 */
    /* JADX WARN: Type inference failed for: r14v62, types: [com.google.android.gms.internal.measurement.j, com.google.android.gms.internal.measurement.n, com.google.android.gms.internal.measurement.o] */
    /* JADX WARN: Type inference failed for: r14v74, types: [com.google.android.gms.internal.measurement.h] */
    /* JADX WARN: Type inference failed for: r2v19, types: [com.google.android.gms.internal.measurement.n] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v48, types: [com.google.android.gms.internal.measurement.h] */
    /* JADX WARN: Type inference failed for: r2v52, types: [com.google.android.gms.internal.measurement.h] */
    public final n j(h.h r13, n r14) {
        z5.w(r13);
        if ((r14 instanceof q) == false) goto L381;
        q r15 = (q) r14;
        ArrayList r8 = r15.f3102t;
        Map r9 = (Map) this.f3123t;
        String r16 = r15.f3101s;
        if (r9.containsKey(r16) == false) goto L7;
        Object r10 = (u) ((Map) this.f3123t).get(r16);
    L8:
        s r11 = (s) r10;
        n r12 = null;
        int r17 = 1;
        int r18 = 0;
        switch(r11.f3134b) {
            case 0: goto L370;
            case 1: goto L353;
            case 2: goto L274;
            case 3: goto L259;
            case 4: goto L181;
            case 5: goto L157;
            case 6: goto L144;
            default: goto L11;
        };
    L144:
        if (r16 == null) goto L155;
        if (r16.isEmpty() == true) goto L155;
        if (r13.A(r16) == false) goto L155;
        n r19 = r13.w(r16);
        if ((r19 instanceof j) == false) goto L153;
        return ((j) r19).c(r13, r8);
    L153:
        throw new IllegalArgumentException(String.format("Function %s is not defined", new Object[]{r16}));
    L155:
        throw new IllegalArgumentException(String.format("Command not found: %s", new Object[]{r16}));
    L181:
        int r110 = 9;
        switch(b0.f2765a[z5.q(r16).ordinal()]) {
            case 1: goto L254;
            case 2: goto L249;
            case 3: goto L243;
            case 4: goto L221;
            case 5: goto L216;
            case 6: goto L211;
            case 7: goto L205;
            case 8: goto L185;
            default: goto L183;
        };
    L183:
        r11.a(r16);
        throw null;
    L185:
        z5.v(f0.C0, 4, r8);
        n r111 = (n) r8.get(0);
        n r20 = (n) r8.get(1);
        n r21 = (n) r8.get(2);
        n r22 = r13.u((n) r8.get(3));
        if (r13.u(r21).a().booleanValue() == false) goto L195;
        n r23 = r13.t((e) r22);
        if ((r23 instanceof h) == false) goto L195;
        ?? r24 = (h) r23;
        if ("break".equals(r24.f2908t) == true) goto L423;
        if ("return".equals(r24.f2908t) == false) goto L195;
    L422:
        return r24;
    L423:
        return n.f3039c;
    L195:
        if (r13.u(r111).a().booleanValue() == false) goto L423;
        n r25 = r13.t((e) r22);
        if ((r25 instanceof h) == false) goto L203;
        r24 = (h) r25;
        if ("break".equals(r24.f2908t) == true) goto L423;
        if ("return".equals(r24.f2908t) == true) goto L422;
    L203:
        r13.u(r20);
        goto L195
    L205:
        z5.v(f0.X, 3, r8);
        if ((r8.get(0) instanceof p) == false) goto L210;
        String r112 = ((n) r8.get(0)).f();
        n r26 = r13.u((n) r8.get(1));
        n r27 = r13.u((n) r8.get(2));
        c0 r28 = new r4(r13, r110, r112);
    L424:
        return s.e(r28, r26, r27);
    L210:
        throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
    L211:
        z5.v(f0.W, 3, r8);
        if ((r8.get(0) instanceof p) == false) goto L215;
        String r113 = ((n) r8.get(0)).f();
        r26 = r13.u((n) r8.get(1));
        r27 = r13.u((n) r8.get(2));
        r28 = new a0(r13, r113, r18);
        goto L424
    L215:
        throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
    L216:
        z5.v(f0.V, 3, r8);
        if ((r8.get(0) instanceof p) == false) goto L220;
        String r114 = ((n) r8.get(0)).f();
        r26 = r13.u((n) r8.get(1));
        r27 = r13.u((n) r8.get(2));
        r28 = new a0(r13, r114, r17);
        goto L424
    L220:
        throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
    L221:
        z5.v(f0.U, 4, r8);
        n r115 = r13.u((n) r8.get(0));
        if ((r115 instanceof e) == false) goto L242;
        e r116 = (e) r115;
        n r29 = (n) r8.get(1);
        n r30 = (n) r8.get(2);
        n r31 = r13.u((n) r8.get(3));
        h.h r32 = r13.x();
        int r33 = 0;
    L225:
        if (r33 >= r116.r()) goto L228;
        String r34 = r116.p(r33).f();
        r32.B(r34, r13.w(r34));
        r33 = r33 + 1;
    L228:
        if (r13.u(r29).a().booleanValue() == false) goto L423;
        n r35 = r13.t((e) r31);
        if ((r35 instanceof h) == false) goto L236;
        h r36 = (h) r35;
        if ("break".equals(r36.f2908t) == true) goto L423;
        if ("return".equals(r36.f2908t) == false) goto L236;
        return r36;
    L236:
        h.h r37 = r13.x();
        int r38 = 0;
    L238:
        if (r38 >= r116.r()) goto L240;
        String r39 = r116.p(r38).f();
        r37.B(r39, r32.w(r39));
        r38 = r38 + 1;
        goto L238
    L240:
        r37.u(r30);
        r32 = r37;
        goto L228
    L242:
        throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
    L243:
        z5.v(f0.T, 3, r8);
        if ((r8.get(0) instanceof p) == false) goto L248;
        String r117 = ((n) r8.get(0)).f();
        n r40 = r13.u((n) r8.get(1));
        n r41 = r13.u((n) r8.get(2));
        c0 r42 = new r4(r13, r110, r117);
    L426:
        return s.b(r42, r40.g(), r41);
    L248:
        throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
    L249:
        z5.v(f0.S, 3, r8);
        if ((r8.get(0) instanceof p) == false) goto L253;
        String r118 = ((n) r8.get(0)).f();
        r40 = r13.u((n) r8.get(1));
        r41 = r13.u((n) r8.get(2));
        r42 = new a0(r13, r118, r18);
        goto L426
    L253:
        throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
    L254:
        z5.v(f0.R, 3, r8);
        if ((r8.get(0) instanceof p) == false) goto L258;
        String r119 = ((n) r8.get(0)).f();
        r40 = r13.u((n) r8.get(1));
        r41 = r13.u((n) r8.get(2));
        r42 = new a0(r13, r119, r17);
        goto L426
    L258:
        throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
    L259:
        int r43 = z.f3236a[z5.q(r16).ordinal()];
        if (r43 == 1) goto L270;
        if (r43 == 2) goto L269;
        if (r43 != 3) goto L267;
        z5.v(f0.f2849o0, 2, r8);
        ?? r120 = r13.u((n) r8.get(0));
        if (r120.a().booleanValue() == false) goto L427;
    L408:
        return r120;
    L427:
        return r13.u((n) r8.get(1));
    L267:
        r11.a(r16);
        throw null;
    L269:
        z5.v(f0.f2846l0, 1, r8);
        r120 = new f(Boolean.valueOf(!r13.u((n) r8.get(0)).a().booleanValue()));
        goto L408
    L270:
        z5.v(f0.f2856u, 2, r8);
        r120 = r13.u((n) r8.get(0));
        if (r120.a().booleanValue() == true) goto L427;
    L353:
        z5.x(z5.q(r16).name(), 2, r8);
        n r44 = r13.u((n) r8.get(0));
        n r121 = r13.u((n) r8.get(1));
        switch(x.f3204a[z5.q(r16).ordinal()]) {
            case 1: goto L365;
            case 2: goto L364;
            case 3: goto L363;
            case 4: goto L362;
            case 5: goto L361;
            case 6: goto L360;
            case 7: goto L359;
            case 8: goto L357;
            default: goto L355;
        };
    L355:
        r11.a(r16);
        throw null;
    L357:
        boolean r122 = s.d(r44, r121);
    L358:
        boolean r123 = !r122;
    L366:
        if (r123 == false) goto L439;
        return n.f3044h;
    L439:
        return n.f3045i;
    L359:
        r123 = s.g(r44, r121);
        goto L366
    L360:
        r123 = s.f(r44, r121);
        goto L366
    L361:
        r122 = z5.z(r44, r121);
        goto L358
    L362:
        r123 = z5.z(r44, r121);
        goto L366
    L363:
        r123 = s.g(r121, r44);
        goto L366
    L364:
        r123 = s.f(r121, r44);
        goto L366
    L365:
        r123 = s.d(r44, r121);
        goto L366
    L11:
        switch(e0.f2804a[z5.q(r16).ordinal()]) {
            case 1: goto L135;
            case 2: goto L123;
            case 3: goto L113;
            case 4: goto L96;
            case 5: goto L87;
            case 6: goto L82;
            case 7: goto L63;
            case 8: goto L63;
            case 9: goto L62;
            case 10: goto L48;
            case 11: goto L24;
            case 12: goto L23;
            case 13: goto L14;
            default: goto L12;
        };
    L12:
        r11.a(r16);
        throw null;
    L14:
        z5.D(f0.B0, 1, r8);
        Iterator r124 = r8.iterator();
    L16:
        if (r124.hasNext() == false) goto L380;
        n r45 = r13.u((n) r124.next());
        if ((r45 instanceof p) == false) goto L21;
        r13.z(r45.f(), n.f3039c);
        goto L16
    L21:
        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", new Object[]{r45.getClass().getCanonicalName()}));
    L380:
        return n.f3039c;
    L23:
        z5.v(f0.A0, 0, r8);
        goto L380
    L24:
        z5.v(f0.f2866z0, 1, r8);
        n r125 = r13.u((n) r8.get(0));
        if ((r125 instanceof t) == false) goto L28;
        String r126 = "undefined";
    L44:
        r120 = new p(r126);
        goto L408
    L28:
        if ((r125 instanceof f) == false) goto L31;
        r126 = "boolean";
        goto L44
    L31:
        if ((r125 instanceof g) == false) goto L34;
        r126 = "number";
        goto L44
    L34:
        if ((r125 instanceof p) == false) goto L37;
        r126 = "string";
        goto L44
    L37:
        if ((r125 instanceof o) == false) goto L40;
        r126 = "function";
        goto L44
    L40:
        if ((r125 instanceof q) == true) goto L47;
        if ((r125 instanceof h) == true) goto L47;
        r126 = "object";
    L47:
        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", new Object[]{r125}));
    L48:
        z5.v(f0.f2859v0, 3, r8);
        n r127 = r13.u((n) r8.get(0));
        n r46 = r13.u((n) r8.get(1));
        n r128 = r13.u((n) r8.get(2));
        if (r127 == n.f3039c) goto L61;
        if (r127 == n.f3040d) goto L61;
        if ((r127 instanceof e) == false) goto L58;
        if ((r46 instanceof g) == false) goto L58;
        ((e) r127).u(r46.i().intValue(), r128);
        return r128;
    L58:
        if ((r127 instanceof i) == false) goto L410;
        ((i) r127).n(r46.f(), r128);
        return r128;
    L410:
        return r128;
    L61:
        throw new IllegalStateException(String.format("Can't set property %s of %s", new Object[]{r46.f(), r127.f()}));
    L62:
        z5.v(f0.f2848n0, 0, r8);
        return n.f3040d;
    L63:
        z5.v(f0.f2835a0, 2, r8);
        n r129 = r13.u((n) r8.get(0));
        n r130 = r13.u((n) r8.get(1));
        if ((r129 instanceof e) == false) goto L69;
        if (z5.F(r130) == false) goto L69;
        return ((e) r129).p(r130.i().intValue());
    L69:
        if ((r129 instanceof i) == false) goto L72;
        return ((i) r129).b(r130.f());
    L72:
        if ((r129 instanceof p) == false) goto L380;
        if ("length".equals(r130.f()) == false) goto L77;
        return new g(Double.valueOf(r129.f().length()));
    L77:
        if (z5.F(r130) == false) goto L380;
        if (r130.i().doubleValue() >= r129.f().length()) goto L380;
        n r47 = new p(String.valueOf(r129.f().charAt(r130.i().intValue())));
    L416:
        return r47;
    L82:
        z5.v(f0.Y, 1, r8);
        n r131 = r13.u((n) r8.get(0));
        if ((r131 instanceof p) == false) goto L86;
        return r13.w(r131.f());
    L86:
        throw new IllegalArgumentException(String.format("Expected string for get var. got %s", new Object[]{r131.getClass().getCanonicalName()}));
    L87:
        z5.D(f0.P, 1, r8);
        r120 = n.f3039c;
    L89:
        if (r18 >= r8.size()) goto L408;
        n r132 = r13.u((n) r8.get(r18));
        if ((r132 instanceof h) == true) goto L94;
        r18 = r18 + 1;
        r120 = r132;
        goto L89
    L94:
        throw new IllegalStateException("ControlValue cannot be in an expression list");
    L123:
        z5.D(f0.H, 2, r8);
        if ((r8.size() % 2) != 0) goto L134;
        int r133 = 0;
    L127:
        if (r133 >= (r8.size() - 1)) goto L380;
        n r48 = r13.u((n) r8.get(r133));
        if ((r48 instanceof p) == false) goto L132;
        String r49 = r48.f();
        r13.z(r49, r13.u((n) r8.get(r133 + 1)));
        ((Map) r13.f4736d).put(r49, Boolean.TRUE);
        r133 = r133 + 2;
        goto L127
    L132:
        throw new IllegalArgumentException(String.format("Expected string for const name. got %s", new Object[]{r48.getClass().getCanonicalName()}));
    L134:
        throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", new Object[]{Integer.valueOf(r8.size())}));
    L135:
        z5.v(f0.f2860w, 2, r8);
        n r134 = r13.u((n) r8.get(0));
        if ((r134 instanceof p) == false) goto L143;
        if (r13.A(r134.f()) == false) goto L141;
        r47 = r13.u((n) r8.get(1));
        r13.B(r134.f(), r47);
        goto L416
    L141:
        throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", new Object[]{r134.f()}));
    L143:
        throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", new Object[]{r134.getClass().getCanonicalName()}));
    L96:
        if (r8.isEmpty() == false) goto L99;
        return new m();
    L99:
        if ((r8.size() % 2) != 0) goto L111;
        r120 = new m();
    L102:
        if (r18 >= (r8.size() - 1)) goto L408;
        n r50 = r13.u((n) r8.get(r18));
        n r51 = r13.u((n) r8.get(r18 + 1));
        if ((r50 instanceof h) == true) goto L109;
        if ((r51 instanceof h) == true) goto L109;
        r120.n(r50.f(), r51);
        r18 = r18 + 2;
    L109:
        throw new IllegalStateException("Failed to evaluate map entry");
    L111:
        throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", new Object[]{Integer.valueOf(r8.size())}));
    L113:
        if (r8.isEmpty() == true) goto L419;
        r120 = new e();
        Iterator r52 = r8.iterator();
    L117:
        if (r52.hasNext() == false) goto L408;
        n r53 = r13.u((n) r52.next());
        if ((r53 instanceof h) == true) goto L122;
        r120.u(r18, r53);
        r18 = r18 + 1;
        goto L117
    L122:
        throw new IllegalStateException("Failed to evaluate array element");
    L419:
        return new e();
    L157:
        switch(d0.f2787a[z5.q(r16).ordinal()]) {
            case 1: goto L170;
            case 2: goto L169;
            case 3: goto L168;
            case 4: goto L167;
            case 5: goto L166;
            case 6: goto L165;
            case 7: goto L165;
            case 8: goto L164;
            case 9: goto L164;
            case 10: goto L160;
            default: goto L158;
        };
    L158:
        r11.a(r16);
        throw null;
    L160:
        z5.v(f0.f2861w0, 2, r8);
        n r135 = r13.u((n) r8.get(0));
        Double r136 = Double.valueOf(r13.u((n) r8.get(1)).i().doubleValue() * (-1.0d));
        if (r136 != null) goto L163;
        r136 = Double.valueOf(Double.NaN);
    L163:
        r47 = new g(Double.valueOf(r136.doubleValue() + r135.i().doubleValue()));
        goto L416
    L164:
        z5.x(r16, 1, r8);
        return r13.u((n) r8.get(0));
    L165:
        z5.x(r16, 2, r8);
        r120 = r13.u((n) r8.get(0));
        r13.u((n) r8.get(1));
        goto L408
    L166:
        z5.v(f0.f2845k0, 1, r8);
        r120 = new g(Double.valueOf(r13.u((n) r8.get(0)).i().doubleValue() * (-1.0d)));
        goto L408
    L167:
        z5.v(f0.f2844j0, 2, r8);
        r47 = new g(Double.valueOf(r13.u((n) r8.get(0)).i().doubleValue() * r13.u((n) r8.get(1)).i().doubleValue()));
        goto L416
    L168:
        z5.v(f0.f2843i0, 2, r8);
        r47 = new g(Double.valueOf(r13.u((n) r8.get(0)).i().doubleValue() % r13.u((n) r8.get(1)).i().doubleValue()));
        goto L416
    L169:
        z5.v(f0.N, 2, r8);
        r47 = new g(Double.valueOf(r13.u((n) r8.get(0)).i().doubleValue() / r13.u((n) r8.get(1)).i().doubleValue()));
        goto L416
    L170:
        z5.v(f0.f2854t, 2, r8);
        n r137 = r13.u((n) r8.get(0));
        n r138 = r13.u((n) r8.get(1));
        if ((r137 instanceof i) == false) goto L173;
    L180:
        r47 = new p(a2.a.n(r137.f(), r138.f()));
        goto L416
    L173:
        if ((r137 instanceof p) == true) goto L180;
        if ((r138 instanceof i) == true) goto L180;
        if ((r138 instanceof p) == true) goto L180;
        r47 = new g(Double.valueOf(r138.i().doubleValue() + r137.i().doubleValue()));
        goto L416
    L274:
        switch(y.f3219a[z5.q(r16).ordinal()]) {
            case 1: goto L344;
            case 2: goto L343;
            case 3: goto L342;
            case 4: goto L337;
            case 5: goto L337;
            case 6: goto L335;
            case 7: goto L331;
            case 8: goto L433;
            case 9: goto L318;
            case 10: goto L432;
            case 11: goto L314;
            case 12: goto L282;
            case 13: goto L277;
            default: goto L275;
        };
    L275:
        r11.a(r16);
        throw null;
    L277:
        z5.v(f0.f2865y0, 3, r8);
        if (r13.u((n) r8.get(0)).a().booleanValue() == false) goto L281;
        Object r139 = r8.get(1);
    L428:
        return r13.u((n) r139);
    L281:
        r139 = r8.get(2);
        goto L428
    L282:
        z5.v(f0.f2863x0, 3, r8);
        n r140 = r13.u((n) r8.get(0));
        n r54 = r13.u((n) r8.get(1));
        n r55 = r13.u((n) r8.get(2));
        if ((r54 instanceof e) == false) goto L312;
        if ((r55 instanceof e) == false) goto L310;
        e r56 = (e) r54;
        e r57 = (e) r55;
        boolean r58 = false;
    L288:
        if (r18 >= r56.r()) goto L300;
        if (r58 == false) goto L291;
    L292:
        r24 = r13.u(r57.p(r18));
        if ((r24 instanceof h) == true) goto L295;
        r58 = true;
    L298:
        r18 = r18 + 1;
        goto L288
    L295:
        if (((h) r24).f2908t.equals("break") == false) goto L422;
    L430:
        return n.f3039c;
    L291:
        if (r140.equals(r13.u(r56.p(r18))) == false) goto L298;
    L300:
        if ((r56.r() + 1) != r57.r()) goto L430;
        n r141 = r13.u(r57.p(r56.r()));
        if ((r141 instanceof h) == false) goto L430;
        String r142 = ((h) r141).f2908t;
        if (r142.equals("return") == false) goto L306;
        return r141;
    L306:
        if (r142.equals("continue") == false) goto L430;
        return r141;
    L310:
        throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
    L312:
        throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
    L318:
        z5.D(f0.f2840f0, 2, r8);
        n r143 = r13.u((n) r8.get(0));
        n r59 = r13.u((n) r8.get(1));
        if (r8.size() <= 2) goto L321;
        r12 = r13.u((n) r8.get(2));
    L321:
        r47 = n.f3039c;
        if (r143.a().booleanValue() == false) goto L324;
        n r144 = r13.t((e) r59);
    L328:
        if ((r144 instanceof h) == false) goto L416;
        return r144;
    L324:
        if (r12 == null) goto L326;
        r144 = r13.t((e) r12);
        goto L328
    L326:
        r144 = r47;
        goto L328
    L331:
        z5.D(f0.M, 2, r8);
        r120 = s.c(r13, r8);
        String r60 = r120.f2963s;
        if (r60 != null) goto L334;
        r60 = "";
    L334:
        r13.B(r60, r120);
        goto L408
    L335:
        z5.v(f0.F, 0, r8);
        return n.f3041e;
    L342:
        z5.v(f0.F, 0, r8);
        return n.f3042f;
    L343:
        h.h r145 = r13.x();
        e r146 = new e(r8);
        ?? r147 = r145;
    L435:
        return r147.t(r146);
    L344:
        z5.v(f0.f2858v, 3, r8);
        n r148 = r13.u((n) r8.get(0));
        String r61 = r13.u((n) r8.get(1)).f();
        n r62 = r13.u((n) r8.get(2));
        if ((r62 instanceof e) == false) goto L352;
        if (r61.isEmpty() == true) goto L350;
        return r148.o(r61, r13, ((e) r62).x());
    L350:
        throw new IllegalArgumentException("Function name for apply is undefined");
    L352:
        throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", new Object[]{r62.getClass().getCanonicalName()}));
    L314:
        if (r8.isEmpty() == true) goto L431;
        z5.v(f0.f2857u0, 1, r8);
        r120 = new h("return", r13.u((n) r8.get(0)));
        goto L408
    L431:
        return n.f3043g;
    L432:
        return new e(r8);
    L433:
        return s.c(r13, r8);
    L337:
        if (r8.isEmpty() == true) goto L430;
        n r149 = r13.u((n) r8.get(0));
        if ((r149 instanceof e) == false) goto L430;
        r146 = (e) r149;
        r147 = r13;
        goto L435
    L370:
        switch(v.f3171a[z5.q(r16).ordinal()]) {
            case 1: goto L379;
            case 2: goto L378;
            case 3: goto L377;
            case 4: goto L376;
            case 5: goto L375;
            case 6: goto L374;
            case 7: goto L373;
            default: goto L371;
        };
    L371:
        r11.a(r16);
        throw null;
    L373:
        z5.v(f0.D, 2, r8);
        r47 = new g(Double.valueOf(z5.B(r13.u((n) r8.get(1)).i().doubleValue()) ^ z5.B(r13.u((n) r8.get(0)).i().doubleValue())));
        goto L416
    L374:
        z5.v(f0.C, 2, r8);
        return new g(Double.valueOf((((long) z5.B(r13.u((n) r8.get(0)).i().doubleValue())) & 4294967295L) >>> ((int) (((long) z5.B(r13.u((n) r8.get(1)).i().doubleValue())) & 31))));
    L375:
        z5.v(f0.B, 2, r8);
        r47 = new g(Double.valueOf(z5.B(r13.u((n) r8.get(0)).i().doubleValue()) >> ((int) (((long) z5.B(r13.u((n) r8.get(1)).i().doubleValue())) & 31))));
        goto L416
    L376:
        z5.v(f0.A, 2, r8);
        r47 = new g(Double.valueOf(z5.B(r13.u((n) r8.get(1)).i().doubleValue()) | z5.B(r13.u((n) r8.get(0)).i().doubleValue())));
        goto L416
    L377:
        z5.v(f0.z, 1, r8);
        r120 = new g(Double.valueOf(~z5.B(r13.u((n) r8.get(0)).i().doubleValue())));
        goto L408
    L378:
        z5.v(f0.f2864y, 2, r8);
        r47 = new g(Double.valueOf(z5.B(r13.u((n) r8.get(0)).i().doubleValue()) << ((int) (((long) z5.B(r13.u((n) r8.get(1)).i().doubleValue())) & 31))));
        goto L416
    L379:
        z5.v(f0.f2862x, 2, r8);
        r47 = new g(Double.valueOf(z5.B(r13.u((n) r8.get(1)).i().doubleValue()) & z5.B(r13.u((n) r8.get(0)).i().doubleValue())));
        goto L416
    L7:
        r10 = (s) this.f3124u;
        goto L8
    L381:
        return r14;
    }

    public final Object k() {
        r4 r8 = (r4) this.f3123t;
        String r9 = (String) this.f3124u;
        ContentResolver r10 = ((Context) r8.f3123t).getContentResolver();
        k4 r11 = (k4) h4.f2918a;
        if (r10 == null) goto L64;
        monitor-enter(r11);
        int r12 = 0;
        if (r11.f2976b != null) goto L11;
        r11.f2975a.set(false);     // Catch: Throwable -> L8
        r11.f2976b = new HashMap(16, 1.0f);     // Catch: Throwable -> L8
        r11.f2981g = new Object();     // Catch: Throwable -> L8
        r10.registerContentObserver(g4.f2896a, true, new androidx.compose.ui.platform.a3(r11, 3));     // Catch: Throwable -> L8
    L13:
        Object r13 = r11.f2981g;     // Catch: Throwable -> L8
        String r14 = null;
        if (r11.f2976b.containsKey(r9) == false) goto L20;
        String r15 = (String) r11.f2976b.get(r9);     // Catch: Throwable -> L8
        if (r15 == null) goto L18;
        r14 = r15;
    L18:
        monitor-exit(r11);     // Catch: Throwable -> L8
        return r14;
    L20:
        String[] r16 = r11.f2983i;     // Catch: Throwable -> L8
        int r17 = r16.length;     // Catch: Throwable -> L8
    L21:
        if (r12 >= r17) goto L44;
        if (r9.startsWith(r16[r12]) == true) goto L25;
        r12 = r12 + 1;     // Catch: Throwable -> L8
        goto L21
    L25:
        if (r11.f2982h == true) goto L18;
        String[] r18 = r11.f2983i;     // Catch: Throwable -> L8
        r11.f2984j.getClass();     // Catch: Throwable -> L8 m4 -> L67
        HashMap r19 = q0.c(r10, r18);     // Catch: Throwable -> L8 m4 -> L67
        if (r19.isEmpty() == true) goto L32;
        Set r20 = r19.keySet();     // Catch: Throwable -> L8
        r20.removeAll(r11.f2977c.keySet());     // Catch: Throwable -> L8
        r20.removeAll(r11.f2978d.keySet());     // Catch: Throwable -> L8
        r20.removeAll(r11.f2979e.keySet());     // Catch: Throwable -> L8
        r20.removeAll(r11.f2980f.keySet());     // Catch: Throwable -> L8
    L32:
        if (r19.isEmpty() == false) goto L34;
    L37:
        r11.f2982h = true;     // Catch: Throwable -> L8
        goto L39
    L34:
        if (r11.f2976b.isEmpty() == false) goto L36;
        r11.f2976b = r19;     // Catch: Throwable -> L8
        goto L37
    L36:
        r11.f2976b.putAll(r19);     // Catch: Throwable -> L8
    L39:
        if (r11.f2976b.containsKey(r9) == false) goto L18;
        String r21 = (String) r11.f2976b.get(r9);     // Catch: Throwable -> L8
        if (r21 == null) goto L18;
        r14 = r21;
        goto L18
    L44:
        monitor-exit(r11);     // Catch: Throwable -> L8
        r11.f2984j.getClass();     // Catch: m4 -> L66
        String r22 = q0.b(r10, r9);     // Catch: m4 -> L66
        if (r22 != null) goto L48;
    L50:
        monitor-enter(r11);
    L54:
        th = move-exception;
        throw th;
    L52:
        if (r13 != r11.f2981g) goto L56;
        r11.f2976b.put(r9, r22);     // Catch: Throwable -> L54
    L56:
        monitor-exit(r11);     // Catch: Throwable -> L54
        if (r22 != null) goto L78;
        return null;
    L78:
        return r22;
    L48:
        if (r22.equals(null) == false) goto L50;
        r22 = null;
    L79:
        return null;
    L11:
        if (r11.f2975a.getAndSet(false) == false) goto L13;
        r11.f2976b.clear();     // Catch: Throwable -> L8
        r11.f2977c.clear();     // Catch: Throwable -> L8
        r11.f2978d.clear();     // Catch: Throwable -> L8
        r11.f2979e.clear();     // Catch: Throwable -> L8
        r11.f2980f.clear();     // Catch: Throwable -> L8
        r11.f2981g = new Object();     // Catch: Throwable -> L8
        r11.f2982h = false;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    L64:
        r11.getClass();
        throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
    }

    public final void l(s r8) {
        Iterator r9 = r8.f3162a.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        String r10 = ((f0) r9.next()).toString();
        ((Map) this.f3123t).put(r10, r8);
        goto L4
    }

    @Override // n2.c
    public final void n() {
        ((y3.r) this.f3123t).d();
    }

    public final String toString() {
        switch(this.f3122s) {
            case 6: goto L7;
            default: goto L5;
        };
    L5:
        return super.toString();
    L7:
        return "Bounds{lower=" + ((k2.c) this.f3123t) + " upper=" + ((k2.c) this.f3124u) + "}";
    }

    public r4(int r8, int r9) {
        this.f3122s = 5;
        this.f3123t = new int[]{r8, r9};
        this.f3124u = new float[]{0.0f, 1.0f};
    }

    public r4(int r8, int r9, int r10) {
        this.f3122s = 5;
        this.f3123t = new int[]{r8, r9, r10};
        this.f3124u = new float[]{0.0f, 0.5f, 1.0f};
    }

    public /* synthetic */ r4(int r8, Object r9) {
        this.f3122s = r8;
        this.f3124u = r9;
    }

    public r4(Context r8) {
        this.f3122s = 0;
        this.f3123t = r8;
        this.f3124u = new s4(null);
        r8.getContentResolver().registerContentObserver(g4.f2896a, true, (ContentObserver) this.f3124u);
    }

    public r4(TextView r8) {
        this.f3122s = 1;
        r8.getClass();
        this.f3123t = r8;
    }

    public r4(f5.b r8, f5.b r9) {
        this.f3122s = 13;
        r8.getClass();
        r9.getClass();
        if (0.0f > 0.0f) goto L7;
        this.f3123t = r8;
        this.f3124u = r9;
        return;
    L7:
        throw new IllegalArgumentException();
    }

    public r4(g1.v r8) {
        this.f3122s = 3;
        v4.d.m(r8, "rootCoordinates");
        this.f3123t = r8;
        this.f3124u = new b1.h();
    }

    public /* synthetic */ r4(Object r8, int r9, Object r10) {
        this.f3122s = r9;
        this.f3123t = r8;
        this.f3124u = r10;
    }

    public /* synthetic */ r4(Object r8, Object r9, int r10) {
        this.f3122s = r10;
        this.f3124u = r8;
        this.f3123t = r9;
    }

    public r4(ArrayList r8, ArrayList r9) {
        this.f3122s = 5;
        int r10 = r8.size();
        this.f3123t = new int[r10];
        this.f3124u = new float[r10];
        int r11 = 0;
    L3:
        if (r11 >= r10) goto L5;
        ((int[]) this.f3123t)[r11] = ((Integer) r8.get(r11)).intValue();
        ((float[]) this.f3124u)[r11] = ((Float) r9.get(r11)).floatValue();
        r11 = r11 + 1;
        goto L3
    }
}
