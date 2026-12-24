package h;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.emoji2.text.a0;
import androidx.fragment.app.o0;
import androidx.fragment.app.q0;
import androidx.fragment.app.r;
import androidx.fragment.app.r0;
import b1.s;
import com.google.android.gms.internal.measurement.d4;
import com.google.android.gms.internal.measurement.ia;
import com.google.android.gms.internal.measurement.j1;
import com.google.android.gms.internal.measurement.r4;
import com.google.android.gms.internal.measurement.rb;
import com.google.android.gms.internal.measurement.z5;
import i.f0;
import i.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m4.x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import w4.x4;
import w4.y;

/* JADX INFO: loaded from: classes.dex */
public final class h implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h f4732e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4736d;

    public h(int i9) {
        if (i9 == 2) {
            this.f4733a = new y1.e(10, 1);
            this.f4736d = new o.k();
            this.f4735c = new ArrayList();
            this.f4734b = new HashSet();
            return;
        }
        if (i9 == 9) {
            this.f4733a = new Object();
            this.f4734b = new Handler(Looper.getMainLooper(), new x(this));
            return;
        }
        if (i9 == 4) {
            this.f4735c = new ArrayList();
            this.f4733a = new HashMap();
            this.f4734b = new HashMap();
            return;
        }
        if (i9 == 5) {
            this.f4733a = new o.b();
            this.f4734b = new SparseArray();
            this.f4735c = new o.e();
            this.f4736d = new o.b();
            return;
        }
        if (i9 != 6) {
            this.f4733a = new y1.e(256, 0);
            this.f4734b = new y1.e(256, 0);
            this.f4735c = new y1.e(256, 0);
            this.f4736d = new y1.g[32];
            return;
        }
        r4 r4Var = new r4(8);
        this.f4733a = r4Var;
        h hVar = new h((h) null, r4Var);
        this.f4735c = hVar;
        this.f4734b = hVar.x();
        s sVar = new s(2);
        this.f4736d = sVar;
        ((h) this.f4735c).B("require", new rb(sVar));
        s sVar2 = (s) this.f4736d;
        sVar2.f2229a.put("internal.platform", j1.f2965a);
        ((h) this.f4735c).B("runtime.counter", new com.google.android.gms.internal.measurement.g(Double.valueOf(0.0d)));
    }

    public final boolean A(String str) {
        h hVar = this;
        while (!((Map) hVar.f4735c).containsKey(str)) {
            Object obj = hVar.f4733a;
            if (((h) obj) == null) {
                return false;
            }
            hVar = (h) obj;
        }
        return true;
    }

    public final void B(String str, com.google.android.gms.internal.measurement.n nVar) {
        h hVar = this;
        while (!((Map) hVar.f4735c).containsKey(str)) {
            Object obj = hVar.f4733a;
            if (((h) obj) == null || !((h) obj).A(str)) {
                break;
            } else {
                hVar = (h) hVar.f4733a;
            }
        }
        if (((Map) hVar.f4736d).containsKey(str)) {
            return;
        }
        if (nVar == null) {
            ((Map) hVar.f4735c).remove(str);
        } else {
            ((Map) hVar.f4735c).put(str, nVar);
        }
    }

    @Override // h.b
    public final boolean a(c cVar, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f4733a).onActionItemClicked(i(cVar), new w((Context) this.f4734b, (m2.b) menuItem));
    }

    @Override // h.b
    public final boolean b(c cVar, i.o oVar) {
        return ((ActionMode.Callback) this.f4733a).onPrepareActionMode(i(cVar), m(oVar));
    }

    @Override // h.b
    public final void c(c cVar) {
        ((ActionMode.Callback) this.f4733a).onDestroyActionMode(i(cVar));
    }

    @Override // h.b
    public final boolean d(c cVar, i.o oVar) {
        return ((ActionMode.Callback) this.f4733a).onCreateActionMode(i(cVar), m(oVar));
    }

    public final void e(r rVar) {
        if (((ArrayList) this.f4735c).contains(rVar)) {
            throw new IllegalStateException("Fragment already added: " + rVar);
        }
        synchronized (((ArrayList) this.f4735c)) {
            ((ArrayList) this.f4735c).add(rVar);
        }
        rVar.C = true;
    }

    public final void f(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((o.k) this.f4736d).getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i9 = 0; i9 < size; i9++) {
                f(arrayList2.get(i9), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public final r g(String str) {
        r0 r0Var = (r0) ((HashMap) this.f4733a).get(str);
        if (r0Var != null) {
            return r0Var.f1468c;
        }
        return null;
    }

    public final r h(String str) {
        for (r0 r0Var : ((HashMap) this.f4733a).values()) {
            if (r0Var != null) {
                r rVarH = r0Var.f1468c;
                if (!str.equals(rVarH.f1463w)) {
                    rVarH = rVarH.M.f1373c.h(str);
                }
                if (rVarH != null) {
                    return rVarH;
                }
            }
        }
        return null;
    }

    public final i i(c cVar) {
        int size = ((ArrayList) this.f4735c).size();
        for (int i9 = 0; i9 < size; i9++) {
            i iVar = (i) ((ArrayList) this.f4735c).get(i9);
            if (iVar != null && iVar.f4738b == cVar) {
                return iVar;
            }
        }
        i iVar2 = new i((Context) this.f4734b, cVar);
        ((ArrayList) this.f4735c).add(iVar2);
        return iVar2;
    }

    public final ArrayList j() {
        ArrayList arrayList = new ArrayList();
        for (r0 r0Var : ((HashMap) this.f4733a).values()) {
            if (r0Var != null) {
                arrayList.add(r0Var);
            }
        }
        return arrayList;
    }

    public final ArrayList k() {
        ArrayList arrayList = new ArrayList();
        for (r0 r0Var : ((HashMap) this.f4733a).values()) {
            arrayList.add(r0Var != null ? r0Var.f1468c : null);
        }
        return arrayList;
    }

    public final List l() {
        ArrayList arrayList;
        if (((ArrayList) this.f4735c).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (((ArrayList) this.f4735c)) {
            arrayList = new ArrayList((ArrayList) this.f4735c);
        }
        return arrayList;
    }

    public final Menu m(i.o oVar) {
        Menu menu = (Menu) ((o.k) this.f4736d).getOrDefault(oVar, null);
        if (menu != null) {
            return menu;
        }
        f0 f0Var = new f0((Context) this.f4734b, oVar);
        ((o.k) this.f4736d).put(oVar, f0Var);
        return f0Var;
    }

    public final void n(r0 r0Var) {
        r rVar = r0Var.f1468c;
        if (((HashMap) this.f4733a).get(rVar.f1463w) != null) {
            return;
        }
        ((HashMap) this.f4733a).put(rVar.f1463w, r0Var);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Added fragment to active set " + rVar);
        }
    }

    public final void o(r0 r0Var) {
        r rVar = r0Var.f1468c;
        if (rVar.T) {
            ((o0) this.f4736d).f(rVar);
        }
        if (((r0) ((HashMap) this.f4733a).put(rVar.f1463w, null)) != null && Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + rVar);
        }
    }

    public final void p() {
        synchronized (this.f4733a) {
            a2.a.v(this.f4735c);
        }
    }

    public final void q(r rVar) {
        synchronized (((ArrayList) this.f4735c)) {
            ((ArrayList) this.f4735c).remove(rVar);
        }
        rVar.C = false;
    }

    public final q0 r(String str, q0 q0Var) {
        return (q0) (q0Var != null ? ((HashMap) this.f4734b).put(str, q0Var) : ((HashMap) this.f4734b).remove(str));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    public final Bundle s() {
        byte b9;
        if (((Bundle) this.f4735c) == null) {
            String string = ((x4) this.f4736d).x().getString((String) this.f4733a, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i9);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode != 115) {
                                        if (iHashCode != 3352) {
                                            if (iHashCode == 3445 && string3.equals("la")) {
                                                b9 = 4;
                                            } else {
                                                b9 = -1;
                                            }
                                        } else if (string3.equals("ia")) {
                                            b9 = 3;
                                        } else {
                                            b9 = -1;
                                        }
                                    } else if (string3.equals("s")) {
                                        b9 = 0;
                                    } else {
                                        b9 = -1;
                                    }
                                } else if (string3.equals("l")) {
                                    b9 = 2;
                                } else {
                                    b9 = -1;
                                }
                            } else if (string3.equals("d")) {
                                b9 = 1;
                            } else {
                                b9 = -1;
                            }
                            if (b9 == 0) {
                                bundle.putString(string2, jSONObject.getString("v"));
                            } else if (b9 == 1) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else if (b9 == 2) {
                                bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                            } else if (b9 == 3) {
                                ia.a();
                                if (((x4) this.f4736d).k().A(null, y.F0)) {
                                    JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                    int length = jSONArray2.length();
                                    int[] iArr = new int[length];
                                    for (int i10 = 0; i10 < length; i10++) {
                                        iArr[i10] = jSONArray2.optInt(i10);
                                    }
                                    bundle.putIntArray(string2, iArr);
                                }
                            } else if (b9 != 4) {
                                ((x4) this.f4736d).e().f10082f.c(string3, "Unrecognized persisted bundle type. Type");
                            } else {
                                ia.a();
                                if (((x4) this.f4736d).k().A(null, y.F0)) {
                                    JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                    int length2 = jSONArray3.length();
                                    long[] jArr = new long[length2];
                                    for (int i11 = 0; i11 < length2; i11++) {
                                        jArr[i11] = jSONArray3.optLong(i11);
                                    }
                                    bundle.putLongArray(string2, jArr);
                                }
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            ((x4) this.f4736d).e().f10082f.d("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f4735c = bundle;
                } catch (JSONException unused2) {
                    ((x4) this.f4736d).e().f10082f.d("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (((Bundle) this.f4735c) == null) {
                this.f4735c = (Bundle) this.f4734b;
            }
        }
        return (Bundle) this.f4735c;
    }

    public final com.google.android.gms.internal.measurement.n t(com.google.android.gms.internal.measurement.e eVar) {
        com.google.android.gms.internal.measurement.n nVarJ = com.google.android.gms.internal.measurement.n.f3039c;
        Iterator itW = eVar.w();
        while (itW.hasNext()) {
            nVarJ = ((r4) this.f4734b).j(this, eVar.p(((Integer) itW.next()).intValue()));
            if (nVarJ instanceof com.google.android.gms.internal.measurement.h) {
                break;
            }
        }
        return nVarJ;
    }

    public final com.google.android.gms.internal.measurement.n u(com.google.android.gms.internal.measurement.n nVar) {
        return ((r4) this.f4734b).j(this, nVar);
    }

    public final com.google.android.gms.internal.measurement.n v(h hVar, d4... d4VarArr) {
        com.google.android.gms.internal.measurement.n nVarO = com.google.android.gms.internal.measurement.n.f3039c;
        for (d4 d4Var : d4VarArr) {
            nVarO = z5.o(d4Var);
            z5.w((h) this.f4735c);
            if ((nVarO instanceof com.google.android.gms.internal.measurement.q) || (nVarO instanceof com.google.android.gms.internal.measurement.o)) {
                nVarO = ((r4) this.f4733a).j(hVar, nVarO);
            }
        }
        return nVarO;
    }

    public final com.google.android.gms.internal.measurement.n w(String str) {
        h hVar = this;
        while (!((Map) hVar.f4735c).containsKey(str)) {
            Object obj = hVar.f4733a;
            if (((h) obj) == null) {
                throw new IllegalArgumentException(String.format("%s is not defined", str));
            }
            hVar = (h) obj;
        }
        return (com.google.android.gms.internal.measurement.n) ((Map) hVar.f4735c).get(str);
    }

    public final h x() {
        return new h(this, (r4) this.f4734b);
    }

    public final void y(Bundle bundle) {
        w4.r4 r4Var;
        Class<?> cls;
        String str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        SharedPreferences.Editor editorEdit = ((x4) this.f4736d).x().edit();
        if (bundle.size() == 0) {
            editorEdit.remove((String) this.f4733a);
        } else {
            String str2 = (String) this.f4733a;
            JSONArray jSONArray = new JSONArray();
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str3);
                        ia.a();
                        if (((x4) this.f4736d).k().A(null, y.F0)) {
                            if (obj instanceof String) {
                                jSONObject.put("v", String.valueOf(obj));
                                jSONObject.put("t", "s");
                            } else if (obj instanceof Long) {
                                jSONObject.put("v", String.valueOf(obj));
                                jSONObject.put("t", "l");
                            } else {
                                if (obj instanceof int[]) {
                                    jSONObject.put("v", Arrays.toString((int[]) obj));
                                    str = "ia";
                                } else if (obj instanceof long[]) {
                                    jSONObject.put("v", Arrays.toString((long[]) obj));
                                    str = "la";
                                } else if (obj instanceof Double) {
                                    jSONObject.put("v", String.valueOf(obj));
                                    jSONObject.put("t", "d");
                                } else {
                                    r4Var = ((x4) this.f4736d).e().f10082f;
                                    cls = obj.getClass();
                                    r4Var.c(cls, "Cannot serialize bundle value to SharedPreferences. Type");
                                }
                                jSONObject.put("t", str);
                            }
                            jSONArray.put(jSONObject);
                        } else {
                            jSONObject.put("v", String.valueOf(obj));
                            if (obj instanceof String) {
                                jSONObject.put("t", "s");
                                jSONArray.put(jSONObject);
                            } else if (obj instanceof Long) {
                                jSONObject.put("t", "l");
                                jSONArray.put(jSONObject);
                            } else if (obj instanceof Double) {
                                jSONObject.put("t", "d");
                                jSONArray.put(jSONObject);
                            } else {
                                r4Var = ((x4) this.f4736d).e().f10082f;
                                cls = obj.getClass();
                                r4Var.c(cls, "Cannot serialize bundle value to SharedPreferences. Type");
                            }
                        }
                    } catch (JSONException e9) {
                        ((x4) this.f4736d).e().f10082f.c(e9, "Cannot serialize bundle value to SharedPreferences");
                    }
                }
            }
            editorEdit.putString(str2, jSONArray.toString());
        }
        editorEdit.apply();
        this.f4735c = bundle;
    }

    public final void z(String str, com.google.android.gms.internal.measurement.n nVar) {
        if (((Map) this.f4736d).containsKey(str)) {
            return;
        }
        if (nVar == null) {
            ((Map) this.f4735c).remove(str);
        } else {
            ((Map) this.f4735c).put(str, nVar);
        }
    }

    public h(Typeface typeface, b3.b bVar) {
        int i9;
        int i10;
        this.f4736d = typeface;
        this.f4733a = bVar;
        this.f4735c = new androidx.emoji2.text.x(1024);
        b3.b bVar2 = (b3.b) this.f4733a;
        int iA = bVar2.a(6);
        if (iA != 0) {
            int i11 = iA + bVar2.f2310a;
            i9 = bVar2.f2311b.getInt(bVar2.f2311b.getInt(i11) + i11);
        } else {
            i9 = 0;
        }
        this.f4734b = new char[i9 * 2];
        b3.b bVar3 = (b3.b) this.f4733a;
        int iA2 = bVar3.a(6);
        if (iA2 != 0) {
            int i12 = iA2 + bVar3.f2310a;
            i10 = bVar3.f2311b.getInt(bVar3.f2311b.getInt(i12) + i12);
        } else {
            i10 = 0;
        }
        for (int i13 = 0; i13 < i10; i13++) {
            a0 a0Var = new a0(this, i13);
            b3.a aVarC = a0Var.c();
            int iA3 = aVarC.a(4);
            Character.toChars(iA3 != 0 ? aVarC.f2311b.getInt(iA3 + aVarC.f2310a) : 0, (char[]) this.f4734b, i13 * 2);
            s4.h.l("invalid metadata codepoint length", a0Var.b() > 0);
            ((androidx.emoji2.text.x) this.f4735c).a(a0Var, 0, a0Var.b() - 1);
        }
    }

    public h(h hVar, r4 r4Var) {
        this.f4735c = new HashMap();
        this.f4736d = new HashMap();
        this.f4733a = hVar;
        this.f4734b = r4Var;
    }

    public h(x4 x4Var, String str) {
        this.f4736d = x4Var;
        q4.a.r(str);
        this.f4733a = str;
        this.f4734b = new Bundle();
    }
}
