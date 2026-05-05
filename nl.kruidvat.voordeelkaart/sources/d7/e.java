package d7;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import com.adjust.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: FontResourcesParserCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    static class a {
        static int a(TypedArray typedArray, int i11) {
            return typedArray.getType(i11);
        }
    }

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public interface b {
    }

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d[] f23318a;

        public c(d[] dVarArr) {
            this.f23318a = dVarArr;
        }

        public d[] a() {
            return this.f23318a;
        }
    }

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f23320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f23321c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f23322d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f23323e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f23324f;

        public d(String str, int i11, boolean z11, String str2, int i12, int i13) {
            this.f23319a = str;
            this.f23320b = i11;
            this.f23321c = z11;
            this.f23322d = str2;
            this.f23323e = i12;
            this.f23324f = i13;
        }

        public String a() {
            return this.f23319a;
        }

        public int b() {
            return this.f23324f;
        }

        public int c() {
            return this.f23323e;
        }

        public String d() {
            return this.f23322d;
        }

        public int e() {
            return this.f23320b;
        }

        public boolean f() {
            return this.f23321c;
        }
    }

    /* JADX INFO: renamed from: d7.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public static final class C0324e implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<k7.e> f23325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f23326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f23327c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f23328d;

        public C0324e(List<k7.e> list, int i11, int i12, String str) {
            this.f23325a = list;
            this.f23327c = i11;
            this.f23326b = i12;
            this.f23328d = str;
        }

        public int a() {
            return this.f23327c;
        }

        public List<k7.e> b() {
            return this.f23325a;
        }

        public String c() {
            return this.f23328d;
        }

        public int d() {
            return this.f23326b;
        }
    }

    private static int a(TypedArray typedArray, int i11) {
        return a.a(typedArray, i11);
    }

    public static b b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return e(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List<List<byte[]>> c(Resources resources, int i11) {
        if (i11 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i11);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i12 = 0; i12 < typedArrayObtainTypedArray.length(); i12++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i12, 0);
                    if (resourceId != 0) {
                        arrayList.add(i(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(i(resources.getStringArray(i11)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static k7.e d(XmlPullParser xmlPullParser, Resources resources, String str, String str2, List<List<byte[]>> list) throws Exception {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), a7.g.B);
        try {
            String string = typedArrayObtainAttributes.getString(a7.g.C);
            String string2 = typedArrayObtainAttributes.getString(a7.g.D);
            String string3 = typedArrayObtainAttributes.getString(a7.g.E);
            if (string == null) {
                throw new XmlPullParserException("query attribute must be set in fallback element");
            }
            while (xmlPullParser.next() != 3) {
                h(xmlPullParser);
            }
            k7.e eVar = new k7.e(str, str2, string, list, string2, string3);
            t0.i.a(typedArrayObtainAttributes);
            return eVar;
        } catch (Throwable th2) {
            if (typedArrayObtainAttributes == null) {
                throw th2;
            }
            try {
                t0.i.a(typedArrayObtainAttributes);
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    private static b e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return f(xmlPullParser, resources);
        }
        h(xmlPullParser);
        return null;
    }

    private static b f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), a7.g.f957h);
        String string = typedArrayObtainAttributes.getString(a7.g.f958i);
        String string2 = typedArrayObtainAttributes.getString(a7.g.f963n);
        String string3 = typedArrayObtainAttributes.getString(a7.g.f964o);
        String string4 = typedArrayObtainAttributes.getString(a7.g.f960k);
        int resourceId = typedArrayObtainAttributes.getResourceId(a7.g.f959j, 0);
        int integer = typedArrayObtainAttributes.getInteger(a7.g.f961l, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(a7.g.f962m, 500);
        String string5 = typedArrayObtainAttributes.getString(a7.g.f965p);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("font")) {
                        arrayList.add(g(xmlPullParser, resources));
                    } else {
                        h(xmlPullParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new c((d[]) arrayList.toArray(new d[0]));
        }
        List<List<byte[]>> listC = c(resources, resourceId);
        ArrayList arrayList2 = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("fallback")) {
                    arrayList2.add(d(xmlPullParser, resources, string, string2, listC));
                } else {
                    h(xmlPullParser);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            return new C0324e(arrayList2, integer, integer2, string5);
        }
        if (string3 == null) {
            throw new IllegalArgumentException("The provider font XML requires query attribute or fallback children.");
        }
        arrayList2.add(new k7.e(string, string2, string3, listC, null, null));
        if (string4 != null) {
            arrayList2.add(new k7.e(string, string2, string4, listC, null, null));
        }
        return new C0324e(arrayList2, integer, integer2, string5);
    }

    private static d g(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), a7.g.f966q);
        int i11 = a7.g.f975z;
        if (!typedArrayObtainAttributes.hasValue(i11)) {
            i11 = a7.g.f968s;
        }
        int i12 = typedArrayObtainAttributes.getInt(i11, Constants.MINIMAL_ERROR_STATUS_CODE);
        int i13 = a7.g.f973x;
        if (!typedArrayObtainAttributes.hasValue(i13)) {
            i13 = a7.g.f969t;
        }
        boolean z11 = 1 == typedArrayObtainAttributes.getInt(i13, 0);
        int i14 = a7.g.A;
        if (!typedArrayObtainAttributes.hasValue(i14)) {
            i14 = a7.g.f970u;
        }
        int i15 = a7.g.f974y;
        if (!typedArrayObtainAttributes.hasValue(i15)) {
            i15 = a7.g.f971v;
        }
        String string = typedArrayObtainAttributes.getString(i15);
        int i16 = typedArrayObtainAttributes.getInt(i14, 0);
        int i17 = a7.g.f972w;
        if (!typedArrayObtainAttributes.hasValue(i17)) {
            i17 = a7.g.f967r;
        }
        int resourceId = typedArrayObtainAttributes.getResourceId(i17, 0);
        String string2 = typedArrayObtainAttributes.getString(i17);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            h(xmlPullParser);
        }
        return new d(string2, i12, z11, string, i16, resourceId);
    }

    private static void h(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i11 = 1;
        while (i11 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i11++;
            } else if (next == 3) {
                i11--;
            }
        }
    }

    private static List<byte[]> i(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
