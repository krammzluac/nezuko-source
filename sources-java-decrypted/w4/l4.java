package w4;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class l4 extends o4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f9968i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f9969j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9970k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f9971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f9972m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f9973n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f9974o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f9975p;

    public final void A() {
        String str;
        o();
        if (m().z().i(z5.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            n().D0().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            e().f10089m.d("Analytics Storage consent is not granted");
            str = null;
        }
        p4 p4VarE = e();
        Object[] objArr = new Object[1];
        objArr[0] = str == null ? "null" : "not null";
        p4VarE.f10089m.d(String.format("Resetting session stitching token to %s", objArr));
        this.f9973n = str;
        ((p4.b) g()).getClass();
        this.f9974o = System.currentTimeMillis();
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:107:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:110:0x0204  */
    /* JADX WARN: Code duplicated, block: B:113:0x0217  */
    /* JADX WARN: Code duplicated, block: B:115:0x021b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0226  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d5 A[Catch: NotFoundException -> 0x01da, TRY_LEAVE, TryCatch #4 {NotFoundException -> 0x01da, blocks: (B:96:0x01c2, B:99:0x01d5), top: B:129:0x01c2 }] */
    public final void B() {
        String str;
        String str2;
        r4 r4Var;
        Integer numValueOf;
        String[] stringArray;
        Iterator it;
        String string;
        String string2;
        String packageName = b().getPackageName();
        PackageManager packageManager = b().getPackageManager();
        String str3 = "";
        String installerPackageName = "unknown";
        String str4 = "Unknown";
        int i9 = Integer.MIN_VALUE;
        if (packageManager == null) {
            e().f10082f.c(p4.u(packageName), "PackageManager is null, app identity information might be inaccurate. appId");
        } else {
            try {
                installerPackageName = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                e().f10082f.c(p4.u(packageName), "Error retrieving app installer package name. appId");
            }
            if (installerPackageName == null) {
                installerPackageName = "manual_install";
            } else if ("com.android.vending".equals(installerPackageName)) {
                installerPackageName = "";
            }
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(b().getPackageName(), 0);
                if (packageInfo != null) {
                    CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    String string3 = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                    try {
                        str4 = packageInfo.versionName;
                        i9 = packageInfo.versionCode;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        str = str4;
                        str4 = string3;
                        e().f10082f.b(p4.u(packageName), str4, "Error retrieving package info. appId, appName");
                        str4 = str;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused3) {
                str = "Unknown";
            }
        }
        this.f9962c = packageName;
        this.f9965f = installerPackageName;
        this.f9963d = str4;
        this.f9964e = i9;
        this.f9966g = 0L;
        Object obj = this.f7062a;
        o5 o5Var = (o5) obj;
        boolean z = !TextUtils.isEmpty(o5Var.f10042b) && "am".equals(o5Var.f10043c);
        int iM = o5Var.m();
        p4 p4VarE = e();
        switch (iM) {
            case 0:
                str2 = "App measurement collection enabled";
                r4Var = p4VarE.f10090n;
                break;
            case 1:
                str2 = "App measurement deactivated via the manifest";
                r4Var = p4VarE.f10088l;
                break;
            case 2:
                str2 = "App measurement deactivated via the init parameters";
                r4Var = p4VarE.f10090n;
                break;
            case 3:
                str2 = "App measurement disabled by setAnalyticsCollectionEnabled(false)";
                r4Var = p4VarE.f10088l;
                break;
            case 4:
                str2 = "App measurement disabled via the manifest";
                r4Var = p4VarE.f10088l;
                break;
            case 5:
                str2 = "App measurement disabled via the init parameters";
                r4Var = p4VarE.f10090n;
                break;
            case 6:
                str2 = "App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics";
                r4Var = p4VarE.f10087k;
                break;
            case 7:
                str2 = "App measurement disabled via the global data collection setting";
                r4Var = p4VarE.f10088l;
                break;
            case NezukoMenu.$stable /* 8 */:
                str2 = "App measurement disabled due to denied storage consent";
                r4Var = p4VarE.f10088l;
                break;
            default:
                p4VarE.f10088l.d("App measurement disabled");
                str2 = "Invalid scion state in identity";
                r4Var = e().f10083g;
                break;
        }
        r4Var.d(str2);
        boolean z8 = iM == 0;
        this.f9971l = "";
        this.f9972m = "";
        if (z) {
            this.f9972m = o5Var.f10042b;
        }
        List listAsList = null;
        try {
            Context contextB = b();
            String strB = ((o5) obj).f10059s;
            q4.a.v(contextB);
            Resources resources = contextB.getResources();
            if (TextUtils.isEmpty(strB)) {
                strB = m4.h.b(contextB);
            }
            int identifier = resources.getIdentifier("google_app_id", "string", strB);
            if (identifier == 0) {
                string = null;
            } else {
                try {
                    string = resources.getString(identifier);
                } catch (Resources.NotFoundException unused4) {
                    string = null;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                str3 = string;
            }
            this.f9971l = str3;
            if (!TextUtils.isEmpty(string)) {
                Context contextB2 = b();
                String strB2 = ((o5) obj).f10059s;
                q4.a.v(contextB2);
                Resources resources2 = contextB2.getResources();
                if (TextUtils.isEmpty(strB2)) {
                    strB2 = m4.h.b(contextB2);
                }
                int identifier2 = resources2.getIdentifier("admob_app_id", "string", strB2);
                if (identifier2 == 0) {
                    string2 = null;
                } else {
                    try {
                        string2 = resources2.getString(identifier2);
                    } catch (Resources.NotFoundException unused5) {
                        string2 = null;
                    }
                }
                this.f9972m = string2;
            }
            if (z8) {
                e().f10090n.b(this.f9962c, TextUtils.isEmpty(this.f9971l) ? this.f9972m : this.f9971l, "App measurement enabled for app package, google app id");
            }
        } catch (IllegalStateException e9) {
            e().f10082f.b(p4.u(packageName), e9, "Fetching Google App Id failed with exception. appId");
        }
        this.f9968i = null;
        f fVarK = k();
        fVarK.getClass();
        q4.a.r("analytics.safelisted_events");
        Bundle bundleF = fVarK.F();
        if (bundleF != null) {
            if (bundleF.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleF.getInt("analytics.safelisted_events"));
            }
            if (numValueOf != null) {
                try {
                    stringArray = fVarK.b().getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        listAsList = Arrays.asList(stringArray);
                    }
                } catch (Resources.NotFoundException e10) {
                    fVarK.e().f10082f.c(e10, "Failed to load string array from metadata: resource not found");
                }
            }
            if (listAsList == null) {
                this.f9968i = listAsList;
            } else if (listAsList.isEmpty()) {
                e().f10087k.d("Safelisted event list is empty. Ignoring");
            } else {
                it = listAsList.iterator();
                do {
                    if (it.hasNext()) {
                        this.f9968i = listAsList;
                    }
                } while (n().m0("safelisted event", (String) it.next()));
            }
            if (packageManager != null) {
                this.f9970k = q4.a.e0(b()) ? 1 : 0;
            } else {
                this.f9970k = 0;
            }
        }
        fVarK.e().f10082f.d("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
            stringArray = fVarK.b().getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                listAsList = Arrays.asList(stringArray);
            }
        }
        if (listAsList == null) {
            this.f9968i = listAsList;
        } else if (listAsList.isEmpty()) {
            e().f10087k.d("Safelisted event list is empty. Ignoring");
        } else {
            it = listAsList.iterator();
            do {
                if (it.hasNext()) {
                    this.f9968i = listAsList;
                }
            } while (n().m0("safelisted event", (String) it.next()));
        }
        if (packageManager != null) {
            this.f9970k = q4.a.e0(b()) ? 1 : 0;
        } else {
            this.f9970k = 0;
        }
    }

    @Override // w4.o4
    public final boolean x() {
        return true;
    }

    public final String y() {
        v();
        q4.a.v(this.f9962c);
        return this.f9962c;
    }

    public final String z() {
        o();
        v();
        q4.a.v(this.f9971l);
        return this.f9971l;
    }
}
