package com.google.firebase.analytics.connector.internal;

import a6.g;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import c6.a;
import com.google.android.gms.internal.measurement.h1;
import com.google.firebase.components.ComponentRegistrar;
import f6.c;
import f6.d;
import f6.l;
import f6.n;
import i6.b;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    public static a lambda$getComponents$0(d dVar) {
        g gVar = (g) dVar.b(g.class);
        Context context = (Context) dVar.b(Context.class);
        b bVar = (b) dVar.b(b.class);
        q4.a.v(gVar);
        q4.a.v(context);
        q4.a.v(bVar);
        q4.a.v(context.getApplicationContext());
        if (c6.b.f2731a == null) {
            synchronized (c6.b.class) {
                try {
                    if (c6.b.f2731a == null) {
                        Bundle bundle = new Bundle(1);
                        gVar.a();
                        if ("[DEFAULT]".equals(gVar.f343b)) {
                            ((n) bVar).a();
                            bundle.putBoolean("dataCollectionDefaultEnabled", gVar.g());
                        }
                        c6.b.f2731a = new c6.b(h1.a(context, bundle).f2913d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c6.b.f2731a;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<c> getComponents() {
        c[] cVarArr = new c[2];
        f6.b bVar = new f6.b(a.class, new Class[0]);
        bVar.a(l.a(g.class));
        bVar.a(l.a(Context.class));
        bVar.a(l.a(b.class));
        bVar.f4369f = d6.a.f4016s;
        if (!(bVar.f4364a == 0)) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        bVar.f4364a = 2;
        cVarArr[0] = bVar.b();
        cVarArr[1] = v4.d.y("fire-analytics", "21.6.1");
        return Arrays.asList(cVarArr);
    }
}
