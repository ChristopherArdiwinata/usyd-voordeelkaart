package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.p;
import com.adjust.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: MotionScene.java */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f5596a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MotionEvent f5608m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p.g f5611p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f5612q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final v f5613r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    float f5614s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    float f5615t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.constraintlayout.widget.l f5597b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f5598c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5599d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<b> f5600e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f5601f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<b> f5602g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SparseArray<androidx.constraintlayout.widget.d> f5603h = new SparseArray<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HashMap<String, Integer> f5604i = new HashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SparseIntArray f5605j = new SparseIntArray();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5606k = Constants.MINIMAL_ERROR_STATUS_CODE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5607l = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5609n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f5610o = false;

    /* JADX INFO: compiled from: MotionScene.java */
    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r6.c f5616a;

        a(r6.c cVar) {
            this.f5616a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            return (float) this.f5616a.a(f11);
        }
    }

    r(Context context, p pVar, int i11) {
        this.f5596a = pVar;
        this.f5613r = new v(pVar);
        J(context, i11);
        SparseArray<androidx.constraintlayout.widget.d> sparseArray = this.f5603h;
        int i12 = androidx.constraintlayout.widget.i.f5932a;
        sparseArray.put(i12, new androidx.constraintlayout.widget.d());
        this.f5604i.put("motion_base", Integer.valueOf(i12));
    }

    private boolean H(int i11) {
        int i12 = this.f5605j.get(i11);
        int size = this.f5605j.size();
        while (i12 > 0) {
            if (i12 == i11) {
                return true;
            }
            int i13 = size - 1;
            if (size < 0) {
                return true;
            }
            i12 = this.f5605j.get(i12);
            size = i13;
        }
        return false;
    }

    private boolean I() {
        return this.f5611p != null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void J(Context context, int i11) {
        XmlResourceParser xml = context.getResources().getXml(i11);
        try {
            b bVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                K(context, xml);
                            }
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                g gVar = new g(context, xml);
                                if (bVar != null) {
                                    bVar.f5628k.add(gVar);
                                }
                            }
                            break;
                        case -687739768:
                            if (name.equals("Include")) {
                                M(context, xml);
                            }
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                this.f5613r.a(new u(context, xml));
                            }
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                ArrayList<b> arrayList = this.f5600e;
                                bVar = new b(this, context, xml);
                                arrayList.add(bVar);
                                if (this.f5598c == null && !bVar.f5619b) {
                                    this.f5598c = bVar;
                                    if (bVar.f5629l != null) {
                                        this.f5598c.f5629l.x(this.f5612q);
                                    }
                                }
                                if (bVar.f5619b) {
                                    if (bVar.f5620c == -1) {
                                        this.f5601f = bVar;
                                    } else {
                                        this.f5602g.add(bVar);
                                    }
                                    this.f5600e.remove(bVar);
                                }
                            }
                            break;
                        case 312750793:
                            if (name.equals("OnClick") && bVar != null && !this.f5596a.isInEditMode()) {
                                bVar.u(context, xml);
                            }
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                if (bVar == null) {
                                    Log.v("MotionScene", " OnSwipe (" + context.getResources().getResourceEntryName(i11) + ".xml:" + xml.getLineNumber() + ")");
                                }
                                if (bVar != null) {
                                    bVar.f5629l = new s(context, this.f5596a, xml);
                                }
                            }
                            break;
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                N(context, xml);
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                this.f5597b = new androidx.constraintlayout.widget.l(context, xml);
                            }
                            break;
                        case 1942574248:
                            if (name.equals("include")) {
                                M(context, xml);
                            }
                            break;
                    }
                }
            }
        } catch (IOException e11) {
            Log.e("MotionScene", "Error parsing resource: " + i11, e11);
        } catch (XmlPullParserException e12) {
            Log.e("MotionScene", "Error parsing resource: " + i11, e12);
        }
    }

    private int K(Context context, XmlPullParser xmlPullParser) {
        String attributeValue;
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.Q(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int iQ = -1;
        int iQ2 = -1;
        for (int i11 = 0; i11 < attributeCount; i11++) {
            String attributeName = xmlPullParser.getAttributeName(i11);
            attributeValue = xmlPullParser.getAttributeValue(i11);
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iQ2 = q(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        dVar.f5821e = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                dVar.f5821e = 4;
                                break;
                            case "left":
                                dVar.f5821e = 2;
                                break;
                            case "none":
                                dVar.f5821e = 0;
                                break;
                            case "right":
                                dVar.f5821e = 1;
                                break;
                            case "x_right":
                                dVar.f5821e = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iQ = q(context, attributeValue);
                    this.f5604i.put(Z(attributeValue), Integer.valueOf(iQ));
                    dVar.f5818b = androidx.constraintlayout.motion.widget.a.c(context, iQ);
                    break;
                case "stateLabels":
                    dVar.R(attributeValue);
                    break;
            }
        }
        if (iQ != -1) {
            if (this.f5596a.D != 0) {
                dVar.S(true);
            }
            dVar.D(context, xmlPullParser);
            if (iQ2 != -1) {
                this.f5605j.put(iQ, iQ2);
            }
            this.f5603h.put(iQ, dVar);
        }
        return iQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int L(Context context, int i11) {
        XmlResourceParser xml = context.getResources().getXml(i11);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return K(context, xml);
                }
            }
            return -1;
        } catch (IOException e11) {
            Log.e("MotionScene", "Error parsing resource: " + i11, e11);
            return -1;
        } catch (XmlPullParserException e12) {
            Log.e("MotionScene", "Error parsing resource: " + i11, e12);
            return -1;
        }
    }

    private void M(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.j.f5945aa);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == androidx.constraintlayout.widget.j.f5957ba) {
                L(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void N(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.j.f6154t8);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == androidx.constraintlayout.widget.j.f6165u8) {
                int i12 = typedArrayObtainStyledAttributes.getInt(index, this.f5606k);
                this.f5606k = i12;
                if (i12 < 8) {
                    this.f5606k = 8;
                }
            } else if (index == androidx.constraintlayout.widget.j.f6176v8) {
                this.f5607l = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void R(int i11, p pVar) {
        androidx.constraintlayout.widget.d dVar = this.f5603h.get(i11);
        dVar.f5819c = dVar.f5818b;
        int i12 = this.f5605j.get(i11);
        if (i12 > 0) {
            R(i12, pVar);
            androidx.constraintlayout.widget.d dVar2 = this.f5603h.get(i12);
            if (dVar2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + androidx.constraintlayout.motion.widget.a.c(this.f5596a.getContext(), i12));
                return;
            }
            dVar.f5819c += "/" + dVar2.f5819c;
            dVar.L(dVar2);
        } else {
            dVar.f5819c += "  layout";
            dVar.K(pVar);
        }
        dVar.h(dVar);
    }

    public static String Z(String str) {
        if (str == null) {
            return "";
        }
        int iIndexOf = str.indexOf(47);
        return iIndexOf < 0 ? str : str.substring(iIndexOf + 1);
    }

    private int q(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            identifier = -1;
        }
        if (identifier == -1) {
            if (str.length() > 1) {
                return Integer.parseInt(str.substring(1));
            }
            Log.e("MotionScene", "error in parsing id");
        }
        return identifier;
    }

    private int x(int i11) {
        int iC;
        androidx.constraintlayout.widget.l lVar = this.f5597b;
        return (lVar == null || (iC = lVar.c(i11, -1, -1)) == -1) ? i11 : iC;
    }

    float A() {
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return 0.0f;
        }
        return this.f5598c.f5629l.m();
    }

    float B() {
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return 0.0f;
        }
        return this.f5598c.f5629l.n();
    }

    float C() {
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return 0.0f;
        }
        return this.f5598c.f5629l.o();
    }

    public float D() {
        b bVar = this.f5598c;
        if (bVar != null) {
            return bVar.f5626i;
        }
        return 0.0f;
    }

    int E() {
        b bVar = this.f5598c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f5621d;
    }

    public b F(int i11) {
        for (b bVar : this.f5600e) {
            if (bVar.f5618a == i11) {
                return bVar;
            }
        }
        return null;
    }

    public List<b> G(int i11) {
        int iX = x(i11);
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.f5600e) {
            if (bVar.f5621d == iX || bVar.f5620c == iX) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    void O(float f11, float f12) {
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return;
        }
        this.f5598c.f5629l.u(f11, f12);
    }

    void P(float f11, float f12) {
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return;
        }
        this.f5598c.f5629l.v(f11, f12);
    }

    void Q(MotionEvent motionEvent, int i11, p pVar) {
        p.g gVar;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f5611p == null) {
            this.f5611p = this.f5596a.a0();
        }
        this.f5611p.c(motionEvent);
        if (i11 != -1) {
            int action = motionEvent.getAction();
            boolean z11 = false;
            if (action == 0) {
                this.f5614s = motionEvent.getRawX();
                this.f5615t = motionEvent.getRawY();
                this.f5608m = motionEvent;
                this.f5609n = false;
                if (this.f5598c.f5629l != null) {
                    RectF rectFF = this.f5598c.f5629l.f(this.f5596a, rectF);
                    if (rectFF != null && !rectFF.contains(this.f5608m.getX(), this.f5608m.getY())) {
                        this.f5608m = null;
                        this.f5609n = true;
                        return;
                    }
                    RectF rectFP = this.f5598c.f5629l.p(this.f5596a, rectF);
                    if (rectFP == null || rectFP.contains(this.f5608m.getX(), this.f5608m.getY())) {
                        this.f5610o = false;
                    } else {
                        this.f5610o = true;
                    }
                    this.f5598c.f5629l.w(this.f5614s, this.f5615t);
                    return;
                }
                return;
            }
            if (action == 2 && !this.f5609n) {
                float rawY = motionEvent.getRawY() - this.f5615t;
                float rawX = motionEvent.getRawX() - this.f5614s;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f5608m) == null) {
                    return;
                }
                b bVarH = h(i11, rawX, rawY, motionEvent2);
                if (bVarH != null) {
                    pVar.setTransition(bVarH);
                    RectF rectFP2 = this.f5598c.f5629l.p(this.f5596a, rectF);
                    if (rectFP2 != null && !rectFP2.contains(this.f5608m.getX(), this.f5608m.getY())) {
                        z11 = true;
                    }
                    this.f5610o = z11;
                    this.f5598c.f5629l.y(this.f5614s, this.f5615t);
                }
            }
        }
        if (this.f5609n) {
            return;
        }
        b bVar = this.f5598c;
        if (bVar != null && bVar.f5629l != null && !this.f5610o) {
            this.f5598c.f5629l.s(motionEvent, this.f5611p, i11, this);
        }
        this.f5614s = motionEvent.getRawX();
        this.f5615t = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (gVar = this.f5611p) == null) {
            return;
        }
        gVar.b();
        this.f5611p = null;
        int i12 = pVar.f5490f;
        if (i12 != -1) {
            g(pVar, i12);
        }
    }

    void S(p pVar) {
        for (int i11 = 0; i11 < this.f5603h.size(); i11++) {
            int iKeyAt = this.f5603h.keyAt(i11);
            if (H(iKeyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            R(iKeyAt, pVar);
        }
    }

    public void T(int i11, androidx.constraintlayout.widget.d dVar) {
        this.f5603h.put(i11, dVar);
    }

    public void U(int i11) {
        b bVar = this.f5598c;
        if (bVar != null) {
            bVar.E(i11);
        } else {
            this.f5606k = i11;
        }
    }

    public void V(boolean z11) {
        this.f5612q = z11;
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return;
        }
        this.f5598c.f5629l.x(this.f5612q);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void W(int r7, int r8) {
        /*
            r6 = this;
            androidx.constraintlayout.widget.l r0 = r6.f5597b
            r1 = -1
            if (r0 == 0) goto L18
            int r0 = r0.c(r7, r1, r1)
            if (r0 == r1) goto Lc
            goto Ld
        Lc:
            r0 = r7
        Ld:
            androidx.constraintlayout.widget.l r2 = r6.f5597b
            int r2 = r2.c(r8, r1, r1)
            if (r2 == r1) goto L16
            goto L1a
        L16:
            r2 = r8
            goto L1a
        L18:
            r0 = r7
            goto L16
        L1a:
            androidx.constraintlayout.motion.widget.r$b r3 = r6.f5598c
            if (r3 == 0) goto L2d
            int r3 = androidx.constraintlayout.motion.widget.r.b.a(r3)
            if (r3 != r8) goto L2d
            androidx.constraintlayout.motion.widget.r$b r3 = r6.f5598c
            int r3 = androidx.constraintlayout.motion.widget.r.b.c(r3)
            if (r3 != r7) goto L2d
            goto L6c
        L2d:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.r$b> r3 = r6.f5600e
            java.util.Iterator r3 = r3.iterator()
        L33:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L6d
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.r$b r4 = (androidx.constraintlayout.motion.widget.r.b) r4
            int r5 = androidx.constraintlayout.motion.widget.r.b.a(r4)
            if (r5 != r2) goto L4b
            int r5 = androidx.constraintlayout.motion.widget.r.b.c(r4)
            if (r5 == r0) goto L57
        L4b:
            int r5 = androidx.constraintlayout.motion.widget.r.b.a(r4)
            if (r5 != r8) goto L33
            int r5 = androidx.constraintlayout.motion.widget.r.b.c(r4)
            if (r5 != r7) goto L33
        L57:
            r6.f5598c = r4
            if (r4 == 0) goto L6c
            androidx.constraintlayout.motion.widget.s r7 = androidx.constraintlayout.motion.widget.r.b.l(r4)
            if (r7 == 0) goto L6c
            androidx.constraintlayout.motion.widget.r$b r7 = r6.f5598c
            androidx.constraintlayout.motion.widget.s r7 = androidx.constraintlayout.motion.widget.r.b.l(r7)
            boolean r8 = r6.f5612q
            r7.x(r8)
        L6c:
            return
        L6d:
            androidx.constraintlayout.motion.widget.r$b r7 = r6.f5601f
            java.util.ArrayList<androidx.constraintlayout.motion.widget.r$b> r3 = r6.f5602g
            java.util.Iterator r3 = r3.iterator()
        L75:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L89
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.r$b r4 = (androidx.constraintlayout.motion.widget.r.b) r4
            int r5 = androidx.constraintlayout.motion.widget.r.b.a(r4)
            if (r5 != r8) goto L75
            r7 = r4
            goto L75
        L89:
            androidx.constraintlayout.motion.widget.r$b r8 = new androidx.constraintlayout.motion.widget.r$b
            r8.<init>(r6, r7)
            androidx.constraintlayout.motion.widget.r.b.d(r8, r0)
            androidx.constraintlayout.motion.widget.r.b.b(r8, r2)
            if (r0 == r1) goto L9b
            java.util.ArrayList<androidx.constraintlayout.motion.widget.r$b> r7 = r6.f5600e
            r7.add(r8)
        L9b:
            r6.f5598c = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.r.W(int, int):void");
    }

    public void X(b bVar) {
        this.f5598c = bVar;
        if (bVar == null || bVar.f5629l == null) {
            return;
        }
        this.f5598c.f5629l.x(this.f5612q);
    }

    void Y() {
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return;
        }
        this.f5598c.f5629l.z();
    }

    boolean a0() {
        Iterator<b> it = this.f5600e.iterator();
        while (it.hasNext()) {
            if (it.next().f5629l != null) {
                return true;
            }
        }
        b bVar = this.f5598c;
        return (bVar == null || bVar.f5629l == null) ? false : true;
    }

    public void b0(int i11, View... viewArr) {
        this.f5613r.h(i11, viewArr);
    }

    public void f(p pVar, int i11) {
        for (b bVar : this.f5600e) {
            if (bVar.f5630m.size() > 0) {
                Iterator it = bVar.f5630m.iterator();
                while (it.hasNext()) {
                    ((b.a) it.next()).c(pVar);
                }
            }
        }
        for (b bVar2 : this.f5602g) {
            if (bVar2.f5630m.size() > 0) {
                Iterator it2 = bVar2.f5630m.iterator();
                while (it2.hasNext()) {
                    ((b.a) it2.next()).c(pVar);
                }
            }
        }
        for (b bVar3 : this.f5600e) {
            if (bVar3.f5630m.size() > 0) {
                Iterator it3 = bVar3.f5630m.iterator();
                while (it3.hasNext()) {
                    ((b.a) it3.next()).a(pVar, i11, bVar3);
                }
            }
        }
        for (b bVar4 : this.f5602g) {
            if (bVar4.f5630m.size() > 0) {
                Iterator it4 = bVar4.f5630m.iterator();
                while (it4.hasNext()) {
                    ((b.a) it4.next()).a(pVar, i11, bVar4);
                }
            }
        }
    }

    boolean g(p pVar, int i11) {
        b bVar;
        if (I() || this.f5599d) {
            return false;
        }
        for (b bVar2 : this.f5600e) {
            if (bVar2.f5631n != 0 && ((bVar = this.f5598c) != bVar2 || !bVar.D(2))) {
                if (i11 == bVar2.f5621d && (bVar2.f5631n == 4 || bVar2.f5631n == 2)) {
                    p.k kVar = p.k.FINISHED;
                    pVar.setState(kVar);
                    pVar.setTransition(bVar2);
                    if (bVar2.f5631n == 4) {
                        pVar.h0();
                        pVar.setState(p.k.SETUP);
                        pVar.setState(p.k.MOVING);
                    } else {
                        pVar.setProgress(1.0f);
                        pVar.N(true);
                        pVar.setState(p.k.SETUP);
                        pVar.setState(p.k.MOVING);
                        pVar.setState(kVar);
                        pVar.b0();
                    }
                    return true;
                }
                if (i11 == bVar2.f5620c && (bVar2.f5631n == 3 || bVar2.f5631n == 1)) {
                    p.k kVar2 = p.k.FINISHED;
                    pVar.setState(kVar2);
                    pVar.setTransition(bVar2);
                    if (bVar2.f5631n == 3) {
                        pVar.j0();
                        pVar.setState(p.k.SETUP);
                        pVar.setState(p.k.MOVING);
                    } else {
                        pVar.setProgress(0.0f);
                        pVar.N(true);
                        pVar.setState(p.k.SETUP);
                        pVar.setState(p.k.MOVING);
                        pVar.setState(kVar2);
                        pVar.b0();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public b h(int i11, float f11, float f12, MotionEvent motionEvent) {
        if (i11 == -1) {
            return this.f5598c;
        }
        List<b> listG = G(i11);
        RectF rectF = new RectF();
        float f13 = 0.0f;
        b bVar = null;
        for (b bVar2 : listG) {
            if (!bVar2.f5632o && bVar2.f5629l != null) {
                bVar2.f5629l.x(this.f5612q);
                RectF rectFP = bVar2.f5629l.p(this.f5596a, rectF);
                if (rectFP == null || motionEvent == null || rectFP.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF rectFF = bVar2.f5629l.f(this.f5596a, rectF);
                    if (rectFF == null || motionEvent == null || rectFF.contains(motionEvent.getX(), motionEvent.getY())) {
                        float fA = bVar2.f5629l.a(f11, f12);
                        if (bVar2.f5629l.f5650l && motionEvent != null) {
                            fA = ((float) (Math.atan2(f12 + r10, f11 + r9) - Math.atan2(motionEvent.getX() - bVar2.f5629l.f5647i, motionEvent.getY() - bVar2.f5629l.f5648j))) * 10.0f;
                        }
                        float f14 = fA * (bVar2.f5620c == i11 ? -1.0f : 1.1f);
                        if (f14 > f13) {
                            bVar = bVar2;
                            f13 = f14;
                        }
                    }
                }
            }
        }
        return bVar;
    }

    public int i() {
        b bVar = this.f5598c;
        if (bVar != null) {
            return bVar.f5633p;
        }
        return -1;
    }

    int j() {
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return 0;
        }
        return this.f5598c.f5629l.d();
    }

    androidx.constraintlayout.widget.d k(int i11) {
        return l(i11, -1, -1);
    }

    androidx.constraintlayout.widget.d l(int i11, int i12, int i13) {
        int iC;
        androidx.constraintlayout.widget.l lVar = this.f5597b;
        if (lVar != null && (iC = lVar.c(i11, i12, i13)) != -1) {
            i11 = iC;
        }
        if (this.f5603h.get(i11) != null) {
            return this.f5603h.get(i11);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + androidx.constraintlayout.motion.widget.a.c(this.f5596a.getContext(), i11) + " In MotionScene");
        SparseArray<androidx.constraintlayout.widget.d> sparseArray = this.f5603h;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    public int[] m() {
        int size = this.f5603h.size();
        int[] iArr = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr[i11] = this.f5603h.keyAt(i11);
        }
        return iArr;
    }

    public ArrayList<b> n() {
        return this.f5600e;
    }

    public int o() {
        b bVar = this.f5598c;
        return bVar != null ? bVar.f5625h : this.f5606k;
    }

    int p() {
        b bVar = this.f5598c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f5620c;
    }

    public Interpolator r() {
        int i11 = this.f5598c.f5622e;
        if (i11 == -2) {
            return AnimationUtils.loadInterpolator(this.f5596a.getContext(), this.f5598c.f5624g);
        }
        if (i11 == -1) {
            return new a(r6.c.c(this.f5598c.f5623f));
        }
        if (i11 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i11 == 1) {
            return new AccelerateInterpolator();
        }
        if (i11 == 2) {
            return new DecelerateInterpolator();
        }
        if (i11 == 4) {
            return new BounceInterpolator();
        }
        if (i11 == 5) {
            return new OvershootInterpolator();
        }
        if (i11 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public void s(m mVar) {
        b bVar = this.f5598c;
        if (bVar != null) {
            Iterator it = bVar.f5628k.iterator();
            while (it.hasNext()) {
                ((g) it.next()).b(mVar);
            }
        } else {
            b bVar2 = this.f5601f;
            if (bVar2 != null) {
                Iterator it2 = bVar2.f5628k.iterator();
                while (it2.hasNext()) {
                    ((g) it2.next()).b(mVar);
                }
            }
        }
    }

    float t() {
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return 0.0f;
        }
        return this.f5598c.f5629l.g();
    }

    float u() {
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return 0.0f;
        }
        return this.f5598c.f5629l.h();
    }

    boolean v() {
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return false;
        }
        return this.f5598c.f5629l.i();
    }

    float w(float f11, float f12) {
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return 0.0f;
        }
        return this.f5598c.f5629l.j(f11, f12);
    }

    int y() {
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return 0;
        }
        return this.f5598c.f5629l.k();
    }

    float z() {
        b bVar = this.f5598c;
        if (bVar == null || bVar.f5629l == null) {
            return 0.0f;
        }
        return this.f5598c.f5629l.l();
    }

    /* JADX INFO: compiled from: MotionScene.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f5618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f5620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f5621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5622e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f5623f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5624g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f5625h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f5626i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final r f5627j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private ArrayList<g> f5628k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private s f5629l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ArrayList<a> f5630m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f5631n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f5632o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f5633p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f5634q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f5635r;

        /* JADX INFO: compiled from: MotionScene.java */
        public static class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f5636a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f5637b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f5638c;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.f5637b = -1;
                this.f5638c = 17;
                this.f5636a = bVar;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.j.f6198x8);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i11 = 0; i11 < indexCount; i11++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i11);
                    if (index == androidx.constraintlayout.widget.j.f6220z8) {
                        this.f5637b = typedArrayObtainStyledAttributes.getResourceId(index, this.f5637b);
                    } else if (index == androidx.constraintlayout.widget.j.f6209y8) {
                        this.f5638c = typedArrayObtainStyledAttributes.getInt(index, this.f5638c);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            public void a(p pVar, int i11, b bVar) {
                int i12 = this.f5637b;
                View viewFindViewById = pVar;
                if (i12 != -1) {
                    viewFindViewById = pVar.findViewById(i12);
                }
                if (viewFindViewById == null) {
                    Log.e("MotionScene", "OnClick could not find id " + this.f5637b);
                    return;
                }
                int i13 = bVar.f5621d;
                int i14 = bVar.f5620c;
                if (i13 == -1) {
                    viewFindViewById.setOnClickListener(this);
                    return;
                }
                int i15 = this.f5638c;
                boolean z11 = false;
                boolean z12 = ((i15 & 1) != 0 && i11 == i13) | ((i15 & 1) != 0 && i11 == i13) | ((i15 & 256) != 0 && i11 == i13) | ((i15 & 16) != 0 && i11 == i14);
                if ((i15 & 4096) != 0 && i11 == i14) {
                    z11 = true;
                }
                if (z12 || z11) {
                    viewFindViewById.setOnClickListener(this);
                }
            }

            boolean b(b bVar, p pVar) {
                b bVar2 = this.f5636a;
                if (bVar2 == bVar) {
                    return true;
                }
                int i11 = bVar2.f5620c;
                int i12 = this.f5636a.f5621d;
                if (i12 == -1) {
                    return pVar.f5490f != i11;
                }
                int i13 = pVar.f5490f;
                return i13 == i12 || i13 == i11;
            }

            public void c(p pVar) {
                int i11 = this.f5637b;
                if (i11 == -1) {
                    return;
                }
                View viewFindViewById = pVar.findViewById(i11);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(null);
                    return;
                }
                Log.e("MotionScene", " (*)  could not find id " + this.f5637b);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                p pVar = this.f5636a.f5627j.f5596a;
                if (pVar.Z()) {
                    if (this.f5636a.f5621d == -1) {
                        int currentState = pVar.getCurrentState();
                        if (currentState == -1) {
                            pVar.k0(this.f5636a.f5620c);
                            return;
                        }
                        b bVar = new b(this.f5636a.f5627j, this.f5636a);
                        bVar.f5621d = currentState;
                        bVar.f5620c = this.f5636a.f5620c;
                        pVar.setTransition(bVar);
                        pVar.h0();
                        return;
                    }
                    b bVar2 = this.f5636a.f5627j.f5598c;
                    int i11 = this.f5638c;
                    boolean z11 = false;
                    boolean z12 = ((i11 & 1) == 0 && (i11 & 256) == 0) ? false : true;
                    boolean z13 = ((i11 & 16) == 0 && (i11 & 4096) == 0) ? false : true;
                    if (z12 && z13) {
                        b bVar3 = this.f5636a.f5627j.f5598c;
                        b bVar4 = this.f5636a;
                        if (bVar3 != bVar4) {
                            pVar.setTransition(bVar4);
                        }
                        if (pVar.getCurrentState() != pVar.getEndState() && pVar.getProgress() <= 0.5f) {
                            z13 = false;
                            z11 = z12;
                        }
                    } else {
                        z11 = z12;
                    }
                    if (b(bVar2, pVar)) {
                        if (z11 && (this.f5638c & 1) != 0) {
                            pVar.setTransition(this.f5636a);
                            pVar.h0();
                            return;
                        }
                        if (z13 && (this.f5638c & 16) != 0) {
                            pVar.setTransition(this.f5636a);
                            pVar.j0();
                        } else if (z11 && (this.f5638c & 256) != 0) {
                            pVar.setTransition(this.f5636a);
                            pVar.setProgress(1.0f);
                        } else {
                            if (!z13 || (this.f5638c & 4096) == 0) {
                                return;
                            }
                            pVar.setTransition(this.f5636a);
                            pVar.setProgress(0.0f);
                        }
                    }
                }
            }
        }

        b(r rVar, b bVar) {
            this.f5618a = -1;
            this.f5619b = false;
            this.f5620c = -1;
            this.f5621d = -1;
            this.f5622e = 0;
            this.f5623f = null;
            this.f5624g = -1;
            this.f5625h = Constants.MINIMAL_ERROR_STATUS_CODE;
            this.f5626i = 0.0f;
            this.f5628k = new ArrayList<>();
            this.f5629l = null;
            this.f5630m = new ArrayList<>();
            this.f5631n = 0;
            this.f5632o = false;
            this.f5633p = -1;
            this.f5634q = 0;
            this.f5635r = 0;
            this.f5627j = rVar;
            this.f5625h = rVar.f5606k;
            if (bVar != null) {
                this.f5633p = bVar.f5633p;
                this.f5622e = bVar.f5622e;
                this.f5623f = bVar.f5623f;
                this.f5624g = bVar.f5624g;
                this.f5625h = bVar.f5625h;
                this.f5628k = bVar.f5628k;
                this.f5626i = bVar.f5626i;
                this.f5634q = bVar.f5634q;
            }
        }

        private void v(r rVar, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArray.getIndex(i11);
                if (index == androidx.constraintlayout.widget.j.f6177v9) {
                    this.f5620c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f5620c);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
                        dVar.C(context, this.f5620c);
                        rVar.f5603h.append(this.f5620c, dVar);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f5620c = rVar.L(context, this.f5620c);
                    }
                } else if (index == androidx.constraintlayout.widget.j.f6188w9) {
                    this.f5621d = typedArray.getResourceId(index, this.f5621d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f5621d);
                    if ("layout".equals(resourceTypeName2)) {
                        androidx.constraintlayout.widget.d dVar2 = new androidx.constraintlayout.widget.d();
                        dVar2.C(context, this.f5621d);
                        rVar.f5603h.append(this.f5621d, dVar2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f5621d = rVar.L(context, this.f5621d);
                    }
                } else if (index == androidx.constraintlayout.widget.j.f6221z9) {
                    int i12 = typedArray.peekValue(index).type;
                    if (i12 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.f5624g = resourceId;
                        if (resourceId != -1) {
                            this.f5622e = -2;
                        }
                    } else if (i12 == 3) {
                        String string = typedArray.getString(index);
                        this.f5623f = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.f5624g = typedArray.getResourceId(index, -1);
                                this.f5622e = -2;
                            } else {
                                this.f5622e = -1;
                            }
                        }
                    } else {
                        this.f5622e = typedArray.getInteger(index, this.f5622e);
                    }
                } else if (index == androidx.constraintlayout.widget.j.f6199x9) {
                    int i13 = typedArray.getInt(index, this.f5625h);
                    this.f5625h = i13;
                    if (i13 < 8) {
                        this.f5625h = 8;
                    }
                } else if (index == androidx.constraintlayout.widget.j.B9) {
                    this.f5626i = typedArray.getFloat(index, this.f5626i);
                } else if (index == androidx.constraintlayout.widget.j.f6166u9) {
                    this.f5631n = typedArray.getInteger(index, this.f5631n);
                } else if (index == androidx.constraintlayout.widget.j.f6155t9) {
                    this.f5618a = typedArray.getResourceId(index, this.f5618a);
                } else if (index == androidx.constraintlayout.widget.j.C9) {
                    this.f5632o = typedArray.getBoolean(index, this.f5632o);
                } else if (index == androidx.constraintlayout.widget.j.A9) {
                    this.f5633p = typedArray.getInteger(index, -1);
                } else if (index == androidx.constraintlayout.widget.j.f6210y9) {
                    this.f5634q = typedArray.getInteger(index, 0);
                } else if (index == androidx.constraintlayout.widget.j.D9) {
                    this.f5635r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f5621d == -1) {
                this.f5619b = true;
            }
        }

        private void w(r rVar, Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.j.f6144s9);
            v(rVar, context, typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }

        public int A() {
            return this.f5621d;
        }

        public s B() {
            return this.f5629l;
        }

        public boolean C() {
            return !this.f5632o;
        }

        public boolean D(int i11) {
            return (i11 & this.f5635r) != 0;
        }

        public void E(int i11) {
            this.f5625h = Math.max(i11, 8);
        }

        public void F(int i11, String str, int i12) {
            this.f5622e = i11;
            this.f5623f = str;
            this.f5624g = i12;
        }

        public void G(int i11) {
            this.f5633p = i11;
        }

        public void t(g gVar) {
            this.f5628k.add(gVar);
        }

        public void u(Context context, XmlPullParser xmlPullParser) {
            this.f5630m.add(new a(context, this, xmlPullParser));
        }

        public int x() {
            return this.f5631n;
        }

        public int y() {
            return this.f5620c;
        }

        public int z() {
            return this.f5634q;
        }

        public b(int i11, r rVar, int i12, int i13) {
            this.f5618a = -1;
            this.f5619b = false;
            this.f5620c = -1;
            this.f5621d = -1;
            this.f5622e = 0;
            this.f5623f = null;
            this.f5624g = -1;
            this.f5625h = Constants.MINIMAL_ERROR_STATUS_CODE;
            this.f5626i = 0.0f;
            this.f5628k = new ArrayList<>();
            this.f5629l = null;
            this.f5630m = new ArrayList<>();
            this.f5631n = 0;
            this.f5632o = false;
            this.f5633p = -1;
            this.f5634q = 0;
            this.f5635r = 0;
            this.f5618a = i11;
            this.f5627j = rVar;
            this.f5621d = i12;
            this.f5620c = i13;
            this.f5625h = rVar.f5606k;
            this.f5634q = rVar.f5607l;
        }

        b(r rVar, Context context, XmlPullParser xmlPullParser) {
            this.f5618a = -1;
            this.f5619b = false;
            this.f5620c = -1;
            this.f5621d = -1;
            this.f5622e = 0;
            this.f5623f = null;
            this.f5624g = -1;
            this.f5625h = Constants.MINIMAL_ERROR_STATUS_CODE;
            this.f5626i = 0.0f;
            this.f5628k = new ArrayList<>();
            this.f5629l = null;
            this.f5630m = new ArrayList<>();
            this.f5631n = 0;
            this.f5632o = false;
            this.f5633p = -1;
            this.f5634q = 0;
            this.f5635r = 0;
            this.f5625h = rVar.f5606k;
            this.f5634q = rVar.f5607l;
            this.f5627j = rVar;
            w(rVar, context, Xml.asAttributeSet(xmlPullParser));
        }
    }
}
