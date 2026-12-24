package androidx.fragment.app;

import android.content.Context;
import android.graphics.Typeface;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements androidx.lifecycle.w0, e1.j, g1.z0, p1.o, s4.e, s4.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static n0 f1418t;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f1419s;

    public /* synthetic */ n0(int i9) {
        this.f1419s = i9;
    }

    public static void f(int i9, int i10) {
        if (i9 < 0 || i9 >= i10) {
            throw new IndexOutOfBoundsException(a2.a.m("index: ", i9, ", size: ", i10));
        }
    }

    public static void g(int i9, int i10) {
        if (i9 < 0 || i9 > i10) {
            throw new IndexOutOfBoundsException(a2.a.m("index: ", i9, ", size: ", i10));
        }
    }

    public static void h(int i9, int i10, int i11) {
        if (i9 >= 0 && i10 <= i11) {
            if (i9 > i10) {
                throw new IllegalArgumentException(a2.a.m("fromIndex: ", i9, " > toIndex: ", i10));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i9 + ", toIndex: " + i10 + ", size: " + i11);
    }

    public static Typeface j(String str, p1.l lVar, int i9) {
        Typeface typefaceCreate;
        String str2;
        if (p1.j.a(i9, 0) && v4.d.c(lVar, p1.l.f7031u) && (str == null || str.length() == 0)) {
            typefaceCreate = Typeface.DEFAULT;
            str2 = "DEFAULT";
        } else {
            typefaceCreate = Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), lVar.f7035s, p1.j.a(i9, 1));
            str2 = "create(\n            fami…ontStyle.Italic\n        )";
        }
        v4.d.l(typefaceCreate, str2);
        return typefaceCreate;
    }

    public static Typeface k(String str, p1.l lVar, int i9) {
        Typeface typefaceDefaultFromStyle;
        String str2;
        if (p1.j.a(i9, 0) && v4.d.c(lVar, p1.l.f7031u) && (str == null || str.length() == 0)) {
            Typeface typeface = Typeface.DEFAULT;
            v4.d.l(typeface, "DEFAULT");
            return typeface;
        }
        int iT = a6.b.t(lVar, i9);
        if (str == null || str.length() == 0) {
            typefaceDefaultFromStyle = Typeface.defaultFromStyle(iT);
            str2 = "{\n            Typeface.d…le(targetStyle)\n        }";
        } else {
            typefaceDefaultFromStyle = Typeface.create(str, iT);
            str2 = "{\n            Typeface.c…y, targetStyle)\n        }";
        }
        v4.d.l(typefaceDefaultFromStyle, str2);
        return typefaceDefaultFromStyle;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static a8.c0 l(String str) {
        v4.d.m(str, "javaName");
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return a8.c0.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return a8.c0.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return a8.c0.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return a8.c0.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return a8.c0.SSL_3_0;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
    }

    public static a8.v m(String str) throws IOException {
        a8.v vVar = a8.v.HTTP_1_0;
        if (!v4.d.c(str, "http/1.0")) {
            vVar = a8.v.HTTP_1_1;
            if (!v4.d.c(str, "http/1.1")) {
                vVar = a8.v.H2_PRIOR_KNOWLEDGE;
                if (!v4.d.c(str, "h2_prior_knowledge")) {
                    vVar = a8.v.HTTP_2;
                    if (!v4.d.c(str, "h2")) {
                        vVar = a8.v.SPDY_3;
                        if (!v4.d.c(str, "spdy/3.1")) {
                            vVar = a8.v.QUIC;
                            if (!v4.d.c(str, "quic")) {
                                throw new IOException("Unexpected protocol: ".concat(str));
                            }
                        }
                    }
                }
            }
        }
        return vVar;
    }

    @Override // androidx.lifecycle.w0
    public androidx.lifecycle.t0 a(Class cls) {
        switch (this.f1419s) {
            case 0:
                return new o0(true);
            case 1:
                return new i3.b();
            default:
                return new k3.r();
        }
    }

    @Override // s4.c
    public int b(Context context, String str) {
        return this.f1419s;
    }

    @Override // s4.c
    public int c(Context context, String str, boolean z) {
        return 0;
    }

    @Override // androidx.lifecycle.w0
    public androidx.lifecycle.t0 d(Class cls, h3.d dVar) {
        switch (this.f1419s) {
            case 0:
                break;
            case 1:
                break;
        }
        return a(cls);
    }

    @Override // s4.e
    public s4.d e(Context context, String str, s4.c cVar) {
        int i9 = -1;
        int i10 = 0;
        switch (this.f1419s) {
            case 0:
                s4.d dVar = new s4.d();
                int iC = cVar.c(context, str, false);
                dVar.f8472b = iC;
                dVar.f8473c = iC != 0 ? 1 : 0;
                return dVar;
            case 1:
                s4.d dVar2 = new s4.d();
                int iB = cVar.b(context, str);
                dVar2.f8471a = iB;
                int iC2 = iB != 0 ? cVar.c(context, str, false) : cVar.c(context, str, true);
                dVar2.f8472b = iC2;
                int i11 = dVar2.f8471a;
                if (i11 == 0) {
                    if (iC2 == 0) {
                        i9 = 0;
                    }
                    dVar2.f8473c = i9;
                    return dVar2;
                }
                i10 = i11;
                if (i10 < iC2) {
                    i9 = 1;
                }
                dVar2.f8473c = i9;
                return dVar2;
            default:
                s4.d dVar3 = new s4.d();
                int iB2 = cVar.b(context, str);
                dVar3.f8471a = iB2;
                int iC3 = iB2 != 0 ? cVar.c(context, str, false) : cVar.c(context, str, true);
                dVar3.f8472b = iC3;
                int i12 = dVar3.f8471a;
                if (i12 == 0) {
                    if (iC3 == 0) {
                        i9 = 0;
                    }
                    dVar3.f8473c = i9;
                    return dVar3;
                }
                i10 = i12;
                if (iC3 >= i10) {
                    i9 = 1;
                }
                dVar3.f8473c = i9;
                return dVar3;
        }
    }

    public long i(long j5, long j9) {
        switch (this.f1419s) {
            case 4:
                float fMin = Math.min(r0.f.d(j9) / r0.f.d(j5), r0.f.b(j9) / r0.f.b(j5));
                return androidx.compose.ui.layout.a.a(fMin, fMin);
            default:
                float fMin2 = (r0.f.d(j5) > r0.f.d(j9) || r0.f.b(j5) > r0.f.b(j9)) ? Math.min(r0.f.d(j9) / r0.f.d(j5), r0.f.b(j9) / r0.f.b(j5)) : 1.0f;
                return androidx.compose.ui.layout.a.a(fMin2, fMin2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0(int i9, int i10) {
        this(4);
        this.f1419s = i9;
        switch (i9) {
            case 5:
                this(5);
                break;
            case 6:
                this(6);
                break;
            case 7:
                this(7);
                break;
            case NezukoMenu.$stable /* 8 */:
                this(8);
                break;
            case 9:
                this(9);
                break;
            case 10:
                this(10);
                break;
            case 11:
                this(11);
                break;
            case 12:
                this(12);
                break;
            case 13:
                this(13);
                break;
            case 14:
                this(14);
                break;
            case 15:
                this(15);
                break;
            case 16:
                this(16);
                break;
            case 17:
                this(17);
                break;
            case 18:
                this(18);
                break;
            case 19:
                this(19);
                break;
            case 20:
                this(20);
                break;
            case 21:
                this(21);
                break;
            case 22:
                this(22);
                break;
            case 23:
                this(23);
                break;
            case 24:
                this(24);
                break;
            case 25:
                this(25);
                break;
            case 26:
                this(26);
                break;
            case 27:
                this(27);
                break;
            case 28:
                this(28);
                break;
            case 29:
                this(29);
                break;
            default:
                break;
        }
    }
}
