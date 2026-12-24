package o2;

import android.app.job.JobParameters;
import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.e1;
import com.google.android.gms.internal.measurement.f3;
import com.google.android.gms.internal.measurement.g3;
import com.google.android.gms.internal.measurement.i0;
import com.google.android.gms.internal.measurement.j0;
import com.google.android.gms.internal.measurement.j3;
import com.google.android.gms.internal.measurement.k0;
import com.google.android.gms.internal.measurement.k3;
import com.google.android.gms.internal.measurement.q2;
import com.google.android.gms.internal.measurement.w0;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import d.g0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import w4.b5;
import w4.b8;
import w4.c5;
import w4.c6;
import w4.d8;
import w4.e5;
import w4.g8;
import w4.i4;
import w4.j5;
import w4.k7;
import w4.l;
import w4.o5;
import w4.p4;
import w4.q5;
import w4.r4;
import w4.u;
import w4.u7;
import w4.w;
import w4.y6;
import w4.y7;
import w4.z5;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6832s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f6833t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f6834u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Object f6835v;

    public /* synthetic */ a(Object obj, Object obj2, Parcelable parcelable, int i9) {
        this.f6832s = i9;
        this.f6833t = obj;
        this.f6834u = obj2;
        this.f6835v = parcelable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        u uVar;
        q2 q2Var;
        u uVar2;
        AtomicReference atomicReference;
        int i9 = 1;
        Object objCall = null;
        strD = null;
        strD = null;
        String strD = null;
        switch (this.f6832s) {
            case 0:
                g0 g0Var = (g0) this.f6833t;
                Typeface typeface = (Typeface) this.f6834u;
                i8.d dVar = (i8.d) g0Var.f3661t;
                if (dVar != null) {
                    dVar.Q(typeface);
                    return;
                }
                return;
            case 1:
                ((q2.a) this.f6833t).a(this.f6834u);
                return;
            case 2:
                try {
                    objCall = ((Callable) this.f6833t).call();
                    break;
                } catch (Exception unused) {
                }
                ((Handler) this.f6835v).post(new a(this, (q2.a) this.f6834u, objCall, i9));
                return;
            case 3:
                List list = (List) this.f6833t;
                e1 e1Var = (e1) this.f6834u;
                if (list.contains(e1Var)) {
                    list.remove(e1Var);
                    ((androidx.fragment.app.i) this.f6835v).getClass();
                    a2.a.c(e1Var.f1335a, e1Var.f1337c.X);
                    return;
                }
                return;
            case 4:
                ((androidx.fragment.app.h) this.f6833t).b();
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Transition for operation " + ((e1) this.f6834u) + "has completed");
                    return;
                }
                return;
            case 5:
                b5 b5Var = (b5) this.f6835v;
                c5 c5Var = b5Var.f9701b;
                String str = b5Var.f9700a;
                i0 i0Var = (i0) this.f6833t;
                o5 o5Var = c5Var.f9718a;
                j5 j5Var = o5Var.f10050j;
                o5.i(j5Var);
                j5Var.o();
                p4 p4Var = o5Var.f10049i;
                if (i0Var != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("package_name", str);
                    try {
                        k0 k0Var = (k0) i0Var;
                        Parcel parcelT = k0Var.t();
                        com.google.android.gms.internal.measurement.g0.c(parcelT, bundle);
                        Parcel parcelW = k0Var.w(parcelT, 1);
                        Bundle bundle2 = (Bundle) com.google.android.gms.internal.measurement.g0.a(parcelW, Bundle.CREATOR);
                        parcelW.recycle();
                        if (bundle2 == null) {
                            o5.i(p4Var);
                            p4Var.f10082f.d("Install Referrer Service returned a null response");
                        }
                    } catch (Exception e9) {
                        o5.i(p4Var);
                        p4Var.f10082f.c(e9.getMessage(), "Exception occurred while retrieving the Install Referrer");
                    }
                    break;
                } else {
                    o5.i(p4Var);
                    p4Var.f10085i.d("Attempting to use Install Referrer Service while it is not initialized");
                }
                j5 j5Var2 = c5Var.f9718a.f10050j;
                o5.i(j5Var2);
                j5Var2.o();
                throw new IllegalStateException("Unexpected call on client side");
            case 6:
                q5 q5Var = (q5) this.f6833t;
                String str2 = (String) this.f6834u;
                Bundle bundle3 = (Bundle) this.f6835v;
                l lVar = q5Var.f10110a.f10383c;
                y7.w(lVar);
                lVar.o();
                lVar.s();
                o5 o5Var2 = (o5) lVar.f7062a;
                q4.a.r(str2);
                q4.a.r("dep");
                TextUtils.isEmpty("");
                if (bundle3 == null || bundle3.isEmpty()) {
                    uVar = new u(new Bundle());
                } else {
                    Bundle bundle4 = new Bundle(bundle3);
                    Iterator<String> it = bundle4.keySet().iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (next == null) {
                            p4 p4Var2 = o5Var2.f10049i;
                            o5.i(p4Var2);
                            p4Var2.f10082f.d("Param name can't be null");
                        } else {
                            g8 g8Var = o5Var2.f10052l;
                            o5.h(g8Var);
                            Object objI0 = g8Var.i0(bundle4.get(next), next);
                            if (objI0 == null) {
                                p4 p4Var3 = o5Var2.f10049i;
                                o5.i(p4Var3);
                                p4Var3.f10085i.c(o5Var2.f10053m.f(next), "Param value can't be null");
                            } else {
                                g8 g8Var2 = o5Var2.f10052l;
                                o5.h(g8Var2);
                                g8Var2.H(bundle4, next, objI0);
                            }
                        }
                        it.remove();
                    }
                    uVar = new u(bundle4);
                }
                b8 b8VarP = lVar.p();
                f3 f3VarE = g3.E();
                f3VarE.d();
                g3.B(0L, (g3) f3VarE.f2757t);
                Bundle bundle5 = uVar.f10204s;
                for (String str3 : bundle5.keySet()) {
                    j3 j3VarF = k3.F();
                    j3VarF.g(str3);
                    Object obj = bundle5.get(str3);
                    q4.a.v(obj);
                    b8VarP.O(j3VarF, obj);
                    f3VarE.f(j3VarF);
                }
                byte[] bArrC = ((g3) f3VarE.b()).c();
                lVar.e().f10090n.b(lVar.l().b(str2), Integer.valueOf(bArrC.length), "Saving default event parameters, appId, data size");
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", str2);
                contentValues.put("parameters", bArrC);
                try {
                    if (lVar.v().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                        lVar.e().f10082f.c(p4.u(str2), "Failed to insert default event parameters (got -1). appId");
                        return;
                    }
                    return;
                } catch (SQLiteException e10) {
                    lVar.e().f10082f.b(p4.u(str2), e10, "Error storing default event parameters. appId");
                    return;
                }
            case 7:
                q5 q5Var2 = (q5) this.f6835v;
                q5Var2.f10110a.W();
                w4.e eVar = (w4.e) this.f6833t;
                Object objB = eVar.f9773u.b();
                Object obj2 = this.f6834u;
                if (objB == null) {
                    q5Var2.f10110a.t(eVar, (u7) obj2);
                    return;
                } else {
                    q5Var2.f10110a.G(eVar, (u7) obj2);
                    return;
                }
            case NezukoMenu.$stable /* 8 */:
                q5 q5Var3 = (q5) this.f6835v;
                q5Var3.f10110a.W();
                q5Var3.f10110a.u((w) this.f6833t, (String) this.f6834u);
                return;
            case 9:
                q5 q5Var4 = (q5) this.f6835v;
                w wVarH = (w) this.f6833t;
                q5Var4.getClass();
                if ("_cmp".equals(wVarH.f10253s) && (uVar2 = wVarH.f10254t) != null) {
                    Bundle bundle6 = uVar2.f10204s;
                    if (bundle6.size() != 0) {
                        String string = bundle6.getString("_cis");
                        if ("referrer broadcast".equals(string) || "referrer API".equals(string)) {
                            q5Var4.f10110a.e().f10088l.c(wVarH.toString(), "Event has been filtered ");
                            wVarH = new w("_cmpx", wVarH.f10254t, wVarH.f10255u, wVarH.f10256v);
                        }
                    }
                }
                String str4 = wVarH.f10253s;
                u7 u7Var = (u7) this.f6834u;
                y7 y7Var = q5Var4.f10110a;
                e5 e5Var = y7Var.f10381a;
                b8 b8Var = y7Var.f10387g;
                y7.w(e5Var);
                String str5 = u7Var.f10216s;
                if (!TextUtils.isEmpty(str5) && (q2Var = (q2) e5Var.f9787h.getOrDefault(str5, null)) != null && q2Var.r() != 0) {
                    r4 r4Var = y7Var.e().f10090n;
                    String str6 = u7Var.f10216s;
                    r4Var.c(str6, "EES config found for");
                    e5 e5Var2 = y7Var.f10381a;
                    y7.w(e5Var2);
                    com.google.android.gms.internal.measurement.w wVar = TextUtils.isEmpty(str6) ? null : (com.google.android.gms.internal.measurement.w) e5Var2.f9789j.b(str6);
                    if (wVar == null) {
                        y7Var.e().f10090n.c(str6, "EES not loaded for");
                    } else {
                        try {
                            y7.w(b8Var);
                            HashMap mapF = b8.F(wVarH.f10254t.d(), true);
                            String strR = i8.l.R(str4, c6.f9725g, c6.f9723e);
                            if (strR == null) {
                                strR = str4;
                            }
                            if (wVar.b(new com.google.android.gms.internal.measurement.c(strR, wVarH.f10256v, mapF))) {
                                d.e eVar2 = wVar.f3192c;
                                boolean z = !((com.google.android.gms.internal.measurement.c) eVar2.f3640u).equals((com.google.android.gms.internal.measurement.c) eVar2.f3639t);
                                d.e eVar3 = wVar.f3192c;
                                if (z) {
                                    y7Var.e().f10090n.c(str4, "EES edited event");
                                    y7.w(b8Var);
                                    wVarH = b8.H((com.google.android.gms.internal.measurement.c) eVar3.f3640u);
                                }
                                q5Var4.z(wVarH, u7Var);
                                if (true ^ ((List) wVar.f3192c.f3641v).isEmpty()) {
                                    for (com.google.android.gms.internal.measurement.c cVar : (List) eVar3.f3641v) {
                                        y7Var.e().f10090n.c(cVar.f2770a, "EES logging created event");
                                        y7.w(b8Var);
                                        q5Var4.z(b8.H(cVar), u7Var);
                                    }
                                    return;
                                }
                                return;
                            }
                        } catch (j0 unused2) {
                            y7Var.e().f10082f.b(u7Var.f10217t, str4, "EES error. appId, eventName");
                        }
                        y7Var.e().f10090n.c(str4, "EES was not applied to event");
                    }
                }
                q5Var4.z(wVarH, u7Var);
                return;
            case 10:
                q5 q5Var5 = (q5) this.f6835v;
                q5Var5.f10110a.W();
                d8 d8Var = (d8) this.f6833t;
                Object objB2 = d8Var.b();
                Object obj3 = this.f6834u;
                if (objB2 == null) {
                    q5Var5.f10110a.s(d8Var.f9765t, (u7) obj3);
                    return;
                } else {
                    q5Var5.f10110a.x(d8Var, (u7) obj3);
                    return;
                }
            case 11:
                Object obj4 = this.f6833t;
                Object obj5 = this.f6834u;
                Object obj6 = this.f6835v;
                try {
                    try {
                        if (((y6) obj6).m().z().i(z5.ANALYTICS_STORAGE)) {
                            i4 i4Var = ((y6) obj6).f10375d;
                            if (i4Var == null) {
                                ((y6) obj6).e().f10082f.d("Failed to get app instance id");
                            } else {
                                q4.a.v((u7) obj4);
                                strD = i4Var.d((u7) obj4);
                                if (strD != null) {
                                    ((y6) obj6).r().C(strD);
                                    ((y6) obj6).m().f10285h.g(strD);
                                }
                                ((y6) obj6).J();
                            }
                        } else {
                            ((y6) obj6).e().f10087k.d("Analytics storage consent denied; will not get app instance id");
                            ((y6) obj6).r().C(null);
                            ((y6) obj6).m().f10285h.g(null);
                        }
                    } catch (RemoteException e11) {
                        ((y6) obj6).e().f10082f.c(e11, "Failed to get app instance id");
                    }
                    return;
                } finally {
                    ((y6) obj6).n().O(null, (w0) obj5);
                }
            case 12:
                synchronized (((AtomicReference) this.f6833t)) {
                    try {
                        try {
                            if (((y6) this.f6835v).m().z().i(z5.ANALYTICS_STORAGE)) {
                                Object obj7 = this.f6835v;
                                i4 i4Var2 = ((y6) obj7).f10375d;
                                if (i4Var2 == null) {
                                    ((y6) obj7).e().f10082f.d("Failed to get app instance id");
                                    ((AtomicReference) this.f6833t).notify();
                                } else {
                                    q4.a.v((u7) this.f6834u);
                                    ((AtomicReference) this.f6833t).set(i4Var2.d((u7) this.f6834u));
                                    String str7 = (String) ((AtomicReference) this.f6833t).get();
                                    if (str7 != null) {
                                        ((y6) this.f6835v).r().C(str7);
                                        ((y6) this.f6835v).m().f10285h.g(str7);
                                    }
                                    ((y6) this.f6835v).J();
                                    atomicReference = (AtomicReference) this.f6833t;
                                    atomicReference.notify();
                                }
                            } else {
                                ((y6) this.f6835v).e().f10087k.d("Analytics storage consent denied; will not get app instance id");
                                ((y6) this.f6835v).r().C(null);
                                ((y6) this.f6835v).m().f10285h.g(null);
                                ((AtomicReference) this.f6833t).set(null);
                                ((AtomicReference) this.f6833t).notify();
                            }
                        } catch (RemoteException e12) {
                            ((y6) this.f6835v).e().f10082f.c(e12, "Failed to get app instance id");
                            atomicReference = (AtomicReference) this.f6833t;
                        }
                    } catch (Throwable th) {
                        ((AtomicReference) this.f6833t).notify();
                        throw th;
                    }
                }
                return;
            case 13:
                Object obj8 = this.f6833t;
                y6 y6Var = (y6) this.f6835v;
                i4 i4Var3 = y6Var.f10375d;
                if (i4Var3 == null) {
                    y6Var.e().f10082f.d("Failed to send default event parameters to service");
                    return;
                }
                try {
                    q4.a.v((u7) obj8);
                    i4Var3.mo58b((Bundle) this.f6834u, (u7) obj8);
                    return;
                } catch (RemoteException e13) {
                    y6Var.e().f10082f.c(e13, "Failed to send default event parameters to service");
                    return;
                }
            case 14:
                h.a aVar = (h.a) this.f6833t;
                p4 p4Var4 = (p4) this.f6834u;
                JobParameters jobParameters = (JobParameters) this.f6835v;
                aVar.getClass();
                p4Var4.f10090n.d("AppMeasurementJobService processed last upload request.");
                ((k7) aVar.f4718a).a(jobParameters);
                return;
            default:
                if (((View) this.f6834u) != null) {
                    ((a5.c) this.f6835v).getClass();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i9) {
        this.f6832s = i9;
        this.f6835v = obj;
        this.f6833t = obj2;
        this.f6834u = obj3;
    }
}
