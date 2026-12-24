package l6;

import a6.g;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.n0;
import com.google.android.gms.internal.measurement.k1;
import com.google.android.gms.internal.measurement.r4;
import j.d4;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import x4.h;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f6342m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final k1 f6343n = new k1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f6344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n6.c f6345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r4 f6346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f6347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m6.b f6348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f6349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f6350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f6351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ThreadPoolExecutor f6352i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f6353j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashSet f6354k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f6355l;

    public a(g gVar, k6.a aVar) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        k1 k1Var = f6343n;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, timeUnit, linkedBlockingQueue, k1Var);
        gVar.a();
        n6.c cVar = new n6.c(gVar.f342a, aVar);
        r4 r4Var = new r4(15, gVar);
        if (n0.f1418t == null) {
            n0.f1418t = new n0(3);
        }
        n0 n0Var = n0.f1418t;
        if (f.f6361d == null) {
            f.f6361d = new f(n0Var);
        }
        f fVar = f.f6361d;
        m6.b bVar = new m6.b(gVar);
        e eVar = new e();
        this.f6350g = new Object();
        this.f6354k = new HashSet();
        this.f6355l = new ArrayList();
        this.f6344a = gVar;
        this.f6345b = cVar;
        this.f6346c = r4Var;
        this.f6347d = fVar;
        this.f6348e = bVar;
        this.f6349f = eVar;
        this.f6351h = threadPoolExecutor;
        this.f6352i = new ThreadPoolExecutor(0, 1, 30L, timeUnit, new LinkedBlockingQueue(), k1Var);
    }

    public static a d() {
        g gVarB = g.b();
        gVarB.a();
        return (a) gVarB.f345d.b(b.class);
    }

    public final h a() {
        z zVar = new z(13);
        d dVar = new d(zVar);
        synchronized (this.f6350g) {
            this.f6355l.add(dVar);
        }
        return (h) zVar.f10818t;
    }

    public final m6.a b(m6.a aVar) {
        n6.b bVarF;
        d.e eVarA;
        g gVar = this.f6344a;
        gVar.a();
        String str = gVar.f344c.f356a;
        gVar.a();
        String str2 = gVar.f344c.f362g;
        String str3 = aVar.f6532d;
        n6.c cVar = this.f6345b;
        n6.e eVar = cVar.f6751c;
        if (!eVar.b()) {
            throw new c("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = n6.c.a(String.format("projects/%s/installations/%s/authTokens:generate", str2, aVar.f6529a));
        int i9 = 0;
        while (true) {
            if (i9 > 1) {
                throw new c("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionC = cVar.c(urlA, str);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + str3);
                    httpURLConnectionC.setDoOutput(true);
                    n6.c.h(httpURLConnectionC);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    eVar.d(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        bVarF = n6.c.f(httpURLConnectionC);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    } else {
                        n6.c.b(httpURLConnectionC, null, str, str2);
                        if (responseCode == 401 || responseCode == 404) {
                            eVarA = n6.b.a();
                            eVarA.f3641v = n6.f.f6762u;
                        } else {
                            if (responseCode == 429) {
                                throw new c("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                eVarA = n6.b.a();
                                eVarA.f3641v = n6.f.f6761t;
                            } else {
                                httpURLConnectionC.disconnect();
                                TrafficStats.clearThreadStatsTag();
                                i9++;
                            }
                        }
                        bVarF = eVarA.f();
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                    int iOrdinal = bVarF.f6746c.ordinal();
                    if (iOrdinal == 0) {
                        f fVar = this.f6347d;
                        fVar.getClass();
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        fVar.f6362a.getClass();
                        long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                        d4 d4VarA = aVar.a();
                        d4VarA.f5326c = bVarF.f6744a;
                        d4VarA.f5328e = Long.valueOf(bVarF.f6745b);
                        d4VarA.f5329f = Long.valueOf(seconds);
                        return d4VarA.f();
                    }
                    if (iOrdinal == 1) {
                        d4 d4VarA2 = aVar.a();
                        d4VarA2.f5330g = "BAD CONFIG";
                        d4VarA2.h(m6.c.f6543w);
                        return d4VarA2.f();
                    }
                    if (iOrdinal != 2) {
                        throw new c("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    j(null);
                    d4 d4VarA3 = aVar.a();
                    d4VarA3.h(m6.c.f6540t);
                    return d4VarA3.f();
                } catch (IOException | AssertionError unused) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (Throwable th) {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
    }

    public final h c() {
        String str;
        g gVar = this.f6344a;
        gVar.a();
        q4.a.s("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", gVar.f344c.f357b);
        g gVar2 = this.f6344a;
        gVar2.a();
        q4.a.s("Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", gVar2.f344c.f362g);
        g gVar3 = this.f6344a;
        gVar3.a();
        q4.a.s("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", gVar3.f344c.f356a);
        g gVar4 = this.f6344a;
        gVar4.a();
        String str2 = gVar4.f344c.f357b;
        Pattern pattern = f.f6360c;
        if (!str2.contains(":")) {
            throw new IllegalArgumentException("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        }
        g gVar5 = this.f6344a;
        gVar5.a();
        if (!f.f6360c.matcher(gVar5.f344c.f356a).matches()) {
            throw new IllegalArgumentException("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        }
        synchronized (this) {
            str = this.f6353j;
        }
        if (str != null) {
            h hVar = new h();
            hVar.e(str);
            return hVar;
        }
        h hVarA = a();
        this.f6351h.execute(new androidx.activity.b(16, this));
        return hVarA;
    }

    public final void e(m6.a aVar) {
        synchronized (f6342m) {
            try {
                g gVar = this.f6344a;
                gVar.a();
                g4.b bVarA = g4.b.a(gVar.f342a);
                try {
                    this.f6346c.g(aVar);
                    if (bVarA != null) {
                        bVarA.A();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.A();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:10:0x0029, B:12:0x002f, B:16:0x0033), top: B:26:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0029 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    public final String f(m6.a aVar) {
        m6.b bVar;
        String strA;
        g gVar = this.f6344a;
        gVar.a();
        if (gVar.f343b.equals("CHIME_ANDROID_SDK")) {
            if (aVar.f6530b == m6.c.f6539s) {
                bVar = this.f6348e;
                synchronized (bVar.f6537a) {
                    strA = bVar.a();
                    if (strA == null) {
                        strA = bVar.b();
                    }
                    if (TextUtils.isEmpty(strA)) {
                        return strA;
                    }
                    this.f6349f.getClass();
                    return e.a();
                }
            }
        } else {
            g gVar2 = this.f6344a;
            gVar2.a();
            if ("[DEFAULT]".equals(gVar2.f343b)) {
                if (aVar.f6530b == m6.c.f6539s) {
                    bVar = this.f6348e;
                    synchronized (bVar.f6537a) {
                        try {
                            strA = bVar.a();
                            if (strA == null) {
                                strA = bVar.b();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (TextUtils.isEmpty(strA)) {
                        return strA;
                    }
                    this.f6349f.getClass();
                    return e.a();
                }
            }
        }
        this.f6349f.getClass();
        return e.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public final m6.a g(m6.a aVar) {
        String str;
        HttpURLConnection httpURLConnection;
        n6.a aVarE;
        String string;
        String str2 = aVar.f6529a;
        String str3 = null;
        if (str2 == null || str2.length() != 11) {
            str = null;
        } else {
            m6.b bVar = this.f6348e;
            synchronized (bVar.f6537a) {
                try {
                    String[] strArr = m6.b.f6536c;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= 4) {
                            string = null;
                            break;
                        }
                        String str4 = strArr[i9];
                        string = bVar.f6537a.getString("|T|" + bVar.f6538b + "|" + str4, null);
                        if (string != null && !string.isEmpty()) {
                            if (string.startsWith("{")) {
                                try {
                                    string = new JSONObject(string).getString("token");
                                } catch (JSONException unused) {
                                    string = null;
                                }
                            }
                            break;
                        }
                        i9++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            str = string;
        }
        n6.c cVar = this.f6345b;
        g gVar = this.f6344a;
        gVar.a();
        String str5 = gVar.f344c.f356a;
        String str6 = aVar.f6529a;
        g gVar2 = this.f6344a;
        gVar2.a();
        String str7 = gVar2.f344c.f362g;
        g gVar3 = this.f6344a;
        gVar3.a();
        String str8 = gVar3.f344c.f357b;
        n6.e eVar = cVar.f6751c;
        String str9 = "Firebase Installations Service is unavailable. Please try again later.";
        if (!eVar.b()) {
            throw new c("Firebase Installations Service is unavailable. Please try again later.");
        }
        ?? r8 = 1;
        URL urlA = n6.c.a(String.format("projects/%s/installations", str7));
        int i10 = 0;
        while (true) {
            if (i10 > r8) {
                throw new c(str9);
            }
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionC = cVar.c(urlA, str5);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(r8);
                    if (str != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", str);
                    }
                    n6.c.g(httpURLConnectionC, str6, str8);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    eVar.d(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        aVarE = n6.c.e(httpURLConnectionC);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    n6.c.b(httpURLConnectionC, str8, str5, str7);
                    if (responseCode == 429) {
                        httpURLConnection = httpURLConnectionC;
                        i10 = i10;
                        urlA = urlA;
                        str9 = str9;
                        try {
                            throw new c("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        } catch (IOException | AssertionError unused2) {
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            i10++;
                            str9 = str9;
                            urlA = urlA;
                            r8 = 1;
                            str3 = null;
                        }
                    } else if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        httpURLConnection = httpURLConnectionC;
                        try {
                            try {
                                n6.a aVar2 = new n6.a(str3, str3, str3, str3, n6.d.f6753t);
                                httpURLConnection.disconnect();
                                TrafficStats.clearThreadStatsTag();
                                aVarE = aVar2;
                                break;
                            } catch (IOException | AssertionError unused3) {
                                httpURLConnection.disconnect();
                                TrafficStats.clearThreadStatsTag();
                                i10++;
                                str9 = str9;
                                urlA = urlA;
                                r8 = 1;
                                str3 = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            throw th;
                        }
                    } else {
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        i10 = i10;
                        urlA = urlA;
                        str9 = str9;
                        i10++;
                        str9 = str9;
                        urlA = urlA;
                        r8 = 1;
                        str3 = null;
                    }
                } catch (IOException | AssertionError unused4) {
                    httpURLConnection = httpURLConnectionC;
                }
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection = httpURLConnectionC;
            }
        }
        int iOrdinal = aVarE.f6743e.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw new c("Firebase Installations Service is unavailable. Please try again later.");
            }
            d4 d4VarA = aVar.a();
            d4VarA.f5330g = "BAD CONFIG";
            d4VarA.h(m6.c.f6543w);
            return d4VarA.f();
        }
        String str10 = aVarE.f6740b;
        String str11 = aVarE.f6741c;
        f fVar = this.f6347d;
        fVar.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        fVar.f6362a.getClass();
        long seconds = timeUnit.toSeconds(System.currentTimeMillis());
        n6.b bVar2 = aVarE.f6742d;
        String str12 = bVar2.f6744a;
        long j5 = bVar2.f6745b;
        d4 d4VarA2 = aVar.a();
        d4VarA2.f5324a = str10;
        d4VarA2.h(m6.c.f6542v);
        d4VarA2.f5326c = str12;
        d4VarA2.f5327d = str11;
        d4VarA2.f5328e = Long.valueOf(j5);
        d4VarA2.f5329f = Long.valueOf(seconds);
        return d4VarA2.f();
    }

    public final void h() {
        synchronized (this.f6350g) {
            try {
                Iterator it = this.f6355l.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(m6.a aVar) {
        synchronized (this.f6350g) {
            try {
                Iterator it = this.f6355l.iterator();
                while (it.hasNext()) {
                    if (((d) it.next()).a(aVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void j(String str) {
        this.f6353j = str;
    }

    public final synchronized void k(m6.a aVar, m6.a aVar2) {
        if (this.f6354k.size() != 0 && !aVar.f6529a.equals(aVar2.f6529a)) {
            Iterator it = this.f6354k.iterator();
            if (it.hasNext()) {
                a2.a.v(it.next());
                throw null;
            }
        }
    }
}
