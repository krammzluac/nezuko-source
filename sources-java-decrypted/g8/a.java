package g8;

import a8.o;
import a8.p;
import r7.i;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4693a = 262144;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m8.g f4694b;

    public a(m8.g gVar) {
        this.f4694b = gVar;
    }

    public final p a() {
        o oVar = new o();
        while (true) {
            String strJ = this.f4694b.j(this.f4693a);
            this.f4693a -= (long) strJ.length();
            if (strJ.length() == 0) {
                return oVar.b();
            }
            int iG0 = i.G0(strJ, ':', 1, false, 4);
            if (iG0 != -1) {
                String strSubstring = strJ.substring(0, iG0);
                v4.d.l(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring2 = strJ.substring(iG0 + 1);
                v4.d.l(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                oVar.a(strSubstring, strSubstring2);
            } else {
                if (strJ.charAt(0) == ':') {
                    strJ = strJ.substring(1);
                    v4.d.l(strJ, "(this as java.lang.String).substring(startIndex)");
                }
                oVar.a("", strJ);
            }
        }
    }
}
