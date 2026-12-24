package q3;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import c7.e;
import s7.h;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class b extends v4.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MeasurementManager f7432c;

    public b(Context context) {
        Object systemService = context.getSystemService((Class<Object>) MeasurementManager.class);
        v4.d.l(systemService, "context.getSystemService…:class.java\n            )");
        this.f7432c = (MeasurementManager) systemService;
    }

    public static void A0() {
        throw null;
    }

    public static void y0() {
        new DeletionRequest.Builder();
        throw null;
    }

    public static void z0() {
        throw null;
    }

    public Object B0(a aVar, e eVar) {
        new h(1, v4.d.N(eVar)).q();
        y0();
        throw null;
    }

    public Object C0(c cVar, e eVar) {
        new h(1, v4.d.N(eVar)).q();
        z0();
        throw null;
    }

    public Object D0(d dVar, e eVar) {
        new h(1, v4.d.N(eVar)).q();
        A0();
        throw null;
    }

    @Override // v4.d
    public Object L(e eVar) {
        h hVar = new h(1, v4.d.N(eVar));
        hVar.q();
        this.f7432c.getMeasurementApiStatus(new k.a(2), q4.a.m(hVar));
        Object objP = hVar.p();
        if (objP == d7.a.f4017s) {
            v4.d.b0(eVar);
        }
        return objP;
    }

    @Override // v4.d
    public Object d0(Uri uri, InputEvent inputEvent, e eVar) {
        h hVar = new h(1, v4.d.N(eVar));
        hVar.q();
        this.f7432c.registerSource(uri, inputEvent, new k.a(6), q4.a.m(hVar));
        Object objP = hVar.p();
        d7.a aVar = d7.a.f4017s;
        if (objP == aVar) {
            v4.d.b0(eVar);
        }
        return objP == aVar ? objP : l.f10897a;
    }

    @Override // v4.d
    public Object e0(Uri uri, e eVar) {
        h hVar = new h(1, v4.d.N(eVar));
        hVar.q();
        this.f7432c.registerTrigger(uri, new k.a(3), q4.a.m(hVar));
        Object objP = hVar.p();
        d7.a aVar = d7.a.f4017s;
        if (objP == aVar) {
            v4.d.b0(eVar);
        }
        return objP == aVar ? objP : l.f10897a;
    }
}
