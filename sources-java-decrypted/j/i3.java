package j;

import android.os.Parcel;
import android.os.Parcelable;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;

/* JADX INFO: loaded from: classes.dex */
public final class i3 implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5373a;

    public /* synthetic */ i3(int i9) {
        this.f5373a = i9;
    }

    public static c0.m1 a(Parcel parcel, ClassLoader classLoader) {
        c0.o2 o2Var;
        v4.d.m(parcel, "parcel");
        if (classLoader == null) {
            classLoader = i3.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i9 = parcel.readInt();
        if (i9 == 0) {
            o2Var = c0.k1.f2529a;
        } else if (i9 == 1) {
            o2Var = c0.v2.f2645a;
        } else {
            if (i9 != 2) {
                throw new IllegalStateException(a2.a.l("Unsupported MutableState policy ", i9, " was restored"));
            }
            o2Var = c0.c2.f2427a;
        }
        return new c0.m1(value, o2Var);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f5373a) {
            case 0:
                return new j3(parcel, null);
            case 1:
                return new y3(parcel, null);
            case 2:
                v4.d.m(parcel, "parcel");
                return a(parcel, null);
            case 3:
                return new f2.f(parcel, null);
            case 4:
                if (parcel.readParcelable(null) == null) {
                    return y2.b.f10742t;
                }
                throw new IllegalStateException("superState must be null");
            case 5:
                return new androidx.recyclerview.widget.b1(parcel, null);
            case 6:
                return new a5.b(parcel, null);
            case 7:
                return new c5.c(parcel, (ClassLoader) null);
            case NezukoMenu.$stable /* 8 */:
                return new d5.b(parcel, null);
            case 9:
                return new m5.a(parcel, null);
            case 10:
                return new t5.c(parcel, (ClassLoader) null);
            default:
                return new v5.z(parcel, null);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f5373a) {
            case 0:
                return new j3[i9];
            case 1:
                return new y3[i9];
            case 2:
                return new c0.m1[i9];
            case 3:
                return new f2.f[i9];
            case 4:
                return new y2.b[i9];
            case 5:
                return new androidx.recyclerview.widget.b1[i9];
            case 6:
                return new a5.b[i9];
            case 7:
                return new c5.c[i9];
            case NezukoMenu.$stable /* 8 */:
                return new d5.b[i9];
            case 9:
                return new m5.a[i9];
            case 10:
                return new t5.c[i9];
            default:
                return new v5.z[i9];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f5373a) {
            case 0:
                return new j3(parcel, classLoader);
            case 1:
                return new y3(parcel, classLoader);
            case 2:
                return a(parcel, classLoader);
            case 3:
                return new f2.f(parcel, classLoader);
            case 4:
                if (parcel.readParcelable(classLoader) == null) {
                    return y2.b.f10742t;
                }
                throw new IllegalStateException("superState must be null");
            case 5:
                return new androidx.recyclerview.widget.b1(parcel, classLoader);
            case 6:
                return new a5.b(parcel, classLoader);
            case 7:
                return new c5.c(parcel, classLoader);
            case NezukoMenu.$stable /* 8 */:
                return new d5.b(parcel, classLoader);
            case 9:
                return new m5.a(parcel, classLoader);
            case 10:
                return new t5.c(parcel, classLoader);
            default:
                return new v5.z(parcel, classLoader);
        }
    }
}
