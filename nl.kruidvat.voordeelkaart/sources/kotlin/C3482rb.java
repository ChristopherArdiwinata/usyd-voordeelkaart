package kotlin;

import c6.e1;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import o3.SelectionColors;
import o3.k3;
import o4.m;
import r2.k;
import t2.e3;
import t2.h3;
import v4.e4;
import v4.r1;
import v4.u1;
import w3.q2;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.rb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0019\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014JU\u0010\u0016\u001a\u00020\t*\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017Jû\u0001\u0010)\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020&2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0007¢\u0006\u0004\b)\u0010*J5\u0010/\u001a\u00020&2\b\b\u0002\u0010+\u001a\u00020\u000f2\b\b\u0002\u0010,\u001a\u00020\u000f2\b\b\u0002\u0010-\u001a\u00020\u000f2\b\b\u0002\u0010.\u001a\u00020\u000f¢\u0006\u0004\b/\u00100J5\u00101\u001a\u00020&2\b\b\u0002\u0010+\u001a\u00020\u000f2\b\b\u0002\u0010-\u001a\u00020\u000f2\b\b\u0002\u0010,\u001a\u00020\u000f2\b\b\u0002\u0010.\u001a\u00020\u000f¢\u0006\u0004\b1\u00100J7\u00102\u001a\u00020&2\b\b\u0002\u0010+\u001a\u00020\u000f2\b\b\u0002\u0010-\u001a\u00020\u000f2\b\b\u0002\u0010,\u001a\u00020\u000f2\b\b\u0002\u0010.\u001a\u00020\u000fH\u0000¢\u0006\u0004\b2\u00100J\u000f\u00103\u001a\u00020\u000bH\u0007¢\u0006\u0004\b3\u00104J¿\u0003\u0010b\u001a\u00020\u000b2\b\b\u0002\u00106\u001a\u0002052\b\b\u0002\u00107\u001a\u0002052\b\b\u0002\u00108\u001a\u0002052\b\b\u0002\u00109\u001a\u0002052\b\b\u0002\u0010:\u001a\u0002052\b\b\u0002\u0010;\u001a\u0002052\b\b\u0002\u0010<\u001a\u0002052\b\b\u0002\u0010=\u001a\u0002052\b\b\u0002\u0010>\u001a\u0002052\b\b\u0002\u0010?\u001a\u0002052\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@2\b\b\u0002\u0010B\u001a\u0002052\b\b\u0002\u0010C\u001a\u0002052\b\b\u0002\u0010D\u001a\u0002052\b\b\u0002\u0010E\u001a\u0002052\b\b\u0002\u0010F\u001a\u0002052\b\b\u0002\u0010G\u001a\u0002052\b\b\u0002\u0010H\u001a\u0002052\b\b\u0002\u0010I\u001a\u0002052\b\b\u0002\u0010J\u001a\u0002052\b\b\u0002\u0010K\u001a\u0002052\b\b\u0002\u0010L\u001a\u0002052\b\b\u0002\u0010M\u001a\u0002052\b\b\u0002\u0010N\u001a\u0002052\b\b\u0002\u0010O\u001a\u0002052\b\b\u0002\u0010P\u001a\u0002052\b\b\u0002\u0010Q\u001a\u0002052\b\b\u0002\u0010R\u001a\u0002052\b\b\u0002\u0010S\u001a\u0002052\b\b\u0002\u0010T\u001a\u0002052\b\b\u0002\u0010U\u001a\u0002052\b\b\u0002\u0010V\u001a\u0002052\b\b\u0002\u0010W\u001a\u0002052\b\b\u0002\u0010X\u001a\u0002052\b\b\u0002\u0010Y\u001a\u0002052\b\b\u0002\u0010Z\u001a\u0002052\b\b\u0002\u0010[\u001a\u0002052\b\b\u0002\u0010\\\u001a\u0002052\b\b\u0002\u0010]\u001a\u0002052\b\b\u0002\u0010^\u001a\u0002052\b\b\u0002\u0010_\u001a\u0002052\b\b\u0002\u0010`\u001a\u0002052\b\b\u0002\u0010a\u001a\u000205H\u0007¢\u0006\u0004\bb\u0010cJ\u001b\u0010f\u001a\u00020\u000b*\u00020d2\u0006\u0010e\u001a\u00020@H\u0000¢\u0006\u0004\bf\u0010gR\u0017\u0010l\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u0017\u0010n\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010i\u001a\u0004\bm\u0010kR\u0017\u0010q\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bo\u0010i\u001a\u0004\bp\u0010kR\u0017\u0010s\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b)\u0010i\u001a\u0004\br\u0010kR \u0010w\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bt\u0010i\u0012\u0004\bv\u0010\u0003\u001a\u0004\bu\u0010kR \u0010z\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010i\u0012\u0004\by\u0010\u0003\u001a\u0004\bx\u0010kR\u0011\u0010\u000e\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b{\u0010|¨\u0006}"}, d2 = {"Lv3/rb;", "", "<init>", "()V", "", "enabled", "isError", "Lr2/k;", "interactionSource", "Lo4/m;", "modifier", "Lv3/ob;", "colors", "Lv4/e4;", "shape", "Ll6/i;", "focusedIndicatorLineThickness", "unfocusedIndicatorLineThickness", "Ll30/j0;", "c", "(ZZLr2/k;Lo4/m;Lv3/ob;Lv4/e4;FFLz3/q;II)V", "textFieldShape", "s", "(Lo4/m;ZZLr2/k;Lv3/ob;Lv4/e4;FF)Lo4/m;", "", "value", "Lkotlin/Function0;", "innerTextField", "singleLine", "Lc6/e1;", "visualTransformation", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "Lt2/h3;", "contentPadding", "container", "e", "(Ljava/lang/String;Lz30/p;ZZLc6/e1;Lr2/k;ZLz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lv4/e4;Lv3/ob;Lt2/h3;Lz30/p;Lz3/q;III)V", "start", "end", "top", "bottom", "i", "(FFFF)Lt2/h3;", "k", "t", "g", "(Lz3/q;I)Lv3/ob;", "Lv4/r1;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "Lo3/i3;", "selectionColors", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "h", "(JJJJJJJJJJLo3/i3;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLz3/q;IIIIIII)Lv3/ob;", "Lv3/c1;", "localTextSelectionColors", "m", "(Lv3/c1;Lo3/i3;)Lv3/ob;", "b", "F", "o", "()F", "MinHeight", "p", "MinWidth", "d", "r", "UnfocusedIndicatorThickness", "n", "FocusedIndicatorThickness", "f", "getUnfocusedBorderThickness-D9Ej5fM", "getUnfocusedBorderThickness-D9Ej5fM$annotations", "UnfocusedBorderThickness", "getFocusedBorderThickness-D9Ej5fM", "getFocusedBorderThickness-D9Ej5fM$annotations", "FocusedBorderThickness", "q", "(Lz3/q;I)Lv4/e4;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3482rb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3482rb f79227a = new C3482rb();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float MinHeight = i.j(56);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float MinWidth = i.j(280);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float UnfocusedIndicatorThickness;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float FocusedIndicatorThickness;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float UnfocusedBorderThickness;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float FocusedBorderThickness;

    /* JADX INFO: renamed from: v3.rb$b */
    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f79234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f79235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f79236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C3437ob f79237d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e4 f79238e;

        b(boolean z11, boolean z12, k kVar, C3437ob c3437ob, e4 e4Var) {
            this.f79234a = z11;
            this.f79235b = z12;
            this.f79236c = kVar;
            this.f79237d = c3437ob;
            this.f79238e = e4Var;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(417908150, i11, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
            }
            C3482rb c3482rb = C3482rb.f79227a;
            c3482rb.c(this.f79234a, this.f79235b, this.f79236c, m.INSTANCE, this.f79237d, this.f79238e, c3482rb.n(), c3482rb.r(), interfaceC3901q, 114822144, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.rb$c */
    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements q<InterfaceC3568xb, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79239a;

        /* JADX WARN: Multi-variable type inference failed */
        c(p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
            this.f79239a = pVar;
        }

        public final void a(InterfaceC3568xb interfaceC3568xb, InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1110058497, i11, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
            }
            this.f79239a.invoke(interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3568xb interfaceC3568xb, InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3568xb, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.rb$d */
    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements u1, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ z30.a f79240a;

        d(z30.a aVar) {
            this.f79240a = aVar;
        }

        @Override // v4.u1
        public final /* synthetic */ long a() {
            return ((r1) this.f79240a.invoke()).getValue();
        }

        @Override // kotlin.jvm.internal.m
        public final l30.i<?> c() {
            return this.f79240a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u1) && (obj instanceof kotlin.jvm.internal.m)) {
                return s.e(c(), ((kotlin.jvm.internal.m) obj).c());
            }
            return false;
        }

        public final int hashCode() {
            return c().hashCode();
        }
    }

    static {
        float fJ = i.j(1);
        UnfocusedIndicatorThickness = fJ;
        float fJ2 = i.j(2);
        FocusedIndicatorThickness = fJ2;
        UnfocusedBorderThickness = fJ;
        FocusedBorderThickness = fJ2;
    }

    private C3482rb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(C3482rb c3482rb, boolean z11, boolean z12, k kVar, m mVar, C3437ob c3437ob, e4 e4Var, float f11, float f12, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c3482rb.c(z11, z12, kVar, mVar, c3437ob, e4Var, f11, f12, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(C3482rb c3482rb, String str, p pVar, boolean z11, boolean z12, e1 e1Var, k kVar, boolean z13, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, p pVar8, e4 e4Var, C3437ob c3437ob, h3 h3Var, p pVar9, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        c3482rb.e(str, pVar, z11, z12, e1Var, kVar, z13, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, e4Var, c3437ob, h3Var, pVar9, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    public static /* synthetic */ h3 j(C3482rb c3482rb, float f11, float f12, float f13, float f14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = q2.L();
        }
        if ((i11 & 2) != 0) {
            f12 = q2.L();
        }
        if ((i11 & 4) != 0) {
            f13 = C3540vb.i();
        }
        if ((i11 & 8) != 0) {
            f14 = C3540vb.i();
        }
        return c3482rb.i(f11, f12, f13, f14);
    }

    public static /* synthetic */ h3 l(C3482rb c3482rb, float f11, float f12, float f13, float f14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = q2.L();
        }
        if ((i11 & 2) != 0) {
            f12 = q2.L();
        }
        if ((i11 & 4) != 0) {
            f13 = q2.L();
        }
        if ((i11 & 8) != 0) {
            f14 = q2.L();
        }
        return c3482rb.k(f11, f12, f13, f14);
    }

    public static /* synthetic */ h3 u(C3482rb c3482rb, float f11, float f12, float f13, float f14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = q2.L();
        }
        if ((i11 & 2) != 0) {
            f12 = q2.K();
        }
        if ((i11 & 4) != 0) {
            f13 = q2.L();
        }
        if ((i11 & 8) != 0) {
            f14 = i.j(0);
        }
        return c3482rb.t(f11, f12, f13, f14);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(final boolean r22, final boolean r23, final r2.k r24, o4.m r25, kotlin.C3437ob r26, v4.e4 r27, float r28, float r29, kotlin.InterfaceC3901q r30, final int r31, final int r32) {
        /*
            Method dump skipped, instruction units count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3482rb.c(boolean, boolean, r2.k, o4.m, v3.ob, v4.e4, float, float, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(final java.lang.String r36, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r37, final boolean r38, final boolean r39, final c6.e1 r40, final r2.k r41, boolean r42, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r43, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r44, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r45, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r46, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r47, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r48, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r49, v4.e4 r50, kotlin.C3437ob r51, t2.h3 r52, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r53, kotlin.InterfaceC3901q r54, final int r55, final int r56, final int r57) {
        /*
            Method dump skipped, instruction units count: 1302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3482rb.e(java.lang.String, z30.p, boolean, boolean, c6.e1, r2.k, boolean, z30.p, z30.p, z30.p, z30.p, z30.p, z30.p, z30.p, v4.e4, v3.ob, t2.h3, z30.p, z3.q, int, int, int):void");
    }

    public final C3437ob g(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(831731228, i11, -1, "androidx.compose.material3.TextFieldDefaults.colors (TextFieldDefaults.kt:478)");
        }
        C3437ob c3437obM = m(C3294f3.f77854a.a(interfaceC3901q, 6), (SelectionColors) interfaceC3901q.Q(k3.c()));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3437obM;
    }

    public final C3437ob h(long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j21, SelectionColors selectionColors, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j51, long j52, long j53, long j54, long j55, long j56, InterfaceC3901q interfaceC3901q, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        long j57;
        SelectionColors selectionColors2;
        long jH = (i16 & 1) != 0 ? r1.INSTANCE.h() : j11;
        long jH2 = (i16 & 2) != 0 ? r1.INSTANCE.h() : j12;
        long jH3 = (i16 & 4) != 0 ? r1.INSTANCE.h() : j13;
        long jH4 = (i16 & 8) != 0 ? r1.INSTANCE.h() : j14;
        long jH5 = (i16 & 16) != 0 ? r1.INSTANCE.h() : j15;
        long jH6 = (i16 & 32) != 0 ? r1.INSTANCE.h() : j16;
        long jH7 = (i16 & 64) != 0 ? r1.INSTANCE.h() : j17;
        long j58 = jH;
        long jH8 = (i16 & 128) != 0 ? r1.INSTANCE.h() : j18;
        long jH9 = (i16 & 256) != 0 ? r1.INSTANCE.h() : j19;
        long jH10 = (i16 & 512) != 0 ? r1.INSTANCE.h() : j21;
        SelectionColors selectionColors3 = (i16 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : selectionColors;
        long jH11 = (i16 & 2048) != 0 ? r1.INSTANCE.h() : j22;
        long jH12 = (i16 & 4096) != 0 ? r1.INSTANCE.h() : j23;
        long jH13 = (i16 & 8192) != 0 ? r1.INSTANCE.h() : j24;
        long jH14 = (i16 & 16384) != 0 ? r1.INSTANCE.h() : j25;
        long jH15 = (32768 & i16) != 0 ? r1.INSTANCE.h() : j26;
        long jH16 = (65536 & i16) != 0 ? r1.INSTANCE.h() : j27;
        long jH17 = (131072 & i16) != 0 ? r1.INSTANCE.h() : j28;
        long jH18 = (262144 & i16) != 0 ? r1.INSTANCE.h() : j29;
        long jH19 = (524288 & i16) != 0 ? r1.INSTANCE.h() : j31;
        long jH20 = (1048576 & i16) != 0 ? r1.INSTANCE.h() : j32;
        long jH21 = (2097152 & i16) != 0 ? r1.INSTANCE.h() : j33;
        long jH22 = (4194304 & i16) != 0 ? r1.INSTANCE.h() : j34;
        long jH23 = (8388608 & i16) != 0 ? r1.INSTANCE.h() : j35;
        long jH24 = (16777216 & i16) != 0 ? r1.INSTANCE.h() : j36;
        long jH25 = (33554432 & i16) != 0 ? r1.INSTANCE.h() : j37;
        long jH26 = (67108864 & i16) != 0 ? r1.INSTANCE.h() : j38;
        long jH27 = (134217728 & i16) != 0 ? r1.INSTANCE.h() : j39;
        long jH28 = (268435456 & i16) != 0 ? r1.INSTANCE.h() : j41;
        long jH29 = (536870912 & i16) != 0 ? r1.INSTANCE.h() : j42;
        long jH30 = (i16 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? r1.INSTANCE.h() : j43;
        long jH31 = (i17 & 1) != 0 ? r1.INSTANCE.h() : j44;
        long jH32 = (i17 & 2) != 0 ? r1.INSTANCE.h() : j45;
        long jH33 = (i17 & 4) != 0 ? r1.INSTANCE.h() : j46;
        long jH34 = (i17 & 8) != 0 ? r1.INSTANCE.h() : j47;
        long jH35 = (i17 & 16) != 0 ? r1.INSTANCE.h() : j48;
        long jH36 = (i17 & 32) != 0 ? r1.INSTANCE.h() : j49;
        long jH37 = (i17 & 64) != 0 ? r1.INSTANCE.h() : j51;
        long jH38 = (i17 & 128) != 0 ? r1.INSTANCE.h() : j52;
        long jH39 = (i17 & 256) != 0 ? r1.INSTANCE.h() : j53;
        long jH40 = (i17 & 512) != 0 ? r1.INSTANCE.h() : j54;
        long jH41 = (i17 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? r1.INSTANCE.h() : j55;
        long jH42 = (i17 & 2048) != 0 ? r1.INSTANCE.h() : j56;
        if (C3804c0.m()) {
            j57 = jH42;
            selectionColors2 = selectionColors3;
            C3804c0.q(1513344955, i11, i12, "androidx.compose.material3.TextFieldDefaults.colors (TextFieldDefaults.kt:580)");
        } else {
            j57 = jH42;
            selectionColors2 = selectionColors3;
        }
        C3437ob c3437obC = m(C3294f3.f77854a.a(interfaceC3901q, 6), (SelectionColors) interfaceC3901q.Q(k3.c())).c(j58, jH2, jH3, jH4, jH5, jH6, jH7, jH8, jH9, jH10, selectionColors2, jH11, jH12, jH13, jH14, jH15, jH16, jH17, jH18, jH19, jH20, jH21, jH22, jH23, jH24, jH25, jH26, jH27, jH28, jH29, jH30, jH31, jH32, jH33, jH34, jH35, jH36, jH37, jH38, jH39, jH40, jH41, j57);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3437obC;
    }

    public final h3 i(float start, float end, float top, float bottom) {
        return e3.h(start, top, end, bottom);
    }

    public final h3 k(float start, float top, float end, float bottom) {
        return e3.h(start, top, end, bottom);
    }

    public final C3437ob m(ColorScheme colorScheme, SelectionColors selectionColors) {
        C3437ob defaultTextFieldColorsCached = colorScheme.getDefaultTextFieldColorsCached();
        if (defaultTextFieldColorsCached != null) {
            if (!s.e(defaultTextFieldColorsCached.getTextSelectionColors(), selectionColors)) {
                defaultTextFieldColorsCached = C3437ob.d(defaultTextFieldColorsCached, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, selectionColors, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1025, 2047, null);
                colorScheme.q0(defaultTextFieldColorsCached);
            }
            if (defaultTextFieldColorsCached != null) {
                return defaultTextFieldColorsCached;
            }
        }
        y3.q qVar = y3.q.f89346a;
        C3437ob c3437ob = new C3437ob(C3292f1.h(colorScheme, qVar.y()), C3292f1.h(colorScheme, qVar.D()), r1.n(C3292f1.h(colorScheme, qVar.g()), qVar.h(), 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, qVar.s()), C3292f1.h(colorScheme, qVar.c()), C3292f1.h(colorScheme, qVar.c()), C3292f1.h(colorScheme, qVar.c()), C3292f1.h(colorScheme, qVar.c()), C3292f1.h(colorScheme, qVar.b()), C3292f1.h(colorScheme, qVar.r()), selectionColors, C3292f1.h(colorScheme, qVar.x()), C3292f1.h(colorScheme, qVar.a()), r1.n(C3292f1.h(colorScheme, qVar.e()), qVar.f(), 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, qVar.q()), C3292f1.h(colorScheme, qVar.A()), C3292f1.h(colorScheme, qVar.I()), r1.n(C3292f1.h(colorScheme, qVar.k()), qVar.l(), 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, qVar.u()), C3292f1.h(colorScheme, qVar.C()), C3292f1.h(colorScheme, qVar.K()), r1.n(C3292f1.h(colorScheme, qVar.o()), qVar.p(), 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, qVar.w()), C3292f1.h(colorScheme, qVar.z()), C3292f1.h(colorScheme, qVar.H()), r1.n(C3292f1.h(colorScheme, qVar.i()), qVar.j(), 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, qVar.t()), C3292f1.h(colorScheme, qVar.E()), C3292f1.h(colorScheme, qVar.E()), r1.n(C3292f1.h(colorScheme, qVar.g()), qVar.h(), 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, qVar.E()), C3292f1.h(colorScheme, qVar.B()), C3292f1.h(colorScheme, qVar.J()), r1.n(C3292f1.h(colorScheme, qVar.m()), qVar.n(), 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, qVar.v()), C3292f1.h(colorScheme, qVar.F()), C3292f1.h(colorScheme, qVar.F()), r1.n(C3292f1.h(colorScheme, qVar.F()), qVar.h(), 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, qVar.F()), C3292f1.h(colorScheme, qVar.G()), C3292f1.h(colorScheme, qVar.G()), r1.n(C3292f1.h(colorScheme, qVar.G()), qVar.h(), 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, qVar.G()), null);
        colorScheme.q0(c3437ob);
        return c3437ob;
    }

    public final float n() {
        return FocusedIndicatorThickness;
    }

    public final float o() {
        return MinHeight;
    }

    public final float p() {
        return MinWidth;
    }

    public final e4 q(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1941327459, i11, -1, "androidx.compose.material3.TextFieldDefaults.<get-shape> (TextFieldDefaults.kt:68)");
        }
        e4 e4VarG = C3328h7.g(y3.q.f89346a.d(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return e4VarG;
    }

    public final float r() {
        return UnfocusedIndicatorThickness;
    }

    public final m s(m mVar, boolean z11, boolean z12, k kVar, C3437ob c3437ob, e4 e4Var, float f11, float f12) {
        return mVar.x(new IndicatorLineElement(z11, z12, kVar, c3437ob, e4Var, f11, f12, null));
    }

    public final h3 t(float start, float top, float end, float bottom) {
        return e3.h(start, top, end, bottom);
    }
}
