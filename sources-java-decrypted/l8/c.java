package l8;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import r7.i;
import z6.q;

/* JADX INFO: loaded from: classes.dex */
public final class c implements HostnameVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f6365a = new c();

    public static List a(X509Certificate x509Certificate, int i9) {
        Object obj;
        q qVar = q.f11103s;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames != null) {
                ArrayList arrayList = new ArrayList();
                for (List<?> list : subjectAlternativeNames) {
                    if (list != null && list.size() >= 2 && !(!v4.d.c(list.get(0), Integer.valueOf(i9))) && (obj = list.get(1)) != null) {
                        arrayList.add((String) obj);
                    }
                }
                return arrayList;
            }
        } catch (CertificateParsingException unused) {
        }
        return qVar;
    }

    public static boolean b(String str, X509Certificate x509Certificate) {
        int length;
        v4.d.m(str, "host");
        byte[] bArr = b8.c.f2346a;
        r7.d dVar = b8.c.f2351f;
        dVar.getClass();
        if (dVar.f8002s.matcher(str).matches()) {
            String strR0 = v4.d.r0(str);
            List listA = a(x509Certificate, 7);
            if (!(listA instanceof Collection) || !listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    if (v4.d.c(strR0, v4.d.r0((String) it.next()))) {
                        return true;
                    }
                }
            }
        } else {
            Locale locale = Locale.US;
            v4.d.l(locale, "Locale.US");
            String lowerCase = str.toLowerCase(locale);
            v4.d.l(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            List<String> listA2 = a(x509Certificate, 2);
            if (!(listA2 instanceof Collection) || !listA2.isEmpty()) {
                for (String strConcat : listA2) {
                    if (lowerCase.length() != 0 && !i.U0(lowerCase, ".", false) && !lowerCase.endsWith("..") && strConcat != null && strConcat.length() != 0 && !i.U0(strConcat, ".", false) && !strConcat.endsWith("..")) {
                        String strConcat2 = !lowerCase.endsWith(".") ? lowerCase.concat(".") : lowerCase;
                        if (!strConcat.endsWith(".")) {
                            strConcat = strConcat.concat(".");
                        }
                        Locale locale2 = Locale.US;
                        v4.d.l(locale2, "Locale.US");
                        if (strConcat == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        String lowerCase2 = strConcat.toLowerCase(locale2);
                        v4.d.l(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                        if (!i.A0(lowerCase2, "*")) {
                            if (v4.d.c(strConcat2, lowerCase2)) {
                                return true;
                            }
                        } else if (i.U0(lowerCase2, "*.", false) && i.G0(lowerCase2, '*', 1, false, 4) == -1 && strConcat2.length() >= lowerCase2.length() && !v4.d.c("*.", lowerCase2)) {
                            String strSubstring = lowerCase2.substring(1);
                            v4.d.l(strSubstring, "(this as java.lang.String).substring(startIndex)");
                            if (strConcat2.endsWith(strSubstring) && ((length = strConcat2.length() - strSubstring.length()) <= 0 || i.K0(strConcat2, '.', length - 1, 4) == -1)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        v4.d.m(str, "host");
        v4.d.m(sSLSession, "session");
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            if (certificate != null) {
                return b(str, (X509Certificate) certificate);
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
        } catch (SSLException unused) {
            return false;
        }
    }
}
