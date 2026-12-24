package w4;

import android.os.RemoteException;
import android.text.TextUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class s6 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10177s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Serializable f10178t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Serializable f10179u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f10180v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Object f10181w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Object f10182x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ p2.g f10183y;

    /* JADX WARN: Multi-variable type inference failed */
    public s6(s4 s4Var, String str, URL url, byte[] bArr, Map map, u4 u4Var) {
        this.f10177s = 1;
        this.f10183y = s4Var;
        q4.a.r(str);
        this.f10178t = url;
        this.f10179u = bArr;
        this.f10182x = u4Var;
        this.f10180v = str;
        this.f10181w = map;
    }

    public final void a(int i9, IOException iOException, byte[] bArr, Map map) {
        j5 j5VarF = ((q6) this.f10183y).f();
        u6 u6Var = new u6();
        u6Var.f10212s = this;
        u6Var.f10213t = i9;
        u6Var.f10214u = iOException;
        u6Var.f10215v = bArr;
        j5VarF.x(u6Var);
    }

    /* JADX WARN: Code duplicated, block: B:126:0x01f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0225 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0209  */
    /* JADX WARN: Code duplicated, block: B:94:0x023a  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Map<String, List<String>> headerFields;
        HttpURLConnection httpURLConnection;
        Throwable th;
        HttpURLConnection httpURLConnection2;
        Map<String, List<String>> map;
        IOException iOException;
        Map<String, List<String>> map2;
        int i9;
        int responseCode;
        androidx.fragment.app.z0 z0Var;
        j5 j5VarF;
        Map<String, List<String>> headerFields2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        List listP;
        int responseCode2 = 0;
        OutputStream outputStream = null;
        switch (this.f10177s) {
            case 0:
                j5 j5Var = ((o5) ((q6) this.f10183y).f7062a).f10050j;
                o5.i(j5Var);
                j5Var.A();
                try {
                    URL url = (URL) this.f10178t;
                    com.google.android.gms.internal.measurement.q0.e();
                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                    if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                        throw new IOException("Failed to obtain HTTP connection");
                    }
                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setDefaultUseCaches(false);
                    httpURLConnection.setConnectTimeout(60000);
                    httpURLConnection.setReadTimeout(61000);
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoInput(true);
                    try {
                        responseCode2 = httpURLConnection.getResponseCode();
                        headerFields = httpURLConnection.getHeaderFields();
                        try {
                            byte[] bArrS = q6.s(httpURLConnection);
                            httpURLConnection.disconnect();
                            a(responseCode2, null, bArrS, headerFields);
                            return;
                        } catch (IOException e9) {
                            e = e9;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            a(responseCode2, e, null, headerFields);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            a(responseCode2, null, null, headerFields);
                            throw th;
                        }
                    } catch (IOException e10) {
                        e = e10;
                        headerFields = null;
                    } catch (Throwable th3) {
                        th = th3;
                        headerFields = null;
                    }
                } catch (IOException e11) {
                    e = e11;
                    headerFields = null;
                    httpURLConnection = null;
                } catch (Throwable th4) {
                    th = th4;
                    headerFields = null;
                    httpURLConnection = null;
                }
                break;
            case 1:
                String str = this.f10180v;
                Object obj = this.f10179u;
                Object obj2 = this.f10182x;
                p2.g gVar = this.f10183y;
                s4 s4Var = (s4) gVar;
                j5 j5Var2 = ((o5) s4Var.f7062a).f10050j;
                o5.i(j5Var2);
                j5Var2.A();
                try {
                    URL url2 = (URL) this.f10178t;
                    com.google.android.gms.internal.measurement.q0.e();
                    URLConnection uRLConnectionOpenConnection2 = url2.openConnection();
                    if (!(uRLConnectionOpenConnection2 instanceof HttpURLConnection)) {
                        throw new IOException("Failed to obtain HTTP connection");
                    }
                    httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection2;
                    httpURLConnection2.setDefaultUseCaches(false);
                    httpURLConnection2.setConnectTimeout(60000);
                    httpURLConnection2.setReadTimeout(61000);
                    httpURLConnection2.setInstanceFollowRedirects(false);
                    httpURLConnection2.setDoInput(true);
                    try {
                        Object obj3 = this.f10181w;
                        if (((Map) obj3) != null) {
                            for (Map.Entry entry : ((Map) obj3).entrySet()) {
                                httpURLConnection2.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                        if (((byte[]) obj) != null) {
                            byte[] bArrZ = ((s4) gVar).p().Z((byte[]) obj);
                            ((s4) gVar).e().f10090n.c(Integer.valueOf(bArrZ.length), "Uploading data. size");
                            httpURLConnection2.setDoOutput(true);
                            httpURLConnection2.addRequestProperty("Content-Encoding", "gzip");
                            httpURLConnection2.setFixedLengthStreamingMode(bArrZ.length);
                            httpURLConnection2.connect();
                            OutputStream outputStream2 = httpURLConnection2.getOutputStream();
                            try {
                                outputStream2.write(bArrZ);
                                outputStream2.close();
                                responseCode = httpURLConnection2.getResponseCode();
                                try {
                                    headerFields2 = httpURLConnection2.getHeaderFields();
                                    try {
                                        byte[] bArrV = s4.v(httpURLConnection2);
                                        httpURLConnection2.disconnect();
                                        j5VarF = s4Var.f();
                                        z0Var = new androidx.fragment.app.z0(this.f10180v, (u4) obj2, responseCode, null, bArrV, headerFields2);
                                    } catch (IOException e12) {
                                        e = e12;
                                        map2 = headerFields2;
                                        iOException = e;
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (IOException e13) {
                                                s4Var.e().f10082f.b(p4.u(str), e13, "Error closing HTTP compressed POST connection output stream. appId");
                                            }
                                        }
                                        if (httpURLConnection2 != null) {
                                            httpURLConnection2.disconnect();
                                        }
                                        j5VarF = s4Var.f();
                                        z0Var = new androidx.fragment.app.z0(this.f10180v, (u4) obj2, responseCode, iOException, null, map2);
                                    } catch (Throwable th5) {
                                        th = th5;
                                        i9 = responseCode;
                                        map = headerFields2;
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (IOException e14) {
                                                s4Var.e().f10082f.b(p4.u(str), e14, "Error closing HTTP compressed POST connection output stream. appId");
                                            }
                                            break;
                                        }
                                        if (httpURLConnection2 != null) {
                                            httpURLConnection2.disconnect();
                                        }
                                        s4Var.f().x(new androidx.fragment.app.z0(this.f10180v, (u4) obj2, i9, null, null, map));
                                        throw th;
                                    }
                                } catch (IOException e15) {
                                    e = e15;
                                    map2 = null;
                                } catch (Throwable th6) {
                                    th = th6;
                                    map = null;
                                    i9 = responseCode;
                                }
                            } catch (IOException e16) {
                                iOException = e16;
                                map2 = null;
                                responseCode = 0;
                                outputStream = outputStream2;
                                if (outputStream != null) {
                                    outputStream.close();
                                    break;
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                j5VarF = s4Var.f();
                                z0Var = new androidx.fragment.app.z0(this.f10180v, (u4) obj2, responseCode, iOException, null, map2);
                                j5VarF.x(z0Var);
                                return;
                            } catch (Throwable th7) {
                                map = null;
                                i9 = 0;
                                outputStream = outputStream2;
                                th = th7;
                                if (outputStream != null) {
                                    outputStream.close();
                                    break;
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                s4Var.f().x(new androidx.fragment.app.z0(this.f10180v, (u4) obj2, i9, null, null, map));
                                throw th;
                            }
                        } else {
                            responseCode = httpURLConnection2.getResponseCode();
                            headerFields2 = httpURLConnection2.getHeaderFields();
                            byte[] bArrV2 = s4.v(httpURLConnection2);
                            httpURLConnection2.disconnect();
                            j5VarF = s4Var.f();
                            z0Var = new androidx.fragment.app.z0(this.f10180v, (u4) obj2, responseCode, null, bArrV2, headerFields2);
                        }
                        break;
                    } catch (IOException e17) {
                        iOException = e17;
                        map2 = null;
                        responseCode = 0;
                        if (outputStream != null) {
                            outputStream.close();
                            break;
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        j5VarF = s4Var.f();
                        z0Var = new androidx.fragment.app.z0(this.f10180v, (u4) obj2, responseCode, iOException, null, map2);
                        j5VarF.x(z0Var);
                        return;
                    } catch (Throwable th8) {
                        th = th8;
                        map = null;
                        i9 = 0;
                        if (outputStream != null) {
                            outputStream.close();
                            break;
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        s4Var.f().x(new androidx.fragment.app.z0(this.f10180v, (u4) obj2, i9, null, null, map));
                        throw th;
                    }
                    j5VarF.x(z0Var);
                    return;
                } catch (IOException e18) {
                    iOException = e18;
                    httpURLConnection2 = null;
                    map2 = null;
                } catch (Throwable th9) {
                    th = th9;
                    httpURLConnection2 = null;
                    map = null;
                }
                break;
            default:
                synchronized (((AtomicReference) this.f10178t)) {
                    try {
                        try {
                            p2.g gVar2 = this.f10183y;
                            i4 i4Var = ((y6) gVar2).f10375d;
                            if (i4Var == null) {
                                ((y6) gVar2).e().f10082f.e("(legacy) Failed to get conditional properties; not connected to service", p4.u(this.f10180v), (String) this.f10179u, (String) this.f10182x);
                                ((AtomicReference) this.f10178t).set(Collections.emptyList());
                                ((AtomicReference) this.f10178t).notify();
                            } else {
                                if (TextUtils.isEmpty(this.f10180v)) {
                                    q4.a.v((u7) this.f10181w);
                                    atomicReference2 = (AtomicReference) this.f10178t;
                                    listP = i4Var.f((String) this.f10179u, (String) this.f10182x, (u7) this.f10181w);
                                } else {
                                    atomicReference2 = (AtomicReference) this.f10178t;
                                    listP = i4Var.p(this.f10180v, (String) this.f10179u, (String) this.f10182x);
                                }
                                atomicReference2.set(listP);
                                ((y6) this.f10183y).J();
                                atomicReference = (AtomicReference) this.f10178t;
                                atomicReference.notify();
                            }
                        } catch (RemoteException e19) {
                            ((y6) this.f10183y).e().f10082f.e("(legacy) Failed to get conditional properties; remote exception", p4.u(this.f10180v), (String) this.f10179u, e19);
                            ((AtomicReference) this.f10178t).set(Collections.emptyList());
                            atomicReference = (AtomicReference) this.f10178t;
                        }
                    } catch (Throwable th10) {
                        ((AtomicReference) this.f10178t).notify();
                        throw th10;
                    }
                }
                return;
        }
    }

    public s6(q6 q6Var, String str, URL url, p5 p5Var) {
        this.f10177s = 0;
        this.f10183y = q6Var;
        q4.a.r(str);
        this.f10178t = url;
        this.f10179u = null;
        this.f10182x = p5Var;
        this.f10180v = str;
        this.f10181w = null;
    }

    public s6(y6 y6Var, AtomicReference atomicReference, String str, String str2, u7 u7Var) {
        this.f10177s = 2;
        this.f10178t = atomicReference;
        this.f10180v = null;
        this.f10179u = str;
        this.f10182x = str2;
        this.f10181w = u7Var;
        this.f10183y = y6Var;
    }
}
