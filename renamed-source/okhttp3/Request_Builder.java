// [reconstructed] Original obfuscated name: a8.w
// [reconstructed] Recovered name: okhttp3.Request_Builder (confidence: Tinggi)
// [reconstructed] Evidence: field url/method/body/headers; string `method ... must have a request body.`, `ws:/wss:/https:/http:`; `wVar.a()` build request
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package okhttp3;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Request_Builder {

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
        recovered.v4.DiDalamnyaXLong.m(linkedHashMap, "$this$toImmutableMap");
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = z6.r.f11104s;
        } else {
            mapUnmodifiableMap = Collectionrecovered.s.CoroutineGestureSlider2nmodifiableMap(new LinkedHashMap(linkedHashMap));
            recovered.v4.DiDalamnyaXLong.l(mapUnmodifiableMap, "Collectionrecovered.s.CoroutineGestureSlider2nmodifiableMap(LinkedHashMap(this))");
        }
        return new j.w(rVar, str, pVarB, null, mapUnmodifiableMap);
    }

    public final void b(String str, String str2) {
        recovered.v4.DiDalamnyaXLong.m(str2, "value");
        o oVar = this.f498c;
        oVar.getClass();
        recovered.q4.KBComposeRuntimeAndroidX.q(str);
        recovered.q4.KBComposeRuntimeAndroidX.y(str2, str);
        oVar.c(str);
        oVar.a(str, str2);
    }

    public final void c(String str, recovered.v4.DiDalamnyaXLong dVar) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("methorecovered.d.AndroidxAppcompatAppAlertDialogsEmpty() == true".toString());
        }
        if (!(!(recovered.v4.DiDalamnyaXLong.c(str, "POST") || recovered.v4.DiDalamnyaXLong.c(str, "PUT") || recovered.v4.DiDalamnyaXLong.c(str, "PATCH") || recovered.v4.DiDalamnyaXLong.c(str, "PROPPATCH") || recovered.v4.DiDalamnyaXLong.c(str, "REPORT")))) {
            throw new IllegalArgumentException(recovered.a2.StringBuilderConstraintLayoutCompose.o("method ", str, " must have a request body.").toString());
        }
        this.f497b = str;
    }

    public final void d(String str) {
        String strSubstring;
        String str2;
        recovered.v4.DiDalamnyaXLong.m(str, "url");
        if (!r7.i.U0(str, "ws:", true)) {
            if (r7.i.U0(str, "wss:", true)) {
                strSubstring = standroidx.compose.foundation.BorderStrokeubstring(4);
                recovered.v4.DiDalamnyaXLong.l(strSubstring, "(this as java.lang.String).substring(startIndex)");
                str2 = "https:";
            }
            recovered.v4.DiDalamnyaXLong.m(str, "$this$toHttpUrl");
            q qVar = new q();
            qVar.c(null, str);
            this.f496a = qVar.a();
        }
        strSubstring = standroidx.compose.foundation.BorderStrokeubstring(3);
        recovered.v4.DiDalamnyaXLong.l(strSubstring, "(this as java.lang.String).substring(startIndex)");
        str2 = "http:";
        str = str2.concat(strSubstring);
        recovered.v4.DiDalamnyaXLong.m(str, "$this$toHttpUrl");
        q qVar2 = new q();
        qVar2.c(null, str);
        this.f496a = qVar2.a();
    }
}
