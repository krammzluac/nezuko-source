// [reconstructed] Original obfuscated name: y3.z
// [reconstructed] Recovered name: recovered.y3.GMSFirebasePRDownloaderDB (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `prdownloader.db`, `SELECT * FROM prdownloader WHERE id =`, `GmsClient`, `mServiceBroker is null`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.y3;

import android.app.ActivityManager;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.measurement.c7;
import com.google.android.gms.internal.measurement.h5;
import com.google.android.gms.internal.measurement.n4;
import com.google.android.gms.internal.measurement.n7;
import com.google.android.gms.internal.measurement.p5;
import com.google.android.gms.internal.measurement.s5;
import com.google.android.gms.internal.measurement.ua;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.behavior.SwipeDismissBehavior;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.button.MaterialButtonToggleGroup;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.sidesheet.SideSheetBehavior;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import r2.y0;
import w4.a6;
import w4.d5;
import w4.e5;
import w4.e6;
import w4.f7;
import w4.f8;
import w4.i5;
import w4.j7;
import w4.o5;
import w4.p4;
import w4.r4;
import w4.x4;
import w4.y5;
import w4.z5;

/* JADX INFO: loaded from: classes.dex */
public final class GMSFirebasePRDownloaderDB implements e4.b, f8, x4.c, x4.b, s2.w, d5.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10817s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f10818t;

    public /* synthetic */ GMSFirebasePRDownloaderDB() {
        this.f10817s = 14;
        this.f10818t = new CountDownLatch(1);
    }

    public static z l(String str) {
        w4.i iVar;
        EnumMap enumMap = new EnumMap(z5.class);
        if (str.length() < z5.values().length || str.charAt(0) != '1') {
            return new GMSFirebasePRDownloaderDB(7);
        }
        z5[] z5VarArrValues = z5.values();
        int length = z5VarArrValues.length;
        int i9 = 1;
        int i10 = 0;
        while (i10 < length) {
            z5 z5Var = z5VarArrValues[i10];
            int i11 = i9 + 1;
            char cCharAt = str.charAt(i9);
            w4.i[] iVarArrValues = w4.i.values();
            int length2 = iVarArrValues.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length2) {
                    iVar = w4.i.UNSET;
                    break;
                }
                iVar = iVarArrValues[i12];
                if (iVar.f9884s == cCharAt) {
                    break;
                }
                i12++;
            }
            enumMap.put(z5Var, iVar);
            i10++;
            i9 = i11;
        }
        return new GMSFirebasePRDownloaderDB(enumMap);
    }

    public static z x(String str) {
        return new GMSFirebasePRDownloaderDB(8, (TextUtils.isEmpty(str) || str.length() > 1) ? y5.f10369s : a6.c(str.charAt(0)));
    }

    public final void A(int i9, n7 n7Var, Object obj) {
        s5 s5Var = (s5) this.f10818t;
        c7 c7Var = (c7) obj;
        s5Var.F(i9, 2);
        s5Var.G(((h5) c7Var).a(n7Var));
        n7Var.e(c7Var, s5Var.f3138b);
    }

    public final void B(long j5) {
        ((j7) this.f10818t).o();
        if (((o5) ((j7) this.f10818t).f7062a).j()) {
            ((j7) this.f10818t).m().f10294q.b(j5);
            ((p4.b) ((j7) this.f10818t).g()).getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            p4 p4VarE = ((j7) this.f10818t).e();
            p4VarE.f10090n.c(Long.valueOf(jElapsedRealtime), "Session started, time");
            Long lValueOf = Long.valueOf(j5 / 1000);
            ((j7) this.f10818t).r().G("auto", "_sid", lValueOf, j5);
            x4 x4VarM = ((j7) this.f10818t).m();
            x4VarM.f10295r.b(lValueOf.longValue());
            ((j7) this.f10818t).m().f10290m.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", lValueOf.longValue());
            ((j7) this.f10818t).r().y(j5, bundle, "auto", "_s");
            String strF = ((j7) this.f10818t).m().f10300recovered.w.RoundedCornerShapeFactory();
            if (TextUtils.isEmpty(strF)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strF);
            ((j7) this.f10818t).r().y(j5, bundle2, "auto", "_ssr");
        }
    }

    public final void C(long j5, int i9) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 0);
        s5Var.D(j5);
    }

    public final void D(int i9, int i10) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 0);
        s5Var.E(i10);
    }

    public final void E(long j5, int i9) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 1);
        s5Var.A(j5);
    }

    public final void F(int i9, int i10) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 5);
        s5Var.C(i10);
    }

    public final void G(long j5, int i9) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 0);
        s5Var.D((j5 >> 63) ^ (j5 << 1));
    }

    public final void H(int i9, int i10) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 0);
        s5Var.G((i10 >> 31) ^ (i10 << 1));
    }

    public final void I(long j5, int i9) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 0);
        s5Var.D(j5);
    }

    public final void J(int i9, int i10) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 0);
        s5Var.G(i10);
    }

    @Override // w4.f8
    public final void a(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            ((o5) ((e6) this.f10818t).f7062a).getClass();
            throw new IllegalStateException("Unexpected call on client side");
        }
        e6 e6Var = (e6) this.f10818t;
        ((p4.b) e6Var.g()).getClass();
        e6Var.F("auto", str2, bundle, true, true, System.currentTimeMillis());
    }

    @Override // s2.w
    public final boolean b(View view) {
        if (!((SwipeDismissBehavior) this.f10818t).r(view)) {
            return false;
        }
        WeakHashMap weakHashMap = y0.f7923a;
        boolean z = r2.i0.d(view) == 1;
        int i9 = ((SwipeDismissBehavior) this.f10818t).f3272d;
        y0.j(view, (!(i9 == 0 && z) && (i9 != 1 || z)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        ((SwipeDismissBehavior) this.f10818t).getClass();
        return true;
    }

    @Override // e4.b
    public final void c(int i9, long j5, long j9) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("downloaded_bytes", Long.valueOf(j5));
            contentValues.put("last_modified_at", Long.valueOf(j9));
            ((SQLiteDatabase) this.f10818t).update("prdownloader", contentValues, "id = ? ", new String[]{String.valueOf(i9)});
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    @Override // e4.b
    public final void d(e4.c cVar) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(cVar.f4178a));
            contentValues.put("url", cVar.f4179b);
            contentValues.put("etag", cVar.f4180c);
            contentValues.put("dir_path", cVar.f4181d);
            contentValues.put("file_name", cVar.f4182e);
            contentValues.put("total_bytes", Long.valueOf(cVar.f4183f));
            contentValues.put("downloaded_bytes", Long.valueOf(cVar.f4184g));
            contentValues.put("last_modified_at", Long.valueOf(cVar.f4185h));
            ((SQLiteDatabase) this.f10818t).insert("prdownloader", null, contentValues);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final int e() {
        int iH = h();
        Object obj = this.f10818t;
        return Math.max(0, (iH - ((SideSheetBehavior) obj).f3427l) - ((SideSheetBehavior) obj).f3429n);
    }

    @Override // e4.b
    public final e4.c f(int i9) throws Throwable {
        e4.c cVar;
        Cursor cursor = null;
        cVar = null;
        e4.c cVar2 = null;
        cursor = null;
        try {
            try {
                Cursor cursorRawQuery = ((SQLiteDatabase) this.f10818t).rawQuery("SELECT * FROM prdownloader WHERE id = " + i9, null);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                cVar = new e4.c();
                                try {
                                    cVar.f4178a = i9;
                                    cVar.f4179b = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("url"));
                                    cVar.f4180c = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("etag"));
                                    cVar.f4181d = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("dir_path"));
                                    cVar.f4182e = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("file_name"));
                                    cVar.f4183f = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("total_bytes"));
                                    cVar.f4184g = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("downloaded_bytes"));
                                    cVar.f4185h = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("last_modified_at"));
                                    cVar2 = cVar;
                                } catch (Exception e9) {
                                    e = e9;
                                    cursor = cursorRawQuery;
                                    e.printStackTrace();
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return cVar;
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursorRawQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        cVar = null;
                    }
                }
                if (cursorRawQuery == null) {
                    return cVar2;
                }
                cursorRawQuery.close();
                return cVar2;
            } catch (Exception e11) {
                e = e11;
                cVar = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // e4.b
    public final List g(int i9) {
        ArrayList arrayList = new ArrayList();
        long j5 = ((long) (i9 * 86400)) * 1000;
        Cursor cursorRawQuery = null;
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() - j5;
                cursorRawQuery = ((SQLiteDatabase) this.f10818t).rawQuery("SELECT * FROM prdownloader WHERE last_modified_at <= " + jCurrentTimeMillis, null);
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    do {
                        e4.c cVar = new e4.c();
                        cVar.f4178a = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("id"));
                        cVar.f4179b = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("url"));
                        cVar.f4180c = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("etag"));
                        cVar.f4181d = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("dir_path"));
                        cVar.f4182e = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("file_name"));
                        cVar.f4183f = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("total_bytes"));
                        cVar.f4184g = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("downloaded_bytes"));
                        cVar.f4185h = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("last_modified_at"));
                        arrayList.add(cVar);
                    } while (cursorRawQuery.moveToNext());
                }
            } catch (Exception e9) {
                e9.printStackTrace();
            }
            return arrayList;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    public final int h() {
        return ((SideSheetBehavior) this.f10818t).f3428m;
    }

    public final void i(k4.b bVar) {
        if (bVar.f6076t != 0) {
            f7 f7Var = ((m4.c) this.f10818t).f6398o;
            if (f7Var != null) {
                f7Var.a(bVar);
                return;
            }
            return;
        }
        m4.c cVar = (m4.c) this.f10818t;
        cVar.getClass();
        Set setEmptySet = Collections.emptySet();
        Bundle bundle = new Bundle();
        int i9 = k4.d.f6082a;
        Scope[] scopeArr = m4.e.G;
        Bundle bundle2 = new Bundle();
        int i10 = cVar.f6399p;
        k4.c[] cVarArr = m4.e.H;
        m4.e eVar = new m4.e(6, i10, i9, null, null, scopeArr, bundle2, null, cVarArr, cVarArr, true, 0, false, null);
        eVar.f6413v = cVar.f6385b.getPackageName();
        eVar.f6416y = bundle;
        if (setEmptySet != null) {
            eVar.f6415x = (Scope[]) setEmptySet.toArray(new Scope[0]);
        }
        k4.c[] cVarArr2 = m4.c.f6383u;
        eVar.A = cVarArr2;
        eVar.B = cVarArr2;
        try {
            synchronized (cVar.f6390g) {
                try {
                    m4.k kVar = cVar.f6391h;
                    if (kVar != null) {
                        kVar.t(new m4.q(cVar, cVar.f6403t.get()), eVar);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e9) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e9);
            int i11 = cVar.f6403t.get();
            m4.p pVar = cVar.f6388e;
            pVaandroidx.compose.foundation.BorderStrokeendMessage(pVar.obtainMessage(6, i11, 3));
        } catch (RemoteException e10) {
            e = e10;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i12 = cVar.f6403t.get();
            m4.s sVar = new m4.s(cVar, 8, null, null);
            m4.p pVar2 = cVar.f6388e;
            pVar2.sendMessage(pVar2.obtainMessage(1, i12, -1, sVar));
        } catch (SecurityException e11) {
            throw e11;
        } catch (RuntimeException e12) {
            e = e12;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i13 = cVar.f6403t.get();
            m4.s sVar2 = new m4.s(cVar, 8, null, null);
            m4.p pVar3 = cVar.f6388e;
            pVar3.sendMessage(pVar3.obtainMessage(1, i13, -1, sVar2));
        }
    }

    public final int j() {
        switch (this.f10817s) {
            case 4:
                return 1;
            default:
                return ((p5) this.f10818t).o();
        }
    }

    public final Object k() {
        n4 n4Var = (n4) this.f10818t;
        Cursor cursorQuery = n4Var.f3051recovered.s.SyntheticGestureVelocityOffsetuery(n4Var.f3052t, n4.A, null, null, null);
        if (cursorQuery == null) {
            return Collections.emptyMap();
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.emptyMap();
            }
            Map bVar = count <= 256 ? new o.b(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                bVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return bVar;
        } finally {
            cursorQuery.close();
        }
    }

    public final void m(double d9, int i9) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.getClass();
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d9);
        s5Var.F(i9, 1);
        s5Var.A(jDoubleToRawLongBits);
    }

    public final void n(int i9, float f9) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.getClass();
        int iFloatToRawIntBits = Float.floatToRawIntBits(f9);
        s5Var.F(i9, 5);
        s5Var.C(iFloatToRawIntBits);
    }

    public final void o(int i9, int i10) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 0);
        s5Var.E(i10);
    }

    public final void p(int i9, p5 p5Var) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 2);
        s5Var.o(p5Var);
    }

    public final void q(int i9, n7 n7Var, Object obj) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 3);
        n7Var.e((c7) obj, s5Var.f3138b);
        s5Var.F(i9, 4);
    }

    public final void r(int i9, String str, List list, boolean z, boolean z8) {
        r4 r4Var;
        int[] iArr = i5.f9889a;
        if (i9 == 0) {
            throw null;
        }
        int i10 = iArr[i9 - 1];
        if (i10 == 1) {
            r4Var = ((e5) this.f10818t).e().f10089m;
        } else if (i10 == 2) {
            p4 p4VarE = ((e5) this.f10818t).e();
            if (z) {
                r4Var = p4VarE.f10083g;
            } else {
                r4Var = !z8 ? p4VarE.f10084h : p4VarE.f10082f;
            }
        } else if (i10 != 3) {
            r4Var = i10 != 4 ? ((e5) this.f10818t).e().f10088l : ((e5) this.f10818t).e().f10090n;
        } else {
            p4 p4VarE2 = ((e5) this.f10818t).e();
            if (z) {
                r4Var = p4VarE2.f10086j;
            } else {
                r4Var = !z8 ? p4VarE2.f10087k : p4VarE2.f10085i;
            }
        }
        int size = list.size();
        if (size == 1) {
            r4Var.c(list.get(0), str);
            return;
        }
        if (size == 2) {
            r4Var.b(list.get(0), list.get(1), str);
        } else if (size != 3) {
            r4Var.d(str);
        } else {
            r4Var.e(str, list.get(0), list.get(1), list.get(2));
        }
    }

    @Override // e4.b
    public final void remove(int i9) {
        try {
            ((SQLiteDatabase) this.f10818t).execSQL("DELETE FROM prdownloader WHERE id = " + i9);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void s(int i9, boolean z) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 0);
        s5Var.h(z ? (byte) 1 : (byte) 0);
    }

    public final void t(long j5, int i9) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 1);
        s5Var.A(j5);
    }

    public final String toString() {
        switch (this.f10817s) {
            case 7:
                StringBuilder sb = new StringBuilder("1");
                for (z5 z5Var : z5.values()) {
                    w4.i iVar = (w4.i) ((EnumMap) this.f10818t).get(z5Var);
                    if (iVar == null) {
                        iVar = w4.i.UNSET;
                    }
                    sb.append(iVar.f9884s);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    public final void u(z5 z5Var, int i9) {
        w4.i iVar = w4.i.UNSET;
        if (i9 == -30) {
            iVar = w4.i.TCF;
        } else if (i9 == -20) {
            iVar = w4.i.API;
        } else if (i9 == -10) {
            iVar = w4.i.MANIFEST;
        } else if (i9 == 0) {
            iVar = w4.i.API;
        } else if (i9 == 30) {
            iVar = w4.i.INITIALIZATION;
        }
        ((EnumMap) this.f10818t).put(z5Var, iVar);
    }

    public final void v(z5 z5Var, w4.i iVar) {
        ((EnumMap) this.f10818t).put(z5Var, iVar);
    }

    public final void w(boolean z, long j5) {
        ((j7) this.f10818t).o();
        ((j7) this.f10818t).y();
        if (((j7) this.f10818t).m().t(j5)) {
            ((j7) this.f10818t).m().f10290m.a(true);
            ua.a();
            if (((j7) this.f10818t).k().A(null, w4.y.f10344r0)) {
                ((j7) this.f10818t).p().A();
            }
        }
        ((j7) this.f10818t).m().f10294q.b(j5);
        if (((j7) this.f10818t).m().f10290m.b()) {
            B(j5);
        }
    }

    public final void y() {
        switch (this.f10817s) {
            case 12:
                ((j7) this.f10818t).o();
                x4 x4VarM = ((j7) this.f10818t).m();
                ((p4.b) ((j7) this.f10818t).g()).getClass();
                if (x4VarM.t(System.currentTimeMillis())) {
                    ((j7) this.f10818t).m().f10290m.a(true);
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    if (runningAppProcessInfo.importance == 100) {
                        ((j7) this.f10818t).e().f10090n.d("Detected application was in foreground");
                        ((p4.b) ((j7) this.f10818t).g()).getClass();
                        B(System.currentTimeMillis());
                    }
                }
                break;
            default:
                ((CountDownLatch) this.f10818t).await();
                break;
        }
    }

    public final void GMSFirebasePRDownloaderDB(int i9, int i10) {
        s5 s5Var = (s5) this.f10818t;
        s5Var.F(i9, 5);
        s5Var.C(i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GMSFirebasePRDownloaderDB(int i9) {
        this(TimeUnit.MINUTES);
        this.f10817s = i9;
        if (i9 == 13) {
            this.f10818t = new x4.h();
        } else if (i9 != 24) {
            this.f10818t = new EnumMap(z5.class);
        }
    }

    public /* synthetic */ GMSFirebasePRDownloaderDB(int i9, Object obj) {
        this.f10817s = i9;
        this.f10818t = obj;
    }

    public GMSFirebasePRDownloaderDB(Context context) {
        this.f10817s = 1;
        this.f10818t = new e4.a(context, "prdownloader.db", null, 1).getWritableDatabase();
    }

    public GMSFirebasePRDownloaderDB(s5 s5Var) {
        this.f10817s = 4;
        Charset charset = com.google.android.gms.internal.measurement.e6.f2811a;
        if (s5Var != null) {
            this.f10818t = s5Var;
            s5Var.f3138b = this;
            return;
        }
        throw new NullPointerException("output");
    }

    public GMSFirebasePRDownloaderDB(SwipeDismissBehavior swipeDismissBehavior) {
        this.f10817s = 21;
        swipeDismissBehavior.getClass();
        swipeDismissBehavior.f3274f = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        swipeDismissBehavior.f3275g = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        swipeDismissBehavior.f3272d = 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GMSFirebasePRDownloaderDB(MaterialButtonToggleGroup materialButtonToggleGroup) {
        this(16, materialButtonToggleGroup);
        this.f10817s = 16;
    }

    public GMSFirebasePRDownloaderDB(SideSheetBehavior sideSheetBehavior) {
        this.f10817s = 20;
        this.f10818t = sideSheetBehavior;
    }

    public GMSFirebasePRDownloaderDB(e8.m mVar) {
        this.f10817s = 24;
        this.f10818t = mVar;
    }

    public GMSFirebasePRDownloaderDB(EnumMap enumMap) {
        this.f10817s = 7;
        EnumMap enumMap2 = new EnumMap(z5.class);
        this.f10818t = enumMap2;
        enumMap2.putAll(enumMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GMSFirebasePRDownloaderDB(TimeUnit timeUnit) {
        this(new e8.m(d8.f.f4041h, timeUnit));
        this.f10817s = 24;
        recovered.v4.DiDalamnyaXLong.m(timeUnit, "timeUnit");
    }

    public GMSFirebasePRDownloaderDB(d5 d5Var) {
        this.f10817s = 9;
        recovered.q4.KBComposeRuntimeAndroidX.v(d5Var);
        this.f10818t = d5Var;
    }
}
