package l1;

import android.os.Build;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public final class i implements o {
    @Override // l1.o
    public final boolean a(StaticLayout staticLayout, boolean z) {
        if (q4.a.b0()) {
            return l.a(staticLayout);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return z;
        }
        return false;
    }

    @Override // l1.o
    public StaticLayout b(p pVar) {
        v4.d.m(pVar, "params");
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(pVar.f6278a, pVar.f6279b, pVar.f6280c, pVar.f6281d, pVar.f6282e);
        builderObtain.setTextDirection(pVar.f6283f);
        builderObtain.setAlignment(pVar.f6284g);
        builderObtain.setMaxLines(pVar.f6285h);
        builderObtain.setEllipsize(pVar.f6286i);
        builderObtain.setEllipsizedWidth(pVar.f6287j);
        builderObtain.setLineSpacing(pVar.f6289l, pVar.f6288k);
        builderObtain.setIncludePad(pVar.f6291n);
        builderObtain.setBreakStrategy(pVar.f6293p);
        builderObtain.setHyphenationFrequency(pVar.f6296s);
        builderObtain.setIndents(pVar.f6297t, pVar.f6298u);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26) {
            j.a(builderObtain, pVar.f6290m);
        }
        if (i9 >= 28) {
            k.a(builderObtain, pVar.f6292o);
        }
        if (i9 >= 33) {
            l.b(builderObtain, pVar.f6294q, pVar.f6295r);
        }
        StaticLayout staticLayoutBuild = builderObtain.build();
        v4.d.l(staticLayoutBuild, "obtain(params.text, para…  }\n            }.build()");
        return staticLayoutBuild;
    }
}
