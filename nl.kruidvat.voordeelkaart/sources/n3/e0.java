package n3;

import android.os.Trace;
import b6.m;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.AbstractC2444s1;
import kotlin.C2374b;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import n5.a2;
import n5.b2;
import n5.h0;
import o4.m;
import u5.g0;
import u5.i0;
import v4.Shadow;
import v4.j1;
import v4.l1;
import v4.r1;
import v4.u1;
import x5.TextLayoutResult;
import x5.TextStyle;

/* JADX INFO: compiled from: TextStringSimpleNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001iBS\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010!J\u001f\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b&\u0010\u001eJ=\u0010'\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b'\u0010(J%\u0010,\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r¢\u0006\u0004\b,\u0010-J\u0013\u0010/\u001a\u00020\u001f*\u00020.H\u0016¢\u0006\u0004\b/\u00100J#\u00107\u001a\u000206*\u0002012\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J#\u0010;\u001a\u00020\u000f*\u00020\u00162\u0006\u00103\u001a\u0002092\u0006\u0010:\u001a\u00020\u000fH\u0016¢\u0006\u0004\b;\u0010<J#\u0010>\u001a\u00020\u000f*\u00020\u00162\u0006\u00103\u001a\u0002092\u0006\u0010=\u001a\u00020\u000fH\u0016¢\u0006\u0004\b>\u0010<J#\u0010?\u001a\u00020\u000f*\u00020\u00162\u0006\u00103\u001a\u0002092\u0006\u0010:\u001a\u00020\u000fH\u0016¢\u0006\u0004\b?\u0010<J#\u0010@\u001a\u00020\u000f*\u00020\u00162\u0006\u00103\u001a\u0002092\u0006\u0010=\u001a\u00020\u000fH\u0016¢\u0006\u0004\b@\u0010<J\u0013\u0010B\u001a\u00020\u001f*\u00020AH\u0016¢\u0006\u0004\bB\u0010CR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010KR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010KR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010PR*\u0010V\u001a\u0010\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020\u000f\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bS\u0010T\u0012\u0004\bU\u0010!R\u0018\u0010Y\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR*\u0010_\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\\0[\u0012\u0004\u0012\u00020\r\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010e\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010\u001bR\u0014\u0010h\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010g¨\u0006j"}, d2 = {"Ln3/e0;", "Lo4/m$c;", "Ln5/e0;", "Ln5/t;", "Ln5/a2;", "", "text", "Lx5/b4;", "style", "Lb6/m$b;", "fontFamilyResolver", "Li6/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "Lv4/u1;", "overrideColor", "<init>", "(Ljava/lang/String;Lx5/b4;Lb6/m$b;IZIILv4/u1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll5/w;", "Ln3/g;", "l3", "(Ll5/w;)Ln3/g;", "m3", "()Ln3/g;", "updatedText", "p3", "(Ljava/lang/String;)Z", "Ll30/j0;", "i3", "()V", "n3", "color", "q3", "(Lv4/u1;Lx5/b4;)Z", "s3", "r3", "(Lx5/b4;IIZLb6/m$b;I)Z", "drawChanged", "textChanged", "layoutChanged", "j3", "(ZZZ)V", "Lu5/i0;", "s2", "(Lu5/i0;)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "Ll5/v;", OTUXParamsKeys.OT_UX_HEIGHT, "v", "(Ll5/w;Ll5/v;I)I", OTUXParamsKeys.OT_UX_WIDTH, "G", "M", "C", "Lx4/c;", "l", "(Lx4/c;)V", "p", "Ljava/lang/String;", "q", "Lx5/b4;", "r", "Lb6/m$b;", "x", "I", "y", "Z", "A", "B", "Lv4/u1;", "", "Ll5/a;", m20.a.f49006c, "Ljava/util/Map;", "getBaselineCache$annotations", "baselineCache", "E", "Ln3/g;", "_layoutCache", "Lkotlin/Function1;", "", "Lx5/s3;", "F", "Lz30/l;", "semanticsTextLayoutResult", "Ln3/e0$a;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Ln3/e0$a;", "textSubstitution", "k3", "layoutCache", "D2", "()Z", "shouldAutoInvalidate", "a", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e0 extends m.c implements n5.e0, n5.t, a2 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private int maxLines;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int minLines;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private u1 overrideColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private Map<AbstractC2370a, Integer> baselineCache;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private g _layoutCache;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private z30.l<? super List<TextLayoutResult>, Boolean> semanticsTextLayoutResult;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private TextSubstitution textSubstitution;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String text;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private TextStyle style;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private m.b fontFamilyResolver;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int overflow;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean softWrap;

    public /* synthetic */ e0(String str, TextStyle textStyle, m.b bVar, int i11, boolean z11, int i12, int i13, u1 u1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, textStyle, bVar, i11, z11, i12, i13, u1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e3(e0 e0Var, List list) {
        g gVarK3 = e0Var.k3();
        TextStyle textStyle = e0Var.style;
        u1 u1Var = e0Var.overrideColor;
        TextLayoutResult textLayoutResultP = gVarK3.p(textStyle.K((16777214 & 1) != 0 ? r1.INSTANCE.h() : u1Var != null ? u1Var.a() : r1.INSTANCE.h(), (16777214 & 2) != 0 ? l6.w.INSTANCE.a() : 0L, (16777214 & 4) != 0 ? null : null, (16777214 & 8) != 0 ? null : null, (16777214 & 16) != 0 ? null : null, (16777214 & 32) != 0 ? null : null, (16777214 & 64) != 0 ? null : null, (16777214 & 128) != 0 ? l6.w.INSTANCE.a() : 0L, (16777214 & 256) != 0 ? null : null, (16777214 & 512) != 0 ? null : null, (16777214 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : null, (16777214 & 2048) != 0 ? r1.INSTANCE.h() : 0L, (16777214 & 4096) != 0 ? null : null, (16777214 & 8192) != 0 ? null : null, (16777214 & 16384) != 0 ? null : null, (16777214 & 32768) != 0 ? i6.j.INSTANCE.g() : 0, (16777214 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? i6.l.INSTANCE.f() : 0, (16777214 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? l6.w.INSTANCE.a() : 0L, (16777214 & 262144) != 0 ? null : null, (16777214 & 524288) != 0 ? null : null, (16777214 & 1048576) != 0 ? i6.f.INSTANCE.b() : 0, (16777214 & 2097152) != 0 ? i6.e.INSTANCE.c() : 0, (16777214 & 4194304) != 0 ? null : null, (16777214 & 8388608) != 0 ? null : null));
        if (textLayoutResultP != null) {
            list.add(textLayoutResultP);
        } else {
            textLayoutResultP = null;
        }
        return textLayoutResultP != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f3(e0 e0Var, x5.e eVar) {
        e0Var.p3(eVar.getText());
        e0Var.n3();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g3(e0 e0Var, boolean z11) {
        TextSubstitution textSubstitution = e0Var.textSubstitution;
        if (textSubstitution == null) {
            return false;
        }
        if (textSubstitution != null) {
            textSubstitution.e(z11);
        }
        e0Var.n3();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h3(e0 e0Var) {
        e0Var.i3();
        e0Var.n3();
        return true;
    }

    private final void i3() {
        this.textSubstitution = null;
    }

    private final g k3() {
        if (this._layoutCache == null) {
            this._layoutCache = new g(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, null);
        }
        g gVar = this._layoutCache;
        kotlin.jvm.internal.s.f(gVar);
        return gVar;
    }

    private final g l3(InterfaceC2457w interfaceC2457w) {
        g gVarM3 = m3();
        gVarM3.n(interfaceC2457w);
        return gVarM3;
    }

    private final g m3() {
        g layoutCache;
        TextSubstitution textSubstitution = this.textSubstitution;
        if (textSubstitution != null) {
            if (!textSubstitution.getIsShowingSubstitution()) {
                textSubstitution = null;
            }
            if (textSubstitution != null && (layoutCache = textSubstitution.getLayoutCache()) != null) {
                return layoutCache;
            }
        }
        return k3();
    }

    private final void n3() {
        b2.b(this);
        h0.b(this);
        n5.u.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o3(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return j0.f45804a;
    }

    private final boolean p3(String updatedText) {
        TextSubstitution textSubstitution = this.textSubstitution;
        if (textSubstitution != null) {
            if (kotlin.jvm.internal.s.e(updatedText, textSubstitution.getSubstitution())) {
                return false;
            }
            textSubstitution.f(updatedText);
            g layoutCache = textSubstitution.getLayoutCache();
            if (layoutCache == null) {
                return false;
            }
            layoutCache.q(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines);
            return true;
        }
        TextSubstitution textSubstitution2 = new TextSubstitution(this.text, updatedText, false, null, 12, null);
        g gVar = new g(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, null);
        gVar.n(k3().getDensity());
        textSubstitution2.d(gVar);
        this.textSubstitution = textSubstitution2;
        return true;
    }

    @Override // n5.e0
    public int C(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return l3(interfaceC2457w).f(i11, interfaceC2457w.getLayoutDirection());
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // n5.e0
    public int G(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return l3(interfaceC2457w).f(i11, interfaceC2457w.getLayoutDirection());
    }

    @Override // n5.e0
    public int M(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return l3(interfaceC2457w).j(interfaceC2457w.getLayoutDirection());
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            g gVarL3 = l3(interfaceC2461x0);
            boolean zH = gVarL3.h(j11, interfaceC2461x0.getLayoutDirection());
            gVarL3.d();
            x5.x paragraph = gVarL3.getParagraph();
            kotlin.jvm.internal.s.f(paragraph);
            long layoutSize = gVarL3.getLayoutSize();
            if (zH) {
                h0.a(this);
                Map map = this.baselineCache;
                if (map == null) {
                    map = new HashMap(2);
                    this.baselineCache = map;
                }
                map.put(C2374b.a(), Integer.valueOf(Math.round(paragraph.i())));
                map.put(C2374b.b(), Integer.valueOf(Math.round(paragraph.y())));
            }
            int i11 = (int) (layoutSize >> 32);
            int i12 = (int) (layoutSize & 4294967295L);
            final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.c.INSTANCE.b(i11, i11, i12, i12));
            Map<AbstractC2370a, Integer> map2 = this.baselineCache;
            kotlin.jvm.internal.s.f(map2);
            InterfaceC2458w0 interfaceC2458w0R0 = interfaceC2461x0.R0(i11, i12, map2, new z30.l() { // from class: n3.d0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return e0.o3(abstractC2444s1N0, (AbstractC2444s1.a) obj);
                }
            });
            Trace.endSection();
            return interfaceC2458w0R0;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void j3(boolean drawChanged, boolean textChanged, boolean layoutChanged) {
        if (textChanged || layoutChanged) {
            k3().q(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines);
        }
        if (getIsAttached()) {
            if (textChanged || (drawChanged && this.semanticsTextLayoutResult != null)) {
                b2.b(this);
            }
            if (textChanged || layoutChanged) {
                h0.b(this);
                n5.u.a(this);
            }
            if (drawChanged) {
                n5.u.a(this);
            }
        }
    }

    @Override // n5.t
    public void l(x4.c cVar) {
        if (getIsAttached()) {
            g gVarM3 = m3();
            x5.x paragraph = gVarM3.getParagraph();
            if (paragraph == null) {
                s2.e.b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this._layoutCache + ", textSubstitution=" + this.textSubstitution + ')');
                throw new KotlinNothingValueException();
            }
            l1 l1VarE = cVar.getDrawContext().e();
            boolean didOverflow = gVarM3.getDidOverflow();
            if (didOverflow) {
                float layoutSize = (int) (gVarM3.getLayoutSize() >> 32);
                float layoutSize2 = (int) (gVarM3.getLayoutSize() & 4294967295L);
                l1VarE.q();
                l1.j(l1VarE, 0.0f, 0.0f, layoutSize, layoutSize2, 0, 16, null);
            }
            try {
                i6.k kVarA = this.style.A();
                if (kVarA == null) {
                    kVarA = i6.k.INSTANCE.c();
                }
                i6.k kVar = kVarA;
                Shadow shadowX = this.style.x();
                if (shadowX == null) {
                    shadowX = Shadow.INSTANCE.a();
                }
                Shadow shadow = shadowX;
                x4.g gVarI = this.style.i();
                if (gVarI == null) {
                    gVarI = x4.j.f85798b;
                }
                x4.g gVar = gVarI;
                j1 j1VarG = this.style.g();
                if (j1VarG != null) {
                    x5.x.C(paragraph, l1VarE, j1VarG, this.style.d(), shadow, kVar, gVar, 0, 64, null);
                } else {
                    u1 u1Var = this.overrideColor;
                    long jA = u1Var != null ? u1Var.a() : r1.INSTANCE.h();
                    if (jA == 16) {
                        jA = this.style.h() != 16 ? this.style.h() : r1.INSTANCE.a();
                    }
                    x5.x.u(paragraph, l1VarE, jA, shadow, kVar, gVar, 0, 32, null);
                }
                if (didOverflow) {
                    l1VarE.n();
                }
            } catch (Throwable th2) {
                if (didOverflow) {
                    l1VarE.n();
                }
                throw th2;
            }
        }
    }

    public final boolean q3(u1 color, TextStyle style) {
        boolean zE = kotlin.jvm.internal.s.e(color, this.overrideColor);
        this.overrideColor = color;
        return (zE && style.F(this.style)) ? false : true;
    }

    public final boolean r3(TextStyle style, int minLines, int maxLines, boolean softWrap, m.b fontFamilyResolver, int overflow) {
        boolean z11 = !this.style.G(style);
        this.style = style;
        if (this.minLines != minLines) {
            this.minLines = minLines;
            z11 = true;
        }
        if (this.maxLines != maxLines) {
            this.maxLines = maxLines;
            z11 = true;
        }
        if (this.softWrap != softWrap) {
            this.softWrap = softWrap;
            z11 = true;
        }
        if (!kotlin.jvm.internal.s.e(this.fontFamilyResolver, fontFamilyResolver)) {
            this.fontFamilyResolver = fontFamilyResolver;
            z11 = true;
        }
        if (i6.v.g(this.overflow, overflow)) {
            return z11;
        }
        this.overflow = overflow;
        return true;
    }

    @Override // n5.a2
    public void s2(i0 i0Var) {
        z30.l<? super List<TextLayoutResult>, Boolean> lVar = this.semanticsTextLayoutResult;
        if (lVar == null) {
            lVar = new z30.l() { // from class: n3.z
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(e0.e3(this.f51027a, (List) obj));
                }
            };
            this.semanticsTextLayoutResult = lVar;
        }
        g0.x0(i0Var, new x5.e(this.text, null, 2, null));
        TextSubstitution textSubstitution = this.textSubstitution;
        if (textSubstitution != null) {
            g0.u0(i0Var, textSubstitution.getIsShowingSubstitution());
            g0.B0(i0Var, new x5.e(textSubstitution.getSubstitution(), null, 2, null));
        }
        g0.C0(i0Var, null, new z30.l() { // from class: n3.a0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(e0.f3(this.f50884a, (x5.e) obj));
            }
        }, 1, null);
        g0.I0(i0Var, null, new z30.l() { // from class: n3.b0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(e0.g3(this.f50890a, ((Boolean) obj).booleanValue()));
            }
        }, 1, null);
        g0.b(i0Var, null, new z30.a() { // from class: n3.c0
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(e0.h3(this.f50891a));
            }
        }, 1, null);
        g0.q(i0Var, null, lVar, 1, null);
    }

    public final boolean s3(String text) {
        if (kotlin.jvm.internal.s.e(this.text, text)) {
            return false;
        }
        this.text = text;
        i3();
        return true;
    }

    @Override // n5.e0
    public int v(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return l3(interfaceC2457w).k(interfaceC2457w.getLayoutDirection());
    }

    private e0(String str, TextStyle textStyle, m.b bVar, int i11, boolean z11, int i12, int i13, u1 u1Var) {
        this.text = str;
        this.style = textStyle;
        this.fontFamilyResolver = bVar;
        this.overflow = i11;
        this.softWrap = z11;
        this.maxLines = i12;
        this.minLines = i13;
        this.overrideColor = u1Var;
    }

    /* JADX INFO: renamed from: n3.e0$a, reason: from toString */
    /* JADX INFO: compiled from: TextStringSimpleNode.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0013\u0010 \"\u0004\b\u001e\u0010!¨\u0006\""}, d2 = {"Ln3/e0$a;", "", "", "original", "substitution", "", "isShowingSubstitution", "Ln3/g;", "layoutCache", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLn3/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getOriginal", "b", "f", "(Ljava/lang/String;)V", "c", "Z", "()Z", "e", "(Z)V", "d", "Ln3/g;", "()Ln3/g;", "(Ln3/g;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class TextSubstitution {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String original;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private String substitution;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private boolean isShowingSubstitution;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private g layoutCache;

        public TextSubstitution(String str, String str2, boolean z11, g gVar) {
            this.original = str;
            this.substitution = str2;
            this.isShowingSubstitution = z11;
            this.layoutCache = gVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final g getLayoutCache() {
            return this.layoutCache;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSubstitution() {
            return this.substitution;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsShowingSubstitution() {
            return this.isShowingSubstitution;
        }

        public final void d(g gVar) {
            this.layoutCache = gVar;
        }

        public final void e(boolean z11) {
            this.isShowingSubstitution = z11;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextSubstitution)) {
                return false;
            }
            TextSubstitution textSubstitution = (TextSubstitution) other;
            return kotlin.jvm.internal.s.e(this.original, textSubstitution.original) && kotlin.jvm.internal.s.e(this.substitution, textSubstitution.substitution) && this.isShowingSubstitution == textSubstitution.isShowingSubstitution && kotlin.jvm.internal.s.e(this.layoutCache, textSubstitution.layoutCache);
        }

        public final void f(String str) {
            this.substitution = str;
        }

        public int hashCode() {
            int iHashCode = ((((this.original.hashCode() * 31) + this.substitution.hashCode()) * 31) + Boolean.hashCode(this.isShowingSubstitution)) * 31;
            g gVar = this.layoutCache;
            return iHashCode + (gVar == null ? 0 : gVar.hashCode());
        }

        public String toString() {
            return "TextSubstitution(layoutCache=" + this.layoutCache + ", isShowingSubstitution=" + this.isShowingSubstitution + ')';
        }

        public /* synthetic */ TextSubstitution(String str, String str2, boolean z11, g gVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? null : gVar);
        }
    }
}
