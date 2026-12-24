package i8;

import a8.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class k extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f5258c;

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0063 A[SYNTHETIC] */
    static {
        int i9;
        boolean z;
        int i10;
        Integer numValueOf;
        int iDigit;
        int i11;
        String property = System.getProperty("java.specification.version");
        boolean z8 = true;
        Integer num = null;
        if (property != null) {
            v4.d.q(10);
            int length = property.length();
            if (length != 0) {
                char cCharAt = property.charAt(0);
                int i12 = -2147483647;
                if (v4.d.v(cCharAt, 48) < 0) {
                    if (length != 1) {
                        if (cCharAt == '-') {
                            i12 = Integer.MIN_VALUE;
                            i9 = 1;
                            z = true;
                            i10 = 0;
                            int i13 = -59652323;
                            while (true) {
                                if (i9 < length) {
                                    if (z) {
                                        numValueOf = Integer.valueOf(i10);
                                    } else {
                                        numValueOf = Integer.valueOf(-i10);
                                    }
                                    num = numValueOf;
                                    break;
                                }
                                iDigit = Character.digit((int) property.charAt(i9), 10);
                                if (iDigit >= 0 || ((i10 < i13 && (i13 != -59652323 || i10 < (i13 = i12 / 10))) || (i11 = i10 * 10) < i12 + iDigit)) {
                                    break;
                                }
                                i10 = i11 - iDigit;
                                i9++;
                            }
                        } else {
                            i9 = cCharAt == '+' ? 1 : 0;
                        }
                    }
                }
                z = false;
                i10 = 0;
                int i14 = -59652323;
                while (true) {
                    if (i9 < length) {
                        if (z) {
                            numValueOf = Integer.valueOf(i10);
                        } else {
                            numValueOf = Integer.valueOf(-i10);
                        }
                        num = numValueOf;
                        break;
                    }
                    iDigit = Character.digit((int) property.charAt(i9), 10);
                    if (iDigit >= 0) {
                        break;
                    }
                    i10 = i11 - iDigit;
                    i9++;
                }
            }
        }
        if (num == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
            } catch (NoSuchMethodException unused) {
                z8 = false;
            }
        } else if (num.intValue() < 9) {
            z8 = false;
        }
        f5258c = z8;
    }

    @Override // i8.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        v4.d.m(list, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((v) obj) != v.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(r7.e.y0(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((v) it.next()).f495s);
        }
        v4.d.l(sSLParameters, "sslParameters");
        Object[] array = arrayList2.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        sSLParameters.setApplicationProtocols((String[]) array);
        sSLSocket.setSSLParameters(sSLParameters);
    }

    @Override // i8.n
    public final String f(SSLSocket sSLSocket) {
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol == null) {
                return null;
            }
            if (applicationProtocol.hashCode() == 0 && applicationProtocol.equals("")) {
                return null;
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
