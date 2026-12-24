package com.google.firebase.installations;

import a6.g;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import f6.c;
import f6.d;
import f6.l;
import f6.t;
import g6.j;
import j6.e;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import l6.a;
import l6.b;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b lambda$getComponents$0(d dVar) {
        return new a((g) dVar.b(g.class), dVar.c(e.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c> getComponents() {
        f6.b bVar = new f6.b(b.class, new Class[0]);
        bVar.a(l.a(g.class));
        bVar.a(new l(0, 1, e.class));
        bVar.f4369f = new j(4);
        j6.d dVar = new j6.d();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(t.a(j6.d.class));
        return Arrays.asList(bVar.b(), new c(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 1, new f6.a(0, dVar), hashSet3), v4.d.y("fire-installations", "17.0.1"));
    }
}
