package w4;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.b9;
import com.google.android.gms.internal.measurement.fb;
import com.google.android.gms.internal.measurement.ia;
import com.google.android.gms.internal.measurement.r8;
import com.google.android.gms.internal.measurement.ua;
import com.google.android.gms.internal.measurement.x8;
import com.google.android.gms.internal.measurement.y8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class l extends s7 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f9946f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f9947g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f9948h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f9949i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f9950j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f9951k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f9952l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f9953m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f9954n = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;"};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f9955o = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f9956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.recyclerview.widget.c f9957e;

    public l(y7 y7Var) {
        super(y7Var);
        this.f9957e = new androidx.recyclerview.widget.c(g());
        this.f9956d = new n(this, b(), "google_app_measurement.db", 0);
    }

    public static void I(ContentValues contentValues, Object obj) {
        q4.a.r("value");
        q4.a.v(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    public final Object A(Cursor cursor, int i9) {
        int type = cursor.getType(i9);
        if (type == 0) {
            e().f10082f.d("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i9));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i9));
        }
        if (type == 3) {
            return cursor.getString(i9);
        }
        if (type == 4) {
            e().f10082f.d("Loaded invalid blob type value, ignoring it");
            return null;
        }
        p4 p4VarE = e();
        p4VarE.f10082f.c(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r5v0, types: [long] */
    public final String B(long j5) throws Throwable {
        Cursor cursorRawQuery;
        o();
        s();
        ?? r8 = 0;
        try {
            try {
                cursorRawQuery = v().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf((long) j5)});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                    e().f10090n.d("No expired configs for apps with pending events");
                    cursorRawQuery.close();
                    return null;
                } catch (SQLiteException e9) {
                    e = e9;
                    e().f10082f.c(e, "Error selecting expired configs");
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r8 = j5;
                if (r8 != 0) {
                    r8.close();
                }
                throw th;
            }
        } catch (SQLiteException e10) {
            e = e10;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r8 != 0) {
                r8.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    public final String C(String str, String[] strArr, String str2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = v().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return str2;
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e9) {
                e().f10082f.b(str, e9, "Database error");
                throw e9;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    public final List D(int i9, int i10, String str) throws Throwable {
        r4 r4Var;
        String str2;
        q4 q4VarU;
        long jA;
        long jA2;
        o();
        s();
        int i11 = 1;
        q4.a.o(i9 > 0);
        q4.a.o(i10 > 0);
        q4.a.r(str);
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = v().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i9));
                try {
                    if (!cursorQuery.moveToFirst()) {
                        List listEmptyList = Collections.emptyList();
                        cursorQuery.close();
                        return listEmptyList;
                    }
                    ArrayList arrayList = new ArrayList();
                    int length = 0;
                    while (true) {
                        long j5 = cursorQuery.getLong(0);
                        try {
                            byte[] bArrC0 = p().c0(cursorQuery.getBlob(i11));
                            if (!arrayList.isEmpty() && bArrC0.length + length > i10) {
                                break;
                            }
                            try {
                                com.google.android.gms.internal.measurement.o3 o3Var = (com.google.android.gms.internal.measurement.o3) b8.B(com.google.android.gms.internal.measurement.p3.V1(), bArrC0);
                                x8.a();
                                if (k().A(null, y.P0) && !arrayList.isEmpty()) {
                                    com.google.android.gms.internal.measurement.p3 p3Var = (com.google.android.gms.internal.measurement.p3) ((Pair) arrayList.get(0)).first;
                                    com.google.android.gms.internal.measurement.p3 p3Var2 = (com.google.android.gms.internal.measurement.p3) o3Var.b();
                                    if (!p3Var.G().equals(p3Var2.G()) || !p3Var.F().equals(p3Var2.F()) || p3Var.V() != p3Var2.V() || !p3Var.H().equals(p3Var2.H())) {
                                        break;
                                    }
                                    Iterator it = p3Var.T().iterator();
                                    while (true) {
                                        jA = -1;
                                        if (!it.hasNext()) {
                                            jA2 = -1;
                                            break;
                                        }
                                        com.google.android.gms.internal.measurement.w3 w3Var = (com.google.android.gms.internal.measurement.w3) it.next();
                                        if ("_npa".equals(w3Var.E())) {
                                            jA2 = w3Var.A();
                                            break;
                                        }
                                    }
                                    for (com.google.android.gms.internal.measurement.w3 w3Var2 : p3Var2.T()) {
                                        if ("_npa".equals(w3Var2.E())) {
                                            jA = w3Var2.A();
                                            break;
                                        }
                                    }
                                    if (jA2 != jA) {
                                        break;
                                    }
                                }
                                if (!cursorQuery.isNull(2)) {
                                    int i12 = cursorQuery.getInt(2);
                                    o3Var.d();
                                    com.google.android.gms.internal.measurement.p3.u((com.google.android.gms.internal.measurement.p3) o3Var.f2757t, i12);
                                }
                                length += bArrC0.length;
                                arrayList.add(Pair.create((com.google.android.gms.internal.measurement.p3) o3Var.b(), Long.valueOf(j5)));
                            } catch (IOException e9) {
                                e = e9;
                                r4Var = e().f10082f;
                                str2 = "Failed to merge queued bundle. appId";
                                q4VarU = p4.u(str);
                                r4Var.b(q4VarU, e, str2);
                            }
                            if (!cursorQuery.moveToNext() || length > i10) {
                                break;
                            }
                            i11 = 1;
                        } catch (IOException e10) {
                            e = e10;
                            r4Var = e().f10082f;
                            str2 = "Failed to unzip queued bundle. appId";
                            q4VarU = p4.u(str);
                        }
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (SQLiteException e11) {
                    e = e11;
                    cursor = cursorQuery;
                    e().f10082f.b(p4.u(str), e, "Error querying bundles. appId");
                    List listEmptyList2 = Collections.emptyList();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return listEmptyList2;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e12) {
                e = e12;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final List E(String str, String str2, String str3) {
        q4.a.r(str);
        o();
        s();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3 + "*");
            sb.append(" and name glob ?");
        }
        return F(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x016d  */
    public final List F(String str, String[] strArr) throws Throwable {
        Cursor cursor;
        o();
        s();
        ArrayList arrayList = new ArrayList();
        try {
            int i9 = 0;
            int i10 = 5;
            Cursor cursorQuery = v().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
            try {
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string = cursorQuery.getString(i9);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objA = A(cursorQuery, 3);
                    boolean z = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(i10);
                    long j5 = cursorQuery.getLong(6);
                    b8 b8VarP = p();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<w> creator = w.CREATOR;
                    arrayList.add(new e(string, string2, new d8(string3, string2, cursorQuery.getLong(10), objA), cursorQuery.getLong(8), z, string4, (w) b8VarP.z(blob, creator), j5, (w) p().z(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (w) p().z(cursorQuery.getBlob(12), creator)));
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                    i10 = 5;
                    i9 = 0;
                }
                e().f10082f.c(1000, "Read more than the max allowed conditional properties, ignoring extra");
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e9) {
                e = e9;
                cursor = cursorQuery;
                try {
                    e().f10082f.c(e, "Error querying conditional user property value");
                    List listEmptyList = Collections.emptyList();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return listEmptyList;
                } catch (Throwable th) {
                    th = th;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e10) {
            e = e10;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    public final m G(long j5, String str, long j9, boolean z, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) throws Throwable {
        q4.a.r(str);
        o();
        s();
        String[] strArr = {str};
        m mVar = new m();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseV = v();
                try {
                    cursorQuery = sQLiteDatabaseV.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count"}, "app_id=?", new String[]{str}, null, null, null);
                    try {
                        if (!cursorQuery.moveToFirst()) {
                            e().f10085i.c(p4.u(str), "Not updating daily counts, app is not known. appId");
                            cursorQuery.close();
                            return mVar;
                        }
                        if (cursorQuery.getLong(0) == j5) {
                            mVar.f9991b = cursorQuery.getLong(1);
                            mVar.f9990a = cursorQuery.getLong(2);
                            mVar.f9992c = cursorQuery.getLong(3);
                            mVar.f9993d = cursorQuery.getLong(4);
                            mVar.f9994e = cursorQuery.getLong(5);
                            x8.a();
                            if (k().A(null, y.Q0)) {
                                mVar.f9995f = cursorQuery.getLong(6);
                            }
                        }
                        if (z) {
                            mVar.f9991b += j9;
                        }
                        if (z8) {
                            mVar.f9990a += j9;
                        }
                        if (z9) {
                            mVar.f9992c += j9;
                        }
                        if (z10) {
                            mVar.f9993d += j9;
                        }
                        if (z11) {
                            mVar.f9994e += j9;
                        }
                        x8.a();
                        f fVarK = k();
                        h4 h4Var = y.Q0;
                        if (fVarK.A(null, h4Var) && z12) {
                            mVar.f9995f += j9;
                        }
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("day", Long.valueOf(j5));
                        contentValues.put("daily_public_events_count", Long.valueOf(mVar.f9990a));
                        contentValues.put("daily_events_count", Long.valueOf(mVar.f9991b));
                        contentValues.put("daily_conversions_count", Long.valueOf(mVar.f9992c));
                        contentValues.put("daily_error_events_count", Long.valueOf(mVar.f9993d));
                        contentValues.put("daily_realtime_events_count", Long.valueOf(mVar.f9994e));
                        x8.a();
                        if (k().A(null, h4Var)) {
                            contentValues.put("daily_realtime_dcu_count", Long.valueOf(mVar.f9995f));
                        }
                        sQLiteDatabaseV.update("apps", contentValues, "app_id=?", strArr);
                        cursorQuery.close();
                        return mVar;
                    } catch (SQLiteException e9) {
                        e = e9;
                        e().f10082f.b(p4.u(str), e, "Error updating daily counts. appId");
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return mVar;
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    cursorQuery = null;
                } catch (Throwable th) {
                    th = th;
                    cursorQuery = null;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (SQLiteException e11) {
            e = e11;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void H(ContentValues contentValues) {
        try {
            SQLiteDatabase sQLiteDatabaseV = v();
            String asString = contentValues.getAsString("app_id");
            if (asString == null) {
                e().f10084h.c(p4.u("app_id"), "Value of the primary key is not set.");
            } else if (sQLiteDatabaseV.update("consent_settings", contentValues, "app_id = ?", new String[]{asString}) == 0 && sQLiteDatabaseV.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                e().f10082f.b(p4.u("consent_settings"), p4.u("app_id"), "Failed to insert/update table (got -1). key");
            }
        } catch (SQLiteException e9) {
            e().f10082f.e("Error storing into table. key", p4.u("consent_settings"), p4.u("app_id"), e9);
        }
    }

    public final void J(com.google.android.gms.internal.measurement.p3 p3Var, boolean z) {
        q4 q4VarU;
        r4 r4Var;
        String str;
        o();
        s();
        q4.a.r(p3Var.X1());
        if (!p3Var.p0()) {
            throw new IllegalStateException();
        }
        m0();
        ((p4.b) g()).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (p3Var.B1() < jCurrentTimeMillis - f.C() || p3Var.B1() > f.C() + jCurrentTimeMillis) {
            p4 p4VarE = e();
            p4VarE.f10085i.e("Storing bundle outside of the max uploading time span. appId, now, timestamp", p4.u(p3Var.X1()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(p3Var.B1()));
        }
        try {
            byte[] bArrZ = p().Z(p3Var.c());
            p4 p4VarE2 = e();
            p4VarE2.f10090n.c(Integer.valueOf(bArrZ.length), "Saving bundle, size");
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", p3Var.X1());
            contentValues.put("bundle_end_timestamp", Long.valueOf(p3Var.B1()));
            contentValues.put("data", bArrZ);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (p3Var.w0()) {
                contentValues.put("retry_count", Integer.valueOf(p3Var.Z0()));
            }
            try {
                if (v().insert("queue", null, contentValues) == -1) {
                    e().f10082f.c(p4.u(p3Var.X1()), "Failed to insert bundle (got -1). appId");
                }
            } catch (SQLiteException e9) {
                e = e9;
                p4 p4VarE3 = e();
                q4VarU = p4.u(p3Var.X1());
                r4Var = p4VarE3.f10082f;
                str = "Error storing bundle. appId";
                r4Var.b(q4VarU, e, str);
            }
        } catch (IOException e10) {
            e = e10;
            p4 p4VarE4 = e();
            q4VarU = p4.u(p3Var.X1());
            r4Var = p4VarE4.f10082f;
            str = "Data loss. Failed to serialize bundle. appId";
        }
    }

    public final void K(String str, Long l9, long j5, com.google.android.gms.internal.measurement.g3 g3Var) {
        o();
        s();
        q4.a.v(g3Var);
        q4.a.r(str);
        byte[] bArrC = g3Var.c();
        p4 p4VarE = e();
        p4VarE.f10090n.b(l().b(str), Integer.valueOf(bArrC.length), "Saving complex main event, appId, data size");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l9);
        contentValues.put("children_to_process", Long.valueOf(j5));
        contentValues.put("main_event", bArrC);
        try {
            if (v().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                e().f10082f.c(p4.u(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e9) {
            p4 p4VarE2 = e();
            p4VarE2.f10082f.b(p4.u(str), e9, "Error storing complex main event. appId");
        }
    }

    public final void L(String str, String str2) {
        q4.a.r(str);
        q4.a.r(str2);
        o();
        s();
        try {
            v().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e9) {
            p4 p4VarE = e();
            p4VarE.f10082f.e("Error deleting conditional property", p4.u(str), l().g(str2), e9);
        }
    }

    public final void M(String str, q qVar) {
        x8.a();
        if (k().A(null, y.M0)) {
            q4.a.v(str);
            q4.a.v(qVar);
            o();
            s();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("dma_consent_settings", qVar.f10102b);
            H(contentValues);
        }
    }

    public final void N(String str, q7 q7Var) {
        o();
        s();
        q4.a.r(str);
        ((p4.b) g()).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jC = jCurrentTimeMillis - f.C();
        long j5 = q7Var.f10114t;
        if (j5 < jC || j5 > f.C() + jCurrentTimeMillis) {
            p4 p4VarE = e();
            p4VarE.f10085i.e("Storing trigger URI outside of the max retention time span. appId, now, timestamp", p4.u(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(j5));
        }
        e().f10090n.d("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", q7Var.f10113s);
        contentValues.put("source", Integer.valueOf(q7Var.f10115u));
        contentValues.put("timestamp_millis", Long.valueOf(j5));
        try {
            if (v().insert("trigger_uris", null, contentValues) == -1) {
                e().f10082f.c(p4.u(str), "Failed to insert trigger URI (got -1). appId");
            }
        } catch (SQLiteException e9) {
            p4 p4VarE2 = e();
            p4VarE2.f10082f.b(p4.u(str), e9, "Error storing trigger URI. appId");
        }
    }

    public final void O(List list) {
        o();
        s();
        if (list.size() == 0) {
            throw new IllegalArgumentException("Given Integer is zero");
        }
        if (b().getDatabasePath("google_app_measurement.db").exists()) {
            String strO = a2.a.o("(", TextUtils.join(",", list), ")");
            if (X("SELECT COUNT(1) FROM queue WHERE rowid IN " + strO + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                e().f10085i.d("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                v().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + strO + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e9) {
                e().f10082f.c(e9, "Error incrementing retry count. error");
            }
        }
    }

    public final void P(v vVar) {
        q4.a.v(vVar);
        o();
        s();
        ContentValues contentValues = new ContentValues();
        String str = vVar.f10223a;
        contentValues.put("app_id", str);
        contentValues.put("name", vVar.f10224b);
        contentValues.put("lifetime_count", Long.valueOf(vVar.f10225c));
        contentValues.put("current_bundle_count", Long.valueOf(vVar.f10226d));
        contentValues.put("last_fire_timestamp", Long.valueOf(vVar.f10228f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(vVar.f10229g));
        contentValues.put("last_bundled_day", vVar.f10230h);
        contentValues.put("last_sampled_complex_event_id", vVar.f10231i);
        contentValues.put("last_sampling_rate", vVar.f10232j);
        contentValues.put("current_session_count", Long.valueOf(vVar.f10227e));
        Boolean bool = vVar.f10233k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (v().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                e().f10082f.c(p4.u(str), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e9) {
            e().f10082f.b(p4.u(str), e9, "Error storing event aggregates. appId");
        }
    }

    public final void Q(s3 s3Var) {
        o();
        s();
        String strD = s3Var.d();
        q4.a.v(strD);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strD);
        contentValues.put("app_instance_id", s3Var.e());
        contentValues.put("gmp_app_id", s3Var.h());
        o5 o5Var = s3Var.f10146a;
        j5 j5Var = o5Var.f10050j;
        o5.i(j5Var);
        j5Var.o();
        contentValues.put("resettable_device_id_hash", s3Var.f10150e);
        j5 j5Var2 = o5Var.f10050j;
        o5.i(j5Var2);
        j5Var2.o();
        contentValues.put("last_bundle_index", Long.valueOf(s3Var.f10152g));
        j5 j5Var3 = o5Var.f10050j;
        o5.i(j5Var3);
        j5Var3.o();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(s3Var.f10153h));
        j5 j5Var4 = o5Var.f10050j;
        o5.i(j5Var4);
        j5Var4.o();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(s3Var.f10154i));
        contentValues.put("app_version", s3Var.f());
        j5 j5Var5 = o5Var.f10050j;
        o5.i(j5Var5);
        j5Var5.o();
        contentValues.put("app_store", s3Var.f10157l);
        j5 j5Var6 = o5Var.f10050j;
        o5.i(j5Var6);
        j5Var6.o();
        contentValues.put("gmp_version", Long.valueOf(s3Var.f10158m));
        j5 j5Var7 = o5Var.f10050j;
        o5.i(j5Var7);
        j5Var7.o();
        contentValues.put("dev_cert_hash", Long.valueOf(s3Var.f10159n));
        j5 j5Var8 = o5Var.f10050j;
        o5.i(j5Var8);
        j5Var8.o();
        contentValues.put("measurement_enabled", Boolean.valueOf(s3Var.f10160o));
        j5 j5Var9 = o5Var.f10050j;
        o5.i(j5Var9);
        j5Var9.o();
        contentValues.put("day", Long.valueOf(s3Var.G));
        j5 j5Var10 = o5Var.f10050j;
        o5.i(j5Var10);
        j5Var10.o();
        contentValues.put("daily_public_events_count", Long.valueOf(s3Var.H));
        o5.i(j5Var10);
        j5Var10.o();
        contentValues.put("daily_events_count", Long.valueOf(s3Var.I));
        o5.i(j5Var10);
        j5Var10.o();
        contentValues.put("daily_conversions_count", Long.valueOf(s3Var.J));
        j5 j5Var11 = o5Var.f10050j;
        o5.i(j5Var11);
        j5Var11.o();
        contentValues.put("config_fetched_time", Long.valueOf(s3Var.O));
        j5 j5Var12 = o5Var.f10050j;
        o5.i(j5Var12);
        j5Var12.o();
        contentValues.put("failed_config_fetch_time", Long.valueOf(s3Var.P));
        contentValues.put("app_version_int", Long.valueOf(s3Var.v()));
        contentValues.put("firebase_instance_id", s3Var.g());
        o5.i(j5Var10);
        j5Var10.o();
        contentValues.put("daily_error_events_count", Long.valueOf(s3Var.K));
        o5.i(j5Var10);
        j5Var10.o();
        contentValues.put("daily_realtime_events_count", Long.valueOf(s3Var.L));
        o5.i(j5Var10);
        j5Var10.o();
        contentValues.put("health_monitor_sample", s3Var.M);
        j5 j5Var13 = o5Var.f10050j;
        o5.i(j5Var13);
        j5Var13.o();
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(s3Var.k()));
        contentValues.put("admob_app_id", s3Var.S());
        contentValues.put("dynamite_version", Long.valueOf(s3Var.K()));
        j5 j5Var14 = o5Var.f10050j;
        o5.i(j5Var14);
        j5Var14.o();
        contentValues.put("session_stitching_token", s3Var.f10166u);
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(s3Var.l()));
        j5 j5Var15 = o5Var.f10050j;
        o5.i(j5Var15);
        j5Var15.o();
        contentValues.put("target_os_version", Long.valueOf(s3Var.f10168w));
        j5 j5Var16 = o5Var.f10050j;
        o5.i(j5Var16);
        j5Var16.o();
        contentValues.put("session_stitching_token_hash", Long.valueOf(s3Var.f10169x));
        ia.a();
        if (k().A(strD, y.E0)) {
            j5 j5Var17 = o5Var.f10050j;
            o5.i(j5Var17);
            j5Var17.o();
            contentValues.put("ad_services_version", Integer.valueOf(s3Var.f10170y));
            j5 j5Var18 = o5Var.f10050j;
            o5.i(j5Var18);
            j5Var18.o();
            contentValues.put("attribution_eligibility_status", Long.valueOf(s3Var.A));
        }
        r8.a();
        if (k().A(strD, y.R0)) {
            j5 j5Var19 = o5Var.f10050j;
            o5.i(j5Var19);
            j5Var19.o();
            contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(s3Var.z));
        }
        x8.a();
        if (k().A(strD, y.M0)) {
            contentValues.put("npa_metadata_value", s3Var.R());
        }
        fb.a();
        if (k().A(strD, y.f10348t0)) {
            n();
            if (g8.s0(strD)) {
                j5 j5Var20 = o5Var.f10050j;
                o5.i(j5Var20);
                j5Var20.o();
                contentValues.put("bundle_delivery_index", Long.valueOf(s3Var.E));
            }
        }
        fb.a();
        if (k().A(strD, y.f10350u0)) {
            contentValues.put("sgtm_preview_key", s3Var.j());
        }
        x8.a();
        if (k().A(strD, y.Q0)) {
            o5.i(j5Var10);
            j5Var10.o();
            contentValues.put("dma_consent_state", Integer.valueOf(s3Var.C));
            o5.i(j5Var10);
            j5Var10.o();
            contentValues.put("daily_realtime_dcu_count", Integer.valueOf(s3Var.D));
        }
        com.google.android.gms.internal.measurement.g8.a();
        if (k().A(strD, y.X0)) {
            contentValues.put("serialized_npa_metadata", s3Var.i());
        }
        j5 j5Var21 = o5Var.f10050j;
        o5.i(j5Var21);
        j5Var21.o();
        ArrayList arrayList = s3Var.f10165t;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                e().f10085i.c(strD, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        ((b9) y8.f3232t.get()).getClass();
        if (k().A(null, y.f10338o0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        try {
            SQLiteDatabase sQLiteDatabaseV = v();
            if (sQLiteDatabaseV.update("apps", contentValues, "app_id = ?", new String[]{strD}) == 0 && sQLiteDatabaseV.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                e().f10082f.c(p4.u(strD), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e9) {
            e().f10082f.b(p4.u(strD), e9, "Error storing app. appId");
        }
    }

    public final boolean R(String str, int i9, com.google.android.gms.internal.measurement.w1 w1Var) {
        s();
        o();
        q4.a.r(str);
        q4.a.v(w1Var);
        if (w1Var.y().isEmpty()) {
            e().f10085i.e("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", p4.u(str), Integer.valueOf(i9), String.valueOf(w1Var.E() ? Integer.valueOf(w1Var.v()) : null));
            return false;
        }
        byte[] bArrC = w1Var.c();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i9));
        contentValues.put("filter_id", w1Var.E() ? Integer.valueOf(w1Var.v()) : null);
        contentValues.put("event_name", w1Var.y());
        contentValues.put("session_scoped", w1Var.F() ? Boolean.valueOf(w1Var.C()) : null);
        contentValues.put("data", bArrC);
        try {
            if (v().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            e().f10082f.c(p4.u(str), "Failed to insert event filter (got -1). appId");
            return true;
        } catch (SQLiteException e9) {
            e().f10082f.b(p4.u(str), e9, "Error storing event filter. appId");
            return false;
        }
    }

    public final boolean S(String str, int i9, com.google.android.gms.internal.measurement.d2 d2Var) {
        s();
        o();
        q4.a.r(str);
        q4.a.v(d2Var);
        if (d2Var.v().isEmpty()) {
            e().f10085i.e("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", p4.u(str), Integer.valueOf(i9), String.valueOf(d2Var.z() ? Integer.valueOf(d2Var.r()) : null));
            return false;
        }
        byte[] bArrC = d2Var.c();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i9));
        contentValues.put("filter_id", d2Var.z() ? Integer.valueOf(d2Var.r()) : null);
        contentValues.put("property_name", d2Var.v());
        contentValues.put("session_scoped", d2Var.A() ? Boolean.valueOf(d2Var.y()) : null);
        contentValues.put("data", bArrC);
        try {
            if (v().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            e().f10082f.c(p4.u(str), "Failed to insert property filter (got -1). appId");
            return false;
        } catch (SQLiteException e9) {
            e().f10082f.b(p4.u(str), e9, "Error storing property filter. appId");
            return false;
        }
    }

    public final boolean T(e eVar) {
        o();
        s();
        String str = eVar.f9771s;
        q4.a.v(str);
        if (f0(str, eVar.f9773u.f9765t) == null && X("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", eVar.f9772t);
        contentValues.put("name", eVar.f9773u.f9765t);
        Object objB = eVar.f9773u.b();
        q4.a.v(objB);
        I(contentValues, objB);
        contentValues.put("active", Boolean.valueOf(eVar.f9775w));
        contentValues.put("trigger_event_name", eVar.f9776x);
        contentValues.put("trigger_timeout", Long.valueOf(eVar.z));
        n();
        contentValues.put("timed_out_event", g8.d0(eVar.f9777y));
        contentValues.put("creation_timestamp", Long.valueOf(eVar.f9774v));
        n();
        contentValues.put("triggered_event", g8.d0(eVar.A));
        contentValues.put("triggered_timestamp", Long.valueOf(eVar.f9773u.f9766u));
        contentValues.put("time_to_live", Long.valueOf(eVar.B));
        n();
        contentValues.put("expired_event", g8.d0(eVar.C));
        try {
            if (v().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            e().f10082f.c(p4.u(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e9) {
            p4 p4VarE = e();
            p4VarE.f10082f.b(p4.u(str), e9, "Error storing conditional user property");
            return true;
        }
    }

    public final boolean U(r rVar, long j5, boolean z) {
        o();
        s();
        String str = rVar.f10116a;
        q4.a.r(str);
        b8 b8VarP = p();
        com.google.android.gms.internal.measurement.f3 f3VarE = com.google.android.gms.internal.measurement.g3.E();
        f3VarE.d();
        com.google.android.gms.internal.measurement.g3.B(rVar.f10120e, (com.google.android.gms.internal.measurement.g3) f3VarE.f2757t);
        u uVar = rVar.f10121f;
        uVar.getClass();
        Bundle bundle = uVar.f10204s;
        for (String str2 : bundle.keySet()) {
            com.google.android.gms.internal.measurement.j3 j3VarF = com.google.android.gms.internal.measurement.k3.F();
            j3VarF.g(str2);
            Object obj = bundle.get(str2);
            q4.a.v(obj);
            b8VarP.O(j3VarF, obj);
            f3VarE.f(j3VarF);
        }
        byte[] bArrC = ((com.google.android.gms.internal.measurement.g3) f3VarE.b()).c();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("name", rVar.f10117b);
        contentValues.put("timestamp", Long.valueOf(rVar.f10119d));
        contentValues.put("metadata_fingerprint", Long.valueOf(j5));
        contentValues.put("data", bArrC);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            if (v().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            e().f10082f.c(p4.u(str), "Failed to insert raw event (got -1). appId");
            return false;
        } catch (SQLiteException e9) {
            p4 p4VarE = e();
            p4VarE.f10082f.b(p4.u(str), e9, "Error storing raw event. appId");
            return false;
        }
    }

    public final boolean V(e8 e8Var) {
        o();
        s();
        String str = e8Var.f9814a;
        String str2 = e8Var.f9816c;
        e8 e8VarF0 = f0(str, str2);
        String str3 = e8Var.f9815b;
        if (e8VarF0 == null) {
            if (g8.w0(str2)) {
                if (X("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= Math.max(Math.min(k().t(str, y.H), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str2) && X("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, str3}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", str3);
        contentValues.put("name", str2);
        contentValues.put("set_timestamp", Long.valueOf(e8Var.f9817d));
        I(contentValues, e8Var.f9818e);
        try {
            if (v().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            e().f10082f.c(p4.u(str), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e9) {
            e().f10082f.b(p4.u(str), e9, "Error storing user property. appId");
            return true;
        }
    }

    public final long W(String str) throws Throwable {
        q4.a.r(str);
        q4.a.r("first_open_count");
        o();
        s();
        SQLiteDatabase sQLiteDatabaseV = v();
        sQLiteDatabaseV.beginTransaction();
        long j5 = 0;
        try {
            try {
                try {
                    long jZ = z("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                    if (jZ == -1) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("app_id", str);
                        contentValues.put("first_open_count", (Integer) 0);
                        contentValues.put("previous_install_count", (Integer) 0);
                        if (sQLiteDatabaseV.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                            e().f10082f.b(p4.u(str), "first_open_count", "Failed to insert column (got -1). appId");
                            sQLiteDatabaseV.endTransaction();
                            return -1L;
                        }
                        jZ = 0;
                        e().f10082f.e("Error inserting column. appId", p4.u(str), "first_open_count", e);
                        sQLiteDatabaseV.endTransaction();
                        return j5;
                    }
                    try {
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("app_id", str);
                        contentValues2.put("first_open_count", Long.valueOf(1 + jZ));
                        if (sQLiteDatabaseV.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                            e().f10082f.b(p4.u(str), "first_open_count", "Failed to update column (got 0). appId");
                            sQLiteDatabaseV.endTransaction();
                            return -1L;
                        }
                        sQLiteDatabaseV.setTransactionSuccessful();
                        sQLiteDatabaseV.endTransaction();
                        return jZ;
                    } catch (SQLiteException e9) {
                        e = e9;
                        j5 = jZ;
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                }
            } catch (Throwable th) {
                th = th;
                sQLiteDatabaseV.endTransaction();
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabaseV.endTransaction();
            throw th;
        }
    }

    public final long X(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = v().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j5 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j5;
            } catch (SQLiteException e9) {
                e().f10082f.b(str, e9, "Database error");
                throw e9;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x013e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0144  */
    public final List Y(String str, String str2, String str3) throws Throwable {
        String str4;
        q4.a.r(str);
        o();
        s();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                int i9 = 3;
                ArrayList arrayList2 = new ArrayList(3);
                try {
                    arrayList2.add(str);
                    StringBuilder sb = new StringBuilder("app_id=?");
                    if (TextUtils.isEmpty(str2)) {
                        str4 = str2;
                    } else {
                        str4 = str2;
                        try {
                            arrayList2.add(str4);
                            sb.append(" and origin=?");
                        } catch (SQLiteException e9) {
                            e = e9;
                            e().f10082f.e("(2)Error querying user properties", p4.u(str), str4, e);
                            List listEmptyList = Collections.emptyList();
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return listEmptyList;
                        }
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        arrayList2.add(str3 + "*");
                        sb.append(" and name glob ?");
                    }
                    int i10 = 0;
                    int i11 = 1;
                    int i12 = 2;
                    cursorQuery = v().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, sb.toString(), (String[]) arrayList2.toArray(new String[arrayList2.size()]), null, null, "rowid", "1001");
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                    while (arrayList.size() < 1000) {
                        String string = cursorQuery.getString(i10);
                        long j5 = cursorQuery.getLong(i11);
                        try {
                            try {
                                Object objA = A(cursorQuery, i12);
                                String string2 = cursorQuery.getString(i9);
                                if (objA == null) {
                                    try {
                                        e().f10082f.e("(2)Read invalid user property value, ignoring it", p4.u(str), string2, str3);
                                    } catch (SQLiteException e10) {
                                        e = e10;
                                        str4 = string2;
                                        e().f10082f.e("(2)Error querying user properties", p4.u(str), str4, e);
                                        List listEmptyList2 = Collections.emptyList();
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        return listEmptyList2;
                                    }
                                } else {
                                    try {
                                        arrayList.add(new e8(str, string2, string, j5, objA));
                                    } catch (SQLiteException e11) {
                                        e = e11;
                                        string2 = string2;
                                        str4 = string2;
                                        e().f10082f.e("(2)Error querying user properties", p4.u(str), str4, e);
                                        List listEmptyList3 = Collections.emptyList();
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        return listEmptyList3;
                                    }
                                }
                                try {
                                    if (!cursorQuery.moveToNext()) {
                                        cursorQuery.close();
                                        return arrayList;
                                    }
                                    str4 = string2;
                                    i9 = 3;
                                    i11 = 1;
                                    i12 = 2;
                                    i10 = 0;
                                } catch (SQLiteException e12) {
                                    e = e12;
                                    str4 = string2;
                                    e().f10082f.e("(2)Error querying user properties", p4.u(str), str4, e);
                                    List listEmptyList4 = Collections.emptyList();
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    return listEmptyList4;
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e13) {
                            e = e13;
                        }
                    }
                    e().f10082f.c(1000, "Read more than the max allowed user properties, ignoring excess");
                    cursorQuery.close();
                    return arrayList;
                } catch (SQLiteException e14) {
                    e = e14;
                    str4 = str2;
                    e().f10082f.e("(2)Error querying user properties", p4.u(str), str4, e);
                    List listEmptyList5 = Collections.emptyList();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return listEmptyList5;
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e15) {
            e = e15;
        }
    }

    public final void Z(String str, ArrayList arrayList) {
        q4.a.r(str);
        s();
        o();
        SQLiteDatabase sQLiteDatabaseV = v();
        try {
            long jX = X("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int iMax = Math.max(0, Math.min(2000, k().t(str, y.G)));
            if (jX <= iMax) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                Integer num = (Integer) arrayList.get(i9);
                if (num == null) {
                    return;
                }
                arrayList2.add(Integer.toString(num.intValue()));
            }
            sQLiteDatabaseV.delete("audience_filter_values", a2.a.o("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ", a2.a.o("(", TextUtils.join(",", arrayList2), ")"), " order by rowid desc limit -1 offset ?)"), new String[]{str, Integer.toString(iMax)});
        } catch (SQLiteException e9) {
            e().f10082f.b(p4.u(str), e9, "Database error querying filters. appId");
        }
    }

    public final long a0(String str) {
        q4.a.r(str);
        o();
        s();
        return z("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
    }

    public final long b0(String str) {
        q4.a.r(str);
        return z("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0153  */
    public final e c0(String str, String str2) throws Throwable {
        Cursor cursorQuery;
        q4.a.r(str);
        q4.a.r(str2);
        o();
        s();
        Cursor cursor = null;
        try {
            try {
                cursorQuery = v().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str3 = string;
                    try {
                        Object objA = A(cursorQuery, 1);
                        boolean z = cursorQuery.getInt(2) != 0;
                        String string2 = cursorQuery.getString(3);
                        long j5 = cursorQuery.getLong(4);
                        b8 b8VarP = p();
                        byte[] blob = cursorQuery.getBlob(5);
                        Parcelable.Creator<w> creator = w.CREATOR;
                        e eVar = new e(str, str3, new d8(str2, str3, cursorQuery.getLong(8), objA), cursorQuery.getLong(6), z, string2, (w) b8VarP.z(blob, creator), j5, (w) p().z(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (w) p().z(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            e().f10082f.b(p4.u(str), l().g(str2), "Got multiple records for conditional property, expected one");
                        }
                        cursorQuery.close();
                        return eVar;
                    } catch (SQLiteException e9) {
                        e = e9;
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        e().f10082f.e("Error querying conditional property", p4.u(str), l().g(str2), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0128  */
    /* JADX WARN: Multi-variable type inference failed */
    public final v d0(String str, String str2) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        q4.a.r(str);
        q4.a.r(str2);
        o();
        s();
        SQLiteCursor sQLiteCursor = 0;
        try {
            try {
                cursorQuery = v().query("events", (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j5 = cursorQuery.getLong(0);
                    long j9 = cursorQuery.getLong(1);
                    long j10 = cursorQuery.getLong(2);
                    long j11 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                    Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                    if (cursorQuery.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                    }
                    v vVar = new v(str, str2, j5, j9, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j10, j11, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursorQuery.moveToNext()) {
                        e().f10082f.c(p4.u(str), "Got multiple records for event aggregates, expected one. appId");
                    }
                    cursorQuery.close();
                    return vVar;
                } catch (SQLiteException e9) {
                    e = e9;
                    e().f10082f.e("Error querying events. appId", p4.u(str), l().b(str2), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                sQLiteCursor = "current_bundle_count";
                if (sQLiteCursor != 0) {
                    sQLiteCursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e10) {
            e = e10;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (sQLiteCursor != 0) {
                sQLiteCursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0385  */
    /* JADX WARN: Code duplicated, block: B:104:0x0394  */
    /* JADX WARN: Code duplicated, block: B:105:0x0396  */
    /* JADX WARN: Code duplicated, block: B:110:0x03a0 A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TRY_ENTER, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:112:0x03af A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:114:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:115:0x03b9 A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:117:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:118:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:124:0x03e0 A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TRY_ENTER, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:126:0x03ef A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0410 A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0418  */
    /* JADX WARN: Code duplicated, block: B:134:0x0428  */
    /* JADX WARN: Code duplicated, block: B:135:0x0429  */
    /* JADX WARN: Code duplicated, block: B:143:0x0443 A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TRY_LEAVE, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0487  */
    /* JADX WARN: Code duplicated, block: B:167:0x048d  */
    /* JADX WARN: Code duplicated, block: B:196:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x02b4 A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:57:0x02bd A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:62:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:65:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:66:0x02de  */
    /* JADX WARN: Code duplicated, block: B:71:0x02f9 A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TRY_LEAVE, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:74:0x030d  */
    /* JADX WARN: Code duplicated, block: B:75:0x030f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0315  */
    /* JADX WARN: Code duplicated, block: B:84:0x033d A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TRY_LEAVE, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0351  */
    /* JADX WARN: Code duplicated, block: B:88:0x0353  */
    /* JADX WARN: Code duplicated, block: B:94:0x0366 A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0375 A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:98:0x037d A[Catch: all -> 0x0196, SQLiteException -> 0x019b, TRY_LEAVE, TryCatch #3 {SQLiteException -> 0x019b, blocks: (B:10:0x012f, B:11:0x0133, B:12:0x0138, B:14:0x018d, B:23:0x01a0, B:27:0x01ea, B:29:0x0219, B:34:0x0223, B:38:0x0234, B:40:0x023b, B:44:0x0251, B:46:0x025c, B:47:0x026e, B:49:0x027d, B:53:0x02a5, B:55:0x02b4, B:57:0x02bd, B:59:0x02c5, B:63:0x02ce, B:67:0x02df, B:69:0x02e6, B:71:0x02f9, B:72:0x02ff, B:76:0x0310, B:82:0x031e, B:84:0x033d, B:85:0x0343, B:89:0x0354, B:91:0x035b, B:94:0x0366, B:96:0x0375, B:98:0x037d, B:102:0x0386, B:106:0x0397, B:110:0x03a0, B:112:0x03af, B:120:0x03c6, B:115:0x03b9, B:119:0x03c2, B:124:0x03e0, B:126:0x03ef, B:127:0x0401, B:129:0x0410, B:132:0x041a, B:136:0x042a, B:140:0x0433, B:141:0x043d, B:143:0x0443, B:51:0x0289, B:52:0x028f, B:43:0x024d, B:26:0x01e5), top: B:171:0x012f }] */
    public final s3 e0(String str) {
        Throwable th;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        String string;
        boolean z;
        Boolean boolValueOf;
        boolean z8;
        boolean z9;
        int i9;
        boolean z10;
        boolean z11;
        boolean z12;
        String string2;
        boolean z13;
        q4.a.r(str);
        o();
        s();
        Cursor cursor = null;
        try {
            boolean z14 = true;
            cursorQuery = v().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return null;
                }
                try {
                    try {
                        try {
                            s3 s3Var = new s3(this.f10203b.f10392l, str);
                            o5 o5Var = s3Var.f10146a;
                            s3Var.o(cursorQuery.getString(0));
                            s3Var.z(cursorQuery.getString(1));
                            s3Var.D(cursorQuery.getString(2));
                            s3Var.N(cursorQuery.getLong(3));
                            s3Var.O(cursorQuery.getLong(4));
                            s3Var.M(cursorQuery.getLong(5));
                            s3Var.u(cursorQuery.getString(6));
                            s3Var.s(cursorQuery.getString(7));
                            s3Var.J(cursorQuery.getLong(8));
                            s3Var.G(cursorQuery.getLong(9));
                            s3Var.p(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                            s3Var.F(cursorQuery.getLong(11));
                            s3Var.C(cursorQuery.getLong(12));
                            s3Var.A(cursorQuery.getLong(13));
                            s3Var.w(cursorQuery.getLong(14));
                            s3Var.t(cursorQuery.getLong(15));
                            s3Var.I(cursorQuery.getLong(16));
                            s3Var.n(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                            s3Var.x(cursorQuery.getString(18));
                            s3Var.y(cursorQuery.getLong(19));
                            s3Var.E(cursorQuery.getLong(20));
                            s3Var.B(cursorQuery.getString(21));
                            boolean z15 = cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0;
                            try {
                                j5 j5Var = o5Var.f10050j;
                                o5.i(j5Var);
                                j5Var.o();
                                s3Var.N |= s3Var.f10161p != z15;
                                s3Var.f10161p = z15;
                                s3Var.b(cursorQuery.getString(24));
                                s3Var.H(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                                if (!cursorQuery.isNull(26)) {
                                    s3Var.c(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                                }
                                ua.a();
                                if (!k().A(str, y.f10346s0) && !k().A(null, y.f10342q0)) {
                                    fb.a();
                                    if (k().A(null, y.f10348t0)) {
                                        s3Var.Q(cursorQuery.getLong(30));
                                        s3Var.P(cursorQuery.getLong(31));
                                        ia.a();
                                        if (k().A(str, y.E0)) {
                                            r8.a();
                                            if (k().A(str, y.R0)) {
                                                x8.a();
                                                if (!k().A(str, y.M0)) {
                                                    x8.a();
                                                    if (k().A(str, y.Q0)) {
                                                        s3Var.q(cursorQuery.getInt(37));
                                                        s3Var.m(cursorQuery.getInt(38));
                                                    }
                                                    com.google.android.gms.internal.measurement.g8.a();
                                                    if (k().A(str, y.X0)) {
                                                        string = cursorQuery.getString(40);
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        j5 j5Var2 = o5Var.f10050j;
                                                        o5.i(j5Var2);
                                                        j5Var2.o();
                                                        boolean z16 = s3Var.N;
                                                        if (s3Var.F != string) {
                                                            z14 = false;
                                                        }
                                                        s3Var.N = z16 | z14;
                                                        s3Var.F = string;
                                                    }
                                                    j5 j5Var3 = o5Var.f10050j;
                                                    o5.i(j5Var3);
                                                    j5Var3.o();
                                                    s3Var.N = false;
                                                    if (cursorQuery.moveToNext()) {
                                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    return s3Var;
                                                }
                                                if (cursorQuery.isNull(34)) {
                                                    boolValueOf = null;
                                                } else {
                                                    if (cursorQuery.getInt(34) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    boolValueOf = Boolean.valueOf(z);
                                                }
                                                j5 j5Var4 = o5Var.f10050j;
                                                o5.i(j5Var4);
                                                j5Var4.o();
                                                s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                                s3Var.f10163r = boolValueOf;
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var5 = o5Var.f10050j;
                                                    o5.i(j5Var5);
                                                    j5Var5.o();
                                                    boolean z17 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z17 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var6 = o5Var.f10050j;
                                                o5.i(j5Var6);
                                                j5Var6.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(33)) {
                                                z8 = false;
                                            } else {
                                                z8 = false;
                                            }
                                            j5 j5Var7 = o5Var.f10050j;
                                            o5.i(j5Var7);
                                            j5Var7.o();
                                            boolean z18 = s3Var.N;
                                            if (s3Var.z != z8) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            s3Var.N = z18 | z9;
                                            s3Var.z = z8;
                                            x8.a();
                                            if (!k().A(str, y.M0)) {
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var8 = o5Var.f10050j;
                                                    o5.i(j5Var8);
                                                    j5Var8.o();
                                                    boolean z19 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z19 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var9 = o5Var.f10050j;
                                                o5.i(j5Var9);
                                                j5Var9.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(34)) {
                                                boolValueOf = null;
                                            } else {
                                                if (cursorQuery.getInt(34) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            j5 j5Var10 = o5Var.f10050j;
                                            o5.i(j5Var10);
                                            j5Var10.o();
                                            s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                            s3Var.f10163r = boolValueOf;
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var11 = o5Var.f10050j;
                                                o5.i(j5Var11);
                                                j5Var11.o();
                                                boolean z110 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z110 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var12 = o5Var.f10050j;
                                            o5.i(j5Var12);
                                            j5Var12.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        i9 = cursorQuery.getInt(32);
                                        j5 j5Var13 = o5Var.f10050j;
                                        o5.i(j5Var13);
                                        j5Var13.o();
                                        boolean z20 = s3Var.N;
                                        if (s3Var.f10170y != i9) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        s3Var.N = z20 | z10;
                                        s3Var.f10170y = i9;
                                        s3Var.r(cursorQuery.getLong(35));
                                        r8.a();
                                        if (k().A(str, y.R0)) {
                                            x8.a();
                                            if (!k().A(str, y.M0)) {
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var14 = o5Var.f10050j;
                                                    o5.i(j5Var14);
                                                    j5Var14.o();
                                                    boolean z111 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z111 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var15 = o5Var.f10050j;
                                                o5.i(j5Var15);
                                                j5Var15.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(34)) {
                                                boolValueOf = null;
                                            } else {
                                                if (cursorQuery.getInt(34) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            j5 j5Var16 = o5Var.f10050j;
                                            o5.i(j5Var16);
                                            j5Var16.o();
                                            s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                            s3Var.f10163r = boolValueOf;
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var17 = o5Var.f10050j;
                                                o5.i(j5Var17);
                                                j5Var17.o();
                                                boolean z112 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z112 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var18 = o5Var.f10050j;
                                            o5.i(j5Var18);
                                            j5Var18.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        if (cursorQuery.isNull(33)) {
                                            z8 = false;
                                        } else {
                                            z8 = false;
                                        }
                                        j5 j5Var19 = o5Var.f10050j;
                                        o5.i(j5Var19);
                                        j5Var19.o();
                                        boolean z113 = s3Var.N;
                                        if (s3Var.z != z8) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        s3Var.N = z113 | z9;
                                        s3Var.z = z8;
                                        x8.a();
                                        if (!k().A(str, y.M0)) {
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var110 = o5Var.f10050j;
                                                o5.i(j5Var110);
                                                j5Var110.o();
                                                boolean z114 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z114 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var111 = o5Var.f10050j;
                                            o5.i(j5Var111);
                                            j5Var111.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        if (cursorQuery.isNull(34)) {
                                            boolValueOf = null;
                                        } else {
                                            if (cursorQuery.getInt(34) != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            boolValueOf = Boolean.valueOf(z);
                                        }
                                        j5 j5Var112 = o5Var.f10050j;
                                        o5.i(j5Var112);
                                        j5Var112.o();
                                        s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                        s3Var.f10163r = boolValueOf;
                                        x8.a();
                                        if (k().A(str, y.Q0)) {
                                            s3Var.q(cursorQuery.getInt(37));
                                            s3Var.m(cursorQuery.getInt(38));
                                        }
                                        com.google.android.gms.internal.measurement.g8.a();
                                        if (k().A(str, y.X0)) {
                                            string = cursorQuery.getString(40);
                                            if (string == null) {
                                                string = "";
                                            }
                                            j5 j5Var113 = o5Var.f10050j;
                                            o5.i(j5Var113);
                                            j5Var113.o();
                                            boolean z115 = s3Var.N;
                                            if (s3Var.F != string) {
                                                z14 = false;
                                            }
                                            s3Var.N = z115 | z14;
                                            s3Var.F = string;
                                        }
                                        j5 j5Var114 = o5Var.f10050j;
                                        o5.i(j5Var114);
                                        j5Var114.o();
                                        s3Var.N = false;
                                        if (cursorQuery.moveToNext()) {
                                            e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                        }
                                        cursorQuery.close();
                                        return s3Var;
                                    }
                                    n();
                                    if (!g8.s0(str)) {
                                        s3Var.Q(cursorQuery.getLong(30));
                                        s3Var.P(cursorQuery.getLong(31));
                                        ia.a();
                                        if (k().A(str, y.E0)) {
                                            r8.a();
                                            if (k().A(str, y.R0)) {
                                                x8.a();
                                                if (!k().A(str, y.M0)) {
                                                    x8.a();
                                                    if (k().A(str, y.Q0)) {
                                                        s3Var.q(cursorQuery.getInt(37));
                                                        s3Var.m(cursorQuery.getInt(38));
                                                    }
                                                    com.google.android.gms.internal.measurement.g8.a();
                                                    if (k().A(str, y.X0)) {
                                                        string = cursorQuery.getString(40);
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        j5 j5Var115 = o5Var.f10050j;
                                                        o5.i(j5Var115);
                                                        j5Var115.o();
                                                        boolean z116 = s3Var.N;
                                                        if (s3Var.F != string) {
                                                            z14 = false;
                                                        }
                                                        s3Var.N = z116 | z14;
                                                        s3Var.F = string;
                                                    }
                                                    j5 j5Var116 = o5Var.f10050j;
                                                    o5.i(j5Var116);
                                                    j5Var116.o();
                                                    s3Var.N = false;
                                                    if (cursorQuery.moveToNext()) {
                                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    return s3Var;
                                                }
                                                if (cursorQuery.isNull(34)) {
                                                    boolValueOf = null;
                                                } else {
                                                    if (cursorQuery.getInt(34) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    boolValueOf = Boolean.valueOf(z);
                                                }
                                                j5 j5Var117 = o5Var.f10050j;
                                                o5.i(j5Var117);
                                                j5Var117.o();
                                                s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                                s3Var.f10163r = boolValueOf;
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var118 = o5Var.f10050j;
                                                    o5.i(j5Var118);
                                                    j5Var118.o();
                                                    boolean z117 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z117 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var119 = o5Var.f10050j;
                                                o5.i(j5Var119);
                                                j5Var119.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(33)) {
                                                z8 = false;
                                            } else {
                                                z8 = false;
                                            }
                                            j5 j5Var120 = o5Var.f10050j;
                                            o5.i(j5Var120);
                                            j5Var120.o();
                                            boolean z118 = s3Var.N;
                                            if (s3Var.z != z8) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            s3Var.N = z118 | z9;
                                            s3Var.z = z8;
                                            x8.a();
                                            if (!k().A(str, y.M0)) {
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var1110 = o5Var.f10050j;
                                                    o5.i(j5Var1110);
                                                    j5Var1110.o();
                                                    boolean z119 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z119 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var1111 = o5Var.f10050j;
                                                o5.i(j5Var1111);
                                                j5Var1111.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(34)) {
                                                boolValueOf = null;
                                            } else {
                                                if (cursorQuery.getInt(34) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            j5 j5Var1112 = o5Var.f10050j;
                                            o5.i(j5Var1112);
                                            j5Var1112.o();
                                            s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                            s3Var.f10163r = boolValueOf;
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var1113 = o5Var.f10050j;
                                                o5.i(j5Var1113);
                                                j5Var1113.o();
                                                boolean z1110 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z1110 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var1114 = o5Var.f10050j;
                                            o5.i(j5Var1114);
                                            j5Var1114.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        i9 = cursorQuery.getInt(32);
                                        j5 j5Var121 = o5Var.f10050j;
                                        o5.i(j5Var121);
                                        j5Var121.o();
                                        boolean z21 = s3Var.N;
                                        if (s3Var.f10170y != i9) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        s3Var.N = z21 | z10;
                                        s3Var.f10170y = i9;
                                        s3Var.r(cursorQuery.getLong(35));
                                        r8.a();
                                        if (k().A(str, y.R0)) {
                                            x8.a();
                                            if (!k().A(str, y.M0)) {
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var1115 = o5Var.f10050j;
                                                    o5.i(j5Var1115);
                                                    j5Var1115.o();
                                                    boolean z1111 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z1111 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var1116 = o5Var.f10050j;
                                                o5.i(j5Var1116);
                                                j5Var1116.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(34)) {
                                                boolValueOf = null;
                                            } else {
                                                if (cursorQuery.getInt(34) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            j5 j5Var1117 = o5Var.f10050j;
                                            o5.i(j5Var1117);
                                            j5Var1117.o();
                                            s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                            s3Var.f10163r = boolValueOf;
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var1118 = o5Var.f10050j;
                                                o5.i(j5Var1118);
                                                j5Var1118.o();
                                                boolean z1112 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z1112 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var1119 = o5Var.f10050j;
                                            o5.i(j5Var1119);
                                            j5Var1119.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        if (cursorQuery.isNull(33)) {
                                            z8 = false;
                                        } else {
                                            z8 = false;
                                        }
                                        j5 j5Var122 = o5Var.f10050j;
                                        o5.i(j5Var122);
                                        j5Var122.o();
                                        boolean z1113 = s3Var.N;
                                        if (s3Var.z != z8) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        s3Var.N = z1113 | z9;
                                        s3Var.z = z8;
                                        x8.a();
                                        if (!k().A(str, y.M0)) {
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var11110 = o5Var.f10050j;
                                                o5.i(j5Var11110);
                                                j5Var11110.o();
                                                boolean z1114 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z1114 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var11111 = o5Var.f10050j;
                                            o5.i(j5Var11111);
                                            j5Var11111.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        if (cursorQuery.isNull(34)) {
                                            boolValueOf = null;
                                        } else {
                                            if (cursorQuery.getInt(34) != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            boolValueOf = Boolean.valueOf(z);
                                        }
                                        j5 j5Var11112 = o5Var.f10050j;
                                        o5.i(j5Var11112);
                                        j5Var11112.o();
                                        s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                        s3Var.f10163r = boolValueOf;
                                        x8.a();
                                        if (k().A(str, y.Q0)) {
                                            s3Var.q(cursorQuery.getInt(37));
                                            s3Var.m(cursorQuery.getInt(38));
                                        }
                                        com.google.android.gms.internal.measurement.g8.a();
                                        if (k().A(str, y.X0)) {
                                            string = cursorQuery.getString(40);
                                            if (string == null) {
                                                string = "";
                                            }
                                            j5 j5Var11113 = o5Var.f10050j;
                                            o5.i(j5Var11113);
                                            j5Var11113.o();
                                            boolean z1115 = s3Var.N;
                                            if (s3Var.F != string) {
                                                z14 = false;
                                            }
                                            s3Var.N = z1115 | z14;
                                            s3Var.F = string;
                                        }
                                        j5 j5Var11114 = o5Var.f10050j;
                                        o5.i(j5Var11114);
                                        j5Var11114.o();
                                        s3Var.N = false;
                                        if (cursorQuery.moveToNext()) {
                                            e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                        }
                                        cursorQuery.close();
                                        return s3Var;
                                    }
                                    if (cursorQuery.isNull(29)) {
                                        z11 = false;
                                    } else {
                                        z11 = false;
                                    }
                                    j5 j5Var20 = o5Var.f10050j;
                                    o5.i(j5Var20);
                                    j5Var20.o();
                                    boolean z22 = s3Var.N;
                                    if (s3Var.f10167v != z11) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    s3Var.N = z22 | z12;
                                    s3Var.f10167v = z11;
                                    s3Var.L(cursorQuery.getLong(39));
                                    if (k().A(null, y.f10350u0)) {
                                        s3Var.Q(cursorQuery.getLong(30));
                                        s3Var.P(cursorQuery.getLong(31));
                                        ia.a();
                                        if (k().A(str, y.E0)) {
                                            r8.a();
                                            if (k().A(str, y.R0)) {
                                                x8.a();
                                                if (!k().A(str, y.M0)) {
                                                    x8.a();
                                                    if (k().A(str, y.Q0)) {
                                                        s3Var.q(cursorQuery.getInt(37));
                                                        s3Var.m(cursorQuery.getInt(38));
                                                    }
                                                    com.google.android.gms.internal.measurement.g8.a();
                                                    if (k().A(str, y.X0)) {
                                                        string = cursorQuery.getString(40);
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        j5 j5Var11115 = o5Var.f10050j;
                                                        o5.i(j5Var11115);
                                                        j5Var11115.o();
                                                        boolean z1116 = s3Var.N;
                                                        if (s3Var.F != string) {
                                                            z14 = false;
                                                        }
                                                        s3Var.N = z1116 | z14;
                                                        s3Var.F = string;
                                                    }
                                                    j5 j5Var11116 = o5Var.f10050j;
                                                    o5.i(j5Var11116);
                                                    j5Var11116.o();
                                                    s3Var.N = false;
                                                    if (cursorQuery.moveToNext()) {
                                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    return s3Var;
                                                }
                                                if (cursorQuery.isNull(34)) {
                                                    boolValueOf = null;
                                                } else {
                                                    if (cursorQuery.getInt(34) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    boolValueOf = Boolean.valueOf(z);
                                                }
                                                j5 j5Var11117 = o5Var.f10050j;
                                                o5.i(j5Var11117);
                                                j5Var11117.o();
                                                s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                                s3Var.f10163r = boolValueOf;
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var11118 = o5Var.f10050j;
                                                    o5.i(j5Var11118);
                                                    j5Var11118.o();
                                                    boolean z1117 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z1117 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var11119 = o5Var.f10050j;
                                                o5.i(j5Var11119);
                                                j5Var11119.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(33)) {
                                                z8 = false;
                                            } else {
                                                z8 = false;
                                            }
                                            j5 j5Var123 = o5Var.f10050j;
                                            o5.i(j5Var123);
                                            j5Var123.o();
                                            boolean z1118 = s3Var.N;
                                            if (s3Var.z != z8) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            s3Var.N = z1118 | z9;
                                            s3Var.z = z8;
                                            x8.a();
                                            if (!k().A(str, y.M0)) {
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var111110 = o5Var.f10050j;
                                                    o5.i(j5Var111110);
                                                    j5Var111110.o();
                                                    boolean z1119 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z1119 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var111111 = o5Var.f10050j;
                                                o5.i(j5Var111111);
                                                j5Var111111.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(34)) {
                                                boolValueOf = null;
                                            } else {
                                                if (cursorQuery.getInt(34) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            j5 j5Var111112 = o5Var.f10050j;
                                            o5.i(j5Var111112);
                                            j5Var111112.o();
                                            s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                            s3Var.f10163r = boolValueOf;
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var111113 = o5Var.f10050j;
                                                o5.i(j5Var111113);
                                                j5Var111113.o();
                                                boolean z11110 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z11110 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var111114 = o5Var.f10050j;
                                            o5.i(j5Var111114);
                                            j5Var111114.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        i9 = cursorQuery.getInt(32);
                                        j5 j5Var124 = o5Var.f10050j;
                                        o5.i(j5Var124);
                                        j5Var124.o();
                                        boolean z23 = s3Var.N;
                                        if (s3Var.f10170y != i9) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        s3Var.N = z23 | z10;
                                        s3Var.f10170y = i9;
                                        s3Var.r(cursorQuery.getLong(35));
                                        r8.a();
                                        if (k().A(str, y.R0)) {
                                            x8.a();
                                            if (!k().A(str, y.M0)) {
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var111115 = o5Var.f10050j;
                                                    o5.i(j5Var111115);
                                                    j5Var111115.o();
                                                    boolean z11111 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z11111 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var111116 = o5Var.f10050j;
                                                o5.i(j5Var111116);
                                                j5Var111116.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(34)) {
                                                boolValueOf = null;
                                            } else {
                                                if (cursorQuery.getInt(34) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            j5 j5Var111117 = o5Var.f10050j;
                                            o5.i(j5Var111117);
                                            j5Var111117.o();
                                            s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                            s3Var.f10163r = boolValueOf;
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var111118 = o5Var.f10050j;
                                                o5.i(j5Var111118);
                                                j5Var111118.o();
                                                boolean z11112 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z11112 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var111119 = o5Var.f10050j;
                                            o5.i(j5Var111119);
                                            j5Var111119.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        if (cursorQuery.isNull(33)) {
                                            z8 = false;
                                        } else {
                                            z8 = false;
                                        }
                                        j5 j5Var125 = o5Var.f10050j;
                                        o5.i(j5Var125);
                                        j5Var125.o();
                                        boolean z11113 = s3Var.N;
                                        if (s3Var.z != z8) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        s3Var.N = z11113 | z9;
                                        s3Var.z = z8;
                                        x8.a();
                                        if (!k().A(str, y.M0)) {
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var1111110 = o5Var.f10050j;
                                                o5.i(j5Var1111110);
                                                j5Var1111110.o();
                                                boolean z11114 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z11114 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var1111111 = o5Var.f10050j;
                                            o5.i(j5Var1111111);
                                            j5Var1111111.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        if (cursorQuery.isNull(34)) {
                                            boolValueOf = null;
                                        } else {
                                            if (cursorQuery.getInt(34) != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            boolValueOf = Boolean.valueOf(z);
                                        }
                                        j5 j5Var1111112 = o5Var.f10050j;
                                        o5.i(j5Var1111112);
                                        j5Var1111112.o();
                                        s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                        s3Var.f10163r = boolValueOf;
                                        x8.a();
                                        if (k().A(str, y.Q0)) {
                                            s3Var.q(cursorQuery.getInt(37));
                                            s3Var.m(cursorQuery.getInt(38));
                                        }
                                        com.google.android.gms.internal.measurement.g8.a();
                                        if (k().A(str, y.X0)) {
                                            string = cursorQuery.getString(40);
                                            if (string == null) {
                                                string = "";
                                            }
                                            j5 j5Var1111113 = o5Var.f10050j;
                                            o5.i(j5Var1111113);
                                            j5Var1111113.o();
                                            boolean z11115 = s3Var.N;
                                            if (s3Var.F != string) {
                                                z14 = false;
                                            }
                                            s3Var.N = z11115 | z14;
                                            s3Var.F = string;
                                        }
                                        j5 j5Var1111114 = o5Var.f10050j;
                                        o5.i(j5Var1111114);
                                        j5Var1111114.o();
                                        s3Var.N = false;
                                        if (cursorQuery.moveToNext()) {
                                            e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                        }
                                        cursorQuery.close();
                                        return s3Var;
                                    }
                                    string2 = cursorQuery.getString(36);
                                    j5 j5Var21 = o5Var.f10050j;
                                    o5.i(j5Var21);
                                    j5Var21.o();
                                    boolean z24 = s3Var.N;
                                    if (s3Var.B != string2) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    s3Var.N = z24 | z13;
                                    s3Var.B = string2;
                                    s3Var.Q(cursorQuery.getLong(30));
                                    s3Var.P(cursorQuery.getLong(31));
                                    ia.a();
                                    if (k().A(str, y.E0)) {
                                        r8.a();
                                        if (k().A(str, y.R0)) {
                                            x8.a();
                                            if (!k().A(str, y.M0)) {
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var1111115 = o5Var.f10050j;
                                                    o5.i(j5Var1111115);
                                                    j5Var1111115.o();
                                                    boolean z11116 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z11116 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var1111116 = o5Var.f10050j;
                                                o5.i(j5Var1111116);
                                                j5Var1111116.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(34)) {
                                                boolValueOf = null;
                                            } else {
                                                if (cursorQuery.getInt(34) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            j5 j5Var1111117 = o5Var.f10050j;
                                            o5.i(j5Var1111117);
                                            j5Var1111117.o();
                                            s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                            s3Var.f10163r = boolValueOf;
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var1111118 = o5Var.f10050j;
                                                o5.i(j5Var1111118);
                                                j5Var1111118.o();
                                                boolean z11117 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z11117 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var1111119 = o5Var.f10050j;
                                            o5.i(j5Var1111119);
                                            j5Var1111119.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        if (cursorQuery.isNull(33)) {
                                            z8 = false;
                                        } else {
                                            z8 = false;
                                        }
                                        j5 j5Var126 = o5Var.f10050j;
                                        o5.i(j5Var126);
                                        j5Var126.o();
                                        boolean z11118 = s3Var.N;
                                        if (s3Var.z != z8) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        s3Var.N = z11118 | z9;
                                        s3Var.z = z8;
                                        x8.a();
                                        if (!k().A(str, y.M0)) {
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var11111110 = o5Var.f10050j;
                                                o5.i(j5Var11111110);
                                                j5Var11111110.o();
                                                boolean z11119 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z11119 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var11111111 = o5Var.f10050j;
                                            o5.i(j5Var11111111);
                                            j5Var11111111.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        if (cursorQuery.isNull(34)) {
                                            boolValueOf = null;
                                        } else {
                                            if (cursorQuery.getInt(34) != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            boolValueOf = Boolean.valueOf(z);
                                        }
                                        j5 j5Var11111112 = o5Var.f10050j;
                                        o5.i(j5Var11111112);
                                        j5Var11111112.o();
                                        s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                        s3Var.f10163r = boolValueOf;
                                        x8.a();
                                        if (k().A(str, y.Q0)) {
                                            s3Var.q(cursorQuery.getInt(37));
                                            s3Var.m(cursorQuery.getInt(38));
                                        }
                                        com.google.android.gms.internal.measurement.g8.a();
                                        if (k().A(str, y.X0)) {
                                            string = cursorQuery.getString(40);
                                            if (string == null) {
                                                string = "";
                                            }
                                            j5 j5Var11111113 = o5Var.f10050j;
                                            o5.i(j5Var11111113);
                                            j5Var11111113.o();
                                            boolean z111110 = s3Var.N;
                                            if (s3Var.F != string) {
                                                z14 = false;
                                            }
                                            s3Var.N = z111110 | z14;
                                            s3Var.F = string;
                                        }
                                        j5 j5Var11111114 = o5Var.f10050j;
                                        o5.i(j5Var11111114);
                                        j5Var11111114.o();
                                        s3Var.N = false;
                                        if (cursorQuery.moveToNext()) {
                                            e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                        }
                                        cursorQuery.close();
                                        return s3Var;
                                    }
                                    i9 = cursorQuery.getInt(32);
                                    j5 j5Var127 = o5Var.f10050j;
                                    o5.i(j5Var127);
                                    j5Var127.o();
                                    boolean z25 = s3Var.N;
                                    if (s3Var.f10170y != i9) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    s3Var.N = z25 | z10;
                                    s3Var.f10170y = i9;
                                    s3Var.r(cursorQuery.getLong(35));
                                    r8.a();
                                    if (k().A(str, y.R0)) {
                                        x8.a();
                                        if (!k().A(str, y.M0)) {
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var11111115 = o5Var.f10050j;
                                                o5.i(j5Var11111115);
                                                j5Var11111115.o();
                                                boolean z111111 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z111111 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var11111116 = o5Var.f10050j;
                                            o5.i(j5Var11111116);
                                            j5Var11111116.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        if (cursorQuery.isNull(34)) {
                                            boolValueOf = null;
                                        } else {
                                            if (cursorQuery.getInt(34) != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            boolValueOf = Boolean.valueOf(z);
                                        }
                                        j5 j5Var11111117 = o5Var.f10050j;
                                        o5.i(j5Var11111117);
                                        j5Var11111117.o();
                                        s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                        s3Var.f10163r = boolValueOf;
                                        x8.a();
                                        if (k().A(str, y.Q0)) {
                                            s3Var.q(cursorQuery.getInt(37));
                                            s3Var.m(cursorQuery.getInt(38));
                                        }
                                        com.google.android.gms.internal.measurement.g8.a();
                                        if (k().A(str, y.X0)) {
                                            string = cursorQuery.getString(40);
                                            if (string == null) {
                                                string = "";
                                            }
                                            j5 j5Var11111118 = o5Var.f10050j;
                                            o5.i(j5Var11111118);
                                            j5Var11111118.o();
                                            boolean z111112 = s3Var.N;
                                            if (s3Var.F != string) {
                                                z14 = false;
                                            }
                                            s3Var.N = z111112 | z14;
                                            s3Var.F = string;
                                        }
                                        j5 j5Var11111119 = o5Var.f10050j;
                                        o5.i(j5Var11111119);
                                        j5Var11111119.o();
                                        s3Var.N = false;
                                        if (cursorQuery.moveToNext()) {
                                            e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                        }
                                        cursorQuery.close();
                                        return s3Var;
                                    }
                                    if (cursorQuery.isNull(33)) {
                                        z8 = false;
                                    } else {
                                        z8 = false;
                                    }
                                    j5 j5Var128 = o5Var.f10050j;
                                    o5.i(j5Var128);
                                    j5Var128.o();
                                    boolean z111113 = s3Var.N;
                                    if (s3Var.z != z8) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    s3Var.N = z111113 | z9;
                                    s3Var.z = z8;
                                    x8.a();
                                    if (!k().A(str, y.M0)) {
                                        x8.a();
                                        if (k().A(str, y.Q0)) {
                                            s3Var.q(cursorQuery.getInt(37));
                                            s3Var.m(cursorQuery.getInt(38));
                                        }
                                        com.google.android.gms.internal.measurement.g8.a();
                                        if (k().A(str, y.X0)) {
                                            string = cursorQuery.getString(40);
                                            if (string == null) {
                                                string = "";
                                            }
                                            j5 j5Var111111110 = o5Var.f10050j;
                                            o5.i(j5Var111111110);
                                            j5Var111111110.o();
                                            boolean z111114 = s3Var.N;
                                            if (s3Var.F != string) {
                                                z14 = false;
                                            }
                                            s3Var.N = z111114 | z14;
                                            s3Var.F = string;
                                        }
                                        j5 j5Var111111111 = o5Var.f10050j;
                                        o5.i(j5Var111111111);
                                        j5Var111111111.o();
                                        s3Var.N = false;
                                        if (cursorQuery.moveToNext()) {
                                            e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                        }
                                        cursorQuery.close();
                                        return s3Var;
                                    }
                                    if (cursorQuery.isNull(34)) {
                                        boolValueOf = null;
                                    } else {
                                        if (cursorQuery.getInt(34) != 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        boolValueOf = Boolean.valueOf(z);
                                    }
                                    j5 j5Var111111112 = o5Var.f10050j;
                                    o5.i(j5Var111111112);
                                    j5Var111111112.o();
                                    s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                    s3Var.f10163r = boolValueOf;
                                    x8.a();
                                    if (k().A(str, y.Q0)) {
                                        s3Var.q(cursorQuery.getInt(37));
                                        s3Var.m(cursorQuery.getInt(38));
                                    }
                                    com.google.android.gms.internal.measurement.g8.a();
                                    if (k().A(str, y.X0)) {
                                        string = cursorQuery.getString(40);
                                        if (string == null) {
                                            string = "";
                                        }
                                        j5 j5Var111111113 = o5Var.f10050j;
                                        o5.i(j5Var111111113);
                                        j5Var111111113.o();
                                        boolean z111115 = s3Var.N;
                                        if (s3Var.F != string) {
                                            z14 = false;
                                        }
                                        s3Var.N = z111115 | z14;
                                        s3Var.F = string;
                                    }
                                    j5 j5Var111111114 = o5Var.f10050j;
                                    o5.i(j5Var111111114);
                                    j5Var111111114.o();
                                    s3Var.N = false;
                                    if (cursorQuery.moveToNext()) {
                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                    }
                                    cursorQuery.close();
                                    return s3Var;
                                }
                                String string3 = cursorQuery.getString(28);
                                try {
                                    j5 j5Var22 = o5Var.f10050j;
                                    o5.i(j5Var22);
                                    j5Var22.o();
                                    s3Var.N |= !Objects.equals(s3Var.f10166u, string3);
                                    s3Var.f10166u = string3;
                                    fb.a();
                                    if (k().A(null, y.f10348t0)) {
                                        s3Var.Q(cursorQuery.getLong(30));
                                        s3Var.P(cursorQuery.getLong(31));
                                        ia.a();
                                        if (k().A(str, y.E0)) {
                                            r8.a();
                                            if (k().A(str, y.R0)) {
                                                x8.a();
                                                if (!k().A(str, y.M0)) {
                                                    x8.a();
                                                    if (k().A(str, y.Q0)) {
                                                        s3Var.q(cursorQuery.getInt(37));
                                                        s3Var.m(cursorQuery.getInt(38));
                                                    }
                                                    com.google.android.gms.internal.measurement.g8.a();
                                                    if (k().A(str, y.X0)) {
                                                        string = cursorQuery.getString(40);
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        j5 j5Var111111115 = o5Var.f10050j;
                                                        o5.i(j5Var111111115);
                                                        j5Var111111115.o();
                                                        boolean z111116 = s3Var.N;
                                                        if (s3Var.F != string) {
                                                            z14 = false;
                                                        }
                                                        s3Var.N = z111116 | z14;
                                                        s3Var.F = string;
                                                    }
                                                    j5 j5Var111111116 = o5Var.f10050j;
                                                    o5.i(j5Var111111116);
                                                    j5Var111111116.o();
                                                    s3Var.N = false;
                                                    if (cursorQuery.moveToNext()) {
                                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    return s3Var;
                                                }
                                                if (cursorQuery.isNull(34)) {
                                                    boolValueOf = null;
                                                } else {
                                                    if (cursorQuery.getInt(34) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    boolValueOf = Boolean.valueOf(z);
                                                }
                                                j5 j5Var111111117 = o5Var.f10050j;
                                                o5.i(j5Var111111117);
                                                j5Var111111117.o();
                                                s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                                s3Var.f10163r = boolValueOf;
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var111111118 = o5Var.f10050j;
                                                    o5.i(j5Var111111118);
                                                    j5Var111111118.o();
                                                    boolean z111117 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z111117 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var111111119 = o5Var.f10050j;
                                                o5.i(j5Var111111119);
                                                j5Var111111119.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(33)) {
                                                z8 = false;
                                            } else {
                                                z8 = false;
                                            }
                                            j5 j5Var129 = o5Var.f10050j;
                                            o5.i(j5Var129);
                                            j5Var129.o();
                                            boolean z111118 = s3Var.N;
                                            if (s3Var.z != z8) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            s3Var.N = z111118 | z9;
                                            s3Var.z = z8;
                                            x8.a();
                                            if (!k().A(str, y.M0)) {
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var1111111110 = o5Var.f10050j;
                                                    o5.i(j5Var1111111110);
                                                    j5Var1111111110.o();
                                                    boolean z111119 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z111119 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var1111111111 = o5Var.f10050j;
                                                o5.i(j5Var1111111111);
                                                j5Var1111111111.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(34)) {
                                                boolValueOf = null;
                                            } else {
                                                if (cursorQuery.getInt(34) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            j5 j5Var1111111112 = o5Var.f10050j;
                                            o5.i(j5Var1111111112);
                                            j5Var1111111112.o();
                                            s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                            s3Var.f10163r = boolValueOf;
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var1111111113 = o5Var.f10050j;
                                                o5.i(j5Var1111111113);
                                                j5Var1111111113.o();
                                                boolean z1111110 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z1111110 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var1111111114 = o5Var.f10050j;
                                            o5.i(j5Var1111111114);
                                            j5Var1111111114.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        i9 = cursorQuery.getInt(32);
                                        j5 j5Var1210 = o5Var.f10050j;
                                        o5.i(j5Var1210);
                                        j5Var1210.o();
                                        boolean z26 = s3Var.N;
                                        if (s3Var.f10170y != i9) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        s3Var.N = z26 | z10;
                                        s3Var.f10170y = i9;
                                        s3Var.r(cursorQuery.getLong(35));
                                        r8.a();
                                        if (k().A(str, y.R0)) {
                                            x8.a();
                                            if (!k().A(str, y.M0)) {
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var1111111115 = o5Var.f10050j;
                                                    o5.i(j5Var1111111115);
                                                    j5Var1111111115.o();
                                                    boolean z1111111 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z1111111 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var1111111116 = o5Var.f10050j;
                                                o5.i(j5Var1111111116);
                                                j5Var1111111116.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(34)) {
                                                boolValueOf = null;
                                            } else {
                                                if (cursorQuery.getInt(34) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            j5 j5Var1111111117 = o5Var.f10050j;
                                            o5.i(j5Var1111111117);
                                            j5Var1111111117.o();
                                            s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                            s3Var.f10163r = boolValueOf;
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var1111111118 = o5Var.f10050j;
                                                o5.i(j5Var1111111118);
                                                j5Var1111111118.o();
                                                boolean z1111112 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z1111112 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var1111111119 = o5Var.f10050j;
                                            o5.i(j5Var1111111119);
                                            j5Var1111111119.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        if (cursorQuery.isNull(33)) {
                                            z8 = false;
                                        } else {
                                            z8 = false;
                                        }
                                        j5 j5Var1211 = o5Var.f10050j;
                                        o5.i(j5Var1211);
                                        j5Var1211.o();
                                        boolean z1111113 = s3Var.N;
                                        if (s3Var.z != z8) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        s3Var.N = z1111113 | z9;
                                        s3Var.z = z8;
                                        x8.a();
                                        if (!k().A(str, y.M0)) {
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var11111111110 = o5Var.f10050j;
                                                o5.i(j5Var11111111110);
                                                j5Var11111111110.o();
                                                boolean z1111114 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z1111114 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var11111111111 = o5Var.f10050j;
                                            o5.i(j5Var11111111111);
                                            j5Var11111111111.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        if (cursorQuery.isNull(34)) {
                                            boolValueOf = null;
                                        } else {
                                            if (cursorQuery.getInt(34) != 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            boolValueOf = Boolean.valueOf(z);
                                        }
                                        j5 j5Var11111111112 = o5Var.f10050j;
                                        o5.i(j5Var11111111112);
                                        j5Var11111111112.o();
                                        s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                        s3Var.f10163r = boolValueOf;
                                        x8.a();
                                        if (k().A(str, y.Q0)) {
                                            s3Var.q(cursorQuery.getInt(37));
                                            s3Var.m(cursorQuery.getInt(38));
                                        }
                                        com.google.android.gms.internal.measurement.g8.a();
                                        if (k().A(str, y.X0)) {
                                            string = cursorQuery.getString(40);
                                            if (string == null) {
                                                string = "";
                                            }
                                            j5 j5Var11111111113 = o5Var.f10050j;
                                            o5.i(j5Var11111111113);
                                            j5Var11111111113.o();
                                            boolean z1111115 = s3Var.N;
                                            if (s3Var.F != string) {
                                                z14 = false;
                                            }
                                            s3Var.N = z1111115 | z14;
                                            s3Var.F = string;
                                        }
                                        j5 j5Var11111111114 = o5Var.f10050j;
                                        o5.i(j5Var11111111114);
                                        j5Var11111111114.o();
                                        s3Var.N = false;
                                        if (cursorQuery.moveToNext()) {
                                            e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                        }
                                        cursorQuery.close();
                                        return s3Var;
                                    }
                                    n();
                                    if (!g8.s0(str)) {
                                        s3Var.Q(cursorQuery.getLong(30));
                                        s3Var.P(cursorQuery.getLong(31));
                                        ia.a();
                                        if (k().A(str, y.E0)) {
                                            r8.a();
                                            if (k().A(str, y.R0)) {
                                                x8.a();
                                                if (!k().A(str, y.M0)) {
                                                    x8.a();
                                                    if (k().A(str, y.Q0)) {
                                                        s3Var.q(cursorQuery.getInt(37));
                                                        s3Var.m(cursorQuery.getInt(38));
                                                    }
                                                    com.google.android.gms.internal.measurement.g8.a();
                                                    if (k().A(str, y.X0)) {
                                                        string = cursorQuery.getString(40);
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        j5 j5Var11111111115 = o5Var.f10050j;
                                                        o5.i(j5Var11111111115);
                                                        j5Var11111111115.o();
                                                        boolean z1111116 = s3Var.N;
                                                        if (s3Var.F != string) {
                                                            z14 = false;
                                                        }
                                                        s3Var.N = z1111116 | z14;
                                                        s3Var.F = string;
                                                    }
                                                    j5 j5Var11111111116 = o5Var.f10050j;
                                                    o5.i(j5Var11111111116);
                                                    j5Var11111111116.o();
                                                    s3Var.N = false;
                                                    if (cursorQuery.moveToNext()) {
                                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    return s3Var;
                                                }
                                                if (cursorQuery.isNull(34)) {
                                                    boolValueOf = null;
                                                } else {
                                                    if (cursorQuery.getInt(34) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    boolValueOf = Boolean.valueOf(z);
                                                }
                                                j5 j5Var11111111117 = o5Var.f10050j;
                                                o5.i(j5Var11111111117);
                                                j5Var11111111117.o();
                                                s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                                s3Var.f10163r = boolValueOf;
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var11111111118 = o5Var.f10050j;
                                                    o5.i(j5Var11111111118);
                                                    j5Var11111111118.o();
                                                    boolean z1111117 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z1111117 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var11111111119 = o5Var.f10050j;
                                                o5.i(j5Var11111111119);
                                                j5Var11111111119.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(33)) {
                                                z8 = false;
                                            } else {
                                                z8 = false;
                                            }
                                            j5 j5Var1212 = o5Var.f10050j;
                                            o5.i(j5Var1212);
                                            j5Var1212.o();
                                            boolean z1111118 = s3Var.N;
                                            if (s3Var.z != z8) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            s3Var.N = z1111118 | z9;
                                            s3Var.z = z8;
                                            x8.a();
                                            if (!k().A(str, y.M0)) {
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var111111111110 = o5Var.f10050j;
                                                    o5.i(j5Var111111111110);
                                                    j5Var111111111110.o();
                                                    boolean z1111119 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z1111119 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var111111111111 = o5Var.f10050j;
                                                o5.i(j5Var111111111111);
                                                j5Var111111111111.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(34)) {
                                                boolValueOf = null;
                                            } else {
                                                if (cursorQuery.getInt(34) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            j5 j5Var111111111112 = o5Var.f10050j;
                                            o5.i(j5Var111111111112);
                                            j5Var111111111112.o();
                                            s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                            s3Var.f10163r = boolValueOf;
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var111111111113 = o5Var.f10050j;
                                                o5.i(j5Var111111111113);
                                                j5Var111111111113.o();
                                                boolean z11111110 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z11111110 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var111111111114 = o5Var.f10050j;
                                            o5.i(j5Var111111111114);
                                            j5Var111111111114.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        i9 = cursorQuery.getInt(32);
                                        try {
                                            j5 j5Var1213 = o5Var.f10050j;
                                            o5.i(j5Var1213);
                                            j5Var1213.o();
                                            boolean z27 = s3Var.N;
                                            if (s3Var.f10170y != i9) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            s3Var.N = z27 | z10;
                                            s3Var.f10170y = i9;
                                            s3Var.r(cursorQuery.getLong(35));
                                            r8.a();
                                            if (k().A(str, y.R0)) {
                                                if (cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) {
                                                    z8 = false;
                                                } else {
                                                    z8 = true;
                                                }
                                                try {
                                                    j5 j5Var1214 = o5Var.f10050j;
                                                    o5.i(j5Var1214);
                                                    j5Var1214.o();
                                                    boolean z11111111 = s3Var.N;
                                                    if (s3Var.z != z8) {
                                                        z9 = true;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                    s3Var.N = z11111111 | z9;
                                                    s3Var.z = z8;
                                                    x8.a();
                                                    if (!k().A(str, y.M0)) {
                                                        x8.a();
                                                        if (k().A(str, y.Q0)) {
                                                            s3Var.q(cursorQuery.getInt(37));
                                                            s3Var.m(cursorQuery.getInt(38));
                                                        }
                                                        com.google.android.gms.internal.measurement.g8.a();
                                                        if (k().A(str, y.X0)) {
                                                            string = cursorQuery.getString(40);
                                                            if (string == null) {
                                                                string = "";
                                                            }
                                                            j5 j5Var111111111115 = o5Var.f10050j;
                                                            o5.i(j5Var111111111115);
                                                            j5Var111111111115.o();
                                                            boolean z11111112 = s3Var.N;
                                                            if (s3Var.F != string) {
                                                                z14 = false;
                                                            }
                                                            s3Var.N = z11111112 | z14;
                                                            s3Var.F = string;
                                                        }
                                                        j5 j5Var111111111116 = o5Var.f10050j;
                                                        o5.i(j5Var111111111116);
                                                        j5Var111111111116.o();
                                                        s3Var.N = false;
                                                        if (cursorQuery.moveToNext()) {
                                                            e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                        }
                                                        cursorQuery.close();
                                                        return s3Var;
                                                    }
                                                    if (cursorQuery.isNull(34)) {
                                                        boolValueOf = null;
                                                    } else {
                                                        if (cursorQuery.getInt(34) != 0) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        boolValueOf = Boolean.valueOf(z);
                                                    }
                                                    j5 j5Var111111111117 = o5Var.f10050j;
                                                    o5.i(j5Var111111111117);
                                                    j5Var111111111117.o();
                                                    s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                                    s3Var.f10163r = boolValueOf;
                                                    x8.a();
                                                    if (k().A(str, y.Q0)) {
                                                        s3Var.q(cursorQuery.getInt(37));
                                                        s3Var.m(cursorQuery.getInt(38));
                                                    }
                                                    com.google.android.gms.internal.measurement.g8.a();
                                                    if (k().A(str, y.X0)) {
                                                        string = cursorQuery.getString(40);
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        j5 j5Var111111111118 = o5Var.f10050j;
                                                        o5.i(j5Var111111111118);
                                                        j5Var111111111118.o();
                                                        boolean z11111113 = s3Var.N;
                                                        if (s3Var.F != string) {
                                                            z14 = false;
                                                        }
                                                        s3Var.N = z11111113 | z14;
                                                        s3Var.F = string;
                                                    }
                                                    j5 j5Var111111111119 = o5Var.f10050j;
                                                    o5.i(j5Var111111111119);
                                                    j5Var111111111119.o();
                                                    s3Var.N = false;
                                                    if (cursorQuery.moveToNext()) {
                                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    return s3Var;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    th = th;
                                                    cursor = cursorQuery;
                                                    if (cursor != null) {
                                                        throw th;
                                                    }
                                                    cursor.close();
                                                    throw th;
                                                }
                                            }
                                            x8.a();
                                            if (!k().A(str, y.M0)) {
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    try {
                                                        j5 j5Var1111111111110 = o5Var.f10050j;
                                                        o5.i(j5Var1111111111110);
                                                        j5Var1111111111110.o();
                                                        boolean z11111114 = s3Var.N;
                                                        if (s3Var.F != string) {
                                                            z14 = false;
                                                        }
                                                        s3Var.N = z11111114 | z14;
                                                        s3Var.F = string;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        th = th;
                                                        cursor = cursorQuery;
                                                        if (cursor != null) {
                                                            throw th;
                                                        }
                                                        cursor.close();
                                                        throw th;
                                                    }
                                                }
                                                try {
                                                    j5 j5Var1111111111111 = o5Var.f10050j;
                                                    o5.i(j5Var1111111111111);
                                                    j5Var1111111111111.o();
                                                    s3Var.N = false;
                                                    if (cursorQuery.moveToNext()) {
                                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    return s3Var;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    th = th;
                                                    cursor = cursorQuery;
                                                    if (cursor != null) {
                                                        throw th;
                                                    }
                                                    cursor.close();
                                                    throw th;
                                                }
                                            }
                                            if (cursorQuery.isNull(34)) {
                                                boolValueOf = null;
                                            } else {
                                                if (cursorQuery.getInt(34) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            try {
                                                j5 j5Var1111111111112 = o5Var.f10050j;
                                                o5.i(j5Var1111111111112);
                                                j5Var1111111111112.o();
                                                s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                                s3Var.f10163r = boolValueOf;
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var1111111111113 = o5Var.f10050j;
                                                    o5.i(j5Var1111111111113);
                                                    j5Var1111111111113.o();
                                                    boolean z11111115 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z11111115 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var1111111111114 = o5Var.f10050j;
                                                o5.i(j5Var1111111111114);
                                                j5Var1111111111114.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                th = th;
                                                cursor = cursorQuery;
                                                if (cursor != null) {
                                                    throw th;
                                                }
                                                cursor.close();
                                                throw th;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            th = th;
                                            cursor = cursorQuery;
                                            if (cursor != null) {
                                                throw th;
                                            }
                                            cursor.close();
                                            throw th;
                                        }
                                    }
                                    if (cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) {
                                        z11 = false;
                                    } else {
                                        z11 = true;
                                    }
                                    try {
                                        j5 j5Var23 = o5Var.f10050j;
                                        o5.i(j5Var23);
                                        j5Var23.o();
                                        boolean z28 = s3Var.N;
                                        if (s3Var.f10167v != z11) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        s3Var.N = z28 | z12;
                                        s3Var.f10167v = z11;
                                        s3Var.L(cursorQuery.getLong(39));
                                        if (k().A(null, y.f10350u0)) {
                                            s3Var.Q(cursorQuery.getLong(30));
                                            s3Var.P(cursorQuery.getLong(31));
                                            ia.a();
                                            if (k().A(str, y.E0)) {
                                                r8.a();
                                                if (k().A(str, y.R0)) {
                                                    x8.a();
                                                    if (!k().A(str, y.M0)) {
                                                        x8.a();
                                                        if (k().A(str, y.Q0)) {
                                                            s3Var.q(cursorQuery.getInt(37));
                                                            s3Var.m(cursorQuery.getInt(38));
                                                        }
                                                        com.google.android.gms.internal.measurement.g8.a();
                                                        if (k().A(str, y.X0)) {
                                                            string = cursorQuery.getString(40);
                                                            if (string == null) {
                                                                string = "";
                                                            }
                                                            j5 j5Var1111111111115 = o5Var.f10050j;
                                                            o5.i(j5Var1111111111115);
                                                            j5Var1111111111115.o();
                                                            boolean z11111116 = s3Var.N;
                                                            if (s3Var.F != string) {
                                                                z14 = false;
                                                            }
                                                            s3Var.N = z11111116 | z14;
                                                            s3Var.F = string;
                                                        }
                                                        j5 j5Var1111111111116 = o5Var.f10050j;
                                                        o5.i(j5Var1111111111116);
                                                        j5Var1111111111116.o();
                                                        s3Var.N = false;
                                                        if (cursorQuery.moveToNext()) {
                                                            e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                        }
                                                        cursorQuery.close();
                                                        return s3Var;
                                                    }
                                                    if (cursorQuery.isNull(34)) {
                                                        boolValueOf = null;
                                                    } else {
                                                        if (cursorQuery.getInt(34) != 0) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        boolValueOf = Boolean.valueOf(z);
                                                    }
                                                    j5 j5Var1111111111117 = o5Var.f10050j;
                                                    o5.i(j5Var1111111111117);
                                                    j5Var1111111111117.o();
                                                    s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                                    s3Var.f10163r = boolValueOf;
                                                    x8.a();
                                                    if (k().A(str, y.Q0)) {
                                                        s3Var.q(cursorQuery.getInt(37));
                                                        s3Var.m(cursorQuery.getInt(38));
                                                    }
                                                    com.google.android.gms.internal.measurement.g8.a();
                                                    if (k().A(str, y.X0)) {
                                                        string = cursorQuery.getString(40);
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        j5 j5Var1111111111118 = o5Var.f10050j;
                                                        o5.i(j5Var1111111111118);
                                                        j5Var1111111111118.o();
                                                        boolean z11111117 = s3Var.N;
                                                        if (s3Var.F != string) {
                                                            z14 = false;
                                                        }
                                                        s3Var.N = z11111117 | z14;
                                                        s3Var.F = string;
                                                    }
                                                    j5 j5Var1111111111119 = o5Var.f10050j;
                                                    o5.i(j5Var1111111111119);
                                                    j5Var1111111111119.o();
                                                    s3Var.N = false;
                                                    if (cursorQuery.moveToNext()) {
                                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    return s3Var;
                                                }
                                                if (cursorQuery.isNull(33)) {
                                                    z8 = false;
                                                } else {
                                                    z8 = false;
                                                }
                                                j5 j5Var1215 = o5Var.f10050j;
                                                o5.i(j5Var1215);
                                                j5Var1215.o();
                                                boolean z11111118 = s3Var.N;
                                                if (s3Var.z != z8) {
                                                    z9 = true;
                                                } else {
                                                    z9 = false;
                                                }
                                                s3Var.N = z11111118 | z9;
                                                s3Var.z = z8;
                                                x8.a();
                                                if (!k().A(str, y.M0)) {
                                                    x8.a();
                                                    if (k().A(str, y.Q0)) {
                                                        s3Var.q(cursorQuery.getInt(37));
                                                        s3Var.m(cursorQuery.getInt(38));
                                                    }
                                                    com.google.android.gms.internal.measurement.g8.a();
                                                    if (k().A(str, y.X0)) {
                                                        string = cursorQuery.getString(40);
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        j5 j5Var11111111111110 = o5Var.f10050j;
                                                        o5.i(j5Var11111111111110);
                                                        j5Var11111111111110.o();
                                                        boolean z11111119 = s3Var.N;
                                                        if (s3Var.F != string) {
                                                            z14 = false;
                                                        }
                                                        s3Var.N = z11111119 | z14;
                                                        s3Var.F = string;
                                                    }
                                                    j5 j5Var11111111111111 = o5Var.f10050j;
                                                    o5.i(j5Var11111111111111);
                                                    j5Var11111111111111.o();
                                                    s3Var.N = false;
                                                    if (cursorQuery.moveToNext()) {
                                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    return s3Var;
                                                }
                                                if (cursorQuery.isNull(34)) {
                                                    boolValueOf = null;
                                                } else {
                                                    if (cursorQuery.getInt(34) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    boolValueOf = Boolean.valueOf(z);
                                                }
                                                j5 j5Var11111111111112 = o5Var.f10050j;
                                                o5.i(j5Var11111111111112);
                                                j5Var11111111111112.o();
                                                s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                                s3Var.f10163r = boolValueOf;
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var11111111111113 = o5Var.f10050j;
                                                    o5.i(j5Var11111111111113);
                                                    j5Var11111111111113.o();
                                                    boolean z111111110 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z111111110 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var11111111111114 = o5Var.f10050j;
                                                o5.i(j5Var11111111111114);
                                                j5Var11111111111114.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            i9 = cursorQuery.getInt(32);
                                            j5 j5Var1216 = o5Var.f10050j;
                                            o5.i(j5Var1216);
                                            j5Var1216.o();
                                            boolean z29 = s3Var.N;
                                            if (s3Var.f10170y != i9) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            s3Var.N = z29 | z10;
                                            s3Var.f10170y = i9;
                                            s3Var.r(cursorQuery.getLong(35));
                                            r8.a();
                                            if (k().A(str, y.R0)) {
                                                x8.a();
                                                if (!k().A(str, y.M0)) {
                                                    x8.a();
                                                    if (k().A(str, y.Q0)) {
                                                        s3Var.q(cursorQuery.getInt(37));
                                                        s3Var.m(cursorQuery.getInt(38));
                                                    }
                                                    com.google.android.gms.internal.measurement.g8.a();
                                                    if (k().A(str, y.X0)) {
                                                        string = cursorQuery.getString(40);
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        j5 j5Var11111111111115 = o5Var.f10050j;
                                                        o5.i(j5Var11111111111115);
                                                        j5Var11111111111115.o();
                                                        boolean z111111111 = s3Var.N;
                                                        if (s3Var.F != string) {
                                                            z14 = false;
                                                        }
                                                        s3Var.N = z111111111 | z14;
                                                        s3Var.F = string;
                                                    }
                                                    j5 j5Var11111111111116 = o5Var.f10050j;
                                                    o5.i(j5Var11111111111116);
                                                    j5Var11111111111116.o();
                                                    s3Var.N = false;
                                                    if (cursorQuery.moveToNext()) {
                                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    return s3Var;
                                                }
                                                if (cursorQuery.isNull(34)) {
                                                    boolValueOf = null;
                                                } else {
                                                    if (cursorQuery.getInt(34) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    boolValueOf = Boolean.valueOf(z);
                                                }
                                                j5 j5Var11111111111117 = o5Var.f10050j;
                                                o5.i(j5Var11111111111117);
                                                j5Var11111111111117.o();
                                                s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                                s3Var.f10163r = boolValueOf;
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var11111111111118 = o5Var.f10050j;
                                                    o5.i(j5Var11111111111118);
                                                    j5Var11111111111118.o();
                                                    boolean z111111112 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z111111112 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var11111111111119 = o5Var.f10050j;
                                                o5.i(j5Var11111111111119);
                                                j5Var11111111111119.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(33)) {
                                                z8 = false;
                                            } else {
                                                z8 = false;
                                            }
                                            j5 j5Var1217 = o5Var.f10050j;
                                            o5.i(j5Var1217);
                                            j5Var1217.o();
                                            boolean z111111113 = s3Var.N;
                                            if (s3Var.z != z8) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            s3Var.N = z111111113 | z9;
                                            s3Var.z = z8;
                                            x8.a();
                                            if (!k().A(str, y.M0)) {
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var111111111111110 = o5Var.f10050j;
                                                    o5.i(j5Var111111111111110);
                                                    j5Var111111111111110.o();
                                                    boolean z111111114 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z111111114 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var111111111111111 = o5Var.f10050j;
                                                o5.i(j5Var111111111111111);
                                                j5Var111111111111111.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(34)) {
                                                boolValueOf = null;
                                            } else {
                                                if (cursorQuery.getInt(34) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            j5 j5Var111111111111112 = o5Var.f10050j;
                                            o5.i(j5Var111111111111112);
                                            j5Var111111111111112.o();
                                            s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                            s3Var.f10163r = boolValueOf;
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var111111111111113 = o5Var.f10050j;
                                                o5.i(j5Var111111111111113);
                                                j5Var111111111111113.o();
                                                boolean z111111115 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z111111115 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var111111111111114 = o5Var.f10050j;
                                            o5.i(j5Var111111111111114);
                                            j5Var111111111111114.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        }
                                        string2 = cursorQuery.getString(36);
                                        try {
                                            j5 j5Var24 = o5Var.f10050j;
                                            o5.i(j5Var24);
                                            j5Var24.o();
                                            boolean z210 = s3Var.N;
                                            if (s3Var.B != string2) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            s3Var.N = z210 | z13;
                                            s3Var.B = string2;
                                            s3Var.Q(cursorQuery.getLong(30));
                                            s3Var.P(cursorQuery.getLong(31));
                                            ia.a();
                                            if (k().A(str, y.E0)) {
                                                r8.a();
                                                if (k().A(str, y.R0)) {
                                                    x8.a();
                                                    if (!k().A(str, y.M0)) {
                                                        x8.a();
                                                        if (k().A(str, y.Q0)) {
                                                            s3Var.q(cursorQuery.getInt(37));
                                                            s3Var.m(cursorQuery.getInt(38));
                                                        }
                                                        com.google.android.gms.internal.measurement.g8.a();
                                                        if (k().A(str, y.X0)) {
                                                            string = cursorQuery.getString(40);
                                                            if (string == null) {
                                                                string = "";
                                                            }
                                                            j5 j5Var111111111111115 = o5Var.f10050j;
                                                            o5.i(j5Var111111111111115);
                                                            j5Var111111111111115.o();
                                                            boolean z111111116 = s3Var.N;
                                                            if (s3Var.F != string) {
                                                                z14 = false;
                                                            }
                                                            s3Var.N = z111111116 | z14;
                                                            s3Var.F = string;
                                                        }
                                                        j5 j5Var111111111111116 = o5Var.f10050j;
                                                        o5.i(j5Var111111111111116);
                                                        j5Var111111111111116.o();
                                                        s3Var.N = false;
                                                        if (cursorQuery.moveToNext()) {
                                                            e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                        }
                                                        cursorQuery.close();
                                                        return s3Var;
                                                    }
                                                    if (cursorQuery.isNull(34)) {
                                                        boolValueOf = null;
                                                    } else {
                                                        if (cursorQuery.getInt(34) != 0) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        boolValueOf = Boolean.valueOf(z);
                                                    }
                                                    j5 j5Var111111111111117 = o5Var.f10050j;
                                                    o5.i(j5Var111111111111117);
                                                    j5Var111111111111117.o();
                                                    s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                                    s3Var.f10163r = boolValueOf;
                                                    x8.a();
                                                    if (k().A(str, y.Q0)) {
                                                        s3Var.q(cursorQuery.getInt(37));
                                                        s3Var.m(cursorQuery.getInt(38));
                                                    }
                                                    com.google.android.gms.internal.measurement.g8.a();
                                                    if (k().A(str, y.X0)) {
                                                        string = cursorQuery.getString(40);
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        j5 j5Var111111111111118 = o5Var.f10050j;
                                                        o5.i(j5Var111111111111118);
                                                        j5Var111111111111118.o();
                                                        boolean z111111117 = s3Var.N;
                                                        if (s3Var.F != string) {
                                                            z14 = false;
                                                        }
                                                        s3Var.N = z111111117 | z14;
                                                        s3Var.F = string;
                                                    }
                                                    j5 j5Var111111111111119 = o5Var.f10050j;
                                                    o5.i(j5Var111111111111119);
                                                    j5Var111111111111119.o();
                                                    s3Var.N = false;
                                                    if (cursorQuery.moveToNext()) {
                                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    return s3Var;
                                                }
                                                if (cursorQuery.isNull(33)) {
                                                    z8 = false;
                                                } else {
                                                    z8 = false;
                                                }
                                                j5 j5Var1218 = o5Var.f10050j;
                                                o5.i(j5Var1218);
                                                j5Var1218.o();
                                                boolean z111111118 = s3Var.N;
                                                if (s3Var.z != z8) {
                                                    z9 = true;
                                                } else {
                                                    z9 = false;
                                                }
                                                s3Var.N = z111111118 | z9;
                                                s3Var.z = z8;
                                                x8.a();
                                                if (!k().A(str, y.M0)) {
                                                    x8.a();
                                                    if (k().A(str, y.Q0)) {
                                                        s3Var.q(cursorQuery.getInt(37));
                                                        s3Var.m(cursorQuery.getInt(38));
                                                    }
                                                    com.google.android.gms.internal.measurement.g8.a();
                                                    if (k().A(str, y.X0)) {
                                                        string = cursorQuery.getString(40);
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        j5 j5Var1111111111111110 = o5Var.f10050j;
                                                        o5.i(j5Var1111111111111110);
                                                        j5Var1111111111111110.o();
                                                        boolean z111111119 = s3Var.N;
                                                        if (s3Var.F != string) {
                                                            z14 = false;
                                                        }
                                                        s3Var.N = z111111119 | z14;
                                                        s3Var.F = string;
                                                    }
                                                    j5 j5Var1111111111111111 = o5Var.f10050j;
                                                    o5.i(j5Var1111111111111111);
                                                    j5Var1111111111111111.o();
                                                    s3Var.N = false;
                                                    if (cursorQuery.moveToNext()) {
                                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    return s3Var;
                                                }
                                                if (cursorQuery.isNull(34)) {
                                                    boolValueOf = null;
                                                } else {
                                                    if (cursorQuery.getInt(34) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    boolValueOf = Boolean.valueOf(z);
                                                }
                                                j5 j5Var1111111111111112 = o5Var.f10050j;
                                                o5.i(j5Var1111111111111112);
                                                j5Var1111111111111112.o();
                                                s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                                s3Var.f10163r = boolValueOf;
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var1111111111111113 = o5Var.f10050j;
                                                    o5.i(j5Var1111111111111113);
                                                    j5Var1111111111111113.o();
                                                    boolean z1111111110 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z1111111110 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var1111111111111114 = o5Var.f10050j;
                                                o5.i(j5Var1111111111111114);
                                                j5Var1111111111111114.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            i9 = cursorQuery.getInt(32);
                                            j5 j5Var1219 = o5Var.f10050j;
                                            o5.i(j5Var1219);
                                            j5Var1219.o();
                                            boolean z211 = s3Var.N;
                                            if (s3Var.f10170y != i9) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            s3Var.N = z211 | z10;
                                            s3Var.f10170y = i9;
                                            s3Var.r(cursorQuery.getLong(35));
                                            r8.a();
                                            if (k().A(str, y.R0)) {
                                                x8.a();
                                                if (!k().A(str, y.M0)) {
                                                    x8.a();
                                                    if (k().A(str, y.Q0)) {
                                                        s3Var.q(cursorQuery.getInt(37));
                                                        s3Var.m(cursorQuery.getInt(38));
                                                    }
                                                    com.google.android.gms.internal.measurement.g8.a();
                                                    if (k().A(str, y.X0)) {
                                                        string = cursorQuery.getString(40);
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        j5 j5Var1111111111111115 = o5Var.f10050j;
                                                        o5.i(j5Var1111111111111115);
                                                        j5Var1111111111111115.o();
                                                        boolean z1111111111 = s3Var.N;
                                                        if (s3Var.F != string) {
                                                            z14 = false;
                                                        }
                                                        s3Var.N = z1111111111 | z14;
                                                        s3Var.F = string;
                                                    }
                                                    j5 j5Var1111111111111116 = o5Var.f10050j;
                                                    o5.i(j5Var1111111111111116);
                                                    j5Var1111111111111116.o();
                                                    s3Var.N = false;
                                                    if (cursorQuery.moveToNext()) {
                                                        e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    return s3Var;
                                                }
                                                if (cursorQuery.isNull(34)) {
                                                    boolValueOf = null;
                                                } else {
                                                    if (cursorQuery.getInt(34) != 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    boolValueOf = Boolean.valueOf(z);
                                                }
                                                j5 j5Var1111111111111117 = o5Var.f10050j;
                                                o5.i(j5Var1111111111111117);
                                                j5Var1111111111111117.o();
                                                s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                                s3Var.f10163r = boolValueOf;
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var1111111111111118 = o5Var.f10050j;
                                                    o5.i(j5Var1111111111111118);
                                                    j5Var1111111111111118.o();
                                                    boolean z1111111112 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z1111111112 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var1111111111111119 = o5Var.f10050j;
                                                o5.i(j5Var1111111111111119);
                                                j5Var1111111111111119.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(33)) {
                                                z8 = false;
                                            } else {
                                                z8 = false;
                                            }
                                            j5 j5Var12110 = o5Var.f10050j;
                                            o5.i(j5Var12110);
                                            j5Var12110.o();
                                            boolean z1111111113 = s3Var.N;
                                            if (s3Var.z != z8) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            s3Var.N = z1111111113 | z9;
                                            s3Var.z = z8;
                                            x8.a();
                                            if (!k().A(str, y.M0)) {
                                                x8.a();
                                                if (k().A(str, y.Q0)) {
                                                    s3Var.q(cursorQuery.getInt(37));
                                                    s3Var.m(cursorQuery.getInt(38));
                                                }
                                                com.google.android.gms.internal.measurement.g8.a();
                                                if (k().A(str, y.X0)) {
                                                    string = cursorQuery.getString(40);
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    j5 j5Var11111111111111110 = o5Var.f10050j;
                                                    o5.i(j5Var11111111111111110);
                                                    j5Var11111111111111110.o();
                                                    boolean z1111111114 = s3Var.N;
                                                    if (s3Var.F != string) {
                                                        z14 = false;
                                                    }
                                                    s3Var.N = z1111111114 | z14;
                                                    s3Var.F = string;
                                                }
                                                j5 j5Var11111111111111111 = o5Var.f10050j;
                                                o5.i(j5Var11111111111111111);
                                                j5Var11111111111111111.o();
                                                s3Var.N = false;
                                                if (cursorQuery.moveToNext()) {
                                                    e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                                }
                                                cursorQuery.close();
                                                return s3Var;
                                            }
                                            if (cursorQuery.isNull(34)) {
                                                boolValueOf = null;
                                            } else {
                                                if (cursorQuery.getInt(34) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z);
                                            }
                                            j5 j5Var11111111111111112 = o5Var.f10050j;
                                            o5.i(j5Var11111111111111112);
                                            j5Var11111111111111112.o();
                                            s3Var.N |= !Objects.equals(s3Var.f10163r, boolValueOf);
                                            s3Var.f10163r = boolValueOf;
                                            x8.a();
                                            if (k().A(str, y.Q0)) {
                                                s3Var.q(cursorQuery.getInt(37));
                                                s3Var.m(cursorQuery.getInt(38));
                                            }
                                            com.google.android.gms.internal.measurement.g8.a();
                                            if (k().A(str, y.X0)) {
                                                string = cursorQuery.getString(40);
                                                if (string == null) {
                                                    string = "";
                                                }
                                                j5 j5Var11111111111111113 = o5Var.f10050j;
                                                o5.i(j5Var11111111111111113);
                                                j5Var11111111111111113.o();
                                                boolean z1111111115 = s3Var.N;
                                                if (s3Var.F != string) {
                                                    z14 = false;
                                                }
                                                s3Var.N = z1111111115 | z14;
                                                s3Var.F = string;
                                            }
                                            j5 j5Var11111111111111114 = o5Var.f10050j;
                                            o5.i(j5Var11111111111111114);
                                            j5Var11111111111111114.o();
                                            s3Var.N = false;
                                            if (cursorQuery.moveToNext()) {
                                                e().f10082f.c(p4.u(str), "Got multiple records for app, expected one. appId");
                                            }
                                            cursorQuery.close();
                                            return s3Var;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            th = th;
                                            cursor = cursorQuery;
                                            if (cursor != null) {
                                                throw th;
                                            }
                                            cursor.close();
                                            throw th;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    th = th;
                                    cursor = cursorQuery;
                                    if (cursor != null) {
                                        throw th;
                                    }
                                    cursor.close();
                                    throw th;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                        }
                    } catch (SQLiteException e9) {
                        e = e9;
                        sQLiteException = e;
                        e().f10082f.b(p4.u(str), sQLiteException, "Error querying app. appId");
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                } catch (Throwable th12) {
                    th = th12;
                }
                if (cursor != null) {
                    throw th;
                }
                cursor.close();
                throw th;
            } catch (SQLiteException e10) {
                e = e10;
            } catch (Throwable th13) {
                th = th13;
            }
            sQLiteException = e;
        } catch (SQLiteException e11) {
            sQLiteException = e11;
            cursorQuery = null;
        } catch (Throwable th14) {
            th = th14;
        }
        e().f10082f.b(p4.u(str), sQLiteException, "Error querying app. appId");
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final e8 f0(String str, String str2) {
        Cursor cursorQuery;
        q4.a.r(str);
        q4.a.r(str2);
        o();
        s();
        Cursor cursor = null;
        try {
            cursorQuery = v().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j5 = cursorQuery.getLong(0);
                    Object objA = A(cursorQuery, 1);
                    if (objA == null) {
                        cursorQuery.close();
                        return null;
                    }
                    e8 e8Var = new e8(str, cursorQuery.getString(2), str2, j5, objA);
                    if (cursorQuery.moveToNext()) {
                        e().f10082f.c(p4.u(str), "Got multiple records for user property, expected one. appId");
                    }
                    cursorQuery.close();
                    return e8Var;
                } catch (SQLiteException e9) {
                    e = e9;
                    e().f10082f.e("Error querying user property. appId", p4.u(str), l().g(str2), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
            }
        } catch (SQLiteException e10) {
            e = e10;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
        th = th;
        cursor = cursorQuery;
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    public final Map g0(String str, String str2) throws Throwable {
        s();
        o();
        q4.a.r(str);
        q4.a.r(str2);
        o.b bVar = new o.b();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = v().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        Map mapEmptyMap = Collections.emptyMap();
                        cursorQuery.close();
                        return mapEmptyMap;
                    }
                    do {
                        try {
                            com.google.android.gms.internal.measurement.w1 w1Var = (com.google.android.gms.internal.measurement.w1) ((com.google.android.gms.internal.measurement.v1) b8.B(com.google.android.gms.internal.measurement.w1.w(), cursorQuery.getBlob(1))).b();
                            int i9 = cursorQuery.getInt(0);
                            List arrayList = (List) bVar.getOrDefault(Integer.valueOf(i9), null);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                bVar.put(Integer.valueOf(i9), arrayList);
                            }
                            arrayList.add(w1Var);
                        } catch (IOException e9) {
                            e().f10082f.b(p4.u(str), e9, "Failed to merge filter. appId");
                        }
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                    return bVar;
                } catch (SQLiteException e10) {
                    e = e10;
                    cursor = cursorQuery;
                    e().f10082f.b(p4.u(str), e, "Database error querying filters. appId");
                    Map mapEmptyMap2 = Collections.emptyMap();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return mapEmptyMap2;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (SQLiteException e11) {
            e = e11;
        }
    }

    public final Map h0(String str, String str2) throws Throwable {
        s();
        o();
        q4.a.r(str);
        q4.a.r(str2);
        o.b bVar = new o.b();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = v().query("property_filters", new String[]{"audience_id", "data"}, "app_id=? AND property_name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        Map mapEmptyMap = Collections.emptyMap();
                        cursorQuery.close();
                        return mapEmptyMap;
                    }
                    do {
                        try {
                            com.google.android.gms.internal.measurement.d2 d2Var = (com.google.android.gms.internal.measurement.d2) ((com.google.android.gms.internal.measurement.c2) b8.B(com.google.android.gms.internal.measurement.d2.u(), cursorQuery.getBlob(1))).b();
                            int i9 = cursorQuery.getInt(0);
                            List arrayList = (List) bVar.getOrDefault(Integer.valueOf(i9), null);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                bVar.put(Integer.valueOf(i9), arrayList);
                            }
                            arrayList.add(d2Var);
                        } catch (IOException e9) {
                            e().f10082f.b(p4.u(str), e9, "Failed to merge filter");
                        }
                    } while (cursorQuery.moveToNext());
                    cursorQuery.close();
                    return bVar;
                } catch (SQLiteException e10) {
                    e = e10;
                    cursor = cursorQuery;
                    e().f10082f.b(p4.u(str), e, "Database error querying filters. appId");
                    Map mapEmptyMap2 = Collections.emptyMap();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return mapEmptyMap2;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (SQLiteException e11) {
            e = e11;
        }
    }

    public final void i0(String str, String str2) {
        q4.a.r(str);
        q4.a.r(str2);
        o();
        s();
        try {
            v().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e9) {
            p4 p4VarE = e();
            p4VarE.f10082f.e("Error deleting user property. appId", p4.u(str), l().g(str2), e9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    public final List j0(String str) throws Throwable {
        q4.a.r(str);
        o();
        s();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            cursorQuery = v().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return arrayList;
            }
            do {
                String string = cursorQuery.getString(0);
                String string2 = cursorQuery.getString(1);
                if (string2 == null) {
                    string2 = "";
                }
                String str2 = string2;
                long j5 = cursorQuery.getLong(2);
                try {
                    try {
                        Object objA = A(cursorQuery, 3);
                        if (objA == null) {
                            e().f10082f.c(p4.u(str), "Read invalid user property value, ignoring it. appId");
                        } else {
                            arrayList.add(new e8(str, str2, string, j5, objA));
                        }
                    } catch (SQLiteException e9) {
                        e = e9;
                        e().f10082f.b(p4.u(str), e, "Error querying user properties. appId");
                        List listEmptyList = Collections.emptyList();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return listEmptyList;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } while (cursorQuery.moveToNext());
            cursorQuery.close();
            return arrayList;
        } catch (SQLiteException e10) {
            e = e10;
        } catch (Throwable th2) {
            th = th2;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        e().f10082f.b(p4.u(str), e, "Error querying user properties. appId");
        List listEmptyList2 = Collections.emptyList();
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return listEmptyList2;
    }

    public final void k0() {
        s();
        v().beginTransaction();
    }

    public final void l0() {
        s();
        v().endTransaction();
    }

    public final void m0() {
        o();
        s();
        if (b().getDatabasePath("google_app_measurement.db").exists()) {
            y7 y7Var = this.f10203b;
            long jA = y7Var.f10389i.f9897e.a();
            ((p4.b) g()).getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jA) > ((Long) y.z.a(null)).longValue()) {
                y7Var.f10389i.f9897e.b(jElapsedRealtime);
                o();
                s();
                if (b().getDatabasePath("google_app_measurement.db").exists()) {
                    SQLiteDatabase sQLiteDatabaseV = v();
                    ((p4.b) g()).getClass();
                    int iDelete = sQLiteDatabaseV.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(f.C())});
                    if (iDelete > 0) {
                        p4 p4VarE = e();
                        p4VarE.f10090n.c(Integer.valueOf(iDelete), "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
    }

    public final void n0() {
        s();
        v().setTransactionSuccessful();
    }

    @Override // w4.s7
    public final boolean u() {
        return false;
    }

    public final SQLiteDatabase v() {
        o();
        try {
            return this.f9956d.getWritableDatabase();
        } catch (SQLiteException e9) {
            e().f10085i.c(e9, "Error opening database");
            throw e9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.database.Cursor] */
    public final String w() {
        Throwable th;
        Cursor cursorRawQuery;
        ?? V = v();
        try {
            try {
                cursorRawQuery = V.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                } catch (SQLiteException e9) {
                    e = e9;
                    e().f10082f.c(e, "Database error getting next bundle app id");
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (V != 0) {
                    V.close();
                }
                throw th;
            }
        } catch (SQLiteException e10) {
            e = e10;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            V = 0;
            if (V != 0) {
                V.close();
            }
            throw th;
        }
    }

    public final long x(com.google.android.gms.internal.measurement.p3 p3Var) {
        o();
        s();
        q4.a.r(p3Var.X1());
        byte[] bArrC = p3Var.c();
        long jW = p().w(bArrC);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", p3Var.X1());
        contentValues.put("metadata_fingerprint", Long.valueOf(jW));
        contentValues.put("metadata", bArrC);
        try {
            v().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return jW;
        } catch (SQLiteException e9) {
            p4 p4VarE = e();
            p4VarE.f10082f.b(p4.u(p3Var.X1()), e9, "Error storing raw event metadata. appId");
            throw e9;
        }
    }

    public final long y(String str) {
        q4.a.r(str);
        o();
        s();
        try {
            return v().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, k().t(str, y.f10341q))))});
        } catch (SQLiteException e9) {
            e().f10082f.b(p4.u(str), e9, "Error deleting over the limit events. appId");
            return 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e  */
    public final long z(String str, String[] strArr, long j5) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = v().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j5;
                }
                long j9 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j9;
            } catch (SQLiteException e9) {
                e().f10082f.b(str, e9, "Database error");
                throw e9;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }
}
