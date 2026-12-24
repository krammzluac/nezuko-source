package w4;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10193a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f10197e;

    public t4(long j5, Bundle bundle, String str, String str2) {
        this.f10195c = str;
        this.f10196d = str2;
        this.f10197e = bundle;
        this.f10194b = j5;
    }

    public static t4 c(w wVar) {
        String str = wVar.f10253s;
        String str2 = wVar.f10255u;
        return new t4(wVar.f10256v, wVar.f10254t.d(), str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d7  */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00b0: MOVE (r7 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:177), block:B:28:0x00b0 */
    public final com.google.android.gms.internal.measurement.g3 a(com.google.android.gms.internal.measurement.g3 g3Var, String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        Pair pairCreate;
        Object obj;
        String strF = g3Var.F();
        List listG = g3Var.G();
        ((h8) this.f10197e).p();
        Long l9 = (Long) b8.X(g3Var, "_eid");
        boolean z = l9 != null;
        if (z && strF.equals("_ep")) {
            q4.a.v(l9);
            ((h8) this.f10197e).p();
            String str2 = (String) b8.X(g3Var, "_en");
            Cursor cursor2 = null;
            if (TextUtils.isEmpty(str2)) {
                ((h8) this.f10197e).e().f10083g.c(l9, "Extra parameter without an event name. eventId");
                return null;
            }
            if (((com.google.android.gms.internal.measurement.g3) this.f10195c) == null || ((Long) this.f10196d) == null || l9.longValue() != ((Long) this.f10196d).longValue()) {
                l lVarQ = ((h8) this.f10197e).q();
                lVarQ.o();
                lVarQ.s();
                try {
                    try {
                        cursorRawQuery = lVarQ.v().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, String.valueOf(l9)});
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                try {
                                    pairCreate = Pair.create((com.google.android.gms.internal.measurement.g3) ((com.google.android.gms.internal.measurement.f3) b8.B(com.google.android.gms.internal.measurement.g3.E(), cursorRawQuery.getBlob(0))).b(), Long.valueOf(cursorRawQuery.getLong(1)));
                                    cursorRawQuery.close();
                                } catch (IOException e9) {
                                    lVarQ.e().f10082f.e("Failed to merge main event. appId, eventId", p4.u(str), l9, e9);
                                    cursorRawQuery.close();
                                    pairCreate = null;
                                }
                                if (pairCreate != null || (obj = pairCreate.first) == null) {
                                    ((h8) this.f10197e).e().f10083g.b(str2, l9, "Extra parameter without existing main event. eventName, eventId");
                                    return null;
                                }
                                this.f10195c = (com.google.android.gms.internal.measurement.g3) obj;
                                this.f10194b = ((Long) pairCreate.second).longValue();
                                ((h8) this.f10197e).p();
                                this.f10196d = (Long) b8.X((com.google.android.gms.internal.measurement.g3) this.f10195c, "_eid");
                            } else {
                                lVarQ.e().f10090n.d("Main event not found");
                            }
                        } catch (SQLiteException e10) {
                            e = e10;
                            lVarQ.e().f10082f.c(e, "Error selecting main event");
                            if (cursorRawQuery != null) {
                            }
                            pairCreate = null;
                            if (pairCreate != null) {
                            }
                            ((h8) this.f10197e).e().f10083g.b(str2, l9, "Extra parameter without existing main event. eventName, eventId");
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    cursorRawQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
                cursorRawQuery.close();
                pairCreate = null;
                if (pairCreate != null) {
                }
                ((h8) this.f10197e).e().f10083g.b(str2, l9, "Extra parameter without existing main event. eventName, eventId");
                return null;
            }
            long j5 = this.f10194b - 1;
            this.f10194b = j5;
            if (j5 <= 0) {
                l lVarQ2 = ((h8) this.f10197e).q();
                lVarQ2.o();
                lVarQ2.e().f10090n.c(str, "Clearing complex main event info. appId");
                try {
                    lVarQ2.v().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                } catch (SQLiteException e12) {
                    lVarQ2.e().f10082f.c(e12, "Error clearing complex main event");
                }
            } else {
                ((h8) this.f10197e).q().K(str, l9, this.f10194b, (com.google.android.gms.internal.measurement.g3) this.f10195c);
            }
            ArrayList arrayList = new ArrayList();
            for (com.google.android.gms.internal.measurement.k3 k3Var : ((com.google.android.gms.internal.measurement.g3) this.f10195c).G()) {
                ((h8) this.f10197e).p();
                if (b8.A(g3Var, k3Var.G()) == null) {
                    arrayList.add(k3Var);
                }
            }
            if (arrayList.isEmpty()) {
                ((h8) this.f10197e).e().f10083g.c(str2, "No unique parameters in main event. eventName");
            } else {
                arrayList.addAll(listG);
                listG = arrayList;
            }
            strF = str2;
        } else if (z) {
            this.f10196d = l9;
            this.f10195c = g3Var;
            ((h8) this.f10197e).p();
            Serializable serializableX = b8.X(g3Var, "_epc");
            long jLongValue = ((Long) (serializableX != null ? serializableX : 0L)).longValue();
            this.f10194b = jLongValue;
            if (jLongValue <= 0) {
                ((h8) this.f10197e).e().f10083g.c(strF, "Complex event with zero extra param count. eventName");
            } else {
                l lVarQ3 = ((h8) this.f10197e).q();
                q4.a.v(l9);
                lVarQ3.K(str, l9, this.f10194b, g3Var);
            }
        }
        com.google.android.gms.internal.measurement.f3 f3Var = (com.google.android.gms.internal.measurement.f3) g3Var.m();
        f3Var.d();
        com.google.android.gms.internal.measurement.g3.z((com.google.android.gms.internal.measurement.g3) f3Var.f2757t, strF);
        f3Var.d();
        com.google.android.gms.internal.measurement.g3.v((com.google.android.gms.internal.measurement.g3) f3Var.f2757t);
        f3Var.d();
        com.google.android.gms.internal.measurement.g3.y((com.google.android.gms.internal.measurement.g3) f3Var.f2757t, listG);
        return (com.google.android.gms.internal.measurement.g3) f3Var.b();
    }

    public final w b() {
        return new w((String) this.f10195c, new u(new Bundle((Bundle) this.f10197e)), (String) this.f10196d, this.f10194b);
    }

    public final String toString() {
        switch (this.f10193a) {
            case 0:
                return "origin=" + ((String) this.f10196d) + ",name=" + ((String) this.f10195c) + ",params=" + String.valueOf((Bundle) this.f10197e);
            default:
                return super.toString();
        }
    }

    public t4(h8 h8Var) {
        this.f10197e = h8Var;
    }

    public /* synthetic */ t4(h8 h8Var, int i9) {
        this(h8Var);
    }
}
