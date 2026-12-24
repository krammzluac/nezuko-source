package z3;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class f extends h implements Animatable {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f11009y = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Context f11011u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j.d f11012v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList f11013w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final e.f f11014x = new e.f(this);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f11010t = new d();

    public f(Context context) {
        this.f11011u = context;
    }

    @Override // z3.h, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            l2.b.a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            return l2.b.b(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        d dVar = this.f11010t;
        dVar.f11004a.draw(canvas);
        if (dVar.f11005b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f11016s;
        return drawable != null ? l2.a.a(drawable) : this.f11010t.f11004a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f11010t.getClass();
        return changingConfigurations | 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f11016s;
        return drawable != null ? l2.b.c(drawable) : this.f11010t.f11004a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f11016s == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new e(this.f11016s.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f11016s;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f11010t.f11004a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f11016s;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f11010t.f11004a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f11016s;
        return drawable != null ? drawable.getOpacity() : this.f11010t.f11004a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws Throwable {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f11016s;
        return drawable != null ? l2.a.d(drawable) : this.f11010t.f11004a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f11016s;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f11010t.f11005b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f11016s;
        return drawable != null ? drawable.isStateful() : this.f11010t.f11004a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f11010t.f11004a.setBounds(rect);
        }
    }

    @Override // z3.h, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i9) {
        Drawable drawable = this.f11016s;
        return drawable != null ? drawable.setLevel(i9) : this.f11010t.f11004a.setLevel(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f11016s;
        return drawable != null ? drawable.setState(iArr) : this.f11010t.f11004a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.setAlpha(i9);
        } else {
            this.f11010t.f11004a.setAlpha(i9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            l2.a.e(drawable, z);
        } else {
            this.f11010t.f11004a.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f11010t.f11004a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i9) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            s4.h.l0(drawable, i9);
        } else {
            this.f11010t.f11004a.setTint(i9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            s4.h.m0(drawable, colorStateList);
        } else {
            this.f11010t.f11004a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            s4.h.n0(drawable, mode);
        } else {
            this.f11010t.f11004a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z8) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            return drawable.setVisible(z, z8);
        }
        this.f11010t.f11004a.setVisible(z, z8);
        return super.setVisible(z, z8);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        d dVar = this.f11010t;
        if (dVar.f11005b.isStarted()) {
            return;
        }
        dVar.f11005b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f11010t.f11005b.end();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws Throwable {
        d dVar;
        XmlResourceParser xmlResourceParser;
        Animator animatorK;
        q qVar;
        int next;
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            l2.b.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            dVar = this.f11010t;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayT = s4.h.T(resources, theme, attributeSet, a.f10995e);
                    int resourceId = typedArrayT.getResourceId(0, 0);
                    if (resourceId != 0) {
                        PorterDuff.Mode mode = q.B;
                        if (Build.VERSION.SDK_INT >= 24) {
                            qVar = new q();
                            ThreadLocal threadLocal = j2.p.f5652a;
                            qVar.f11016s = j2.i.a(resources, resourceId, theme);
                            new p(qVar.f11016s.getConstantState());
                        } else {
                            try {
                                XmlResourceParser xml = resources.getXml(resourceId);
                                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                                do {
                                    next = xml.next();
                                    if (next == 2) {
                                        break;
                                    }
                                } while (next != 1);
                                if (next != 2) {
                                    throw new XmlPullParserException("No start tag found");
                                }
                                qVar = new q();
                                qVar.inflate(resources, xml, attributeSetAsAttributeSet, theme);
                            } catch (IOException | XmlPullParserException e9) {
                                Log.e("VectorDrawableCompat", "parser error", e9);
                                qVar = null;
                            }
                        }
                        qVar.f11077x = false;
                        qVar.setCallback(this.f11014x);
                        q qVar2 = dVar.f11004a;
                        if (qVar2 != null) {
                            qVar2.setCallback(null);
                        }
                        dVar.f11004a = qVar;
                    }
                    typedArrayT.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, a.f10996f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f11011u;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        if (Build.VERSION.SDK_INT >= 24) {
                            animatorK = AnimatorInflater.loadAnimator(context, resourceId2);
                        } else {
                            Resources resources2 = context.getResources();
                            Resources.Theme theme2 = context.getTheme();
                            try {
                                try {
                                    XmlResourceParser animation = resources2.getAnimation(resourceId2);
                                    try {
                                        animatorK = q4.a.K(context, resources2, theme2, animation, Xml.asAttributeSet(animation), null, 0);
                                        animation.close();
                                    } catch (IOException e10) {
                                        e = e10;
                                        Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException.initCause(e);
                                        throw notFoundException;
                                    } catch (XmlPullParserException e11) {
                                        e = e11;
                                        Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException2.initCause(e);
                                        throw notFoundException2;
                                    } catch (Throwable th) {
                                        th = th;
                                        xmlResourceParser = animation;
                                        if (xmlResourceParser != 0) {
                                            xmlResourceParser.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    xmlResourceParser = context;
                                }
                            } catch (IOException e12) {
                                e = e12;
                            } catch (XmlPullParserException e13) {
                                e = e13;
                            } catch (Throwable th3) {
                                th = th3;
                                xmlResourceParser = 0;
                            }
                        }
                        animatorK.setTarget(dVar.f11004a.f11073t.f11061b.f11059o.getOrDefault(string, null));
                        if (dVar.f11006c == null) {
                            dVar.f11006c = new ArrayList();
                            dVar.f11007d = new o.b();
                        }
                        dVar.f11006c.add(animatorK);
                        dVar.f11007d.put(animatorK, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (dVar.f11005b == null) {
            dVar.f11005b = new AnimatorSet();
        }
        dVar.f11005b.playTogether(dVar.f11006c);
    }
}
