package w4;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.ia;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class v5 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q5 f10242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n4.a f10243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f10244d;

    public /* synthetic */ v5(q5 q5Var, n4.a aVar, Object obj, int i9) {
        this.f10241a = i9;
        this.f10243c = aVar;
        this.f10244d = obj;
        this.f10242b = q5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        int i9 = this.f10241a;
        q5 q5Var = this.f10242b;
        switch (i9) {
            case 0:
                q5Var.f10110a.W();
                t6 t6Var = q5Var.f10110a.f10388h;
                y7.w(t6Var);
                t6Var.o();
                ((o5) t6Var.f7062a).getClass();
                throw new IllegalStateException("Unexpected call on client side");
            default:
                q5Var.f10110a.W();
                u7 u7Var = (u7) this.f10243c;
                Bundle bundle = (Bundle) this.f10244d;
                y7 y7Var = q5Var.f10110a;
                y7Var.f().o();
                ia.a();
                if (!y7Var.Q().A(u7Var.f10216s, y.E0) || (str = u7Var.f10216s) == null) {
                    return new ArrayList();
                }
                if (bundle != null) {
                    int[] intArray = bundle.getIntArray("uriSources");
                    long[] longArray = bundle.getLongArray("uriTimestamps");
                    if (intArray != null) {
                        if (longArray == null || longArray.length != intArray.length) {
                            y7Var.e().f10082f.d("Uri sources and timestamps do not match");
                        } else {
                            for (int i10 = 0; i10 < intArray.length; i10++) {
                                l lVar = y7Var.f10383c;
                                y7.w(lVar);
                                int i11 = intArray[i10];
                                long j5 = longArray[i10];
                                q4.a.r(str);
                                lVar.o();
                                lVar.s();
                                try {
                                    int iDelete = lVar.v().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i11), String.valueOf(j5)});
                                    lVar.e().f10090n.e("Pruned " + iDelete + " trigger URIs. appId, source, timestamp", str, Integer.valueOf(i11), Long.valueOf(j5));
                                } catch (SQLiteException e9) {
                                    lVar.e().f10082f.b(p4.u(str), e9, "Error pruning trigger URIs. appId");
                                }
                            }
                        }
                    }
                }
                l lVar2 = y7Var.f10383c;
                y7.w(lVar2);
                q4.a.r(str);
                lVar2.o();
                lVar2.s();
                ArrayList arrayList = new ArrayList();
                Cursor cursorQuery = null;
                try {
                    try {
                        cursorQuery = lVar2.v().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str}, null, null, "rowid", null);
                        if (cursorQuery.moveToFirst()) {
                            do {
                                String string = cursorQuery.getString(0);
                                if (string == null) {
                                    string = "";
                                }
                                arrayList.add(new q7(cursorQuery.getInt(2), cursorQuery.getLong(1), string));
                                break;
                            } while (cursorQuery.moveToNext());
                        }
                        cursorQuery.close();
                        return arrayList;
                    } catch (SQLiteException e10) {
                        lVar2.e().f10082f.b(p4.u(str), e10, "Error querying trigger uris. appId");
                        List listEmptyList = Collections.emptyList();
                        if (cursorQuery == null) {
                            return listEmptyList;
                        }
                        cursorQuery.close();
                        return listEmptyList;
                    }
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
        }
    }
}
