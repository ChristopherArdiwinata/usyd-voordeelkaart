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
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import qs.l;

/* JADX INFO: compiled from: StateListShapeAppearanceModel.java */
/* JADX INFO: loaded from: classes4.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f63733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    final l f63734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    final int[][] f63735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    final l[] f63736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final p f63737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final p f63738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final p f63739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final p f63740h;

    /* JADX INFO: compiled from: StateListShapeAppearanceModel.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f63741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        private l f63742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        private int[][] f63743c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        private l[] f63744d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p f63745e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private p f63746f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p f63747g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private p f63748h;

        private boolean k(int i11, int i12) {
            return (i12 | i11) == i11;
        }

        private void l(int i11, int i12) {
            int[][] iArr = new int[i12][];
            System.arraycopy(this.f63743c, 0, iArr, 0, i11);
            this.f63743c = iArr;
            l[] lVarArr = new l[i12];
            System.arraycopy(this.f63744d, 0, lVarArr, 0, i11);
            this.f63744d = lVarArr;
        }

        private void m() {
            this.f63742b = new l();
            this.f63743c = new int[10][];
            this.f63744d = new l[10];
        }

        @NonNull
        public b i(@NonNull int[] iArr, @NonNull l lVar) {
            int i11 = this.f63741a;
            if (i11 == 0 || iArr.length == 0) {
                this.f63742b = lVar;
            }
            if (i11 >= this.f63743c.length) {
                l(i11, i11 + 10);
            }
            int[][] iArr2 = this.f63743c;
            int i12 = this.f63741a;
            iArr2[i12] = iArr;
            this.f63744d[i12] = lVar;
            this.f63741a = i12 + 1;
            return this;
        }

        public q j() {
            if (this.f63741a == 0) {
                return null;
            }
            return new q(this);
        }

        @NonNull
        public b n(@NonNull p pVar, int i11) {
            if (k(i11, 1)) {
                this.f63745e = pVar;
            }
            if (k(i11, 2)) {
                this.f63746f = pVar;
            }
            if (k(i11, 4)) {
                this.f63747g = pVar;
            }
            if (k(i11, 8)) {
                this.f63748h = pVar;
            }
            return this;
        }

        public b(@NonNull q qVar) {
            int i11 = qVar.f63733a;
            this.f63741a = i11;
            this.f63742b = qVar.f63734b;
            int[][] iArr = qVar.f63735c;
            int[][] iArr2 = new int[iArr.length][];
            this.f63743c = iArr2;
            this.f63744d = new l[qVar.f63736d.length];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            System.arraycopy(qVar.f63736d, 0, this.f63744d, 0, this.f63741a);
            this.f63745e = qVar.f63737e;
            this.f63746f = qVar.f63738f;
            this.f63747g = qVar.f63739g;
            this.f63748h = qVar.f63740h;
        }

        public b(@NonNull l lVar) {
            m();
            i(StateSet.WILD_CARD, lVar);
        }

        private b(@NonNull Context context, int i11) {
            int next;
            m();
            try {
                XmlResourceParser xml = context.getResources().getXml(i11);
                try {
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            break;
                        }
                    } while (next != 1);
                    if (next == 2) {
                        if (xml.getName().equals("selector")) {
                            q.g(this, context, xml, attributeSetAsAttributeSet, context.getTheme());
                        }
                        xml.close();
                        return;
                    }
                    throw new XmlPullParserException("No start tag found");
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
                m();
            }
        }
    }

    public static q b(@NonNull Context context, @NonNull TypedArray typedArray, int i11) {
        int resourceId = typedArray.getResourceId(i11, 0);
        if (resourceId != 0 && Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return new b(context, resourceId).j();
        }
        return null;
    }

    private int e(int[] iArr) {
        int[][] iArr2 = this.f63735c;
        for (int i11 = 0; i11 < this.f63733a; i11++) {
            if (StateSet.stateSetMatches(iArr2[i11], iArr)) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(@NonNull b bVar, @NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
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
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, xr.l.H4) : theme.obtainStyledAttributes(attributeSet, xr.l.H4, 0, 0);
                l lVarM = l.b(context, typedArrayObtainAttributes.getResourceId(xr.l.I4, 0), typedArrayObtainAttributes.getResourceId(xr.l.J4, 0)).m();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i11 = 0;
                for (int i12 = 0; i12 < attributeCount; i12++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i12);
                    if (attributeNameResource != xr.c.X && attributeNameResource != xr.c.Y) {
                        int i13 = i11 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i12, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i11] = attributeNameResource;
                        i11 = i13;
                    }
                }
                bVar.i(StateSet.trimStateSet(iArr, i11), lVarM);
            }
        }
    }

    public static int h(int i11) {
        int i12 = i11 & 5;
        return ((i11 & 10) >> 1) | (i12 << 1);
    }

    @NonNull
    public l c(boolean z11) {
        if (!z11 || (this.f63737e == null && this.f63738f == null && this.f63739g == null && this.f63740h == null)) {
            return this.f63734b;
        }
        l.b bVarW = this.f63734b.w();
        p pVar = this.f63737e;
        if (pVar != null) {
            bVarW.E(pVar.e());
        }
        p pVar2 = this.f63738f;
        if (pVar2 != null) {
            bVarW.I(pVar2.e());
        }
        p pVar3 = this.f63739g;
        if (pVar3 != null) {
            bVarW.v(pVar3.e());
        }
        p pVar4 = this.f63740h;
        if (pVar4 != null) {
            bVarW.z(pVar4.e());
        }
        return bVarW.m();
    }

    @NonNull
    protected l d(@NonNull int[] iArr) {
        int iE = e(iArr);
        if (iE < 0) {
            iE = e(StateSet.WILD_CARD);
        }
        if (this.f63737e == null && this.f63738f == null && this.f63739g == null && this.f63740h == null) {
            return this.f63736d[iE];
        }
        l.b bVarW = this.f63736d[iE].w();
        p pVar = this.f63737e;
        if (pVar != null) {
            bVarW.E(pVar.d(iArr));
        }
        p pVar2 = this.f63738f;
        if (pVar2 != null) {
            bVarW.I(pVar2.d(iArr));
        }
        p pVar3 = this.f63739g;
        if (pVar3 != null) {
            bVarW.v(pVar3.d(iArr));
        }
        p pVar4 = this.f63740h;
        if (pVar4 != null) {
            bVarW.z(pVar4.d(iArr));
        }
        return bVarW.m();
    }

    public boolean f() {
        p pVar;
        p pVar2;
        p pVar3;
        p pVar4;
        return this.f63733a > 1 || ((pVar = this.f63737e) != null && pVar.h()) || (((pVar2 = this.f63738f) != null && pVar2.h()) || (((pVar3 = this.f63739g) != null && pVar3.h()) || ((pVar4 = this.f63740h) != null && pVar4.h())));
    }

    @NonNull
    public b i() {
        return new b(this);
    }

    private q(@NonNull b bVar) {
        this.f63733a = bVar.f63741a;
        this.f63734b = bVar.f63742b;
        this.f63735c = bVar.f63743c;
        this.f63736d = bVar.f63744d;
        this.f63737e = bVar.f63745e;
        this.f63738f = bVar.f63746f;
        this.f63739g = bVar.f63747g;
        this.f63740h = bVar.f63748h;
    }
}
