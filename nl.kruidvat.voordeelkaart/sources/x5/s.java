package x5;

import b6.m;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import x5.e;

/* JADX INFO: compiled from: MultiParagraphIntrinsics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010\"\u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u0014\u0010 R \u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001bR\u0014\u0010)\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010(¨\u0006*"}, d2 = {"Lx5/s;", "Lx5/a0;", "Lx5/e;", "annotatedString", "Lx5/b4;", "style", "", "Lx5/e$d;", "Lx5/f0;", "placeholders", "Ll6/e;", "density", "Lb6/m$b;", "fontFamilyResolver", "<init>", "(Lx5/e;Lx5/b4;Ljava/util/List;Ll6/e;Lb6/m$b;)V", "Lx5/d0;", "defaultStyle", "l", "(Lx5/d0;Lx5/d0;)Lx5/d0;", "a", "Lx5/e;", "g", "()Lx5/e;", "b", "Ljava/util/List;", "i", "()Ljava/util/List;", "", "c", "Ll30/m;", "d", "()F", "minIntrinsicWidth", "maxIntrinsicWidth", "Lx5/z;", "e", "h", "infoList", "", "()Z", "hasStaleResolvedFonts", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e annotatedString;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<e.Range<Placeholder>> placeholders;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l30.m minIntrinsicWidth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l30.m maxIntrinsicWidth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<ParagraphIntrinsicInfo> infoList;

    public s(e eVar, TextStyle textStyle, List<e.Range<Placeholder>> list, l6.e eVar2, m.b bVar) {
        this.annotatedString = eVar;
        this.placeholders = list;
        l30.q qVar = l30.q.NONE;
        this.minIntrinsicWidth = l30.n.a(qVar, new z30.a() { // from class: x5.q
            @Override // z30.a
            public final Object invoke() {
                return Float.valueOf(s.k(this.f85939a));
            }
        });
        this.maxIntrinsicWidth = l30.n.a(qVar, new z30.a() { // from class: x5.r
            @Override // z30.a
            public final Object invoke() {
                return Float.valueOf(s.j(this.f85943a));
            }
        });
        ParagraphStyle paragraphStyle = textStyle.getParagraphStyle();
        List<e.Range<ParagraphStyle>> listK = g.k(eVar, paragraphStyle);
        ArrayList arrayList = new ArrayList(listK.size());
        int size = listK.size();
        for (int i11 = 0; i11 < size; i11++) {
            e.Range<ParagraphStyle> range = listK.get(i11);
            e eVarL = g.l(eVar, range.h(), range.f());
            ParagraphStyle paragraphStyleL = l(range.g(), paragraphStyle);
            String text = eVarL.getText();
            TextStyle textStyleI = textStyle.I(paragraphStyleL);
            List<e.Range<? extends e.a>> listC = eVarL.c();
            if (listC == null) {
                listC = kotlin.collections.u.n();
            }
            arrayList.add(new ParagraphIntrinsicInfo(b0.a(text, textStyleI, listC, eVar2, bVar, t.b(i(), range.h(), range.f())), range.h(), range.f()));
        }
        this.infoList = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(s sVar) {
        ParagraphIntrinsicInfo paragraphIntrinsicInfo;
        a0 intrinsics;
        List<ParagraphIntrinsicInfo> list = sVar.infoList;
        if (list.isEmpty()) {
            paragraphIntrinsicInfo = null;
        } else {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = list.get(0);
            float fA = paragraphIntrinsicInfo2.getIntrinsics().a();
            int iP = kotlin.collections.u.p(list);
            int i11 = 1;
            if (1 <= iP) {
                while (true) {
                    ParagraphIntrinsicInfo paragraphIntrinsicInfo3 = list.get(i11);
                    float fA2 = paragraphIntrinsicInfo3.getIntrinsics().a();
                    if (Float.compare(fA, fA2) < 0) {
                        paragraphIntrinsicInfo2 = paragraphIntrinsicInfo3;
                        fA = fA2;
                    }
                    if (i11 == iP) {
                        break;
                    }
                    i11++;
                }
            }
            paragraphIntrinsicInfo = paragraphIntrinsicInfo2;
        }
        ParagraphIntrinsicInfo paragraphIntrinsicInfo4 = paragraphIntrinsicInfo;
        if (paragraphIntrinsicInfo4 == null || (intrinsics = paragraphIntrinsicInfo4.getIntrinsics()) == null) {
            return 0.0f;
        }
        return intrinsics.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float k(s sVar) {
        ParagraphIntrinsicInfo paragraphIntrinsicInfo;
        a0 intrinsics;
        List<ParagraphIntrinsicInfo> list = sVar.infoList;
        if (list.isEmpty()) {
            paragraphIntrinsicInfo = null;
        } else {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = list.get(0);
            float fD = paragraphIntrinsicInfo2.getIntrinsics().d();
            int iP = kotlin.collections.u.p(list);
            int i11 = 1;
            if (1 <= iP) {
                while (true) {
                    ParagraphIntrinsicInfo paragraphIntrinsicInfo3 = list.get(i11);
                    float fD2 = paragraphIntrinsicInfo3.getIntrinsics().d();
                    if (Float.compare(fD, fD2) < 0) {
                        paragraphIntrinsicInfo2 = paragraphIntrinsicInfo3;
                        fD = fD2;
                    }
                    if (i11 == iP) {
                        break;
                    }
                    i11++;
                }
            }
            paragraphIntrinsicInfo = paragraphIntrinsicInfo2;
        }
        ParagraphIntrinsicInfo paragraphIntrinsicInfo4 = paragraphIntrinsicInfo;
        if (paragraphIntrinsicInfo4 == null || (intrinsics = paragraphIntrinsicInfo4.getIntrinsics()) == null) {
            return 0.0f;
        }
        return intrinsics.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ParagraphStyle l(ParagraphStyle style, ParagraphStyle defaultStyle) {
        return !i6.l.j(style.getTextDirection(), i6.l.INSTANCE.f()) ? style : ParagraphStyle.b(style, 0, defaultStyle.getTextDirection(), 0L, null, null, null, 0, 0, null, 509, null);
    }

    @Override // x5.a0
    public float a() {
        return ((Number) this.maxIntrinsicWidth.getValue()).floatValue();
    }

    @Override // x5.a0
    public boolean b() {
        List<ParagraphIntrinsicInfo> list = this.infoList;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (list.get(i11).getIntrinsics().b()) {
                return true;
            }
        }
        return false;
    }

    @Override // x5.a0
    public float d() {
        return ((Number) this.minIntrinsicWidth.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final e getAnnotatedString() {
        return this.annotatedString;
    }

    public final List<ParagraphIntrinsicInfo> h() {
        return this.infoList;
    }

    public final List<e.Range<Placeholder>> i() {
        return this.placeholders;
    }
}
