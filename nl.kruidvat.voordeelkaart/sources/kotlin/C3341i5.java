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
import w3.q2;
import y3.w;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.i5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014Jñ\u0001\u0010&\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020#2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\u0017H\u0007¢\u0006\u0004\b&\u0010'J5\u0010,\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020\u000f2\b\b\u0002\u0010)\u001a\u00020\u000f2\b\b\u0002\u0010*\u001a\u00020\u000f2\b\b\u0002\u0010+\u001a\u00020\u000f¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0007¢\u0006\u0004\b.\u0010/J¿\u0003\u0010]\u001a\u00020\u000b2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00102\u001a\u0002002\b\b\u0002\u00103\u001a\u0002002\b\b\u0002\u00104\u001a\u0002002\b\b\u0002\u00105\u001a\u0002002\b\b\u0002\u00106\u001a\u0002002\b\b\u0002\u00107\u001a\u0002002\b\b\u0002\u00108\u001a\u0002002\b\b\u0002\u00109\u001a\u0002002\b\b\u0002\u0010:\u001a\u0002002\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;2\b\b\u0002\u0010=\u001a\u0002002\b\b\u0002\u0010>\u001a\u0002002\b\b\u0002\u0010?\u001a\u0002002\b\b\u0002\u0010@\u001a\u0002002\b\b\u0002\u0010A\u001a\u0002002\b\b\u0002\u0010B\u001a\u0002002\b\b\u0002\u0010C\u001a\u0002002\b\b\u0002\u0010D\u001a\u0002002\b\b\u0002\u0010E\u001a\u0002002\b\b\u0002\u0010F\u001a\u0002002\b\b\u0002\u0010G\u001a\u0002002\b\b\u0002\u0010H\u001a\u0002002\b\b\u0002\u0010I\u001a\u0002002\b\b\u0002\u0010J\u001a\u0002002\b\b\u0002\u0010K\u001a\u0002002\b\b\u0002\u0010L\u001a\u0002002\b\b\u0002\u0010M\u001a\u0002002\b\b\u0002\u0010N\u001a\u0002002\b\b\u0002\u0010O\u001a\u0002002\b\b\u0002\u0010P\u001a\u0002002\b\b\u0002\u0010Q\u001a\u0002002\b\b\u0002\u0010R\u001a\u0002002\b\b\u0002\u0010S\u001a\u0002002\b\b\u0002\u0010T\u001a\u0002002\b\b\u0002\u0010U\u001a\u0002002\b\b\u0002\u0010V\u001a\u0002002\b\b\u0002\u0010W\u001a\u0002002\b\b\u0002\u0010X\u001a\u0002002\b\b\u0002\u0010Y\u001a\u0002002\b\b\u0002\u0010Z\u001a\u0002002\b\b\u0002\u0010[\u001a\u0002002\b\b\u0002\u0010\\\u001a\u000200H\u0007¢\u0006\u0004\b]\u0010^R\u0017\u0010c\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0017\u0010e\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010`\u001a\u0004\bd\u0010bR\u0017\u0010h\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bf\u0010`\u001a\u0004\bg\u0010bR\u0017\u0010j\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b&\u0010`\u001a\u0004\bi\u0010bR\u0011\u0010\u000e\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0018\u0010p\u001a\u00020\u000b*\u00020m8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bn\u0010o¨\u0006q"}, d2 = {"Lv3/i5;", "", "<init>", "()V", "", "enabled", "isError", "Lr2/k;", "interactionSource", "Lo4/m;", "modifier", "Lv3/ob;", "colors", "Lv4/e4;", "shape", "Ll6/i;", "focusedBorderThickness", "unfocusedBorderThickness", "Ll30/j0;", "c", "(ZZLr2/k;Lo4/m;Lv3/ob;Lv4/e4;FFLz3/q;II)V", "", "value", "Lkotlin/Function0;", "innerTextField", "singleLine", "Lc6/e1;", "visualTransformation", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "Lt2/h3;", "contentPadding", "container", "e", "(Ljava/lang/String;Lz30/p;ZZLc6/e1;Lr2/k;ZLz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lv3/ob;Lt2/h3;Lz30/p;Lz3/q;III)V", "start", "top", "end", "bottom", "i", "(FFFF)Lt2/h3;", "g", "(Lz3/q;I)Lv3/ob;", "Lv4/r1;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "Lo3/i3;", "selectionColors", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "h", "(JJJJJJJJJJLo3/i3;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLz3/q;IIIIIII)Lv3/ob;", "b", "F", "m", "()F", "MinHeight", "n", "MinWidth", "d", "p", "UnfocusedBorderThickness", "l", "FocusedBorderThickness", "o", "(Lz3/q;I)Lv4/e4;", "Lv3/c1;", "k", "(Lv3/c1;Lz3/q;I)Lv3/ob;", "defaultOutlinedTextFieldColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3341i5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3341i5 f78259a = new C3341i5();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float MinHeight = i.j(56);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float MinWidth = i.j(280);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float UnfocusedBorderThickness = i.j(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float FocusedBorderThickness = i.j(2);

    /* JADX INFO: renamed from: v3.i5$b */
    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f78264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f78265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f78266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C3437ob f78267d;

        b(boolean z11, boolean z12, k kVar, C3437ob c3437ob) {
            this.f78264a = z11;
            this.f78265b = z12;
            this.f78266c = kVar;
            this.f78267d = c3437ob;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-896270173, i11, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
            }
            C3341i5 c3341i5 = C3341i5.f78259a;
            c3341i5.c(this.f78264a, this.f78265b, this.f78266c, m.INSTANCE, this.f78267d, c3341i5.o(interfaceC3901q, 6), c3341i5.l(), c3341i5.p(), interfaceC3901q, 114822144, 0);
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

    /* JADX INFO: renamed from: v3.i5$c */
    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements q<InterfaceC3568xb, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78268a;

        /* JADX WARN: Multi-variable type inference failed */
        c(p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
            this.f78268a = pVar;
        }

        public final void a(InterfaceC3568xb interfaceC3568xb, InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1459717586, i11, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
            }
            this.f78268a.invoke(interfaceC3901q, 0);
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

    private C3341i5() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(C3341i5 c3341i5, boolean z11, boolean z12, k kVar, m mVar, C3437ob c3437ob, e4 e4Var, float f11, float f12, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c3341i5.c(z11, z12, kVar, mVar, c3437ob, e4Var, f11, f12, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(C3341i5 c3341i5, String str, p pVar, boolean z11, boolean z12, e1 e1Var, k kVar, boolean z13, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, p pVar8, C3437ob c3437ob, h3 h3Var, p pVar9, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        c3341i5.e(str, pVar, z11, z12, e1Var, kVar, z13, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, c3437ob, h3Var, pVar9, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    public static /* synthetic */ h3 j(C3341i5 c3341i5, float f11, float f12, float f13, float f14, int i11, Object obj) {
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
        return c3341i5.i(f11, f12, f13, f14);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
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
    public final void c(final boolean r21, final boolean r22, final r2.k r23, o4.m r24, kotlin.C3437ob r25, v4.e4 r26, float r27, float r28, kotlin.InterfaceC3901q r29, final int r30, final int r31) {
        /*
            Method dump skipped, instruction units count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3341i5.c(boolean, boolean, r2.k, o4.m, v3.ob, v4.e4, float, float, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:275:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(final java.lang.String r37, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r38, final boolean r39, final boolean r40, final c6.e1 r41, final r2.k r42, boolean r43, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r44, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r45, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r46, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r47, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r48, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r49, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r50, kotlin.C3437ob r51, t2.h3 r52, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r53, kotlin.InterfaceC3901q r54, final int r55, final int r56, final int r57) {
        /*
            Method dump skipped, instruction units count: 1210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3341i5.e(java.lang.String, z30.p, boolean, boolean, c6.e1, r2.k, boolean, z30.p, z30.p, z30.p, z30.p, z30.p, z30.p, z30.p, v3.ob, t2.h3, z30.p, z3.q, int, int, int):void");
    }

    public final C3437ob g(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-471651810, i11, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1215)");
        }
        C3437ob c3437obK = k(C3294f3.f77854a.a(interfaceC3901q, 6), interfaceC3901q, (i11 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3437obK;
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
            C3804c0.q(1767617725, i11, i12, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1317)");
        } else {
            j57 = jH42;
            selectionColors2 = selectionColors3;
        }
        C3437ob c3437obC = k(C3294f3.f77854a.a(interfaceC3901q, 6), interfaceC3901q, (i15 >> 6) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle).c(j58, jH2, jH3, jH4, jH5, jH6, jH7, jH8, jH9, jH10, selectionColors2, jH11, jH12, jH13, jH14, jH15, jH16, jH17, jH18, jH19, jH20, jH21, jH22, jH23, jH24, jH25, jH26, jH27, jH28, jH29, jH30, jH31, jH32, jH33, jH34, jH35, jH36, jH37, jH38, jH39, jH40, jH41, j57);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3437obC;
    }

    public final h3 i(float start, float top, float end, float bottom) {
        return e3.h(start, top, end, bottom);
    }

    public final C3437ob k(ColorScheme colorScheme, InterfaceC3901q interfaceC3901q, int i11) {
        C3437ob c3437ob;
        if (C3804c0.m()) {
            C3804c0.q(-292363577, i11, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-defaultOutlinedTextFieldColors> (TextFieldDefaults.kt:1365)");
        }
        C3437ob defaultOutlinedTextFieldColorsCached = colorScheme.getDefaultOutlinedTextFieldColorsCached();
        if (defaultOutlinedTextFieldColorsCached == null) {
            interfaceC3901q.Y(390452338);
            interfaceC3901q.R();
            c3437ob = null;
        } else {
            interfaceC3901q.Y(390452339);
            SelectionColors selectionColors = (SelectionColors) interfaceC3901q.Q(k3.c());
            if (!s.e(defaultOutlinedTextFieldColorsCached.getTextSelectionColors(), selectionColors)) {
                defaultOutlinedTextFieldColorsCached = C3437ob.d(defaultOutlinedTextFieldColorsCached, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, selectionColors, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1025, 2047, null);
                colorScheme.l0(defaultOutlinedTextFieldColorsCached);
            }
            interfaceC3901q.R();
            c3437ob = defaultOutlinedTextFieldColorsCached;
        }
        if (c3437ob == null) {
            interfaceC3901q.Y(-1788321191);
            w wVar = w.f89477a;
            long jH = C3292f1.h(colorScheme, wVar.p());
            long jH2 = C3292f1.h(colorScheme, wVar.v());
            long jN = r1.n(C3292f1.h(colorScheme, wVar.c()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            long jH3 = C3292f1.h(colorScheme, wVar.j());
            r1.Companion companion = r1.INSTANCE;
            C3437ob c3437ob2 = new C3437ob(jH, jH2, jN, jH3, companion.g(), companion.g(), companion.g(), companion.g(), C3292f1.h(colorScheme, wVar.a()), C3292f1.h(colorScheme, wVar.i()), (SelectionColors) interfaceC3901q.Q(k3.c()), C3292f1.h(colorScheme, wVar.s()), C3292f1.h(colorScheme, wVar.B()), r1.n(C3292f1.h(colorScheme, wVar.f()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, wVar.m()), C3292f1.h(colorScheme, wVar.r()), C3292f1.h(colorScheme, wVar.A()), r1.n(C3292f1.h(colorScheme, wVar.e()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, wVar.l()), C3292f1.h(colorScheme, wVar.u()), C3292f1.h(colorScheme, wVar.D()), r1.n(C3292f1.h(colorScheme, wVar.h()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, wVar.o()), C3292f1.h(colorScheme, wVar.q()), C3292f1.h(colorScheme, wVar.z()), r1.n(C3292f1.h(colorScheme, wVar.d()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, wVar.k()), C3292f1.h(colorScheme, wVar.w()), C3292f1.h(colorScheme, wVar.w()), r1.n(C3292f1.h(colorScheme, wVar.c()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, wVar.w()), C3292f1.h(colorScheme, wVar.t()), C3292f1.h(colorScheme, wVar.C()), r1.n(C3292f1.h(colorScheme, wVar.g()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, wVar.n()), C3292f1.h(colorScheme, wVar.x()), C3292f1.h(colorScheme, wVar.x()), r1.n(C3292f1.h(colorScheme, wVar.x()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, wVar.x()), C3292f1.h(colorScheme, wVar.y()), C3292f1.h(colorScheme, wVar.y()), r1.n(C3292f1.h(colorScheme, wVar.y()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, wVar.y()), null);
            colorScheme.l0(c3437ob2);
            interfaceC3901q.R();
            c3437ob = c3437ob2;
        } else {
            interfaceC3901q.Y(-1788515437);
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3437ob;
    }

    public final float l() {
        return FocusedBorderThickness;
    }

    public final float m() {
        return MinHeight;
    }

    public final float n() {
        return MinWidth;
    }

    public final e4 o(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1066756961, i11, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-shape> (TextFieldDefaults.kt:887)");
        }
        e4 e4VarG = C3328h7.g(w.f89477a.b(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return e4VarG;
    }

    public final float p() {
        return UnfocusedBorderThickness;
    }
}
