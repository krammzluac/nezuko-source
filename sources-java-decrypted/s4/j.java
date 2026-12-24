package s4;

import a8.v;
import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j implements e, f6.g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8500s;

    public /* synthetic */ j(int i9) {
        this.f8500s = i9;
    }

    public static int b(int i9, int i10, int i11) throws IOException {
        if ((i10 & 8) != 0) {
            i9--;
        }
        if (i11 <= i9) {
            return i9 - i11;
        }
        throw new IOException(a2.a.m("PROTOCOL_ERROR padding ", i11, " > remaining length ", i9));
    }

    public static f8.h c(String str) throws ProtocolException {
        int i9;
        String strSubstring;
        v4.d.m(str, "statusLine");
        boolean zU0 = r7.i.U0(str, "HTTP/1.", false);
        v vVar = v.HTTP_1_0;
        if (zU0) {
            i9 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                vVar = v.HTTP_1_1;
            }
        } else {
            if (!r7.i.U0(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i9 = 4;
        }
        int i10 = i9 + 3;
        if (str.length() < i10) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            String strSubstring2 = str.substring(i9, i10);
            v4.d.l(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            int i11 = Integer.parseInt(strSubstring2);
            if (str.length() <= i10) {
                strSubstring = "";
            } else {
                if (str.charAt(i10) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i9 + 4);
                v4.d.l(strSubstring, "(this as java.lang.String).substring(startIndex)");
            }
            return new f8.h(vVar, i11, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    @Override // f6.g
    public final List a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (f6.c cVar : componentRegistrar.getComponents()) {
            String str = cVar.f4370a;
            if (str != null) {
                cVar = new f6.c(str, cVar.f4371b, cVar.f4372c, cVar.f4373d, cVar.f4374e, new q6.d(1, cVar, str), cVar.f4376g);
            }
            arrayList.add(cVar);
        }
        return arrayList;
    }

    @Override // s4.e
    public final d e(Context context, String str, c cVar) {
        int i9 = -1;
        int i10 = 0;
        switch (this.f8500s) {
            case 0:
                d dVar = new d();
                dVar.f8471a = cVar.b(context, str);
                int iC = cVar.c(context, str, true);
                dVar.f8472b = iC;
                int i11 = dVar.f8471a;
                if (i11 == 0) {
                    if (iC == 0) {
                        i9 = 0;
                    }
                    dVar.f8473c = i9;
                    return dVar;
                }
                i10 = i11;
                if (i10 < iC) {
                    i9 = 1;
                }
                dVar.f8473c = i9;
                return dVar;
            default:
                d dVar2 = new d();
                dVar2.f8471a = cVar.b(context, str);
                int iC2 = cVar.c(context, str, true);
                dVar2.f8472b = iC2;
                int i12 = dVar2.f8471a;
                if (i12 == 0) {
                    if (iC2 == 0) {
                        i9 = 0;
                    }
                    dVar2.f8473c = i9;
                    return dVar2;
                }
                i10 = i12;
                if (iC2 >= i10) {
                    i9 = 1;
                }
                dVar2.f8473c = i9;
                return dVar2;
        }
    }
}
