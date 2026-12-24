package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Binder;
import android.util.Log;
import android.widget.TextView;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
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
import org.json.JSONException;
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

    public r4(int i9) {
        this.f3122s = i9;
        if (i9 == 2) {
            this.f3123t = new LinkedHashMap();
            this.f3124u = new LinkedHashMap();
            return;
        }
        if (i9 == 4) {
            d0.h hVar = new d0.h();
            hVar.f3807s = new Reference[16];
            hVar.f3809u = 0;
            this.f3123t = hVar;
            this.f3124u = new ReferenceQueue();
            return;
        }
        if (i9 != 8) {
            if (i9 != 14) {
                this.f3123t = null;
                this.f3124u = null;
                return;
            }
            return;
        }
        this.f3123t = new HashMap();
        this.f3124u = new s(6);
        l(new s(0));
        l(new s(1));
        l(new s(2));
        l(new s(3));
        l(new s(4));
        l(new s(5));
        l(new s(7));
    }

    public static synchronized void m() {
        try {
            r4 r4Var = f3121v;
            if (r4Var != null) {
                Object obj = r4Var.f3123t;
                if (((Context) obj) != null && ((ContentObserver) r4Var.f3124u) != null) {
                    ((Context) obj).getContentResolver().unregisterContentObserver((ContentObserver) f3121v.f3124u);
                }
            }
            f3121v = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.c0
    public final h.h a(n nVar) {
        h.h hVarX = ((h.h) this.f3123t).x();
        hVarX.z((String) this.f3124u, nVar);
        return hVarX;
    }

    @Override // com.google.android.gms.internal.measurement.q4
    public final Object b(String str) {
        Object objK;
        Context context = (Context) this.f3123t;
        if (context == null) {
            return null;
        }
        if (l4.a() && !l4.b(context)) {
            return null;
        }
        try {
            try {
                r4 r4Var = new r4(this, 10, str);
                try {
                    objK = r4Var.k();
                } catch (SecurityException unused) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        objK = r4Var.k();
                    } finally {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                }
                return (String) objK;
            } catch (SecurityException e9) {
                e = e9;
                Log.e("GservicesLoader", "Unable to read GServices for: " + str, e);
                return null;
            }
        } catch (IllegalStateException e10) {
            e = e10;
            Log.e("GservicesLoader", "Unable to read GServices for: " + str, e);
            return null;
        } catch (NullPointerException e11) {
            e = e11;
            Log.e("GservicesLoader", "Unable to read GServices for: " + str, e);
            return null;
        }
    }

    public final void c(long j5, g1.s sVar) {
        Object obj;
        v4.d.m(sVar, "pointerInputNodes");
        b1.h hVar = (b1.h) this.f3124u;
        int i9 = sVar.f4588v;
        boolean z = true;
        for (int i10 = 0; i10 < i9; i10++) {
            g1.n1 n1Var = (g1.n1) sVar.f4585s[i10];
            if (z) {
                d0.h hVar2 = hVar.f2197a;
                int i11 = hVar2.f3809u;
                if (i11 <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArr = hVar2.f3807s;
                int i12 = 0;
                while (true) {
                    obj = objArr[i12];
                    if (v4.d.c(((b1.g) obj).f2185b, n1Var)) {
                        break;
                    }
                    i12++;
                    if (i12 >= i11) {
                        obj = null;
                        break;
                    }
                }
                b1.g gVar = (b1.g) obj;
                if (gVar != null) {
                    gVar.f2191h = true;
                    b1.p pVar = new b1.p(j5);
                    d0.h hVar3 = gVar.f2186c;
                    if (!hVar3.h(pVar)) {
                        hVar3.b(new b1.p(j5));
                    }
                    hVar = gVar;
                } else {
                    z = false;
                    b1.g gVar2 = new b1.g(n1Var);
                    gVar2.f2186c.b(new b1.p(j5));
                    hVar.f2197a.b(gVar2);
                    hVar = gVar2;
                }
            } else {
                b1.g gVar3 = new b1.g(n1Var);
                gVar3.f2186c.b(new b1.p(j5));
                hVar.f2197a.b(gVar3);
                hVar = gVar3;
            }
        }
    }

    public final void d() {
        Reference referencePoll;
        do {
            referencePoll = ((ReferenceQueue) this.f3124u).poll();
            if (referencePoll != null) {
                ((d0.h) this.f3123t).l(referencePoll);
            }
        } while (referencePoll != null);
    }

    public final boolean e(b1.d dVar, boolean z) {
        b1.h hVar = (b1.h) this.f3124u;
        Map map = (Map) dVar.f2161t;
        if (hVar.a(map, (e1.l) this.f3123t, dVar, z)) {
            return ((b1.h) this.f3124u).d(dVar) || ((b1.h) this.f3124u).e(map, (e1.l) this.f3123t, dVar, z);
        }
        return false;
    }

    public final File f() {
        if (((File) this.f3123t) == null) {
            synchronized (this) {
                try {
                    if (((File) this.f3123t) == null) {
                        a6.g gVar = (a6.g) this.f3124u;
                        gVar.a();
                        this.f3123t = new File(gVar.f342a.getFilesDir(), "PersistedInstallation." + ((a6.g) this.f3124u).c() + ".json");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (File) this.f3123t;
    }

    public final void g(m6.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", aVar.f6529a);
            jSONObject.put("Status", aVar.f6530b.ordinal());
            jSONObject.put("AuthToken", aVar.f6531c);
            jSONObject.put("RefreshToken", aVar.f6532d);
            jSONObject.put("TokenCreationEpochInSecs", aVar.f6534f);
            jSONObject.put("ExpiresInSecs", aVar.f6533e);
            jSONObject.put("FisError", aVar.f6535g);
            a6.g gVar = (a6.g) this.f3124u;
            gVar.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", gVar.f342a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(f())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final m6.a h() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(f());
            while (true) {
                try {
                    int i9 = fileInputStream.read(bArr, 0, 16384);
                    if (i9 < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i9);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        int iOptInt = jSONObject.optInt("Status", 0);
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i10 = m6.a.f6528h;
        j.d4 d4Var = new j.d4();
        d4Var.f5329f = 0L;
        d4Var.h(m6.c.f6539s);
        d4Var.f5328e = 0L;
        d4Var.f5324a = strOptString;
        d4Var.h(m6.c.values()[iOptInt]);
        d4Var.f5326c = strOptString2;
        d4Var.f5327d = strOptString3;
        d4Var.f5329f = Long.valueOf(jOptLong);
        d4Var.f5328e = Long.valueOf(jOptLong2);
        d4Var.f5330g = strOptString4;
        return d4Var.f();
    }

    public final void i(a0.a aVar) {
        v4.d.m(aVar, "indicationInstance");
        a0.s sVar = (a0.s) ((Map) this.f3123t).get(aVar);
        if (sVar != null) {
        }
        ((Map) this.f3123t).remove(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:367:0x0b19  */
    /* JADX WARN: Code duplicated, block: B:368:0x0b1d  */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0865, code lost:
    
        if (r14.a().booleanValue() != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x08b3, code lost:
    
        if (r14.a().booleanValue() == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x094f, code lost:
    
        if (((com.google.android.gms.internal.measurement.h) r2).f2908t.equals("break") == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:?, code lost:
    
        return r13.u((com.google.android.gms.internal.measurement.n) r0.get(1));
     */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final n j(h.h hVar, n nVar) {
        n gVar;
        ?? gVar2;
        boolean zD;
        boolean z;
        e eVar;
        ?? r13;
        ?? U;
        n nVarU;
        n nVarU2;
        c0 a0Var;
        n nVarU3;
        n nVarU4;
        c0 a0Var2;
        String str;
        z5.w(hVar);
        if (!(nVar instanceof q)) {
            return nVar;
        }
        q qVar = (q) nVar;
        ArrayList arrayList = qVar.f3102t;
        Map map = (Map) this.f3123t;
        String str2 = qVar.f3101s;
        s sVar = (s) (map.containsKey(str2) ? (u) ((Map) this.f3123t).get(str2) : (s) this.f3124u);
        int i9 = 1;
        int i10 = 0;
        switch (sVar.f3134b) {
            case 0:
                switch (v.f3171a[z5.q(str2).ordinal()]) {
                    case 1:
                        z5.v(f0.f2862x, 2, arrayList);
                        gVar = new g(Double.valueOf(z5.B(hVar.u((n) arrayList.get(1)).i().doubleValue()) & z5.B(hVar.u((n) arrayList.get(0)).i().doubleValue())));
                        return gVar;
                    case 2:
                        z5.v(f0.f2864y, 2, arrayList);
                        gVar = new g(Double.valueOf(z5.B(hVar.u((n) arrayList.get(0)).i().doubleValue()) << ((int) (((long) z5.B(hVar.u((n) arrayList.get(1)).i().doubleValue())) & 31))));
                        return gVar;
                    case 3:
                        z5.v(f0.z, 1, arrayList);
                        gVar2 = new g(Double.valueOf(~z5.B(hVar.u((n) arrayList.get(0)).i().doubleValue())));
                        return gVar2;
                    case 4:
                        z5.v(f0.A, 2, arrayList);
                        gVar = new g(Double.valueOf(z5.B(hVar.u((n) arrayList.get(1)).i().doubleValue()) | z5.B(hVar.u((n) arrayList.get(0)).i().doubleValue())));
                        return gVar;
                    case 5:
                        z5.v(f0.B, 2, arrayList);
                        gVar = new g(Double.valueOf(z5.B(hVar.u((n) arrayList.get(0)).i().doubleValue()) >> ((int) (((long) z5.B(hVar.u((n) arrayList.get(1)).i().doubleValue())) & 31))));
                        return gVar;
                    case 6:
                        z5.v(f0.C, 2, arrayList);
                        return new g(Double.valueOf((((long) z5.B(hVar.u((n) arrayList.get(0)).i().doubleValue())) & 4294967295L) >>> ((int) (((long) z5.B(hVar.u((n) arrayList.get(1)).i().doubleValue())) & 31))));
                    case 7:
                        z5.v(f0.D, 2, arrayList);
                        gVar = new g(Double.valueOf(z5.B(hVar.u((n) arrayList.get(1)).i().doubleValue()) ^ z5.B(hVar.u((n) arrayList.get(0)).i().doubleValue())));
                        return gVar;
                    default:
                        sVar.a(str2);
                        throw null;
                }
            case 1:
                z5.x(z5.q(str2).name(), 2, arrayList);
                n nVarU5 = hVar.u((n) arrayList.get(0));
                n nVarU6 = hVar.u((n) arrayList.get(1));
                switch (x.f3204a[z5.q(str2).ordinal()]) {
                    case 1:
                        zD = s.d(nVarU5, nVarU6);
                        return zD ? n.f3044h : n.f3045i;
                    case 2:
                        zD = s.f(nVarU6, nVarU5);
                        if (zD) {
                        }
                    case 3:
                        zD = s.g(nVarU6, nVarU5);
                        if (zD) {
                        }
                    case 4:
                        zD = z5.z(nVarU5, nVarU6);
                        if (zD) {
                        }
                    case 5:
                        z = z5.z(nVarU5, nVarU6);
                        zD = !z;
                        if (zD) {
                        }
                    case 6:
                        zD = s.f(nVarU5, nVarU6);
                        if (zD) {
                        }
                    case 7:
                        zD = s.g(nVarU5, nVarU6);
                        if (zD) {
                        }
                    case NezukoMenu.$stable /* 8 */:
                        z = s.d(nVarU5, nVarU6);
                        zD = !z;
                        if (zD) {
                        }
                    default:
                        sVar.a(str2);
                        throw null;
                }
            case 2:
                switch (y.f3219a[z5.q(str2).ordinal()]) {
                    case 1:
                        z5.v(f0.f2858v, 3, arrayList);
                        n nVarU7 = hVar.u((n) arrayList.get(0));
                        String strF = hVar.u((n) arrayList.get(1)).f();
                        n nVarU8 = hVar.u((n) arrayList.get(2));
                        if (!(nVarU8 instanceof e)) {
                            throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", nVarU8.getClass().getCanonicalName()));
                        }
                        if (strF.isEmpty()) {
                            throw new IllegalArgumentException("Function name for apply is undefined");
                        }
                        return nVarU7.o(strF, hVar, ((e) nVarU8).x());
                    case 2:
                        h.h hVarX = hVar.x();
                        eVar = new e(arrayList);
                        r13 = hVarX;
                        return r13.t(eVar);
                    case 3:
                        z5.v(f0.F, 0, arrayList);
                        return n.f3042f;
                    case 4:
                    case 5:
                        if (!arrayList.isEmpty()) {
                            n nVarU9 = hVar.u((n) arrayList.get(0));
                            if (nVarU9 instanceof e) {
                                eVar = (e) nVarU9;
                                r13 = hVar;
                                return r13.t(eVar);
                            }
                        }
                        return n.f3039c;
                    case 6:
                        z5.v(f0.F, 0, arrayList);
                        return n.f3041e;
                    case 7:
                        z5.D(f0.M, 2, arrayList);
                        gVar2 = s.c(hVar, arrayList);
                        String str3 = gVar2.f2963s;
                        if (str3 == null) {
                            str3 = "";
                        }
                        hVar.B(str3, gVar2);
                        return gVar2;
                    case NezukoMenu.$stable /* 8 */:
                        return s.c(hVar, arrayList);
                    case 9:
                        z5.D(f0.f2840f0, 2, arrayList);
                        n nVarU10 = hVar.u((n) arrayList.get(0));
                        n nVarU11 = hVar.u((n) arrayList.get(1));
                        n nVarU12 = arrayList.size() > 2 ? hVar.u((n) arrayList.get(2)) : null;
                        gVar = n.f3039c;
                        n nVarT = nVarU10.a().booleanValue() ? hVar.t((e) nVarU11) : nVarU12 != null ? hVar.t((e) nVarU12) : gVar;
                        if (nVarT instanceof h) {
                            return nVarT;
                        }
                        return gVar;
                    case 10:
                        return new e(arrayList);
                    case 11:
                        if (arrayList.isEmpty()) {
                            return n.f3043g;
                        }
                        z5.v(f0.f2857u0, 1, arrayList);
                        gVar2 = new h("return", hVar.u((n) arrayList.get(0)));
                        return gVar2;
                    case 12:
                        z5.v(f0.f2863x0, 3, arrayList);
                        n nVarU13 = hVar.u((n) arrayList.get(0));
                        n nVarU14 = hVar.u((n) arrayList.get(1));
                        n nVarU15 = hVar.u((n) arrayList.get(2));
                        if (!(nVarU14 instanceof e)) {
                            throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                        }
                        if (!(nVarU15 instanceof e)) {
                            throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                        }
                        e eVar2 = (e) nVarU14;
                        e eVar3 = (e) nVarU15;
                        boolean z8 = false;
                        while (i10 < eVar2.r()) {
                            if (z8 || nVarU13.equals(hVar.u(eVar2.p(i10)))) {
                                U = hVar.u(eVar3.p(i10));
                                if (!(U instanceof h)) {
                                    z8 = true;
                                }
                                break;
                            }
                            i10++;
                        }
                        if (eVar2.r() + 1 == eVar3.r()) {
                            n nVarU16 = hVar.u(eVar3.p(eVar2.r()));
                            if (nVarU16 instanceof h) {
                                String str4 = ((h) nVarU16).f2908t;
                                if (str4.equals("return") || str4.equals("continue")) {
                                    return nVarU16;
                                }
                            }
                        }
                        return n.f3039c;
                    case 13:
                        z5.v(f0.f2865y0, 3, arrayList);
                        return hVar.u((n) (hVar.u((n) arrayList.get(0)).a().booleanValue() ? arrayList.get(1) : arrayList.get(2)));
                    default:
                        sVar.a(str2);
                        throw null;
                }
            case 3:
                int i11 = z.f3236a[z5.q(str2).ordinal()];
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            sVar.a(str2);
                            throw null;
                        }
                        z5.v(f0.f2849o0, 2, arrayList);
                        gVar2 = hVar.u((n) arrayList.get(0));
                        break;
                    } else {
                        z5.v(f0.f2846l0, 1, arrayList);
                        gVar2 = new f(Boolean.valueOf(!hVar.u((n) arrayList.get(0)).a().booleanValue()));
                    }
                    return gVar2;
                }
                z5.v(f0.f2856u, 2, arrayList);
                gVar2 = hVar.u((n) arrayList.get(0));
                break;
                break;
            case 4:
                int i12 = 9;
                switch (b0.f2765a[z5.q(str2).ordinal()]) {
                    case 1:
                        z5.v(f0.R, 3, arrayList);
                        if (!(arrayList.get(0) instanceof p)) {
                            throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                        }
                        String strF2 = ((n) arrayList.get(0)).f();
                        nVarU = hVar.u((n) arrayList.get(1));
                        nVarU2 = hVar.u((n) arrayList.get(2));
                        a0Var = new a0(hVar, strF2, i9);
                        return s.b(a0Var, nVarU.g(), nVarU2);
                    case 2:
                        z5.v(f0.S, 3, arrayList);
                        if (!(arrayList.get(0) instanceof p)) {
                            throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                        }
                        String strF3 = ((n) arrayList.get(0)).f();
                        nVarU = hVar.u((n) arrayList.get(1));
                        nVarU2 = hVar.u((n) arrayList.get(2));
                        a0Var = new a0(hVar, strF3, i10);
                        return s.b(a0Var, nVarU.g(), nVarU2);
                    case 3:
                        z5.v(f0.T, 3, arrayList);
                        if (!(arrayList.get(0) instanceof p)) {
                            throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                        }
                        String strF4 = ((n) arrayList.get(0)).f();
                        nVarU = hVar.u((n) arrayList.get(1));
                        nVarU2 = hVar.u((n) arrayList.get(2));
                        a0Var = new r4((Object) hVar, i12, strF4);
                        return s.b(a0Var, nVarU.g(), nVarU2);
                    case 4:
                        z5.v(f0.U, 4, arrayList);
                        n nVarU17 = hVar.u((n) arrayList.get(0));
                        if (!(nVarU17 instanceof e)) {
                            throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                        }
                        e eVar4 = (e) nVarU17;
                        n nVar2 = (n) arrayList.get(1);
                        n nVar3 = (n) arrayList.get(2);
                        n nVarU18 = hVar.u((n) arrayList.get(3));
                        h.h hVarX2 = hVar.x();
                        for (int i13 = 0; i13 < eVar4.r(); i13++) {
                            String strF5 = eVar4.p(i13).f();
                            hVarX2.B(strF5, hVar.w(strF5));
                        }
                        while (hVar.u(nVar2).a().booleanValue()) {
                            n nVarT2 = hVar.t((e) nVarU18);
                            if (nVarT2 instanceof h) {
                                h hVar2 = (h) nVarT2;
                                if ("break".equals(hVar2.f2908t)) {
                                    return n.f3039c;
                                }
                                if ("return".equals(hVar2.f2908t)) {
                                    return hVar2;
                                }
                            }
                            h.h hVarX3 = hVar.x();
                            for (int i14 = 0; i14 < eVar4.r(); i14++) {
                                String strF6 = eVar4.p(i14).f();
                                hVarX3.B(strF6, hVarX2.w(strF6));
                            }
                            hVarX3.u(nVar3);
                            hVarX2 = hVarX3;
                        }
                        return n.f3039c;
                    case 5:
                        z5.v(f0.V, 3, arrayList);
                        if (!(arrayList.get(0) instanceof p)) {
                            throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                        }
                        String strF7 = ((n) arrayList.get(0)).f();
                        nVarU3 = hVar.u((n) arrayList.get(1));
                        nVarU4 = hVar.u((n) arrayList.get(2));
                        a0Var2 = new a0(hVar, strF7, i9);
                        return s.e(a0Var2, nVarU3, nVarU4);
                    case 6:
                        z5.v(f0.W, 3, arrayList);
                        if (!(arrayList.get(0) instanceof p)) {
                            throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                        }
                        String strF8 = ((n) arrayList.get(0)).f();
                        nVarU3 = hVar.u((n) arrayList.get(1));
                        nVarU4 = hVar.u((n) arrayList.get(2));
                        a0Var2 = new a0(hVar, strF8, i10);
                        return s.e(a0Var2, nVarU3, nVarU4);
                    case 7:
                        z5.v(f0.X, 3, arrayList);
                        if (!(arrayList.get(0) instanceof p)) {
                            throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                        }
                        String strF9 = ((n) arrayList.get(0)).f();
                        nVarU3 = hVar.u((n) arrayList.get(1));
                        nVarU4 = hVar.u((n) arrayList.get(2));
                        a0Var2 = new r4((Object) hVar, i12, strF9);
                        return s.e(a0Var2, nVarU3, nVarU4);
                    case NezukoMenu.$stable /* 8 */:
                        z5.v(f0.C0, 4, arrayList);
                        n nVar4 = (n) arrayList.get(0);
                        n nVar5 = (n) arrayList.get(1);
                        n nVar6 = (n) arrayList.get(2);
                        n nVarU19 = hVar.u((n) arrayList.get(3));
                        if (hVar.u(nVar6).a().booleanValue()) {
                            n nVarT3 = hVar.t((e) nVarU19);
                            if (nVarT3 instanceof h) {
                                U = (h) nVarT3;
                                if (!"break".equals(U.f2908t)) {
                                    if (!"return".equals(U.f2908t)) {
                                    }
                                    return U;
                                }
                                return n.f3039c;
                            }
                        }
                        while (hVar.u(nVar4).a().booleanValue()) {
                            n nVarT4 = hVar.t((e) nVarU19);
                            if (nVarT4 instanceof h) {
                                U = (h) nVarT4;
                                if ("break".equals(U.f2908t)) {
                                    return n.f3039c;
                                }
                                if ("return".equals(U.f2908t)) {
                                    return U;
                                }
                            }
                            hVar.u(nVar5);
                        }
                        return n.f3039c;
                    default:
                        sVar.a(str2);
                        throw null;
                }
            case 5:
                switch (d0.f2787a[z5.q(str2).ordinal()]) {
                    case 1:
                        z5.v(f0.f2854t, 2, arrayList);
                        n nVarU20 = hVar.u((n) arrayList.get(0));
                        n nVarU21 = hVar.u((n) arrayList.get(1));
                        gVar = ((nVarU20 instanceof i) || (nVarU20 instanceof p) || (nVarU21 instanceof i) || (nVarU21 instanceof p)) ? new p(a2.a.n(nVarU20.f(), nVarU21.f())) : new g(Double.valueOf(nVarU21.i().doubleValue() + nVarU20.i().doubleValue()));
                        return gVar;
                    case 2:
                        z5.v(f0.N, 2, arrayList);
                        gVar = new g(Double.valueOf(hVar.u((n) arrayList.get(0)).i().doubleValue() / hVar.u((n) arrayList.get(1)).i().doubleValue()));
                        return gVar;
                    case 3:
                        z5.v(f0.f2843i0, 2, arrayList);
                        gVar = new g(Double.valueOf(hVar.u((n) arrayList.get(0)).i().doubleValue() % hVar.u((n) arrayList.get(1)).i().doubleValue()));
                        return gVar;
                    case 4:
                        z5.v(f0.f2844j0, 2, arrayList);
                        gVar = new g(Double.valueOf(hVar.u((n) arrayList.get(0)).i().doubleValue() * hVar.u((n) arrayList.get(1)).i().doubleValue()));
                        return gVar;
                    case 5:
                        z5.v(f0.f2845k0, 1, arrayList);
                        gVar2 = new g(Double.valueOf(hVar.u((n) arrayList.get(0)).i().doubleValue() * (-1.0d)));
                        return gVar2;
                    case 6:
                    case 7:
                        z5.x(str2, 2, arrayList);
                        gVar2 = hVar.u((n) arrayList.get(0));
                        hVar.u((n) arrayList.get(1));
                        return gVar2;
                    case NezukoMenu.$stable /* 8 */:
                    case 9:
                        z5.x(str2, 1, arrayList);
                        return hVar.u((n) arrayList.get(0));
                    case 10:
                        z5.v(f0.f2861w0, 2, arrayList);
                        n nVarU22 = hVar.u((n) arrayList.get(0));
                        Double dValueOf = Double.valueOf(hVar.u((n) arrayList.get(1)).i().doubleValue() * (-1.0d));
                        if (dValueOf == null) {
                            dValueOf = Double.valueOf(Double.NaN);
                        }
                        gVar = new g(Double.valueOf(dValueOf.doubleValue() + nVarU22.i().doubleValue()));
                        return gVar;
                    default:
                        sVar.a(str2);
                        throw null;
                }
            case 6:
                if (str2 == null || str2.isEmpty() || !hVar.A(str2)) {
                    throw new IllegalArgumentException(String.format("Command not found: %s", str2));
                }
                n nVarW = hVar.w(str2);
                if (nVarW instanceof j) {
                    return ((j) nVarW).c(hVar, arrayList);
                }
                throw new IllegalArgumentException(String.format("Function %s is not defined", str2));
            default:
                switch (e0.f2804a[z5.q(str2).ordinal()]) {
                    case 1:
                        z5.v(f0.f2860w, 2, arrayList);
                        n nVarU23 = hVar.u((n) arrayList.get(0));
                        if (!(nVarU23 instanceof p)) {
                            throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", nVarU23.getClass().getCanonicalName()));
                        }
                        if (!hVar.A(nVarU23.f())) {
                            throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", nVarU23.f()));
                        }
                        gVar = hVar.u((n) arrayList.get(1));
                        hVar.B(nVarU23.f(), gVar);
                        return gVar;
                    case 2:
                        z5.D(f0.H, 2, arrayList);
                        if (arrayList.size() % 2 != 0) {
                            throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(arrayList.size())));
                        }
                        for (int i15 = 0; i15 < arrayList.size() - 1; i15 += 2) {
                            n nVarU24 = hVar.u((n) arrayList.get(i15));
                            if (!(nVarU24 instanceof p)) {
                                throw new IllegalArgumentException(String.format("Expected string for const name. got %s", nVarU24.getClass().getCanonicalName()));
                            }
                            String strF10 = nVarU24.f();
                            hVar.z(strF10, hVar.u((n) arrayList.get(i15 + 1)));
                            ((Map) hVar.f4736d).put(strF10, Boolean.TRUE);
                        }
                        return n.f3039c;
                    case 3:
                        if (arrayList.isEmpty()) {
                            return new e();
                        }
                        gVar2 = new e();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            n nVarU25 = hVar.u((n) it.next());
                            if (nVarU25 instanceof h) {
                                throw new IllegalStateException("Failed to evaluate array element");
                            }
                            gVar2.u(i10, nVarU25);
                            i10++;
                        }
                        return gVar2;
                    case 4:
                        if (arrayList.isEmpty()) {
                            return new m();
                        }
                        if (arrayList.size() % 2 != 0) {
                            throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(arrayList.size())));
                        }
                        gVar2 = new m();
                        while (i10 < arrayList.size() - 1) {
                            n nVarU26 = hVar.u((n) arrayList.get(i10));
                            n nVarU27 = hVar.u((n) arrayList.get(i10 + 1));
                            if ((nVarU26 instanceof h) || (nVarU27 instanceof h)) {
                                throw new IllegalStateException("Failed to evaluate map entry");
                            }
                            gVar2.n(nVarU26.f(), nVarU27);
                            i10 += 2;
                        }
                        return gVar2;
                    case 5:
                        z5.D(f0.P, 1, arrayList);
                        gVar2 = n.f3039c;
                        while (i10 < arrayList.size()) {
                            n nVarU28 = hVar.u((n) arrayList.get(i10));
                            if (nVarU28 instanceof h) {
                                throw new IllegalStateException("ControlValue cannot be in an expression list");
                            }
                            i10++;
                            gVar2 = nVarU28;
                        }
                        return gVar2;
                    case 6:
                        z5.v(f0.Y, 1, arrayList);
                        n nVarU29 = hVar.u((n) arrayList.get(0));
                        if (nVarU29 instanceof p) {
                            return hVar.w(nVarU29.f());
                        }
                        throw new IllegalArgumentException(String.format("Expected string for get var. got %s", nVarU29.getClass().getCanonicalName()));
                    case 7:
                    case NezukoMenu.$stable /* 8 */:
                        z5.v(f0.f2835a0, 2, arrayList);
                        n nVarU30 = hVar.u((n) arrayList.get(0));
                        n nVarU31 = hVar.u((n) arrayList.get(1));
                        if ((nVarU30 instanceof e) && z5.F(nVarU31)) {
                            return ((e) nVarU30).p(nVarU31.i().intValue());
                        }
                        if (nVarU30 instanceof i) {
                            return ((i) nVarU30).b(nVarU31.f());
                        }
                        if (nVarU30 instanceof p) {
                            if ("length".equals(nVarU31.f())) {
                                return new g(Double.valueOf(nVarU30.f().length()));
                            }
                            if (z5.F(nVarU31) && nVarU31.i().doubleValue() < nVarU30.f().length()) {
                                gVar = new p(String.valueOf(nVarU30.f().charAt(nVarU31.i().intValue())));
                                return gVar;
                            }
                        }
                        return n.f3039c;
                    case 9:
                        z5.v(f0.f2848n0, 0, arrayList);
                        return n.f3040d;
                    case 10:
                        z5.v(f0.f2859v0, 3, arrayList);
                        n nVarU32 = hVar.u((n) arrayList.get(0));
                        n nVarU33 = hVar.u((n) arrayList.get(1));
                        n nVarU34 = hVar.u((n) arrayList.get(2));
                        if (nVarU32 == n.f3039c || nVarU32 == n.f3040d) {
                            throw new IllegalStateException(String.format("Can't set property %s of %s", nVarU33.f(), nVarU32.f()));
                        }
                        if ((nVarU32 instanceof e) && (nVarU33 instanceof g)) {
                            ((e) nVarU32).u(nVarU33.i().intValue(), nVarU34);
                            return nVarU34;
                        }
                        if (!(nVarU32 instanceof i)) {
                            return nVarU34;
                        }
                        ((i) nVarU32).n(nVarU33.f(), nVarU34);
                        return nVarU34;
                    case 11:
                        z5.v(f0.f2866z0, 1, arrayList);
                        n nVarU35 = hVar.u((n) arrayList.get(0));
                        if (nVarU35 instanceof t) {
                            str = "undefined";
                        } else if (nVarU35 instanceof f) {
                            str = "boolean";
                        } else if (nVarU35 instanceof g) {
                            str = "number";
                        } else if (nVarU35 instanceof p) {
                            str = "string";
                        } else if (nVarU35 instanceof o) {
                            str = "function";
                        } else {
                            if ((nVarU35 instanceof q) || (nVarU35 instanceof h)) {
                                throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", nVarU35));
                            }
                            str = "object";
                        }
                        gVar2 = new p(str);
                        return gVar2;
                    case 12:
                        z5.v(f0.A0, 0, arrayList);
                        return n.f3039c;
                    case 13:
                        z5.D(f0.B0, 1, arrayList);
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            n nVarU36 = hVar.u((n) it2.next());
                            if (!(nVarU36 instanceof p)) {
                                throw new IllegalArgumentException(String.format("Expected string for var name. got %s", nVarU36.getClass().getCanonicalName()));
                            }
                            hVar.z(nVarU36.f(), n.f3039c);
                        }
                        return n.f3039c;
                    default:
                        sVar.a(str2);
                        throw null;
                }
        }
    }

    public final Object k() {
        String str;
        r4 r4Var = (r4) this.f3123t;
        String str2 = (String) this.f3124u;
        ContentResolver contentResolver = ((Context) r4Var.f3123t).getContentResolver();
        k4 k4Var = (k4) h4.f2918a;
        if (contentResolver == null) {
            k4Var.getClass();
            throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        synchronized (k4Var) {
            try {
                if (k4Var.f2976b == null) {
                    k4Var.f2975a.set(false);
                    k4Var.f2976b = new HashMap(16, 1.0f);
                    k4Var.f2981g = new Object();
                    contentResolver.registerContentObserver(g4.f2896a, true, new androidx.compose.ui.platform.a3(k4Var, 3));
                } else if (k4Var.f2975a.getAndSet(false)) {
                    k4Var.f2976b.clear();
                    k4Var.f2977c.clear();
                    k4Var.f2978d.clear();
                    k4Var.f2979e.clear();
                    k4Var.f2980f.clear();
                    k4Var.f2981g = new Object();
                    k4Var.f2982h = false;
                }
                Object obj = k4Var.f2981g;
                String str3 = null;
                if (!k4Var.f2976b.containsKey(str2)) {
                    for (String str4 : k4Var.f2983i) {
                        if (str2.startsWith(str4)) {
                            if (!k4Var.f2982h) {
                                String[] strArr = k4Var.f2983i;
                                try {
                                    k4Var.f2984j.getClass();
                                    HashMap mapC = q0.c(contentResolver, strArr);
                                    if (!mapC.isEmpty()) {
                                        Set setKeySet = mapC.keySet();
                                        setKeySet.removeAll(k4Var.f2977c.keySet());
                                        setKeySet.removeAll(k4Var.f2978d.keySet());
                                        setKeySet.removeAll(k4Var.f2979e.keySet());
                                        setKeySet.removeAll(k4Var.f2980f.keySet());
                                    }
                                    if (!mapC.isEmpty()) {
                                        if (k4Var.f2976b.isEmpty()) {
                                            k4Var.f2976b = mapC;
                                        } else {
                                            k4Var.f2976b.putAll(mapC);
                                        }
                                    }
                                    k4Var.f2982h = true;
                                } catch (m4 unused) {
                                }
                                if (k4Var.f2976b.containsKey(str2) && (str = (String) k4Var.f2976b.get(str2)) != null) {
                                    str3 = str;
                                }
                            }
                        }
                    }
                    try {
                        k4Var.f2984j.getClass();
                        String strB = q0.b(contentResolver, str2);
                        if (strB != null && strB.equals(null)) {
                            strB = null;
                        }
                        synchronized (k4Var) {
                            try {
                                if (obj == k4Var.f2981g) {
                                    k4Var.f2976b.put(str2, strB);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (strB != null) {
                            return strB;
                        }
                        return null;
                    } catch (m4 unused2) {
                        return null;
                    }
                }
                String str5 = (String) k4Var.f2976b.get(str2);
                if (str5 != null) {
                    str3 = str5;
                }
                return str3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void l(s sVar) {
        Iterator it = sVar.f3162a.iterator();
        while (it.hasNext()) {
            ((Map) this.f3123t).put(((f0) it.next()).toString(), sVar);
        }
    }

    @Override // n2.c
    public final void n() {
        ((y3.r) this.f3123t).d();
    }

    public final String toString() {
        switch (this.f3122s) {
            case 6:
                return "Bounds{lower=" + ((k2.c) this.f3123t) + " upper=" + ((k2.c) this.f3124u) + "}";
            default:
                return super.toString();
        }
    }

    public r4(int i9, int i10) {
        this.f3122s = 5;
        this.f3123t = new int[]{i9, i10};
        this.f3124u = new float[]{0.0f, 1.0f};
    }

    public r4(int i9, int i10, int i11) {
        this.f3122s = 5;
        this.f3123t = new int[]{i9, i10, i11};
        this.f3124u = new float[]{0.0f, 0.5f, 1.0f};
    }

    public /* synthetic */ r4(int i9, Object obj) {
        this.f3122s = i9;
        this.f3124u = obj;
    }

    public r4(Context context) {
        this.f3122s = 0;
        this.f3123t = context;
        this.f3124u = new s4(null);
        context.getContentResolver().registerContentObserver(g4.f2896a, true, (ContentObserver) this.f3124u);
    }

    public r4(TextView textView) {
        this.f3122s = 1;
        textView.getClass();
        this.f3123t = textView;
    }

    public r4(f5.b bVar, f5.b bVar2) {
        this.f3122s = 13;
        bVar.getClass();
        bVar2.getClass();
        if (0.0f > 0.0f) {
            throw new IllegalArgumentException();
        }
        this.f3123t = bVar;
        this.f3124u = bVar2;
    }

    public r4(g1.v vVar) {
        this.f3122s = 3;
        v4.d.m(vVar, "rootCoordinates");
        this.f3123t = vVar;
        this.f3124u = new b1.h();
    }

    public /* synthetic */ r4(Object obj, int i9, Object obj2) {
        this.f3122s = i9;
        this.f3123t = obj;
        this.f3124u = obj2;
    }

    public /* synthetic */ r4(Object obj, Object obj2, int i9) {
        this.f3122s = i9;
        this.f3124u = obj;
        this.f3123t = obj2;
    }

    public r4(ArrayList arrayList, ArrayList arrayList2) {
        this.f3122s = 5;
        int size = arrayList.size();
        this.f3123t = new int[size];
        this.f3124u = new float[size];
        for (int i9 = 0; i9 < size; i9++) {
            ((int[]) this.f3123t)[i9] = ((Integer) arrayList.get(i9)).intValue();
            ((float[]) this.f3124u)[i9] = ((Float) arrayList2.get(i9)).floatValue();
        }
    }
}
