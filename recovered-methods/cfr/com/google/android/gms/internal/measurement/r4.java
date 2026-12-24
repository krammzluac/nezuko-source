/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a0.a
 *  a0.s
 *  a2.a
 *  a6.g
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.database.ContentObserver
 *  android.net.Uri
 *  android.widget.TextView
 *  androidx.compose.ui.platform.a3
 *  b1.d
 *  b1.g
 *  b1.h
 *  b1.p
 *  com.google.android.gms.internal.measurement.a0
 *  com.google.android.gms.internal.measurement.b0
 *  com.google.android.gms.internal.measurement.c0
 *  com.google.android.gms.internal.measurement.d0
 *  com.google.android.gms.internal.measurement.e0
 *  com.google.android.gms.internal.measurement.f
 *  com.google.android.gms.internal.measurement.f0
 *  com.google.android.gms.internal.measurement.g
 *  com.google.android.gms.internal.measurement.g4
 *  com.google.android.gms.internal.measurement.h
 *  com.google.android.gms.internal.measurement.h4
 *  com.google.android.gms.internal.measurement.i
 *  com.google.android.gms.internal.measurement.j
 *  com.google.android.gms.internal.measurement.k4
 *  com.google.android.gms.internal.measurement.m
 *  com.google.android.gms.internal.measurement.m4
 *  com.google.android.gms.internal.measurement.n
 *  com.google.android.gms.internal.measurement.o
 *  com.google.android.gms.internal.measurement.p
 *  com.google.android.gms.internal.measurement.q
 *  com.google.android.gms.internal.measurement.q0
 *  com.google.android.gms.internal.measurement.q4
 *  com.google.android.gms.internal.measurement.s
 *  com.google.android.gms.internal.measurement.t
 *  com.google.android.gms.internal.measurement.u
 *  com.google.android.gms.internal.measurement.v
 *  com.google.android.gms.internal.measurement.x
 *  com.google.android.gms.internal.measurement.y
 *  com.google.android.gms.internal.measurement.z
 *  com.google.android.gms.internal.measurement.z5
 *  d0.h
 *  e1.l
 *  f5.b
 *  g1.n1
 *  g1.s
 *  g1.v
 *  h.h
 *  k2.c
 *  m6.a
 *  m6.c
 *  n2.c
 *  org.json.JSONException
 *  org.json.JSONObject
 *  v4.d
 *  y3.r
 */
package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.widget.TextView;
import androidx.compose.ui.platform.a3;
import com.google.android.gms.internal.measurement.a0;
import com.google.android.gms.internal.measurement.b0;
import com.google.android.gms.internal.measurement.c0;
import com.google.android.gms.internal.measurement.d0;
import com.google.android.gms.internal.measurement.e;
import com.google.android.gms.internal.measurement.e0;
import com.google.android.gms.internal.measurement.f;
import com.google.android.gms.internal.measurement.f0;
import com.google.android.gms.internal.measurement.g;
import com.google.android.gms.internal.measurement.g4;
import com.google.android.gms.internal.measurement.h;
import com.google.android.gms.internal.measurement.h4;
import com.google.android.gms.internal.measurement.i;
import com.google.android.gms.internal.measurement.j;
import com.google.android.gms.internal.measurement.k4;
import com.google.android.gms.internal.measurement.m;
import com.google.android.gms.internal.measurement.m4;
import com.google.android.gms.internal.measurement.n;
import com.google.android.gms.internal.measurement.o;
import com.google.android.gms.internal.measurement.p;
import com.google.android.gms.internal.measurement.q;
import com.google.android.gms.internal.measurement.q0;
import com.google.android.gms.internal.measurement.q4;
import com.google.android.gms.internal.measurement.s;
import com.google.android.gms.internal.measurement.t;
import com.google.android.gms.internal.measurement.u;
import com.google.android.gms.internal.measurement.v;
import com.google.android.gms.internal.measurement.x;
import com.google.android.gms.internal.measurement.y;
import com.google.android.gms.internal.measurement.z;
import com.google.android.gms.internal.measurement.z5;
import e1.l;
import f5.b;
import g1.n1;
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
import java.util.List;
import java.util.Map;
import m6.a;
import m6.c;
import org.json.JSONException;
import org.json.JSONObject;
import v4.d;
import y3.r;

