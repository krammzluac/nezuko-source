package com.google.firebase;

import a6.g;
import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import f6.b;
import f6.l;
import f6.t;
import g6.j;
import j6.c;
import j6.d;
import j6.e;
import j6.f;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import q6.a;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        b bVar = new b(q6.b.class, new Class[0]);
        bVar.a(new l(2, 0, a.class));
        bVar.f4369f = new j(5);
        arrayList.add(bVar.b());
        t tVar = new t(e6.a.class, Executor.class);
        b bVar2 = new b(c.class, new Class[]{e.class, f.class});
        bVar2.a(l.a(Context.class));
        bVar2.a(l.a(g.class));
        bVar2.a(new l(2, 0, d.class));
        bVar2.a(new l(1, 1, q6.b.class));
        bVar2.a(new l(tVar, 1, 0));
        bVar2.f4369f = new f6.a(2, tVar);
        arrayList.add(bVar2.b());
        arrayList.add(v4.d.y("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(v4.d.y("fire-core", "20.4.2"));
        arrayList.add(v4.d.y("device-name", a(Build.PRODUCT)));
        arrayList.add(v4.d.y("device-model", a(Build.DEVICE)));
        arrayList.add(v4.d.y("device-brand", a(Build.BRAND)));
        arrayList.add(v4.d.H("android-target-sdk", new j(4)));
        arrayList.add(v4.d.H("android-min-sdk", new j(5)));
        arrayList.add(v4.d.H("android-platform", new j(6)));
        arrayList.add(v4.d.H("android-installer", new j(7)));
        try {
            y6.b.f10883t.getClass();
            str = "1.8.21";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(v4.d.y("kotlin", str));
        }
        return arrayList;
    }
}
