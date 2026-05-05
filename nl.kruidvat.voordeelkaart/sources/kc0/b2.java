package kc0;

import android.view.View;
import com.adyen.threeds2.R;
import j$.time.LocalDate;
import kotlin.C1440u;
import kotlin.C3437ob;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: KVFormDate.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u001aw\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001e²\u0006\u000e\u0010\u0018\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0019\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001d\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "default", "Lkc0/j;", "formDateHandler", "Lv3/ob;", "textFieldColors", "error", "", "isRequired", "Lkotlin/Function0;", "Ll30/j0;", "onTooltip", "Lkotlin/Function1;", "onValueChange", "p", "(Lo4/m;Ljava/lang/String;Lkc0/j;Lv3/ob;Ljava/lang/String;ZLz30/a;Lz30/l;Lz3/q;II)V", "string", "Q", "(Ljava/lang/String;)Z", "label", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Ljava/lang/String;ZLz3/q;I)Ljava/lang/String;", "day", "month", "year", "date", "isValid", "isTalkbackEnabled", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b2 {

    /* JADX INFO: compiled from: KVFormDate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.form.KVFormDateKt$KVFormDate$3$1", f = "KVFormDate.kt", l = {R.styleable.AppCompatTheme_toolbarNavigationButtonStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f43958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f43959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Boolean> f43960c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ View f43961d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f43962e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, InterfaceC3928t5<Boolean> interfaceC3928t5, View view, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f43959b = str;
            this.f43960c = interfaceC3928t5;
            this.f43961d = view;
            this.f43962e = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f43959b, this.f43960c, this.f43961d, this.f43962e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f43958a;
            if (i11 == 0) {
                l30.v.b(obj);
                if (b2.y(this.f43962e) && this.f43959b != null && !this.f43960c.getValue().booleanValue()) {
                    this.f43958a = 1;
                    if (f70.y0.b(500L, this) == objF) {
                        return objF;
                    }
                }
                return l30.j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f43961d.announceForAccessibility(this.f43959b);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return !x60.r.q0(it) && C1440u.d(it) <= 31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(InterfaceC3848i2 interfaceC3848i2, t4.k0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        if (!it.a() && !x60.r.q0(K(interfaceC3848i2)) && Integer.parseInt(K(interfaceC3848i2)) < 10 && K(interfaceC3848i2).length() < 2) {
            L(interfaceC3848i2, com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 + K(interfaceC3848i2));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(InterfaceC3848i2 interfaceC3848i2, String it, Object obj) {
        kotlin.jvm.internal.s.i(it, "it");
        kotlin.jvm.internal.s.i(obj, "<unused var>");
        if (Q(it)) {
            L(interfaceC3848i2, it);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return !x60.r.q0(it) && C1440u.d(it) <= 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(InterfaceC3848i2 interfaceC3848i2, t4.k0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        if (!it.a() && !x60.r.q0(M(interfaceC3848i2)) && Integer.parseInt(M(interfaceC3848i2)) < 10 && M(interfaceC3848i2).length() < 2) {
            N(interfaceC3848i2, com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 + M(interfaceC3848i2));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(InterfaceC3848i2 interfaceC3848i2, String it, Object obj) {
        kotlin.jvm.internal.s.i(it, "it");
        kotlin.jvm.internal.s.i(obj, "<unused var>");
        if (Q(it)) {
            N(interfaceC3848i2, it);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(InterfaceC3848i2 interfaceC3848i2, String it, Object obj) {
        kotlin.jvm.internal.s.i(it, "it");
        kotlin.jvm.internal.s.i(obj, "<unused var>");
        if (Q(it)) {
            t(interfaceC3848i2, it);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(o4.m mVar, String str, j jVar, C3437ob c3437ob, String str2, boolean z11, z30.a aVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        p(mVar, str, jVar, c3437ob, str2, z11, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final String K(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void L(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    private static final String M(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void N(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    private static final String P(String str, boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-529362470, i11, -1, "nl.kruidvat.customer.app.ui.form.getLabel (KVFormDate.kt:227)");
        }
        String str2 = str + (z11 ? "*" : "");
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return str2;
    }

    private static final boolean Q(String str) {
        return (x60.r.b0(str, ".", false, 2, null) || x60.r.b0(str, ",", false, 2, null) || x60.r.b0(str, "-", false, 2, null) || x60.r.b0(str, "+", false, 2, null) || x60.r.b0(str, " ", false, 2, null)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x082b  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(o4.m r56, java.lang.String r57, kc0.j r58, kotlin.C3437ob r59, java.lang.String r60, boolean r61, z30.a<l30.j0> r62, z30.l<? super java.lang.String, l30.j0> r63, kotlin.InterfaceC3901q r64, final int r65, final int r66) {
        /*
            Method dump skipped, instruction units count: 2100
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kc0.b2.p(o4.m, java.lang.String, kc0.j, v3.ob, java.lang.String, boolean, z30.a, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(String str) {
        kotlin.jvm.internal.s.i(str, "<unused var>");
        return l30.j0.f45804a;
    }

    private static final String s(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void t(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String u(j jVar, z30.l lVar, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, InterfaceC3848i2 interfaceC3848i23) {
        String strD;
        if (x60.r.q0(K(interfaceC3848i2)) && x60.r.q0(M(interfaceC3848i22)) && x60.r.q0(s(interfaceC3848i23))) {
            return "";
        }
        if (x60.r.q0(K(interfaceC3848i2)) || x60.r.q0(M(interfaceC3848i22)) || x60.r.q0(s(interfaceC3848i23))) {
            strD = "";
        } else {
            LocalDate localDateF = jVar.f(C1440u.d(s(interfaceC3848i23)), C1440u.d(M(interfaceC3848i22)), C1440u.d(K(interfaceC3848i2)));
            strD = null;
            if (localDateF != null) {
                strD = j.d(jVar, localDateF, null, 2, null);
            }
        }
        lVar.invoke(strD != null ? strD : "");
        return strD;
    }

    private static final String v(InterfaceC3928t5<String> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(InterfaceC3928t5 interfaceC3928t5) {
        return v(interfaceC3928t5) != null;
    }

    private static final boolean x(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        return l30.j0.f45804a;
    }
}
