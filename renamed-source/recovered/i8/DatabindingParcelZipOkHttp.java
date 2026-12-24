// [reconstructed] Original obfuscated name: i8.l
// [reconstructed] Recovered name: recovered.i8.DatabindingParcelZipOkHttp (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `mOverlapAnchor`, `PopupWindowCompatApi21`, `does not have a NavController set`, `TLS_NULL_WITH_NULL_NULL`; pemakaian databinding `l.h(view,id)` = findViewById generated
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.i8;

import a8.c0;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EdgeEffect;
import android.widget.PopupWindow;
import androidx.emoji2.text.w;
import androidx.fragment.app.n0;
import recovered.c0.PathBuilderVector;
import com.google.android.gms.internal.measurement.q0;
import j.e0;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import java.util.zip.ZipException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import androidx.navigation.NavController;
import r.j0;
import androidx.compose.ui.graphics.SolidColor;
import recovered.s0.AndroidxComposeUiGraphics;
import s5.u;
import v2.o;
import recovered.w0.VectorStatikKosong;
import z6.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class DatabindingParcelZipOkHttp {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Method f5259s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f5260t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Field f5261u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f5262v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static q0 f5263w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static boolean f5264x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static androidx.compose.ui.graphics.vector.ImageVector f5265y;

    public static byte[] A(FileInputStream fileInputStream, int i9, int i10) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i10];
            byte[] bArr2 = new byte[2048];
            int i11 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i11 < i9) {
                int i12 = fileInputStream.read(bArr2);
                if (i12 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i9 + " bytes");
                }
                inflateandroidx.compose.foundation.BorderStrokeetInput(bArr2, 0, i12);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i10 - iInflate);
                    i11 += i12;
                } catch (DataFormatException e9) {
                    throw new IllegalStateException(e9.getMessage());
                }
            }
            if (i11 == i9) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i9 + " actual=" + i11);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static long B(InputStream inputStream, int i9) throws IOException {
        byte[] bArrZ = z(inputStream, i9);
        long j5 = 0;
        for (int i10 = 0; i10 < i9; i10++) {
            j5 += ((long) (bArrZ[i10] & 255)) << (i10 * 8);
        }
        return j5;
    }

    public static void D(e0 e0Var, boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            o.c(e0Var, z);
            return;
        }
        if (!f5262v) {
            try {
                Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                f5261u = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e9) {
                Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", e9);
            }
            f5262v = true;
        }
        Field field = f5261u;
        if (field != null) {
            try {
                field.set(e0Var, Boolean.valueOf(z));
            } catch (IllegalAccessException e10) {
                Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", e10);
            }
        }
    }

    public static void E(PopupWindow popupWindow, int i9) {
        if (Build.VERSION.SDK_INT >= 23) {
            o.d(popupWindow, i9);
            return;
        }
        if (!f5260t) {
            try {
                Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                f5259s = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            f5260t = true;
        }
        Method method = f5259s;
        if (method != null) {
            try {
                methorecovered.d.AndroidxAppcompatAppAlertDialognvoke(popupWindow, Integer.valueOf(i9));
            } catch (Exception unused2) {
            }
        }
    }

    public static void H(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z);
        } else if (f5264x) {
            try {
                viewGroup.suppressLayout(z);
            } catch (NoSuchMethodError unused) {
                f5264x = false;
            }
        }
    }

    public static void J(Parcel parcel, int i9, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iQ = Q(parcel, i9);
        parcel.writeBundle(bundle);
        T(parcel, iQ);
    }

    public static void K(Parcel parcel, int i9, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iQ = Q(parcel, i9);
        parcel.writeStrongBinder(iBinder);
        T(parcel, iQ);
    }

    public static void L(Parcel parcel, int i9, Parcelable parcelable, int i10) {
        if (parcelable == null) {
            return;
        }
        int iQ = Q(parcel, i9);
        parcelable.writeToParcel(parcel, i10);
        T(parcel, iQ);
    }

    public static void M(Parcel parcel, int i9, String str) {
        if (str == null) {
            return;
        }
        int iQ = Q(parcel, i9);
        parcel.writeString(str);
        T(parcel, iQ);
    }

    public static void N(Parcel parcel, int i9, Parcelable[] parcelableArr, int i10) {
        if (parcelableArr == null) {
            return;
        }
        int iQ = Q(parcel, i9);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i10);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        T(parcel, iQ);
    }

    public static void O(ByteArrayOutputStream byteArrayOutputStream, long j5, int i9) throws IOException {
        byte[] bArr = new byte[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            bArr[i10] = (byte) ((j5 >> (i10 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void P(ByteArrayOutputStream byteArrayOutputStream, int i9) throws IOException {
        O(byteArrayOutputStream, i9, 2);
    }

    public static int Q(Parcel parcel, int i9) {
        parcel.writeInt(i9 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static String R(String str, String[] strArr, String[] strArr2) {
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i9 = 0; i9 < iMin; i9++) {
            String str2 = strArr[i9];
            if ((str == null && str2 == null) || (str != null && str.equals(str2))) {
                return strArr2[i9];
            }
        }
        return null;
    }

    public static /* synthetic */ Set S(Object[] objArr) {
        HashSet hashSet = new HashSet(objArr.length);
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
            if (!hashSet.add(obj)) {
                throw new IllegalArgumentException("duplicate element: " + obj);
            }
        }
        return Collectionrecovered.s.CoroutineGestureSlider2nmodifiableSet(hashSet);
    }

    public static void T(Parcel parcel, int i9) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i9 - 4);
        parcel.writeInt(iDataPosition - i9);
        parcel.setDataPosition(iDataPosition);
    }

    public static void U(Parcel parcel, int i9, int i10) {
        parcel.writeInt(i9 | (i10 << 16));
    }

    public static byte[] e(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static boolean f(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static w g(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length();
        long j5 = length - 22;
        if (j5 < 0) {
            throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
        }
        long j9 = length - 65558;
        long j10 = j9 >= 0 ? j9 : 0L;
        int iReverseBytes = Integer.reverseBytes(101010256);
        do {
            randomAccessFile.seek(j5);
            if (randomAccessFile.readInt() == iReverseBytes) {
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                w wVar = new w();
                wVar.f1268b = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                wVar.f1267a = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                return wVar;
            }
            j5--;
        } while (j5 >= j10);
        throw new ZipException("End Of Central Directory signature not found");
    }

    public static View h(View view, int i9) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View viewFindViewById = viewGroup.getChildAt(i10).findViewById(i9);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }

    public static final a0 i(View view) {
        recovered.v4.DiDalamnyaXLong.m(view, "view");
        a0 a0Var = (a0) recovered.q7.KotlinSequencesSequencesKtBucket2.z(recovered.q7.KotlinSequencesSequencesKtBucket2.A(recovered.q7.KotlinSequencesSequencesKtBucket.y(view, recovered.k3.NavOptionsMerged.B), recovered.k3.NavOptionsMerged.C));
        if (a0Var != null) {
            return a0Var;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    public static a8.n j(SSLSession sSLSession) throws IOException {
        List listJ;
        List listJ2 = q.f11103s;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null".toString());
        }
        int iHashCode = cipherSuite.hashCode();
        if (iHashCode == 1019404634 ? cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") : iHashCode == 1208658923 && cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        }
        a8.g gVarD = a8.g.f426t.d(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null".toString());
        }
        if (recovered.v4.DiDalamnyaXLong.c("NONE", protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        c0 c0VarL = recovered.n0.AndroidxComposeUiModifier(protocol);
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            listJ = peerCertificates != null ? b8.c.j((Certificate[]) Arrays.copyOf(peerCertificates, peerCertificates.length)) : listJ2;
        } catch (SSLPeerUnverifiedException unused) {
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listJ2 = b8.c.j((Certificate[]) Arrays.copyOf(localCertificates, localCertificates.length));
        }
        return new a8.n(c0VarL, gVarD, listJ2, new j0(26, listJ));
    }

    public static float DatabindingParcelZipOkHttp(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return v2.f.b(edgeEffect);
        }
        return 0.0f;
    }

    public static final androidx.compose.ui.graphics.vector.ImageVector m() {
        androidx.compose.ui.graphics.vector.ImageVector eVar = f5265y;
        if (eVar != null) {
            return eVar;
        }
        recovered.w0.ImageVectorBuilder dVar = new recovered.w0.ImageVectorBuilder("Filled.Gamepad");
        int i9 = b1.f9434a;
        g0 g0Var = new g0(r.f8397b);
        r1 r1Var = new r1(0);
        r1Var.i(15.0f, 7.5f);
        r1Var.l(2.0f);
        r1Var.e(9.0f);
        r1Var.m(5.5f);
        r1Var.h(3.0f, 3.0f);
        r1Var.h(3.0f, -3.0f);
        r1Var.b();
        r1Var.i(7.5f, 9.0f);
        r1Var.e(2.0f);
        r1Var.m(6.0f);
        r1Var.f(5.5f);
        r1Var.h(3.0f, -3.0f);
        r1Var.h(-3.0f, -3.0f);
        r1Var.b();
        r1Var.i(9.0f, 16.5f);
        r1Var.l(22.0f);
        r1Var.f(6.0f);
        r1Var.m(-5.5f);
        r1Var.h(-3.0f, -3.0f);
        r1Var.h(-3.0f, 3.0f);
        r1Var.b();
        r1Var.i(16.5f, 9.0f);
        r1Var.h(-3.0f, 3.0f);
        r1Var.h(3.0f, 3.0f);
        r1Var.e(22.0f);
        r1Var.l(9.0f);
        r1Var.f(-5.5f);
        r1Var.b();
        recovered.w0.ImageVectorBuilder.a(dVar, r1Var.f2607a, g0Var);
        androidx.compose.ui.graphics.vector.ImageVector eVarB = dVar.b();
        f5265y = eVarB;
        return eVarB;
    }

    public static boolean p(MotionEvent motionEvent, int i9) {
        return (motionEvent.getSource() & i9) == i9;
    }

    public static float u(EdgeEffect edgeEffect, float f9, float f10) {
        if (Build.VERSION.SDK_INT >= 31) {
            return v2.f.c(edgeEffect, f9, f10);
        }
        v2.e.a(edgeEffect, f9, f10);
        return f9;
    }

    public static byte[] z(InputStream inputStream, int i9) throws IOException {
        byte[] bArr = new byte[i9];
        int i10 = 0;
        while (i10 < i9) {
            int i11 = inputStream.read(bArr, i10, i9 - i10);
            if (i11 < 0) {
                throw new IllegalStateException(recovered.a2.StringBuilderConstraintLayoutCompose.k("Not enough bytes to read: ", i9));
            }
            i10 += i11;
        }
        return bArr;
    }

    public void C() {
    }

    public abstract void F();

    public abstract void G();

    public abstract boolean I(View view, int i9);

    public boolean b() {
        return false;
    }

    public abstract int c(View view, int i9);

    public abstract int d(View view, int i9);

    public abstract void k(float f9, float f10, u uVar);

    public int n(View view) {
        return 0;
    }

    public int o() {
        return 0;
    }

    public abstract View q(int i9);

    public abstract void r(int i9);

    public abstract void s(Typeface typeface, boolean z);

    public abstract boolean t();

    public void v(View view, int i9) {
    }

    public abstract void w(int i9);

    public abstract void x(View view, int i9, int i10);

    public abstract void y(View view, float f9, float f10);
}
