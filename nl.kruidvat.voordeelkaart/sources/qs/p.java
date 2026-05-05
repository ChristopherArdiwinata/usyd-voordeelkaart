package qs;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import androidx.annotation.NonNull;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: StateListCornerSize.java */
/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f63729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private d f63730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    int[][] f63731c = new int[10][];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    d[] f63732d = new d[10];

    private void a(@NonNull int[] iArr, @NonNull d dVar) {
        int i11 = this.f63729a;
        if (i11 == 0 || iArr.length == 0) {
            this.f63730b = dVar;
        }
        if (i11 >= this.f63731c.length) {
            f(i11, i11 + 10);
        }
        int[][] iArr2 = this.f63731c;
        int i12 = this.f63729a;
        iArr2[i12] = iArr;
        this.f63732d[i12] = dVar;
        this.f63729a = i12 + 1;
    }

    @NonNull
    public static p b(@NonNull Context context, @NonNull TypedArray typedArray, int i11, @NonNull d dVar) {
        int next;
        int resourceId = typedArray.getResourceId(i11, 0);
        if (resourceId == 0) {
            return c(l.m(typedArray, i11, dVar));
        }
        if (!context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return c(l.m(typedArray, i11, dVar));
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                p pVar = new p();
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
                    pVar.i(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                return pVar;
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
            return c(dVar);
        }
    }

    @NonNull
    public static p c(@NonNull d dVar) {
        p pVar = new p();
        pVar.a(StateSet.WILD_CARD, dVar);
        return pVar;
    }

    private void f(int i11, int i12) {
        int[][] iArr = new int[i12][];
        System.arraycopy(this.f63731c, 0, iArr, 0, i11);
        this.f63731c = iArr;
        d[] dVarArr = new d[i12];
        System.arraycopy(this.f63732d, 0, dVarArr, 0, i11);
        this.f63732d = dVarArr;
    }

    private int g(int[] iArr) {
        int[][] iArr2 = this.f63731c;
        for (int i11 = 0; i11 < this.f63729a; i11++) {
            if (StateSet.stateSetMatches(iArr2[i11], iArr)) {
                return i11;
            }
        }
        return -1;
    }

    private void i(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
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
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, xr.l.U5) : theme.obtainStyledAttributes(attributeSet, xr.l.U5, 0, 0);
                d dVarM = l.m(typedArrayObtainAttributes, xr.l.f88060a6, new a(0.0f));
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i11 = 0;
                for (int i12 = 0; i12 < attributeCount; i12++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i12);
                    if (attributeNameResource != xr.c.f87850l) {
                        int i13 = i11 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i12, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i11] = attributeNameResource;
                        i11 = i13;
                    }
                }
                a(StateSet.trimStateSet(iArr, i11), dVarM);
            }
        }
    }

    @NonNull
    public d d(@NonNull int[] iArr) {
        int iG = g(iArr);
        if (iG < 0) {
            iG = g(StateSet.WILD_CARD);
        }
        return iG < 0 ? this.f63730b : this.f63732d[iG];
    }

    @NonNull
    public d e() {
        return this.f63730b;
    }

    public boolean h() {
        return this.f63729a > 1;
    }
}