public final class r4
implements q4,
n2.c,
c0 {
    public static r4 v;
    public final int s;
    public Object t;
    public Object u;

    public r4(int n2) {
        this.s = n2;
        if (n2 != 2) {
            if (n2 != 4) {
                if (n2 != 8) {
                    if (n2 != 14) {
                        this.t = null;
                        this.u = null;
                        return;
                    }
                    return;
                }
                super();
                this.t = new HashMap();
                this.u = new s(6);
                this.l(new s(0));
                this.l(new s(1));
                this.l(new s(2));
                this.l(new s(3));
                this.l(new s(4));
                this.l(new s(5));
                this.l(new s(7));
                return;
            }
            super();
            Reference[] referenceArray = new Reference[16];
            Object object = new Object();
            ((d0.h)object).s = referenceArray;
            ((d0.h)object).u = 0;
            this.t = object;
            this.u = new ReferenceQueue();
            return;
        }
        super();
        this.t = new LinkedHashMap();
        this.u = new LinkedHashMap();
    }

    public r4(int n2, int n3) {
        this.s = 5;
        this.t = new int[]{n2, n3};
        this.u = new float[]{0.0f, 1.0f};
    }

    public r4(int n2, int n3, int n4) {
        this.s = 5;
        this.t = new int[]{n2, n3, n4};
        this.u = new float[]{0.0f, 0.5f, 1.0f};
    }

    public /* synthetic */ r4(int n2, Object object) {
        this.s = n2;
        this.u = object;
    }

    public r4(Context context) {
        this.s = 0;
        this.t = context;
        this.u = new ContentObserver(null);
        context.getContentResolver().registerContentObserver(g4.a, true, (ContentObserver)this.u);
    }

    public r4(TextView textView) {
        this.s = 1;
        textView.getClass();
        this.t = textView;
    }

    public r4(b b2, b b3) {
        this.s = 13;
        b2.getClass();
        b3.getClass();
        if (0.0f <= 0.0f) {
            this.t = b2;
            this.u = b3;
            return;
        }
        throw new IllegalArgumentException();
    }

    public r4(g1.v v2) {
        this.s = 3;
        d.m((Object)v2, (String)"rootCoordinates");
        this.t = v2;
        this.u = new b1.h();
    }

    public /* synthetic */ r4(Object object, int n2, Object object2) {
        this.s = n2;
        this.t = object;
        this.u = object2;
    }

    public /* synthetic */ r4(Object object, Object object2, int n2) {
        this.s = n2;
        this.u = object;
        this.t = object2;
    }

    public r4(ArrayList arrayList, ArrayList arrayList2) {
        this.s = 5;
        int n2 = arrayList.size();
        this.t = new int[n2];
        this.u = new float[n2];
        for (int i = 0; i < n2; ++i) {
            ((int[])this.t)[i] = (Integer)arrayList.get(i);
            ((float[])this.u)[i] = ((Float)arrayList2.get(i)).floatValue();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void m() {
        synchronized (r4.class) {
            Throwable throwable2;
            block4: {
                block3: {
                    try {
                        Object object;
                        r4 r42 = v;
                        if (r42 == null || (Context)(object = r42.t) == null || (ContentObserver)r42.u == null) break block3;
                        ((Context)object).getContentResolver().unregisterContentObserver((ContentObserver)r4.v.u);
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                v = null;
                return;
            }
            throw throwable2;
        }
    }

    public final h.h a(n n2) {
        h.h h2 = ((h.h)this.t).x();
        h2.z((String)this.u, n2);
        return h2;
    }

    /*
     * Exception decompiling
     */
    public final Object b(String var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 6[TRYBLOCK] [18, 17, 16 : 110->117)] java.lang.NullPointerException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public final void c(long l, g1.s s2) {
        d.m((Object)s2, (String)"pointerInputNodes");
        b1.h h2 = (b1.h)this.u;
        int n2 = s2.v;
        int n3 = 1;
        for (int i = 0; i < n2; ++i) {
            Object object;
            n1 n12 = (n1)s2.s[i];
            int n4 = n3;
            if (n3 != 0) {
                block6: {
                    object = h2.a;
                    int n5 = object.u;
                    if (n5 > 0) {
                        int n6;
                        Object[] objectArray = object.s;
                        n4 = 0;
                        do {
                            object = objectArray[n4];
                            if (d.c((Object)((b1.g)object).b, (Object)n12)) break block6;
                            n4 = n6 = n4 + 1;
                        } while (n6 < n5);
                    }
                    object = null;
                }
                object = (b1.g)object;
                if (object != null) {
                    object.h = true;
                    n12 = object.c;
                    h2 = new b1.p(l);
                    if (!n12.h((Object)h2)) {
                        n12.b((Object)new b1.p(l));
                    }
                    h2 = object;
                    continue;
                }
                n4 = 0;
            }
            object = new b1.g(n12);
            n12 = new b1.p(l);
            object.c.b((Object)n12);
            h2.a.b(object);
            h2 = object;
            n3 = n4;
        }
    }

    public final void d() {
        Reference reference;
        do {
            if ((reference = ((ReferenceQueue)this.u).poll()) == null) continue;
            ((d0.h)this.t).l(reference);
        } while (reference != null);
    }

    public final boolean e(b1.d d2, boolean bl) {
        block5: {
            block4: {
                b1.h h2 = (b1.h)this.u;
                Map map = (Map)d2.t;
                boolean bl2 = h2.a(map, (l)this.t, d2, bl);
                boolean bl3 = false;
                if (!bl2) {
                    return false;
                }
                bl2 = ((b1.h)this.u).e(map, (l)this.t, d2, bl);
                if (((b1.h)this.u).d(d2)) break block4;
                bl = bl3;
                if (!bl2) break block5;
            }
            bl = true;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final File f() {
        if ((File)this.t != null) return (File)this.t;
        synchronized (this) {
            try {
                if ((File)this.t != null) return (File)this.t;
                Object object = (a6.g)this.u;
                object.a();
                object = object.a.getFilesDir();
                StringBuilder stringBuilder = new StringBuilder("PersistedInstallation.");
                stringBuilder.append(((a6.g)this.u).c());
                stringBuilder.append(".json");
                File file = new File((File)object, stringBuilder.toString());
                this.t = file;
                return (File)this.t;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void g(a object) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", (Object)((a)object).a);
            jSONObject.put("Status", ((a)object).b.ordinal());
            jSONObject.put("AuthToken", (Object)((a)object).c);
            jSONObject.put("RefreshToken", (Object)((a)object).d);
            jSONObject.put("TokenCreationEpochInSecs", ((a)object).f);
            jSONObject.put("ExpiresInSecs", ((a)object).e);
            jSONObject.put("FisError", (Object)((a)object).g);
            object = (a6.g)this.u;
            object.a();
            object = File.createTempFile("PersistedInstallation", "tmp", ((a6.g)object).a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream((File)object);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!((File)object).renameTo(this.f())) {
                object = new IOException("unable to rename the tmpfile to PersistedInstallation");
                throw object;
            }
            return;
        }
        catch (IOException | JSONException throwable) {
            return;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final a h() {
        int n2;
        Object object = new ByteArrayOutputStream();
        Object object2 = new byte[16384];
        Object object3 = new FileInputStream(this.f());
        while (true) {
            n2 = ((FileInputStream)object3).read((byte[])object2, 0, 16384);
            if (n2 >= 0) break block10;
            object2 = new JSONObject;
            object2(((ByteArrayOutputStream)object).toString());
            break;
        }
        catch (Throwable throwable) {}
        {
            block10: {
                ((FileInputStream)object3).close();
            }
            ((ByteArrayOutputStream)object).write((byte[])object2, 0, n2);
            continue;
        }
        try {
            ((FileInputStream)object3).close();
            throw throwable;
        }
        catch (Throwable throwable) {
            try {
                throwable.addSuppressed(throwable);
                throw throwable;
            }
            catch (IOException | JSONException throwable2) {
                object2 = new JSONObject();
            }
        }
        String string = object2.optString("Fid", null);
        n2 = object2.optInt("Status", 0);
        object = object2.optString("AuthToken", null);
        object3 = object2.optString("RefreshToken", null);
        long l2 = object2.optLong("TokenCreationEpochInSecs", 0L);
        long l3 = object2.optLong("ExpiresInSecs", 0L);
        String string2 = object2.optString("FisError", null);
        int n3 = a.h;
        object2 = new Object();
        object2.f = 0L;
        object2.h(c.s);
        object2.e = 0L;
        object2.a = string;
        object2.h(c.values()[n2]);
        object2.c = object;
        object2.d = object3;
        object2.f = l2;
        object2.e = l3;
        object2.g = string2;
        return object2.f();
    }

    public final void i(a0.a a2) {
        d.m((Object)a2, (String)"indicationInstance");
        a0.s s2 = (a0.s)((Map)this.t).get(a2);
        if (s2 != null) {
            s2 = (a0.a)((Map)this.u).remove(s2);
        }
        ((Map)this.t).remove(a2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final n j(h.h var1_1, n var2_2) {
        block138: {
            z5.w((h.h)var1_1 /* !! */ );
            if (!(var2_2 instanceof q)) break block138;
            var11_3 = (q)var2_2;
            var12_4 = var11_3.t;
            var2_2 = (Map)this.t;
            var11_3 = var11_3.s;
            var2_2 = var2_2.containsKey(var11_3) != false ? (u)((Map)this.t).get(var11_3) : (s)this.u;
            var13_5 = (s)var2_2;
            var9_6 = var13_5.b;
            var2_2 = null;
            var6_7 = 0;
            var8_8 = 0;
            var7_10 = 0;
            block0 : switch (var9_6) {
                default: {
                    switch (e0.a[z5.q((String)var11_3).ordinal()]) {
                        default: {
                            var13_5.a((String)var11_3);
                            throw null;
                        }
                        case 13: {
                            z5.D((f0)f0.B0, (int)1, (ArrayList)var12_4);
                            var2_2 = var12_4.iterator();
                            while (var2_2.hasNext()) {
                                var11_3 = var1_1 /* !! */ .u((n)var2_2.next());
                                if (var11_3 instanceof p) {
                                    var1_1 /* !! */ .z(var11_3.f(), (n)n.c);
                                    continue;
                                }
                                throw new IllegalArgumentException(String.format("Expected string for var name. got %s", new Object[]{var11_3.getClass().getCanonicalName()}));
                            }
lbl29:
                            // 5 sources

                            while (true) {
                                var1_1 /* !! */  = n.c;
                                break block0;
                                break;
                            }
                        }
                        case 12: {
                            z5.v((f0)f0.A0, (int)0, (ArrayList)var12_4);
                            ** GOTO lbl29
                        }
                        case 11: {
                            z5.v((f0)f0.z0, (int)1, (ArrayList)var12_4);
                            var1_1 /* !! */  = var1_1 /* !! */ .u((n)var12_4.get(0));
                            if (!(var1_1 /* !! */  instanceof t)) ** GOTO lbl41
                            var1_1 /* !! */  = "undefined";
                            ** GOTO lbl55
lbl41:
                            // 1 sources

                            if (!(var1_1 /* !! */  instanceof f)) ** GOTO lbl44
                            var1_1 /* !! */  = "boolean";
                            ** GOTO lbl55
lbl44:
                            // 1 sources

                            if (!(var1_1 /* !! */  instanceof g)) ** GOTO lbl47
                            var1_1 /* !! */  = "number";
                            ** GOTO lbl55
lbl47:
                            // 1 sources

                            if (!(var1_1 /* !! */  instanceof p)) ** GOTO lbl50
                            var1_1 /* !! */  = "string";
                            ** GOTO lbl55
lbl50:
                            // 1 sources

                            if (!(var1_1 /* !! */  instanceof o)) ** GOTO lbl53
                            var1_1 /* !! */  = "function";
                            ** GOTO lbl55
lbl53:
                            // 1 sources

                            if (var1_1 /* !! */  instanceof q || var1_1 /* !! */  instanceof h) ** GOTO lbl59
                            var1_1 /* !! */  = "object";
lbl55:
                            // 6 sources

                            var2_2 = new p((String)var1_1 /* !! */ );
lbl56:
                            // 12 sources

                            while (true) {
                                var1_1 /* !! */  = var2_2;
                                break block0;
                                break;
                            }
lbl59:
                            // 1 sources

                            throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", new Object[]{var1_1 /* !! */ }));
                        }
                        case 10: {
                            z5.v((f0)f0.v0, (int)3, (ArrayList)var12_4);
                            var11_3 = var1_1 /* !! */ .u((n)var12_4.get(0));
                            var13_5 = var1_1 /* !! */ .u((n)var12_4.get(1));
                            var2_2 = var1_1 /* !! */ .u((n)var12_4.get(2));
                            if (var11_3 != n.c && var11_3 != n.d) {
                                if (var11_3 instanceof e && var13_5 instanceof g) {
                                    ((e)var11_3).u(var13_5.i().intValue(), (n)var2_2);
                                    var1_1 /* !! */  = var2_2;
                                    break block0;
                                }
                                var1_1 /* !! */  = var2_2;
                                if (!(var11_3 instanceof i)) break block0;
                                ((i)var11_3).n(var13_5.f(), (n)var2_2);
                                var1_1 /* !! */  = var2_2;
                                break block0;
                            }
                            throw new IllegalStateException(String.format("Can't set property %s of %s", new Object[]{var13_5.f(), var11_3.f()}));
                        }
                        case 9: {
                            z5.v((f0)f0.n0, (int)0, (ArrayList)var12_4);
                            var1_1 /* !! */  = n.d;
                            break block0;
                        }
                        case 7: 
                        case 8: {
                            z5.v((f0)f0.a0, (int)2, (ArrayList)var12_4);
                            var2_2 = var1_1 /* !! */ .u((n)var12_4.get(0));
                            var1_1 /* !! */  = var1_1 /* !! */ .u((n)var12_4.get(1));
                            if (var2_2 instanceof e && z5.F((n)var1_1 /* !! */ )) {
                                var1_1 /* !! */  = ((e)var2_2).p(var1_1 /* !! */ .i().intValue());
                                break block0;
                            }
                            if (var2_2 instanceof i) {
                                var1_1 /* !! */  = ((i)var2_2).b(var1_1 /* !! */ .f());
                                break block0;
                            }
                            if (!(var2_2 instanceof p)) ** GOTO lbl29
                            if ("length".equals(var1_1 /* !! */ .f())) {
                                var1_1 /* !! */  = new g(Double.valueOf(var2_2.f().length()));
                                break block0;
                            }
                            if (!z5.F((n)var1_1 /* !! */ ) || !(var1_1 /* !! */ .i() < (double)var2_2.f().length())) ** GOTO lbl29
                            var1_1 /* !! */  = new p(String.valueOf(var2_2.f().charAt(var1_1 /* !! */ .i().intValue())));
                            break block0;
                        }
                        case 6: {
                            z5.v((f0)f0.Y, (int)1, (ArrayList)var12_4);
                            var2_2 = var1_1 /* !! */ .u((n)var12_4.get(0));
                            if (var2_2 instanceof p) {
                                var1_1 /* !! */  = var1_1 /* !! */ .w(var2_2.f());
                                break block0;
                            }
                            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", new Object[]{var2_2.getClass().getCanonicalName()}));
                        }
                        case 5: {
                            z5.D((f0)f0.P, (int)1, (ArrayList)var12_4);
                            var2_2 = n.c;
                            var5_9 = var7_10;
                            while (true) {
                                if (var5_9 >= var12_4.size()) ** GOTO lbl56
                                var2_2 = var1_1 /* !! */ .u((n)var12_4.get(var5_9));
                                if (var2_2 instanceof h) break;
                                ++var5_9;
                            }
                            throw new IllegalStateException("ControlValue cannot be in an expression list");
                        }
                        case 4: {
                            if (var12_4.isEmpty()) {
                                var1_1 /* !! */  = new m();
                                break block0;
                            }
                            if (var12_4.size() % 2 != 0) ** GOTO lbl132
                            var11_3 = new m();
                            var5_9 = var6_7;
                            while (true) {
                                var2_2 = var11_3;
                                if (var5_9 >= var12_4.size() - 1) ** GOTO lbl56
                                var2_2 = var1_1 /* !! */ .u((n)var12_4.get(var5_9));
                                var13_5 = var1_1 /* !! */ .u((n)var12_4.get(var5_9 + 1));
                                if (var2_2 instanceof h || var13_5 instanceof h) break;
                                var11_3.n(var2_2.f(), (n)var13_5);
                                var5_9 += 2;
                            }
                            throw new IllegalStateException("Failed to evaluate map entry");
lbl132:
                            // 1 sources

                            throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", new Object[]{var12_4.size()}));
                        }
                        case 3: {
                            if (var12_4.isEmpty()) {
                                var1_1 /* !! */  = new e();
                                break block0;
                            }
                            var11_3 = new e();
                            var12_4 = var12_4.iterator();
                            var5_9 = var8_8;
                            while (true) {
                                var2_2 = var11_3;
                                if (!var12_4.hasNext()) ** GOTO lbl56
                                var2_2 = var1_1 /* !! */ .u((n)var12_4.next());
                                if (var2_2 instanceof h) break;
                                var11_3.u(var5_9, (n)var2_2);
                                ++var5_9;
                            }
                            throw new IllegalStateException("Failed to evaluate array element");
                        }
                        case 2: {
                            z5.D((f0)f0.H, (int)2, (ArrayList)var12_4);
                            if (var12_4.size() % 2 == 0) {
                                var5_9 = 0;
                                while (true) {
                                    if (var5_9 < var12_4.size() - 1) ** break;
                                    ** continue;
                                    var2_2 = var1_1 /* !! */ .u((n)var12_4.get(var5_9));
                                    if (!(var2_2 instanceof p)) break;
                                    var2_2 = var2_2.f();
                                    var1_1 /* !! */ .z((String)var2_2, var1_1 /* !! */ .u((n)var12_4.get(var5_9 + 1)));
                                    ((Map)var1_1 /* !! */ .d).put(var2_2, Boolean.TRUE);
                                    var5_9 += 2;
                                }
                                throw new IllegalArgumentException(String.format("Expected string for const name. got %s", new Object[]{var2_2.getClass().getCanonicalName()}));
                            }
                            throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", new Object[]{var12_4.size()}));
                        }
                        case 1: {
                            z5.v((f0)f0.w, (int)2, (ArrayList)var12_4);
                            var11_3 = var1_1 /* !! */ .u((n)var12_4.get(0));
                            if (var11_3 instanceof p) {
                                if (var1_1 /* !! */ .A(var11_3.f())) {
                                    var2_2 = var1_1 /* !! */ .u((n)var12_4.get(1));
                                    var1_1 /* !! */ .B(var11_3.f(), (n)var2_2);
                                    var1_1 /* !! */  = var2_2;
                                    break block0;
                                }
                                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", new Object[]{var11_3.f()}));
                            }
                            throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", new Object[]{var11_3.getClass().getCanonicalName()}));
                        }
                    }
                }
                case 6: {
                    if (var11_3 != null && !var11_3.isEmpty() && var1_1 /* !! */ .A((String)var11_3)) {
                        var2_2 = var1_1 /* !! */ .w((String)var11_3);
                        if (var2_2 instanceof j) {
                            var1_1 /* !! */  = ((j)var2_2).c(var1_1 /* !! */ , (List)var12_4);
                            break;
                        }
                        throw new IllegalArgumentException(String.format("Function %s is not defined", new Object[]{var11_3}));
                    }
                    throw new IllegalArgumentException(String.format("Command not found: %s", new Object[]{var11_3}));
                }
                case 5: {
                    switch (d0.a[z5.q((String)var11_3).ordinal()]) {
                        default: {
                            var13_5.a((String)var11_3);
                            throw null;
                        }
                        case 10: {
                            z5.v((f0)f0.w0, (int)2, (ArrayList)var12_4);
                            var11_3 = var1_1 /* !! */ .u((n)var12_4.get(0));
                            var2_2 = var1_1 /* !! */ .u((n)var12_4.get(1)).i() * -1.0;
                            var1_1 /* !! */  = var2_2;
                            if (var2_2 == null) {
                                var1_1 /* !! */  = Double.valueOf(NaN);
                            }
                            var3_11 = var11_3.i();
                            var1_1 /* !! */  = new g(Double.valueOf(var1_1 /* !! */ .doubleValue() + var3_11));
                            break block0;
                        }
                        case 8: 
                        case 9: {
                            z5.x((String)var11_3, (int)1, (List)var12_4);
                            var1_1 /* !! */  = var1_1 /* !! */ .u((n)var12_4.get(0));
                            break block0;
                        }
                        case 6: 
                        case 7: {
                            z5.x((String)var11_3, (int)2, (List)var12_4);
                            var2_2 = var1_1 /* !! */ .u((n)var12_4.get(0));
                            var1_1 /* !! */ .u((n)var12_4.get(1));
                            ** GOTO lbl56
                        }
                        case 5: {
                            z5.v((f0)f0.k0, (int)1, (ArrayList)var12_4);
                            var2_2 = new g(Double.valueOf(var1_1 /* !! */ .u((n)var12_4.get(0)).i() * -1.0));
                            ** GOTO lbl56
                        }
                        case 4: {
                            z5.v((f0)f0.j0, (int)2, (ArrayList)var12_4);
                            var1_1 /* !! */  = new g(Double.valueOf(var1_1 /* !! */ .u((n)var12_4.get(0)).i() * var1_1 /* !! */ .u((n)var12_4.get(1)).i()));
                            break block0;
                        }
                        case 3: {
                            z5.v((f0)f0.i0, (int)2, (ArrayList)var12_4);
                            var1_1 /* !! */  = new g(Double.valueOf(var1_1 /* !! */ .u((n)var12_4.get(0)).i() % var1_1 /* !! */ .u((n)var12_4.get(1)).i()));
                            break block0;
                        }
                        case 2: {
                            z5.v((f0)f0.N, (int)2, (ArrayList)var12_4);
                            var1_1 /* !! */  = new g(Double.valueOf(var1_1 /* !! */ .u((n)var12_4.get(0)).i() / var1_1 /* !! */ .u((n)var12_4.get(1)).i()));
                            break block0;
                        }
                        case 1: 
                    }
                    z5.v((f0)f0.t, (int)2, (ArrayList)var12_4);
                    var2_2 = var1_1 /* !! */ .u((n)var12_4.get(0));
                    var1_1 /* !! */  = var1_1 /* !! */ .u((n)var12_4.get(1));
                    if (!(var2_2 instanceof i || var2_2 instanceof p || var1_1 /* !! */  instanceof i || var1_1 /* !! */  instanceof p)) {
                        var3_12 = var2_2.i();
                        var1_1 /* !! */  = new g(Double.valueOf(var1_1 /* !! */ .i() + var3_12));
                        break;
                    }
                    var1_1 /* !! */  = new p(a2.a.n((String)var2_2.f(), (String)var1_1 /* !! */ .f()));
                    break;
                }
                case 4: {
                    switch (b0.a[z5.q((String)var11_3).ordinal()]) {
                        default: {
                            var13_5.a((String)var11_3);
                            throw null;
                        }
                        case 8: {
                            z5.v((f0)f0.C0, (int)4, (ArrayList)var12_4);
                            var13_5 = (n)var12_4.get(0);
                            var11_3 = (n)var12_4.get(1);
                            var2_2 = (n)var12_4.get(2);
                            var12_4 = var1_1 /* !! */ .u((n)var12_4.get(3));
                            if (var1_1 /* !! */ .u((n)var2_2).a().booleanValue() && (var2_2 = var1_1 /* !! */ .t((e)var12_4)) instanceof h) {
                                var2_2 = (h)var2_2;
                                if (!"break".equals(var2_2.t)) {
                                    if ("return".equals(var2_2.t)) {
                                        var1_1 /* !! */  = var2_2;
                                        break block0;
                                    } else {
                                        ** GOTO lbl-1000
                                    }
                                }
                            } else lbl-1000:
                            // 4 sources

                            {
                                while (var1_1 /* !! */ .u((n)var13_5).a().booleanValue()) {
                                    var2_2 = var1_1 /* !! */ .t((e)var12_4);
                                    if (var2_2 instanceof h) {
                                        var2_2 = (h)var2_2;
                                        if ("break".equals(var2_2.t)) break;
                                        if ("return".equals(var2_2.t)) {
                                            var1_1 /* !! */  = var2_2;
                                            break block0;
                                        }
                                    }
                                    var1_1 /* !! */ .u((n)var11_3);
                                }
                            }
lbl265:
                            // 5 sources

                            while (true) {
                                var1_1 /* !! */  = n.c;
                                break block0;
                                break;
                            }
                        }
                        case 7: {
                            z5.v((f0)f0.X, (int)3, (ArrayList)var12_4);
                            if (var12_4.get(0) instanceof p) {
                                var11_3 = ((n)var12_4.get(0)).f();
                                var2_2 = var1_1 /* !! */ .u((n)var12_4.get(1));
                                var12_4 = var1_1 /* !! */ .u((n)var12_4.get(2));
                                var11_3 = new r4((Object)var1_1 /* !! */ , 9, var11_3);
                                var1_1 /* !! */  = var12_4;
lbl276:
                                // 3 sources

                                while (true) {
                                    var1_1 /* !! */  = com.google.android.gms.internal.measurement.s.e((c0)var11_3, (n)var2_2, (n)var1_1 /* !! */ );
                                    break block0;
                                    break;
                                }
                            }
                            throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                        }
                        case 6: {
                            z5.v((f0)f0.W, (int)3, (ArrayList)var12_4);
                            if (!(var12_4.get(0) instanceof p)) ** GOTO lbl289
                            var11_3 = ((n)var12_4.get(0)).f();
                            var2_2 = var1_1 /* !! */ .u((n)var12_4.get(1));
                            var12_4 = var1_1 /* !! */ .u((n)var12_4.get(2));
                            var11_3 = new a0(var1_1 /* !! */ , (String)var11_3, 0);
                            var1_1 /* !! */  = var12_4;
                            ** GOTO lbl276
lbl289:
                            // 1 sources

                            throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                        }
                        case 5: {
                            z5.v((f0)f0.V, (int)3, (ArrayList)var12_4);
                            if (var12_4.get(0) instanceof p) {
                                var11_3 = ((n)var12_4.get(0)).f();
                                var2_2 = var1_1 /* !! */ .u((n)var12_4.get(1));
                                var12_4 = var1_1 /* !! */ .u((n)var12_4.get(2));
                                var11_3 = new a0(var1_1 /* !! */ , (String)var11_3, 1);
                                var1_1 /* !! */  = var12_4;
                                ** continue;
                            }
                            throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                        }
                        case 4: {
                            z5.v((f0)f0.U, (int)4, (ArrayList)var12_4);
                            var2_2 = var1_1 /* !! */ .u((n)var12_4.get(0));
                            if (!(var2_2 instanceof e)) ** GOTO lbl336
                            var13_5 = (e)var2_2;
                            var15_13 = (n)var12_4.get(1);
                            var14_14 = (n)var12_4.get(2);
                            var12_4 = var1_1 /* !! */ .u((n)var12_4.get(3));
                            var11_3 = var1_1 /* !! */ .x();
                            var5_9 = 0;
                            while (true) {
                                var2_2 = var11_3;
                                if (var5_9 >= var13_5.r()) break;
                                var2_2 = var13_5.p(var5_9).f();
                                var11_3.B((String)var2_2, var1_1 /* !! */ .w((String)var2_2));
                                ++var5_9;
                            }
                            while (true) {
                                if (!var1_1 /* !! */ .u(var15_13).a().booleanValue()) ** GOTO lbl265
                                var11_3 = var1_1 /* !! */ .t((e)var12_4);
                                if (var11_3 instanceof h) {
                                    var11_3 = (h)var11_3;
                                    if (!"break".equals(var11_3.t)) ** break;
                                    ** continue;
                                    if ("return".equals(var11_3.t)) {
                                        var1_1 /* !! */  = var11_3;
                                        break block0;
                                    }
                                }
                                var11_3 = var1_1 /* !! */ .x();
                                for (var5_9 = 0; var5_9 < var13_5.r(); ++var5_9) {
                                    var16_16 = var13_5.p(var5_9).f();
                                    var11_3.B(var16_16, var2_2.w(var16_16));
                                }
                                var11_3.u(var14_14);
                                var2_2 = var11_3;
                            }
lbl336:
                            // 1 sources

                            throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                        }
                        case 3: {
                            z5.v((f0)f0.T, (int)3, (ArrayList)var12_4);
                            if (var12_4.get(0) instanceof p) {
                                var11_3 = ((n)var12_4.get(0)).f();
                                var2_2 = var1_1 /* !! */ .u((n)var12_4.get(1));
                                var12_4 = var1_1 /* !! */ .u((n)var12_4.get(2));
                                var11_3 = new r4((Object)var1_1 /* !! */ , 9, var11_3);
                                var1_1 /* !! */  = var12_4;
lbl345:
                                // 3 sources

                                while (true) {
                                    var1_1 /* !! */  = com.google.android.gms.internal.measurement.s.b((c0)var11_3, (Iterator)var2_2.g(), (n)var1_1 /* !! */ );
                                    break block0;
                                    break;
                                }
                            }
                            throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                        }
                        case 2: {
                            z5.v((f0)f0.S, (int)3, (ArrayList)var12_4);
                            if (!(var12_4.get(0) instanceof p)) ** GOTO lbl359
                            var13_5 = ((n)var12_4.get(0)).f();
                            var2_2 = var1_1 /* !! */ .u((n)var12_4.get(1));
                            var11_3 = var1_1 /* !! */ .u((n)var12_4.get(2));
                            var12_4 = new a0(var1_1 /* !! */ , (String)var13_5, 0);
                            var1_1 /* !! */  = var11_3;
                            var11_3 = var12_4;
                            ** GOTO lbl345
lbl359:
                            // 1 sources

                            throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                        }
                        case 1: 
                    }
                    z5.v((f0)f0.R, (int)3, (ArrayList)var12_4);
                    if (var12_4.get(0) instanceof p) {
                        var11_3 = ((n)var12_4.get(0)).f();
                        var2_2 = var1_1 /* !! */ .u((n)var12_4.get(1));
                        var12_4 = var1_1 /* !! */ .u((n)var12_4.get(2));
                        var11_3 = new a0(var1_1 /* !! */ , (String)var11_3, 1);
                        var1_1 /* !! */  = var12_4;
                        ** continue;
                    }
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                case 3: {
                    var5_9 = z.a[z5.q((String)var11_3).ordinal()];
                    if (var5_9 == 1) ** GOTO lbl386
                    if (var5_9 == 2) ** GOTO lbl383
                    if (var5_9 != 3) ** GOTO lbl381
                    z5.v((f0)f0.o0, (int)2, (ArrayList)var12_4);
                    var2_2 = var1_1 /* !! */ .u((n)var12_4.get(0));
                    if (var2_2.a().booleanValue()) ** GOTO lbl56
                    while (true) {
                        var1_1 /* !! */  = var1_1 /* !! */ .u((n)var12_4.get(1));
                        break block0;
                        break;
                    }
lbl381:
                    // 1 sources

                    var13_5.a((String)var11_3);
                    throw null;
lbl383:
                    // 1 sources

                    z5.v((f0)f0.l0, (int)1, (ArrayList)var12_4);
                    var2_2 = new f(Boolean.valueOf(var1_1 /* !! */ .u((n)var12_4.get(0)).a() ^ true));
                    ** GOTO lbl56
lbl386:
                    // 1 sources

                    z5.v((f0)f0.u, (int)2, (ArrayList)var12_4);
                    if ((var2_2 = var1_1 /* !! */ .u((n)var12_4.get(0))).a().booleanValue()) ** continue;
                    ** GOTO lbl56
                }
                case 2: {
                    switch (y.a[z5.q((String)var11_3).ordinal()]) {
                        default: {
                            var13_5.a((String)var11_3);
                            throw null;
                        }
                        case 13: {
                            z5.v((f0)f0.y0, (int)3, (ArrayList)var12_4);
                            if (var1_1 /* !! */ .u((n)var12_4.get(0)).a().booleanValue()) {
                                var2_2 = var12_4.get(1);
lbl398:
                                // 2 sources

                                while (true) {
                                    var1_1 /* !! */  = var1_1 /* !! */ .u((n)var2_2);
                                    break block0;
                                    break;
                                }
                            }
                            var2_2 = var12_4.get(2);
                            ** continue;
                        }
                        case 12: {
                            z5.v((f0)f0.x0, (int)3, (ArrayList)var12_4);
                            var11_3 = var1_1 /* !! */ .u((n)var12_4.get(0));
                            var13_5 = var1_1 /* !! */ .u((n)var12_4.get(1));
                            var2_2 = var1_1 /* !! */ .u((n)var12_4.get(2));
                            if (!(var13_5 instanceof e)) ** GOTO lbl434
                            if (!(var2_2 instanceof e)) ** GOTO lbl433
                            var12_4 = (e)var13_5;
                            var13_5 = (e)var2_2;
                            var6_7 = 0;
                            for (var5_9 = 0; var5_9 < var12_4.r(); ++var5_9) {
                                if (var6_7 == 0 && !var11_3.equals(var1_1 /* !! */ .u(var12_4.p(var5_9)))) continue;
                                var2_2 = var1_1 /* !! */ .u(var13_5.p(var5_9));
                                if (!(var2_2 instanceof h)) ** GOTO lbl421
                                if (!((h)var2_2).t.equals("break")) {
                                    var1_1 /* !! */  = var2_2;
                                    break block0;
                                }
                                ** GOTO lbl430
lbl421:
                                // 1 sources

                                var6_7 = 1;
                            }
                            if (var12_4.r() + 1 == var13_5.r() && (var2_2 = var1_1 /* !! */ .u(var13_5.p(var12_4.r()))) instanceof h) {
                                var11_3 = ((h)var2_2).t;
                                var1_1 /* !! */  = var2_2;
                                if (var11_3.equals("return")) break block0;
                                if (var11_3.equals("continue")) {
                                    var1_1 /* !! */  = var2_2;
                                    break block0;
                                }
                            }
lbl430:
                            // 6 sources

                            while (true) {
                                var1_1 /* !! */  = n.c;
                                break block0;
                                break;
                            }
lbl433:
                            // 1 sources

                            throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
lbl434:
                            // 1 sources

                            throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                        }
                        case 11: {
                            if (var12_4.isEmpty()) {
                                var1_1 /* !! */  = n.g;
                                break block0;
                            }
                            z5.v((f0)f0.u0, (int)1, (ArrayList)var12_4);
                            var2_2 = new h("return", var1_1 /* !! */ .u((n)var12_4.get(0)));
                            ** GOTO lbl56
                        }
                        case 10: {
                            var1_1 /* !! */  = new e((List)var12_4);
                            break block0;
                        }
                        case 9: {
                            z5.D((f0)f0.f0, (int)2, (ArrayList)var12_4);
                            var14_15 = var1_1 /* !! */ .u((n)var12_4.get(0));
                            var13_5 = var1_1 /* !! */ .u((n)var12_4.get(1));
                            if (var12_4.size() > 2) {
                                var2_2 = var1_1 /* !! */ .u((n)var12_4.get(2));
                            }
                            var11_3 = n.c;
                            var2_2 = var14_15.a() != false ? var1_1 /* !! */ .t((e)var13_5) : (var2_2 != null ? var1_1 /* !! */ .t((e)var2_2) : var11_3);
                            var1_1 /* !! */  = var11_3;
                            if (!(var2_2 instanceof h)) break block0;
                            var1_1 /* !! */  = var2_2;
                            break block0;
                        }
                        case 8: {
                            var1_1 /* !! */  = com.google.android.gms.internal.measurement.s.c((h.h)var1_1 /* !! */ , (ArrayList)var12_4);
                            break block0;
                        }
                        case 7: {
                            z5.D((f0)f0.M, (int)2, (ArrayList)var12_4);
                            var11_3 = com.google.android.gms.internal.measurement.s.c((h.h)var1_1 /* !! */ , (ArrayList)var12_4);
                            var2_2 = var12_4 = var11_3.s;
                            if (var12_4 == null) {
                                var2_2 = "";
                            }
                            var1_1 /* !! */ .B((String)var2_2, (n)var11_3);
                            var2_2 = var11_3;
                            ** GOTO lbl56
                        }
                        case 6: {
                            z5.v((f0)f0.F, (int)0, (ArrayList)var12_4);
                            var1_1 /* !! */  = n.e;
                            break block0;
                        }
                        case 4: 
                        case 5: {
                            if (var12_4.isEmpty() || !((var2_2 = var1_1 /* !! */ .u((n)var12_4.get(0))) instanceof e)) ** continue;
                            var2_2 = (e)var2_2;
lbl476:
                            // 2 sources

                            while (true) {
                                var1_1 /* !! */  = var1_1 /* !! */ .t((e)var2_2);
                                break block0;
                                break;
                            }
                        }
                        case 3: {
                            z5.v((f0)f0.F, (int)0, (ArrayList)var12_4);
                            var1_1 /* !! */  = n.f;
                            break block0;
                        }
                        case 2: {
                            var1_1 /* !! */  = var1_1 /* !! */ .x();
                            var2_2 = new e((List)var12_4);
                            ** continue;
                        }
                        case 1: {
                            z5.v((f0)f0.v, (int)3, (ArrayList)var12_4);
                            var11_3 = var1_1 /* !! */ .u((n)var12_4.get(0));
                            var2_2 = var1_1 /* !! */ .u((n)var12_4.get(1)).f();
                            var12_4 = var1_1 /* !! */ .u((n)var12_4.get(2));
                            if (var12_4 instanceof e) {
                                if (!var2_2.isEmpty()) {
                                    var1_1 /* !! */  = var11_3.o((String)var2_2, var1_1 /* !! */ , ((e)var12_4).x());
                                    break block0;
                                }
                                throw new IllegalArgumentException("Function name for apply is undefined");
                            }
                            throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", new Object[]{var12_4.getClass().getCanonicalName()}));
                        }
                    }
                }
                case 1: {
                    z5.x((String)z5.q((String)var11_3).name(), (int)2, (List)var12_4);
                    var2_2 = var1_1 /* !! */ .u((n)var12_4.get(0));
                    var1_1 /* !! */  = var1_1 /* !! */ .u((n)var12_4.get(1));
                    block57 : switch (x.a[z5.q((String)var11_3).ordinal()]) {
                        default: {
                            var13_5.a((String)var11_3);
                            throw null;
                        }
                        case 8: {
                            var10_17 = com.google.android.gms.internal.measurement.s.d((n)var2_2, (n)var1_1 /* !! */ );
lbl508:
                            // 2 sources

                            while (true) {
                                var10_17 ^= true;
                                break block57;
                                break;
                            }
                        }
                        case 7: {
                            var10_17 = com.google.android.gms.internal.measurement.s.g((n)var2_2, (n)var1_1 /* !! */ );
                            break;
                        }
                        case 6: {
                            var10_17 = com.google.android.gms.internal.measurement.s.f((n)var2_2, (n)var1_1 /* !! */ );
                            break;
                        }
                        case 5: {
                            var10_17 = z5.z((n)var2_2, (n)var1_1 /* !! */ );
                            ** continue;
                        }
                        case 4: {
                            var10_17 = z5.z((n)var2_2, (n)var1_1 /* !! */ );
                            break;
                        }
                        case 3: {
                            var10_17 = com.google.android.gms.internal.measurement.s.g((n)var1_1 /* !! */ , (n)var2_2);
                            break;
                        }
                        case 2: {
                            var10_17 = com.google.android.gms.internal.measurement.s.f((n)var1_1 /* !! */ , (n)var2_2);
                            break;
                        }
                        case 1: {
                            var10_17 = com.google.android.gms.internal.measurement.s.d((n)var2_2, (n)var1_1 /* !! */ );
                        }
                    }
                    if (var10_17) {
                        var1_1 /* !! */  = n.h;
                        break;
                    }
                    var1_1 /* !! */  = n.i;
                    break;
                }
                case 0: {
                    switch (com.google.android.gms.internal.measurement.v.a[z5.q((String)var11_3).ordinal()]) {
                        default: {
                            var13_5.a((String)var11_3);
                            throw null;
                        }
                        case 7: {
                            z5.v((f0)f0.D, (int)2, (ArrayList)var12_4);
                            var5_9 = z5.B((double)var1_1 /* !! */ .u((n)var12_4.get(0)).i());
                            var1_1 /* !! */  = new g(Double.valueOf(z5.B((double)var1_1 /* !! */ .u((n)var12_4.get(1)).i()) ^ var5_9));
                            break block0;
                        }
                        case 6: {
                            z5.v((f0)f0.C, (int)2, (ArrayList)var12_4);
                            var1_1 /* !! */  = new g(Double.valueOf(((long)z5.B((double)var1_1 /* !! */ .u((n)var12_4.get(0)).i()) & 0xFFFFFFFFL) >>> (int)((long)z5.B((double)var1_1 /* !! */ .u((n)var12_4.get(1)).i()) & 31L)));
                            break block0;
                        }
                        case 5: {
                            z5.v((f0)f0.B, (int)2, (ArrayList)var12_4);
                            var1_1 /* !! */  = new g(Double.valueOf(z5.B((double)var1_1 /* !! */ .u((n)var12_4.get(0)).i()) >> (int)((long)z5.B((double)var1_1 /* !! */ .u((n)var12_4.get(1)).i()) & 31L)));
                            break block0;
                        }
                        case 4: {
                            z5.v((f0)f0.A, (int)2, (ArrayList)var12_4);
                            var5_9 = z5.B((double)var1_1 /* !! */ .u((n)var12_4.get(0)).i());
                            var1_1 /* !! */  = new g(Double.valueOf(z5.B((double)var1_1 /* !! */ .u((n)var12_4.get(1)).i()) | var5_9));
                            break block0;
                        }
                        case 3: {
                            z5.v((f0)f0.z, (int)1, (ArrayList)var12_4);
                            var2_2 = new g(Double.valueOf(~z5.B((double)var1_1 /* !! */ .u((n)var12_4.get(0)).i())));
                            ** continue;
                        }
                        case 2: {
                            z5.v((f0)f0.y, (int)2, (ArrayList)var12_4);
                            var1_1 /* !! */  = new g(Double.valueOf(z5.B((double)var1_1 /* !! */ .u((n)var12_4.get(0)).i()) << (int)((long)z5.B((double)var1_1 /* !! */ .u((n)var12_4.get(1)).i()) & 31L)));
                            break block0;
                        }
                        case 1: 
                    }
                    z5.v((f0)f0.x, (int)2, (ArrayList)var12_4);
                    var5_9 = z5.B((double)var1_1 /* !! */ .u((n)var12_4.get(0)).i());
                    var1_1 /* !! */  = new g(Double.valueOf(z5.B((double)var1_1 /* !! */ .u((n)var12_4.get(1)).i()) & var5_9));
                    break;
                }
            }
            return var1_1 /* !! */ ;
        }
        return var2_2;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object k() {
        Object object;
        Object object2;
        Object object3;
        k4 k42;
        String string;
        Object object4;
        block27: {
            object4 = (r4)this.t;
            string = (String)this.u;
            ContentResolver contentResolver = ((Context)((r4)object4).t).getContentResolver();
            k42 = (k4)h4.a;
            if (contentResolver == null) {
                k42.getClass();
                throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
            }
            synchronized (k42) {
                int n2;
                int n3;
                block24: {
                    block23: {
                        try {
                            object4 = k42.b;
                            n3 = 0;
                            if (object4 == null) {
                                k42.a.set(false);
                                object4 = new HashMap(16, 1.0f);
                                k42.b = object4;
                                k42.g = object4 = new Object();
                                object4 = g4.a;
                                object3 = new a3((Object)k42, 3);
                                contentResolver.registerContentObserver((Uri)object4, true, (ContentObserver)object3);
                            } else if (k42.a.getAndSet(false)) {
                                k42.b.clear();
                                k42.c.clear();
                                k42.d.clear();
                                k42.e.clear();
                                k42.f.clear();
                                object4 = new Object();
                                k42.g = object4;
                                k42.h = false;
                            }
                            object2 = k42.g;
                            boolean bl = k42.b.containsKey(string);
                            object = null;
                            object3 = null;
                            if (bl) {
                                object = (String)k42.b.get(string);
                                object4 = object3;
                                if (object == null) return object4;
                                object4 = object;
                                break block23;
                            }
                            object4 = k42.i;
                            n2 = ((String[])object4).length;
                            break block24;
                        }
                        catch (Throwable throwable) {}
                        throw throwable;
                    }
                    return object4;
                }
                while (n3 < n2) {
                    if (string.startsWith((String)object4[n3])) {
                        block25: {
                            object4 = object3;
                            if (k42.h) return object4;
                            object4 = k42.i;
                            k42.j.getClass();
                            object = q0.c((ContentResolver)contentResolver, (String[])object4);
                            if (((HashMap)object).isEmpty()) break block25;
                            object4 = ((HashMap)object).keySet();
                            object4.removeAll(k42.c.keySet());
                            object4.removeAll(k42.d.keySet());
                            object4.removeAll(k42.e.keySet());
                            object4.removeAll(k42.f.keySet());
                        }
                        if (!((HashMap)object).isEmpty()) {
                            if (k42.b.isEmpty()) {
                                k42.b = object;
                            } else {
                                k42.b.putAll(object);
                            }
                        }
                        k42.h = true;
                        break block26;
                    }
                    ++n3;
                }
            }
            try {
                k42.j.getClass();
                object4 = object3 = q0.b((ContentResolver)contentResolver, (String)string);
                if (object3 == null) break block27;
                object4 = object3;
                if (!((String)object3).equals(null)) break block27;
                object4 = null;
            }
            catch (m4 m42) {
                return object;
            }
        }
        synchronized (k42) {
            if (object2 == k42.g) {
                k42.b.put(string, object4);
            }
            // MONITOREXIT @DISABLED, blocks:[4, 7] lbl91 : MonitorExitStatement: MONITOREXIT : var7_8
            object3 = object;
            if (object4 == null) return object3;
            return object4;
        }
        {
            block26: {
                catch (m4 m43) {}
            }
            object4 = object3;
            if (!k42.b.containsKey(string)) return object4;
            object = (String)k42.b.get(string);
            object4 = object3;
            if (object == null) return object4;
            return object;
        }
        {
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public final void l(s s2) {
        Iterator iterator = s2.a.iterator();
        while (iterator.hasNext()) {
            String string = ((f0)iterator.next()).toString();
            ((Map)this.t).put(string, s2);
        }
    }

    public final void n() {
        ((r)this.t).d();
    }

    public final String toString() {
        switch (this.s) {
            default: {
                return super.toString();
            }
            case 6: 
        }
        StringBuilder stringBuilder = new StringBuilder("Bounds{lower=");
        stringBuilder.append((k2.c)this.t);
        stringBuilder.append(" upper=");
        stringBuilder.append((k2.c)this.u);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}
