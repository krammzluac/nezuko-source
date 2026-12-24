package r7;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f7989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Charset f7990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Charset f7991c;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        v4.d.l(charsetForName, "forName(\"UTF-8\")");
        f7989a = charsetForName;
        v4.d.l(Charset.forName("UTF-16"), "forName(\"UTF-16\")");
        v4.d.l(Charset.forName("UTF-16BE"), "forName(\"UTF-16BE\")");
        v4.d.l(Charset.forName("UTF-16LE"), "forName(\"UTF-16LE\")");
        v4.d.l(Charset.forName("US-ASCII"), "forName(\"US-ASCII\")");
        v4.d.l(Charset.forName("ISO-8859-1"), "forName(\"ISO-8859-1\")");
    }
}
