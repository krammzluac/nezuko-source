package w4;

import android.accounts.AccountManager;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class s extends w5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f10138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f10139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AccountManager f10140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f10141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10142g;

    @Override // w4.w5
    public final boolean r() {
        Calendar calendar = Calendar.getInstance();
        this.f10138c = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.f10139d = language.toLowerCase(locale2) + "-" + locale.getCountry().toLowerCase(locale2);
        return false;
    }

    public final long s() {
        p();
        return this.f10138c;
    }

    public final String t() {
        p();
        return this.f10139d;
    }
}
