package s4;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.compose.ui.platform.q0;
import androidx.fragment.app.n0;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import v1.u;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n0 f8475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f8476d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f8477e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f8478f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f8479g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Boolean f8480h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final q0 f8482j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static l f8484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static m f8485m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8486a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ThreadLocal f8481i = new ThreadLocal();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final u f8483k = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f8474b = new j(0);

    static {
        int i9 = 1;
        f8482j = new q0(i9);
        f8475c = new n0(i9);
    }

    public f(Context context) {
        this.f8486a = context;
    }

    public static int a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (i8.l.f(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e9) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e9.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0216 A[Catch: all -> 0x0214, TRY_ENTER, TryCatch #4 {, blocks: (B:29:0x00b2, B:31:0x00b8, B:32:0x00ba, B:102:0x0216, B:103:0x021d), top: B:156:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0276  */
    /* JADX WARN: Code duplicated, block: B:122:0x027a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0285  */
    /* JADX WARN: Code duplicated, block: B:135:0x02a0 A[Catch: all -> 0x029d, TryCatch #9 {all -> 0x029d, blocks: (B:5:0x0032, B:135:0x02a0, B:136:0x02b5, B:131:0x0295, B:132:0x029c, B:137:0x02b6, B:138:0x02e2), top: B:159:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:154:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0097 A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #6 {all -> 0x0087, blocks: (B:7:0x004f, B:11:0x007d, B:20:0x0091, B:23:0x0097, B:26:0x00ad, B:106:0x0220, B:107:0x0227, B:110:0x022a, B:111:0x022b, B:112:0x0232, B:113:0x0233, B:115:0x0251), top: B:157:0x004f, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b8 A[Catch: all -> 0x0214, TryCatch #4 {, blocks: (B:29:0x00b2, B:31:0x00b8, B:32:0x00ba, B:102:0x0216, B:103:0x021d), top: B:156:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bd A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TRY_ENTER, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4 A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5 A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TRY_ENTER, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x016c A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0177 A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0196 A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a9 A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01b1 A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c2 A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01cc A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01dd A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01f3 A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01fc A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0204 A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x020c A[Catch: all -> 0x012b, b -> 0x012e, RemoteException -> 0x0131, TryCatch #9 {RemoteException -> 0x0131, b -> 0x012e, all -> 0x012b, blocks: (B:28:0x00b1, B:34:0x00bd, B:36:0x00c4, B:37:0x00df, B:41:0x00e5, B:43:0x00ed, B:45:0x00f1, B:46:0x00ff, B:53:0x010f, B:55:0x0115, B:63:0x0149, B:65:0x0151, B:67:0x0159, B:68:0x0160, B:62:0x0134, B:71:0x0163, B:72:0x0164, B:73:0x016b, B:74:0x016c, B:75:0x0173, B:78:0x0176, B:79:0x0177, B:81:0x0196, B:83:0x01a9, B:85:0x01b1, B:91:0x01ed, B:93:0x01f3, B:94:0x01fc, B:95:0x0203, B:86:0x01c2, B:87:0x01c9, B:89:0x01cc, B:90:0x01dd, B:96:0x0204, B:97:0x020b, B:98:0x020c, B:99:0x0213, B:105:0x021f), top: B:160:0x00b1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:135:0x02a0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x00c4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x0177, please report this as an issue */
    public static f c(Context context, e eVar, String str) throws Throwable {
        q0 q0Var;
        Cursor cursor;
        f fVar;
        int i9;
        Boolean bool;
        l lVarH;
        int i10;
        r4.a aVarY;
        Object objV;
        f fVar2;
        k kVar;
        m mVar;
        k kVar2;
        Boolean boolValueOf;
        r4.a aVarY2;
        q0 q0Var2;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new b("null application Context");
        }
        ThreadLocal threadLocal = f8481i;
        k kVar3 = (k) threadLocal.get();
        k kVar4 = new k();
        threadLocal.set(kVar4);
        q0 q0Var3 = f8482j;
        long jLongValue = ((Long) q0Var3.get()).longValue();
        try {
            q0Var3.set(Long.valueOf(SystemClock.elapsedRealtime()));
            d dVarE = eVar.e(context, str, f8483k);
            try {
                Log.i("DynamiteModule", "Considering local module " + str + ":" + dVarE.f8471a + " and remote module " + str + ":" + dVarE.f8472b);
                int i11 = dVarE.f8473c;
                if (i11 != 0) {
                    if (i11 != -1) {
                        if (i11 == 1 || dVarE.f8472b != 0) {
                            if (i11 == -1) {
                                if (i11 == 1) {
                                    throw new b("VersionPolicy returned invalid code:" + i11);
                                }
                                try {
                                    i9 = dVarE.f8472b;
                                    try {
                                        synchronized (f.class) {
                                            if (g(context)) {
                                                throw new b("Remote loading disabled");
                                            }
                                            bool = f8476d;
                                        }
                                        if (bool != null) {
                                            throw new b("Failed to determine which loading route to use.");
                                        }
                                        if (bool.booleanValue()) {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i9);
                                            synchronized (f.class) {
                                                mVar = f8485m;
                                            }
                                            if (mVar != null) {
                                                throw new b("DynamiteLoaderV2 was not cached.");
                                            }
                                            kVar2 = (k) threadLocal.get();
                                            if (kVar2 != null || kVar2.f8501a == null) {
                                                throw new b("No result cursor");
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor3 = kVar2.f8501a;
                                            new r4.b(null);
                                            synchronized (f.class) {
                                                boolValueOf = Boolean.valueOf(f8479g >= 2);
                                            }
                                            if (boolValueOf.booleanValue()) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                aVarY2 = mVar.z(new r4.b(applicationContext2), str, i9, new r4.b(cursor3));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                aVarY2 = mVar.y(new r4.b(applicationContext2), str, i9, new r4.b(cursor3));
                                            }
                                            Context context2 = (Context) r4.b.v(aVarY2);
                                            if (context2 == null) {
                                                throw new b("Failed to get module context");
                                            }
                                            fVar2 = new f(context2);
                                        } else {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i9);
                                            lVarH = h(context);
                                            if (lVarH != null) {
                                                throw new b("Failed to create IDynamiteLoader.");
                                            }
                                            Parcel parcelU = lVarH.u(lVarH.v(), 6);
                                            i10 = parcelU.readInt();
                                            parcelU.recycle();
                                            if (i10 >= 3) {
                                                kVar = (k) threadLocal.get();
                                                if (kVar != null) {
                                                    throw new b("No cached result cursor holder");
                                                }
                                                aVarY = lVarH.z(new r4.b(context), str, i9, new r4.b(kVar.f8501a));
                                            } else if (i10 == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                aVarY = lVarH.A(new r4.b(context), str, i9);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                aVarY = lVarH.y(new r4.b(context), str, i9);
                                            }
                                            objV = r4.b.v(aVarY);
                                            if (objV != null) {
                                                throw new b("Failed to load remote module.");
                                            }
                                            fVar2 = new f((Context) objV);
                                        }
                                        fVar = fVar2;
                                    } catch (RemoteException e9) {
                                        throw new b("Failed to load remote module.", e9);
                                    } catch (b e10) {
                                        throw e10;
                                    } catch (Throwable th) {
                                        throw new b("Failed to load remote module.", th);
                                    }
                                } catch (b e11) {
                                    Log.w("DynamiteModule", "Failed to load remote module: " + e11.getMessage());
                                    int i12 = dVarE.f8471a;
                                    if (i12 == 0 || eVar.e(context, str, new n0(i12)).f8473c != -1) {
                                        throw new b("Remote load failed. No local fallback found.", e11);
                                    }
                                    try {
                                        Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                        fVar = new f(applicationContext);
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                                kVar3 = kVar3;
                                q0Var = f8482j;
                                if (jLongValue == 0) {
                                    q0Var.remove();
                                } else {
                                    q0Var.set(Long.valueOf(jLongValue));
                                }
                                cursor = kVar4.f8501a;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                f8481i.set(kVar3);
                                throw th;
                            }
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            fVar = new f(applicationContext);
                            q0Var2 = f8482j;
                            if (jLongValue == 0) {
                                q0Var2.remove();
                            } else {
                                q0Var2.set(Long.valueOf(jLongValue));
                            }
                            cursor2 = kVar4.f8501a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            f8481i.set(kVar3);
                            return fVar;
                        }
                    } else if (dVarE.f8471a != 0) {
                        i11 = -1;
                        if (i11 == 1) {
                        }
                        if (i11 == -1) {
                            if (i11 == 1) {
                                throw new b("VersionPolicy returned invalid code:" + i11);
                            }
                            i9 = dVarE.f8472b;
                            synchronized (f.class) {
                                if (g(context)) {
                                    throw new b("Remote loading disabled");
                                }
                                bool = f8476d;
                                if (bool != null) {
                                    throw new b("Failed to determine which loading route to use.");
                                }
                                if (bool.booleanValue()) {
                                    Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i9);
                                    synchronized (f.class) {
                                        mVar = f8485m;
                                        if (mVar != null) {
                                            throw new b("DynamiteLoaderV2 was not cached.");
                                        }
                                        kVar2 = (k) threadLocal.get();
                                        if (kVar2 != null) {
                                        }
                                        throw new b("No result cursor");
                                    }
                                }
                                Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i9);
                                lVarH = h(context);
                                if (lVarH != null) {
                                    throw new b("Failed to create IDynamiteLoader.");
                                }
                                Parcel parcelU2 = lVarH.u(lVarH.v(), 6);
                                i10 = parcelU2.readInt();
                                parcelU2.recycle();
                                if (i10 >= 3) {
                                    kVar = (k) threadLocal.get();
                                    if (kVar != null) {
                                        throw new b("No cached result cursor holder");
                                    }
                                    aVarY = lVarH.z(new r4.b(context), str, i9, new r4.b(kVar.f8501a));
                                } else if (i10 == 2) {
                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                    aVarY = lVarH.A(new r4.b(context), str, i9);
                                } else {
                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                    aVarY = lVarH.y(new r4.b(context), str, i9);
                                }
                                objV = r4.b.v(aVarY);
                                if (objV != null) {
                                    throw new b("Failed to load remote module.");
                                }
                                fVar2 = new f((Context) objV);
                                fVar = fVar2;
                            }
                            kVar3 = kVar3;
                            q0Var = f8482j;
                            if (jLongValue == 0) {
                                q0Var.remove();
                            } else {
                                q0Var.set(Long.valueOf(jLongValue));
                            }
                            cursor = kVar4.f8501a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            f8481i.set(kVar3);
                            throw th;
                        }
                        Log.i("DynamiteModule", "Selected local version of ".concat(str));
                        fVar = new f(applicationContext);
                        q0Var2 = f8482j;
                        if (jLongValue == 0) {
                            q0Var2.remove();
                        } else {
                            q0Var2.set(Long.valueOf(jLongValue));
                        }
                        cursor2 = kVar4.f8501a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        f8481i.set(kVar3);
                        return fVar;
                    }
                }
                throw new b("No acceptable module " + str + " found. Local version is " + dVarE.f8471a + " and remote version is " + dVarE.f8472b + ".");
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00af A[Catch: all -> 0x0036, TryCatch #9 {all -> 0x0036, blocks: (B:9:0x0026, B:11:0x0032, B:53:0x00b7, B:16:0x003b, B:18:0x0042, B:20:0x0048, B:25:0x004e, B:27:0x0052, B:31:0x005c, B:33:0x0064, B:36:0x006b, B:43:0x0097, B:44:0x009f, B:39:0x0072, B:41:0x0078, B:42:0x0089, B:47:0x00a2, B:50:0x00a5, B:51:0x00ac, B:52:0x00af, B:17:0x003e), top: B:146:0x0026, inners: #12 }] */
    public static int d(Context context, String str, boolean z) {
        Throwable th;
        RemoteException e9;
        int i9;
        k kVar;
        Cursor cursor;
        try {
            synchronized (f.class) {
                Boolean bool = f8476d;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        f(classLoader);
                                    } catch (b unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!g(context)) {
                                        return 0;
                                    }
                                    if (f8478f) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        } else {
                                            try {
                                                int iE = e(context, str, z, true);
                                                String str2 = f8477e;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderU0 = h.u0();
                                                    if (classLoaderU0 == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            a.b();
                                                            String str3 = f8477e;
                                                            q4.a.v(str3);
                                                            classLoaderU0 = a.a(str3, ClassLoader.getSystemClassLoader());
                                                        } else {
                                                            String str4 = f8477e;
                                                            q4.a.v(str4);
                                                            classLoaderU0 = new i(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    f(classLoaderU0);
                                                    declaredField.set(null, classLoaderU0);
                                                    f8476d = bool2;
                                                    return iE;
                                                }
                                                return iE;
                                            } catch (b unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            }
                                        }
                                    }
                                    bool = Boolean.FALSE;
                                }
                                f8476d = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e10) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e10.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return e(context, str, z, false);
                    } catch (b e11) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e11.getMessage());
                        return 0;
                    }
                }
                l lVarH = h(context);
                try {
                    if (lVarH == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelU = lVarH.u(lVarH.v(), 6);
                        int i10 = parcelU.readInt();
                        parcelU.recycle();
                        if (i10 >= 3) {
                            ThreadLocal threadLocal = f8481i;
                            k kVar2 = (k) threadLocal.get();
                            if (kVar2 != null && (cursor = kVar2.f8501a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) r4.b.v(lVarH.B(new r4.b(context), str, z, ((Long) f8482j.get()).longValue()));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        i9 = cursor3.getInt(0);
                                        if (i9 <= 0 || (kVar = (k) threadLocal.get()) == null || kVar.f8501a != null) {
                                            cursor2 = cursor3;
                                        } else {
                                            kVar.f8501a = cursor3;
                                        }
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e12) {
                                    e9 = e12;
                                    cursor2 = cursor3;
                                    Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e9.getMessage());
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    cursor2 = cursor3;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor3 == null) {
                                return 0;
                            }
                            cursor3.close();
                            return 0;
                        }
                        if (i10 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            r4.b bVar = new r4.b(context);
                            Parcel parcelV = lVarH.v();
                            u4.c.c(parcelV, bVar);
                            parcelV.writeString(str);
                            parcelV.writeInt(z ? 1 : 0);
                            Parcel parcelU2 = lVarH.u(parcelV, 5);
                            i9 = parcelU2.readInt();
                            parcelU2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            r4.b bVar2 = new r4.b(context);
                            Parcel parcelV2 = lVarH.v();
                            u4.c.c(parcelV2, bVar2);
                            parcelV2.writeString(str);
                            parcelV2.writeInt(z ? 1 : 0);
                            Parcel parcelU3 = lVarH.u(parcelV2, 3);
                            i9 = parcelU3.readInt();
                            parcelU3.recycle();
                        }
                        return i9;
                    } catch (RemoteException e13) {
                        e9 = e13;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            try {
                q4.a.v(context);
            } catch (Exception e14) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e14);
            }
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0097 A[PHI: r9
      0x0097: PHI (r9v8 boolean) = (r9v7 boolean), (r9v12 boolean), (r9v12 boolean) binds: [B:11:0x0055, B:29:0x008e, B:31:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    public static int e(Context context, String str, boolean z, boolean z8) throws Throwable {
        Cursor cursor = null;
        try {
            try {
                boolean z9 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) f8482j.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z10 = false;
                            int i9 = cursorQuery.getInt(0);
                            if (i9 > 0) {
                                synchronized (f.class) {
                                    try {
                                        f8477e = cursorQuery.getString(2);
                                        int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f8479g = cursorQuery.getInt(columnIndex);
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (cursorQuery.getInt(columnIndex2) == 0) {
                                                z9 = false;
                                            }
                                            f8478f = z9;
                                            z10 = z9;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                k kVar = (k) f8481i.get();
                                if (kVar == null || kVar.f8501a != null) {
                                    cursor = cursorQuery;
                                } else {
                                    kVar.f8501a = cursorQuery;
                                }
                            } else {
                                cursor = cursorQuery;
                            }
                            if (z8 && z10) {
                                throw new b("forcing fallback to container DynamiteLoader impl");
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            return i9;
                            if (e instanceof b) {
                                throw e;
                            }
                            throw new b("V2 version check failed: " + e.getMessage(), e);
                        }
                    } catch (Exception e9) {
                        e = e9;
                    } catch (Throwable th2) {
                        cursor = cursorQuery;
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new b("Failed to connect to dynamite module ContentResolver.");
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void f(ClassLoader classLoader) throws b {
        m mVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                mVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                mVar = iInterfaceQueryLocalInterface instanceof m ? (m) iInterfaceQueryLocalInterface : new m(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 0);
            }
            f8485m = mVar;
        } catch (ClassNotFoundException e9) {
            e = e9;
            throw new b("Failed to instantiate dynamite loader", e);
        } catch (IllegalAccessException e10) {
            e = e10;
            throw new b("Failed to instantiate dynamite loader", e);
        } catch (InstantiationException e11) {
            e = e11;
            throw new b("Failed to instantiate dynamite loader", e);
        } catch (NoSuchMethodException e12) {
            e = e12;
            throw new b("Failed to instantiate dynamite loader", e);
        } catch (InvocationTargetException e13) {
            e = e13;
            throw new b("Failed to instantiate dynamite loader", e);
        }
    }

    public static boolean g(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f8480h)) {
            return true;
        }
        boolean zBooleanValue = false;
        if (f8480h == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            k4.d.f6083b.getClass();
            if (k4.d.a(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                zBooleanValue = true;
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            f8480h = boolValueOf;
            zBooleanValue = boolValueOf.booleanValue();
            if (zBooleanValue && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f8478f = true;
            }
        }
        if (!zBooleanValue) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return zBooleanValue;
    }

    public static l h(Context context) {
        l lVar;
        synchronized (f.class) {
            l lVar2 = f8484l;
            if (lVar2 != null) {
                return lVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    lVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    lVar = iInterfaceQueryLocalInterface instanceof l ? (l) iInterfaceQueryLocalInterface : new l(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 0);
                }
                if (lVar != null) {
                    f8484l = lVar;
                    return lVar;
                }
            } catch (Exception e9) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e9.getMessage());
            }
            return null;
        }
    }

    public final IBinder b(String str) throws b {
        try {
            return (IBinder) this.f8486a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e9) {
            throw new b("Failed to instantiate module class: ".concat(str), e9);
        }
    }
}
