package d;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class x extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3782c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f3783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f3784e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(c0 c0Var, Context context) {
        super(c0Var);
        this.f3783d = c0Var;
        this.f3784e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // d.z
    public final IntentFilter c() {
        switch (this.f3782c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    @Override // d.z
    public final int d() {
        long j5;
        int i9 = this.f3782c;
        Object obj = this.f3784e;
        switch (i9) {
            case 0:
                return ((PowerManager) obj).isPowerSaveMode() ? 2 : 1;
            default:
                e eVar = (e) obj;
                m0 m0Var = (m0) eVar.f3641v;
                if (m0Var.f3730b <= System.currentTimeMillis()) {
                    Location locationR = s4.h.o((Context) eVar.f3639t, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? eVar.r("network") : null;
                    Location locationR2 = s4.h.o((Context) eVar.f3639t, "android.permission.ACCESS_FINE_LOCATION") == 0 ? eVar.r("gps") : null;
                    if (locationR2 == null || locationR == null ? locationR2 != null : locationR2.getTime() > locationR.getTime()) {
                        locationR = locationR2;
                    }
                    if (locationR != null) {
                        m0 m0Var2 = (m0) eVar.f3641v;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (l0.f3722d == null) {
                            l0.f3722d = new l0();
                        }
                        l0 l0Var = l0.f3722d;
                        l0Var.a(locationR.getLatitude(), locationR.getLongitude(), jCurrentTimeMillis - 86400000);
                        l0Var.a(locationR.getLatitude(), locationR.getLongitude(), jCurrentTimeMillis);
                        boolean z = l0Var.f3725c == 1;
                        long j9 = l0Var.f3724b;
                        long j10 = l0Var.f3723a;
                        l0Var.a(locationR.getLatitude(), locationR.getLongitude(), jCurrentTimeMillis + 86400000);
                        long j11 = l0Var.f3724b;
                        if (j9 == -1 || j10 == -1) {
                            j5 = 43200000 + jCurrentTimeMillis;
                        } else {
                            if (jCurrentTimeMillis > j10) {
                                j9 = j11;
                            } else if (jCurrentTimeMillis > j9) {
                                j9 = j10;
                            }
                            j5 = j9 + 60000;
                        }
                        m0Var2.f3729a = z;
                        m0Var2.f3730b = j5;
                        if (m0Var.f3729a) {
                            return 2;
                        }
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i10 = Calendar.getInstance().get(11);
                        if (i10 < 6 || i10 >= 22) {
                            return 2;
                        }
                    }
                } else if (m0Var.f3729a) {
                    return 2;
                }
                return 1;
        }
    }

    @Override // d.z
    public final void f() {
        int i9 = this.f3782c;
        c0 c0Var = this.f3783d;
        switch (i9) {
            case 0:
                c0Var.n(true);
                break;
            default:
                c0Var.n(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(c0 c0Var, e eVar) {
        super(c0Var);
        this.f3783d = c0Var;
        this.f3784e = eVar;
    }
}
