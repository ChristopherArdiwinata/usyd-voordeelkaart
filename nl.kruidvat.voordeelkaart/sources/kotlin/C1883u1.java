package kotlin;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import ba.b;
import ba.i;
import com.adyen.threeds2.R;
import f9.a;
import j7.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.C1816d1;
import kotlin.C1886v1;
import kotlin.C1896z;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.z;
import org.xmlpull.v1.XmlPullParserException;
import x60.r;

/* JADX INFO: renamed from: e9.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavInflater.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u001a\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0019\u001a\u00060\u0017j\u0002`\u00182\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!J7\u0010\"\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020$2\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010(¨\u0006)"}, d2 = {"Le9/u1;", "", "Landroid/content/Context;", "context", "Le9/j2;", "navigatorProvider", "<init>", "(Landroid/content/Context;Le9/j2;)V", "Landroid/content/res/Resources;", "res", "Landroid/content/res/XmlResourceParser;", "parser", "Landroid/util/AttributeSet;", "attrs", "", "graphResId", "Le9/j1;", "a", "(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)Le9/j1;", "dest", "Ll30/j0;", "f", "(Landroid/content/res/Resources;Le9/j1;Landroid/util/AttributeSet;I)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", "e", "(Landroid/content/res/Resources;Landroid/os/Bundle;Landroid/util/AttributeSet;I)V", "Landroid/content/res/TypedArray;", "Le9/z;", "d", "(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)Le9/z;", "g", "(Landroid/content/res/Resources;Le9/j1;Landroid/util/AttributeSet;)V", "c", "(Landroid/content/res/Resources;Le9/j1;Landroid/util/AttributeSet;Landroid/content/res/XmlResourceParser;I)V", "Le9/n1;", "b", "(I)Le9/n1;", "Landroid/content/Context;", "Le9/j2;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1883u1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f25223d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C1841j2 navigatorProvider;

    /* JADX INFO: renamed from: e9.u1$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavInflater.android.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Le9/u1$a;", "", "<init>", "()V", "Landroid/util/TypedValue;", "value", "Le9/y1;", "navType", "expectedNavType", "", "argType", "foundType", "a", "(Landroid/util/TypedValue;Le9/y1;Le9/y1;Ljava/lang/String;Ljava/lang/String;)Le9/y1;", "TAG_ARGUMENT", "Ljava/lang/String;", "TAG_DEEP_LINK", "TAG_ACTION", "TAG_INCLUDE", "APPLICATION_ID_PLACEHOLDER", "Ljava/lang/ThreadLocal;", "sTmpValue", "Ljava/lang/ThreadLocal;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AbstractC1895y1<?> a(TypedValue value, AbstractC1895y1<?> navType, AbstractC1895y1<?> expectedNavType, String argType, String foundType) throws XmlPullParserException {
            s.i(value, "value");
            s.i(expectedNavType, "expectedNavType");
            s.i(foundType, "foundType");
            if (navType == null || navType == expectedNavType) {
                return navType == null ? expectedNavType : navType;
            }
            throw new XmlPullParserException("Type is " + argType + " but found " + foundType + ": " + value.data);
        }

        private Companion() {
        }
    }

    public C1883u1(Context context, C1841j2 navigatorProvider) {
        s.i(context, "context");
        s.i(navigatorProvider, "navigatorProvider");
        this.context = context;
        this.navigatorProvider = navigatorProvider;
    }

    private final C1840j1 a(Resources res, XmlResourceParser parser, AttributeSet attrs, int graphResId) throws XmlPullParserException, IOException {
        int depth;
        C1841j2 c1841j2 = this.navigatorProvider;
        String name = parser.getName();
        s.h(name, "getName(...)");
        C1840j1 c1840j1C = c1841j2.e(name).c();
        c1840j1C.x(this.context, attrs);
        int depth2 = parser.getDepth() + 1;
        while (true) {
            int next = parser.next();
            if (next == 1 || ((depth = parser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = parser.getName();
                if (s.e("argument", name2)) {
                    f(res, c1840j1C, attrs, graphResId);
                } else if (s.e("deepLink", name2)) {
                    g(res, c1840j1C, attrs);
                } else if (s.e("action", name2)) {
                    c(res, c1840j1C, attrs, parser, graphResId);
                } else {
                    Resources resources = res;
                    XmlResourceParser xmlResourceParser = parser;
                    AttributeSet attributeSet = attrs;
                    int i11 = graphResId;
                    if (s.e("include", name2) && (c1840j1C instanceof C1856n1)) {
                        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, C1857n2.f25202i);
                        s.h(typedArrayObtainAttributes, "obtainAttributes(...)");
                        ((C1856n1) c1840j1C).I(b(typedArrayObtainAttributes.getResourceId(C1857n2.f25203j, 0)));
                        j0 j0Var = j0.f45804a;
                        typedArrayObtainAttributes.recycle();
                    } else if (c1840j1C instanceof C1856n1) {
                        ((C1856n1) c1840j1C).I(a(resources, xmlResourceParser, attributeSet, i11));
                    }
                    res = resources;
                    attrs = attributeSet;
                    parser = xmlResourceParser;
                    graphResId = i11;
                }
            }
        }
        return c1840j1C;
    }

    private final void c(Resources res, C1840j1 dest, AttributeSet attrs, XmlResourceParser parser, int graphResId) throws XmlPullParserException, IOException {
        l30.s[] sVarArr;
        int depth;
        Context context = this.context;
        int[] NavAction = a.f28312a;
        s.h(NavAction, "NavAction");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, NavAction, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(a.f28313b, 0);
        C1884v c1884v = new C1884v(typedArrayObtainStyledAttributes.getResourceId(a.f28314c, 0), null, null, 6, null);
        C1886v1.a aVar = new C1886v1.a();
        aVar.d(typedArrayObtainStyledAttributes.getBoolean(a.f28317f, false));
        aVar.m(typedArrayObtainStyledAttributes.getBoolean(a.f28323l, false));
        aVar.g(typedArrayObtainStyledAttributes.getResourceId(a.f28320i, -1), typedArrayObtainStyledAttributes.getBoolean(a.f28321j, false), typedArrayObtainStyledAttributes.getBoolean(a.f28322k, false));
        aVar.b(typedArrayObtainStyledAttributes.getResourceId(a.f28315d, -1));
        aVar.c(typedArrayObtainStyledAttributes.getResourceId(a.f28316e, -1));
        aVar.e(typedArrayObtainStyledAttributes.getResourceId(a.f28318g, -1));
        aVar.f(typedArrayObtainStyledAttributes.getResourceId(a.f28319h, -1));
        c1884v.e(aVar.a());
        Map mapI = r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new l30.s[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(z.a((String) entry.getKey(), entry.getValue()));
            }
            sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
        }
        Bundle bundleB = c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        i.a(bundleB);
        int depth2 = parser.getDepth() + 1;
        while (true) {
            int next = parser.next();
            if (next == 1 || ((depth = parser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && s.e("argument", parser.getName())) {
                e(res, bundleB, attrs, graphResId);
            }
        }
        if (!b.x(b.a(bundleB))) {
            c1884v.d(bundleB);
        }
        dest.A(resourceId, c1884v);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final C1896z d(TypedArray a11, Resources res, int graphResId) throws XmlPullParserException {
        int iValueOf;
        C1896z.a aVar = new C1896z.a();
        aVar.c(a11.getBoolean(a.f28328q, false));
        ThreadLocal<TypedValue> threadLocal = f25223d;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        TypedValue typedValue2 = typedValue;
        String string = a11.getString(a.f28327p);
        Object objL = null;
        AbstractC1895y1<Object> abstractC1895y1A = string != null ? C1880t1.a(AbstractC1895y1.INSTANCE, string, res.getResourcePackageName(graphResId)) : null;
        int i11 = a.f28326o;
        if (a11.getValue(i11, typedValue2)) {
            AbstractC1895y1<Object> abstractC1895y1 = AbstractC1895y1.f25273e;
            if (abstractC1895y1A == abstractC1895y1) {
                int i12 = typedValue2.resourceId;
                if (i12 != 0) {
                    iValueOf = Integer.valueOf(i12);
                } else {
                    if (typedValue2.type != 16 || typedValue2.data != 0) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + abstractC1895y1A.getName() + ". Must be a reference to a resource.");
                    }
                    iValueOf = 0;
                }
            } else {
                int i13 = typedValue2.resourceId;
                if (i13 != 0) {
                    if (abstractC1895y1A != null) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + abstractC1895y1A.getName() + ". You must use a \"" + abstractC1895y1.getName() + "\" type to reference other resources.");
                    }
                    iValueOf = Integer.valueOf(i13);
                    abstractC1895y1A = abstractC1895y1;
                } else if (abstractC1895y1A == AbstractC1895y1.f25285q) {
                    objL = a11.getString(i11);
                } else {
                    int i14 = typedValue2.type;
                    if (i14 == 3) {
                        String string2 = typedValue2.string.toString();
                        if (abstractC1895y1A == null) {
                            abstractC1895y1A = AbstractC1895y1.INSTANCE.b(string2);
                        }
                        objL = abstractC1895y1A.l(string2);
                    } else if (i14 == 4) {
                        abstractC1895y1A = INSTANCE.a(typedValue2, abstractC1895y1A, AbstractC1895y1.f25279k, string, "float");
                        objL = Float.valueOf(typedValue2.getFloat());
                    } else if (i14 == 5) {
                        abstractC1895y1A = INSTANCE.a(typedValue2, abstractC1895y1A, AbstractC1895y1.f25272d, string, "dimension");
                        objL = Integer.valueOf((int) typedValue2.getDimension(res.getDisplayMetrics()));
                    } else if (i14 == 18) {
                        abstractC1895y1A = INSTANCE.a(typedValue2, abstractC1895y1A, AbstractC1895y1.f25282n, string, "boolean");
                        objL = Boolean.valueOf(typedValue2.data != 0);
                    } else {
                        if (i14 < 16 || i14 > 31) {
                            throw new XmlPullParserException("unsupported argument type " + typedValue2.type);
                        }
                        AbstractC1895y1<Object> abstractC1895y12 = AbstractC1895y1.f25279k;
                        if (abstractC1895y1A == abstractC1895y12) {
                            abstractC1895y1A = INSTANCE.a(typedValue2, abstractC1895y1A, abstractC1895y12, string, "float");
                            objL = Float.valueOf(typedValue2.data);
                        } else {
                            abstractC1895y1A = INSTANCE.a(typedValue2, abstractC1895y1A, AbstractC1895y1.f25272d, string, "integer");
                            objL = Integer.valueOf(typedValue2.data);
                        }
                    }
                }
            }
            objL = iValueOf;
        }
        if (objL != null) {
            aVar.b(objL);
        }
        if (abstractC1895y1A != null) {
            aVar.d(abstractC1895y1A);
        }
        return aVar.a();
    }

    private final void e(Resources res, Bundle savedState, AttributeSet attrs, int graphResId) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, a.f28324m);
        s.h(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(a.f28325n);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        C1896z c1896zD = d(typedArrayObtainAttributes, res, graphResId);
        if (c1896zD.getIsDefaultValuePresent()) {
            c1896zD.e(string, savedState);
        }
        j0 j0Var = j0.f45804a;
        typedArrayObtainAttributes.recycle();
    }

    private final void f(Resources res, C1840j1 dest, AttributeSet attrs, int graphResId) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, a.f28324m);
        s.h(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(a.f28325n);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        dest.b(string, d(typedArrayObtainAttributes, res, graphResId));
        j0 j0Var = j0.f45804a;
        typedArrayObtainAttributes.recycle();
    }

    private final void g(Resources res, C1840j1 dest, AttributeSet attrs) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = res.obtainAttributes(attrs, a.f28329r);
        s.h(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(a.f28332u);
        String string2 = typedArrayObtainAttributes.getString(a.f28330s);
        String string3 = typedArrayObtainAttributes.getString(a.f28331t);
        if ((string == null || string.length() == 0) && ((string2 == null || string2.length() == 0) && (string3 == null || string3.length() == 0))) {
            throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
        }
        C1816d1.a aVar = new C1816d1.a();
        if (string != null) {
            String packageName = this.context.getPackageName();
            s.h(packageName, "getPackageName(...)");
            aVar.d(r.P(string, "${applicationId}", packageName, false, 4, null));
        }
        if (string2 != null && string2.length() != 0) {
            String packageName2 = this.context.getPackageName();
            s.h(packageName2, "getPackageName(...)");
            aVar.b(r.P(string2, "${applicationId}", packageName2, false, 4, null));
        }
        if (string3 != null) {
            String packageName3 = this.context.getPackageName();
            s.h(packageName3, "getPackageName(...)");
            aVar.c(r.P(string3, "${applicationId}", packageName3, false, 4, null));
        }
        dest.c(aVar.a());
        j0 j0Var = j0.f45804a;
        typedArrayObtainAttributes.recycle();
    }

    public final C1856n1 b(int graphResId) {
        int next;
        Resources resources = this.context.getResources();
        XmlResourceParser xml = resources.getXml(graphResId);
        s.h(xml, "getXml(...)");
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e11) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(graphResId) + " line " + xml.getLineNumber(), e11);
                }
            } finally {
                xml.close();
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        s.f(resources);
        s.f(attributeSetAsAttributeSet);
        C1840j1 c1840j1A = a(resources, xml, attributeSetAsAttributeSet, graphResId);
        if (c1840j1A instanceof C1856n1) {
            return (C1856n1) c1840j1A;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}
