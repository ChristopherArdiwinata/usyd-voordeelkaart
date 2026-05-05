package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintLayoutStates.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f5798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f5799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f5800c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f5801d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray<a> f5802e = new SparseArray<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SparseArray<d> f5803f = new SparseArray<>();

    /* JADX INFO: compiled from: ConstraintLayoutStates.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<b> f5805b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5806c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        d f5807d;

        a(Context context, XmlPullParser xmlPullParser) {
            this.f5806c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), j.Z8);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == j.f5944a9) {
                    this.f5804a = typedArrayObtainStyledAttributes.getResourceId(index, this.f5804a);
                } else if (index == j.f5956b9) {
                    this.f5806c = typedArrayObtainStyledAttributes.getResourceId(index, this.f5806c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f5806c);
                    context.getResources().getResourceName(this.f5806c);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f5807d = dVar;
                        dVar.n(context, this.f5806c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f5805b.add(bVar);
        }

        public int b(float f11, float f12) {
            for (int i11 = 0; i11 < this.f5805b.size(); i11++) {
                if (this.f5805b.get(i11).a(f11, f12)) {
                    return i11;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayoutStates.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f5808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f5809b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f5810c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f5811d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f5812e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        d f5813f;

        b(Context context, XmlPullParser xmlPullParser) {
            this.f5808a = Float.NaN;
            this.f5809b = Float.NaN;
            this.f5810c = Float.NaN;
            this.f5811d = Float.NaN;
            this.f5812e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), j.E9);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == j.F9) {
                    this.f5812e = typedArrayObtainStyledAttributes.getResourceId(index, this.f5812e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f5812e);
                    context.getResources().getResourceName(this.f5812e);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f5813f = dVar;
                        dVar.n(context, this.f5812e);
                    }
                } else if (index == j.G9) {
                    this.f5811d = typedArrayObtainStyledAttributes.getDimension(index, this.f5811d);
                } else if (index == j.H9) {
                    this.f5809b = typedArrayObtainStyledAttributes.getDimension(index, this.f5809b);
                } else if (index == j.I9) {
                    this.f5810c = typedArrayObtainStyledAttributes.getDimension(index, this.f5810c);
                } else if (index == j.J9) {
                    this.f5808a = typedArrayObtainStyledAttributes.getDimension(index, this.f5808a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f11, float f12) {
            if (!Float.isNaN(this.f5808a) && f11 < this.f5808a) {
                return false;
            }
            if (!Float.isNaN(this.f5809b) && f12 < this.f5809b) {
                return false;
            }
            if (Float.isNaN(this.f5810c) || f11 <= this.f5810c) {
                return Float.isNaN(this.f5811d) || f12 <= this.f5811d;
            }
            return false;
        }
    }

    c(Context context, ConstraintLayout constraintLayout, int i11) {
        this.f5798a = constraintLayout;
        a(context, i11);
    }

    private void a(Context context, int i11) {
        String str;
        XmlResourceParser xml = context.getResources().getXml(i11);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                a aVar2 = new a(context, xml);
                                this.f5802e.put(aVar2.f5804a, aVar2);
                                aVar = aVar2;
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xml);
                                if (aVar != null) {
                                    aVar.a(bVar);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e11) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i11, e11);
        } catch (XmlPullParserException e12) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i11, e12);
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        d dVar = new d();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i11 = 0; i11 < attributeCount; i11++) {
            String attributeName = xmlPullParser.getAttributeName(i11);
            String attributeValue = xmlPullParser.getAttributeValue(i11);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                dVar.D(context, xmlPullParser);
                this.f5803f.put(identifier, dVar);
                return;
            }
        }
    }

    public void d(int i11, float f11, float f12) {
        int iB;
        int i12 = this.f5800c;
        if (i12 == i11) {
            a aVarValueAt = i11 == -1 ? this.f5802e.valueAt(0) : this.f5802e.get(i12);
            int i13 = this.f5801d;
            if ((i13 == -1 || !aVarValueAt.f5805b.get(i13).a(f11, f12)) && this.f5801d != (iB = aVarValueAt.b(f11, f12))) {
                d dVar = iB == -1 ? this.f5799b : aVarValueAt.f5805b.get(iB).f5813f;
                if (iB != -1) {
                    int i14 = aVarValueAt.f5805b.get(iB).f5812e;
                }
                if (dVar == null) {
                    return;
                }
                this.f5801d = iB;
                dVar.i(this.f5798a);
                return;
            }
            return;
        }
        this.f5800c = i11;
        a aVar = this.f5802e.get(i11);
        int iB2 = aVar.b(f11, f12);
        d dVar2 = iB2 == -1 ? aVar.f5807d : aVar.f5805b.get(iB2).f5813f;
        if (iB2 != -1) {
            int i15 = aVar.f5805b.get(iB2).f5812e;
        }
        if (dVar2 != null) {
            this.f5801d = iB2;
            dVar2.i(this.f5798a);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i11 + ", dim =" + f11 + ", " + f12);
    }

    public void c(f fVar) {
    }
}
