package t1;

import a6.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import r1.c;
import r1.d;
import r7.e;
import s2.h;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8786a = new a();

    public final Object a(d dVar) {
        v4.d.m(dVar, "localeList");
        ArrayList arrayList = new ArrayList(e.y0(dVar));
        Iterator it = dVar.f7810s.iterator();
        while (it.hasNext()) {
            arrayList.add(b.K((c) it.next()));
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return h.b(h.a((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public final void b(s1.d dVar, d dVar2) {
        v4.d.m(dVar, "textPaint");
        v4.d.m(dVar2, "localeList");
        ArrayList arrayList = new ArrayList(e.y0(dVar2));
        Iterator it = dVar2.f7810s.iterator();
        while (it.hasNext()) {
            arrayList.add(b.K((c) it.next()));
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        dVar.setTextLocales(h.a((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
