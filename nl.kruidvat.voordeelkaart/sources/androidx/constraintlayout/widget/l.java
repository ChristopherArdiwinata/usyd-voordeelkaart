package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: StateSet.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f6224a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6225b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f6226c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SparseArray<a> f6227d = new SparseArray<>();

    /* JADX INFO: compiled from: StateSet.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<b> f6229b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f6231d;

        a(Context context, XmlPullParser xmlPullParser) {
            this.f6230c = -1;
            this.f6231d = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), j.Z8);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == j.f5944a9) {
                    this.f6228a = typedArrayObtainStyledAttributes.getResourceId(index, this.f6228a);
                } else if (index == j.f5956b9) {
                    this.f6230c = typedArrayObtainStyledAttributes.getResourceId(index, this.f6230c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f6230c);
                    context.getResources().getResourceName(this.f6230c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f6231d = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f6229b.add(bVar);
        }

        public int b(float f11, float f12) {
            for (int i11 = 0; i11 < this.f6229b.size(); i11++) {
                if (this.f6229b.get(i11).a(f11, f12)) {
                    return i11;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: StateSet.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f6232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f6233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f6234c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f6235d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6236e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f6237f;

        b(Context context, XmlPullParser xmlPullParser) {
            this.f6232a = Float.NaN;
            this.f6233b = Float.NaN;
            this.f6234c = Float.NaN;
            this.f6235d = Float.NaN;
            this.f6236e = -1;
            this.f6237f = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), j.E9);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == j.F9) {
                    this.f6236e = typedArrayObtainStyledAttributes.getResourceId(index, this.f6236e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f6236e);
                    context.getResources().getResourceName(this.f6236e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f6237f = true;
                    }
                } else if (index == j.G9) {
                    this.f6235d = typedArrayObtainStyledAttributes.getDimension(index, this.f6235d);
                } else if (index == j.H9) {
                    this.f6233b = typedArrayObtainStyledAttributes.getDimension(index, this.f6233b);
                } else if (index == j.I9) {
                    this.f6234c = typedArrayObtainStyledAttributes.getDimension(index, this.f6234c);
                } else if (index == j.J9) {
                    this.f6232a = typedArrayObtainStyledAttributes.getDimension(index, this.f6232a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        boolean a(float f11, float f12) {
            if (!Float.isNaN(this.f6232a) && f11 < this.f6232a) {
                return false;
            }
            if (!Float.isNaN(this.f6233b) && f12 < this.f6233b) {
                return false;
            }
            if (Float.isNaN(this.f6234c) || f11 <= this.f6234c) {
                return Float.isNaN(this.f6235d) || f12 <= this.f6235d;
            }
            return false;
        }
    }

    public l(Context context, XmlPullParser xmlPullParser) {
        b(context, xmlPullParser);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void b(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), j.f5968c9);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == j.f5979d9) {
                this.f6224a = typedArrayObtainStyledAttributes.getResourceId(index, this.f6224a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlPullParser.getEventType();
            a aVar = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                aVar = new a(context, xmlPullParser);
                                this.f6227d.put(aVar.f6228a, aVar);
                            }
                            break;
                        case 1301459538:
                            name.equals("LayoutDescription");
                            break;
                        case 1382829617:
                            name.equals("StateSet");
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xmlPullParser);
                                if (aVar != null) {
                                    aVar.a(bVar);
                                }
                            }
                            break;
                    }
                } else if (eventType != 3) {
                    continue;
                } else if ("StateSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e11) {
            Log.e("ConstraintLayoutStates", "Error parsing XML resource", e11);
        } catch (XmlPullParserException e12) {
            Log.e("ConstraintLayoutStates", "Error parsing XML resource", e12);
        }
    }

    public int a(int i11, int i12, float f11, float f12) {
        a aVar = this.f6227d.get(i12);
        if (aVar == null) {
            return i12;
        }
        if (f11 != -1.0f && f12 != -1.0f) {
            b bVar = null;
            for (b bVar2 : aVar.f6229b) {
                if (bVar2.a(f11, f12)) {
                    if (i11 != bVar2.f6236e) {
                        bVar = bVar2;
                    }
                }
            }
            return bVar != null ? bVar.f6236e : aVar.f6230c;
        }
        if (aVar.f6230c != i11) {
            Iterator<b> it = aVar.f6229b.iterator();
            while (it.hasNext()) {
                if (i11 == it.next().f6236e) {
                }
            }
            return aVar.f6230c;
        }
        return i11;
    }

    public int c(int i11, int i12, int i13) {
        return d(-1, i11, i12, i13);
    }

    public int d(int i11, int i12, float f11, float f12) {
        int iB;
        if (i11 == i12) {
            a aVarValueAt = i12 == -1 ? this.f6227d.valueAt(0) : this.f6227d.get(this.f6225b);
            if (aVarValueAt == null) {
                return -1;
            }
            return ((this.f6226c == -1 || !aVarValueAt.f6229b.get(i11).a(f11, f12)) && i11 != (iB = aVarValueAt.b(f11, f12))) ? iB == -1 ? aVarValueAt.f6230c : aVarValueAt.f6229b.get(iB).f6236e : i11;
        }
        a aVar = this.f6227d.get(i12);
        if (aVar == null) {
            return -1;
        }
        int iB2 = aVar.b(f11, f12);
        return iB2 == -1 ? aVar.f6230c : aVar.f6229b.get(iB2).f6236e;
    }
}
