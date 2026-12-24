package s2;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.Comparator;
import java.util.Locale;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class h {
    public static /* synthetic */ LocaleList a(Locale[] localeArr) {
        return new LocaleList(localeArr);
    }

    public static /* synthetic */ LocaleSpan b(LocaleList localeList) {
        return new LocaleSpan(localeList);
    }

    public static /* synthetic */ PriorityQueue e(Comparator comparator) {
        return new PriorityQueue(comparator);
    }
}
