package androidx.fragment.app;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import android.view.View;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
import w4.o5;
import w4.p4;
import w4.u4;
import w4.x4;
import w4.z4;

/* JADX INFO: loaded from: classes.dex */
public final class z0 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1507s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1508t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f1509u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Object f1510v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Object f1511w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Object f1512x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Object f1513y;

    public /* synthetic */ z0(Object obj, int i9, Serializable serializable, Object obj2, Object obj3, Object obj4, int i10) {
        this.f1507s = i10;
        this.f1513y = obj;
        this.f1508t = i9;
        this.f1509u = serializable;
        this.f1510v = obj2;
        this.f1511w = obj3;
        this.f1512x = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p4 p4Var;
        char c9;
        switch (this.f1507s) {
            case 0:
                break;
            case 1:
                x4 x4Var = ((o5) ((p4) this.f1513y).f7062a).f10048h;
                o5.h(x4Var);
                if (!x4Var.f10264b) {
                    Log.println(6, ((p4) this.f1513y).E(), "Persisted config not initialized. Not logging error/warn");
                    return;
                }
                p4 p4Var2 = (p4) this.f1513y;
                if (p4Var2.f10079c == 0) {
                    w4.f fVarK = p4Var2.k();
                    if (fVarK.f9822e == null) {
                        synchronized (fVarK) {
                            try {
                                if (fVarK.f9822e == null) {
                                    ApplicationInfo applicationInfo = fVarK.b().getApplicationInfo();
                                    String strA = p4.c.a();
                                    if (applicationInfo != null) {
                                        String str = applicationInfo.processName;
                                        fVarK.f9822e = Boolean.valueOf(str != null && str.equals(strA));
                                    }
                                    if (fVarK.f9822e == null) {
                                        fVarK.f9822e = Boolean.TRUE;
                                        fVarK.e().f10082f.d("My process not in the list of running processes");
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (fVarK.f9822e.booleanValue()) {
                        p4Var = (p4) this.f1513y;
                        c9 = 'C';
                    } else {
                        p4Var = (p4) this.f1513y;
                        c9 = 'c';
                    }
                    p4Var.f10079c = c9;
                    break;
                }
                p4 p4Var3 = (p4) this.f1513y;
                if (p4Var3.f10080d < 0) {
                    p4Var3.f10080d = 87000L;
                }
                char cCharAt = "01VDIWEA?".charAt(this.f1508t);
                p4 p4Var4 = (p4) this.f1513y;
                char c10 = p4Var4.f10079c;
                long j5 = p4Var4.f10080d;
                String strT = p4.t(true, (String) this.f1509u, this.f1510v, this.f1511w, this.f1512x);
                StringBuilder sb = new StringBuilder("2");
                sb.append(cCharAt);
                sb.append(c10);
                sb.append(j5);
                String strQ = a2.a.q(sb, ":", strT);
                if (strQ.length() > 1024) {
                    strQ = ((String) this.f1509u).substring(0, 1024);
                }
                z4 z4Var = x4Var.f10283f;
                if (z4Var != null) {
                    x4 x4Var2 = (x4) z4Var.f10415e;
                    x4Var2.o();
                    if (((x4) z4Var.f10415e).x().getLong((String) z4Var.f10412b, 0L) == 0) {
                        z4Var.c();
                    }
                    if (strQ == null) {
                        strQ = "";
                    }
                    long j9 = x4Var2.x().getLong((String) z4Var.f10413c, 0L);
                    if (j9 <= 0) {
                        SharedPreferences.Editor editorEdit = x4Var2.x().edit();
                        editorEdit.putString((String) z4Var.f10414d, strQ);
                        editorEdit.putLong((String) z4Var.f10413c, 1L);
                        editorEdit.apply();
                        return;
                    }
                    long j10 = j9 + 1;
                    i = (x4Var2.n().D0().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j10 ? 1 : 0;
                    SharedPreferences.Editor editorEdit2 = x4Var2.x().edit();
                    if (i != 0) {
                        editorEdit2.putString((String) z4Var.f10414d, strQ);
                    }
                    editorEdit2.putLong((String) z4Var.f10413c, j10);
                    editorEdit2.apply();
                    return;
                }
                return;
            default:
                ((u4) this.f1509u).b((String) this.f1512x, this.f1508t, (Throwable) this.f1510v, (byte[]) this.f1511w, (Map) this.f1513y);
                return;
        }
        for (int i9 = 0; i9 < this.f1508t; i9++) {
            View view = (View) ((ArrayList) this.f1509u).get(i9);
            String str2 = (String) ((ArrayList) this.f1510v).get(i9);
            WeakHashMap weakHashMap = r2.y0.f7923a;
            r2.n0.v(view, str2);
            r2.n0.v((View) ((ArrayList) this.f1511w).get(i9), (String) ((ArrayList) this.f1512x).get(i9));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z0(String str, u4 u4Var, int i9, IOException iOException, byte[] bArr, Map map) {
        this(str, u4Var, i9, iOException, bArr, map, 0);
        this.f1507s = 2;
    }

    public z0(String str, u4 u4Var, int i9, IOException iOException, byte[] bArr, Map map, int i10) {
        this.f1507s = 2;
        q4.a.v(u4Var);
        this.f1509u = u4Var;
        this.f1508t = i9;
        this.f1510v = iOException;
        this.f1511w = bArr;
        this.f1512x = str;
        this.f1513y = map;
    }
}
