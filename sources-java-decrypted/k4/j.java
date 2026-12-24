package k4;

import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import m4.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6094b;

    public j(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData");
        q4.a.o(bArr.length == 25);
        this.f6094b = Arrays.hashCode(bArr);
    }

    public static byte[] u(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e9) {
            throw new AssertionError(e9);
        }
    }

    @Override // m4.j
    public final r4.a a() {
        return new r4.b(v());
    }

    public final boolean equals(Object obj) {
        r4.a aVarA;
        if (obj != null && (obj instanceof m4.j)) {
            try {
                m4.j jVar = (m4.j) obj;
                if (jVar.h() == this.f6094b && (aVarA = jVar.a()) != null) {
                    return Arrays.equals(v(), (byte[]) r4.b.v(aVarA));
                }
                return false;
            } catch (RemoteException e9) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e9);
            }
        }
        return false;
    }

    @Override // m4.j
    public final int h() {
        return this.f6094b;
    }

    public final int hashCode() {
        return this.f6094b;
    }

    public abstract byte[] v();
}
