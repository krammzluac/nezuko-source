package d2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3813a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3819g;

    public a(a aVar, Object obj) {
        aVar.getClass();
        this.f3814b = aVar.f3814b;
        b(obj);
    }

    public static void a(Context context, XmlResourceParser xmlResourceParser, HashMap map) {
        float dimension;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), p.f3970d);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf = null;
        int i9 = 0;
        boolean z = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    char upperCase = Character.toUpperCase(string.charAt(0));
                    String strSubstring = string.substring(1);
                    StringBuilder sb = new StringBuilder(String.valueOf(strSubstring).length() + 1);
                    sb.append(upperCase);
                    sb.append(strSubstring);
                    string = sb.toString();
                }
            } else if (index == 10) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z = true;
            } else if (index == 1) {
                objValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                i9 = 6;
            } else if (index == 3) {
                objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                i9 = 3;
            } else if (index == 2) {
                objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                i9 = 4;
            } else {
                if (index == 7) {
                    dimension = TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics());
                } else if (index == 4) {
                    dimension = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
                } else if (index == 5) {
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                    i9 = 2;
                } else if (index == 6) {
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                    i9 = 1;
                } else if (index == 9) {
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                    i9 = 5;
                } else if (index == 8) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                    i9 = 8;
                }
                objValueOf = Float.valueOf(dimension);
                i9 = 7;
            }
        }
        if (string != null && objValueOf != null) {
            a aVar = new a();
            aVar.f3814b = i9;
            aVar.f3813a = z;
            aVar.b(objValueOf);
            map.put(string, aVar);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void b(Object obj) {
        switch (q.i.e(this.f3814b)) {
            case 0:
            case 7:
                this.f3815c = ((Integer) obj).intValue();
                break;
            case 1:
            case 6:
                this.f3816d = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.f3819g = ((Integer) obj).intValue();
                break;
            case 4:
                this.f3817e = (String) obj;
                break;
            case 5:
                this.f3818f = ((Boolean) obj).booleanValue();
                break;
        }
    }
}
