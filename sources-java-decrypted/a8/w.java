package a8;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f496a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinkedHashMap f499d = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f497b = "GET";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f498c = new o();

    public final j.w a() {
        Map mapUnmodifiableMap;
        r rVar = this.f496a;
        if (rVar == null) {
            throw new IllegalStateException("url == null".toString());
        }
        String str = this.f497b;
        p pVarB = this.f498c.b();
        LinkedHashMap linkedHashMap = this.f499d;
        byte[] bArr = b8.c.f2346a;
        v4.d.m(linkedHashMap, "$this$toImmutableMap");
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = z6.r.f11104s;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            v4.d.l(mapUnmodifiableMap, "Collections.unmodifiableMap(LinkedHashMap(this))");
        }
        return new j.w(rVar, str, pVarB, null, mapUnmodifiableMap);
    }

    public final void b(String str, String str2) {
        v4.d.m(str2, "value");
        o oVar = this.f498c;
        oVar.getClass();
        q4.a.q(str);
        q4.a.y(str2, str);
        oVar.c(str);
        oVar.a(str, str2);
    }

    public final void c(String str, v4.d dVar) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }
        if (!(!(v4.d.c(str, "POST") || v4.d.c(str, "PUT") || v4.d.c(str, "PATCH") || v4.d.c(str, "PROPPATCH") || v4.d.c(str, "REPORT")))) {
            throw new IllegalArgumentException(a2.a.o("method ", str, " must have a request body.").toString());
        }
        this.f497b = str;
    }

    public final void d(String str) {
        String strSubstring;
        String str2;
        v4.d.m(str, "url");
        if (!r7.i.U0(str, "ws:", true)) {
            if (r7.i.U0(str, "wss:", true)) {
                strSubstring = str.substring(4);
                v4.d.l(strSubstring, "(this as java.lang.String).substring(startIndex)");
                str2 = "https:";
            }
            v4.d.m(str, "$this$toHttpUrl");
            q qVar = new q();
            qVar.c(null, str);
            this.f496a = qVar.a();
        }
        strSubstring = str.substring(3);
        v4.d.l(strSubstring, "(this as java.lang.String).substring(startIndex)");
        str2 = "http:";
        str = str2.concat(strSubstring);
        v4.d.m(str, "$this$toHttpUrl");
        q qVar2 = new q();
        qVar2.c(null, str);
        this.f496a = qVar2.a();
    }
}
