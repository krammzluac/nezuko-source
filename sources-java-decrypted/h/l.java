package h;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import i.r;
import j.t1;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class l extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f4767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f4768f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f4769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f4770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f4771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4772d;

    static {
        Class[] clsArr = {Context.class};
        f4767e = clsArr;
        f4768f = clsArr;
    }

    public l(Context context) {
        super(context);
        this.f4771c = context;
        Object[] objArr = {context};
        this.f4769a = objArr;
        this.f4770b = objArr;
    }

    public static Object a(Context context) {
        return (!(context instanceof Activity) && (context instanceof ContextWrapper)) ? a(((ContextWrapper) context).getBaseContext()) : context;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i9;
        r rVar;
        ColorStateList colorStateList;
        k kVar = new k(this, menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            i9 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
                break;
            }
            eventType = xmlResourceParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z8 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i9) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z8 && name2.equals(str)) {
                        z8 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        kVar.f4743b = 0;
                        kVar.f4744c = 0;
                        kVar.f4745d = 0;
                        kVar.f4746e = 0;
                        kVar.f4747f = true;
                        kVar.f4748g = true;
                    } else if (name2.equals("item")) {
                        if (!kVar.f4749h) {
                            r rVar2 = kVar.z;
                            if (rVar2 == null || !rVar2.f5129a.hasSubMenu()) {
                                kVar.f4749h = true;
                                kVar.b(kVar.f4742a.add(kVar.f4743b, kVar.f4750i, kVar.f4751j, kVar.f4752k));
                            } else {
                                kVar.f4749h = true;
                                kVar.b(kVar.f4742a.addSubMenu(kVar.f4743b, kVar.f4750i, kVar.f4751j, kVar.f4752k).getItem());
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                }
            } else if (!z8) {
                String name3 = xmlResourceParser.getName();
                boolean zEquals = name3.equals("group");
                l lVar = kVar.E;
                if (zEquals) {
                    TypedArray typedArrayObtainStyledAttributes = lVar.f4771c.obtainStyledAttributes(attributeSet, c.a.f2368p);
                    kVar.f4743b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                    kVar.f4744c = typedArrayObtainStyledAttributes.getInt(3, 0);
                    kVar.f4745d = typedArrayObtainStyledAttributes.getInt(4, 0);
                    kVar.f4746e = typedArrayObtainStyledAttributes.getInt(5, 0);
                    kVar.f4747f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                    kVar.f4748g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    Context context = lVar.f4771c;
                    d.e eVar = new d.e(context, context.obtainStyledAttributes(attributeSet, c.a.f2369q));
                    kVar.f4750i = eVar.s(2, 0);
                    kVar.f4751j = (eVar.q(5, kVar.f4744c) & (-65536)) | (eVar.q(6, kVar.f4745d) & 65535);
                    kVar.f4752k = eVar.u(7);
                    kVar.f4753l = eVar.u(8);
                    kVar.f4754m = eVar.s(0, 0);
                    String strT = eVar.t(9);
                    kVar.f4755n = strT == null ? (char) 0 : strT.charAt(0);
                    kVar.f4756o = eVar.q(16, 4096);
                    String strT2 = eVar.t(10);
                    kVar.f4757p = strT2 == null ? (char) 0 : strT2.charAt(0);
                    kVar.f4758q = eVar.q(20, 4096);
                    kVar.f4759r = eVar.v(11) ? eVar.i(11, false) : kVar.f4746e;
                    kVar.f4760s = eVar.i(3, false);
                    kVar.f4761t = eVar.i(4, kVar.f4747f);
                    kVar.f4762u = eVar.i(1, kVar.f4748g);
                    kVar.f4763v = eVar.q(21, -1);
                    kVar.f4766y = eVar.t(12);
                    kVar.f4764w = eVar.s(13, 0);
                    kVar.f4765x = eVar.t(15);
                    String strT3 = eVar.t(14);
                    boolean z9 = strT3 != null;
                    if (z9 && kVar.f4764w == 0 && kVar.f4765x == null) {
                        rVar = (r) kVar.a(strT3, f4768f, lVar.f4770b);
                    } else {
                        if (z9) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        rVar = null;
                    }
                    kVar.z = rVar;
                    kVar.A = eVar.u(17);
                    kVar.B = eVar.u(22);
                    if (eVar.v(19)) {
                        kVar.D = t1.c(eVar.q(19, -1), kVar.D);
                        colorStateList = null;
                    } else {
                        colorStateList = null;
                        kVar.D = null;
                    }
                    if (eVar.v(18)) {
                        kVar.C = eVar.j(18);
                    } else {
                        kVar.C = colorStateList;
                    }
                    eVar.z();
                    kVar.f4749h = false;
                } else if (name3.equals("menu")) {
                    kVar.f4749h = true;
                    SubMenu subMenuAddSubMenu = kVar.f4742a.addSubMenu(kVar.f4743b, kVar.f4750i, kVar.f4751j, kVar.f4752k);
                    kVar.b(subMenuAddSubMenu.getItem());
                    b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                } else {
                    str = name3;
                    z8 = true;
                }
            }
            eventType = xmlResourceParser.next();
            i9 = 2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i9, Menu menu) {
        if (!(menu instanceof m2.a)) {
            super.inflate(i9, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f4771c.getResources().getLayout(i9);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (IOException e9) {
                    throw new InflateException("Error inflating menu XML", e9);
                }
            } catch (XmlPullParserException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
