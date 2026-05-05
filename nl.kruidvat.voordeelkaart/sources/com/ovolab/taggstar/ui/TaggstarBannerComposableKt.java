package com.ovolab.taggstar.ui;

import android.content.Context;
import android.widget.TextView;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Locale;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.x;
import o4.m;
import t2.e3;
import t2.j;
import v4.r1;
import v4.t1;
import x5.SpanStyle;
import x5.e;
import x60.k;
import x60.o;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: TaggstarBannerComposable.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u001am\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0014\u001a\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lo4/m;", "modifier", "", "code", "message", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, OTUXParamsKeys.OT_UX_TEXT_COLOR, "", "textSize", "Ll6/i;", "iconSize", "contentPadding", "Lt2/j$e;", "horizontalArrangement", "Ll30/j0;", "TaggstarBannerComposable-t-L8pxc", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;JJFFFLt2/j$e;Lz3/q;II)V", "TaggstarBannerComposable", "a", "(Ljava/lang/String;FJFLz3/q;I)V", "b", "", "e", "(Ljava/lang/String;)I", "taggstar_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class TaggstarBannerComposableKt {

    /* JADX INFO: compiled from: TaggstarBannerComposable.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f21542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f21543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f21544d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f21545e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f21546f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, float f11, long j11, float f12, int i11) {
            super(2);
            this.f21542b = str;
            this.f21543c = f11;
            this.f21544d = j11;
            this.f21545e = f12;
            this.f21546f = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            TaggstarBannerComposableKt.a(this.f21542b, this.f21543c, this.f21544d, this.f21545e, interfaceC3901q, C3905q3.a(this.f21546f | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TaggstarBannerComposable.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends u implements l<Context, TextView> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f21547b = new b();

        b() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke(Context fContext) {
            s.i(fContext, "fContext");
            return new TextView(fContext);
        }
    }

    /* JADX INFO: compiled from: TaggstarBannerComposable.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends u implements l<TextView, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f21548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f21549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f21550d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, long j11, float f11) {
            super(1);
            this.f21548b = str;
            this.f21549c = j11;
            this.f21550d = f11;
        }

        public final void a(TextView it) {
            s.i(it, "it");
            it.setText(m7.b.a(this.f21548b, 63));
            it.setTextColor(t1.j(this.f21549c));
            it.setTextSize(2, this.f21550d);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(TextView textView) {
            a(textView);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TaggstarBannerComposable.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f21551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f21552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f21553d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f21554e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f21555f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, float f11, long j11, float f12, int i11) {
            super(2);
            this.f21551b = str;
            this.f21552c = f11;
            this.f21553d = j11;
            this.f21554e = f12;
            this.f21555f = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            TaggstarBannerComposableKt.b(this.f21551b, this.f21552c, this.f21553d, this.f21554e, interfaceC3901q, C3905q3.a(this.f21555f | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TaggstarBannerComposable.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f21556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f21557c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f21558d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f21559e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f21560f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f21561g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ float f21562h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f21563i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ j.e f21564j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f21565k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f21566l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(m mVar, String str, String str2, long j11, long j12, float f11, float f12, float f13, j.e eVar, int i11, int i12) {
            super(2);
            this.f21556b = mVar;
            this.f21557c = str;
            this.f21558d = str2;
            this.f21559e = j11;
            this.f21560f = j12;
            this.f21561g = f11;
            this.f21562h = f12;
            this.f21563i = f13;
            this.f21564j = eVar;
            this.f21565k = i11;
            this.f21566l = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            TaggstarBannerComposableKt.m69TaggstarBannerComposabletL8pxc(this.f21556b, this.f21557c, this.f21558d, this.f21559e, this.f21560f, this.f21561g, this.f21562h, this.f21563i, this.f21564j, interfaceC3901q, C3905q3.a(this.f21565k | 1), this.f21566l);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0319 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x031a  */
    @androidx.annotation.Keep
    /* JADX INFO: renamed from: TaggstarBannerComposable-t-L8pxc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m69TaggstarBannerComposabletL8pxc(o4.m r24, java.lang.String r25, java.lang.String r26, long r27, long r29, float r31, float r32, float r33, t2.j.e r34, kotlin.InterfaceC3901q r35, int r36, int r37) {
        /*
            Method dump skipped, instruction units count: 807
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.taggstar.ui.TaggstarBannerComposableKt.m69TaggstarBannerComposabletL8pxc(o4.m, java.lang.String, java.lang.String, long, long, float, float, float, t2.j$e, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(String str, float f11, long j11, float f12, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(328113287);
        if ((i11 & 14) == 0) {
            i12 = (interfaceC3901qJ.X(str) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
            i12 |= interfaceC3901qJ.c(f11) ? 32 : 16;
        }
        if ((i11 & 896) == 0) {
            i12 |= interfaceC3901qJ.e(j11) ? 256 : 128;
        }
        if ((i11 & 7168) == 0) {
            i12 |= interfaceC3901qJ.c(f12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i12 & 5851) == 1170 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
            interfaceC3901q2 = interfaceC3901qJ;
        } else {
            if (C3804c0.m()) {
                C3804c0.q(328113287, i12, -1, "com.ovolab.taggstar.ui.HTMLText (TaggstarBannerComposable.kt:77)");
            }
            k kVarD = o.d(new o("<[^>]+>(.*?)</[^>]+>\\s*(.*)"), str == null ? "" : str, 0, 2, null);
            if (kVarD != null) {
                interfaceC3901qJ.D(-612730228);
                String str2 = kVarD.b().get(1);
                String str3 = kVarD.b().get(2);
                m mVarR = e3.r(m.INSTANCE, f11, 0.0f, 0.0f, 0.0f, 14, null);
                long jF = x.f(f12);
                long jF2 = x.f((4 * f12) / 3);
                e.b bVar = new e.b(0, 1, null);
                FontWeight.Companion companion = FontWeight.INSTANCE;
                int iQ = bVar.q(new SpanStyle(0L, 0L, companion.b(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    String upperCase = str2.toUpperCase(Locale.ROOT);
                    s.h(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    bVar.h(upperCase);
                    j0 j0Var = j0.f45804a;
                    bVar.n(iQ);
                    bVar.h(" ");
                    iQ = bVar.q(new SpanStyle(0L, 0L, companion.e(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                    try {
                        bVar.h(str3);
                        bVar.n(iQ);
                        C3423nc.n(bVar.r(), mVarR, j11, jF, null, null, null, 0L, null, null, jF2, 0, false, 0, 0, null, null, null, interfaceC3901qJ, i12 & 896, 0, 261104);
                        interfaceC3901qJ.W();
                        interfaceC3901q2 = interfaceC3901qJ;
                    } finally {
                    }
                } finally {
                }
            } else {
                interfaceC3901qJ.D(-612729367);
                interfaceC3901q2 = interfaceC3901qJ;
                C3423nc.m(str == null ? "" : str, e3.r(m.INSTANCE, f11, 0.0f, 0.0f, 0.0f, 14, null), j11, x.f(f12), null, null, null, 0L, null, null, x.f((4 * f12) / 3), 0, false, 0, 0, null, null, interfaceC3901q2, i12 & 896, 0, 130032);
                interfaceC3901q2.W();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M == null) {
            return;
        }
        interfaceC3878m4M.a(new a(str, f11, j11, f12, i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(String str, float f11, long j11, float f12, InterfaceC3901q interfaceC3901q, int i11) {
        String str2;
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1529135119);
        if ((i11 & 14) == 0) {
            str2 = str;
            i12 = (interfaceC3901qJ.X(str2) ? 4 : 2) | i11;
        } else {
            str2 = str;
            i12 = i11;
        }
        if ((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
            i12 |= interfaceC3901qJ.c(f11) ? 32 : 16;
        }
        if ((i11 & 896) == 0) {
            i12 |= interfaceC3901qJ.e(j11) ? 256 : 128;
        }
        if ((i11 & 7168) == 0) {
            i12 |= interfaceC3901qJ.c(f12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i12 & 5851) == 1170 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (C3804c0.m()) {
                C3804c0.q(1529135119, i12, -1, "com.ovolab.taggstar.ui.HTMLView (TaggstarBannerComposable.kt:123)");
            }
            String strL = yi0.a.c(str2).q1(".tagg-mobile").l();
            m mVarR = e3.r(m.INSTANCE, f11, 0.0f, 0.0f, 0.0f, 14, null);
            b bVar = b.f21547b;
            r1 r1VarJ = r1.j(j11);
            Float fValueOf = Float.valueOf(f12);
            interfaceC3901qJ.D(1618982084);
            boolean zX = interfaceC3901qJ.X(r1VarJ) | interfaceC3901qJ.X(strL) | interfaceC3901qJ.X(fValueOf);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new c(strL, j11, f12);
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901qJ.W();
            androidx.compose.ui.viewinterop.e.a(bVar, mVarR, (l) objE, interfaceC3901qJ, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M == null) {
            return;
        }
        interfaceC3878m4M.a(new d(str2, f11, j11, f12, i11));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final int e(String str) {
        switch (str.hashCode()) {
            case 2436:
                if (str.equals("LP")) {
                    return w00.a.f82165c;
                }
                break;
            case 2591:
                if (str.equals("QP")) {
                    return w00.a.f82166d;
                }
                break;
            case 65135:
                if (str.equals("ATB")) {
                    return w00.a.f82163a;
                }
                break;
            case 66482:
                if (str.equals("CAP")) {
                    return w00.a.f82164b;
                }
                break;
            case 80393:
                if (str.equals("QPH")) {
                    return w00.a.f82167e;
                }
                break;
            case 80897:
                if (str.equals("RAP")) {
                    return w00.a.f82168f;
                }
                break;
            case 81892:
                if (str.equals("SBS")) {
                    return w00.a.f82169g;
                }
                break;
            case 2548420:
                if (str.equals("SLVA")) {
                    return w00.a.f82170h;
                }
                break;
            case 2548421:
                if (str.equals("SLVB")) {
                    return w00.a.f82171i;
                }
                break;
            case 2548435:
                if (str.equals("SLVP")) {
                    return w00.a.f82172j;
                }
                break;
        }
        return w00.a.f82163a;
    }
}
