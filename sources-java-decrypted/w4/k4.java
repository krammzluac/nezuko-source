package w4;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class k4 extends o4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f9939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9940d;

    public k4(o5 o5Var) {
        super(o5Var);
        this.f9939c = new n(this, b(), "google_app_measurement_local.db", 1);
    }

    public static long y(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return -1L;
            }
            long j5 = cursorQuery.getLong(0);
            cursorQuery.close();
            return j5;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final void A() {
        int iDelete;
        o();
        try {
            SQLiteDatabase sQLiteDatabaseC = C();
            if (sQLiteDatabaseC == null || (iDelete = sQLiteDatabaseC.delete("messages", null, null)) <= 0) {
                return;
            }
            e().f10090n.c(Integer.valueOf(iDelete), "Reset local analytics data. records");
        } catch (SQLiteException e9) {
            e().f10082f.c(e9, "Error resetting local analytics data. error");
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[PHI: r4
      0x0075: PHI (r4v4 int) = (r4v1 int), (r4v2 int), (r4v1 int) binds: [B:32:0x006c, B:35:0x0073, B:38:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean B() {
        o();
        if (this.f9940d || !b().getDatabasePath("google_app_measurement_local.db").exists()) {
            return false;
        }
        int i9 = 5;
        for (int i10 = 0; i10 < 5; i10++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseC = C();
                    if (sQLiteDatabaseC == null) {
                        this.f9940d = true;
                        if (sQLiteDatabaseC != null) {
                            sQLiteDatabaseC.close();
                        }
                        return false;
                    }
                    sQLiteDatabaseC.beginTransaction();
                    sQLiteDatabaseC.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                    sQLiteDatabaseC.setTransactionSuccessful();
                    sQLiteDatabaseC.endTransaction();
                    sQLiteDatabaseC.close();
                    return true;
                } catch (SQLiteFullException e9) {
                    e().f10082f.c(e9, "Error deleting app launch break from local database");
                    this.f9940d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            } catch (SQLiteDatabaseLockedException unused) {
                SystemClock.sleep(i9);
                i9 += 20;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteException e10) {
                if (0 != 0) {
                    try {
                        if (sQLiteDatabase.inTransaction()) {
                            sQLiteDatabase.endTransaction();
                        }
                    } catch (Throwable th) {
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                        throw th;
                    }
                }
                e().f10082f.c(e10, "Error deleting app launch break from local database");
                this.f9940d = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            }
        }
        e().f10085i.d("Error deleting app launch break from local database in reasonable time");
        return false;
    }

    public final SQLiteDatabase C() {
        if (this.f9940d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f9939c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f9940d = true;
        return null;
    }

    @Override // w4.o4
    public final boolean x() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f5 A[PHI: r6 r9
      0x00f5: PHI (r6v3 int) = (r6v1 int), (r6v4 int) binds: [B:73:0x010e, B:66:0x00f3] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r9v7 android.database.sqlite.SQLiteDatabase) = (r9v6 android.database.sqlite.SQLiteDatabase), (r9v8 android.database.sqlite.SQLiteDatabase) binds: [B:73:0x010e, B:66:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x0119  */
    /* JADX WARN: Code duplicated, block: B:79:0x011e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public final boolean z(int i9, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseC;
        ?? RawQuery;
        long j5;
        o();
        ?? r8 = 0;
        if (this.f9940d) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i9));
        contentValues.put("entry", bArr);
        int i10 = 0;
        int i11 = 5;
        for (int i12 = 5; i10 < i12; i12 = 5) {
            ?? r9 = 0;
             = 0;
            r9 = 0;
            ?? r10 = 0;
            r9 = 0;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                sQLiteDatabaseC = C();
                try {
                    if (sQLiteDatabaseC == null) {
                        this.f9940d = true;
                        if (sQLiteDatabaseC != null) {
                            sQLiteDatabaseC.close();
                        }
                        return r8;
                    }
                    sQLiteDatabaseC.beginTransaction();
                    RawQuery = sQLiteDatabaseC.rawQuery("select count(1) from messages", null);
                    if (RawQuery != 0) {
                        try {
                            if (RawQuery.moveToFirst()) {
                                j5 = RawQuery.getLong(r8);
                            } else {
                                j5 = 0;
                            }
                        } catch (SQLiteDatabaseLockedException unused) {
                            r10 = RawQuery;
                            SystemClock.sleep(i11);
                            i11 += 20;
                            if (r10 != 0) {
                                r10.close();
                            }
                            if (sQLiteDatabaseC != null) {
                                sQLiteDatabaseC.close();
                            }
                            i10++;
                            r8 = 0;
                        } catch (SQLiteFullException e9) {
                            e = e9;
                            r9 = RawQuery;
                            try {
                                e().f10082f.c(e, "Error writing entry; local database full");
                                this.f9940d = true;
                                if (r9 != 0) {
                                    r9.close();
                                }
                                if (sQLiteDatabaseC != null) {
                                    sQLiteDatabaseC.close();
                                }
                                i10++;
                                r8 = 0;
                            } catch (Throwable th) {
                                th = th;
                                if (r9 != 0) {
                                    r9.close();
                                }
                                if (sQLiteDatabaseC != null) {
                                    sQLiteDatabaseC.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e10) {
                            e = e10;
                            sQLiteDatabase = sQLiteDatabaseC;
                            RawQuery = RawQuery;
                            if (sQLiteDatabase != null) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteDatabaseC = sQLiteDatabase;
                                    r9 = RawQuery;
                                    if (r9 != 0) {
                                        r9.close();
                                    }
                                    if (sQLiteDatabaseC != null) {
                                        sQLiteDatabaseC.close();
                                    }
                                    throw th;
                                }
                            }
                            e().f10082f.c(e, "Error writing entry to local database");
                            this.f9940d = true;
                            if (RawQuery != 0) {
                                RawQuery.close();
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                            i10++;
                            r8 = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            r9 = RawQuery;
                            if (r9 != 0) {
                                r9.close();
                            }
                            if (sQLiteDatabaseC != null) {
                                sQLiteDatabaseC.close();
                            }
                            throw th;
                        }
                    } else {
                        j5 = 0;
                    }
                    if (j5 >= 100000) {
                        e().f10082f.d("Data loss, local db full");
                        long j9 = 100001 - j5;
                        String[] strArr = new String[1];
                        strArr[r8] = Long.toString(j9);
                        long jDelete = sQLiteDatabaseC.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", strArr);
                        if (jDelete != j9) {
                            e().f10082f.e("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j9), Long.valueOf(jDelete), Long.valueOf(j9 - jDelete));
                        }
                    }
                    sQLiteDatabaseC.insertOrThrow("messages", null, contentValues);
                    sQLiteDatabaseC.setTransactionSuccessful();
                    sQLiteDatabaseC.endTransaction();
                    if (RawQuery != 0) {
                        RawQuery.close();
                    }
                    sQLiteDatabaseC.close();
                    return true;
                } catch (SQLiteDatabaseLockedException unused2) {
                } catch (SQLiteFullException e11) {
                    e = e11;
                } catch (SQLiteException e12) {
                    e = e12;
                    RawQuery = 0;
                }
            } catch (SQLiteDatabaseLockedException unused3) {
                sQLiteDatabaseC = null;
            } catch (SQLiteFullException e13) {
                e = e13;
                sQLiteDatabaseC = null;
            } catch (SQLiteException e14) {
                e = e14;
                RawQuery = 0;
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabaseC = null;
                if (r9 != 0) {
                    r9.close();
                }
                if (sQLiteDatabaseC != null) {
                    sQLiteDatabaseC.close();
                }
                throw th;
            }
        }
        e().f10090n.d("Failed to write entry to local database");
        return false;
    }
}
