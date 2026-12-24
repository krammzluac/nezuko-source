package j8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public class g implements o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f5723f = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f5724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f5725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f5726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f5727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f5728e;

    public g(Class cls) throws NoSuchMethodException {
        this.f5728e = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        v4.d.l(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f5724a = declaredMethod;
        this.f5725b = cls.getMethod("setHostname", String.class);
        this.f5726c = cls.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f5727d = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // j8.o
    public final boolean a(SSLSocket sSLSocket) {
        return this.f5728e.isInstance(sSLSocket);
    }

    @Override // j8.o
    public final String b(SSLSocket sSLSocket) {
        if (!this.f5728e.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f5726c.invoke(sSLSocket, new Object[0]);
            if (bArr == null) {
                return null;
            }
            Charset charset = StandardCharsets.UTF_8;
            v4.d.l(charset, "StandardCharsets.UTF_8");
            return new String(bArr, charset);
        } catch (IllegalAccessException e9) {
            throw new AssertionError(e9);
        } catch (NullPointerException e10) {
            if (v4.d.c(e10.getMessage(), "ssl == null")) {
                return null;
            }
            throw e10;
        } catch (InvocationTargetException e11) {
            throw new AssertionError(e11);
        }
    }

    @Override // j8.o
    public final boolean c() {
        boolean z = i8.c.f5237e;
        return i8.c.f5237e;
    }

    @Override // j8.o
    public final void d(SSLSocket sSLSocket, String str, List list) {
        v4.d.m(list, "protocols");
        if (this.f5728e.isInstance(sSLSocket)) {
            try {
                this.f5724a.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f5725b.invoke(sSLSocket, str);
                }
                Method method = this.f5727d;
                i8.n nVar = i8.n.f5268a;
                method.invoke(sSLSocket, j6.d.e(list));
            } catch (IllegalAccessException e9) {
                throw new AssertionError(e9);
            } catch (InvocationTargetException e10) {
                throw new AssertionError(e10);
            }
        }
    }
}
