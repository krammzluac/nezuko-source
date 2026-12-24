package r3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import r.y1;
import v1.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f7953a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f7954b = {112, 114, 111, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f7955c = {112, 114, 109, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f7956d = {48, 49, 53, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f7957e = {48, 49, 48, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f7958f = {48, 48, 57, 0};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f7959g = {48, 48, 53, 0};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f7960h = {48, 48, 49, 0};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f7961i = {48, 48, 49, 0};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f7962j = {48, 48, 50, 0};

    public static byte[] a(c[] cVarArr, byte[] bArr) throws IOException {
        int i9 = 0;
        int length = 0;
        for (c cVar : cVarArr) {
            length += ((((cVar.f7950g * 2) + 7) & (-8)) / 8) + (cVar.f7948e * 2) + b(cVar.f7944a, cVar.f7945b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + cVar.f7949f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, f7958f)) {
            int length2 = cVarArr.length;
            while (i9 < length2) {
                c cVar2 = cVarArr[i9];
                m(byteArrayOutputStream, cVar2, b(cVar2.f7944a, cVar2.f7945b, bArr));
                o(byteArrayOutputStream, cVar2);
                l(byteArrayOutputStream, cVar2);
                n(byteArrayOutputStream, cVar2);
                i9++;
            }
        } else {
            for (c cVar3 : cVarArr) {
                m(byteArrayOutputStream, cVar3, b(cVar3.f7944a, cVar3.f7945b, bArr));
            }
            int length3 = cVarArr.length;
            while (i9 < length3) {
                c cVar4 = cVarArr[i9];
                o(byteArrayOutputStream, cVar4);
                l(byteArrayOutputStream, cVar4);
                n(byteArrayOutputStream, cVar4);
                i9++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static String b(String str, String str2, byte[] bArr) {
        byte[] bArr2 = f7960h;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f7959g;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            return ":".equals(obj) ? str2.replace("!", ":") : str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            return ":".equals(obj) ? str2.replace("!", ":") : str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return a2.a.q(a2.a.r(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
    }

    public static int c(int i9, int i10, int i11) {
        if (i9 == 1) {
            throw new IllegalStateException("HOT methods are not stored in the bitmap");
        }
        if (i9 == 2) {
            return i10;
        }
        if (i9 == 4) {
            return i10 + i11;
        }
        throw new IllegalStateException(a2.a.k("Unexpected flag: ", i9));
    }

    public static void d(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static int[] e(ByteArrayInputStream byteArrayInputStream, int i9) {
        int[] iArr = new int[i9];
        int iB = 0;
        for (int i10 = 0; i10 < i9; i10++) {
            iB += (int) i8.l.B(byteArrayInputStream, 2);
            iArr[i10] = iB;
        }
        return iArr;
    }

    public static c[] f(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, c[] cVarArr) throws IOException {
        byte[] bArr3 = f7961i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, f7962j)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iB = (int) i8.l.B(fileInputStream, 2);
            byte[] bArrA = i8.l.A(fileInputStream, (int) i8.l.B(fileInputStream, 4), (int) i8.l.B(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrA);
            try {
                c[] cVarArrH = h(byteArrayInputStream, bArr2, iB, cVarArr);
                byteArrayInputStream.close();
                return cVarArrH;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(f7956d, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iB2 = (int) i8.l.B(fileInputStream, 1);
        byte[] bArrA2 = i8.l.A(fileInputStream, (int) i8.l.B(fileInputStream, 4), (int) i8.l.B(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrA2);
        try {
            c[] cVarArrG = g(byteArrayInputStream2, iB2, cVarArr);
            byteArrayInputStream2.close();
            return cVarArrG;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static c[] g(ByteArrayInputStream byteArrayInputStream, int i9, c[] cVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        if (i9 != cVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i9];
        int[] iArr = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int iB = (int) i8.l.B(byteArrayInputStream, 2);
            iArr[i10] = (int) i8.l.B(byteArrayInputStream, 2);
            strArr[i10] = new String(i8.l.z(byteArrayInputStream, iB), StandardCharsets.UTF_8);
        }
        for (int i11 = 0; i11 < i9; i11++) {
            c cVar = cVarArr[i11];
            if (!cVar.f7945b.equals(strArr[i11])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i12 = iArr[i11];
            cVar.f7948e = i12;
            cVar.f7951h = e(byteArrayInputStream, i12);
        }
        return cVarArr;
    }

    public static c[] h(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i9, c[] cVarArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        if (i9 != cVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i10 = 0; i10 < i9; i10++) {
            i8.l.B(byteArrayInputStream, 2);
            String str = new String(i8.l.z(byteArrayInputStream, (int) i8.l.B(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jB = i8.l.B(byteArrayInputStream, 4);
            int iB = (int) i8.l.B(byteArrayInputStream, 2);
            c cVar = null;
            if (cVarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i11 = 0; i11 < cVarArr.length; i11++) {
                    if (cVarArr[i11].f7945b.equals(strSubstring)) {
                        cVar = cVarArr[i11];
                        break;
                    }
                }
            }
            if (cVar == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            cVar.f7947d = jB;
            int[] iArrE = e(byteArrayInputStream, iB);
            if (Arrays.equals(bArr, f7960h)) {
                cVar.f7948e = iB;
                cVar.f7951h = iArrE;
            }
        }
        return cVarArr;
    }

    public static c[] i(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, f7957e)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iB = (int) i8.l.B(fileInputStream, 1);
        byte[] bArrA = i8.l.A(fileInputStream, (int) i8.l.B(fileInputStream, 4), (int) i8.l.B(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrA);
        try {
            c[] cVarArrJ = j(byteArrayInputStream, str, iB);
            byteArrayInputStream.close();
            return cVarArrJ;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static c[] j(ByteArrayInputStream byteArrayInputStream, String str, int i9) throws IOException {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new c[0];
        }
        c[] cVarArr = new c[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int iB = (int) i8.l.B(byteArrayInputStream, 2);
            int iB2 = (int) i8.l.B(byteArrayInputStream, 2);
            cVarArr[i10] = new c(str, new String(i8.l.z(byteArrayInputStream, iB), StandardCharsets.UTF_8), i8.l.B(byteArrayInputStream, 4), iB2, (int) i8.l.B(byteArrayInputStream, 4), (int) i8.l.B(byteArrayInputStream, 4), new int[iB2], new TreeMap());
        }
        for (int i11 = 0; i11 < i9; i11++) {
            c cVar = cVarArr[i11];
            int iAvailable = byteArrayInputStream.available() - cVar.f7949f;
            int iB3 = 0;
            while (true) {
                int iAvailable2 = byteArrayInputStream.available();
                treeMap = cVar.f7952i;
                if (iAvailable2 <= iAvailable) {
                    break;
                }
                iB3 += (int) i8.l.B(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iB3), 1);
                for (int iB4 = (int) i8.l.B(byteArrayInputStream, 2); iB4 > 0; iB4--) {
                    i8.l.B(byteArrayInputStream, 2);
                    int iB5 = (int) i8.l.B(byteArrayInputStream, 1);
                    if (iB5 != 6 && iB5 != 7) {
                        while (iB5 > 0) {
                            i8.l.B(byteArrayInputStream, 1);
                            for (int iB6 = (int) i8.l.B(byteArrayInputStream, 1); iB6 > 0; iB6--) {
                                i8.l.B(byteArrayInputStream, 2);
                            }
                            iB5--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != iAvailable) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            cVar.f7951h = e(byteArrayInputStream, cVar.f7948e);
            int i12 = cVar.f7950g;
            BitSet bitSetValueOf = BitSet.valueOf(i8.l.z(byteArrayInputStream, (((i12 * 2) + 7) & (-8)) / 8));
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = bitSetValueOf.get(c(2, i13, i12)) ? 2 : 0;
                if (bitSetValueOf.get(c(4, i13, i12))) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(i14 | num.intValue()));
                }
            }
        }
        return cVarArr;
    }

    public static boolean k(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, c[] cVarArr) throws IOException {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f7956d;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f7957e;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrA = a(cVarArr, bArr3);
                i8.l.O(byteArrayOutputStream, cVarArr.length, 1);
                i8.l.O(byteArrayOutputStream, bArrA.length, 4);
                byte[] bArrE = i8.l.e(bArrA);
                i8.l.O(byteArrayOutputStream, bArrE.length, 4);
                byteArrayOutputStream.write(bArrE);
                return true;
            }
            byte[] bArr4 = f7959g;
            if (Arrays.equals(bArr, bArr4)) {
                i8.l.O(byteArrayOutputStream, cVarArr.length, 1);
                for (c cVar : cVarArr) {
                    int size = cVar.f7952i.size() * 4;
                    String strB = b(cVar.f7944a, cVar.f7945b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    i8.l.P(byteArrayOutputStream, strB.getBytes(charset).length);
                    i8.l.P(byteArrayOutputStream, cVar.f7951h.length);
                    i8.l.O(byteArrayOutputStream, size, 4);
                    i8.l.O(byteArrayOutputStream, cVar.f7946c, 4);
                    byteArrayOutputStream.write(strB.getBytes(charset));
                    Iterator it = cVar.f7952i.keySet().iterator();
                    while (it.hasNext()) {
                        i8.l.P(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        i8.l.P(byteArrayOutputStream, 0);
                    }
                    for (int i9 : cVar.f7951h) {
                        i8.l.P(byteArrayOutputStream, i9);
                    }
                }
                return true;
            }
            byte[] bArr5 = f7958f;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrA2 = a(cVarArr, bArr5);
                i8.l.O(byteArrayOutputStream, cVarArr.length, 1);
                i8.l.O(byteArrayOutputStream, bArrA2.length, 4);
                byte[] bArrE2 = i8.l.e(bArrA2);
                i8.l.O(byteArrayOutputStream, bArrE2.length, 4);
                byteArrayOutputStream.write(bArrE2);
                return true;
            }
            byte[] bArr6 = f7960h;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            i8.l.P(byteArrayOutputStream, cVarArr.length);
            for (c cVar2 : cVarArr) {
                String strB2 = b(cVar2.f7944a, cVar2.f7945b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                i8.l.P(byteArrayOutputStream, strB2.getBytes(charset2).length);
                TreeMap treeMap = cVar2.f7952i;
                i8.l.P(byteArrayOutputStream, treeMap.size());
                i8.l.P(byteArrayOutputStream, cVar2.f7951h.length);
                i8.l.O(byteArrayOutputStream, cVar2.f7946c, 4);
                byteArrayOutputStream.write(strB2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    i8.l.P(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i10 : cVar2.f7951h) {
                    i8.l.P(byteArrayOutputStream, i10);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            i8.l.P(byteArrayOutputStream2, cVarArr.length);
            int i11 = 2;
            int i12 = 2;
            for (c cVar3 : cVarArr) {
                i8.l.O(byteArrayOutputStream2, cVar3.f7946c, 4);
                i8.l.O(byteArrayOutputStream2, cVar3.f7947d, 4);
                i8.l.O(byteArrayOutputStream2, cVar3.f7950g, 4);
                String strB3 = b(cVar3.f7944a, cVar3.f7945b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strB3.getBytes(charset3).length;
                i8.l.P(byteArrayOutputStream2, length2);
                i12 = i12 + 14 + length2;
                byteArrayOutputStream2.write(strB3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i12 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray.length);
            }
            l lVar = new l(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(lVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i13 = 0;
            for (int i14 = 0; i14 < cVarArr.length; i14++) {
                try {
                    c cVar4 = cVarArr[i14];
                    i8.l.P(byteArrayOutputStream3, i14);
                    i8.l.P(byteArrayOutputStream3, cVar4.f7948e);
                    i13 = i13 + 4 + (cVar4.f7948e * 2);
                    l(byteArrayOutputStream3, cVar4);
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i13 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray2.length);
            }
            l lVar2 = new l(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(lVar2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i15 = 0;
            int i16 = 0;
            while (i15 < cVarArr.length) {
                try {
                    c cVar5 = cVarArr[i15];
                    Iterator it3 = cVar5.f7952i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        n(byteArrayOutputStream5, cVar5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            o(byteArrayOutputStream6, cVar5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            i8.l.P(byteArrayOutputStream4, i15);
                            int length3 = byteArray3.length + i11 + byteArray4.length;
                            int i17 = i16 + 6;
                            ArrayList arrayList4 = arrayList3;
                            i8.l.O(byteArrayOutputStream4, length3, 4);
                            i8.l.P(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i16 = i17 + length3;
                            i15++;
                            arrayList3 = arrayList4;
                            i11 = 2;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i16 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i16 + ", does not match actual size " + byteArray5.length);
            }
            l lVar3 = new l(4, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList2.add(lVar3);
            long j5 = 4;
            long size2 = j5 + j5 + 4 + ((long) (arrayList2.size() * 16));
            i8.l.O(byteArrayOutputStream, arrayList2.size(), 4);
            int i18 = 0;
            while (i18 < arrayList2.size()) {
                l lVar4 = (l) arrayList2.get(i18);
                i8.l.O(byteArrayOutputStream, y1.g(lVar4.f7972a), 4);
                i8.l.O(byteArrayOutputStream, size2, 4);
                boolean z = lVar4.f7974c;
                byte[] bArr7 = lVar4.f7973b;
                if (z) {
                    long length4 = bArr7.length;
                    byte[] bArrE3 = i8.l.e(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrE3);
                    i8.l.O(byteArrayOutputStream, bArrE3.length, 4);
                    i8.l.O(byteArrayOutputStream, length4, 4);
                    length = bArrE3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    i8.l.O(byteArrayOutputStream, bArr7.length, 4);
                    i8.l.O(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i18++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i19));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, c cVar) throws IOException {
        int iIntValue = 0;
        for (int i9 : cVar.f7951h) {
            Integer numValueOf = Integer.valueOf(i9);
            i8.l.P(byteArrayOutputStream, numValueOf.intValue() - iIntValue);
            iIntValue = numValueOf.intValue();
        }
    }

    public static void m(ByteArrayOutputStream byteArrayOutputStream, c cVar, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        i8.l.P(byteArrayOutputStream, str.getBytes(charset).length);
        i8.l.P(byteArrayOutputStream, cVar.f7948e);
        i8.l.O(byteArrayOutputStream, cVar.f7949f, 4);
        i8.l.O(byteArrayOutputStream, cVar.f7946c, 4);
        i8.l.O(byteArrayOutputStream, cVar.f7950g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void n(ByteArrayOutputStream byteArrayOutputStream, c cVar) throws IOException {
        byte[] bArr = new byte[(((cVar.f7950g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : cVar.f7952i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i9 = iIntValue2 & 2;
            int i10 = cVar.f7950g;
            if (i9 != 0) {
                int iC = c(2, iIntValue, i10);
                int i11 = iC / 8;
                bArr[i11] = (byte) ((1 << (iC % 8)) | bArr[i11]);
            }
            if ((iIntValue2 & 4) != 0) {
                int iC2 = c(4, iIntValue, i10);
                int i12 = iC2 / 8;
                bArr[i12] = (byte) ((1 << (iC2 % 8)) | bArr[i12]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void o(ByteArrayOutputStream byteArrayOutputStream, c cVar) throws IOException {
        int i9 = 0;
        for (Map.Entry entry : cVar.f7952i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                i8.l.P(byteArrayOutputStream, iIntValue - i9);
                i8.l.P(byteArrayOutputStream, 0);
                i9 = iIntValue;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0197 A[Catch: all -> 0x0194, TRY_ENTER, TryCatch #25 {all -> 0x0194, blocks: (B:97:0x0172, B:99:0x017e, B:110:0x0197, B:111:0x019c), top: B:255:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x01a9 A[Catch: IllegalStateException -> 0x018d, IOException -> 0x018f, FileNotFoundException -> 0x0192, TRY_LEAVE, TryCatch #28 {FileNotFoundException -> 0x0192, IOException -> 0x018f, IllegalStateException -> 0x018d, blocks: (B:95:0x016a, B:100:0x0188, B:119:0x01a9, B:117:0x01a6, B:116:0x01a3), top: B:267:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:127:0x01be A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:130:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e1 A[Catch: all -> 0x01f0, TRY_LEAVE, TryCatch #8 {all -> 0x01f0, blocks: (B:136:0x01d5, B:138:0x01e1, B:147:0x01f3), top: B:238:0x01d5 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x01f3 A[Catch: all -> 0x01f0, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x01f0, blocks: (B:136:0x01d5, B:138:0x01e1, B:147:0x01f3), top: B:238:0x01d5 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0211  */
    /* JADX WARN: Code duplicated, block: B:163:0x021b  */
    /* JADX WARN: Code duplicated, block: B:164:0x021f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0239 A[Catch: all -> 0x025c, TRY_LEAVE, TryCatch #30 {all -> 0x025c, blocks: (B:169:0x0231, B:170:0x0233, B:172:0x0239), top: B:256:0x0231 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0286  */
    /* JADX WARN: Code duplicated, block: B:214:0x028b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:216:0x0290  */
    /* JADX WARN: Code duplicated, block: B:220:0x0299  */
    /* JADX WARN: Code duplicated, block: B:255:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0223 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x01d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x016a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101 A[Catch: all -> 0x011a, IllegalStateException -> 0x011c, IOException -> 0x011e, TRY_LEAVE, TryCatch #30 {IOException -> 0x011e, IllegalStateException -> 0x011c, blocks: (B:46:0x00f7, B:48:0x0101, B:61:0x0120, B:62:0x0125), top: B:264:0x00f7, outer: #29 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0120 A[Catch: all -> 0x011a, IllegalStateException -> 0x011c, IOException -> 0x011e, TRY_ENTER, TryCatch #30 {IOException -> 0x011e, IllegalStateException -> 0x011c, blocks: (B:46:0x00f7, B:48:0x0101, B:61:0x0120, B:62:0x0125), top: B:264:0x00f7, outer: #29 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0154  */
    /* JADX WARN: Code duplicated, block: B:99:0x017e A[Catch: all -> 0x0194, TRY_LEAVE, TryCatch #25 {all -> 0x0194, blocks: (B:97:0x0172, B:99:0x017e, B:110:0x0197, B:111:0x019c), top: B:255:0x0172 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0089, please report this as an issue */
    public static void p(Context context, k.a aVar, d dVar, boolean z) throws Throwable {
        int i9;
        File file;
        b bVar;
        byte[] bArr;
        byte[] bArr2;
        FileInputStream fileInputStreamA;
        IOException iOException;
        int i10;
        c[] cVarArrI;
        c[] cVarArr;
        b bVar2;
        d dVar2;
        c[] cVarArr2;
        byte[] bArr3;
        int i11;
        boolean z8;
        ByteArrayInputStream byteArrayInputStream;
        FileOutputStream fileOutputStream;
        Throwable th;
        byte[] bArr4;
        int i12;
        byte[] bArr5;
        ByteArrayOutputStream byteArrayOutputStream;
        int i13;
        int i14;
        FileInputStream fileInputStreamA2;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z9 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (z) {
                Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
                i9 = Build.VERSION.SDK_INT;
                file = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
                bVar = new b(assets, aVar, dVar, name, file);
                bArr = bVar.f7938c;
                if (bArr == null) {
                    bVar.b(3, Integer.valueOf(i9));
                } else if (file.canWrite()) {
                    bVar.f7941f = true;
                    bArr2 = f7954b;
                    fileInputStreamA = bVar.a(assets, "dexopt/baseline.prof");
                    if (fileInputStreamA != null) {
                        if (!Arrays.equals(bArr2, i8.l.z(fileInputStreamA, 4))) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        cVarArrI = i(fileInputStreamA, i8.l.z(fileInputStreamA, 4), bVar.f7940e);
                        fileInputStreamA.close();
                        bVar.f7942g = cVarArrI;
                    }
                    cVarArr = bVar.f7942g;
                    if (cVarArr != null) {
                        bVar2 = bVar;
                    } else {
                        bVar2 = bVar;
                    }
                    dVar2 = bVar2.f7937b;
                    cVarArr2 = bVar2.f7942g;
                    if (cVarArr2 != null) {
                        if (!bVar2.f7941f) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        byteArrayOutputStream.write(bArr2);
                        byteArrayOutputStream.write(bArr5);
                        if (k(byteArrayOutputStream, bArr5, cVarArr2)) {
                            bVar2.f7943h = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            bVar2.f7942g = null;
                        } else {
                            dVar2.j(5, null);
                            bVar2.f7942g = null;
                            byteArrayOutputStream.close();
                        }
                    }
                    bArr3 = bVar2.f7943h;
                    if (bArr3 == null) {
                        if (!bVar2.f7941f) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        byteArrayInputStream = new ByteArrayInputStream(bArr3);
                        fileOutputStream = new FileOutputStream(bVar2.f7939d);
                        bArr4 = new byte[512];
                        while (true) {
                            i12 = byteArrayInputStream.read(bArr4);
                            if (i12 > 0) {
                                fileOutputStream.write(bArr4, 0, i12);
                            } else {
                                bVar2.b(1, null);
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                bVar2.f7943h = null;
                                bVar2.f7942g = null;
                                z8 = true;
                            }
                            th = th;
                            fileOutputStream.close();
                            throw th;
                        }
                    }
                    z8 = false;
                    if (z8) {
                        d(packageInfo, filesDir);
                    }
                    if (!z8) {
                    }
                } else {
                    bVar.b(4, null);
                }
                z9 = false;
            } else {
                File file2 = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file2.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
                        try {
                            long j5 = dataInputStream.readLong();
                            dataInputStream.close();
                            boolean z10 = j5 == packageInfo.lastUpdateTime;
                            if (z10) {
                                dVar.j(2, null);
                            }
                            if (z10) {
                                Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                            } else {
                                Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
                                i9 = Build.VERSION.SDK_INT;
                                file = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
                                bVar = new b(assets, aVar, dVar, name, file);
                                bArr = bVar.f7938c;
                                if (bArr == null) {
                                    bVar.b(3, Integer.valueOf(i9));
                                } else if (file.canWrite()) {
                                    bVar.b(4, null);
                                } else {
                                    bVar.f7941f = true;
                                    bArr2 = f7954b;
                                    fileInputStreamA = bVar.a(assets, "dexopt/baseline.prof");
                                    if (fileInputStreamA != null) {
                                        if (!Arrays.equals(bArr2, i8.l.z(fileInputStreamA, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        cVarArrI = i(fileInputStreamA, i8.l.z(fileInputStreamA, 4), bVar.f7940e);
                                        fileInputStreamA.close();
                                        bVar.f7942g = cVarArrI;
                                    }
                                    cVarArr = bVar.f7942g;
                                    if (cVarArr != null) {
                                        bVar2 = bVar;
                                    } else {
                                        bVar2 = bVar;
                                    }
                                    dVar2 = bVar2.f7937b;
                                    cVarArr2 = bVar2.f7942g;
                                    if (cVarArr2 != null) {
                                        if (!bVar2.f7941f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        byteArrayOutputStream.write(bArr2);
                                        byteArrayOutputStream.write(bArr5);
                                        if (k(byteArrayOutputStream, bArr5, cVarArr2)) {
                                            dVar2.j(5, null);
                                            bVar2.f7942g = null;
                                            byteArrayOutputStream.close();
                                        } else {
                                            bVar2.f7943h = byteArrayOutputStream.toByteArray();
                                            byteArrayOutputStream.close();
                                            bVar2.f7942g = null;
                                        }
                                    }
                                    bArr3 = bVar2.f7943h;
                                    if (bArr3 == null) {
                                        if (!bVar2.f7941f) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                        fileOutputStream = new FileOutputStream(bVar2.f7939d);
                                        bArr4 = new byte[512];
                                        while (true) {
                                            i12 = byteArrayInputStream.read(bArr4);
                                            if (i12 > 0) {
                                                fileOutputStream.write(bArr4, 0, i12);
                                            } else {
                                                bVar2.b(1, null);
                                                fileOutputStream.close();
                                                byteArrayInputStream.close();
                                                bVar2.f7943h = null;
                                                bVar2.f7942g = null;
                                                z8 = true;
                                            }
                                            th = th;
                                            fileOutputStream.close();
                                            throw th;
                                        }
                                    }
                                    z8 = false;
                                    if (z8) {
                                        d(packageInfo, filesDir);
                                    }
                                    if (!z8) {
                                    }
                                }
                                z9 = false;
                            }
                        } catch (Throwable th2) {
                            try {
                                dataInputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (IOException unused) {
                    }
                } else {
                    Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
                    i9 = Build.VERSION.SDK_INT;
                    file = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
                    bVar = new b(assets, aVar, dVar, name, file);
                    bArr = bVar.f7938c;
                    if (bArr == null) {
                        bVar.b(3, Integer.valueOf(i9));
                    } else if (file.canWrite()) {
                        bVar.b(4, null);
                    } else {
                        bVar.f7941f = true;
                        bArr2 = f7954b;
                        try {
                            fileInputStreamA = bVar.a(assets, "dexopt/baseline.prof");
                        } catch (FileNotFoundException e9) {
                            dVar.j(6, e9);
                            fileInputStreamA = null;
                        } catch (IOException e10) {
                            dVar.j(7, e10);
                            fileInputStreamA = null;
                        }
                        try {
                            if (fileInputStreamA != null) {
                                try {
                                    if (!Arrays.equals(bArr2, i8.l.z(fileInputStreamA, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    cVarArrI = i(fileInputStreamA, i8.l.z(fileInputStreamA, 4), bVar.f7940e);
                                    try {
                                        fileInputStreamA.close();
                                    } catch (IOException e11) {
                                        dVar.j(7, e11);
                                    }
                                    bVar.f7942g = cVarArrI;
                                } catch (IOException e12) {
                                    i10 = 7;
                                    dVar.j(7, e12);
                                    try {
                                        fileInputStreamA.close();
                                    } catch (IOException e13) {
                                        iOException = e13;
                                        dVar.j(i10, iOException);
                                        cVarArrI = null;
                                        bVar.f7942g = cVarArrI;
                                        cVarArr = bVar.f7942g;
                                        if (cVarArr != null) {
                                            bVar2 = bVar;
                                        } else {
                                            bVar2 = bVar;
                                        }
                                        dVar2 = bVar2.f7937b;
                                        cVarArr2 = bVar2.f7942g;
                                        if (cVarArr2 != null) {
                                            if (!bVar2.f7941f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            try {
                                                byteArrayOutputStream = new ByteArrayOutputStream();
                                                try {
                                                    byteArrayOutputStream.write(bArr2);
                                                    byteArrayOutputStream.write(bArr5);
                                                    if (k(byteArrayOutputStream, bArr5, cVarArr2)) {
                                                        dVar2.j(5, null);
                                                        bVar2.f7942g = null;
                                                        byteArrayOutputStream.close();
                                                    } else {
                                                        bVar2.f7943h = byteArrayOutputStream.toByteArray();
                                                        byteArrayOutputStream.close();
                                                        bVar2.f7942g = null;
                                                    }
                                                } catch (Throwable th4) {
                                                    try {
                                                        byteArrayOutputStream.close();
                                                        throw th4;
                                                    } catch (Throwable th5) {
                                                        th4.addSuppressed(th5);
                                                        throw th4;
                                                    }
                                                }
                                            } catch (IOException e14) {
                                                dVar2.j(7, e14);
                                            } catch (IllegalStateException e15) {
                                                dVar2.j(8, e15);
                                            }
                                        }
                                        bArr3 = bVar2.f7943h;
                                        if (bArr3 == null) {
                                            z8 = false;
                                        } else {
                                            try {
                                                if (!bVar2.f7941f) {
                                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                                }
                                                try {
                                                    try {
                                                        byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                                        try {
                                                            fileOutputStream = new FileOutputStream(bVar2.f7939d);
                                                            try {
                                                                try {
                                                                    bArr4 = new byte[512];
                                                                    while (true) {
                                                                        i12 = byteArrayInputStream.read(bArr4);
                                                                        if (i12 > 0) {
                                                                            fileOutputStream.write(bArr4, 0, i12);
                                                                        } else {
                                                                            try {
                                                                                bVar2.b(1, null);
                                                                                fileOutputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                bVar2.f7943h = null;
                                                                                bVar2.f7942g = null;
                                                                                z8 = true;
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
                                                                            }
                                                                        }
                                                                        th = th;
                                                                        try {
                                                                            fileOutputStream.close();
                                                                            throw th;
                                                                        } catch (Throwable th7) {
                                                                            th.addSuppressed(th7);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    Throwable th9 = th;
                                                                    try {
                                                                        byteArrayInputStream.close();
                                                                        throw th9;
                                                                    } catch (Throwable th10) {
                                                                        th9.addSuppressed(th10);
                                                                        throw th9;
                                                                    }
                                                                }
                                                            } catch (Throwable th11) {
                                                                th = th11;
                                                            }
                                                        } catch (Throwable th12) {
                                                            th = th12;
                                                        }
                                                    } catch (FileNotFoundException e16) {
                                                        e = e16;
                                                        i11 = 6;
                                                        bVar2.b(i11, e);
                                                        bVar2.f7943h = null;
                                                        bVar2.f7942g = null;
                                                        z8 = false;
                                                    } catch (IOException e17) {
                                                        e = e17;
                                                        i11 = 7;
                                                        bVar2.b(i11, e);
                                                        bVar2.f7943h = null;
                                                        bVar2.f7942g = null;
                                                        z8 = false;
                                                    }
                                                } catch (FileNotFoundException e18) {
                                                    e = e18;
                                                    i11 = 6;
                                                    bVar2.b(i11, e);
                                                    bVar2.f7943h = null;
                                                    bVar2.f7942g = null;
                                                    z8 = false;
                                                } catch (IOException e19) {
                                                    e = e19;
                                                    i11 = 7;
                                                    bVar2.b(i11, e);
                                                    bVar2.f7943h = null;
                                                    bVar2.f7942g = null;
                                                    z8 = false;
                                                }
                                            } catch (Throwable th13) {
                                                bVar2.f7943h = null;
                                                bVar2.f7942g = null;
                                                throw th13;
                                            }
                                        }
                                        if (z8) {
                                            d(packageInfo, filesDir);
                                        }
                                        if (!z8) {
                                            z9 = false;
                                        } else {
                                            z9 = false;
                                        }
                                        k.c(context, z9);
                                    }
                                    cVarArrI = null;
                                } catch (IllegalStateException e20) {
                                    try {
                                        dVar.j(8, e20);
                                        try {
                                            fileInputStreamA.close();
                                        } catch (IOException e21) {
                                            iOException = e21;
                                            i10 = 7;
                                            dVar.j(i10, iOException);
                                            cVarArrI = null;
                                            bVar.f7942g = cVarArrI;
                                            cVarArr = bVar.f7942g;
                                            if (cVarArr != null) {
                                                bVar2 = bVar;
                                            } else {
                                                bVar2 = bVar;
                                            }
                                            dVar2 = bVar2.f7937b;
                                            cVarArr2 = bVar2.f7942g;
                                            if (cVarArr2 != null) {
                                                if (!bVar2.f7941f) {
                                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                                }
                                                byteArrayOutputStream = new ByteArrayOutputStream();
                                                byteArrayOutputStream.write(bArr2);
                                                byteArrayOutputStream.write(bArr5);
                                                if (k(byteArrayOutputStream, bArr5, cVarArr2)) {
                                                    dVar2.j(5, null);
                                                    bVar2.f7942g = null;
                                                    byteArrayOutputStream.close();
                                                } else {
                                                    bVar2.f7943h = byteArrayOutputStream.toByteArray();
                                                    byteArrayOutputStream.close();
                                                    bVar2.f7942g = null;
                                                }
                                            }
                                            bArr3 = bVar2.f7943h;
                                            if (bArr3 == null) {
                                                if (!bVar2.f7941f) {
                                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                                }
                                                byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                                fileOutputStream = new FileOutputStream(bVar2.f7939d);
                                                bArr4 = new byte[512];
                                                while (true) {
                                                    i12 = byteArrayInputStream.read(bArr4);
                                                    if (i12 > 0) {
                                                        fileOutputStream.write(bArr4, 0, i12);
                                                    } else {
                                                        bVar2.b(1, null);
                                                        fileOutputStream.close();
                                                        byteArrayInputStream.close();
                                                        bVar2.f7943h = null;
                                                        bVar2.f7942g = null;
                                                        z8 = true;
                                                    }
                                                    th = th;
                                                    fileOutputStream.close();
                                                    throw th;
                                                }
                                            }
                                            z8 = false;
                                            if (z8) {
                                                d(packageInfo, filesDir);
                                            }
                                            if (!z8) {
                                                z9 = false;
                                            } else {
                                                z9 = false;
                                            }
                                            k.c(context, z9);
                                        }
                                        cVarArrI = null;
                                    } catch (Throwable th14) {
                                        th = th14;
                                        Throwable th15 = th;
                                        try {
                                            fileInputStreamA.close();
                                            throw th15;
                                        } catch (IOException e22) {
                                            dVar.j(7, e22);
                                            throw th15;
                                        }
                                    }
                                }
                            }
                            cVarArr = bVar.f7942g;
                            if (cVarArr != null || (i13 = Build.VERSION.SDK_INT) < 24 || i13 > 33) {
                                bVar2 = bVar;
                            } else if (i13 != 24 && i13 != 25) {
                                switch (i13) {
                                    case 31:
                                    case 32:
                                    case 33:
                                        fileInputStreamA2 = bVar.a(assets, "dexopt/baseline.profm");
                                        if (fileInputStreamA2 == null) {
                                            if (fileInputStreamA2 != null) {
                                                fileInputStreamA2.close();
                                            }
                                            bVar2 = null;
                                        } else {
                                            if (Arrays.equals(f7955c, i8.l.z(fileInputStreamA2, 4))) {
                                                throw new IllegalStateException("Invalid magic");
                                            }
                                            bVar.f7942g = f(fileInputStreamA2, i8.l.z(fileInputStreamA2, 4), bArr, cVarArr);
                                            fileInputStreamA2.close();
                                            bVar2 = bVar;
                                        }
                                        if (bVar2 == null) {
                                            bVar2 = bVar;
                                        }
                                        break;
                                    default:
                                        bVar2 = bVar;
                                        break;
                                }
                            } else {
                                try {
                                    fileInputStreamA2 = bVar.a(assets, "dexopt/baseline.profm");
                                    if (fileInputStreamA2 == null) {
                                        try {
                                            if (Arrays.equals(f7955c, i8.l.z(fileInputStreamA2, 4))) {
                                                throw new IllegalStateException("Invalid magic");
                                            }
                                            bVar.f7942g = f(fileInputStreamA2, i8.l.z(fileInputStreamA2, 4), bArr, cVarArr);
                                            fileInputStreamA2.close();
                                            bVar2 = bVar;
                                        } catch (Throwable th16) {
                                            try {
                                                fileInputStreamA2.close();
                                                throw th16;
                                            } catch (Throwable th17) {
                                                th16.addSuppressed(th17);
                                                throw th16;
                                            }
                                        }
                                    } else {
                                        if (fileInputStreamA2 != null) {
                                            fileInputStreamA2.close();
                                        }
                                        bVar2 = null;
                                    }
                                } catch (FileNotFoundException e23) {
                                    e = e23;
                                    i14 = 9;
                                    dVar.j(i14, e);
                                } catch (IOException e24) {
                                    e = e24;
                                    i14 = 7;
                                    dVar.j(i14, e);
                                } catch (IllegalStateException e25) {
                                    bVar.f7942g = null;
                                    dVar.j(8, e25);
                                }
                                if (bVar2 == null) {
                                    bVar2 = bVar;
                                }
                            }
                            dVar2 = bVar2.f7937b;
                            cVarArr2 = bVar2.f7942g;
                            if (cVarArr2 != null && (bArr5 = bVar2.f7938c) != null) {
                                if (!bVar2.f7941f) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr2);
                                byteArrayOutputStream.write(bArr5);
                                if (k(byteArrayOutputStream, bArr5, cVarArr2)) {
                                    dVar2.j(5, null);
                                    bVar2.f7942g = null;
                                    byteArrayOutputStream.close();
                                } else {
                                    bVar2.f7943h = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    bVar2.f7942g = null;
                                }
                            }
                            bArr3 = bVar2.f7943h;
                            if (bArr3 == null) {
                                if (!bVar2.f7941f) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                fileOutputStream = new FileOutputStream(bVar2.f7939d);
                                bArr4 = new byte[512];
                                while (true) {
                                    i12 = byteArrayInputStream.read(bArr4);
                                    if (i12 > 0) {
                                        fileOutputStream.write(bArr4, 0, i12);
                                    } else {
                                        bVar2.b(1, null);
                                        fileOutputStream.close();
                                        byteArrayInputStream.close();
                                        bVar2.f7943h = null;
                                        bVar2.f7942g = null;
                                        z8 = true;
                                    }
                                    th = th;
                                    fileOutputStream.close();
                                    throw th;
                                }
                            }
                            z8 = false;
                            if (z8) {
                                d(packageInfo, filesDir);
                            }
                            if (!z8 && z) {
                                z9 = true;
                            }
                        } catch (Throwable th18) {
                            th = th18;
                        }
                    }
                    z9 = false;
                }
            }
            k.c(context, z9);
        } catch (PackageManager.NameNotFoundException e26) {
            dVar.j(7, e26);
            k.c(context, false);
        }
    }
}
