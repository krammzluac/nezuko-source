package d2;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray f3873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SparseArray f3874b;

    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:85:0x013b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(Context context, XmlResourceParser xmlResourceParser) {
        byte b9;
        m mVar = new m();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i9 = 0; i9 < attributeCount; i9++) {
            String attributeName = xmlResourceParser.getAttributeName(i9);
            String attributeValue = xmlResourceParser.getAttributeValue(i9);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    int eventType = xmlResourceParser.getEventType();
                    h hVarD = null;
                    while (eventType != 1) {
                        if (eventType == 0) {
                            xmlResourceParser.getName();
                        } else if (eventType == 2) {
                            switch (xmlResourceParser.getName()) {
                                case "Constraint":
                                    hVarD = m.d(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    break;
                                case "ConstraintOverride":
                                    hVarD = m.d(context, Xml.asAttributeSet(xmlResourceParser), true);
                                    break;
                                case "Guideline":
                                    hVarD = m.d(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    hVarD.f3890d.f3894a = true;
                                    break;
                                case "Barrier":
                                    hVarD = m.d(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    hVarD.f3890d.f3907g0 = 1;
                                    break;
                                case "PropertySet":
                                    if (hVarD == null) {
                                        int lineNumber = xmlResourceParser.getLineNumber();
                                        StringBuilder sb = new StringBuilder(56);
                                        sb.append("XML parser error must be within a Constraint ");
                                        sb.append(lineNumber);
                                        throw new RuntimeException(sb.toString());
                                    }
                                    hVarD.f3888b.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                    break;
                                case "Transform":
                                    if (hVarD == null) {
                                        int lineNumber2 = xmlResourceParser.getLineNumber();
                                        StringBuilder sb2 = new StringBuilder(56);
                                        sb2.append("XML parser error must be within a Constraint ");
                                        sb2.append(lineNumber2);
                                        throw new RuntimeException(sb2.toString());
                                    }
                                    hVarD.f3891e.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                    break;
                                case "Layout":
                                    if (hVarD == null) {
                                        int lineNumber3 = xmlResourceParser.getLineNumber();
                                        StringBuilder sb3 = new StringBuilder(56);
                                        sb3.append("XML parser error must be within a Constraint ");
                                        sb3.append(lineNumber3);
                                        throw new RuntimeException(sb3.toString());
                                    }
                                    hVarD.f3890d.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                    break;
                                case "Motion":
                                    if (hVarD == null) {
                                        int lineNumber4 = xmlResourceParser.getLineNumber();
                                        StringBuilder sb4 = new StringBuilder(56);
                                        sb4.append("XML parser error must be within a Constraint ");
                                        sb4.append(lineNumber4);
                                        throw new RuntimeException(sb4.toString());
                                    }
                                    hVarD.f3889c.a(context, Xml.asAttributeSet(xmlResourceParser));
                                    break;
                                    break;
                                case "CustomAttribute":
                                case "CustomMethod":
                                    if (hVarD == null) {
                                        int lineNumber5 = xmlResourceParser.getLineNumber();
                                        StringBuilder sb5 = new StringBuilder(56);
                                        sb5.append("XML parser error must be within a Constraint ");
                                        sb5.append(lineNumber5);
                                        throw new RuntimeException(sb5.toString());
                                    }
                                    a.a(context, xmlResourceParser, hVarD.f3892f);
                                    break;
                                    break;
                            }
                        } else if (eventType == 3) {
                            String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -2075718416:
                                    if (lowerCase.equals("guideline")) {
                                        b9 = 3;
                                    } else {
                                        b9 = -1;
                                    }
                                    break;
                                case -190376483:
                                    if (lowerCase.equals("constraint")) {
                                        b9 = 1;
                                    } else {
                                        b9 = -1;
                                    }
                                    break;
                                case 426575017:
                                    if (lowerCase.equals("constraintoverride")) {
                                        b9 = 2;
                                    } else {
                                        b9 = -1;
                                    }
                                    break;
                                case 2146106725:
                                    if (lowerCase.equals("constraintset")) {
                                        b9 = 0;
                                    } else {
                                        b9 = -1;
                                    }
                                    break;
                                default:
                                    b9 = -1;
                                    break;
                            }
                            if (b9 == 0) {
                                this.f3874b.put(identifier, mVar);
                                return;
                            } else if (b9 == 1 || b9 == 2 || b9 == 3) {
                                mVar.f3966c.put(Integer.valueOf(hVarD.f3887a), hVarD);
                                hVarD = null;
                            }
                        }
                        eventType = xmlResourceParser.next();
                    }
                } catch (IOException e9) {
                    e9.printStackTrace();
                } catch (XmlPullParserException e10) {
                    e10.printStackTrace();
                }
                this.f3874b.put(identifier, mVar);
                return;
            }
        }
    }
}
