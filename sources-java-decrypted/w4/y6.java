package w4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.ext.SdkExtensions;
import com.google.android.gms.internal.measurement.ia;
import com.google.android.gms.internal.measurement.kb;
import com.google.android.gms.internal.measurement.lb;
import com.google.android.gms.internal.measurement.ua;
import com.google.android.gms.internal.measurement.x8;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class y6 extends o4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f7 f10374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i4 f10375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Boolean f10376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z6 f10377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.recyclerview.widget.c f10378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f10379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z6 f10380i;

    public y6(o5 o5Var) {
        super(o5Var);
        this.f10379h = new ArrayList();
        this.f10378g = new androidx.recyclerview.widget.c(o5Var.f10054n);
        this.f10374c = new f7(this);
        this.f10377f = new z6(this, o5Var, 0);
        this.f10380i = new z6(this, o5Var, 1);
    }

    public final void A(e eVar) {
        boolean z;
        o();
        v();
        k4 k4VarQ = q();
        k4VarQ.n();
        byte[] bArrD0 = g8.d0(eVar);
        if (bArrD0.length > 131072) {
            k4VarQ.e().f10083g.d("Conditional user property too long for local database. Sending directly to service");
            z = false;
        } else {
            z = k4VarQ.z(2, bArrD0);
        }
        y(new c7(this, K(true), z, new e(eVar), eVar));
    }

    /* JADX WARN: Code duplicated, block: B:129:0x020c A[Catch: all -> 0x00ea, TRY_ENTER, TryCatch #2 {all -> 0x00ea, blocks: (B:37:0x00ba, B:39:0x00c0, B:41:0x00ce, B:43:0x00e1, B:45:0x00e6, B:61:0x0116, B:62:0x0119, B:60:0x0112, B:65:0x011d, B:67:0x0131, B:74:0x0148, B:75:0x014c, B:76:0x014f, B:72:0x0142, B:79:0x0153, B:83:0x0169, B:97:0x018c, B:139:0x022f, B:129:0x020c, B:131:0x0212, B:132:0x0215, B:147:0x0245, B:98:0x0191, B:99:0x0194, B:95:0x0186, B:102:0x019a, B:103:0x01a2, B:104:0x01a6, B:106:0x01b7, B:108:0x01c5, B:110:0x01d1, B:115:0x01e2), top: B:194:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0223  */
    /* JADX WARN: Code duplicated, block: B:142:0x0236  */
    /* JADX WARN: Code duplicated, block: B:144:0x023b A[PHI: r10 r14 r18
      0x023b: PHI (r10v10 android.database.sqlite.SQLiteDatabase) = 
      (r10v7 android.database.sqlite.SQLiteDatabase)
      (r10v8 android.database.sqlite.SQLiteDatabase)
      (r10v11 android.database.sqlite.SQLiteDatabase)
     binds: [B:135:0x0226, B:150:0x0256, B:143:0x0239] A[DONT_GENERATE, DONT_INLINE]
      0x023b: PHI (r14v3 int) = (r14v1 int), (r14v1 int), (r14v4 int) binds: [B:135:0x0226, B:150:0x0256, B:143:0x0239] A[DONT_GENERATE, DONT_INLINE]
      0x023b: PHI (r18v9 int) = (r18v6 int), (r18v7 int), (r18v10 int) binds: [B:135:0x0226, B:150:0x0256, B:143:0x0239] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:149:0x0253  */
    /* JADX WARN: Code duplicated, block: B:154:0x0265  */
    /* JADX WARN: Code duplicated, block: B:156:0x026a  */
    /* JADX WARN: Code duplicated, block: B:231:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0259 A[SYNTHETIC] */
    public final void B(i4 i4Var, n4.a aVar, u7 u7Var) throws Throwable {
        ArrayList arrayList;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabaseC;
        Cursor cursorQuery;
        String str;
        String[] strArr;
        r4 r4Var;
        String str2;
        e eVarCreateFromParcel;
        d8 d8VarCreateFromParcel;
        int size;
        p4 p4VarE;
        String str3;
        o();
        v();
        int i9 = 100;
        int i10 = 0;
        int i11 = 100;
        int i12 = 0;
        while (i12 < 1001 && i11 == i9) {
            ArrayList arrayList2 = new ArrayList();
            k4 k4VarQ = q();
            k4VarQ.o();
            if (k4VarQ.f9940d) {
                i12 = i12;
                arrayList = null;
            } else {
                ArrayList arrayList3 = new ArrayList();
                if (k4VarQ.b().getDatabasePath("google_app_measurement_local.db").exists()) {
                    int i13 = 5;
                    int i14 = 0;
                    int i15 = 5;
                    while (true) {
                        if (i14 < i13) {
                            int i16 = 1;
                            try {
                                sQLiteDatabaseC = k4VarQ.C();
                                if (sQLiteDatabaseC == null) {
                                    try {
                                        try {
                                            k4VarQ.f9940d = true;
                                            if (sQLiteDatabaseC != null) {
                                                sQLiteDatabaseC.close();
                                            }
                                            i12 = i12;
                                            arrayList = null;
                                        } catch (SQLiteDatabaseLockedException unused) {
                                            cursorQuery = null;
                                            SystemClock.sleep(i15);
                                            i15 += 20;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseC != null) {
                                                sQLiteDatabaseC.close();
                                            }
                                            i14++;
                                            i12 = i12;
                                            i9 = 100;
                                            i10 = 0;
                                            i13 = 5;
                                        } catch (Throwable th) {
                                            th = th;
                                            sQLiteDatabase = sQLiteDatabaseC;
                                            cursor = null;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteFullException e9) {
                                        e = e9;
                                        i12 = i12;
                                        cursorQuery = null;
                                        k4VarQ.e().f10082f.c(e, "Error reading entries from local database");
                                        k4VarQ.f9940d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseC != null) {
                                            sQLiteDatabaseC.close();
                                        }
                                        i14++;
                                        i12 = i12;
                                        i9 = 100;
                                        i10 = 0;
                                        i13 = 5;
                                    } catch (SQLiteException e10) {
                                        e = e10;
                                        i12 = i12;
                                        cursorQuery = null;
                                        if (sQLiteDatabaseC != null && sQLiteDatabaseC.inTransaction()) {
                                            sQLiteDatabaseC.endTransaction();
                                        }
                                        k4VarQ.e().f10082f.c(e, "Error reading entries from local database");
                                        k4VarQ.f9940d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseC != null) {
                                            sQLiteDatabaseC.close();
                                        }
                                        i14++;
                                        i12 = i12;
                                        i9 = 100;
                                        i10 = 0;
                                        i13 = 5;
                                    }
                                } else {
                                    try {
                                        sQLiteDatabaseC.beginTransaction();
                                        long jY = k4.y(sQLiteDatabaseC);
                                        long j5 = -1;
                                        if (jY != -1) {
                                            String[] strArr2 = new String[1];
                                            strArr2[i10] = String.valueOf(jY);
                                            str = "rowid<?";
                                            strArr = strArr2;
                                        } else {
                                            str = null;
                                            strArr = null;
                                        }
                                        String[] strArr3 = new String[3];
                                        strArr3[i10] = "rowid";
                                        strArr3[1] = "type";
                                        int i17 = 2;
                                        strArr3[2] = "entry";
                                        cursorQuery = sQLiteDatabaseC.query("messages", strArr3, str, strArr, null, null, "rowid asc", Integer.toString(i9));
                                        while (cursorQuery.moveToNext()) {
                                            try {
                                                try {
                                                    j5 = cursorQuery.getLong(i10);
                                                    int i18 = cursorQuery.getInt(i16);
                                                    byte[] blob = cursorQuery.getBlob(i17);
                                                    if (i18 == 0) {
                                                        Parcel parcelObtain = Parcel.obtain();
                                                        try {
                                                            try {
                                                                parcelObtain.unmarshall(blob, i10, blob.length);
                                                                parcelObtain.setDataPosition(i10);
                                                                w wVarCreateFromParcel = w.CREATOR.createFromParcel(parcelObtain);
                                                                parcelObtain.recycle();
                                                                if (wVarCreateFromParcel != null) {
                                                                    arrayList3.add(wVarCreateFromParcel);
                                                                }
                                                            } catch (n4.b unused2) {
                                                                k4VarQ.e().f10082f.d("Failed to load event from local database");
                                                                parcelObtain.recycle();
                                                            }
                                                        } catch (Throwable th2) {
                                                            parcelObtain.recycle();
                                                            throw th2;
                                                        }
                                                    } else {
                                                        if (i18 == 1) {
                                                            Parcel parcelObtain2 = Parcel.obtain();
                                                            try {
                                                                try {
                                                                    parcelObtain2.unmarshall(blob, 0, blob.length);
                                                                    parcelObtain2.setDataPosition(0);
                                                                    d8VarCreateFromParcel = d8.CREATOR.createFromParcel(parcelObtain2);
                                                                    parcelObtain2.recycle();
                                                                } catch (n4.b unused3) {
                                                                    k4VarQ.e().f10082f.d("Failed to load user property from local database");
                                                                    parcelObtain2.recycle();
                                                                    d8VarCreateFromParcel = null;
                                                                }
                                                                if (d8VarCreateFromParcel != null) {
                                                                    arrayList3.add(d8VarCreateFromParcel);
                                                                }
                                                            } catch (Throwable th3) {
                                                                parcelObtain2.recycle();
                                                                throw th3;
                                                            }
                                                        } else {
                                                            i17 = 2;
                                                            if (i18 == 2) {
                                                                Parcel parcelObtain3 = Parcel.obtain();
                                                                try {
                                                                    i12 = i12;
                                                                    try {
                                                                        try {
                                                                            parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                            parcelObtain3.setDataPosition(0);
                                                                            eVarCreateFromParcel = e.CREATOR.createFromParcel(parcelObtain3);
                                                                            try {
                                                                                parcelObtain3.recycle();
                                                                                if (eVarCreateFromParcel != null) {
                                                                                    arrayList3.add(eVarCreateFromParcel);
                                                                                }
                                                                            } catch (SQLiteDatabaseLockedException unused4) {
                                                                                SystemClock.sleep(i15);
                                                                                i15 += 20;
                                                                                if (cursorQuery != null) {
                                                                                    cursorQuery.close();
                                                                                }
                                                                                if (sQLiteDatabaseC != null) {
                                                                                    sQLiteDatabaseC.close();
                                                                                }
                                                                                i14++;
                                                                                i12 = i12;
                                                                                i9 = 100;
                                                                                i10 = 0;
                                                                                i13 = 5;
                                                                            } catch (SQLiteFullException e11) {
                                                                                e = e11;
                                                                                k4VarQ.e().f10082f.c(e, "Error reading entries from local database");
                                                                                k4VarQ.f9940d = true;
                                                                                if (cursorQuery != null) {
                                                                                    cursorQuery.close();
                                                                                }
                                                                                if (sQLiteDatabaseC != null) {
                                                                                    sQLiteDatabaseC.close();
                                                                                }
                                                                                i14++;
                                                                                i12 = i12;
                                                                                i9 = 100;
                                                                                i10 = 0;
                                                                                i13 = 5;
                                                                            } catch (SQLiteException e12) {
                                                                                e = e12;
                                                                                if (sQLiteDatabaseC != null) {
                                                                                    sQLiteDatabaseC.endTransaction();
                                                                                }
                                                                                k4VarQ.e().f10082f.c(e, "Error reading entries from local database");
                                                                                k4VarQ.f9940d = true;
                                                                                if (cursorQuery != null) {
                                                                                    cursorQuery.close();
                                                                                }
                                                                                if (sQLiteDatabaseC != null) {
                                                                                    sQLiteDatabaseC.close();
                                                                                }
                                                                                i14++;
                                                                                i12 = i12;
                                                                                i9 = 100;
                                                                                i10 = 0;
                                                                                i13 = 5;
                                                                            }
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            parcelObtain3.recycle();
                                                                            throw th;
                                                                        }
                                                                    } catch (n4.b unused5) {
                                                                        k4VarQ.e().f10082f.d("Failed to load conditional user property from local database");
                                                                        parcelObtain3.recycle();
                                                                        eVarCreateFromParcel = null;
                                                                    }
                                                                } catch (n4.b unused6) {
                                                                    i12 = i12;
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    i12 = i12;
                                                                }
                                                            } else {
                                                                i12 = i12;
                                                                if (i18 == 3) {
                                                                    r4Var = k4VarQ.e().f10085i;
                                                                    str2 = "Skipping app launch break";
                                                                } else {
                                                                    r4Var = k4VarQ.e().f10082f;
                                                                    str2 = "Unknown record type in local database";
                                                                }
                                                                r4Var.d(str2);
                                                            }
                                                        }
                                                        i12 = i12;
                                                        i10 = 0;
                                                        i16 = 1;
                                                    }
                                                    i12 = i12;
                                                    i17 = 2;
                                                    i12 = i12;
                                                    i10 = 0;
                                                    i16 = 1;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    sQLiteDatabase = sQLiteDatabaseC;
                                                    cursor = cursorQuery;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    if (sQLiteDatabase != null) {
                                                        sQLiteDatabase.close();
                                                    }
                                                    throw th;
                                                }
                                            } catch (SQLiteDatabaseLockedException unused7) {
                                                i12 = i12;
                                            } catch (SQLiteFullException e13) {
                                                e = e13;
                                                i12 = i12;
                                            } catch (SQLiteException e14) {
                                                e = e14;
                                                i12 = i12;
                                            }
                                        }
                                        i12 = i12;
                                        String[] strArr4 = new String[1];
                                        try {
                                            strArr4[0] = Long.toString(j5);
                                            if (sQLiteDatabaseC.delete("messages", "rowid <= ?", strArr4) < arrayList3.size()) {
                                                k4VarQ.e().f10082f.d("Fewer entries removed from local database than expected");
                                            }
                                            sQLiteDatabaseC.setTransactionSuccessful();
                                            sQLiteDatabaseC.endTransaction();
                                            cursorQuery.close();
                                            sQLiteDatabaseC.close();
                                            arrayList = arrayList3;
                                        } catch (SQLiteDatabaseLockedException unused8) {
                                            SystemClock.sleep(i15);
                                            i15 += 20;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseC != null) {
                                                sQLiteDatabaseC.close();
                                            }
                                            i14++;
                                            i12 = i12;
                                            i9 = 100;
                                            i10 = 0;
                                            i13 = 5;
                                        } catch (SQLiteFullException e15) {
                                            e = e15;
                                            k4VarQ.e().f10082f.c(e, "Error reading entries from local database");
                                            k4VarQ.f9940d = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseC != null) {
                                                sQLiteDatabaseC.close();
                                            }
                                            i14++;
                                            i12 = i12;
                                            i9 = 100;
                                            i10 = 0;
                                            i13 = 5;
                                        } catch (SQLiteException e16) {
                                            e = e16;
                                            if (sQLiteDatabaseC != null) {
                                                sQLiteDatabaseC.endTransaction();
                                            }
                                            k4VarQ.e().f10082f.c(e, "Error reading entries from local database");
                                            k4VarQ.f9940d = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseC != null) {
                                                sQLiteDatabaseC.close();
                                            }
                                            i14++;
                                            i12 = i12;
                                            i9 = 100;
                                            i10 = 0;
                                            i13 = 5;
                                        }
                                    } catch (SQLiteFullException e17) {
                                        e = e17;
                                        cursorQuery = null;
                                        k4VarQ.e().f10082f.c(e, "Error reading entries from local database");
                                        k4VarQ.f9940d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseC != null) {
                                            sQLiteDatabaseC.close();
                                        }
                                        i14++;
                                        i12 = i12;
                                        i9 = 100;
                                        i10 = 0;
                                        i13 = 5;
                                    } catch (SQLiteException e18) {
                                        e = e18;
                                        cursorQuery = null;
                                        if (sQLiteDatabaseC != null) {
                                            sQLiteDatabaseC.endTransaction();
                                        }
                                        k4VarQ.e().f10082f.c(e, "Error reading entries from local database");
                                        k4VarQ.f9940d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseC != null) {
                                            sQLiteDatabaseC.close();
                                        }
                                        i14++;
                                        i12 = i12;
                                        i9 = 100;
                                        i10 = 0;
                                        i13 = 5;
                                    }
                                }
                            } catch (SQLiteDatabaseLockedException unused9) {
                                sQLiteDatabaseC = null;
                            } catch (SQLiteFullException e19) {
                                e = e19;
                                sQLiteDatabaseC = null;
                            } catch (SQLiteException e20) {
                                e = e20;
                                sQLiteDatabaseC = null;
                            } catch (Throwable th7) {
                                th = th7;
                                cursor = null;
                                sQLiteDatabase = null;
                            }
                        } else {
                            i12 = i12;
                            k4VarQ.e().f10085i.d("Failed to read events from database in reasonable time");
                            arrayList = null;
                        }
                        i14++;
                        i12 = i12;
                        i9 = 100;
                        i10 = 0;
                        i13 = 5;
                    }
                } else {
                    i12 = i12;
                    arrayList = arrayList3;
                }
            }
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                size = arrayList.size();
            } else {
                size = 0;
            }
            if (aVar != null && size < 100) {
                arrayList2.add(aVar);
            }
            int size2 = arrayList2.size();
            int i19 = 0;
            while (i19 < size2) {
                int i20 = i19 + 1;
                n4.a aVar2 = (n4.a) arrayList2.get(i19);
                if (aVar2 instanceof w) {
                    try {
                        i4Var.q((w) aVar2, u7Var);
                    } catch (RemoteException e21) {
                        e = e21;
                        p4VarE = e();
                        str3 = "Failed to send event to the service";
                        p4VarE.f10082f.c(e, str3);
                    }
                } else if (aVar2 instanceof d8) {
                    try {
                        i4Var.n((d8) aVar2, u7Var);
                    } catch (RemoteException e22) {
                        e = e22;
                        p4VarE = e();
                        str3 = "Failed to send user property to the service";
                        p4VarE.f10082f.c(e, str3);
                    }
                } else if (aVar2 instanceof e) {
                    try {
                        i4Var.e((e) aVar2, u7Var);
                    } catch (RemoteException e23) {
                        e = e23;
                        p4VarE = e();
                        str3 = "Failed to send conditional user property to the service";
                        p4VarE.f10082f.c(e, str3);
                    }
                } else {
                    e().f10082f.d("Discarding data. Unrecognized parcel type.");
                }
                i19 = i20;
            }
            i12++;
            i11 = size;
            i9 = 100;
            i10 = 0;
        }
    }

    public final void C(boolean z) {
        o();
        v();
        if (z) {
            q().A();
        }
        if (G()) {
            y(new a7(this, K(false), 3));
        }
    }

    public final void D() {
        o();
        v();
        if (F()) {
            return;
        }
        if (!H()) {
            if (k().E()) {
                return;
            }
            List<ResolveInfo> listQueryIntentServices = b().getPackageManager().queryIntentServices(new Intent().setClassName(b(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
            if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                e().f10082f.d("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
                return;
            }
            Intent intent = new Intent("com.google.android.gms.measurement.START");
            intent.setComponent(new ComponentName(b(), "com.google.android.gms.measurement.AppMeasurementService"));
            this.f10374c.b(intent);
            return;
        }
        f7 f7Var = this.f10374c;
        f7Var.f9833c.o();
        Context contextB = f7Var.f9833c.b();
        synchronized (f7Var) {
            try {
                if (f7Var.f9831a) {
                    f7Var.f9833c.e().f10090n.d("Connection attempt already in progress");
                } else if (f7Var.f9832b == null || !(f7Var.f9832b.d() || f7Var.f9832b.c())) {
                    f7Var.f9832b = new n4(contextB, Looper.getMainLooper(), f7Var, f7Var);
                    f7Var.f9833c.e().f10090n.d("Connecting to remote service");
                    f7Var.f9831a = true;
                    q4.a.v(f7Var.f9832b);
                    f7Var.f9832b.a();
                } else {
                    f7Var.f9833c.e().f10090n.d("Already awaiting connection attempt");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void E() {
        o();
        v();
        f7 f7Var = this.f10374c;
        if (f7Var.f9832b != null && (f7Var.f9832b.c() || f7Var.f9832b.d())) {
            n4 n4Var = f7Var.f9832b;
            n4Var.f6403t.incrementAndGet();
            synchronized (n4Var.f6394k) {
                try {
                    int size = n4Var.f6394k.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        ((m4.i) n4Var.f6394k.get(i9)).d();
                    }
                    n4Var.f6394k.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (n4Var.f6390g) {
                n4Var.f6391h = null;
            }
            n4Var.g(1, null);
        }
        f7Var.f9832b = null;
        try {
            o4.a.a().b(b(), this.f10374c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f10375d = null;
    }

    public final boolean F() {
        o();
        v();
        return this.f10375d != null;
    }

    public final boolean G() {
        o();
        v();
        return !H() || n().t0() >= ((Integer) y.f10336n0.a(null)).intValue();
    }

    public final boolean H() {
        r4 r4Var;
        String str;
        r4 r4Var2;
        String str2;
        o();
        v();
        if (this.f10376e == null) {
            o();
            v();
            x4 x4VarM = m();
            x4VarM.o();
            boolean z = false;
            Boolean boolValueOf = !x4VarM.x().contains("use_service") ? null : Boolean.valueOf(x4VarM.x().getBoolean("use_service", false));
            boolean z8 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                l4 l4VarP = p();
                l4VarP.v();
                if (l4VarP.f9970k == 1) {
                    z = true;
                } else {
                    e().f10090n.d("Checking service availability");
                    g8 g8VarN = n();
                    k4.d dVar = k4.d.f6083b;
                    Context contextB = g8VarN.b();
                    dVar.getClass();
                    int iA = k4.d.a(contextB, 12451000);
                    if (iA == 0) {
                        r4Var = e().f10090n;
                        str = "Service available";
                    } else if (iA != 1) {
                        if (iA != 2) {
                            if (iA == 3) {
                                r4Var2 = e().f10085i;
                                str2 = "Service disabled";
                            } else if (iA == 9) {
                                r4Var2 = e().f10085i;
                                str2 = "Service invalid";
                            } else if (iA != 18) {
                                e().f10085i.c(Integer.valueOf(iA), "Unexpected service status");
                            } else {
                                r4Var = e().f10085i;
                                str = "Service updating";
                            }
                            r4Var2.d(str2);
                        } else {
                            e().f10089m.d("Service container out of date");
                            if (n().t0() >= 17443) {
                                z = boolValueOf == null;
                            }
                        }
                        z8 = false;
                    } else {
                        e().f10090n.d("Service missing");
                    }
                    r4Var.d(str);
                    z = true;
                }
                if (!z && k().E()) {
                    e().f10082f.d("No way to upload. Consider using the full version of Analytics");
                } else if (z8) {
                    x4 x4VarM2 = m();
                    x4VarM2.o();
                    SharedPreferences.Editor editorEdit = x4VarM2.x().edit();
                    editorEdit.putBoolean("use_service", z);
                    editorEdit.apply();
                }
                z8 = z;
            }
            this.f10376e = Boolean.valueOf(z8);
        }
        return this.f10376e.booleanValue();
    }

    public final void I() {
        o();
        p4 p4VarE = e();
        ArrayList arrayList = this.f10379h;
        p4VarE.f10090n.c(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e9) {
                e().f10082f.c(e9, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.f10380i.a();
    }

    public final void J() {
        o();
        androidx.recyclerview.widget.c cVar = this.f10378g;
        ((p4.b) ((p4.a) cVar.f1706c)).getClass();
        cVar.f1705b = SystemClock.elapsedRealtime();
        this.f10377f.b(((Long) y.K.a(null)).longValue());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c8 A[Catch: NameNotFoundException -> 0x02cc, TRY_LEAVE, TryCatch #3 {NameNotFoundException -> 0x02cc, blocks: (B:98:0x02c2, B:100:0x02c8), top: B:136:0x02c2 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:108:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:110:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:113:0x0300  */
    /* JADX WARN: Code duplicated, block: B:115:0x0304  */
    /* JADX WARN: Code duplicated, block: B:118:0x0314  */
    /* JADX WARN: Code duplicated, block: B:119:0x031f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0337  */
    /* JADX WARN: Code duplicated, block: B:123:0x0348  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:67:0x0205  */
    /* JADX WARN: Code duplicated, block: B:68:0x020c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0228  */
    /* JADX WARN: Code duplicated, block: B:74:0x0248  */
    /* JADX WARN: Code duplicated, block: B:76:0x0251  */
    /* JADX WARN: Code duplicated, block: B:78:0x0267  */
    /* JADX WARN: Code duplicated, block: B:83:0x0276  */
    /* JADX WARN: Code duplicated, block: B:86:0x027c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0284  */
    /* JADX WARN: Code duplicated, block: B:91:0x0294  */
    /* JADX WARN: Code duplicated, block: B:92:0x0297  */
    /* JADX WARN: Code duplicated, block: B:95:0x02af  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final u7 K(boolean z) {
        String str;
        int i9;
        String str2;
        long j5;
        String str3;
        r4 r4Var;
        String str4;
        long jA;
        long j9;
        long jMin;
        Boolean boolZ;
        boolean z8;
        Boolean boolZ2;
        Boolean boolValueOf;
        List list;
        List list2;
        String str5;
        Boolean boolZ3;
        boolean zBooleanValue;
        g8 g8VarN;
        String strY;
        int i10;
        long j10;
        ApplicationInfo applicationInfo;
        f fVarK;
        h4 h4Var;
        int i11;
        long jV0;
        String strValueOf;
        int extensionVersion;
        long j11;
        l4 l4VarP = p();
        String strD = z ? e().D() : null;
        l4VarP.o();
        a6 a6VarZ = l4VarP.m().z();
        x8.a();
        if (l4VarP.k().A(null, y.L0)) {
            x4 x4VarM = l4VarP.m();
            x4VarM.o();
            str = q.c(x4VarM.x().getString("dma_consent_settings", null)).f10102b;
            i9 = a6VarZ.f9687b;
        } else {
            str = "";
            i9 = 100;
        }
        String strY2 = l4VarP.y();
        String strZ = l4VarP.z();
        l4VarP.v();
        String str6 = l4VarP.f9963d;
        l4VarP.v();
        long j12 = l4VarP.f9964e;
        l4VarP.v();
        q4.a.v(l4VarP.f9965f);
        String str7 = l4VarP.f9965f;
        l4VarP.v();
        l4VarP.o();
        long j13 = l4VarP.f9966g;
        Object obj = l4VarP.f7062a;
        if (j13 == 0) {
            g8 g8Var = ((o5) obj).f10052l;
            o5.h(g8Var);
            Context contextB = l4VarP.b();
            String packageName = l4VarP.b().getPackageName();
            g8Var.o();
            q4.a.v(contextB);
            q4.a.r(packageName);
            PackageManager packageManager = contextB.getPackageManager();
            MessageDigest messageDigestC0 = g8.C0();
            long jW = -1;
            if (messageDigestC0 == null) {
                g8Var.e().f10082f.d("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (g8Var.l0(contextB, packageName)) {
                            jW = 0;
                        } else {
                            Signature[] signatureArr = q4.b.a(contextB).b(64, g8Var.b().getPackageName()).signatures;
                            if (signatureArr == null || signatureArr.length <= 0) {
                                g8Var.e().f10085i.d("Could not get signatures");
                            } else {
                                jW = g8.w(messageDigestC0.digest(signatureArr[0].toByteArray()));
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e9) {
                        g8Var.e().f10082f.c(e9, "Package name not found");
                        j11 = 0;
                    }
                }
                j11 = 0;
                l4VarP.f9966g = j11;
            }
            j11 = jW;
            l4VarP.f9966g = j11;
        }
        long j14 = l4VarP.f9966g;
        o5 o5Var = (o5) obj;
        boolean zJ = o5Var.j();
        boolean z9 = !l4VarP.m().f10296s;
        l4VarP.o();
        if (o5Var.j()) {
            ((kb) lb.f3020t.get()).getClass();
            str2 = "";
            if (!l4VarP.k().A(null, y.f10330k0)) {
                try {
                    Class<?> clsLoadClass = l4VarP.b().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                    if (clsLoadClass != null) {
                        j5 = j14;
                        try {
                            Object objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, l4VarP.b());
                            if (objInvoke != null) {
                                try {
                                    str4 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(objInvoke, new Object[0]);
                                } catch (Exception unused) {
                                    str3 = "Failed to retrieve Firebase Instance Id";
                                    r4Var = l4VarP.e().f10087k;
                                    r4Var.d(str3);
                                    str4 = null;
                                }
                            }
                        } catch (Exception unused2) {
                            str3 = "Failed to obtain Firebase Analytics instance";
                            r4Var = l4VarP.e().f10086j;
                        }
                        x4 x4Var = o5Var.f10048h;
                        o5.h(x4Var);
                        jA = x4Var.f10284g.a();
                        String str8 = strD;
                        j9 = o5Var.H;
                        if (jA == 0) {
                            jMin = j9;
                        } else {
                            jMin = Math.min(j9, jA);
                        }
                        l4VarP.v();
                        int i12 = l4VarP.f9970k;
                        boolZ = l4VarP.k().z("google_analytics_adid_collection_enabled");
                        if (boolZ != null || boolZ.booleanValue()) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        x4 x4VarM2 = l4VarP.m();
                        x4VarM2.o();
                        boolean z10 = x4VarM2.x().getBoolean("deferred_analytics_collection", false);
                        l4VarP.v();
                        String str9 = l4VarP.f9972m;
                        boolZ2 = l4VarP.k().z("google_analytics_default_allow_ad_personalization_signals");
                        if (boolZ2 == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(!boolZ2.booleanValue());
                        }
                        long j15 = l4VarP.f9967h;
                        list = l4VarP.f9968i;
                        String strP = a6VarZ.p();
                        if (l4VarP.f9969j == null) {
                            l4VarP.f9969j = l4VarP.n().B0();
                        }
                        String str10 = l4VarP.f9969j;
                        ua.a();
                        if (l4VarP.k().A(null, y.f10344r0)) {
                            l4VarP.o();
                            if (l4VarP.f9974o != 0) {
                                ((p4.b) l4VarP.g()).getClass();
                                list2 = list;
                                long jCurrentTimeMillis = System.currentTimeMillis() - l4VarP.f9974o;
                                if (l4VarP.f9973n != null && jCurrentTimeMillis > 86400000 && l4VarP.f9975p == null) {
                                    l4VarP.A();
                                }
                            } else {
                                list2 = list;
                            }
                            if (l4VarP.f9973n == null) {
                                l4VarP.A();
                            }
                            str5 = l4VarP.f9973n;
                        } else {
                            list2 = list;
                            str5 = null;
                        }
                        boolZ3 = l4VarP.k().z("google_analytics_sgtm_upload_enabled");
                        if (boolZ3 == null) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = boolZ3.booleanValue();
                        }
                        g8VarN = l4VarP.n();
                        strY = l4VarP.y();
                        if (g8VarN.b().getPackageManager() == null) {
                            j10 = 0;
                        } else {
                            try {
                                try {
                                    applicationInfo = q4.b.a(g8VarN.b()).f4718a.getPackageManager().getApplicationInfo(strY, 0);
                                    if (applicationInfo != null) {
                                        i10 = applicationInfo.targetSdkVersion;
                                    } else {
                                        i10 = 0;
                                    }
                                } catch (PackageManager.NameNotFoundException unused3) {
                                    g8VarN.e().f10088l.c(strY, "PackageManager failed to find running app: app_id");
                                }
                            } catch (PackageManager.NameNotFoundException unused4) {
                            }
                            j10 = i10;
                        }
                        ia.a();
                        fVarK = l4VarP.k();
                        h4Var = y.F0;
                        if (fVarK.A(null, h4Var)) {
                            l4VarP.n();
                            if (Build.VERSION.SDK_INT >= 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
                                extensionVersion = 0;
                            } else {
                                extensionVersion = SdkExtensions.getExtensionVersion(1000000);
                            }
                            i11 = extensionVersion;
                        } else {
                            i11 = 0;
                        }
                        ia.a();
                        if (l4VarP.k().A(null, h4Var)) {
                            jV0 = l4VarP.n().v0();
                        } else {
                            jV0 = 0;
                        }
                        String str11 = l4VarP.k().f9820c;
                        com.google.android.gms.internal.measurement.g8.a();
                        if (l4VarP.k().A(null, y.Y0)) {
                            strValueOf = String.valueOf(a6.a(l4VarP.k().x("google_analytics_default_allow_ad_personalization_signals")));
                        } else {
                            strValueOf = str2;
                        }
                        return new u7(strY2, strZ, str6, j12, str7, 87000L, j5, str8, zJ, z9, str4, jMin, i12, z8, z10, str9, boolValueOf, j15, list2, strP, str10, str5, zBooleanValue, j10, i9, str, i11, jV0, str11, strValueOf);
                    }
                } catch (ClassNotFoundException unused5) {
                }
                str4 = null;
                x4 x4Var2 = o5Var.f10048h;
                o5.h(x4Var2);
                jA = x4Var2.f10284g.a();
                String str12 = strD;
                j9 = o5Var.H;
                if (jA == 0) {
                    jMin = j9;
                } else {
                    jMin = Math.min(j9, jA);
                }
                l4VarP.v();
                int i13 = l4VarP.f9970k;
                boolZ = l4VarP.k().z("google_analytics_adid_collection_enabled");
                if (boolZ != null) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                x4 x4VarM3 = l4VarP.m();
                x4VarM3.o();
                boolean z11 = x4VarM3.x().getBoolean("deferred_analytics_collection", false);
                l4VarP.v();
                String str13 = l4VarP.f9972m;
                boolZ2 = l4VarP.k().z("google_analytics_default_allow_ad_personalization_signals");
                if (boolZ2 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(!boolZ2.booleanValue());
                }
                long j16 = l4VarP.f9967h;
                list = l4VarP.f9968i;
                String strP2 = a6VarZ.p();
                if (l4VarP.f9969j == null) {
                    l4VarP.f9969j = l4VarP.n().B0();
                }
                String str14 = l4VarP.f9969j;
                ua.a();
                if (l4VarP.k().A(null, y.f10344r0)) {
                    l4VarP.o();
                    if (l4VarP.f9974o != 0) {
                        ((p4.b) l4VarP.g()).getClass();
                        list2 = list;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - l4VarP.f9974o;
                        if (l4VarP.f9973n != null) {
                            l4VarP.A();
                        }
                    } else {
                        list2 = list;
                    }
                    if (l4VarP.f9973n == null) {
                        l4VarP.A();
                    }
                    str5 = l4VarP.f9973n;
                } else {
                    list2 = list;
                    str5 = null;
                }
                boolZ3 = l4VarP.k().z("google_analytics_sgtm_upload_enabled");
                if (boolZ3 == null) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = boolZ3.booleanValue();
                }
                g8VarN = l4VarP.n();
                strY = l4VarP.y();
                if (g8VarN.b().getPackageManager() == null) {
                    j10 = 0;
                } else {
                    applicationInfo = q4.b.a(g8VarN.b()).f4718a.getPackageManager().getApplicationInfo(strY, 0);
                    if (applicationInfo != null) {
                        i10 = applicationInfo.targetSdkVersion;
                    } else {
                        i10 = 0;
                    }
                    j10 = i10;
                }
                ia.a();
                fVarK = l4VarP.k();
                h4Var = y.F0;
                if (fVarK.A(null, h4Var)) {
                    l4VarP.n();
                    if (Build.VERSION.SDK_INT >= 30) {
                        extensionVersion = 0;
                    } else {
                        extensionVersion = 0;
                    }
                    i11 = extensionVersion;
                } else {
                    i11 = 0;
                }
                ia.a();
                if (l4VarP.k().A(null, h4Var)) {
                    jV0 = l4VarP.n().v0();
                } else {
                    jV0 = 0;
                }
                String str15 = l4VarP.k().f9820c;
                com.google.android.gms.internal.measurement.g8.a();
                if (l4VarP.k().A(null, y.Y0)) {
                    strValueOf = String.valueOf(a6.a(l4VarP.k().x("google_analytics_default_allow_ad_personalization_signals")));
                } else {
                    strValueOf = str2;
                }
                return new u7(strY2, strZ, str6, j12, str7, 87000L, j5, str12, zJ, z9, str4, jMin, i13, z8, z11, str13, boolValueOf, j16, list2, strP2, str14, str5, zBooleanValue, j10, i9, str, i11, jV0, str15, strValueOf);
            }
            l4VarP.e().f10090n.d("Disabled IID for tests.");
        } else {
            str2 = "";
        }
        j5 = j14;
        str4 = null;
        x4 x4Var3 = o5Var.f10048h;
        o5.h(x4Var3);
        jA = x4Var3.f10284g.a();
        String str16 = strD;
        j9 = o5Var.H;
        if (jA == 0) {
            jMin = j9;
        } else {
            jMin = Math.min(j9, jA);
        }
        l4VarP.v();
        int i14 = l4VarP.f9970k;
        boolZ = l4VarP.k().z("google_analytics_adid_collection_enabled");
        if (boolZ != null) {
            z8 = true;
        } else {
            z8 = true;
        }
        x4 x4VarM4 = l4VarP.m();
        x4VarM4.o();
        boolean z12 = x4VarM4.x().getBoolean("deferred_analytics_collection", false);
        l4VarP.v();
        String str17 = l4VarP.f9972m;
        boolZ2 = l4VarP.k().z("google_analytics_default_allow_ad_personalization_signals");
        if (boolZ2 == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(!boolZ2.booleanValue());
        }
        long j17 = l4VarP.f9967h;
        list = l4VarP.f9968i;
        String strP3 = a6VarZ.p();
        if (l4VarP.f9969j == null) {
            l4VarP.f9969j = l4VarP.n().B0();
        }
        String str18 = l4VarP.f9969j;
        ua.a();
        if (l4VarP.k().A(null, y.f10344r0)) {
            l4VarP.o();
            if (l4VarP.f9974o != 0) {
                ((p4.b) l4VarP.g()).getClass();
                list2 = list;
                long jCurrentTimeMillis3 = System.currentTimeMillis() - l4VarP.f9974o;
                if (l4VarP.f9973n != null) {
                    l4VarP.A();
                }
            } else {
                list2 = list;
            }
            if (l4VarP.f9973n == null) {
                l4VarP.A();
            }
            str5 = l4VarP.f9973n;
        } else {
            list2 = list;
            str5 = null;
        }
        boolZ3 = l4VarP.k().z("google_analytics_sgtm_upload_enabled");
        if (boolZ3 == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = boolZ3.booleanValue();
        }
        g8VarN = l4VarP.n();
        strY = l4VarP.y();
        if (g8VarN.b().getPackageManager() == null) {
            j10 = 0;
        } else {
            applicationInfo = q4.b.a(g8VarN.b()).f4718a.getPackageManager().getApplicationInfo(strY, 0);
            if (applicationInfo != null) {
                i10 = applicationInfo.targetSdkVersion;
            } else {
                i10 = 0;
            }
            j10 = i10;
        }
        ia.a();
        fVarK = l4VarP.k();
        h4Var = y.F0;
        if (fVarK.A(null, h4Var)) {
            l4VarP.n();
            if (Build.VERSION.SDK_INT >= 30) {
                extensionVersion = 0;
            } else {
                extensionVersion = 0;
            }
            i11 = extensionVersion;
        } else {
            i11 = 0;
        }
        ia.a();
        if (l4VarP.k().A(null, h4Var)) {
            jV0 = l4VarP.n().v0();
        } else {
            jV0 = 0;
        }
        String str19 = l4VarP.k().f9820c;
        com.google.android.gms.internal.measurement.g8.a();
        if (l4VarP.k().A(null, y.Y0)) {
            strValueOf = String.valueOf(a6.a(l4VarP.k().x("google_analytics_default_allow_ad_personalization_signals")));
        } else {
            strValueOf = str2;
        }
        return new u7(strY2, strZ, str6, j12, str7, 87000L, j5, str16, zJ, z9, str4, jMin, i14, z8, z12, str17, boolValueOf, j17, list2, strP3, str18, str5, zBooleanValue, j10, i9, str, i11, jV0, str19, strValueOf);
    }

    @Override // w4.o4
    public final boolean x() {
        return false;
    }

    public final void y(Runnable runnable) {
        o();
        if (F()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f10379h;
        if (arrayList.size() >= 1000) {
            e().f10082f.d("Discarding data. Max runnable queue size reached");
            return;
        }
        arrayList.add(runnable);
        this.f10380i.b(60000L);
        D();
    }

    public final void z(AtomicReference atomicReference) {
        o();
        v();
        y(new o2.a((Object) this, (Object) atomicReference, (Object) K(false), 12));
    }
}
