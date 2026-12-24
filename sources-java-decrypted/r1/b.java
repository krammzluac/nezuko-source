package r1;

import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class b implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LocaleList f7806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f7807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j6.d f7808d = new j6.d();

    @Override // r1.e
    public final d a() {
        LocaleList localeList = LocaleList.getDefault();
        v4.d.l(localeList, "getDefault()");
        synchronized (this.f7808d) {
            d dVar = this.f7807c;
            if (dVar != null && localeList == this.f7806b) {
                return dVar;
            }
            int size = localeList.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i9 = 0; i9 < size; i9++) {
                Locale locale = localeList.get(i9);
                v4.d.l(locale, "platformLocaleList[position]");
                arrayList.add(new c(new a(locale)));
            }
            d dVar2 = new d(arrayList);
            this.f7806b = localeList;
            this.f7807c = dVar2;
            return dVar2;
        }
    }

    @Override // r1.e
    public final a b(String str) {
        v4.d.m(str, "languageTag");
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        v4.d.l(localeForLanguageTag, "forLanguageTag(languageTag)");
        return new a(localeForLanguageTag);
    }
}
