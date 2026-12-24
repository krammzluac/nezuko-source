// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game;

import android.text.Html;
import android.text.Spanned;
import java.util.LinkedList;
import java.util.regex.Pattern;
import com.nezukosamp.recovered.StringDecryptor;

/* JADX INFO: loaded from: classes.dex */
public class Utils {
    public static Spanned transformColors(String str) {
        StringBuilder sb;
        String strQuote;
        StringBuilder sb2;
        long j5;
        int i9;
        LinkedList<String> linkedList = new LinkedList();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < str.length(); i12++) {
            if (str.charAt(i12) == '{' && (i9 = i12 + 7) < str.length()) {
                int i13 = i12 + 1;
                linkedList.addLast("#" + standroidx.compose.foundation.BorderStrokeubstring(i13, i9));
                str = standroidx.compose.foundation.BorderStrokeubstring(0, i13) + "repl" + i11 + standroidx.compose.foundation.BorderStrokeubstring(i9);
                i11++;
            }
        }
        for (String str2 : linkedList) {
            if (i10 == 0) {
                sb = new StringBuilder();
                sb.append("{repl");
                sb.append(i10);
                sb.append("}");
                strQuote = Pattern.quote(sb.toString());
                sb2 = new StringBuilder();
                sb2.append("<font color='");
                sb2.append(str2);
                j5 = -79315307446608L;
            } else {
                sb = new StringBuilder();
                sb.append("{repl");
                sb.append(i10);
                sb.append("}");
                strQuote = Pattern.quote(sb.toString());
                sb2 = new StringBuilder();
                sb2.append("</font><font color='");
                sb2.append(str2);
                j5 = -79452746400080L;
            }
            sb2.append(a.a(j5));
            str = str.replaceAll(strQuote, sb2.toString());
            i10++;
        }
        if (linkedList.size() >= 1) {
            StringBuilder sbR = recovered.a2.StringBuilderConstraintLayoutCompose.r(str);
            sbR.append("</font>");
            str = sbR.toString();
        }
        return Html.fromHtml(str.replaceAll(Pattern.quote("\n"), "<br>"));
    }
}
