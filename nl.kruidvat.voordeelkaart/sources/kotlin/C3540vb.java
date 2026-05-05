package kotlin;

import androidx.compose.ui.platform.c1;
import c6.e1;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.AbstractC3554wb;
import kotlin.C2387e0;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.KeyboardOptions;
import kotlin.Metadata;
import kotlin.h3;
import kotlin.jvm.internal.s;
import kotlin.v;
import l30.j0;
import l6.i;
import l6.j;
import l6.u;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.x3;
import t2.y;
import v4.SolidColor;
import v4.e4;
import w3.b2;
import w3.c2;
import w3.l1;
import w3.q2;
import x5.TextStyle;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.vb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a·\u0002\u0010%\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&\u001aÉ\u0001\u00102\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0006\u00101\u001a\u000200H\u0001¢\u0006\u0004\b2\u00103\"\u001a\u00109\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"", "value", "Lkotlin/Function1;", "Ll30/j0;", "onValueChange", "Lo4/m;", "modifier", "", "enabled", "readOnly", "Lx5/b4;", "textStyle", "Lkotlin/Function0;", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "isError", "Lc6/e1;", "visualTransformation", "Lc3/i3;", "keyboardOptions", "Lc3/h3;", "keyboardActions", "singleLine", "", "maxLines", "minLines", "Lr2/m;", "interactionSource", "Lv4/e4;", "shape", "Lv3/ob;", "colors", "d", "(Ljava/lang/String;Lz30/l;Lo4/m;ZZLx5/b4;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;ZLc6/e1;Lc3/i3;Lc3/h3;ZIILr2/m;Lv4/e4;Lv3/ob;Lz3/q;IIII)V", "textField", "leading", "trailing", "Lv3/wb;", "labelPosition", "Lw3/l1;", "labelProgress", "container", "supporting", "Lt2/h3;", "paddingValues", "f", "(Lo4/m;Lz30/p;Lz30/p;Lz30/q;Lz30/p;Lz30/p;Lz30/p;Lz30/p;ZLv3/wb;Lw3/l1;Lz30/p;Lz30/p;Lt2/h3;Lz3/q;II)V", "Ll6/i;", "a", "F", "i", "()F", "TextFieldWithLabelVerticalPadding", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3540vb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f79549a = i.j(8);

    /* JADX INFO: renamed from: v3.vb$a */
    /* JADX INFO: compiled from: TextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements p<InterfaceC3901q, Integer, j0> {
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> A;
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> B;
        final /* synthetic */ e4 C;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f79550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f79551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C3437ob f79552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f79553d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l<String, j0> f79554e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f79555f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f79556g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ TextStyle f79557h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ KeyboardOptions f79558i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ h3 f79559j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f79560k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f79561l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f79562m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ e1 f79563n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ r2.m f79564o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79565p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79566q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79567r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79568x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79569y;

        /* JADX INFO: renamed from: v3.vb$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextField.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1171a implements q<p<? super InterfaceC3901q, ? super Integer, ? extends j0>, InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f79570a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f79571b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f79572c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e1 f79573d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ r2.m f79574e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f79575f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79576g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79577h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79578i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79579j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79580k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79581l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79582m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ e4 f79583n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ C3437ob f79584o;

            /* JADX WARN: Multi-variable type inference failed */
            C1171a(String str, boolean z11, boolean z12, e1 e1Var, r2.m mVar, boolean z13, p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar3, p<? super InterfaceC3901q, ? super Integer, j0> pVar4, p<? super InterfaceC3901q, ? super Integer, j0> pVar5, p<? super InterfaceC3901q, ? super Integer, j0> pVar6, p<? super InterfaceC3901q, ? super Integer, j0> pVar7, e4 e4Var, C3437ob c3437ob) {
                this.f79570a = str;
                this.f79571b = z11;
                this.f79572c = z12;
                this.f79573d = e1Var;
                this.f79574e = mVar;
                this.f79575f = z13;
                this.f79576g = pVar;
                this.f79577h = pVar2;
                this.f79578i = pVar3;
                this.f79579j = pVar4;
                this.f79580k = pVar5;
                this.f79581l = pVar6;
                this.f79582m = pVar7;
                this.f79583n = e4Var;
                this.f79584o = c3437ob;
            }

            public final void a(p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, int i11) {
                int i12;
                if ((i11 & 6) == 0) {
                    i12 = i11 | (interfaceC3901q.G(pVar) ? 4 : 2);
                } else {
                    i12 = i11;
                }
                if (!interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(1451491557, i12, -1, "androidx.compose.material3.TextField.<anonymous>.<anonymous> (TextField.kt:478)");
                }
                C3482rb.f79227a.e(this.f79570a, pVar, this.f79571b, this.f79572c, this.f79573d, this.f79574e, this.f79575f, this.f79576g, this.f79577h, this.f79578i, this.f79579j, this.f79580k, this.f79581l, this.f79582m, this.f79583n, this.f79584o, null, null, interfaceC3901q, (i12 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 100663296, 196608);
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ j0 invoke(p<? super InterfaceC3901q, ? super Integer, ? extends j0> pVar, InterfaceC3901q interfaceC3901q, Integer num) {
                a(pVar, interfaceC3901q, num.intValue());
                return j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(m mVar, boolean z11, C3437ob c3437ob, String str, l<? super String, j0> lVar, boolean z12, boolean z13, TextStyle textStyle, KeyboardOptions keyboardOptions, h3 h3Var, boolean z14, int i11, int i12, e1 e1Var, r2.m mVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar3, p<? super InterfaceC3901q, ? super Integer, j0> pVar4, p<? super InterfaceC3901q, ? super Integer, j0> pVar5, p<? super InterfaceC3901q, ? super Integer, j0> pVar6, p<? super InterfaceC3901q, ? super Integer, j0> pVar7, e4 e4Var) {
            this.f79550a = mVar;
            this.f79551b = z11;
            this.f79552c = c3437ob;
            this.f79553d = str;
            this.f79554e = lVar;
            this.f79555f = z12;
            this.f79556g = z13;
            this.f79557h = textStyle;
            this.f79558i = keyboardOptions;
            this.f79559j = h3Var;
            this.f79560k = z14;
            this.f79561l = i11;
            this.f79562m = i12;
            this.f79563n = e1Var;
            this.f79564o = mVar2;
            this.f79565p = pVar;
            this.f79566q = pVar2;
            this.f79567r = pVar3;
            this.f79568x = pVar4;
            this.f79569y = pVar5;
            this.A = pVar6;
            this.B = pVar7;
            this.C = e4Var;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1459735400, i11, -1, "androidx.compose.material3.TextField.<anonymous> (TextField.kt:454)");
            }
            m mVar = this.f79550a;
            boolean z11 = this.f79551b;
            b2.Companion companion = b2.INSTANCE;
            m mVarZ = q2.z(mVar, z11, c2.a(b2.a(o4.p.f56117d), interfaceC3901q, 0));
            C3482rb c3482rb = C3482rb.f79227a;
            m mVarA = x3.a(mVarZ, c3482rb.p(), c3482rb.o());
            SolidColor solidColor = new SolidColor(this.f79552c.f(this.f79551b), null);
            String str = this.f79553d;
            l<String, j0> lVar = this.f79554e;
            boolean z12 = this.f79555f;
            boolean z13 = this.f79556g;
            TextStyle textStyle = this.f79557h;
            KeyboardOptions keyboardOptions = this.f79558i;
            h3 h3Var = this.f79559j;
            boolean z14 = this.f79560k;
            int i12 = this.f79561l;
            int i13 = this.f79562m;
            e1 e1Var = this.f79563n;
            r2.m mVar2 = this.f79564o;
            v.i(str, lVar, mVarA, z12, z13, textStyle, keyboardOptions, h3Var, z14, i12, i13, e1Var, null, mVar2, solidColor, h4.m.e(1451491557, true, new C1171a(str, z12, z14, e1Var, mVar2, this.f79551b, this.f79565p, this.f79566q, this.f79567r, this.f79568x, this.f79569y, this.A, this.B, this.C, this.f79552c), interfaceC3901q, 54), interfaceC3901q, 0, 196608, 4096);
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

    /* JADX WARN: Removed duplicated region for block: B:101:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:359:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final java.lang.String r66, final z30.l<? super java.lang.String, l30.j0> r67, o4.m r68, boolean r69, boolean r70, x5.TextStyle r71, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r72, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r73, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r74, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r75, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r76, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r77, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r78, boolean r79, c6.e1 r80, kotlin.KeyboardOptions r81, kotlin.h3 r82, boolean r83, int r84, int r85, r2.m r86, v4.e4 r87, kotlin.C3437ob r88, kotlin.InterfaceC3901q r89, final int r90, final int r91, final int r92, final int r93) {
        /*
            Method dump skipped, instruction units count: 1451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3540vb.d(java.lang.String, z30.l, o4.m, boolean, boolean, x5.b4, z30.p, z30.p, z30.p, z30.p, z30.p, z30.p, z30.p, boolean, c6.e1, c3.i3, c3.h3, boolean, int, int, r2.m, v4.e4, v3.ob, z3.q, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(String str, l lVar, m mVar, boolean z11, boolean z12, TextStyle textStyle, p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, boolean z13, e1 e1Var, KeyboardOptions keyboardOptions, h3 h3Var, boolean z14, int i11, int i12, r2.m mVar2, e4 e4Var, C3437ob c3437ob, int i13, int i14, int i15, int i16, InterfaceC3901q interfaceC3901q, int i17) {
        d(str, lVar, mVar, z11, z12, textStyle, pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, z13, e1Var, keyboardOptions, h3Var, z14, i11, i12, mVar2, e4Var, c3437ob, interfaceC3901q, C3905q3.a(i13 | 1), C3905q3.a(i14), C3905q3.a(i15), i16);
        return j0.f45804a;
    }

    public static final void f(final m mVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, q<? super m, ? super InterfaceC3901q, ? super Integer, j0> qVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar3, final p<? super InterfaceC3901q, ? super Integer, j0> pVar4, final p<? super InterfaceC3901q, ? super Integer, j0> pVar5, final p<? super InterfaceC3901q, ? super Integer, j0> pVar6, final boolean z11, AbstractC3554wb abstractC3554wb, l1 l1Var, final p<? super InterfaceC3901q, ? super Integer, j0> pVar7, p<? super InterfaceC3901q, ? super Integer, j0> pVar8, t2.h3 h3Var, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        int i14;
        t2.h3 h3Var2;
        q<? super m, ? super InterfaceC3901q, ? super Integer, j0> qVar2;
        final AbstractC3554wb abstractC3554wb2;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar9;
        InterfaceC3901q interfaceC3901q2;
        t2.h3 h3Var3;
        int i15;
        Object c3273dc;
        int i16;
        float f11;
        final p<? super InterfaceC3901q, ? super Integer, j0> pVar10 = pVar2;
        final l1 l1Var2 = l1Var;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1086465551);
        if ((i11 & 6) == 0) {
            i13 = i11 | (interfaceC3901qJ.X(mVar) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(pVar10) ? 256 : 128;
        }
        int i17 = i11 & 3072;
        int i18 = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        if (i17 == 0) {
            i13 |= interfaceC3901qJ.G(qVar) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(pVar3) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(pVar4) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(pVar5) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(pVar6) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= interfaceC3901qJ.X(abstractC3554wb) ? 536870912 : 268435456;
        }
        int i19 = i13;
        if ((i12 & 6) == 0) {
            i14 = i12 | ((i12 & 8) == 0 ? interfaceC3901qJ.X(l1Var2) : interfaceC3901qJ.G(l1Var2) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= interfaceC3901qJ.G(pVar7) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 |= interfaceC3901qJ.G(pVar8) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            h3Var2 = h3Var;
            if (interfaceC3901qJ.X(h3Var2)) {
                i18 = 2048;
            }
            i14 |= i18;
        } else {
            h3Var2 = h3Var;
        }
        int i21 = i14;
        if (interfaceC3901qJ.q(((i19 & 306783379) == 306783378 && (i21 & 1171) == 1170) ? false : true, i19 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1086465551, i19, i21, "androidx.compose.material3.TextFieldLayout (TextField.kt:671)");
            }
            float fM = q2.M(interfaceC3901qJ, 0);
            int i22 = i21 & 14;
            boolean zC = ((i21 & 7168) == 2048) | ((1879048192 & i19) == 536870912) | ((234881024 & i19) == 67108864) | (i22 == 4 || ((i21 & 8) != 0 && interfaceC3901qJ.X(l1Var2))) | interfaceC3901qJ.c(fM);
            Object objE = interfaceC3901qJ.E();
            if (zC || objE == InterfaceC3901q.INSTANCE.a()) {
                i15 = i22;
                i16 = i19;
                interfaceC3901q2 = interfaceC3901qJ;
                h3Var3 = h3Var2;
                c3273dc = new C3273dc(z11, abstractC3554wb, l1Var2, h3Var3, fM, null);
                abstractC3554wb2 = abstractC3554wb;
                l1Var2 = l1Var2;
                interfaceC3901q2.w(c3273dc);
            } else {
                abstractC3554wb2 = abstractC3554wb;
                i15 = i22;
                i16 = i19;
                c3273dc = objE;
                interfaceC3901q2 = interfaceC3901qJ;
                h3Var3 = h3Var2;
            }
            C3273dc c3273dc2 = (C3273dc) c3273dc;
            u uVar = (u) interfaceC3901q2.Q(c1.n());
            int iA = C3873m.a(interfaceC3901q2, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            m mVarE = k.e(interfaceC3901q2, mVar);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, c3273dc2, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            p<g, Integer, j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            pVar7.invoke(interfaceC3901q2, Integer.valueOf((i21 >> 3) & 14));
            if (pVar3 != null) {
                interfaceC3901q2.Y(-1445181094);
                m mVarH = C3279e3.h(C2387e0.b(m.INSTANCE, "Leading"));
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(e.INSTANCE.e(), false);
                int iA2 = C3873m.a(interfaceC3901q2, 0);
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
                m mVarE2 = k.e(interfaceC3901q2, mVarH);
                z30.a<g> aVarB2 = companion.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB2);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion.f());
                p<g, Integer, j0> pVarC2 = companion.c();
                if (interfaceC3901qC2.getInserting() || !s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                    interfaceC3901qC2.w(Integer.valueOf(iA2));
                    interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
                }
                C3970z5.i(interfaceC3901qC2, mVarE2, companion.e());
                y yVar = y.f70889a;
                pVar3.invoke(interfaceC3901q2, Integer.valueOf((i16 >> 12) & 14));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-1444935078);
                interfaceC3901q2.R();
            }
            if (pVar4 != null) {
                interfaceC3901q2.Y(-1444892360);
                m mVarH2 = C3279e3.h(C2387e0.b(m.INSTANCE, "Trailing"));
                InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(e.INSTANCE.e(), false);
                int iA3 = C3873m.a(interfaceC3901q2, 0);
                InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q2.t();
                m mVarE3 = k.e(interfaceC3901q2, mVarH2);
                z30.a<g> aVarB3 = companion.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB3);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC3, interfaceC2455v0I2, companion.d());
                C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion.f());
                p<g, Integer, j0> pVarC3 = companion.c();
                if (interfaceC3901qC3.getInserting() || !s.e(interfaceC3901qC3.E(), Integer.valueOf(iA3))) {
                    interfaceC3901qC3.w(Integer.valueOf(iA3));
                    interfaceC3901qC3.f(Integer.valueOf(iA3), pVarC3);
                }
                C3970z5.i(interfaceC3901qC3, mVarE3, companion.e());
                y yVar2 = y.f70889a;
                pVar4.invoke(interfaceC3901q2, Integer.valueOf((i16 >> 15) & 14));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-1444644422);
                interfaceC3901q2.R();
            }
            float fK = e3.k(h3Var3, uVar);
            float fJ = e3.j(h3Var3, uVar);
            float fQ = q2.Q(interfaceC3901q2, 0);
            if (pVar3 != null) {
                fK = i.j(f40.k.e(i.j(fK - fQ), i.j(0)));
            }
            float fJ2 = fK;
            if (pVar4 != null) {
                fJ = i.j(f40.k.e(i.j(fJ - fQ), i.j(0)));
            }
            if (pVar5 != null) {
                interfaceC3901q2.Y(-1443868027);
                m mVarR = e3.r(x3.A(x3.k(C2387e0.b(m.INSTANCE, "Prefix"), q2.G(), 0.0f, 2, null), null, false, 3, null), fJ2, 0.0f, q2.I(), 0.0f, 10, null);
                InterfaceC2455v0 interfaceC2455v0I3 = t2.s.i(e.INSTANCE.o(), false);
                int iA4 = C3873m.a(interfaceC3901q2, 0);
                InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901q2.t();
                m mVarE4 = k.e(interfaceC3901q2, mVarR);
                z30.a<g> aVarB4 = companion.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB4);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC4, interfaceC2455v0I3, companion.d());
                C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion.f());
                p<g, Integer, j0> pVarC4 = companion.c();
                if (interfaceC3901qC4.getInserting() || !s.e(interfaceC3901qC4.E(), Integer.valueOf(iA4))) {
                    interfaceC3901qC4.w(Integer.valueOf(iA4));
                    interfaceC3901qC4.f(Integer.valueOf(iA4), pVarC4);
                }
                C3970z5.i(interfaceC3901qC4, mVarE4, companion.e());
                y yVar3 = y.f70889a;
                pVar5.invoke(interfaceC3901q2, Integer.valueOf((i16 >> 18) & 14));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-1443540326);
                interfaceC3901q2.R();
            }
            if (pVar6 != null) {
                interfaceC3901q2.Y(-1443497081);
                float f12 = fJ;
                m mVarR2 = e3.r(x3.A(x3.k(C2387e0.b(m.INSTANCE, "Suffix"), q2.G(), 0.0f, 2, null), null, false, 3, null), q2.I(), 0.0f, f12, 0.0f, 10, null);
                f11 = f12;
                InterfaceC2455v0 interfaceC2455v0I4 = t2.s.i(e.INSTANCE.o(), false);
                int iA5 = C3873m.a(interfaceC3901q2, 0);
                InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901q2.t();
                m mVarE5 = k.e(interfaceC3901q2, mVarR2);
                z30.a<g> aVarB5 = companion.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB5);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC5 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC5, interfaceC2455v0I4, companion.d());
                C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion.f());
                p<g, Integer, j0> pVarC5 = companion.c();
                if (interfaceC3901qC5.getInserting() || !s.e(interfaceC3901qC5.E(), Integer.valueOf(iA5))) {
                    interfaceC3901qC5.w(Integer.valueOf(iA5));
                    interfaceC3901qC5.f(Integer.valueOf(iA5), pVarC5);
                }
                C3970z5.i(interfaceC3901qC5, mVarE5, companion.e());
                y yVar4 = y.f70889a;
                pVar6.invoke(interfaceC3901q2, Integer.valueOf((i16 >> 21) & 14));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                f11 = fJ;
                interfaceC3901q2.Y(-1443171302);
                interfaceC3901q2.R();
            }
            m mVarR3 = abstractC3554wb2 instanceof AbstractC3554wb.a ? e3.r(m.INSTANCE, q2.C(), 0.0f, q2.C(), q2.B(), 2, null) : e3.r(m.INSTANCE, fJ2, 0.0f, f11, 0.0f, 10, null);
            if (pVar2 != null) {
                interfaceC3901q2.Y(-1442671489);
                m mVarB = C2387e0.b(m.INSTANCE, "Label");
                boolean z12 = i15 == 4 || ((i21 & 8) != 0 && interfaceC3901q2.G(l1Var2));
                Object objE2 = interfaceC3901q2.E();
                if (z12 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: v3.sb
                        @Override // z30.a
                        public final Object invoke() {
                            return C3540vb.g(l1Var2);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                m mVarX = x3.A(q2.R(mVarB, (z30.a) objE2), null, false, 3, null).x(mVarR3);
                InterfaceC2455v0 interfaceC2455v0I5 = t2.s.i(e.INSTANCE.o(), false);
                int iA6 = C3873m.a(interfaceC3901q2, 0);
                InterfaceC3888o0 interfaceC3888o0T6 = interfaceC3901q2.t();
                m mVarE6 = k.e(interfaceC3901q2, mVarX);
                z30.a<g> aVarB6 = companion.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB6);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC6 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC6, interfaceC2455v0I5, companion.d());
                C3970z5.i(interfaceC3901qC6, interfaceC3888o0T6, companion.f());
                p<g, Integer, j0> pVarC6 = companion.c();
                if (interfaceC3901qC6.getInserting() || !s.e(interfaceC3901qC6.E(), Integer.valueOf(iA6))) {
                    interfaceC3901qC6.w(Integer.valueOf(iA6));
                    interfaceC3901qC6.f(Integer.valueOf(iA6), pVarC6);
                }
                C3970z5.i(interfaceC3901qC6, mVarE6, companion.e());
                y yVar5 = y.f70889a;
                pVar10 = pVar2;
                pVar10.invoke(interfaceC3901q2, Integer.valueOf((i16 >> 6) & 14));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                pVar10 = pVar2;
                interfaceC3901q2.Y(-1442276518);
                interfaceC3901q2.R();
            }
            m.Companion companion2 = m.INSTANCE;
            m mVarA = x3.A(x3.k(companion2, q2.G(), 0.0f, 2, null), null, false, 3, null);
            if (pVar5 != null) {
                fJ2 = i.j(0);
            }
            m mVarR4 = e3.r(mVarA, fJ2, 0.0f, pVar6 == null ? f11 : i.j(0), 0.0f, 10, null);
            if (qVar != null) {
                interfaceC3901q2.Y(-1441906533);
                qVar2 = qVar;
                qVar2.invoke(C2387e0.b(companion2, "Hint").x(mVarR4), interfaceC3901q2, Integer.valueOf((i16 >> 6) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
                interfaceC3901q2.R();
            } else {
                qVar2 = qVar;
                interfaceC3901q2.Y(-1441815238);
                interfaceC3901q2.R();
            }
            m mVarX2 = C2387e0.b(companion2, "TextField").x(mVarR4);
            e.Companion companion3 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I6 = t2.s.i(companion3.o(), true);
            int iA7 = C3873m.a(interfaceC3901q2, 0);
            InterfaceC3888o0 interfaceC3888o0T7 = interfaceC3901q2.t();
            m mVarE7 = k.e(interfaceC3901q2, mVarX2);
            z30.a<g> aVarB7 = companion.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB7);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC7 = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC7, interfaceC2455v0I6, companion.d());
            C3970z5.i(interfaceC3901qC7, interfaceC3888o0T7, companion.f());
            p<g, Integer, j0> pVarC7 = companion.c();
            if (interfaceC3901qC7.getInserting() || !s.e(interfaceC3901qC7.E(), Integer.valueOf(iA7))) {
                interfaceC3901qC7.w(Integer.valueOf(iA7));
                interfaceC3901qC7.f(Integer.valueOf(iA7), pVarC7);
            }
            C3970z5.i(interfaceC3901qC7, mVarE7, companion.e());
            y yVar6 = y.f70889a;
            pVar.invoke(interfaceC3901q2, Integer.valueOf((i16 >> 3) & 14));
            interfaceC3901q2.y();
            if (pVar8 != null) {
                interfaceC3901q2.Y(-1441566587);
                m mVarL = e3.l(x3.A(x3.k(C2387e0.b(companion2, "Supporting"), q2.F(), 0.0f, 2, null), null, false, 3, null), C3482rb.u(C3482rb.f79227a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null));
                InterfaceC2455v0 interfaceC2455v0I7 = t2.s.i(companion3.o(), false);
                int iA8 = C3873m.a(interfaceC3901q2, 0);
                InterfaceC3888o0 interfaceC3888o0T8 = interfaceC3901q2.t();
                m mVarE8 = k.e(interfaceC3901q2, mVarL);
                z30.a<g> aVarB8 = companion.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB8);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC8 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC8, interfaceC2455v0I7, companion.d());
                C3970z5.i(interfaceC3901qC8, interfaceC3888o0T8, companion.f());
                p<g, Integer, j0> pVarC8 = companion.c();
                if (interfaceC3901qC8.getInserting() || !s.e(interfaceC3901qC8.E(), Integer.valueOf(iA8))) {
                    interfaceC3901qC8.w(Integer.valueOf(iA8));
                    interfaceC3901qC8.f(Integer.valueOf(iA8), pVarC8);
                }
                C3970z5.i(interfaceC3901qC8, mVarE8, companion.e());
                pVar9 = pVar8;
                pVar9.invoke(interfaceC3901q2, Integer.valueOf((i21 >> 6) & 14));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                pVar9 = pVar8;
                interfaceC3901q2.Y(-1441177382);
                interfaceC3901q2.R();
            }
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            qVar2 = qVar;
            abstractC3554wb2 = abstractC3554wb;
            pVar9 = pVar8;
            interfaceC3901q2 = interfaceC3901qJ;
            h3Var3 = h3Var2;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            final q<? super m, ? super InterfaceC3901q, ? super Integer, j0> qVar3 = qVar2;
            final t2.h3 h3Var4 = h3Var3;
            final p<? super InterfaceC3901q, ? super Integer, j0> pVar11 = pVar9;
            interfaceC3878m4M.a(new p() { // from class: v3.tb
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3540vb.h(mVar, pVar, pVar10, qVar3, pVar3, pVar4, pVar5, pVar6, z11, abstractC3554wb2, l1Var2, pVar7, pVar11, h3Var4, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i g(l1 l1Var) {
        return i.d(j.b(q2.G(), q2.E(), l1Var.invoke()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(m mVar, p pVar, p pVar2, q qVar, p pVar3, p pVar4, p pVar5, p pVar6, boolean z11, AbstractC3554wb abstractC3554wb, l1 l1Var, p pVar7, p pVar8, t2.h3 h3Var, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, pVar, pVar2, qVar, pVar3, pVar4, pVar5, pVar6, z11, abstractC3554wb, l1Var, pVar7, pVar8, h3Var, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12));
        return j0.f45804a;
    }

    public static final float i() {
        return f79549a;
    }
}
