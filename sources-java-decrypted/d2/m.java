package d2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.nezukosamp.game.BuildConfig;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f3961d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f3962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SparseIntArray f3963f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f3964a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3965b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f3966c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3962e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f3963f = sparseIntArray2;
        sparseIntArray.append(81, 25);
        sparseIntArray.append(82, 26);
        sparseIntArray.append(84, 29);
        sparseIntArray.append(85, 30);
        sparseIntArray.append(91, 36);
        sparseIntArray.append(90, 35);
        sparseIntArray.append(62, 4);
        sparseIntArray.append(61, 3);
        sparseIntArray.append(57, 1);
        sparseIntArray.append(59, 91);
        sparseIntArray.append(58, 92);
        sparseIntArray.append(100, 6);
        sparseIntArray.append(101, 7);
        sparseIntArray.append(69, 17);
        sparseIntArray.append(70, 18);
        sparseIntArray.append(71, 19);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(86, 32);
        sparseIntArray.append(87, 33);
        sparseIntArray.append(68, 10);
        sparseIntArray.append(67, 9);
        sparseIntArray.append(ModuleDescriptor.MODULE_VERSION, 13);
        sparseIntArray.append(108, 16);
        sparseIntArray.append(106, 14);
        sparseIntArray.append(BuildConfig.VERSION_CODE, 11);
        sparseIntArray.append(107, 15);
        sparseIntArray.append(104, 12);
        sparseIntArray.append(94, 40);
        sparseIntArray.append(79, 39);
        sparseIntArray.append(78, 41);
        sparseIntArray.append(93, 42);
        sparseIntArray.append(77, 20);
        sparseIntArray.append(92, 37);
        sparseIntArray.append(66, 5);
        sparseIntArray.append(80, 87);
        sparseIntArray.append(89, 87);
        sparseIntArray.append(83, 87);
        sparseIntArray.append(60, 87);
        sparseIntArray.append(56, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(95, 95);
        sparseIntArray.append(72, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(96, 54);
        sparseIntArray.append(73, 55);
        sparseIntArray.append(97, 56);
        sparseIntArray.append(74, 57);
        sparseIntArray.append(98, 58);
        sparseIntArray.append(75, 59);
        sparseIntArray.append(63, 61);
        sparseIntArray.append(65, 62);
        sparseIntArray.append(64, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(120, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(121, 67);
        sparseIntArray.append(112, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(111, 68);
        sparseIntArray.append(99, 69);
        sparseIntArray.append(76, 70);
        sparseIntArray.append(110, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(113, 76);
        sparseIntArray.append(88, 77);
        sparseIntArray.append(122, 78);
        sparseIntArray.append(55, 80);
        sparseIntArray.append(54, 81);
        sparseIntArray.append(115, 82);
        sparseIntArray.append(119, 83);
        sparseIntArray.append(118, 84);
        sparseIntArray.append(117, 85);
        sparseIntArray.append(116, 86);
        sparseIntArray2.append(84, 6);
        sparseIntArray2.append(84, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(88, 13);
        sparseIntArray2.append(91, 16);
        sparseIntArray2.append(89, 14);
        sparseIntArray2.append(86, 11);
        sparseIntArray2.append(90, 15);
        sparseIntArray2.append(87, 12);
        sparseIntArray2.append(77, 40);
        sparseIntArray2.append(70, 39);
        sparseIntArray2.append(69, 41);
        sparseIntArray2.append(76, 42);
        sparseIntArray2.append(68, 20);
        sparseIntArray2.append(75, 37);
        sparseIntArray2.append(59, 5);
        sparseIntArray2.append(71, 87);
        sparseIntArray2.append(74, 87);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(55, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(78, 95);
        sparseIntArray2.append(63, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(79, 54);
        sparseIntArray2.append(64, 55);
        sparseIntArray2.append(80, 56);
        sparseIntArray2.append(65, 57);
        sparseIntArray2.append(81, 58);
        sparseIntArray2.append(66, 59);
        sparseIntArray2.append(58, 62);
        sparseIntArray2.append(57, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(104, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(ModuleDescriptor.MODULE_VERSION, 67);
        sparseIntArray2.append(95, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(96, 98);
        sparseIntArray2.append(94, 68);
        sparseIntArray2.append(82, 69);
        sparseIntArray2.append(67, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(97, 76);
        sparseIntArray2.append(73, 77);
        sparseIntArray2.append(106, 78);
        sparseIntArray2.append(54, 80);
        sparseIntArray2.append(53, 81);
        sparseIntArray2.append(99, 82);
        sparseIntArray2.append(BuildConfig.VERSION_CODE, 83);
        sparseIntArray2.append(102, 84);
        sparseIntArray2.append(101, 85);
        sparseIntArray2.append(100, 86);
        sparseIntArray2.append(93, 97);
    }

    public static int[] c(Barrier barrier, String str) {
        int iIntValue;
        HashMap map;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i9 = 0;
        int i10 = 0;
        while (i9 < strArrSplit.length) {
            String strTrim = strArrSplit[i9].trim();
            Object obj = null;
            try {
                iIntValue = o.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                constraintLayout.getClass();
                if ((strTrim instanceof String) && (map = constraintLayout.E) != null && map.containsKey(strTrim)) {
                    obj = constraintLayout.E.get(strTrim);
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i10] = iIntValue;
            i9++;
            i10++;
        }
        return i10 != strArrSplit.length ? Arrays.copyOf(iArr, i10) : iArr;
    }

    public static h d(Context context, AttributeSet attributeSet, boolean z) {
        String str;
        int i9;
        int i10;
        StringBuilder sb;
        int i11;
        int dimensionPixelOffset;
        int i12;
        float dimension;
        int i13;
        int i14;
        String string;
        float f9;
        int i15;
        int i16;
        float f10;
        int i17;
        boolean z8;
        int i18;
        int integer;
        int i19;
        int i20;
        int integer2;
        String string2;
        int i21;
        h hVar = new h();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? p.f3969c : p.f3967a);
        int[] iArr = f3961d;
        SparseIntArray sparseIntArray = f3962e;
        String[] strArr = z1.a.f10949a;
        k kVar = hVar.f3888b;
        l lVar = hVar.f3891e;
        j jVar = hVar.f3889c;
        i iVar = hVar.f3890d;
        if (z) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            g gVar = new g();
            gVar.f3875a = new int[10];
            gVar.f3876b = new int[10];
            gVar.f3877c = 0;
            gVar.f3878d = new int[10];
            gVar.f3879e = new float[10];
            gVar.f3880f = 0;
            gVar.f3881g = new int[5];
            gVar.f3882h = new String[5];
            gVar.f3883i = 0;
            gVar.f3884j = new int[4];
            gVar.f3885k = new boolean[4];
            gVar.f3886l = 0;
            jVar.getClass();
            iVar.getClass();
            kVar.getClass();
            lVar.getClass();
            int i22 = 0;
            while (i22 < indexCount) {
                int index = typedArrayObtainStyledAttributes.getIndex(i22);
                int i23 = indexCount;
                switch (f3963f.get(index)) {
                    case 2:
                        i22 = i22;
                        kVar = kVar;
                        gVar.b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.H));
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        String hexString = Integer.toHexString(index);
                        int i24 = sparseIntArray.get(index);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + 34);
                        sb2.append("Unknown attribute 0x");
                        sb2.append(hexString);
                        sb2.append("   ");
                        sb2.append(i24);
                        string2 = sb2.toString();
                        Log.w("ConstraintSet", string2);
                        kVar = kVar;
                        break;
                    case 5:
                        i22 = i22;
                        kVar = kVar;
                        gVar.c(5, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 6:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, iVar.B);
                        i12 = 6;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 7:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, iVar.C);
                        i12 = 7;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.I);
                        i12 = 8;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 11:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.O);
                        i12 = 11;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 12:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.P);
                        i12 = 12;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 13:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.L);
                        i12 = 13;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 14:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.N);
                        i12 = 14;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 15:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.Q);
                        i12 = 15;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 16:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.M);
                        i12 = 16;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 17:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, iVar.f3900d);
                        i12 = 17;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 18:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, iVar.f3902e);
                        i12 = 18;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 19:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, iVar.f3904f);
                        i13 = 19;
                        gVar.a(i13, dimension);
                        break;
                    case 20:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, iVar.f3929v);
                        i13 = 20;
                        gVar.a(i13, dimension);
                        break;
                    case 21:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getLayoutDimension(index, iVar.f3898c);
                        i12 = 21;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 22:
                        kVar = kVar;
                        dimensionPixelOffset = iArr[typedArrayObtainStyledAttributes.getInt(index, kVar.f3943a)];
                        i12 = 22;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 23:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getLayoutDimension(index, iVar.f3896b);
                        i12 = 23;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 24:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.E);
                        i12 = 24;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 27:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, iVar.D);
                        i12 = 27;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 28:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.F);
                        i12 = 28;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 31:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.J);
                        i12 = 31;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 34:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.G);
                        i12 = 34;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 37:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, iVar.f3930w);
                        i13 = 37;
                        gVar.a(i13, dimension);
                        break;
                    case 38:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getResourceId(index, hVar.f3887a);
                        hVar.f3887a = dimensionPixelOffset;
                        i12 = 38;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 39:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, iVar.T);
                        i13 = 39;
                        gVar.a(i13, dimension);
                        break;
                    case 40:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, iVar.S);
                        i13 = 40;
                        gVar.a(i13, dimension);
                        break;
                    case 41:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, iVar.U);
                        i12 = 41;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 42:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, iVar.V);
                        i12 = 42;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 43:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, kVar.f3945c);
                        i13 = 43;
                        gVar.a(i13, dimension);
                        break;
                    case 44:
                        i22 = i22;
                        kVar = kVar;
                        gVar.d(44, true);
                        gVar.a(44, typedArrayObtainStyledAttributes.getDimension(index, lVar.f3960m));
                        break;
                    case 45:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, lVar.f3949b);
                        i13 = 45;
                        gVar.a(i13, dimension);
                        break;
                    case 46:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, lVar.f3950c);
                        i13 = 46;
                        gVar.a(i13, dimension);
                        break;
                    case 47:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, lVar.f3951d);
                        i13 = 47;
                        gVar.a(i13, dimension);
                        break;
                    case 48:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, lVar.f3952e);
                        i13 = 48;
                        gVar.a(i13, dimension);
                        break;
                    case 49:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, lVar.f3953f);
                        i13 = 49;
                        gVar.a(i13, dimension);
                        break;
                    case 50:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, lVar.f3954g);
                        i13 = 50;
                        gVar.a(i13, dimension);
                        break;
                    case 51:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, lVar.f3956i);
                        i13 = 51;
                        gVar.a(i13, dimension);
                        break;
                    case 52:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, lVar.f3957j);
                        i13 = 52;
                        gVar.a(i13, dimension);
                        break;
                    case 53:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, lVar.f3958k);
                        i13 = 53;
                        gVar.a(i13, dimension);
                        break;
                    case 54:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, iVar.W);
                        i12 = 54;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 55:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, iVar.X);
                        i12 = 55;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 56:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.Y);
                        i12 = 56;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 57:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.Z);
                        i12 = 57;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 58:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.f3895a0);
                        i12 = 58;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 59:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.f3897b0);
                        i12 = 59;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 60:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, lVar.f3948a);
                        i13 = 60;
                        gVar.a(i13, dimension);
                        break;
                    case 62:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.z);
                        i12 = 62;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 63:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, iVar.A);
                        i13 = 63;
                        gVar.a(i13, dimension);
                        break;
                    case 64:
                        kVar = kVar;
                        dimensionPixelOffset = f(typedArrayObtainStyledAttributes, index, jVar.f3934a);
                        i12 = 64;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 65:
                        i22 = i22;
                        kVar = kVar;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            string = typedArrayObtainStyledAttributes.getString(index);
                            i14 = 65;
                        } else {
                            i14 = 65;
                            string = strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        gVar.c(i14, string);
                        break;
                    case 66:
                        i22 = i22;
                        kVar = kVar;
                        gVar.b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, jVar.f3938e);
                        i13 = 67;
                        gVar.a(i13, dimension);
                        break;
                    case 68:
                        kVar = kVar;
                        dimension = typedArrayObtainStyledAttributes.getFloat(index, kVar.f3946d);
                        i13 = 68;
                        gVar.a(i13, dimension);
                        break;
                    case 69:
                        f9 = 1.0f;
                        i15 = 69;
                        gVar.a(i15, typedArrayObtainStyledAttributes.getFloat(index, f9));
                        break;
                    case 70:
                        i15 = 70;
                        f9 = 1.0f;
                        gVar.a(i15, typedArrayObtainStyledAttributes.getFloat(index, f9));
                        break;
                    case 71:
                        i22 = i22;
                        kVar = kVar;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, iVar.f3903e0);
                        i12 = 72;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 73:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.f3905f0);
                        i12 = 73;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 74:
                        i16 = 74;
                        gVar.c(i16, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        i22 = i22;
                        kVar = kVar;
                        gVar.d(75, typedArrayObtainStyledAttributes.getBoolean(index, iVar.f3919m0));
                        break;
                    case 76:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, jVar.f3936c);
                        i12 = 76;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 77:
                        i16 = 77;
                        gVar.c(i16, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        kVar = kVar;
                        dimensionPixelOffset = typedArrayObtainStyledAttributes.getInt(index, kVar.f3944b);
                        i12 = 78;
                        gVar.b(i12, dimensionPixelOffset);
                        break;
                    case 79:
                        f10 = typedArrayObtainStyledAttributes.getFloat(index, jVar.f3937d);
                        i17 = 79;
                        gVar.a(i17, f10);
                        kVar = kVar;
                        break;
                    case 80:
                        z8 = typedArrayObtainStyledAttributes.getBoolean(index, iVar.f3915k0);
                        i18 = 80;
                        gVar.d(i18, z8);
                        kVar = kVar;
                        break;
                    case 81:
                        z8 = typedArrayObtainStyledAttributes.getBoolean(index, iVar.f3917l0);
                        i18 = 81;
                        gVar.d(i18, z8);
                        kVar = kVar;
                        break;
                    case 82:
                        i22 = i22;
                        kVar = kVar;
                        integer = typedArrayObtainStyledAttributes.getInteger(index, jVar.f3935b);
                        i19 = 82;
                        gVar.b(i19, integer);
                        kVar = kVar;
                        break;
                    case 83:
                        i22 = i22;
                        kVar = kVar;
                        integer = f(typedArrayObtainStyledAttributes, index, lVar.f3955h);
                        i19 = 83;
                        gVar.b(i19, integer);
                        kVar = kVar;
                        break;
                    case 84:
                        i22 = i22;
                        kVar = kVar;
                        integer = typedArrayObtainStyledAttributes.getInteger(index, jVar.f3940g);
                        i19 = 84;
                        gVar.b(i19, integer);
                        kVar = kVar;
                        break;
                    case 85:
                        f10 = typedArrayObtainStyledAttributes.getFloat(index, jVar.f3939f);
                        i17 = 85;
                        gVar.a(i17, f10);
                        kVar = kVar;
                        break;
                    case 86:
                        i22 = i22;
                        kVar = kVar;
                        int i25 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i25 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            jVar.f3942i = resourceId;
                            gVar.b(89, resourceId);
                            if (jVar.f3942i != -1) {
                                integer = -2;
                                i19 = 88;
                                gVar.b(i19, integer);
                            }
                        } else {
                            if (i25 == 3) {
                                String string3 = typedArrayObtainStyledAttributes.getString(index);
                                jVar.f3941h = string3;
                                gVar.c(90, string3);
                                if (jVar.f3941h.indexOf("/") > 0) {
                                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                    jVar.f3942i = resourceId2;
                                    gVar.b(89, resourceId2);
                                    gVar.b(88, -2);
                                } else {
                                    integer2 = -1;
                                    i20 = 88;
                                }
                            } else {
                                i20 = 88;
                                integer2 = typedArrayObtainStyledAttributes.getInteger(index, jVar.f3942i);
                            }
                            gVar.b(i20, integer2);
                        }
                        kVar = kVar;
                        break;
                    case 87:
                        String hexString2 = Integer.toHexString(index);
                        int i26 = sparseIntArray.get(index);
                        StringBuilder sb3 = new StringBuilder(String.valueOf(hexString2).length() + 33);
                        sb3.append("unused attribute 0x");
                        sb3.append(hexString2);
                        sb3.append("   ");
                        sb3.append(i26);
                        string2 = sb3.toString();
                        Log.w("ConstraintSet", string2);
                        kVar = kVar;
                        break;
                    case 93:
                        i22 = i22;
                        kVar = kVar;
                        integer = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.K);
                        i19 = 93;
                        gVar.b(i19, integer);
                        kVar = kVar;
                        break;
                    case 94:
                        i22 = i22;
                        kVar = kVar;
                        integer = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, iVar.R);
                        i19 = 94;
                        gVar.b(i19, integer);
                        kVar = kVar;
                        break;
                    case 95:
                        i21 = 0;
                        g(gVar, typedArrayObtainStyledAttributes, index, i21);
                        kVar = kVar;
                        break;
                    case 96:
                        i21 = 1;
                        g(gVar, typedArrayObtainStyledAttributes, index, i21);
                        kVar = kVar;
                        break;
                    case 97:
                        i22 = i22;
                        kVar = kVar;
                        integer = typedArrayObtainStyledAttributes.getInt(index, iVar.f3921n0);
                        i19 = 97;
                        gVar.b(i19, integer);
                        kVar = kVar;
                        break;
                    case 98:
                        i22 = i22;
                        kVar = kVar;
                        int i27 = c2.a.K;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            hVar.f3887a = typedArrayObtainStyledAttributes.getResourceId(index, hVar.f3887a);
                        }
                        kVar = kVar;
                        break;
                }
                indexCount = i23;
                kVar = kVar;
                i22++;
            }
        } else {
            String str2 = "CURRENTLY UNSUPPORTED";
            int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount();
            int i28 = 0;
            while (i28 < indexCount2) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i28);
                if (index2 != 1 && 23 != index2) {
                    if (24 != index2) {
                        jVar.getClass();
                        iVar.getClass();
                        kVar.getClass();
                        lVar.getClass();
                    }
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3922o = f(typedArrayObtainStyledAttributes, index2, iVar.f3922o);
                        break;
                    case 2:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.H);
                        break;
                    case 3:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3920n = f(typedArrayObtainStyledAttributes, index2, iVar.f3920n);
                        break;
                    case 4:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3918m = f(typedArrayObtainStyledAttributes, index2, iVar.f3918m);
                        break;
                    case 5:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3931x = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 6:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, iVar.B);
                        break;
                    case 7:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, iVar.C);
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.I);
                        break;
                    case 9:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3928u = f(typedArrayObtainStyledAttributes, index2, iVar.f3928u);
                        break;
                    case 10:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3927t = f(typedArrayObtainStyledAttributes, index2, iVar.f3927t);
                        break;
                    case 11:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.O);
                        break;
                    case 12:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.P);
                        break;
                    case 13:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.L);
                        break;
                    case 14:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.N);
                        break;
                    case 15:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.Q);
                        break;
                    case 16:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.M);
                        break;
                    case 17:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3900d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, iVar.f3900d);
                        break;
                    case 18:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3902e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, iVar.f3902e);
                        break;
                    case 19:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3904f = typedArrayObtainStyledAttributes.getFloat(index2, iVar.f3904f);
                        break;
                    case 20:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3929v = typedArrayObtainStyledAttributes.getFloat(index2, iVar.f3929v);
                        break;
                    case 21:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3898c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, iVar.f3898c);
                        break;
                    case 22:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        kVar.f3943a = iArr[typedArrayObtainStyledAttributes.getInt(index2, kVar.f3943a)];
                        break;
                    case 23:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3896b = typedArrayObtainStyledAttributes.getLayoutDimension(index2, iVar.f3896b);
                        break;
                    case 24:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.E);
                        break;
                    case 25:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3906g = f(typedArrayObtainStyledAttributes, index2, iVar.f3906g);
                        break;
                    case 26:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3908h = f(typedArrayObtainStyledAttributes, index2, iVar.f3908h);
                        break;
                    case 27:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.D = typedArrayObtainStyledAttributes.getInt(index2, iVar.D);
                        break;
                    case 28:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.F);
                        break;
                    case 29:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3910i = f(typedArrayObtainStyledAttributes, index2, iVar.f3910i);
                        break;
                    case 30:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3912j = f(typedArrayObtainStyledAttributes, index2, iVar.f3912j);
                        break;
                    case 31:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.J);
                        break;
                    case 32:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3925r = f(typedArrayObtainStyledAttributes, index2, iVar.f3925r);
                        break;
                    case 33:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3926s = f(typedArrayObtainStyledAttributes, index2, iVar.f3926s);
                        break;
                    case 34:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.G);
                        break;
                    case 35:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3916l = f(typedArrayObtainStyledAttributes, index2, iVar.f3916l);
                        break;
                    case 36:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3914k = f(typedArrayObtainStyledAttributes, index2, iVar.f3914k);
                        break;
                    case 37:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3930w = typedArrayObtainStyledAttributes.getFloat(index2, iVar.f3930w);
                        break;
                    case 38:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        hVar.f3887a = typedArrayObtainStyledAttributes.getResourceId(index2, hVar.f3887a);
                        break;
                    case 39:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.T = typedArrayObtainStyledAttributes.getFloat(index2, iVar.T);
                        break;
                    case 40:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.S = typedArrayObtainStyledAttributes.getFloat(index2, iVar.S);
                        break;
                    case 41:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.U = typedArrayObtainStyledAttributes.getInt(index2, iVar.U);
                        break;
                    case 42:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.V = typedArrayObtainStyledAttributes.getInt(index2, iVar.V);
                        break;
                    case 43:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        kVar.f3945c = typedArrayObtainStyledAttributes.getFloat(index2, kVar.f3945c);
                        break;
                    case 44:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        lVar.f3959l = true;
                        lVar.f3960m = typedArrayObtainStyledAttributes.getDimension(index2, lVar.f3960m);
                        break;
                    case 45:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        lVar.f3949b = typedArrayObtainStyledAttributes.getFloat(index2, lVar.f3949b);
                        break;
                    case 46:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        lVar.f3950c = typedArrayObtainStyledAttributes.getFloat(index2, lVar.f3950c);
                        break;
                    case 47:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        lVar.f3951d = typedArrayObtainStyledAttributes.getFloat(index2, lVar.f3951d);
                        break;
                    case 48:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        lVar.f3952e = typedArrayObtainStyledAttributes.getFloat(index2, lVar.f3952e);
                        break;
                    case 49:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        lVar.f3953f = typedArrayObtainStyledAttributes.getDimension(index2, lVar.f3953f);
                        break;
                    case 50:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        lVar.f3954g = typedArrayObtainStyledAttributes.getDimension(index2, lVar.f3954g);
                        break;
                    case 51:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        lVar.f3956i = typedArrayObtainStyledAttributes.getDimension(index2, lVar.f3956i);
                        break;
                    case 52:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        lVar.f3957j = typedArrayObtainStyledAttributes.getDimension(index2, lVar.f3957j);
                        break;
                    case 53:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        lVar.f3958k = typedArrayObtainStyledAttributes.getDimension(index2, lVar.f3958k);
                        break;
                    case 54:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.W = typedArrayObtainStyledAttributes.getInt(index2, iVar.W);
                        break;
                    case 55:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.X = typedArrayObtainStyledAttributes.getInt(index2, iVar.X);
                        break;
                    case 56:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.Y);
                        break;
                    case 57:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.Z);
                        break;
                    case 58:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3895a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.f3895a0);
                        break;
                    case 59:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3897b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.f3897b0);
                        break;
                    case 60:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        lVar.f3948a = typedArrayObtainStyledAttributes.getFloat(index2, lVar.f3948a);
                        break;
                    case 61:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3932y = f(typedArrayObtainStyledAttributes, index2, iVar.f3932y);
                        break;
                    case 62:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.z);
                        break;
                    case 63:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.A = typedArrayObtainStyledAttributes.getFloat(index2, iVar.A);
                        break;
                    case 64:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        jVar.f3934a = f(typedArrayObtainStyledAttributes, index2, jVar.f3934a);
                        break;
                    case 65:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type != 3) {
                            String str3 = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                            jVar.getClass();
                        } else {
                            typedArrayObtainStyledAttributes.getString(index2);
                            jVar.getClass();
                        }
                        break;
                    case 66:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        jVar.getClass();
                        break;
                    case 67:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        jVar.f3938e = typedArrayObtainStyledAttributes.getFloat(index2, jVar.f3938e);
                        break;
                    case 68:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        kVar.f3946d = typedArrayObtainStyledAttributes.getFloat(index2, kVar.f3946d);
                        break;
                    case 69:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3899c0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 70:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        iVar.f3901d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 71:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        str = str2;
                        Log.e("ConstraintSet", str);
                        break;
                    case 72:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        iVar.f3903e0 = typedArrayObtainStyledAttributes.getInt(index2, iVar.f3903e0);
                        str = str2;
                        break;
                    case 73:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        iVar.f3905f0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.f3905f0);
                        str = str2;
                        break;
                    case 74:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        iVar.f3911i0 = typedArrayObtainStyledAttributes.getString(index2);
                        str = str2;
                        break;
                    case 75:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        iVar.f3919m0 = typedArrayObtainStyledAttributes.getBoolean(index2, iVar.f3919m0);
                        str = str2;
                        break;
                    case 76:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        jVar.f3936c = typedArrayObtainStyledAttributes.getInt(index2, jVar.f3936c);
                        str = str2;
                        break;
                    case 77:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        iVar.f3913j0 = typedArrayObtainStyledAttributes.getString(index2);
                        str = str2;
                        break;
                    case 78:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        kVar.f3944b = typedArrayObtainStyledAttributes.getInt(index2, kVar.f3944b);
                        str = str2;
                        break;
                    case 79:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        jVar.f3937d = typedArrayObtainStyledAttributes.getFloat(index2, jVar.f3937d);
                        str = str2;
                        break;
                    case 80:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        iVar.f3915k0 = typedArrayObtainStyledAttributes.getBoolean(index2, iVar.f3915k0);
                        str = str2;
                        break;
                    case 81:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        iVar.f3917l0 = typedArrayObtainStyledAttributes.getBoolean(index2, iVar.f3917l0);
                        str = str2;
                        break;
                    case 82:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        jVar.f3935b = typedArrayObtainStyledAttributes.getInteger(index2, jVar.f3935b);
                        str = str2;
                        break;
                    case 83:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        lVar.f3955h = f(typedArrayObtainStyledAttributes, index2, lVar.f3955h);
                        str = str2;
                        break;
                    case 84:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        jVar.f3940g = typedArrayObtainStyledAttributes.getInteger(index2, jVar.f3940g);
                        str = str2;
                        break;
                    case 85:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        jVar.f3939f = typedArrayObtainStyledAttributes.getFloat(index2, jVar.f3939f);
                        str = str2;
                        break;
                    case 86:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        int i29 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i29 != 1) {
                            i9 = -1;
                            if (i29 == 3) {
                                String string4 = typedArrayObtainStyledAttributes.getString(index2);
                                jVar.f3941h = string4;
                                if (string4.indexOf("/") > 0) {
                                }
                            } else {
                                typedArrayObtainStyledAttributes.getInteger(index2, jVar.f3942i);
                            }
                            str = str2;
                        } else {
                            i9 = -1;
                        }
                        jVar.f3942i = typedArrayObtainStyledAttributes.getResourceId(index2, i9);
                        str = str2;
                        break;
                    case 87:
                        String hexString3 = Integer.toHexString(index2);
                        i10 = sparseIntArray.get(index2);
                        sb = new StringBuilder(String.valueOf(hexString3).length() + 33);
                        sb.append("unused attribute 0x");
                        sb.append(hexString3);
                        sb.append("   ");
                        sb.append(i10);
                        Log.w("ConstraintSet", sb.toString());
                        str = str2;
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        String hexString4 = Integer.toHexString(index2);
                        i10 = sparseIntArray.get(index2);
                        sb = new StringBuilder(String.valueOf(hexString4).length() + 34);
                        sb.append("Unknown attribute 0x");
                        sb.append(hexString4);
                        sb.append("   ");
                        sb.append(i10);
                        Log.w("ConstraintSet", sb.toString());
                        str = str2;
                        break;
                    case 91:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        iVar.f3923p = f(typedArrayObtainStyledAttributes, index2, iVar.f3923p);
                        str = str2;
                        break;
                    case 92:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        iVar.f3924q = f(typedArrayObtainStyledAttributes, index2, iVar.f3924q);
                        str = str2;
                        break;
                    case 93:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        iVar.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.K);
                        str = str2;
                        break;
                    case 94:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        iVar.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, iVar.R);
                        str = str2;
                        break;
                    case 95:
                        i11 = 0;
                        g(iVar, typedArrayObtainStyledAttributes, index2, i11);
                        str = str2;
                        break;
                    case 96:
                        i11 = 1;
                        g(iVar, typedArrayObtainStyledAttributes, index2, i11);
                        str = str2;
                        break;
                    case 97:
                        indexCount2 = indexCount2;
                        i28 = i28;
                        iVar.f3921n0 = typedArrayObtainStyledAttributes.getInt(index2, iVar.f3921n0);
                        str = str2;
                        break;
                }
                str2 = str;
                i28++;
                indexCount2 = indexCount2;
            }
            if (iVar.f3911i0 != null) {
                iVar.f3909h0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return hVar;
    }

    public static int f(TypedArray typedArray, int i9, int i10) {
        int resourceId = typedArray.getResourceId(i9, i10);
        return resourceId == -1 ? typedArray.getInt(i9, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    public static void g(Object obj, TypedArray typedArray, int i9, int i10) {
        int i11;
        int i12;
        int dimensionPixelSize;
        g gVar;
        int i13;
        i iVar;
        d dVar;
        if (obj == null) {
            return;
        }
        int i14 = typedArray.peekValue(i9).type;
        boolean z = true;
        int i15 = 0;
        if (i14 != 3) {
            if (i14 != 5) {
                dimensionPixelSize = typedArray.getInt(i9, 0);
                if (dimensionPixelSize != -4) {
                    if (dimensionPixelSize != -3 && (dimensionPixelSize == -2 || dimensionPixelSize == -1)) {
                    }
                    z = false;
                } else {
                    i15 = -2;
                }
                if (obj instanceof d) {
                    dVar = (d) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) dVar).width = i15;
                        dVar.V = z;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) dVar).height = i15;
                        dVar.W = z;
                        return;
                    }
                }
                if (obj instanceof i) {
                    iVar = (i) obj;
                    if (i10 == 0) {
                        iVar.f3896b = i15;
                        iVar.f3915k0 = z;
                        return;
                    } else {
                        iVar.f3898c = i15;
                        iVar.f3917l0 = z;
                        return;
                    }
                }
                if (obj instanceof g) {
                    gVar = (g) obj;
                    if (i10 == 0) {
                        gVar.b(23, i15);
                        i13 = 80;
                    } else {
                        gVar.b(21, i15);
                        i13 = 81;
                    }
                    gVar.d(i13, z);
                    return;
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i9, 0);
            i15 = dimensionPixelSize;
            z = false;
            if (obj instanceof d) {
                dVar = (d) obj;
                if (i10 == 0) {
                    ((ViewGroup.MarginLayoutParams) dVar).width = i15;
                    dVar.V = z;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) dVar).height = i15;
                    dVar.W = z;
                    return;
                }
            }
            if (obj instanceof i) {
                iVar = (i) obj;
                if (i10 == 0) {
                    iVar.f3896b = i15;
                    iVar.f3915k0 = z;
                    return;
                } else {
                    iVar.f3898c = i15;
                    iVar.f3917l0 = z;
                    return;
                }
            }
            if (obj instanceof g) {
                gVar = (g) obj;
                if (i10 == 0) {
                    gVar.b(23, i15);
                    i13 = 80;
                } else {
                    gVar.b(21, i15);
                    i13 = 81;
                }
                gVar.d(i13, z);
                return;
            }
            return;
        }
        String string = typedArray.getString(i9);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof d) {
                    d dVar2 = (d) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) dVar2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) dVar2).height = 0;
                    }
                    h(dVar2, strTrim2);
                    return;
                }
                if (obj instanceof i) {
                    ((i) obj).f3931x = strTrim2;
                    return;
                } else {
                    if (obj instanceof g) {
                        ((g) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f9 = Float.parseFloat(strTrim2);
                    if (obj instanceof d) {
                        d dVar3 = (d) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) dVar3).width = 0;
                            dVar3.G = f9;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) dVar3).height = 0;
                            dVar3.H = f9;
                            return;
                        }
                    }
                    if (obj instanceof i) {
                        i iVar2 = (i) obj;
                        if (i10 == 0) {
                            iVar2.f3896b = 0;
                            iVar2.T = f9;
                            return;
                        } else {
                            iVar2.f3898c = 0;
                            iVar2.S = f9;
                            return;
                        }
                    }
                    if (obj instanceof g) {
                        g gVar2 = (g) obj;
                        if (i10 == 0) {
                            gVar2.b(23, 0);
                            i12 = 39;
                        } else {
                            gVar2.b(21, 0);
                            i12 = 40;
                        }
                        gVar2.a(i12, f9);
                        return;
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof d) {
                        d dVar4 = (d) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) dVar4).width = 0;
                            dVar4.Q = fMax;
                            dVar4.K = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) dVar4).height = 0;
                            dVar4.R = fMax;
                            dVar4.L = 2;
                            return;
                        }
                    }
                    if (obj instanceof i) {
                        i iVar3 = (i) obj;
                        if (i10 == 0) {
                            iVar3.f3896b = 0;
                            iVar3.f3899c0 = fMax;
                            iVar3.W = 2;
                            return;
                        } else {
                            iVar3.f3898c = 0;
                            iVar3.f3901d0 = fMax;
                            iVar3.X = 2;
                            return;
                        }
                    }
                    if (obj instanceof g) {
                        g gVar3 = (g) obj;
                        if (i10 == 0) {
                            gVar3.b(23, 0);
                            i11 = 54;
                        } else {
                            gVar3.b(21, 0);
                            i11 = 55;
                        }
                        gVar3.b(i11, 2);
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void h(d dVar, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i9 = 0;
            int i10 = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase("W")) {
                    i9 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                }
                i10 = i9;
                i9 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i9);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i9, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f9 = Float.parseFloat(strSubstring3);
                        float f10 = Float.parseFloat(strSubstring4);
                        if (f9 > 0.0f && f10 > 0.0f) {
                            if (i10 == 1) {
                                Math.abs(f10 / f9);
                            } else {
                                Math.abs(f9 / f10);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        dVar.F = str;
    }

    public final void a(ConstraintLayout constraintLayout) {
        ViewGroup viewGroup;
        String resourceEntryName;
        int i9;
        HashMap map;
        String strConcat;
        int i10;
        String name;
        StringBuilder sb;
        m mVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = mVar.f3966c;
        HashSet<Integer> hashSet = new HashSet(map2.keySet());
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = constraintLayout.getChildAt(i11);
            int id = childAt.getId();
            if (!map2.containsKey(Integer.valueOf(id))) {
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = "UNKNOWN";
                }
                String strValueOf = String.valueOf(resourceEntryName);
                Log.w("ConstraintSet", strValueOf.length() != 0 ? "id unknown ".concat(strValueOf) : new String("id unknown "));
            } else {
                if (mVar.f3965b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (map2.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        h hVar = (h) map2.get(Integer.valueOf(id));
                        if (hVar != null) {
                            if (childAt instanceof Barrier) {
                                i iVar = hVar.f3890d;
                                iVar.f3907g0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(iVar.f3903e0);
                                barrier.setMargin(iVar.f3905f0);
                                barrier.setAllowsGoneWidget(iVar.f3919m0);
                                int[] iArr = iVar.f3909h0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = iVar.f3911i0;
                                    if (str != null) {
                                        int[] iArrC = c(barrier, str);
                                        iVar.f3909h0 = iArrC;
                                        barrier.setReferencedIds(iArrC);
                                    }
                                }
                            }
                            d dVar = (d) childAt.getLayoutParams();
                            dVar.a();
                            hVar.a(dVar);
                            HashMap map3 = hVar.f3892f;
                            Class<?> cls = childAt.getClass();
                            for (String str2 : map3.keySet()) {
                                a aVar = (a) map3.get(str2);
                                if (aVar.f3813a) {
                                    map = map3;
                                    strConcat = str2;
                                } else {
                                    String strValueOf2 = String.valueOf(str2);
                                    map = map3;
                                    strConcat = strValueOf2.length() != 0 ? "set".concat(strValueOf2) : new String("set");
                                }
                                try {
                                    switch (q.i.e(aVar.f3814b)) {
                                        case 0:
                                            i10 = childCount;
                                            Class<?>[] clsArr = new Class[1];
                                            try {
                                                clsArr[0] = Integer.TYPE;
                                                cls.getMethod(strConcat, clsArr).invoke(childAt, Integer.valueOf(aVar.f3815c));
                                            } catch (IllegalAccessException e9) {
                                                e = e9;
                                                name = cls.getName();
                                                sb = new StringBuilder(name.length() + String.valueOf(str2).length() + 34);
                                                sb.append(" Custom Attribute \"");
                                                sb.append(str2);
                                                sb.append("\" not found on ");
                                                sb.append(name);
                                                Log.e("TransitionLayout", sb.toString());
                                                e.printStackTrace();
                                            } catch (NoSuchMethodException e10) {
                                                e = e10;
                                                Log.e("TransitionLayout", e.getMessage());
                                                String name2 = cls.getName();
                                                StringBuilder sb2 = new StringBuilder(name2.length() + String.valueOf(str2).length() + 34);
                                                sb2.append(" Custom Attribute \"");
                                                sb2.append(str2);
                                                sb2.append("\" not found on ");
                                                sb2.append(name2);
                                                Log.e("TransitionLayout", sb2.toString());
                                                String name3 = cls.getName();
                                                StringBuilder sb3 = new StringBuilder(String.valueOf(strConcat).length() + name3.length() + 20);
                                                sb3.append(name3);
                                                sb3.append(" must have a method ");
                                                sb3.append(strConcat);
                                                Log.e("TransitionLayout", sb3.toString());
                                            } catch (InvocationTargetException e11) {
                                                e = e11;
                                                name = cls.getName();
                                                sb = new StringBuilder(name.length() + String.valueOf(str2).length() + 34);
                                                sb.append(" Custom Attribute \"");
                                                sb.append(str2);
                                                sb.append("\" not found on ");
                                                sb.append(name);
                                                Log.e("TransitionLayout", sb.toString());
                                                e.printStackTrace();
                                            }
                                            break;
                                        case 1:
                                            i10 = childCount;
                                            cls.getMethod(strConcat, Float.TYPE).invoke(childAt, Float.valueOf(aVar.f3816d));
                                            break;
                                        case 2:
                                            i10 = childCount;
                                            cls.getMethod(strConcat, Integer.TYPE).invoke(childAt, Integer.valueOf(aVar.f3819g));
                                            break;
                                        case 3:
                                            i10 = childCount;
                                            Method method = cls.getMethod(strConcat, Drawable.class);
                                            ColorDrawable colorDrawable = new ColorDrawable();
                                            colorDrawable.setColor(aVar.f3819g);
                                            method.invoke(childAt, colorDrawable);
                                            break;
                                        case 4:
                                            i10 = childCount;
                                            cls.getMethod(strConcat, CharSequence.class).invoke(childAt, aVar.f3817e);
                                            break;
                                        case 5:
                                            i10 = childCount;
                                            cls.getMethod(strConcat, Boolean.TYPE).invoke(childAt, Boolean.valueOf(aVar.f3818f));
                                            break;
                                        case 6:
                                            i10 = childCount;
                                            cls.getMethod(strConcat, Float.TYPE).invoke(childAt, Float.valueOf(aVar.f3816d));
                                            break;
                                        case 7:
                                            i10 = childCount;
                                            try {
                                                cls.getMethod(strConcat, Integer.TYPE).invoke(childAt, Integer.valueOf(aVar.f3815c));
                                            } catch (IllegalAccessException e12) {
                                                e = e12;
                                                name = cls.getName();
                                                sb = new StringBuilder(name.length() + String.valueOf(str2).length() + 34);
                                                sb.append(" Custom Attribute \"");
                                                sb.append(str2);
                                                sb.append("\" not found on ");
                                                sb.append(name);
                                                Log.e("TransitionLayout", sb.toString());
                                                e.printStackTrace();
                                            } catch (NoSuchMethodException e13) {
                                                e = e13;
                                                Log.e("TransitionLayout", e.getMessage());
                                                String name4 = cls.getName();
                                                StringBuilder sb4 = new StringBuilder(name4.length() + String.valueOf(str2).length() + 34);
                                                sb4.append(" Custom Attribute \"");
                                                sb4.append(str2);
                                                sb4.append("\" not found on ");
                                                sb4.append(name4);
                                                Log.e("TransitionLayout", sb4.toString());
                                                String name5 = cls.getName();
                                                StringBuilder sb5 = new StringBuilder(String.valueOf(strConcat).length() + name5.length() + 20);
                                                sb5.append(name5);
                                                sb5.append(" must have a method ");
                                                sb5.append(strConcat);
                                                Log.e("TransitionLayout", sb5.toString());
                                            } catch (InvocationTargetException e14) {
                                                e = e14;
                                                name = cls.getName();
                                                sb = new StringBuilder(name.length() + String.valueOf(str2).length() + 34);
                                                sb.append(" Custom Attribute \"");
                                                sb.append(str2);
                                                sb.append("\" not found on ");
                                                sb.append(name);
                                                Log.e("TransitionLayout", sb.toString());
                                                e.printStackTrace();
                                            }
                                            break;
                                        default:
                                            i10 = childCount;
                                            break;
                                    }
                                } catch (IllegalAccessException e15) {
                                    e = e15;
                                    i10 = childCount;
                                } catch (NoSuchMethodException e16) {
                                    e = e16;
                                    i10 = childCount;
                                } catch (InvocationTargetException e17) {
                                    e = e17;
                                    i10 = childCount;
                                }
                                childCount = i10;
                                map3 = map;
                            }
                            i9 = childCount;
                            childAt.setLayoutParams(dVar);
                            k kVar = hVar.f3888b;
                            if (kVar.f3944b == 0) {
                                childAt.setVisibility(kVar.f3943a);
                            }
                            childAt.setAlpha(kVar.f3945c);
                            l lVar = hVar.f3891e;
                            childAt.setRotation(lVar.f3948a);
                            childAt.setRotationX(lVar.f3949b);
                            childAt.setRotationY(lVar.f3950c);
                            childAt.setScaleX(lVar.f3951d);
                            childAt.setScaleY(lVar.f3952e);
                            if (lVar.f3955h != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(lVar.f3955h);
                                if (viewFindViewById != null) {
                                    float bottom = (viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f;
                                    float right = (viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left = right - childAt.getLeft();
                                        float top = bottom - childAt.getTop();
                                        childAt.setPivotX(left);
                                        childAt.setPivotY(top);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(lVar.f3953f)) {
                                    childAt.setPivotX(lVar.f3953f);
                                }
                                if (!Float.isNaN(lVar.f3954g)) {
                                    childAt.setPivotY(lVar.f3954g);
                                }
                            }
                            childAt.setTranslationX(lVar.f3956i);
                            childAt.setTranslationY(lVar.f3957j);
                            childAt.setTranslationZ(lVar.f3958k);
                            if (lVar.f3959l) {
                                childAt.setElevation(lVar.f3960m);
                            }
                        }
                    } else {
                        i9 = childCount;
                        StringBuilder sb6 = new StringBuilder(43);
                        sb6.append("WARNING NO CONSTRAINTS for view ");
                        sb6.append(id);
                        Log.v("ConstraintSet", sb6.toString());
                    }
                }
                i11++;
                mVar = this;
                childCount = i9;
            }
            i9 = childCount;
            i11++;
            mVar = this;
            childCount = i9;
        }
        int i12 = childCount;
        for (Integer num : hashSet) {
            h hVar2 = (h) map2.get(num);
            if (hVar2 != null) {
                i iVar2 = hVar2.f3890d;
                if (iVar2.f3907g0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = iVar2.f3909h0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str3 = iVar2.f3911i0;
                        if (str3 != null) {
                            int[] iArrC2 = c(barrier2, str3);
                            iVar2.f3909h0 = iArrC2;
                            barrier2.setReferencedIds(iArrC2);
                        }
                    }
                    barrier2.setType(iVar2.f3903e0);
                    barrier2.setMargin(iVar2.f3905f0);
                    q qVar = ConstraintLayout.J;
                    d dVar2 = new d(-2, -2);
                    barrier2.i();
                    hVar2.a(dVar2);
                    viewGroup = constraintLayout;
                    viewGroup.addView(barrier2, dVar2);
                } else {
                    viewGroup = constraintLayout;
                }
                if (iVar2.f3894a) {
                    Guideline guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    q qVar2 = ConstraintLayout.J;
                    d dVar3 = new d(-2, -2);
                    hVar2.a(dVar3);
                    viewGroup.addView(guideline, dVar3);
                }
            }
        }
        for (int i13 = 0; i13 < i12; i13++) {
            View childAt2 = constraintLayout.getChildAt(i13);
            if (childAt2 instanceof b) {
                ((b) childAt2).e(constraintLayout);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i9;
        m mVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map = mVar.f3966c;
        map.clear();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = constraintLayout.getChildAt(i10);
            d dVar = (d) childAt.getLayoutParams();
            int id = childAt.getId();
            if (mVar.f3965b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new h());
            }
            h hVar = (h) map.get(Integer.valueOf(id));
            if (hVar == null) {
                i9 = childCount;
            } else {
                HashMap map2 = mVar.f3964a;
                HashMap map3 = new HashMap();
                Class<?> cls = childAt.getClass();
                for (String str : map2.keySet()) {
                    a aVar = (a) map2.get(str);
                    try {
                        if (str.equals("BackgroundColor")) {
                            map3.put(str, new a(aVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                            childCount = childCount;
                        } else {
                            try {
                                map3.put(str, new a(aVar, cls.getMethod(str.length() != 0 ? "getMap".concat(str) : new String("getMap"), new Class[0]).invoke(childAt, new Object[0])));
                            } catch (IllegalAccessException e9) {
                                e = e9;
                                e.printStackTrace();
                            } catch (NoSuchMethodException e10) {
                                e = e10;
                                e.printStackTrace();
                            } catch (InvocationTargetException e11) {
                                e = e11;
                                e.printStackTrace();
                            }
                        }
                    } catch (IllegalAccessException e12) {
                        e = e12;
                        childCount = childCount;
                        e.printStackTrace();
                        childCount = childCount;
                    } catch (NoSuchMethodException e13) {
                        e = e13;
                        childCount = childCount;
                        e.printStackTrace();
                        childCount = childCount;
                    } catch (InvocationTargetException e14) {
                        e = e14;
                        childCount = childCount;
                        e.printStackTrace();
                        childCount = childCount;
                    }
                    childCount = childCount;
                }
                i9 = childCount;
                hVar.f3892f = map3;
                hVar.f3887a = id;
                int i11 = dVar.f3834d;
                i iVar = hVar.f3890d;
                iVar.f3906g = i11;
                iVar.f3908h = dVar.f3836e;
                iVar.f3910i = dVar.f3838f;
                iVar.f3912j = dVar.f3840g;
                iVar.f3914k = dVar.f3842h;
                iVar.f3916l = dVar.f3844i;
                iVar.f3918m = dVar.f3846j;
                iVar.f3920n = dVar.f3848k;
                iVar.f3922o = dVar.f3850l;
                iVar.f3923p = dVar.f3852m;
                iVar.f3924q = dVar.f3854n;
                iVar.f3925r = dVar.f3860r;
                iVar.f3926s = dVar.f3861s;
                iVar.f3927t = dVar.f3862t;
                iVar.f3928u = dVar.f3863u;
                iVar.f3929v = dVar.D;
                iVar.f3930w = dVar.E;
                iVar.f3931x = dVar.F;
                iVar.f3932y = dVar.f3856o;
                iVar.z = dVar.f3858p;
                iVar.A = dVar.f3859q;
                iVar.B = dVar.S;
                iVar.C = dVar.T;
                iVar.D = dVar.U;
                iVar.f3904f = dVar.f3832c;
                iVar.f3900d = dVar.f3828a;
                iVar.f3902e = dVar.f3830b;
                iVar.f3896b = ((ViewGroup.MarginLayoutParams) dVar).width;
                iVar.f3898c = ((ViewGroup.MarginLayoutParams) dVar).height;
                iVar.E = ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
                iVar.F = ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
                iVar.G = ((ViewGroup.MarginLayoutParams) dVar).topMargin;
                iVar.H = ((ViewGroup.MarginLayoutParams) dVar).bottomMargin;
                iVar.K = dVar.C;
                iVar.S = dVar.H;
                iVar.T = dVar.G;
                iVar.V = dVar.J;
                iVar.U = dVar.I;
                iVar.f3915k0 = dVar.V;
                iVar.f3917l0 = dVar.W;
                iVar.W = dVar.K;
                iVar.X = dVar.L;
                iVar.Y = dVar.O;
                iVar.Z = dVar.P;
                iVar.f3895a0 = dVar.M;
                iVar.f3897b0 = dVar.N;
                iVar.f3899c0 = dVar.Q;
                iVar.f3901d0 = dVar.R;
                iVar.f3913j0 = dVar.X;
                iVar.M = dVar.f3865w;
                iVar.O = dVar.f3867y;
                iVar.L = dVar.f3864v;
                iVar.N = dVar.f3866x;
                iVar.Q = dVar.z;
                iVar.P = dVar.A;
                iVar.R = dVar.B;
                iVar.f3921n0 = dVar.Y;
                iVar.I = dVar.getMarginEnd();
                iVar.J = dVar.getMarginStart();
                int visibility = childAt.getVisibility();
                k kVar = hVar.f3888b;
                kVar.f3943a = visibility;
                kVar.f3945c = childAt.getAlpha();
                float rotation = childAt.getRotation();
                l lVar = hVar.f3891e;
                lVar.f3948a = rotation;
                lVar.f3949b = childAt.getRotationX();
                lVar.f3950c = childAt.getRotationY();
                lVar.f3951d = childAt.getScaleX();
                lVar.f3952e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    lVar.f3953f = pivotX;
                    lVar.f3954g = pivotY;
                }
                lVar.f3956i = childAt.getTranslationX();
                lVar.f3957j = childAt.getTranslationY();
                lVar.f3958k = childAt.getTranslationZ();
                if (lVar.f3959l) {
                    lVar.f3960m = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    iVar.f3919m0 = barrier.getAllowsGoneWidget();
                    iVar.f3909h0 = barrier.getReferencedIds();
                    iVar.f3903e0 = barrier.getType();
                    iVar.f3905f0 = barrier.getMargin();
                }
            }
            i10++;
            mVar = this;
            childCount = i9;
        }
    }

    public final void e(Context context, int i9) {
        XmlResourceParser xml = context.getResources().getXml(i9);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    h hVarD = d(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        hVarD.f3890d.f3894a = true;
                    }
                    this.f3966c.put(Integer.valueOf(hVarD.f3887a), hVarD);
                }
            }
        } catch (IOException e9) {
            e9.printStackTrace();
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }
}
