package w3;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.AbstractC3554wb;
import kotlin.C2207g1;
import kotlin.C2387e0;
import kotlin.C2415l0;
import kotlin.C3279e3;
import kotlin.C3294f3;
import kotlin.C3296f5;
import kotlin.C3412n1;
import kotlin.C3437ob;
import kotlin.C3446p5;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3568xb;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import n2.BorderStroke;
import n5.g;
import o4.e;
import o4.m;
import t2.h3;
import v4.c3;
import v4.d3;
import v4.e4;
import v4.m3;
import v4.n3;
import w3.q2;
import x5.TextStyle;
import x5.c4;

/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\b\u001aé\u0001\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010$\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b$\u0010%\u001a%\u0010&\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b&\u0010'\u001a#\u0010+\u001a\u00020(*\u00020(2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010,\u001a#\u00101\u001a\u00020(*\u00020(2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0000¢\u0006\u0004\b1\u00102\u001a!\u00105\u001a\u00020(*\u00020(2\f\u00104\u001a\b\u0012\u0004\u0012\u0002030\u0004H\u0000¢\u0006\u0004\b5\u00106\u001aE\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:2\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00108\u001a\u0002032\u0006\u00109\u001a\u000203H\u0001¢\u0006\u0004\b<\u0010=\u001a\u000f\u0010>\u001a\u000203H\u0001¢\u0006\u0004\b>\u0010?\u001a\u000f\u0010@\u001a\u000203H\u0001¢\u0006\u0004\b@\u0010?\"\u001a\u0010E\u001a\u0002038\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u001a\u0010H\u001a\u0002038\u0000X\u0080\u0004¢\u0006\f\n\u0004\bF\u0010B\u001a\u0004\bG\u0010D\"\u001a\u0010K\u001a\u0002038\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010B\u001a\u0004\bJ\u0010D\"\u001a\u0010N\u001a\u0002038\u0000X\u0080\u0004¢\u0006\f\n\u0004\bL\u0010B\u001a\u0004\bM\u0010D\"\u001a\u0010Q\u001a\u0002038\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010B\u001a\u0004\bP\u0010D\"\u001a\u0010T\u001a\u0002038\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u0010B\u001a\u0004\bS\u0010D\"\u001a\u0010W\u001a\u0002038\u0000X\u0080\u0004¢\u0006\f\n\u0004\bU\u0010B\u001a\u0004\bV\u0010D\"\u001a\u0010Y\u001a\u0002038\u0000X\u0080\u0004¢\u0006\f\n\u0004\bX\u0010B\u001a\u0004\bB\u0010D\"\u0018\u0010\\\u001a\u00020\u0012*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[\"\u0018\u0010`\u001a\u00020]*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_\"\u0018\u0010b\u001a\u00020]*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\ba\u0010_¨\u0006e²\u0006\f\u0010c\u001a\u00020\u00128\nX\u008a\u0084\u0002²\u0006\f\u0010d\u001a\u00020\u00128\nX\u008a\u0084\u0002"}, d2 = {"Lw3/z2;", "type", "", "visualText", "Lkotlin/Function0;", "Ll30/j0;", "innerTextField", "Lv3/wb;", "labelPosition", "Lkotlin/Function1;", "Lv3/xb;", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "", "singleLine", "enabled", "isError", "Lr2/k;", "interactionSource", "Lt2/h3;", "contentPadding", "Lv3/ob;", "colors", "container", "l", "(Lw3/z2;Ljava/lang/CharSequence;Lz30/p;Lv3/wb;Lz30/q;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;ZZZLr2/k;Lt2/h3;Lv3/ob;Lz30/p;Lz3/q;II)V", "Lv4/r1;", "contentColor", "Lx5/b4;", "textStyle", "content", "s", "(JLx5/b4;Lz30/p;Lz3/q;I)V", "t", "(JLz30/p;Lz3/q;I)V", "Lo4/m;", "", "defaultErrorMessage", "z", "(Lo4/m;ZLjava/lang/String;)Lo4/m;", "Lv4/u1;", "color", "Lv4/e4;", "shape", "N", "(Lo4/m;Lv4/u1;Lv4/e4;)Lo4/m;", "Ll6/i;", "minHeight", "R", "(Lo4/m;Lz30/a;)Lo4/m;", "focused", "focusedBorderThickness", "unfocusedBorderThickness", "Lz3/t5;", "Ln2/x;", "y", "(ZZZLv3/ob;FFLz3/q;I)Lz3/t5;", "Q", "(Lz3/q;I)F", "M", "a", "F", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()F", "TextFieldPadding", "b", "C", "AboveLabelHorizontalPadding", "c", "B", "AboveLabelBottomPadding", "d", "K", "SupportingTopPadding", "e", "I", "PrefixSuffixTextPadding", "f", "G", "MinTextLineHeight", "g", "E", "MinFocusedLabelLineHeight", "h", "MinSupportingTextLineHeight", "J", "(Lv3/wb;)Z", "showExpandedLabel", "Lo4/e$b;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Lv3/wb;)Lo4/e$b;", "minimizedAlignment", m20.a.f49006c, "expandedAlignment", "showPlaceholder", "showPrefixSuffix", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f82715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f82716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f82717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f82718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f82719e = l6.i.j(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f82720f = l6.i.j(24);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f82721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f82722h;

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<u4.k> f82723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC3554wb f82724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h3 f82725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f82726d;

        /* JADX WARN: Multi-variable type inference failed */
        c(InterfaceC3848i2<u4.k> interfaceC3848i2, AbstractC3554wb abstractC3554wb, h3 h3Var, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            this.f82723a = interfaceC3848i2;
            this.f82724b = abstractC3554wb;
            this.f82725c = h3Var;
            this.f82726d = pVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(528115858, i11, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:255)");
            }
            o4.m mVarM = C3446p5.m(C2387e0.b(o4.m.INSTANCE, "Container"), new kotlin.jvm.internal.x(this.f82723a) { // from class: w3.q2.c.a
                @Override // kotlin.jvm.internal.x, g40.m
                public Object get() {
                    return ((InterfaceC3848i2) this.receiver).getValue();
                }

                @Override // kotlin.jvm.internal.x, g40.i
                public void set(Object obj) {
                    ((InterfaceC3848i2) this.receiver).setValue(obj);
                }
            }, q2.H(this.f82724b), this.f82725c);
            z30.p<InterfaceC3901q, Integer, l30.j0> pVar = this.f82726d;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), true);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarM);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            z30.p<n5.g, Integer, l30.j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.y yVar = t2.y.f70889a;
            pVar.invoke(interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f82727a;

        /* JADX WARN: Multi-variable type inference failed */
        d(z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            this.f82727a = pVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1729858187, i11, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:229)");
            }
            o4.m mVarB = C2387e0.b(o4.m.INSTANCE, "Container");
            z30.p<InterfaceC3901q, Integer, l30.j0> pVar = this.f82727a;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), true);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarB);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            z30.p<n5.g, Integer, l30.j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.y yVar = t2.y.f70889a;
            pVar.invoke(interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextStyle f82728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextStyle f82729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Float> f82730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<v4.r1> f82731d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f82732e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<v4.r1> f82733f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.q<InterfaceC3568xb, InterfaceC3901q, Integer, l30.j0> f82734g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ l f82735h;

        /* JADX INFO: compiled from: TextFieldImpl.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.p<InterfaceC3901q, Integer, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.q<InterfaceC3568xb, InterfaceC3901q, Integer, l30.j0> f82736a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f82737b;

            /* JADX WARN: Multi-variable type inference failed */
            a(z30.q<? super InterfaceC3568xb, ? super InterfaceC3901q, ? super Integer, l30.j0> qVar, l lVar) {
                this.f82736a = qVar;
                this.f82737b = lVar;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(1157484991, i11, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:147)");
                }
                this.f82736a.invoke(this.f82737b, interfaceC3901q, 6);
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
                a(interfaceC3901q, num.intValue());
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        e(TextStyle textStyle, TextStyle textStyle2, InterfaceC3928t5<Float> interfaceC3928t5, InterfaceC3928t5<v4.r1> interfaceC3928t52, boolean z11, InterfaceC3928t5<v4.r1> interfaceC3928t53, z30.q<? super InterfaceC3568xb, ? super InterfaceC3901q, ? super Integer, l30.j0> qVar, l lVar) {
            this.f82728a = textStyle;
            this.f82729b = textStyle2;
            this.f82730c = interfaceC3928t5;
            this.f82731d = interfaceC3928t52;
            this.f82732e = z11;
            this.f82733f = interfaceC3928t53;
            this.f82734g = qVar;
            this.f82735h = lVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1076580032, i11, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:139)");
            }
            TextStyle textStyleC = c4.c(this.f82728a, this.f82729b, this.f82730c.getValue().floatValue());
            boolean z11 = this.f82732e;
            InterfaceC3928t5<v4.r1> interfaceC3928t5 = this.f82733f;
            if (z11) {
                textStyleC = TextStyle.c(textStyleC, interfaceC3928t5.getValue().getValue(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            }
            q2.s(this.f82731d.getValue().getValue(), textStyleC, h4.m.e(1157484991, true, new a(this.f82734g, this.f82735h), interfaceC3901q, 54), interfaceC3901q, 384);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f82738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f82739b;

        /* JADX WARN: Multi-variable type inference failed */
        f(long j11, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            this.f82738a = j11;
            this.f82739b = pVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1736293487, i11, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:205)");
            }
            q2.t(this.f82738a, this.f82739b, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements z30.q<o4.m, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Float> f82740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f82741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextStyle f82742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f82743d;

        /* JADX WARN: Multi-variable type inference failed */
        g(InterfaceC3928t5<Float> interfaceC3928t5, long j11, TextStyle textStyle, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            this.f82740a = interfaceC3928t5;
            this.f82741b = j11;
            this.f82742c = textStyle;
            this.f82743d = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 c(InterfaceC3928t5 interfaceC3928t5, d3 d3Var) {
            d3Var.g(((Number) interfaceC3928t5.getValue()).floatValue());
            return l30.j0.f45804a;
        }

        public final void b(o4.m mVar, InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 6) == 0) {
                i11 |= interfaceC3901q.X(mVar) ? 4 : 2;
            }
            if (!interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1405547205, i11, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:161)");
            }
            boolean zX = interfaceC3901q.X(this.f82740a);
            final InterfaceC3928t5<Float> interfaceC3928t5 = this.f82740a;
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: w3.r2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q2.g.c(interfaceC3928t5, (d3) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarC = c3.c(mVar, (z30.l) objE);
            long j11 = this.f82741b;
            TextStyle textStyle = this.f82742c;
            z30.p<InterfaceC3901q, Integer, l30.j0> pVar = this.f82743d;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarC);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            z30.p<n5.g, Integer, l30.j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.y yVar = t2.y.f70889a;
            q2.s(j11, textStyle, pVar, interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ l30.j0 invoke(o4.m mVar, InterfaceC3901q interfaceC3901q, Integer num) {
            b(mVar, interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Float> f82744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f82745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextStyle f82746c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f82747d;

        /* JADX WARN: Multi-variable type inference failed */
        h(InterfaceC3928t5<Float> interfaceC3928t5, long j11, TextStyle textStyle, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            this.f82744a = interfaceC3928t5;
            this.f82745b = j11;
            this.f82746c = textStyle;
            this.f82747d = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 c(InterfaceC3928t5 interfaceC3928t5, d3 d3Var) {
            d3Var.g(((Number) interfaceC3928t5.getValue()).floatValue());
            return l30.j0.f45804a;
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(606594655, i11, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:178)");
            }
            m.Companion companion = o4.m.INSTANCE;
            boolean zX = interfaceC3901q.X(this.f82744a);
            final InterfaceC3928t5<Float> interfaceC3928t5 = this.f82744a;
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: w3.s2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q2.h.c(interfaceC3928t5, (d3) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarC = c3.c(companion, (z30.l) objE);
            long j11 = this.f82745b;
            TextStyle textStyle = this.f82746c;
            z30.p<InterfaceC3901q, Integer, l30.j0> pVar = this.f82747d;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarC);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            z30.p<n5.g, Integer, l30.j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            q2.s(j11, textStyle, pVar, interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            b(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Float> f82748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f82749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextStyle f82750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f82751d;

        /* JADX WARN: Multi-variable type inference failed */
        i(InterfaceC3928t5<Float> interfaceC3928t5, long j11, TextStyle textStyle, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            this.f82748a = interfaceC3928t5;
            this.f82749b = j11;
            this.f82750c = textStyle;
            this.f82751d = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 c(InterfaceC3928t5 interfaceC3928t5, d3 d3Var) {
            d3Var.g(((Number) interfaceC3928t5.getValue()).floatValue());
            return l30.j0.f45804a;
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-45078754, i11, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:192)");
            }
            m.Companion companion = o4.m.INSTANCE;
            boolean zX = interfaceC3901q.X(this.f82748a);
            final InterfaceC3928t5<Float> interfaceC3928t5 = this.f82748a;
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: w3.t2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q2.i.c(interfaceC3928t5, (d3) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarC = c3.c(companion, (z30.l) objE);
            long j11 = this.f82749b;
            TextStyle textStyle = this.f82750c;
            z30.p<InterfaceC3901q, Integer, l30.j0> pVar = this.f82751d;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarC);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            z30.p<n5.g, Integer, l30.j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            q2.s(j11, textStyle, pVar, interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            b(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f82752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextStyle f82753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f82754c;

        /* JADX WARN: Multi-variable type inference failed */
        j(long j11, TextStyle textStyle, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            this.f82752a = j11;
            this.f82753b = textStyle;
            this.f82754c = pVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(837168720, i11, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:218)");
            }
            q2.s(this.f82752a, this.f82753b, this.f82754c, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f82755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f82756b;

        /* JADX WARN: Multi-variable type inference failed */
        k(long j11, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
            this.f82755a = j11;
            this.f82756b = pVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1334518521, i11, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:211)");
            }
            q2.t(this.f82755a, this.f82756b, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"w3/q2$l", "Lv3/xb;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class l implements InterfaceC3568xb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Float> f82757a;

        l(InterfaceC3928t5<Float> interfaceC3928t5) {
            this.f82757a = interfaceC3928t5;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f82758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f82759b;

        static {
            int[] iArr = new int[z2.values().length];
            try {
                iArr[z2.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[z2.Outlined.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f82758a = iArr;
            int[] iArr2 = new int[n1.values().length];
            try {
                iArr2[n1.Focused.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[n1.UnfocusedEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[n1.UnfocusedNotEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f82759b = iArr2;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class n implements l1, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ z30.a f82760a;

        n(z30.a aVar) {
            this.f82760a = aVar;
        }

        @Override // kotlin.jvm.internal.m
        public final l30.i<?> c() {
            return this.f82760a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof l1) && (obj instanceof kotlin.jvm.internal.m)) {
                return kotlin.jvm.internal.s.e(c(), ((kotlin.jvm.internal.m) obj).c());
            }
            return false;
        }

        public final int hashCode() {
            return c().hashCode();
        }

        @Override // w3.l1
        public final /* synthetic */ float invoke() {
            return ((Number) this.f82760a.invoke()).floatValue();
        }
    }

    static {
        float f11 = 16;
        f82715a = l6.i.j(f11);
        float f12 = 4;
        f82716b = l6.i.j(f12);
        f82717c = l6.i.j(f12);
        f82718d = l6.i.j(f12);
        f82721g = l6.i.j(f11);
        f82722h = l6.i.j(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(String str, u5.i0 i0Var) {
        u5.g0.l(i0Var, str);
        return l30.j0.f45804a;
    }

    public static final float B() {
        return f82717c;
    }

    public static final float C() {
        return f82716b;
    }

    public static final e.b D(AbstractC3554wb abstractC3554wb) {
        if (abstractC3554wb instanceof AbstractC3554wb.a) {
            return ((AbstractC3554wb.a) abstractC3554wb).a();
        }
        if (abstractC3554wb instanceof AbstractC3554wb.Attached) {
            return ((AbstractC3554wb.Attached) abstractC3554wb).getExpandedAlignment();
        }
        throw new IllegalArgumentException("Unknown position: " + abstractC3554wb);
    }

    public static final float E() {
        return f82721g;
    }

    public static final float F() {
        return f82722h;
    }

    public static final float G() {
        return f82720f;
    }

    public static final e.b H(AbstractC3554wb abstractC3554wb) {
        if (abstractC3554wb instanceof AbstractC3554wb.a) {
            return ((AbstractC3554wb.a) abstractC3554wb).a();
        }
        if (abstractC3554wb instanceof AbstractC3554wb.Attached) {
            return ((AbstractC3554wb.Attached) abstractC3554wb).getMinimizedAlignment();
        }
        throw new IllegalArgumentException("Unknown position: " + abstractC3554wb);
    }

    public static final float I() {
        return f82719e;
    }

    private static final boolean J(AbstractC3554wb abstractC3554wb) {
        return (abstractC3554wb instanceof AbstractC3554wb.Attached) && !((AbstractC3554wb.Attached) abstractC3554wb).getAlwaysMinimize();
    }

    public static final float K() {
        return f82718d;
    }

    public static final float L() {
        return f82715a;
    }

    public static final float M(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1251545215, i11, -1, "androidx.compose.material3.internal.minimizedLabelHalfHeight (TextFieldImpl.kt:527)");
        }
        long jS = C3294f3.f77854a.e(interfaceC3901q, 6).getBodySmall().s();
        long jA = y3.o0.f89248a.A();
        if (!l6.w.j(jS)) {
            jS = jA;
        }
        float fJ = l6.i.j(((l6.e) interfaceC3901q.Q(androidx.compose.ui.platform.c1.h())).g0(jS) / 2);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return fJ;
    }

    public static final o4.m N(o4.m mVar, final v4.u1 u1Var, final e4 e4Var) {
        return s4.k.c(mVar, new z30.l() { // from class: w3.g2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return q2.O(e4Var, u1Var, (s4.e) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s4.l O(e4 e4Var, final v4.u1 u1Var, s4.e eVar) {
        final m3 m3VarA = e4Var.a(eVar.a(), eVar.getLayoutDirection(), eVar);
        return eVar.e(new z30.l() { // from class: w3.f2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return q2.P(m3VarA, u1Var, (x4.f) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P(m3 m3Var, v4.u1 u1Var, x4.f fVar) {
        n3.e(fVar, m3Var, u1Var.a(), 0.0f, null, null, 0, 60, null);
        return l30.j0.f45804a;
    }

    public static final float Q(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1986450462, i11, -1, "androidx.compose.material3.internal.textFieldHorizontalIconPadding (TextFieldImpl.kt:520)");
        }
        float value = ((l6.i) interfaceC3901q.Q(C3279e3.e())).getValue();
        if (Float.isNaN(value)) {
            value = l6.i.j(0);
        }
        float fJ = l6.i.j(f40.k.e(l6.i.j(l6.i.j(value - y3.i0.f89062a.d()) / 2), l6.i.j(0)));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return fJ;
    }

    public static final o4.m R(o4.m mVar, final z30.a<l6.i> aVar) {
        return C2415l0.a(mVar, new z30.q() { // from class: w3.j2
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return q2.S(aVar, (InterfaceC2461x0) obj, (InterfaceC2451u0) obj2, (l6.c) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2458w0 S(z30.a aVar, InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, l6.c cVar) {
        float value = ((l6.i) aVar.invoke()).getValue();
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.c.d(cVar.getValue(), 0, 0, l6.d.f(cVar.getValue(), !l6.i.l(value, l6.i.INSTANCE.c()) ? interfaceC2461x0.O0(value) : 0), 0, 11, null));
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: w3.k2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return q2.T(abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0720  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x081a  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x08e6  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x094f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(final w3.z2 r47, final java.lang.CharSequence r48, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r49, final kotlin.AbstractC3554wb r50, final z30.q<? super kotlin.InterfaceC3568xb, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r51, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r52, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r53, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r54, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r55, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r56, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r57, final boolean r58, final boolean r59, final boolean r60, final r2.k r61, final t2.h3 r62, final kotlin.C3437ob r63, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r64, kotlin.InterfaceC3901q r65, final int r66, final int r67) {
        /*
            Method dump skipped, instruction units count: 2451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.q2.l(w3.z2, java.lang.CharSequence, z30.p, v3.wb, z30.q, z30.p, z30.p, z30.p, z30.p, z30.p, z30.p, boolean, boolean, boolean, r2.k, t2.h3, v3.ob, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(InterfaceC3928t5 interfaceC3928t5) {
        return ((Number) interfaceC3928t5.getValue()).floatValue() > 0.0f;
    }

    private static final boolean n(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(AbstractC3554wb abstractC3554wb, InterfaceC3928t5 interfaceC3928t5, InterfaceC3848i2 interfaceC3848i2, u4.k kVar) {
        if (abstractC3554wb instanceof AbstractC3554wb.a) {
            return l30.j0.f45804a;
        }
        float fFloatValue = ((Number) interfaceC3928t5.getValue()).floatValue();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (kVar.getPackedValue() >> 32)) * fFloatValue;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (kVar.getPackedValue() & 4294967295L)) * fFloatValue;
        if (Float.intBitsToFloat((int) (((u4.k) interfaceC3848i2.getValue()).getPackedValue() >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((u4.k) interfaceC3848i2.getValue()).getPackedValue() & 4294967295L)) != fIntBitsToFloat2) {
            interfaceC3848i2.setValue(u4.k.c(u4.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L))));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(InterfaceC3928t5 interfaceC3928t5) {
        return ((Number) interfaceC3928t5.getValue()).floatValue() > 0.0f;
    }

    private static final boolean q(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(z2 z2Var, CharSequence charSequence, z30.p pVar, AbstractC3554wb abstractC3554wb, z30.q qVar, z30.p pVar2, z30.p pVar3, z30.p pVar4, z30.p pVar5, z30.p pVar6, z30.p pVar7, boolean z11, boolean z12, boolean z13, r2.k kVar, h3 h3Var, C3437ob c3437ob, z30.p pVar8, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(z2Var, charSequence, pVar, abstractC3554wb, qVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, z11, z12, z13, kVar, h3Var, c3437ob, pVar8, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(long j11, TextStyle textStyle, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        final z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar2;
        final TextStyle textStyle2;
        final long j12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(396611577);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.e(j11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(textStyle) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(396611577, i12, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:325)");
            }
            a2.b(j11, textStyle, pVar, interfaceC3901qJ, i12 & 1022);
            j12 = j11;
            textStyle2 = textStyle;
            pVar2 = pVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            pVar2 = pVar;
            textStyle2 = textStyle;
            j12 = j11;
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: w3.h2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q2.u(j12, textStyle2, pVar2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(final long j11, final z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(590397809);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.e(j11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(590397809, i12, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:330)");
            }
            C3881n0.c(C3412n1.a().d(v4.r1.j(j11)), pVar, interfaceC3901qJ, (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | C3877m3.f91614i);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: w3.i2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q2.v(j11, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(long j11, TextStyle textStyle, z30.p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        s(j11, textStyle, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(long j11, z30.p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        t(j11, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final InterfaceC3928t5<BorderStroke> y(boolean z11, boolean z12, boolean z13, C3437ob c3437ob, float f11, float f12, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3928t5<v4.r1> interfaceC3928t5P;
        InterfaceC3928t5<l6.i> interfaceC3928t5P2;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        if (C3804c0.m()) {
            C3804c0.q(2047013045, i11, -1, "androidx.compose.material3.internal.animateBorderStrokeAsState (TextFieldImpl.kt:472)");
        }
        long jH = c3437ob.h(z11, z12, z13);
        i2.h0 h0VarB = C3296f5.b(y3.u.FastEffects, interfaceC3901q2, 6);
        if (z11) {
            interfaceC3901q2.Y(-1674507999);
            interfaceC3928t5P = C2207g1.a(jH, h0VarB, null, null, interfaceC3901q, 0, 12);
            interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.R();
        } else {
            interfaceC3901q2.Y(-1674427244);
            interfaceC3928t5P = C3837g5.p(v4.r1.j(jH), interfaceC3901q2, 0);
            interfaceC3901q2.R();
        }
        InterfaceC3928t5<v4.r1> interfaceC3928t5 = interfaceC3928t5P;
        i2.h0 h0VarB2 = C3296f5.b(y3.u.FastSpatial, interfaceC3901q2, 6);
        if (z11) {
            interfaceC3901q2.Y(-1674245832);
            interfaceC3928t5P2 = i2.e.d(z13 ? f11 : f12, h0VarB2, null, null, interfaceC3901q2, 0, 12);
            interfaceC3901q2.R();
        } else {
            interfaceC3901q2.Y(-1674063769);
            interfaceC3928t5P2 = C3837g5.p(l6.i.d(f12), interfaceC3901q2, (i11 >> 15) & 14);
            interfaceC3901q2.R();
        }
        InterfaceC3928t5<BorderStroke> interfaceC3928t5P3 = C3837g5.p(n2.y.a(interfaceC3928t5P2.getValue().getValue(), interfaceC3928t5.getValue().getValue()), interfaceC3901q2, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5P3;
    }

    public static final o4.m z(o4.m mVar, boolean z11, final String str) {
        return z11 ? u5.w.d(mVar, false, new z30.l() { // from class: w3.l2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return q2.A(str, (u5.i0) obj);
            }
        }, 1, null) : mVar;
    }
}
