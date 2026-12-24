package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import l2.d;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f1190k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1192b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f1200j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1191a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f1193c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f1194d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1195e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1196f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f1197g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f1198h = f1190k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1199i = null;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    public final String toString() {
        String str;
        int height;
        int iIntValue;
        int i9;
        if (this.f1191a == -1) {
            return String.valueOf(this.f1192b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f1191a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f1191a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f1192b).getWidth());
                sb.append("x");
                height = ((Bitmap) this.f1192b).getHeight();
                sb.append(height);
                if (this.f1197g != null) {
                    sb.append(" tint=");
                    sb.append(this.f1197g);
                }
                if (this.f1198h != f1190k) {
                    sb.append(" mode=");
                    sb.append(this.f1198h);
                }
                sb.append(")");
                return sb.toString();
            case 2:
                sb.append(" pkg=");
                sb.append(this.f1200j);
                sb.append(" id=");
                Object[] objArr = new Object[1];
                int i10 = this.f1191a;
                if (i10 == -1 && (i9 = Build.VERSION.SDK_INT) >= 23) {
                    Object obj = this.f1192b;
                    if (i9 >= 28) {
                        iIntValue = d.a(obj);
                    } else {
                        try {
                            iIntValue = ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
                        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e9) {
                            Log.e("IconCompat", "Unable to get icon resource", e9);
                            iIntValue = 0;
                        }
                    }
                    break;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iIntValue = this.f1195e;
                }
                objArr[0] = Integer.valueOf(iIntValue);
                sb.append(String.format("0x%08x", objArr));
                if (this.f1197g != null) {
                    sb.append(" tint=");
                    sb.append(this.f1197g);
                }
                if (this.f1198h != f1190k) {
                    sb.append(" mode=");
                    sb.append(this.f1198h);
                }
                sb.append(")");
                return sb.toString();
            case 3:
                sb.append(" len=");
                sb.append(this.f1195e);
                if (this.f1196f != 0) {
                    sb.append(" off=");
                    height = this.f1196f;
                    sb.append(height);
                }
                if (this.f1197g != null) {
                    sb.append(" tint=");
                    sb.append(this.f1197g);
                }
                if (this.f1198h != f1190k) {
                    sb.append(" mode=");
                    sb.append(this.f1198h);
                }
                sb.append(")");
                return sb.toString();
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f1192b);
                if (this.f1197g != null) {
                    sb.append(" tint=");
                    sb.append(this.f1197g);
                }
                if (this.f1198h != f1190k) {
                    sb.append(" mode=");
                    sb.append(this.f1198h);
                }
                sb.append(")");
                return sb.toString();
            default:
                if (this.f1197g != null) {
                    sb.append(" tint=");
                    sb.append(this.f1197g);
                }
                if (this.f1198h != f1190k) {
                    sb.append(" mode=");
                    sb.append(this.f1198h);
                }
                sb.append(")");
                return sb.toString();
        }
    }
}
