package kotlin;

import androidx.compose.ui.platform.c1;
import c6.TextFieldValue;
import c6.e1;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.AbstractC3554wb;
import kotlin.C2387e0;
import kotlin.C3446p5;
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
import o4.m;
import t2.e3;
import t2.x3;
import t2.y;
import u4.k;
import u5.i0;
import u5.w;
import v4.SolidColor;
import v4.e4;
import v4.q1;
import w3.b2;
import w3.c2;
import w3.l1;
import w3.q2;
import x4.c;
import x4.d;
import x5.TextStyle;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.p5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OutlinedTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a·\u0002\u0010%\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&\u001a·\u0002\u0010(\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020'2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b(\u0010)\u001aÝ\u0001\u00107\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00030\u00022\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0006\u00106\u001a\u000205H\u0001¢\u0006\u0004\b7\u00108\u001a1\u0010<\u001a\u00020\u0005*\u00020\u00052\f\u00109\u001a\b\u0012\u0004\u0012\u0002010\f2\u0006\u0010;\u001a\u00020:2\u0006\u00106\u001a\u000205H\u0000¢\u0006\u0004\b<\u0010=\"\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, d2 = {"", "value", "Lkotlin/Function1;", "Ll30/j0;", "onValueChange", "Lo4/m;", "modifier", "", "enabled", "readOnly", "Lx5/b4;", "textStyle", "Lkotlin/Function0;", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "isError", "Lc6/e1;", "visualTransformation", "Lc3/i3;", "keyboardOptions", "Lc3/h3;", "keyboardActions", "singleLine", "", "maxLines", "minLines", "Lr2/m;", "interactionSource", "Lv4/e4;", "shape", "Lv3/ob;", "colors", "g", "(Ljava/lang/String;Lz30/l;Lo4/m;ZZLx5/b4;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;ZLc6/e1;Lc3/i3;Lc3/h3;ZIILr2/m;Lv4/e4;Lv3/ob;Lz3/q;IIII)V", "Lc6/t0;", "f", "(Lc6/t0;Lz30/l;Lo4/m;ZZLx5/b4;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;ZLc6/e1;Lc3/i3;Lc3/h3;ZIILr2/m;Lv4/e4;Lv3/ob;Lz3/q;IIII)V", "textField", "leading", "trailing", "Lv3/wb;", "labelPosition", "Lw3/l1;", "labelProgress", "Lu4/k;", "onLabelMeasured", "container", "supporting", "Lt2/h3;", "paddingValues", "j", "(Lo4/m;Lz30/p;Lz30/q;Lz30/p;Lz30/p;Lz30/p;Lz30/p;Lz30/p;ZLv3/wb;Lw3/l1;Lz30/l;Lz30/p;Lz30/p;Lt2/h3;Lz3/q;II)V", "labelSize", "Lo4/e$b;", "alignment", "m", "(Lo4/m;Lz30/a;Lo4/e$b;Lt2/h3;)Lo4/m;", "Ll6/i;", "a", "F", "OutlinedTextFieldInnerPadding", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3446p5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f78968a = i.j(4);

    /* JADX INFO: renamed from: v3.p5$a */
    /* JADX INFO: compiled from: OutlinedTextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements p<InterfaceC3901q, Integer, j0> {
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> A;
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> B;
        final /* synthetic */ e4 C;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f78969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f78971c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C3437ob f78972d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f78973e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l<String, j0> f78974f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f78975g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f78976h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ TextStyle f78977i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ KeyboardOptions f78978j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ h3 f78979k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f78980l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f78981m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f78982n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ e1 f78983o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ r2.m f78984p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78985q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78986r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78987x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78988y;

        /* JADX INFO: renamed from: v3.p5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OutlinedTextField.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1164a implements q<p<? super InterfaceC3901q, ? super Integer, ? extends j0>, InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f78989a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f78990b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f78991c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e1 f78992d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ r2.m f78993e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f78994f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78995g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78996h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78997i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78998j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78999k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79000l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79001m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ C3437ob f79002n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ e4 f79003o;

            /* JADX INFO: renamed from: v3.p5$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OutlinedTextField.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C1165a implements p<InterfaceC3901q, Integer, j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ boolean f79004a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ boolean f79005b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ r2.m f79006c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ C3437ob f79007d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ e4 f79008e;

                C1165a(boolean z11, boolean z12, r2.m mVar, C3437ob c3437ob, e4 e4Var) {
                    this.f79004a = z11;
                    this.f79005b = z12;
                    this.f79006c = mVar;
                    this.f79007d = c3437ob;
                    this.f79008e = e4Var;
                }

                public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                    if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                        interfaceC3901q.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(-656940872, i11, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous>.<anonymous> (OutlinedTextField.kt:456)");
                    }
                    C3341i5.f78259a.c(this.f79004a, this.f79005b, this.f79006c, null, this.f79007d, this.f79008e, 0.0f, 0.0f, interfaceC3901q, 100663296, 200);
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

            /* JADX WARN: Multi-variable type inference failed */
            C1164a(String str, boolean z11, boolean z12, e1 e1Var, r2.m mVar, boolean z13, p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar3, p<? super InterfaceC3901q, ? super Integer, j0> pVar4, p<? super InterfaceC3901q, ? super Integer, j0> pVar5, p<? super InterfaceC3901q, ? super Integer, j0> pVar6, p<? super InterfaceC3901q, ? super Integer, j0> pVar7, C3437ob c3437ob, e4 e4Var) {
                this.f78989a = str;
                this.f78990b = z11;
                this.f78991c = z12;
                this.f78992d = e1Var;
                this.f78993e = mVar;
                this.f78994f = z13;
                this.f78995g = pVar;
                this.f78996h = pVar2;
                this.f78997i = pVar3;
                this.f78998j = pVar4;
                this.f78999k = pVar5;
                this.f79000l = pVar6;
                this.f79001m = pVar7;
                this.f79002n = c3437ob;
                this.f79003o = e4Var;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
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
                    C3804c0.q(-1189274459, i12, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:439)");
                }
                C3341i5 c3341i5 = C3341i5.f78259a;
                int i13 = i12;
                String str = this.f78989a;
                boolean z11 = this.f78990b;
                boolean z12 = this.f78991c;
                e1 e1Var = this.f78992d;
                r2.m mVar = this.f78993e;
                boolean z13 = this.f78994f;
                p<InterfaceC3901q, Integer, j0> pVar2 = this.f78995g;
                p<InterfaceC3901q, Integer, j0> pVar3 = this.f78996h;
                p<InterfaceC3901q, Integer, j0> pVar4 = this.f78997i;
                p<InterfaceC3901q, Integer, j0> pVar5 = this.f78998j;
                p<InterfaceC3901q, Integer, j0> pVar6 = this.f78999k;
                p<InterfaceC3901q, Integer, j0> pVar7 = this.f79000l;
                p<InterfaceC3901q, Integer, j0> pVar8 = this.f79001m;
                C3437ob c3437ob = this.f79002n;
                c3341i5.e(str, pVar, z11, z12, e1Var, mVar, z13, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, c3437ob, null, h4.m.e(-656940872, true, new C1165a(z11, z13, mVar, c3437ob, this.f79003o), interfaceC3901q, 54), interfaceC3901q, (i13 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 14155776, 32768);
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
        a(m mVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar, boolean z11, C3437ob c3437ob, String str, l<? super String, j0> lVar, boolean z12, boolean z13, TextStyle textStyle, KeyboardOptions keyboardOptions, h3 h3Var, boolean z14, int i11, int i12, e1 e1Var, r2.m mVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar3, p<? super InterfaceC3901q, ? super Integer, j0> pVar4, p<? super InterfaceC3901q, ? super Integer, j0> pVar5, p<? super InterfaceC3901q, ? super Integer, j0> pVar6, p<? super InterfaceC3901q, ? super Integer, j0> pVar7, e4 e4Var) {
            this.f78969a = mVar;
            this.f78970b = pVar;
            this.f78971c = z11;
            this.f78972d = c3437ob;
            this.f78973e = str;
            this.f78974f = lVar;
            this.f78975g = z12;
            this.f78976h = z13;
            this.f78977i = textStyle;
            this.f78978j = keyboardOptions;
            this.f78979k = h3Var;
            this.f78980l = z14;
            this.f78981m = i11;
            this.f78982n = i12;
            this.f78983o = e1Var;
            this.f78984p = mVar2;
            this.f78985q = pVar2;
            this.f78986r = pVar3;
            this.f78987x = pVar4;
            this.f78988y = pVar5;
            this.A = pVar6;
            this.B = pVar7;
            this.C = e4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(i0 i0Var) {
            return j0.f45804a;
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            m mVarR;
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1874034984, i11, -1, "androidx.compose.material3.OutlinedTextField.<anonymous> (OutlinedTextField.kt:405)");
            }
            m mVar = this.f78969a;
            if (this.f78970b != null) {
                interfaceC3901q.Y(-903490605);
                m.Companion companion = m.INSTANCE;
                Object objE = interfaceC3901q.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new l() { // from class: v3.o5
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C3446p5.a.c((i0) obj);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                mVarR = e3.r(w.c(companion, true, (l) objE), 0.0f, q2.M(interfaceC3901q, 0), 0.0f, 0.0f, 13, null);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-903106918);
                interfaceC3901q.R();
                mVarR = m.INSTANCE;
            }
            m mVarX = mVar.x(mVarR);
            boolean z11 = this.f78971c;
            b2.Companion companion2 = b2.INSTANCE;
            m mVarZ = q2.z(mVarX, z11, c2.a(b2.a(o4.p.f56117d), interfaceC3901q, 0));
            C3341i5 c3341i5 = C3341i5.f78259a;
            m mVarA = x3.a(mVarZ, c3341i5.n(), c3341i5.m());
            SolidColor solidColor = new SolidColor(this.f78972d.f(this.f78971c), null);
            String str = this.f78973e;
            l<String, j0> lVar = this.f78974f;
            boolean z12 = this.f78975g;
            boolean z13 = this.f78976h;
            TextStyle textStyle = this.f78977i;
            KeyboardOptions keyboardOptions = this.f78978j;
            h3 h3Var = this.f78979k;
            boolean z14 = this.f78980l;
            int i12 = this.f78981m;
            int i13 = this.f78982n;
            e1 e1Var = this.f78983o;
            r2.m mVar2 = this.f78984p;
            v.i(str, lVar, mVarA, z12, z13, textStyle, keyboardOptions, h3Var, z14, i12, i13, e1Var, null, mVar2, solidColor, h4.m.e(-1189274459, true, new C1164a(str, z12, z14, e1Var, mVar2, this.f78971c, this.f78970b, this.f78985q, this.f78986r, this.f78987x, this.f78988y, this.A, this.B, this.f78972d, this.C), interfaceC3901q, 54), interfaceC3901q, 0, 196608, 4096);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            b(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.p5$b */
    /* JADX INFO: compiled from: OutlinedTextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements p<InterfaceC3901q, Integer, j0> {
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> A;
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> B;
        final /* synthetic */ e4 C;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f79009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f79011c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C3437ob f79012d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ TextFieldValue f79013e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l<TextFieldValue, j0> f79014f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f79015g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f79016h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ TextStyle f79017i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ KeyboardOptions f79018j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ h3 f79019k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f79020l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f79021m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f79022n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ e1 f79023o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ r2.m f79024p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79025q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79026r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79027x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79028y;

        /* JADX INFO: renamed from: v3.p5$b$a */
        /* JADX INFO: compiled from: OutlinedTextField.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements q<p<? super InterfaceC3901q, ? super Integer, ? extends j0>, InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TextFieldValue f79029a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f79030b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f79031c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e1 f79032d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ r2.m f79033e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f79034f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79035g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79036h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79037i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79038j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79039k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79040l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79041m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ C3437ob f79042n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ e4 f79043o;

            /* JADX INFO: renamed from: v3.p5$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OutlinedTextField.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C1166a implements p<InterfaceC3901q, Integer, j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ boolean f79044a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ boolean f79045b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ r2.m f79046c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ C3437ob f79047d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ e4 f79048e;

                C1166a(boolean z11, boolean z12, r2.m mVar, C3437ob c3437ob, e4 e4Var) {
                    this.f79044a = z11;
                    this.f79045b = z12;
                    this.f79046c = mVar;
                    this.f79047d = c3437ob;
                    this.f79048e = e4Var;
                }

                public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                    if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                        interfaceC3901q.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(1409265477, i11, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous>.<anonymous> (OutlinedTextField.kt:623)");
                    }
                    C3341i5.f78259a.c(this.f79044a, this.f79045b, this.f79046c, null, this.f79047d, this.f79048e, 0.0f, 0.0f, interfaceC3901q, 100663296, 200);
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

            /* JADX WARN: Multi-variable type inference failed */
            a(TextFieldValue textFieldValue, boolean z11, boolean z12, e1 e1Var, r2.m mVar, boolean z13, p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar3, p<? super InterfaceC3901q, ? super Integer, j0> pVar4, p<? super InterfaceC3901q, ? super Integer, j0> pVar5, p<? super InterfaceC3901q, ? super Integer, j0> pVar6, p<? super InterfaceC3901q, ? super Integer, j0> pVar7, C3437ob c3437ob, e4 e4Var) {
                this.f79029a = textFieldValue;
                this.f79030b = z11;
                this.f79031c = z12;
                this.f79032d = e1Var;
                this.f79033e = mVar;
                this.f79034f = z13;
                this.f79035g = pVar;
                this.f79036h = pVar2;
                this.f79037i = pVar3;
                this.f79038j = pVar4;
                this.f79039k = pVar5;
                this.f79040l = pVar6;
                this.f79041m = pVar7;
                this.f79042n = c3437ob;
                this.f79043o = e4Var;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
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
                    C3804c0.q(674541106, i12, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:606)");
                }
                C3341i5 c3341i5 = C3341i5.f78259a;
                String strL = this.f79029a.l();
                boolean z11 = this.f79030b;
                boolean z12 = this.f79031c;
                e1 e1Var = this.f79032d;
                r2.m mVar = this.f79033e;
                boolean z13 = this.f79034f;
                p<InterfaceC3901q, Integer, j0> pVar2 = this.f79035g;
                p<InterfaceC3901q, Integer, j0> pVar3 = this.f79036h;
                p<InterfaceC3901q, Integer, j0> pVar4 = this.f79037i;
                p<InterfaceC3901q, Integer, j0> pVar5 = this.f79038j;
                p<InterfaceC3901q, Integer, j0> pVar6 = this.f79039k;
                p<InterfaceC3901q, Integer, j0> pVar7 = this.f79040l;
                p<InterfaceC3901q, Integer, j0> pVar8 = this.f79041m;
                C3437ob c3437ob = this.f79042n;
                c3341i5.e(strL, pVar, z11, z12, e1Var, mVar, z13, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, c3437ob, null, h4.m.e(1409265477, true, new C1166a(z11, z13, mVar, c3437ob, this.f79043o), interfaceC3901q, 54), interfaceC3901q, (i12 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 14155776, 32768);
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
        b(m mVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar, boolean z11, C3437ob c3437ob, TextFieldValue textFieldValue, l<? super TextFieldValue, j0> lVar, boolean z12, boolean z13, TextStyle textStyle, KeyboardOptions keyboardOptions, h3 h3Var, boolean z14, int i11, int i12, e1 e1Var, r2.m mVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar3, p<? super InterfaceC3901q, ? super Integer, j0> pVar4, p<? super InterfaceC3901q, ? super Integer, j0> pVar5, p<? super InterfaceC3901q, ? super Integer, j0> pVar6, p<? super InterfaceC3901q, ? super Integer, j0> pVar7, e4 e4Var) {
            this.f79009a = mVar;
            this.f79010b = pVar;
            this.f79011c = z11;
            this.f79012d = c3437ob;
            this.f79013e = textFieldValue;
            this.f79014f = lVar;
            this.f79015g = z12;
            this.f79016h = z13;
            this.f79017i = textStyle;
            this.f79018j = keyboardOptions;
            this.f79019k = h3Var;
            this.f79020l = z14;
            this.f79021m = i11;
            this.f79022n = i12;
            this.f79023o = e1Var;
            this.f79024p = mVar2;
            this.f79025q = pVar2;
            this.f79026r = pVar3;
            this.f79027x = pVar4;
            this.f79028y = pVar5;
            this.A = pVar6;
            this.B = pVar7;
            this.C = e4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(i0 i0Var) {
            return j0.f45804a;
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            m mVarR;
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-2094276683, i11, -1, "androidx.compose.material3.OutlinedTextField.<anonymous> (OutlinedTextField.kt:572)");
            }
            m mVar = this.f79009a;
            if (this.f79010b != null) {
                interfaceC3901q.Y(-1901539802);
                m.Companion companion = m.INSTANCE;
                Object objE = interfaceC3901q.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new l() { // from class: v3.q5
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C3446p5.b.c((i0) obj);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                mVarR = e3.r(w.c(companion, true, (l) objE), 0.0f, q2.M(interfaceC3901q, 0), 0.0f, 0.0f, 13, null);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1901156115);
                interfaceC3901q.R();
                mVarR = m.INSTANCE;
            }
            m mVarX = mVar.x(mVarR);
            boolean z11 = this.f79011c;
            b2.Companion companion2 = b2.INSTANCE;
            m mVarZ = q2.z(mVarX, z11, c2.a(b2.a(o4.p.f56117d), interfaceC3901q, 0));
            C3341i5 c3341i5 = C3341i5.f78259a;
            m mVarA = x3.a(mVarZ, c3341i5.n(), c3341i5.m());
            SolidColor solidColor = new SolidColor(this.f79012d.f(this.f79011c), null);
            TextFieldValue textFieldValue = this.f79013e;
            l<TextFieldValue, j0> lVar = this.f79014f;
            boolean z12 = this.f79015g;
            boolean z13 = this.f79016h;
            TextStyle textStyle = this.f79017i;
            KeyboardOptions keyboardOptions = this.f79018j;
            h3 h3Var = this.f79019k;
            boolean z14 = this.f79020l;
            int i12 = this.f79021m;
            int i13 = this.f79022n;
            e1 e1Var = this.f79023o;
            r2.m mVar2 = this.f79024p;
            v.h(textFieldValue, lVar, mVarA, z12, z13, textStyle, keyboardOptions, h3Var, z14, i12, i13, e1Var, null, mVar2, solidColor, h4.m.e(674541106, true, new a(textFieldValue, z12, z14, e1Var, mVar2, this.f79011c, this.f79010b, this.f79025q, this.f79026r, this.f79027x, this.f79028y, this.A, this.B, this.f79012d, this.C), interfaceC3901q, 54), interfaceC3901q, 0, 196608, 4096);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            b(interfaceC3901q, num.intValue());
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
    /* JADX WARN: Removed duplicated region for block: B:354:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x058e  */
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
    public static final void f(final c6.TextFieldValue r66, final z30.l<? super c6.TextFieldValue, l30.j0> r67, o4.m r68, boolean r69, boolean r70, x5.TextStyle r71, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r72, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r73, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r74, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r75, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r76, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r77, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r78, boolean r79, c6.e1 r80, kotlin.KeyboardOptions r81, kotlin.h3 r82, boolean r83, int r84, int r85, r2.m r86, v4.e4 r87, kotlin.C3437ob r88, kotlin.InterfaceC3901q r89, final int r90, final int r91, final int r92, final int r93) {
        /*
            Method dump skipped, instruction units count: 1448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3446p5.f(c6.t0, z30.l, o4.m, boolean, boolean, x5.b4, z30.p, z30.p, z30.p, z30.p, z30.p, z30.p, z30.p, boolean, c6.e1, c3.i3, c3.h3, boolean, int, int, r2.m, v4.e4, v3.ob, z3.q, int, int, int, int):void");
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
    /* JADX WARN: Removed duplicated region for block: B:354:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x058e  */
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
    public static final void g(final java.lang.String r66, final z30.l<? super java.lang.String, l30.j0> r67, o4.m r68, boolean r69, boolean r70, x5.TextStyle r71, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r72, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r73, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r74, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r75, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r76, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r77, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r78, boolean r79, c6.e1 r80, kotlin.KeyboardOptions r81, kotlin.h3 r82, boolean r83, int r84, int r85, r2.m r86, v4.e4 r87, kotlin.C3437ob r88, kotlin.InterfaceC3901q r89, final int r90, final int r91, final int r92, final int r93) {
        /*
            Method dump skipped, instruction units count: 1448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3446p5.g(java.lang.String, z30.l, o4.m, boolean, boolean, x5.b4, z30.p, z30.p, z30.p, z30.p, z30.p, z30.p, z30.p, boolean, c6.e1, c3.i3, c3.h3, boolean, int, int, r2.m, v4.e4, v3.ob, z3.q, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(String str, l lVar, m mVar, boolean z11, boolean z12, TextStyle textStyle, p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, boolean z13, e1 e1Var, KeyboardOptions keyboardOptions, h3 h3Var, boolean z14, int i11, int i12, r2.m mVar2, e4 e4Var, C3437ob c3437ob, int i13, int i14, int i15, int i16, InterfaceC3901q interfaceC3901q, int i17) {
        g(str, lVar, mVar, z11, z12, textStyle, pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, z13, e1Var, keyboardOptions, h3Var, z14, i11, i12, mVar2, e4Var, c3437ob, interfaceC3901q, C3905q3.a(i13 | 1), C3905q3.a(i14), C3905q3.a(i15), i16);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(TextFieldValue textFieldValue, l lVar, m mVar, boolean z11, boolean z12, TextStyle textStyle, p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, boolean z13, e1 e1Var, KeyboardOptions keyboardOptions, h3 h3Var, boolean z14, int i11, int i12, r2.m mVar2, e4 e4Var, C3437ob c3437ob, int i13, int i14, int i15, int i16, InterfaceC3901q interfaceC3901q, int i17) {
        f(textFieldValue, lVar, mVar, z11, z12, textStyle, pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, z13, e1Var, keyboardOptions, h3Var, z14, i11, i12, mVar2, e4Var, c3437ob, interfaceC3901q, C3905q3.a(i13 | 1), C3905q3.a(i14), C3905q3.a(i15), i16);
        return j0.f45804a;
    }

    public static final void j(final m mVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar, final q<? super m, ? super InterfaceC3901q, ? super Integer, j0> qVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, final p<? super InterfaceC3901q, ? super Integer, j0> pVar3, final p<? super InterfaceC3901q, ? super Integer, j0> pVar4, final p<? super InterfaceC3901q, ? super Integer, j0> pVar5, final p<? super InterfaceC3901q, ? super Integer, j0> pVar6, final boolean z11, AbstractC3554wb abstractC3554wb, l1 l1Var, final l<? super k, j0> lVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar7, p<? super InterfaceC3901q, ? super Integer, j0> pVar8, t2.h3 h3Var, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        int i14;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar9;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar10;
        final AbstractC3554wb abstractC3554wb2;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar11;
        InterfaceC3901q interfaceC3901q2;
        t2.h3 h3Var2;
        Object c3548w5;
        int i15;
        int i16;
        int i17;
        int i18;
        float f11;
        m mVar2;
        e.Companion companion;
        final l1 l1Var2 = l1Var;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(753699262);
        if ((i11 & 6) == 0) {
            i13 = i11 | (interfaceC3901qJ.X(mVar) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(qVar) ? 256 : 128;
        }
        int i19 = i11 & 3072;
        int i21 = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        if (i19 == 0) {
            i13 |= interfaceC3901qJ.G(pVar2) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(pVar3) ? 16384 : 8192;
        }
        if ((i11 & 196608) == 0) {
            i13 |= interfaceC3901qJ.G(pVar4) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= interfaceC3901qJ.G(pVar5) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= interfaceC3901qJ.G(pVar6) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= interfaceC3901qJ.X(abstractC3554wb) ? 536870912 : 268435456;
        }
        int i22 = i13;
        if ((i12 & 6) == 0) {
            i14 = i12 | ((i12 & 8) == 0 ? interfaceC3901qJ.X(l1Var2) : interfaceC3901qJ.G(l1Var2) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= interfaceC3901qJ.G(lVar) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 |= interfaceC3901qJ.G(pVar7) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            if (interfaceC3901qJ.G(pVar8)) {
                i21 = 2048;
            }
            i14 |= i21;
        }
        if ((i12 & 24576) == 0) {
            i14 |= interfaceC3901qJ.X(h3Var) ? 16384 : 8192;
        }
        int i23 = i14;
        if (interfaceC3901qJ.q(((i22 & 306783379) == 306783378 && (i23 & 9363) == 9362) ? false : true, i22 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(753699262, i22, i23, "androidx.compose.material3.OutlinedTextFieldLayout (OutlinedTextField.kt:659)");
            }
            float fQ = q2.Q(interfaceC3901qJ, 0);
            int i24 = i23 & 14;
            boolean zC = ((234881024 & i22) == 67108864) | ((i23 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | ((1879048192 & i22) == 536870912) | (i24 == 4 || ((i23 & 8) != 0 && interfaceC3901qJ.X(l1Var2))) | ((i23 & 57344) == 16384) | interfaceC3901qJ.c(fQ);
            Object objE = interfaceC3901qJ.E();
            if (zC || objE == InterfaceC3901q.INSTANCE.a()) {
                i15 = i24;
                i16 = i23;
                i17 = i22;
                interfaceC3901q2 = interfaceC3901qJ;
                h3Var2 = h3Var;
                c3548w5 = new C3548w5(lVar, z11, abstractC3554wb, l1Var2, h3Var2, fQ, null);
                abstractC3554wb2 = abstractC3554wb;
                l1Var2 = l1Var2;
                interfaceC3901q2.w(c3548w5);
            } else {
                i16 = i23;
                i15 = i24;
                c3548w5 = objE;
                i17 = i22;
                interfaceC3901q2 = interfaceC3901qJ;
                abstractC3554wb2 = abstractC3554wb;
                h3Var2 = h3Var;
            }
            C3548w5 c3548w52 = (C3548w5) c3548w5;
            u uVar = (u) interfaceC3901q2.Q(c1.n());
            int iA = C3873m.a(interfaceC3901q2, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            m mVarE = o4.k.e(interfaceC3901q2, mVar);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, c3548w52, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            p<g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            pVar7.invoke(interfaceC3901q2, Integer.valueOf((i16 >> 6) & 14));
            if (pVar3 != null) {
                interfaceC3901q2.Y(2145628269);
                m mVarH = C3279e3.h(C2387e0.b(m.INSTANCE, "Leading"));
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(e.INSTANCE.e(), false);
                int iA2 = C3873m.a(interfaceC3901q2, 0);
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
                m mVarE2 = o4.k.e(interfaceC3901q2, mVarH);
                z30.a<g> aVarB2 = companion2.b();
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
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion2.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
                p<g, Integer, j0> pVarC2 = companion2.c();
                if (interfaceC3901qC2.getInserting() || !s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                    interfaceC3901qC2.w(Integer.valueOf(iA2));
                    interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
                }
                C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
                y yVar = y.f70889a;
                pVar3.invoke(interfaceC3901q2, Integer.valueOf((i17 >> 12) & 14));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(2145874285);
                interfaceC3901q2.R();
            }
            if (pVar4 != null) {
                interfaceC3901q2.Y(2145917003);
                m mVarH2 = C3279e3.h(C2387e0.b(m.INSTANCE, "Trailing"));
                InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(e.INSTANCE.e(), false);
                int iA3 = C3873m.a(interfaceC3901q2, 0);
                InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q2.t();
                m mVarE3 = o4.k.e(interfaceC3901q2, mVarH2);
                z30.a<g> aVarB3 = companion2.b();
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
                C3970z5.i(interfaceC3901qC3, interfaceC2455v0I2, companion2.d());
                C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
                p<g, Integer, j0> pVarC3 = companion2.c();
                if (interfaceC3901qC3.getInserting() || !s.e(interfaceC3901qC3.E(), Integer.valueOf(iA3))) {
                    interfaceC3901qC3.w(Integer.valueOf(iA3));
                    interfaceC3901qC3.f(Integer.valueOf(iA3), pVarC3);
                }
                C3970z5.i(interfaceC3901qC3, mVarE3, companion2.e());
                y yVar2 = y.f70889a;
                pVar4.invoke(interfaceC3901q2, Integer.valueOf((i17 >> 15) & 14));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(2146164941);
                interfaceC3901q2.R();
            }
            float fK = e3.k(h3Var2, uVar);
            float fJ = e3.j(h3Var2, uVar);
            if (pVar3 != null) {
                i18 = 0;
                fK = i.j(f40.k.e(i.j(fK - fQ), i.j(0)));
            } else {
                i18 = 0;
            }
            float fJ2 = fK;
            if (pVar4 != null) {
                fJ = i.j(f40.k.e(i.j(fJ - fQ), i.j(i18)));
            }
            if (pVar5 != null) {
                interfaceC3901q2.Y(2146868920);
                m mVarR = e3.r(x3.A(x3.k(C2387e0.b(m.INSTANCE, "Prefix"), q2.G(), 0.0f, 2, null), null, false, 3, null), fJ2, 0.0f, q2.I(), 0.0f, 10, null);
                InterfaceC2455v0 interfaceC2455v0I3 = t2.s.i(e.INSTANCE.o(), false);
                int iA4 = C3873m.a(interfaceC3901q2, 0);
                InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901q2.t();
                m mVarE4 = o4.k.e(interfaceC3901q2, mVarR);
                z30.a<g> aVarB4 = companion2.b();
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
                C3970z5.i(interfaceC3901qC4, interfaceC2455v0I3, companion2.d());
                C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion2.f());
                p<g, Integer, j0> pVarC4 = companion2.c();
                if (interfaceC3901qC4.getInserting() || !s.e(interfaceC3901qC4.E(), Integer.valueOf(iA4))) {
                    interfaceC3901qC4.w(Integer.valueOf(iA4));
                    interfaceC3901qC4.f(Integer.valueOf(iA4), pVarC4);
                }
                C3970z5.i(interfaceC3901qC4, mVarE4, companion2.e());
                y yVar3 = y.f70889a;
                pVar5.invoke(interfaceC3901q2, Integer.valueOf((i17 >> 18) & 14));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(2147196621);
                interfaceC3901q2.R();
            }
            if (pVar6 != null) {
                interfaceC3901q2.Y(2147239866);
                f11 = fJ;
                m mVarR2 = e3.r(x3.A(x3.k(C2387e0.b(m.INSTANCE, "Suffix"), q2.G(), 0.0f, 2, null), null, false, 3, null), q2.I(), 0.0f, f11, 0.0f, 10, null);
                InterfaceC2455v0 interfaceC2455v0I4 = t2.s.i(e.INSTANCE.o(), false);
                int iA5 = C3873m.a(interfaceC3901q2, 0);
                InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901q2.t();
                m mVarE5 = o4.k.e(interfaceC3901q2, mVarR2);
                z30.a<g> aVarB5 = companion2.b();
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
                C3970z5.i(interfaceC3901qC5, interfaceC2455v0I4, companion2.d());
                C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion2.f());
                p<g, Integer, j0> pVarC5 = companion2.c();
                if (interfaceC3901qC5.getInserting() || !s.e(interfaceC3901qC5.E(), Integer.valueOf(iA5))) {
                    interfaceC3901qC5.w(Integer.valueOf(iA5));
                    interfaceC3901qC5.f(Integer.valueOf(iA5), pVarC5);
                }
                C3970z5.i(interfaceC3901qC5, mVarE5, companion2.e());
                y yVar4 = y.f70889a;
                pVar6.invoke(interfaceC3901q2, Integer.valueOf((i17 >> 21) & 14));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                f11 = fJ;
                interfaceC3901q2.Y(-2147401651);
                interfaceC3901q2.R();
            }
            m mVarR3 = m.INSTANCE;
            m mVarA = x3.A(x3.k(mVarR3, q2.G(), 0.0f, 2, null), null, false, 3, null);
            if (pVar5 != null) {
                fJ2 = i.j(0);
            }
            m mVarR4 = e3.r(mVarA, fJ2, 0.0f, pVar6 == null ? f11 : i.j(0), 0.0f, 10, null);
            if (qVar != null) {
                interfaceC3901q2.Y(-2147031666);
                qVar.invoke(C2387e0.b(mVarR3, "Hint").x(mVarR4), interfaceC3901q2, Integer.valueOf((i17 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-2146940371);
                interfaceC3901q2.R();
            }
            m mVarX = C2387e0.b(mVarR3, "TextField").x(mVarR4);
            e.Companion companion3 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I5 = t2.s.i(companion3.o(), true);
            int iA6 = C3873m.a(interfaceC3901q2, 0);
            InterfaceC3888o0 interfaceC3888o0T6 = interfaceC3901q2.t();
            m mVarE6 = o4.k.e(interfaceC3901q2, mVarX);
            z30.a<g> aVarB6 = companion2.b();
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
            C3970z5.i(interfaceC3901qC6, interfaceC2455v0I5, companion2.d());
            C3970z5.i(interfaceC3901qC6, interfaceC3888o0T6, companion2.f());
            p<g, Integer, j0> pVarC6 = companion2.c();
            if (interfaceC3901qC6.getInserting() || !s.e(interfaceC3901qC6.E(), Integer.valueOf(iA6))) {
                interfaceC3901qC6.w(Integer.valueOf(iA6));
                interfaceC3901qC6.f(Integer.valueOf(iA6), pVarC6);
            }
            C3970z5.i(interfaceC3901qC6, mVarE6, companion2.e());
            y yVar5 = y.f70889a;
            pVar9 = pVar;
            pVar9.invoke(interfaceC3901q2, Integer.valueOf((i17 >> 3) & 14));
            interfaceC3901q2.y();
            if (abstractC3554wb2 instanceof AbstractC3554wb.a) {
                mVarR3 = e3.r(mVarR3, q2.C(), 0.0f, q2.C(), q2.B(), 2, null);
                mVar2 = mVarR3;
            } else {
                mVar2 = mVarR3;
            }
            if (pVar2 != null) {
                interfaceC3901q2.Y(-2146287790);
                boolean z12 = i15 == 4 || ((i16 & 8) != 0 && interfaceC3901q2.G(l1Var2));
                Object objE2 = interfaceC3901q2.E();
                if (z12 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: v3.k5
                        @Override // z30.a
                        public final Object invoke() {
                            return C3446p5.k(l1Var2);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                companion = companion3;
                m mVarX2 = C2387e0.b(x3.A(q2.R(mVar2, (z30.a) objE2), null, false, 3, null), "Label").x(mVarR3);
                InterfaceC2455v0 interfaceC2455v0I6 = t2.s.i(companion.o(), false);
                int iA7 = C3873m.a(interfaceC3901q2, 0);
                InterfaceC3888o0 interfaceC3888o0T7 = interfaceC3901q2.t();
                m mVarE7 = o4.k.e(interfaceC3901q2, mVarX2);
                z30.a<g> aVarB7 = companion2.b();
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
                C3970z5.i(interfaceC3901qC7, interfaceC2455v0I6, companion2.d());
                C3970z5.i(interfaceC3901qC7, interfaceC3888o0T7, companion2.f());
                p<g, Integer, j0> pVarC7 = companion2.c();
                if (interfaceC3901qC7.getInserting() || !s.e(interfaceC3901qC7.E(), Integer.valueOf(iA7))) {
                    interfaceC3901qC7.w(Integer.valueOf(iA7));
                    interfaceC3901qC7.f(Integer.valueOf(iA7), pVarC7);
                }
                C3970z5.i(interfaceC3901qC7, mVarE7, companion2.e());
                pVar10 = pVar2;
                pVar10.invoke(interfaceC3901q2, Integer.valueOf((i17 >> 9) & 14));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                companion = companion3;
                pVar10 = pVar2;
                interfaceC3901q2.Y(-2145892819);
                interfaceC3901q2.R();
            }
            if (pVar8 != null) {
                interfaceC3901q2.Y(-2145844304);
                m mVarL = e3.l(x3.A(x3.k(C2387e0.b(mVar2, "Supporting"), q2.F(), 0.0f, 2, null), null, false, 3, null), C3482rb.u(C3482rb.f79227a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null));
                InterfaceC2455v0 interfaceC2455v0I7 = t2.s.i(companion.o(), false);
                int iA8 = C3873m.a(interfaceC3901q2, 0);
                InterfaceC3888o0 interfaceC3888o0T8 = interfaceC3901q2.t();
                m mVarE8 = o4.k.e(interfaceC3901q2, mVarL);
                z30.a<g> aVarB8 = companion2.b();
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
                C3970z5.i(interfaceC3901qC8, interfaceC2455v0I7, companion2.d());
                C3970z5.i(interfaceC3901qC8, interfaceC3888o0T8, companion2.f());
                p<g, Integer, j0> pVarC8 = companion2.c();
                if (interfaceC3901qC8.getInserting() || !s.e(interfaceC3901qC8.E(), Integer.valueOf(iA8))) {
                    interfaceC3901qC8.w(Integer.valueOf(iA8));
                    interfaceC3901qC8.f(Integer.valueOf(iA8), pVarC8);
                }
                C3970z5.i(interfaceC3901qC8, mVarE8, companion2.e());
                pVar11 = pVar8;
                pVar11.invoke(interfaceC3901q2, Integer.valueOf((i16 >> 9) & 14));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                pVar11 = pVar8;
                interfaceC3901q2.Y(-2145508915);
                interfaceC3901q2.R();
            }
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            pVar9 = pVar;
            pVar10 = pVar2;
            abstractC3554wb2 = abstractC3554wb;
            pVar11 = pVar8;
            interfaceC3901q2 = interfaceC3901qJ;
            h3Var2 = h3Var;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            final p<? super InterfaceC3901q, ? super Integer, j0> pVar12 = pVar10;
            final p<? super InterfaceC3901q, ? super Integer, j0> pVar13 = pVar9;
            final t2.h3 h3Var3 = h3Var2;
            final p<? super InterfaceC3901q, ? super Integer, j0> pVar14 = pVar11;
            interfaceC3878m4M.a(new p() { // from class: v3.l5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3446p5.l(mVar, pVar13, qVar, pVar12, pVar3, pVar4, pVar5, pVar6, z11, abstractC3554wb2, l1Var2, lVar, pVar7, pVar14, h3Var3, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i k(l1 l1Var) {
        return i.d(j.b(q2.G(), q2.E(), l1Var.invoke()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(m mVar, p pVar, q qVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, boolean z11, AbstractC3554wb abstractC3554wb, l1 l1Var, l lVar, p pVar7, p pVar8, t2.h3 h3Var, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        j(mVar, pVar, qVar, pVar2, pVar3, pVar4, pVar5, pVar6, z11, abstractC3554wb, l1Var, lVar, pVar7, pVar8, h3Var, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12));
        return j0.f45804a;
    }

    public static final m m(m mVar, final z30.a<k> aVar, final e.b bVar, final t2.h3 h3Var) {
        return s4.k.d(mVar, new l() { // from class: v3.j5
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3446p5.n(aVar, h3Var, bVar, (c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(z30.a aVar, t2.h3 h3Var, e.b bVar, c cVar) {
        long packedValue = ((k) aVar.invoke()).getPackedValue();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (packedValue >> 32));
        if (fIntBitsToFloat > 0.0f) {
            float fO1 = cVar.O1(f78968a);
            float fA = bVar.a(b40.a.e(fIntBitsToFloat), b40.a.e((Float.intBitsToFloat((int) (cVar.a() >> 32)) - r5) - cVar.O1(h3Var.c(cVar.getLayoutDirection()))), cVar.getLayoutDirection()) + cVar.O1(h3Var.b(cVar.getLayoutDirection()));
            float f11 = 2;
            float f12 = fIntBitsToFloat / f11;
            float f13 = fA + f12;
            float fE = f40.k.e((f13 - f12) - fO1, 0.0f);
            float fI = f40.k.i(f13 + f12 + fO1, Float.intBitsToFloat((int) (cVar.a() >> 32)));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & packedValue));
            float f14 = (-fIntBitsToFloat2) / f11;
            float f15 = fIntBitsToFloat2 / f11;
            int iA = q1.INSTANCE.a();
            d drawContext = cVar.getDrawContext();
            long jA = drawContext.a();
            drawContext.e().q();
            try {
                drawContext.getTransform().c(fE, f14, fI, f15, iA);
                cVar.q2();
            } finally {
                drawContext.e().n();
                drawContext.g(jA);
            }
        } else {
            cVar.q2();
        }
        return j0.f45804a;
    }
}
