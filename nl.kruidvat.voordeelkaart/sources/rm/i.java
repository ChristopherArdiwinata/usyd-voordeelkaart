package rm;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import f2.a0;
import hm.g0;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import km.o;
import km.t;
import om.b;
import org.json.HTTP;
import pm.k;
import pm.l;
import pm.m;
import qm.q;
import qm.u;

/* JADX INFO: compiled from: TextLayer.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends rm.b {
    private final StringBuilder E;
    private final StringBuilder F;
    private final StringBuilder G;
    private final StringBuilder H;
    private final RectF I;
    private final Matrix J;
    private final Paint K;
    private final Paint L;
    private final Map<om.d, List<jm.d>> M;
    private final a0<String> N;
    private final List<String> O;
    private final List<d> P;
    private final o Q;
    private final hm.a0 R;
    private final hm.f S;
    private u T;
    private km.a<Integer, Integer> U;
    private km.a<Integer, Integer> V;
    private km.a<Integer, Integer> W;
    private km.a<Integer, Integer> X;
    private km.a<Float, Float> Y;
    private km.a<Float, Float> Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private km.a<Float, Float> f66065a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private km.a<Float, Float> f66066b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private km.a<Integer, Integer> f66067c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private km.a<Float, Float> f66068d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private km.a<Typeface, Typeface> f66069e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private km.a<Integer, Integer> f66070f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private km.a<Integer, Integer> f66071g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private km.a<Integer, Integer> f66072h0;

    /* JADX INFO: compiled from: TextLayer.java */
    class a extends Paint {
        a(int i11) {
            super(i11);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    class b extends Paint {
        b(int i11) {
            super(i11);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f66075a;

        static {
            int[] iArr = new int[b.a.values().length];
            f66075a = iArr;
            try {
                iArr[b.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66075a[b.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f66075a[b.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    i(hm.a0 a0Var, e eVar) {
        l lVar;
        l lVar2;
        pm.d dVar;
        l lVar3;
        pm.d dVar2;
        l lVar4;
        pm.d dVar3;
        m mVar;
        pm.d dVar4;
        m mVar2;
        pm.b bVar;
        m mVar3;
        pm.b bVar2;
        m mVar4;
        pm.a aVar;
        m mVar5;
        pm.a aVar2;
        super(a0Var, eVar);
        this.E = new StringBuilder(2);
        this.F = new StringBuilder(0);
        this.G = new StringBuilder(0);
        this.H = new StringBuilder(0);
        this.I = new RectF();
        this.J = new Matrix();
        this.K = new a(1);
        this.L = new b(1);
        this.M = new HashMap();
        this.N = new a0<>();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.T = u.INDEX;
        this.R = a0Var;
        this.S = eVar.c();
        o oVarA = eVar.t().a();
        this.Q = oVarA;
        oVarA.a(this);
        j(oVarA);
        k kVarU = eVar.u();
        if (kVarU != null && (mVar5 = kVarU.f61637a) != null && (aVar2 = mVar5.f61643a) != null) {
            km.a<Integer, Integer> aVarA = aVar2.a();
            this.U = aVarA;
            aVarA.a(this);
            j(this.U);
        }
        if (kVarU != null && (mVar4 = kVarU.f61637a) != null && (aVar = mVar4.f61644b) != null) {
            km.a<Integer, Integer> aVarA2 = aVar.a();
            this.W = aVarA2;
            aVarA2.a(this);
            j(this.W);
        }
        if (kVarU != null && (mVar3 = kVarU.f61637a) != null && (bVar2 = mVar3.f61645c) != null) {
            km.d dVarA = bVar2.a();
            this.Y = dVarA;
            dVarA.a(this);
            j(this.Y);
        }
        if (kVarU != null && (mVar2 = kVarU.f61637a) != null && (bVar = mVar2.f61646d) != null) {
            km.d dVarA2 = bVar.a();
            this.f66065a0 = dVarA2;
            dVarA2.a(this);
            j(this.f66065a0);
        }
        if (kVarU != null && (mVar = kVarU.f61637a) != null && (dVar4 = mVar.f61647e) != null) {
            km.a<Integer, Integer> aVarA3 = dVar4.a();
            this.f66067c0 = aVarA3;
            aVarA3.a(this);
            j(this.f66067c0);
        }
        if (kVarU != null && (lVar4 = kVarU.f61638b) != null && (dVar3 = lVar4.f61639a) != null) {
            km.a<Integer, Integer> aVarA4 = dVar3.a();
            this.f66070f0 = aVarA4;
            aVarA4.a(this);
            j(this.f66070f0);
        }
        if (kVarU != null && (lVar3 = kVarU.f61638b) != null && (dVar2 = lVar3.f61640b) != null) {
            km.a<Integer, Integer> aVarA5 = dVar2.a();
            this.f66071g0 = aVarA5;
            aVarA5.a(this);
            j(this.f66071g0);
        }
        if (kVarU != null && (lVar2 = kVarU.f61638b) != null && (dVar = lVar2.f61641c) != null) {
            km.a<Integer, Integer> aVarA6 = dVar.a();
            this.f66072h0 = aVarA6;
            aVarA6.a(this);
            j(this.f66072h0);
        }
        if (kVarU == null || (lVar = kVarU.f61638b) == null) {
            return;
        }
        this.T = lVar.f61642d;
    }

    private String P(String str, int i11) {
        int iCodePointAt = str.codePointAt(i11);
        int iCharCount = Character.charCount(iCodePointAt) + i11;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!f0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j11 = iCodePointAt;
        if (this.N.c(j11)) {
            return this.N.d(j11);
        }
        this.E.setLength(0);
        while (i11 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i11);
            this.E.appendCodePoint(iCodePointAt3);
            i11 += Character.charCount(iCodePointAt3);
        }
        String string = this.E.toString();
        this.N.k(j11, string);
        return string;
    }

    private void Q(om.b bVar, int i11, int i12) {
        km.a<Integer, Integer> aVar = this.V;
        if (aVar != null) {
            this.K.setColor(aVar.h().intValue());
        } else if (this.U == null || !d0(i12)) {
            this.K.setColor(bVar.f58263h);
        } else {
            this.K.setColor(this.U.h().intValue());
        }
        km.a<Integer, Integer> aVar2 = this.X;
        if (aVar2 != null) {
            this.L.setColor(aVar2.h().intValue());
        } else if (this.W == null || !d0(i12)) {
            this.L.setColor(bVar.f58264i);
        } else {
            this.L.setColor(this.W.h().intValue());
        }
        int iIntValue = 100;
        int iIntValue2 = this.f66034x.k() == null ? 100 : this.f66034x.k().h().intValue();
        if (this.f66067c0 != null && d0(i12)) {
            iIntValue = this.f66067c0.h().intValue();
        }
        int iRound = Math.round(((((iIntValue2 * 255.0f) / 100.0f) * (iIntValue / 100.0f)) * i11) / 255.0f);
        this.K.setAlpha(iRound);
        this.L.setAlpha(iRound);
        km.a<Float, Float> aVar3 = this.Z;
        if (aVar3 != null) {
            this.L.setStrokeWidth(aVar3.h().floatValue());
        } else if (this.Y == null || !d0(i12)) {
            this.L.setStrokeWidth(bVar.f58265j * vm.m.e());
        } else {
            this.L.setStrokeWidth(this.Y.h().floatValue());
        }
    }

    private void R(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private void S(om.d dVar, float f11, om.b bVar, Canvas canvas, int i11, int i12) {
        Q(bVar, i12, i11);
        List<jm.d> listA0 = a0(dVar);
        for (int i13 = 0; i13 < listA0.size(); i13++) {
            Path path = listA0.get(i13).getPath();
            path.computeBounds(this.I, false);
            this.J.reset();
            this.J.preTranslate(0.0f, (-bVar.f58262g) * vm.m.e());
            this.J.preScale(f11, f11);
            path.transform(this.J);
            if (bVar.f58266k) {
                V(path, this.K, canvas);
                V(path, this.L, canvas);
            } else {
                V(path, this.L, canvas);
                V(path, this.K, canvas);
            }
        }
    }

    private void T(String str, om.b bVar, Canvas canvas, int i11, int i12) {
        Q(bVar, i12, i11);
        if (bVar.f58266k) {
            R(str, this.K, canvas);
            R(str, this.L, canvas);
        } else {
            R(str, this.L, canvas);
            R(str, this.K, canvas);
        }
    }

    private void U(String str, om.b bVar, Canvas canvas, float f11, int i11, int i12) {
        this.O.clear();
        int length = 0;
        while (length < str.length()) {
            String strP = P(str, length);
            this.O.add(strP);
            length += strP.length();
        }
        int i13 = 0;
        while (i13 < this.O.size()) {
            this.F.setLength(0);
            this.F.append(this.O.get(i13));
            int i14 = i13 + 1;
            while (i14 < this.O.size()) {
                String str2 = this.O.get(i14);
                if (e0(str2)) {
                    this.F.insert(0, str2);
                    i14++;
                }
            }
            String string = this.F.toString();
            om.b bVar2 = bVar;
            T(string, bVar2, canvas, i11 + i13, i12);
            canvas.translate(this.K.measureText(string) + f11, 0.0f);
            i13 = i14;
            bVar = bVar2;
        }
    }

    private void V(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void W(String str, om.b bVar, om.c cVar, Canvas canvas, float f11, float f12, float f13, int i11) {
        om.b bVar2;
        Canvas canvas2;
        float f14;
        int i12;
        int i13 = 0;
        while (i13 < str.length()) {
            om.d dVarE = this.S.c().e(om.d.c(str.charAt(i13), cVar.a(), cVar.c()));
            if (dVarE == null) {
                bVar2 = bVar;
                canvas2 = canvas;
                f14 = f12;
                i12 = i11;
            } else {
                bVar2 = bVar;
                canvas2 = canvas;
                f14 = f12;
                i12 = i11;
                S(dVarE, f14, bVar2, canvas2, i13, i12);
                canvas2.translate((((float) dVarE.b()) * f14 * vm.m.e()) + f13, 0.0f);
            }
            i13++;
            f12 = f14;
            bVar = bVar2;
            canvas = canvas2;
            i11 = i12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void X(om.b r18, om.c r19, android.graphics.Canvas r20, int r21) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rm.i.X(om.b, om.c, android.graphics.Canvas, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Y(om.b r17, android.graphics.Matrix r18, om.c r19, android.graphics.Canvas r20, int r21) {
        /*
            r16 = this;
            r0 = r16
            r7 = r17
            km.a<java.lang.Float, java.lang.Float> r1 = r0.f66068d0
            if (r1 == 0) goto L13
            java.lang.Object r1 = r1.h()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L15
        L13:
            float r1 = r7.f58258c
        L15:
            r2 = 1120403456(0x42c80000, float:100.0)
            float r4 = r1 / r2
            float r8 = vm.m.g(r18)
            java.lang.String r1 = r7.f58256a
            java.util.List r9 = r0.b0(r1)
            int r10 = r9.size()
            int r1 = r7.f58260e
            float r1 = (float) r1
            r2 = 1092616192(0x41200000, float:10.0)
            float r1 = r1 / r2
            km.a<java.lang.Float, java.lang.Float> r2 = r0.f66066b0
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r2.h()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
        L3b:
            float r1 = r1 + r2
        L3c:
            r5 = r1
            goto L4d
        L3e:
            km.a<java.lang.Float, java.lang.Float> r2 = r0.f66065a0
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r2.h()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            goto L3b
        L4d:
            r11 = 0
            r1 = -1
            r12 = r1
            r13 = r11
        L51:
            if (r13 >= r10) goto Lb0
            java.lang.Object r1 = r9.get(r13)
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r2 = r7.f58268m
            if (r2 != 0) goto L5f
            r2 = 0
            goto L61
        L5f:
            float r2 = r2.x
        L61:
            r6 = 1
            r3 = r19
            java.util.List r14 = r0.i0(r1, r2, r3, r4, r5, r6)
            r15 = r11
        L69:
            int r1 = r14.size()
            if (r15 >= r1) goto La6
            java.lang.Object r1 = r14.get(r15)
            rm.i$d r1 = (rm.i.d) r1
            int r12 = r12 + 1
            r20.save()
            float r2 = rm.i.d.a(r1)
            r3 = r20
            boolean r2 = r0.g0(r3, r7, r12, r2)
            if (r2 == 0) goto L98
            java.lang.String r1 = rm.i.d.b(r1)
            r6 = r4
            r2 = r7
            r4 = r3
            r7 = r5
            r5 = r8
            r3 = r19
            r8 = r21
            r0.W(r1, r2, r3, r4, r5, r6, r7, r8)
            r4 = r6
            goto L9a
        L98:
            r7 = r5
            r5 = r8
        L9a:
            r20.restore()
            int r15 = r15 + 1
            r0 = r16
            r8 = r5
            r5 = r7
            r7 = r17
            goto L69
        La6:
            r7 = r5
            r5 = r8
            int r13 = r13 + 1
            r0 = r16
            r5 = r7
            r7 = r17
            goto L51
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rm.i.Y(om.b, android.graphics.Matrix, om.c, android.graphics.Canvas, int):void");
    }

    private d Z(int i11) {
        for (int size = this.P.size(); size < i11; size++) {
            this.P.add(new d(null));
        }
        return this.P.get(i11 - 1);
    }

    private List<jm.d> a0(om.d dVar) {
        if (this.M.containsKey(dVar)) {
            return this.M.get(dVar);
        }
        List<q> listA = dVar.a();
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new jm.d(this.R, this, listA.get(i11), this.S));
        }
        this.M.put(dVar, arrayList);
        return arrayList;
    }

    private List<String> b0(String str) {
        return Arrays.asList(str.replaceAll(HTTP.CRLF, "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private Typeface c0(om.c cVar) {
        Typeface typefaceH;
        km.a<Typeface, Typeface> aVar = this.f66069e0;
        if (aVar != null && (typefaceH = aVar.h()) != null) {
            return typefaceH;
        }
        Typeface typefaceN = this.R.N(cVar);
        return typefaceN != null ? typefaceN : cVar.d();
    }

    private boolean d0(int i11) {
        int length = this.Q.h().f58256a.length();
        km.a<Integer, Integer> aVar = this.f66070f0;
        if (aVar == null || this.f66071g0 == null) {
            return true;
        }
        int iMin = Math.min(aVar.h().intValue(), this.f66071g0.h().intValue());
        int iMax = Math.max(this.f66070f0.h().intValue(), this.f66071g0.h().intValue());
        km.a<Integer, Integer> aVar2 = this.f66072h0;
        if (aVar2 != null) {
            int iIntValue = aVar2.h().intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.T == u.INDEX) {
            return i11 >= iMin && i11 < iMax;
        }
        float f11 = (i11 / length) * 100.0f;
        return f11 >= ((float) iMin) && f11 < ((float) iMax);
    }

    private boolean e0(String str) {
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (Character.getDirectionality(str.codePointAt(i11)) == 2) {
                return true;
            }
        }
        return false;
    }

    private boolean f0(int i11) {
        return Character.getType(i11) == 16 || Character.getType(i11) == 27 || Character.getType(i11) == 6 || Character.getType(i11) == 28 || Character.getType(i11) == 8 || Character.getType(i11) == 19;
    }

    private boolean g0(Canvas canvas, om.b bVar, int i11, float f11) {
        PointF pointF = bVar.f58267l;
        PointF pointF2 = bVar.f58268m;
        float fE = vm.m.e();
        float f12 = (i11 * bVar.f58261f * fE) + (pointF == null ? 0.0f : (bVar.f58261f * fE) + pointF.y);
        if (this.R.z() && pointF2 != null && pointF != null && f12 >= pointF.y + pointF2.y + bVar.f58258c) {
            return false;
        }
        float f13 = pointF == null ? 0.0f : pointF.x;
        float f14 = pointF2 != null ? pointF2.x : 0.0f;
        int i12 = c.f66075a[bVar.f58259d.ordinal()];
        if (i12 == 1) {
            canvas.translate(f13, f12);
        } else if (i12 == 2) {
            canvas.translate((f13 + f14) - f11, f12);
        } else if (i12 == 3) {
            canvas.translate((f13 + (f14 / 2.0f)) - (f11 / 2.0f), f12);
        }
        return true;
    }

    private String h0(String str) {
        Bidi bidi = new Bidi(str, -2);
        int runCount = bidi.getRunCount();
        byte[] bArr = new byte[runCount];
        Integer[] numArr = new Integer[runCount];
        for (int i11 = 0; i11 < runCount; i11++) {
            bArr[i11] = (byte) bidi.getRunLevel(i11);
            numArr[i11] = Integer.valueOf(i11);
        }
        Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
        this.G.setLength(0);
        for (int i12 = 0; i12 < runCount; i12++) {
            int iIntValue = numArr[i12].intValue();
            int runStart = bidi.getRunStart(iIntValue);
            int runLimit = bidi.getRunLimit(iIntValue);
            int runLevel = bidi.getRunLevel(iIntValue);
            String strSubstring = str.substring(runStart, runLimit);
            if ((runLevel & 1) == 0) {
                this.G.append(strSubstring);
            } else {
                this.H.setLength(0);
                int length = 0;
                while (length < strSubstring.length()) {
                    String strP = P(strSubstring, length);
                    this.H.insert(0, strP);
                    length += strP.length();
                }
                this.G.append((CharSequence) this.H);
            }
        }
        return this.G.toString();
    }

    private List<d> i0(String str, float f11, om.c cVar, float f12, float f13, boolean z11) {
        float fMeasureText;
        int i11 = 0;
        int i12 = 0;
        boolean z12 = false;
        int i13 = 0;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        for (int i14 = 0; i14 < str.length(); i14++) {
            char cCharAt = str.charAt(i14);
            if (z11) {
                om.d dVarE = this.S.c().e(om.d.c(cCharAt, cVar.a(), cVar.c()));
                if (dVarE != null) {
                    fMeasureText = ((float) dVarE.b()) * f12 * vm.m.e();
                }
            } else {
                fMeasureText = this.K.measureText(str.substring(i14, i14 + 1));
            }
            float f17 = fMeasureText + f13;
            if (cCharAt == ' ') {
                z12 = true;
                f16 = f17;
            } else if (z12) {
                z12 = false;
                i13 = i14;
                f15 = f17;
            } else {
                f15 += f17;
            }
            f14 += f17;
            if (f11 > 0.0f && f14 >= f11 && cCharAt != ' ') {
                i11++;
                d dVarZ = Z(i11);
                if (i13 == i12) {
                    dVarZ.c(str.substring(i12, i14).trim(), (f14 - f17) - ((r9.length() - r7.length()) * f16));
                    i12 = i14;
                    i13 = i12;
                    f14 = f17;
                    f15 = f14;
                } else {
                    dVarZ.c(str.substring(i12, i13 - 1).trim(), ((f14 - f15) - ((r7.length() - r13.length()) * f16)) - f16);
                    f14 = f15;
                    i12 = i13;
                }
            }
        }
        if (f14 > 0.0f) {
            i11++;
            Z(i11).c(str.substring(i12), f14);
        }
        return this.P.subList(0, i11);
    }

    @Override // rm.b, om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        super.f(t11, cVar);
        if (t11 == g0.f35438a) {
            km.a<Integer, Integer> aVar = this.V;
            if (aVar != null) {
                H(aVar);
            }
            if (cVar == null) {
                this.V = null;
                return;
            }
            t tVar = new t(cVar);
            this.V = tVar;
            tVar.a(this);
            j(this.V);
            return;
        }
        if (t11 == g0.f35439b) {
            km.a<Integer, Integer> aVar2 = this.X;
            if (aVar2 != null) {
                H(aVar2);
            }
            if (cVar == null) {
                this.X = null;
                return;
            }
            t tVar2 = new t(cVar);
            this.X = tVar2;
            tVar2.a(this);
            j(this.X);
            return;
        }
        if (t11 == g0.f35459v) {
            km.a<Float, Float> aVar3 = this.Z;
            if (aVar3 != null) {
                H(aVar3);
            }
            if (cVar == null) {
                this.Z = null;
                return;
            }
            t tVar3 = new t(cVar);
            this.Z = tVar3;
            tVar3.a(this);
            j(this.Z);
            return;
        }
        if (t11 == g0.f35460w) {
            km.a<Float, Float> aVar4 = this.f66066b0;
            if (aVar4 != null) {
                H(aVar4);
            }
            if (cVar == null) {
                this.f66066b0 = null;
                return;
            }
            t tVar4 = new t(cVar);
            this.f66066b0 = tVar4;
            tVar4.a(this);
            j(this.f66066b0);
            return;
        }
        if (t11 == g0.I) {
            km.a<Float, Float> aVar5 = this.f66068d0;
            if (aVar5 != null) {
                H(aVar5);
            }
            if (cVar == null) {
                this.f66068d0 = null;
                return;
            }
            t tVar5 = new t(cVar);
            this.f66068d0 = tVar5;
            tVar5.a(this);
            j(this.f66068d0);
            return;
        }
        if (t11 != g0.P) {
            if (t11 == g0.R) {
                this.Q.s(cVar);
                return;
            }
            return;
        }
        km.a<Typeface, Typeface> aVar6 = this.f66069e0;
        if (aVar6 != null) {
            H(aVar6);
        }
        if (cVar == null) {
            this.f66069e0 = null;
            return;
        }
        t tVar6 = new t(cVar);
        this.f66069e0 = tVar6;
        tVar6.a(this);
        j(this.f66069e0);
    }

    @Override // rm.b, jm.e
    public void g(RectF rectF, Matrix matrix, boolean z11) {
        super.g(rectF, matrix, z11);
        rectF.set(0.0f, 0.0f, this.S.b().width(), this.S.b().height());
    }

    @Override // rm.b
    void u(Canvas canvas, Matrix matrix, int i11, vm.b bVar) {
        Canvas canvas2;
        om.b bVarH = this.Q.h();
        om.c cVar = this.S.g().get(bVarH.f58257b);
        if (cVar == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        Q(bVarH, i11, 0);
        if (this.R.p0()) {
            canvas2 = canvas;
            Y(bVarH, matrix, cVar, canvas2, i11);
        } else {
            canvas2 = canvas;
            X(bVarH, cVar, canvas2, i11);
        }
        canvas2.restore();
    }

    /* JADX INFO: compiled from: TextLayer.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f66076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f66077b;

        private d() {
            this.f66076a = "";
            this.f66077b = 0.0f;
        }

        void c(String str, float f11) {
            this.f66076a = str;
            this.f66077b = f11;
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }
}
