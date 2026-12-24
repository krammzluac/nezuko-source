package a8;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f478c = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f479d = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f481b;

    public t(String str, String[] strArr) {
        this.f480a = str;
        this.f481b = strArr;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof t) && v4.d.c(((t) obj).f480a, this.f480a);
    }

    public final int hashCode() {
        return this.f480a.hashCode();
    }

    public final String toString() {
        return this.f480a;
    }
}
