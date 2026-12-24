package r1;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f7809a;

    public c(a aVar) {
        v4.d.m(aVar, "platformLocale");
        this.f7809a = aVar;
    }

    public final String a() {
        String languageTag = this.f7809a.f7805a.toLanguageTag();
        v4.d.l(languageTag, "javaLocale.toLanguageTag()");
        return languageTag;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return v4.d.c(a(), ((c) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a();
    }
}
