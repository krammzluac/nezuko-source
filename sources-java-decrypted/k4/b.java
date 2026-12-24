package k4;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b extends n4.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f6075s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f6076t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final PendingIntent f6077u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f6078v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final b f6074w = new b(0);
    public static final Parcelable.Creator<b> CREATOR = new androidx.activity.result.a(24);

    public b(int i9) {
        this(1, i9, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f6076t == bVar.f6076t && i8.l.f(this.f6077u, bVar.f6077u) && i8.l.f(this.f6078v, bVar.f6078v);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6076t), this.f6077u, this.f6078v});
    }

    public final String toString() {
        String strL;
        g4.b bVar = new g4.b(this);
        int i9 = this.f6076t;
        if (i9 == 99) {
            strL = "UNFINISHED";
        } else if (i9 != 1500) {
            switch (i9) {
                case -1:
                    strL = "UNKNOWN";
                    break;
                case 0:
                    strL = "SUCCESS";
                    break;
                case 1:
                    strL = "SERVICE_MISSING";
                    break;
                case 2:
                    strL = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strL = "SERVICE_DISABLED";
                    break;
                case 4:
                    strL = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strL = "INVALID_ACCOUNT";
                    break;
                case 6:
                    strL = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    strL = "NETWORK_ERROR";
                    break;
                case NezukoMenu.$stable /* 8 */:
                    strL = "INTERNAL_ERROR";
                    break;
                case 9:
                    strL = "SERVICE_INVALID";
                    break;
                case 10:
                    strL = "DEVELOPER_ERROR";
                    break;
                case 11:
                    strL = "LICENSE_CHECK_FAILED";
                    break;
                default:
                    switch (i9) {
                        case 13:
                            strL = "CANCELED";
                            break;
                        case 14:
                            strL = "TIMEOUT";
                            break;
                        case 15:
                            strL = "INTERRUPTED";
                            break;
                        case 16:
                            strL = "API_UNAVAILABLE";
                            break;
                        case 17:
                            strL = "SIGN_IN_FAILED";
                            break;
                        case 18:
                            strL = "SERVICE_UPDATING";
                            break;
                        case 19:
                            strL = "SERVICE_MISSING_PERMISSION";
                            break;
                        case 20:
                            strL = "RESTRICTED_PROFILE";
                            break;
                        case 21:
                            strL = "API_VERSION_UPDATE_REQUIRED";
                            break;
                        case 22:
                            strL = "RESOLUTION_ACTIVITY_NOT_FOUND";
                            break;
                        case 23:
                            strL = "API_DISABLED";
                            break;
                        case 24:
                            strL = "API_DISABLED_FOR_CONNECTION";
                            break;
                        default:
                            strL = a2.a.l("UNKNOWN_ERROR_CODE(", i9, ")");
                            break;
                    }
                    break;
            }
        } else {
            strL = "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        bVar.c(strL, "statusCode");
        bVar.c(this.f6077u, "resolution");
        bVar.c(this.f6078v, "message");
        return bVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iQ = i8.l.Q(parcel, 20293);
        i8.l.U(parcel, 1, 4);
        parcel.writeInt(this.f6075s);
        i8.l.U(parcel, 2, 4);
        parcel.writeInt(this.f6076t);
        i8.l.L(parcel, 3, this.f6077u, i9);
        i8.l.M(parcel, 4, this.f6078v);
        i8.l.T(parcel, iQ);
    }

    public b(int i9, int i10, PendingIntent pendingIntent, String str) {
        this.f6075s = i9;
        this.f6076t = i10;
        this.f6077u = pendingIntent;
        this.f6078v = str;
    }

    public b(int i9, PendingIntent pendingIntent) {
        this(1, i9, pendingIntent, null);
    }
}
