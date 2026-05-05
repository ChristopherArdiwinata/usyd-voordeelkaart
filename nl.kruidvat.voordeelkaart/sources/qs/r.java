package qs;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.NonNull;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: StateListSizeChange.java */
/* JADX INFO: loaded from: classes4.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f63749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private a f63750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    int[][] f63751c = new int[10][];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    a[] f63752d = new a[10];

    /* JADX INFO: compiled from: StateListSizeChange.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f63753a;

        a(b bVar) {
            this.f63753a = bVar;
        }
    }

    /* JADX INFO: compiled from: StateListSizeChange.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f63754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f63755b;

        b(c cVar, float f11) {
            this.f63754a = cVar;
            this.f63755b = f11;
        }

        public int a(int i11) {
            c cVar = this.f63754a;
            if (cVar == c.PERCENT) {
                return (int) (this.f63755b * i11);
            }
            if (cVar == c.PIXELS) {
                return (int) this.f63755b;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: StateListSizeChange.java */
    public enum c {
        PERCENT,
        PIXELS
    }

    private void a(@NonNull int[] iArr, @NonNull a aVar) {
        int i11 = this.f63749a;
        if (i11 == 0 || iArr.length == 0) {
            this.f63750b = aVar;
        }
        if (i11 >= this.f63751c.length) {
            f(i11, i11 + 10);
        }
        int[][] iArr2 = this.f63751c;
        int i12 = this.f63749a;
        iArr2[i12] = iArr;
        this.f63752d[i12] = aVar;
        this.f63749a = i12 + 1;
    }

    public static r b(@NonNull Context context, @NonNull TypedArray typedArray, int i11) {
        int next;
        int resourceId = typedArray.getResourceId(i11, 0);
        if (resourceId == 0 || !context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return null;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                r rVar = new r();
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
                if (xml.getName().equals("selector")) {
                    rVar.h(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                return rVar;
            } catch (Throwable th2) {
                if (xml != null) {
                    try {
                        xml.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
            return null;
        }
    }

    private b d(@NonNull TypedArray typedArray, int i11, b bVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i11);
        if (typedValuePeekValue != null) {
            int i12 = typedValuePeekValue.type;
            if (i12 == 5) {
                return new b(c.PIXELS, TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i12 == 6) {
                return new b(c.PERCENT, typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return bVar;
    }

    private void f(int i11, int i12) {
        int[][] iArr = new int[i12][];
        System.arraycopy(this.f63751c, 0, iArr, 0, i11);
        this.f63751c = iArr;
        a[] aVarArr = new a[i12];
        System.arraycopy(this.f63752d, 0, aVarArr, 0, i11);
        this.f63752d = aVarArr;
    }

    private int g(int[] iArr) {
        int[][] iArr2 = this.f63751c;
        for (int i11 = 0; i11 < this.f63749a; i11++) {
            if (StateSet.stateSetMatches(iArr2[i11], iArr)) {
                return i11;
            }
        }
        return -1;
    }

    private void h(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, xr.l.I6) : theme.obtainStyledAttributes(attributeSet, xr.l.I6, 0, 0);
                b bVarD = d(typedArrayObtainAttributes, xr.l.J6, null);
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i11 = 0;
                for (int i12 = 0; i12 < attributeCount; i12++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i12);
                    if (attributeNameResource != xr.c.f87851l0) {
                        int i13 = i11 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i12, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i11] = attributeNameResource;
                        i11 = i13;
                    }
                }
                a(StateSet.trimStateSet(iArr, i11), new a(bVarD));
            }
        }
    }

    public int c(int i11) {
        float fMax;
        int i12 = -i11;
        for (int i13 = 0; i13 < this.f63749a; i13++) {
            b bVar = this.f63752d[i13].f63753a;
            c cVar = bVar.f63754a;
            if (cVar == c.PIXELS) {
                fMax = Math.max(i12, bVar.f63755b);
            } else if (cVar == c.PERCENT) {
                fMax = Math.max(i12, i11 * bVar.f63755b);
            }
            i12 = (int) fMax;
        }
        return i12;
    }

    @NonNull
    public a e(@NonNull int[] iArr) {
        int iG = g(iArr);
        if (iG < 0) {
            iG = g(StateSet.WILD_CARD);
        }
        return iG < 0 ? this.f63750b : this.f63752d[iG];
    }
}
