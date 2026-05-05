package x5;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.Shadow;
import x5.z3;

/* JADX INFO: compiled from: MultiParagraph.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJM\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 JU\u0010%\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b%\u0010&J\u001d\u0010*\u001a\u00020)2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020#¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J%\u0010:\u001a\u0002092\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u0002032\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b<\u0010=J'\u0010B\u001a\u00020?2\u0006\u0010>\u001a\u0002092\u0006\u0010@\u001a\u00020?2\b\b\u0001\u0010A\u001a\u00020\u0006¢\u0006\u0004\bB\u0010CJ\u001d\u0010F\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020H2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\u00020H2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bK\u0010JJ\u0015\u0010L\u001a\u0002092\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bL\u0010MJ\u0015\u0010N\u001a\u0002032\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bN\u0010=J\u0015\u0010O\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bQ\u0010RJ\u0015\u0010S\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bS\u0010RJ\u0015\u0010T\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bT\u0010RJ\u0015\u0010U\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bU\u0010RJ\u0015\u0010V\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bV\u0010RJ\u0015\u0010W\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bW\u0010PJ\u001f\u0010Y\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010X\u001a\u00020D¢\u0006\u0004\bY\u0010ZR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b_\u0010L\u001a\u0004\b`\u0010aR\u0017\u0010e\u001a\u00020D8\u0006¢\u0006\f\n\u0004\bB\u0010b\u001a\u0004\bc\u0010dR\u0017\u0010j\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u0017\u0010m\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bk\u0010g\u001a\u0004\bl\u0010iR\u0017\u0010o\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bn\u0010aR\u001f\u0010s\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030p8\u0006¢\u0006\f\n\u0004\b<\u0010q\u001a\u0004\bg\u0010rR \u0010v\u001a\b\u0012\u0004\u0012\u00020t0p8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bN\u0010q\u001a\u0004\bu\u0010rR\u0014\u0010y\u001a\u00020w8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010xR\u0011\u0010{\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\bz\u0010iR\u0011\u0010}\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b|\u0010i¨\u0006~"}, d2 = {"Lx5/p;", "", "Lx5/s;", "intrinsics", "Ll6/c;", "constraints", "", "maxLines", "Li6/v;", "overflow", "<init>", "(Lx5/s;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "offset", "Ll30/j0;", "N", "(I)V", "O", "lineIndex", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "Lv4/l1;", "canvas", "Lv4/r1;", "color", "Lv4/c4;", "shadow", "Li6/k;", "decoration", "Lx4/g;", "drawStyle", "Lv4/c1;", "blendMode", "J", "(Lv4/l1;JLv4/c4;Li6/k;Lx4/g;I)V", "Lv4/j1;", "brush", "", "alpha", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lv4/l1;Lv4/j1;FLv4/c4;Li6/k;Lx4/g;I)V", "start", "end", "Lv4/q3;", m20.a.f49006c, "(II)Lv4/q3;", "vertical", "t", "(F)I", "Lu4/e;", "position", "A", "(J)I", "Lu4/g;", "rect", "Lx5/l3;", "granularity", "Lx5/p3;", "inclusionStrategy", "Lx5/z3;", "G", "(Lu4/g;ILx5/p3;)J", "g", "(I)Lu4/g;", "range", "", "array", "arrayStart", "c", "(J[FI)[F", "", "usePrimaryDirection", "l", "(IZ)F", "Li6/i;", "B", "(I)Li6/i;", "f", "I", "(I)J", "h", "s", "(I)I", "v", "(I)F", "w", "y", "o", "u", "x", "visibleEnd", "q", "(IZ)I", "a", "Lx5/s;", "m", "()Lx5/s;", "b", "z", "()I", "Z", "i", "()Z", "didExceedMaxLines", "d", "F", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()F", OTUXParamsKeys.OT_UX_WIDTH, "e", "k", OTUXParamsKeys.OT_UX_HEIGHT, "p", "lineCount", "", "Ljava/util/List;", "()Ljava/util/List;", "placeholderRects", "Lx5/y;", "C", "paragraphInfoList", "Lx5/e;", "()Lx5/e;", "annotatedString", "j", "firstBaseline", "n", "lastBaseline", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s intrinsics;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean didExceedMaxLines;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float width;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float height;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int lineCount;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<u4.g> placeholderRects;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final List<ParagraphInfo> paragraphInfoList;

    public /* synthetic */ p(s sVar, long j11, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(sVar, j11, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(v4.q3 q3Var, int i11, int i12, ParagraphInfo paragraphInfo) {
        v4.q3.w(q3Var, paragraphInfo.j(paragraphInfo.getParagraph().t(paragraphInfo.r(i11), paragraphInfo.r(i12))), 0L, 2, null);
        return l30.j0.f45804a;
    }

    public static /* synthetic */ void M(p pVar, v4.l1 l1Var, v4.j1 j1Var, float f11, Shadow c4Var, i6.k kVar, x4.g gVar, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            f11 = Float.NaN;
        }
        pVar.L(l1Var, j1Var, f11, (i12 & 8) != 0 ? null : c4Var, (i12 & 16) != 0 ? null : kVar, (i12 & 32) != 0 ? null : gVar, (i12 & 64) != 0 ? x4.f.INSTANCE.a() : i11);
    }

    private final void N(int offset) {
        boolean z11 = false;
        if (offset >= 0 && offset < e().getText().length()) {
            z11 = true;
        }
        if (z11) {
            return;
        }
        d6.a.a("offset(" + offset + ") is out of bounds [0, " + e().length() + ')');
    }

    private final void O(int offset) {
        boolean z11 = false;
        if (offset >= 0 && offset <= e().getText().length()) {
            z11 = true;
        }
        if (z11) {
            return;
        }
        d6.a.a("offset(" + offset + ") is out of bounds [0, " + e().length() + ']');
    }

    private final void P(int lineIndex) {
        boolean z11 = false;
        if (lineIndex >= 0 && lineIndex < this.lineCount) {
            z11 = true;
        }
        if (z11) {
            return;
        }
        d6.a.a("lineIndex(" + lineIndex + ") is out of bounds [0, " + this.lineCount + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(long j11, float[] fArr, kotlin.jvm.internal.l0 l0Var, kotlin.jvm.internal.k0 k0Var, ParagraphInfo paragraphInfo) {
        long jB = a4.b(paragraphInfo.r(paragraphInfo.getStartIndex() > z3.l(j11) ? paragraphInfo.getStartIndex() : z3.l(j11)), paragraphInfo.r(paragraphInfo.getEndIndex() < z3.k(j11) ? paragraphInfo.getEndIndex() : z3.k(j11)));
        paragraphInfo.getParagraph().x(jB, fArr, l0Var.f45121a);
        int iJ = l0Var.f45121a + (z3.j(jB) * 4);
        for (int i11 = l0Var.f45121a; i11 < iJ; i11 += 4) {
            int i12 = i11 + 1;
            float f11 = fArr[i12];
            float f12 = k0Var.f45119a;
            fArr[i12] = f11 + f12;
            int i13 = i11 + 3;
            fArr[i13] = fArr[i13] + f12;
        }
        l0Var.f45121a = iJ;
        k0Var.f45119a += paragraphInfo.getParagraph().b();
        return l30.j0.f45804a;
    }

    private final e e() {
        return this.intrinsics.getAnnotatedString();
    }

    public static /* synthetic */ int r(p pVar, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        return pVar.q(i11, z11);
    }

    public final int A(long position) {
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(v.e(this.paragraphInfoList, Float.intBitsToFloat((int) (4294967295L & position))));
        return paragraphInfo.d() == 0 ? paragraphInfo.getStartIndex() : paragraphInfo.m(paragraphInfo.getParagraph().j(paragraphInfo.q(position)));
    }

    public final i6.i B(int offset) {
        O(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == e().length() ? kotlin.collections.u.p(this.paragraphInfoList) : v.b(this.paragraphInfoList, offset));
        return paragraphInfo.getParagraph().e(paragraphInfo.r(offset));
    }

    public final List<ParagraphInfo> C() {
        return this.paragraphInfoList;
    }

    public final v4.q3 D(final int start, final int end) {
        if (!(start >= 0 && start <= end && end <= e().getText().length())) {
            d6.a.a("Start(" + start + ") or End(" + end + ") is out of range [0.." + e().getText().length() + "), or start > end!");
        }
        if (start == end) {
            return v4.x0.a();
        }
        final v4.q3 q3VarA = v4.x0.a();
        v.f(this.paragraphInfoList, a4.b(start, end), new z30.l() { // from class: x5.o
            @Override // z30.l
            public final Object invoke(Object obj) {
                return p.E(q3VarA, start, end, (ParagraphInfo) obj);
            }
        });
        return q3VarA;
    }

    public final List<u4.g> F() {
        return this.placeholderRects;
    }

    public final long G(u4.g rect, int granularity, p3 inclusionStrategy) {
        z3.Companion companion;
        z3.Companion companion2;
        int iE = v.e(this.paragraphInfoList, rect.getTop());
        if (this.paragraphInfoList.get(iE).getBottom() >= rect.getBottom() || iE == kotlin.collections.u.p(this.paragraphInfoList)) {
            ParagraphInfo paragraphInfo = this.paragraphInfoList.get(iE);
            return ParagraphInfo.l(paragraphInfo, paragraphInfo.getParagraph().r(paragraphInfo.p(rect), granularity, inclusionStrategy), false, 1, null);
        }
        int iE2 = v.e(this.paragraphInfoList, rect.getBottom());
        long jA = z3.INSTANCE.a();
        while (true) {
            companion = z3.INSTANCE;
            if (!z3.g(jA, companion.a()) || iE > iE2) {
                break;
            }
            ParagraphInfo paragraphInfo2 = this.paragraphInfoList.get(iE);
            jA = ParagraphInfo.l(paragraphInfo2, paragraphInfo2.getParagraph().r(paragraphInfo2.p(rect), granularity, inclusionStrategy), false, 1, null);
            iE++;
        }
        if (z3.g(jA, companion.a())) {
            return companion.a();
        }
        long jA2 = companion.a();
        while (true) {
            companion2 = z3.INSTANCE;
            if (!z3.g(jA2, companion2.a()) || iE > iE2) {
                break;
            }
            ParagraphInfo paragraphInfo3 = this.paragraphInfoList.get(iE2);
            jA2 = ParagraphInfo.l(paragraphInfo3, paragraphInfo3.getParagraph().r(paragraphInfo3.p(rect), granularity, inclusionStrategy), false, 1, null);
            iE2--;
        }
        return z3.g(jA2, companion2.a()) ? jA : a4.b(z3.n(jA), z3.i(jA2));
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    public final long I(int offset) {
        O(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == e().length() ? kotlin.collections.u.p(this.paragraphInfoList) : v.b(this.paragraphInfoList, offset));
        return paragraphInfo.k(paragraphInfo.getParagraph().h(paragraphInfo.r(offset)), false);
    }

    public final void J(v4.l1 canvas, long color, Shadow shadow, i6.k decoration, x4.g drawStyle, int blendMode) {
        canvas.q();
        List<ParagraphInfo> list = this.paragraphInfoList;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ParagraphInfo paragraphInfo = list.get(i11);
            paragraphInfo.getParagraph().F(canvas, color, shadow, decoration, drawStyle, blendMode);
            canvas.d(0.0f, paragraphInfo.getParagraph().b());
        }
        canvas.n();
    }

    public final void L(v4.l1 canvas, v4.j1 brush, float alpha, Shadow shadow, i6.k decoration, x4.g drawStyle, int blendMode) {
        f6.b.a(this, canvas, brush, alpha, shadow, decoration, drawStyle, blendMode);
    }

    public final float[] c(final long range, final float[] array, int arrayStart) {
        N(z3.l(range));
        O(z3.k(range));
        final kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0();
        l0Var.f45121a = arrayStart;
        final kotlin.jvm.internal.k0 k0Var = new kotlin.jvm.internal.k0();
        v.f(this.paragraphInfoList, range, new z30.l() { // from class: x5.n
            @Override // z30.l
            public final Object invoke(Object obj) {
                return p.d(range, array, l0Var, k0Var, (ParagraphInfo) obj);
            }
        });
        return array;
    }

    public final i6.i f(int offset) {
        O(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == e().length() ? kotlin.collections.u.p(this.paragraphInfoList) : v.b(this.paragraphInfoList, offset));
        return paragraphInfo.getParagraph().A(paragraphInfo.r(offset));
    }

    public final u4.g g(int offset) {
        N(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(v.b(this.paragraphInfoList, offset));
        return paragraphInfo.i(paragraphInfo.getParagraph().D(paragraphInfo.r(offset)));
    }

    public final u4.g h(int offset) {
        O(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == e().length() ? kotlin.collections.u.p(this.paragraphInfoList) : v.b(this.paragraphInfoList, offset));
        return paragraphInfo.i(paragraphInfo.getParagraph().g(paragraphInfo.r(offset)));
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getDidExceedMaxLines() {
        return this.didExceedMaxLines;
    }

    public final float j() {
        if (this.paragraphInfoList.isEmpty()) {
            return 0.0f;
        }
        return this.paragraphInfoList.get(0).getParagraph().i();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    public final float l(int offset, boolean usePrimaryDirection) {
        O(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == e().length() ? kotlin.collections.u.p(this.paragraphInfoList) : v.b(this.paragraphInfoList, offset));
        return paragraphInfo.getParagraph().v(paragraphInfo.r(offset), usePrimaryDirection);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final s getIntrinsics() {
        return this.intrinsics;
    }

    public final float n() {
        if (this.paragraphInfoList.isEmpty()) {
            return 0.0f;
        }
        ParagraphInfo paragraphInfo = (ParagraphInfo) kotlin.collections.u.E0(this.paragraphInfoList);
        return paragraphInfo.o(paragraphInfo.getParagraph().y());
    }

    public final float o(int lineIndex) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(v.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.o(paragraphInfo.getParagraph().B(paragraphInfo.s(lineIndex)));
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getLineCount() {
        return this.lineCount;
    }

    public final int q(int lineIndex, boolean visibleEnd) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(v.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.m(paragraphInfo.getParagraph().l(paragraphInfo.s(lineIndex), visibleEnd));
    }

    public final int s(int offset) {
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset >= e().length() ? kotlin.collections.u.p(this.paragraphInfoList) : offset < 0 ? 0 : v.b(this.paragraphInfoList, offset));
        return paragraphInfo.n(paragraphInfo.getParagraph().z(paragraphInfo.r(offset)));
    }

    public final int t(float vertical) {
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(v.e(this.paragraphInfoList, vertical));
        return paragraphInfo.d() == 0 ? paragraphInfo.getStartLineIndex() : paragraphInfo.n(paragraphInfo.getParagraph().q(paragraphInfo.t(vertical)));
    }

    public final float u(int lineIndex) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(v.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.getParagraph().o(paragraphInfo.s(lineIndex));
    }

    public final float v(int lineIndex) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(v.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.getParagraph().w(paragraphInfo.s(lineIndex));
    }

    public final float w(int lineIndex) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(v.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.getParagraph().n(paragraphInfo.s(lineIndex));
    }

    public final int x(int lineIndex) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(v.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.m(paragraphInfo.getParagraph().k(paragraphInfo.s(lineIndex)));
    }

    public final float y(int lineIndex) {
        P(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(v.d(this.paragraphInfoList, lineIndex));
        return paragraphInfo.o(paragraphInfo.getParagraph().f(paragraphInfo.s(lineIndex)));
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }

    private p(s sVar, long j11, int i11, int i12) {
        this.intrinsics = sVar;
        this.maxLines = i11;
        boolean z11 = true;
        if (!(l6.c.n(j11) == 0 && l6.c.m(j11) == 0)) {
            d6.a.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        List<ParagraphIntrinsicInfo> listH = sVar.h();
        int size = listH.size();
        int i13 = 0;
        float f11 = 0.0f;
        int i14 = 0;
        while (i14 < size) {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo = listH.get(i14);
            x xVarC = c0.c(paragraphIntrinsicInfo.getIntrinsics(), l6.d.b(0, l6.c.l(j11), 0, l6.c.g(j11) ? f40.k.f(l6.c.k(j11) - c0.d(f11), 0) : l6.c.k(j11), 5, null), this.maxLines - i13, i12);
            float fB = f11 + xVarC.b();
            int iM = i13 + xVarC.m();
            arrayList.add(new ParagraphInfo(xVarC, paragraphIntrinsicInfo.getStartIndex(), paragraphIntrinsicInfo.getEndIndex(), i13, iM, f11, fB));
            if (xVarC.p() || (iM == this.maxLines && i14 != kotlin.collections.u.p(this.intrinsics.h()))) {
                i13 = iM;
                f11 = fB;
                break;
            } else {
                i14++;
                i13 = iM;
                f11 = fB;
            }
        }
        z11 = false;
        this.height = f11;
        this.lineCount = i13;
        this.didExceedMaxLines = z11;
        this.paragraphInfoList = arrayList;
        this.width = l6.c.l(j11);
        List<u4.g> arrayList2 = new ArrayList<>(arrayList.size());
        int size2 = arrayList.size();
        for (int i15 = 0; i15 < size2; i15++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i15);
            List<u4.g> listE = paragraphInfo.getParagraph().E();
            ArrayList arrayList3 = new ArrayList(listE.size());
            int size3 = listE.size();
            for (int i16 = 0; i16 < size3; i16++) {
                u4.g gVar = listE.get(i16);
                arrayList3.add(gVar != null ? paragraphInfo.i(gVar) : null);
            }
            kotlin.collections.u.D(arrayList2, arrayList3);
        }
        if (arrayList2.size() < this.intrinsics.i().size()) {
            int size4 = this.intrinsics.i().size() - arrayList2.size();
            ArrayList arrayList4 = new ArrayList(size4);
            for (int i17 = 0; i17 < size4; i17++) {
                arrayList4.add(null);
            }
            arrayList2 = kotlin.collections.u.P0(arrayList2, arrayList4);
        }
        this.placeholderRects = arrayList2;
    }
}
