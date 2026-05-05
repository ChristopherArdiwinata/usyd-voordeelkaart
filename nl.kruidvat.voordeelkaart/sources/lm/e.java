package lm;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import hm.a0;
import hm.b0;
import hm.m0;
import java.util.Map;
import kotlin.C2389e2;
import kotlin.C3804c0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.t;
import v4.f0;
import v4.l1;

/* JADX INFO: compiled from: LottieAnimation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÍ\u0001\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010%\u001a\u00020$*\u00020!2\u0006\u0010#\u001a\u00020\"H\u0082\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006(²\u0006\u0010\u0010'\u001a\u0004\u0018\u00010\u000f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0004\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, d2 = {"Lhm/f;", "composition", "Lkotlin/Function0;", "", "progress", "Lo4/m;", "modifier", "", "outlineMasksAndMattes", "applyOpacityToLayers", "applyShadowToLayers", "enableMergePaths", "Lhm/m0;", "renderMode", "maintainOriginalImageBounds", "Llm/o;", "dynamicProperties", "Lo4/e;", "alignment", "Ll5/l;", "contentScale", "clipToCompositionBounds", "clipTextToBoundingBox", "", "", "Landroid/graphics/Typeface;", "fontMap", "Lhm/a;", "asyncUpdates", "safeMode", "Ll30/j0;", "a", "(Lhm/f;Lz30/a;Lo4/m;ZZZZLhm/m0;ZLlm/o;Lo4/e;Ll5/l;ZZLjava/util/Map;Lhm/a;ZLz3/q;III)V", "Lu4/k;", "Ll5/e2;", "scale", "Ll6/s;", "g", "(JJ)J", "setDynamicProperties", "lottie-compose_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: compiled from: LottieAnimation.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends u implements z30.p<InterfaceC3901q, Integer, j0> {
        final /* synthetic */ int A;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ hm.f f48589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<Float> f48590c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o4.m f48591d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f48592e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f48593f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f48594g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f48595h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ m0 f48596i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f48597j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ o f48598k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ o4.e f48599l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC2414l f48600m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ boolean f48601n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f48602o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Map<String, Typeface> f48603p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ hm.a f48604q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f48605r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f48606x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ int f48607y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(hm.f fVar, z30.a<Float> aVar, o4.m mVar, boolean z11, boolean z12, boolean z13, boolean z14, m0 m0Var, boolean z15, o oVar, o4.e eVar, InterfaceC2414l interfaceC2414l, boolean z16, boolean z17, Map<String, ? extends Typeface> map, hm.a aVar2, boolean z18, int i11, int i12, int i13) {
            super(2);
            this.f48589b = fVar;
            this.f48590c = aVar;
            this.f48591d = mVar;
            this.f48592e = z11;
            this.f48593f = z12;
            this.f48594g = z13;
            this.f48595h = z14;
            this.f48596i = m0Var;
            this.f48597j = z15;
            this.f48598k = oVar;
            this.f48599l = eVar;
            this.f48600m = interfaceC2414l;
            this.f48601n = z16;
            this.f48602o = z17;
            this.f48603p = map;
            this.f48604q = aVar2;
            this.f48605r = z18;
            this.f48606x = i11;
            this.f48607y = i12;
            this.A = i13;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            e.a(this.f48589b, this.f48590c, this.f48591d, this.f48592e, this.f48593f, this.f48594g, this.f48595h, this.f48596i, this.f48597j, this.f48598k, this.f48599l, this.f48600m, this.f48601n, this.f48602o, this.f48603p, this.f48604q, this.f48605r, interfaceC3901q, C3905q3.a(this.f48606x | 1), C3905q3.a(this.f48607y), this.A);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LottieAnimation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx4/f;", "Ll30/j0;", "a", "(Lx4/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements z30.l<x4.f, j0> {
        final /* synthetic */ z30.a<Float> A;
        final /* synthetic */ InterfaceC3848i2<o> B;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Rect f48608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC2414l f48609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o4.e f48610d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Matrix f48611e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ a0 f48612f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f48613g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f48614h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ m0 f48615i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ hm.a f48616j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ hm.f f48617k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Map<String, Typeface> f48618l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ o f48619m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ boolean f48620n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f48621o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f48622p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f48623q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f48624r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ boolean f48625x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Context f48626y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Rect rect, InterfaceC2414l interfaceC2414l, o4.e eVar, Matrix matrix, a0 a0Var, boolean z11, boolean z12, m0 m0Var, hm.a aVar, hm.f fVar, Map<String, ? extends Typeface> map, o oVar, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, Context context, z30.a<Float> aVar2, InterfaceC3848i2<o> interfaceC3848i2) {
            super(1);
            this.f48608b = rect;
            this.f48609c = interfaceC2414l;
            this.f48610d = eVar;
            this.f48611e = matrix;
            this.f48612f = a0Var;
            this.f48613g = z11;
            this.f48614h = z12;
            this.f48615i = m0Var;
            this.f48616j = aVar;
            this.f48617k = fVar;
            this.f48618l = map;
            this.f48619m = oVar;
            this.f48620n = z13;
            this.f48621o = z14;
            this.f48622p = z15;
            this.f48623q = z16;
            this.f48624r = z17;
            this.f48625x = z18;
            this.f48626y = context;
            this.A = aVar2;
            this.B = interfaceC3848i2;
        }

        public final void a(x4.f Canvas) {
            s.i(Canvas, "$this$Canvas");
            Rect rect = this.f48608b;
            InterfaceC2414l interfaceC2414l = this.f48609c;
            o4.e eVar = this.f48610d;
            Matrix matrix = this.f48611e;
            a0 a0Var = this.f48612f;
            boolean z11 = this.f48613g;
            boolean z12 = this.f48614h;
            m0 m0Var = this.f48615i;
            hm.a aVar = this.f48616j;
            hm.f fVar = this.f48617k;
            Map<String, Typeface> map = this.f48618l;
            o oVar = this.f48619m;
            boolean z13 = this.f48620n;
            boolean z14 = this.f48621o;
            boolean z15 = this.f48622p;
            boolean z16 = this.f48623q;
            boolean z17 = this.f48624r;
            boolean z18 = this.f48625x;
            Context context = this.f48626y;
            z30.a<Float> aVar2 = this.A;
            InterfaceC3848i2<o> interfaceC3848i2 = this.B;
            l1 l1VarE = Canvas.getDrawContext().e();
            long jA = u4.l.a(rect.width(), rect.height());
            long jA2 = t.a(b40.a.e(u4.k.i(Canvas.a())), b40.a.e(u4.k.g(Canvas.a())));
            long jA3 = interfaceC2414l.a(jA, Canvas.a());
            long jA4 = eVar.a(e.g(jA, jA3), jA2, Canvas.getLayoutDirection());
            matrix.reset();
            matrix.preTranslate(l6.o.i(jA4), l6.o.j(jA4));
            matrix.preScale(C2389e2.b(jA3), C2389e2.c(jA3));
            a0Var.s(b0.MergePathsApi19, z11);
            a0Var.n0(z12);
            a0Var.m0(m0Var);
            a0Var.d0(aVar);
            a0Var.g0(fVar);
            a0Var.h0(map);
            if (oVar != e.b(interfaceC3848i2)) {
                o oVarB = e.b(interfaceC3848i2);
                if (oVarB != null) {
                    oVarB.b(a0Var);
                }
                if (oVar != null) {
                    oVar.a(a0Var);
                }
                e.c(interfaceC3848i2, oVar);
            }
            a0Var.k0(z13);
            a0Var.b0(z14);
            a0Var.c0(z15);
            a0Var.j0(z16);
            a0Var.f0(z17);
            a0Var.e0(z18);
            om.h hVarG = a0Var.G();
            if (a0Var.j(context) || hVarG == null) {
                a0Var.l0(aVar2.invoke().floatValue());
            } else {
                a0Var.l0(hVarG.f58286b);
            }
            a0Var.setBounds(0, 0, rect.width(), rect.height());
            a0Var.p(f0.d(l1VarE), matrix);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(x4.f fVar) {
            a(fVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LottieAnimation.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends u implements z30.p<InterfaceC3901q, Integer, j0> {
        final /* synthetic */ int A;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ hm.f f48627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<Float> f48628c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o4.m f48629d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f48630e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f48631f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f48632g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f48633h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ m0 f48634i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f48635j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ o f48636k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ o4.e f48637l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC2414l f48638m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ boolean f48639n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f48640o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Map<String, Typeface> f48641p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ hm.a f48642q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f48643r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f48644x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ int f48645y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(hm.f fVar, z30.a<Float> aVar, o4.m mVar, boolean z11, boolean z12, boolean z13, boolean z14, m0 m0Var, boolean z15, o oVar, o4.e eVar, InterfaceC2414l interfaceC2414l, boolean z16, boolean z17, Map<String, ? extends Typeface> map, hm.a aVar2, boolean z18, int i11, int i12, int i13) {
            super(2);
            this.f48627b = fVar;
            this.f48628c = aVar;
            this.f48629d = mVar;
            this.f48630e = z11;
            this.f48631f = z12;
            this.f48632g = z13;
            this.f48633h = z14;
            this.f48634i = m0Var;
            this.f48635j = z15;
            this.f48636k = oVar;
            this.f48637l = eVar;
            this.f48638m = interfaceC2414l;
            this.f48639n = z16;
            this.f48640o = z17;
            this.f48641p = map;
            this.f48642q = aVar2;
            this.f48643r = z18;
            this.f48644x = i11;
            this.f48645y = i12;
            this.A = i13;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            e.a(this.f48627b, this.f48628c, this.f48629d, this.f48630e, this.f48631f, this.f48632g, this.f48633h, this.f48634i, this.f48635j, this.f48636k, this.f48637l, this.f48638m, this.f48639n, this.f48640o, this.f48641p, this.f48642q, this.f48643r, interfaceC3901q, C3905q3.a(this.f48644x | 1), C3905q3.a(this.f48645y), this.A);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    public static final void a(hm.f fVar, z30.a<Float> progress, o4.m mVar, boolean z11, boolean z12, boolean z13, boolean z14, m0 m0Var, boolean z15, o oVar, o4.e eVar, InterfaceC2414l interfaceC2414l, boolean z16, boolean z17, Map<String, ? extends Typeface> map, hm.a aVar, boolean z18, InterfaceC3901q interfaceC3901q, int i11, int i12, int i13) {
        s.i(progress, "progress");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(382909894);
        o4.m mVar2 = (i13 & 4) != 0 ? o4.m.INSTANCE : mVar;
        boolean z19 = (i13 & 8) != 0 ? false : z11;
        boolean z21 = (i13 & 16) != 0 ? false : z12;
        boolean z22 = (i13 & 32) != 0 ? true : z13;
        boolean z23 = (i13 & 64) != 0 ? false : z14;
        m0 m0Var2 = (i13 & 128) != 0 ? m0.AUTOMATIC : m0Var;
        boolean z24 = (i13 & 256) != 0 ? false : z15;
        o oVar2 = (i13 & 512) != 0 ? null : oVar;
        o4.e eVarE = (i13 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? o4.e.INSTANCE.e() : eVar;
        InterfaceC2414l interfaceC2414lE = (i13 & 2048) != 0 ? InterfaceC2414l.INSTANCE.e() : interfaceC2414l;
        boolean z25 = (i13 & 4096) != 0 ? true : z16;
        boolean z26 = (i13 & 8192) != 0 ? false : z17;
        Map<String, ? extends Typeface> map2 = (i13 & 16384) != 0 ? null : map;
        hm.a aVar2 = (i13 & 32768) != 0 ? hm.a.AUTOMATIC : aVar;
        boolean z27 = (i13 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? false : z18;
        if (C3804c0.m()) {
            C3804c0.q(382909894, i11, i12, "com.airbnb.lottie.compose.LottieAnimation (LottieAnimation.kt:97)");
        }
        interfaceC3901qJ.D(185152185);
        Object objE = interfaceC3901qJ.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = new a0();
            interfaceC3901qJ.w(objE);
        }
        a0 a0Var = (a0) objE;
        interfaceC3901qJ.W();
        interfaceC3901qJ.D(185152232);
        Object objE2 = interfaceC3901qJ.E();
        if (objE2 == companion.a()) {
            objE2 = new Matrix();
            interfaceC3901qJ.w(objE2);
        }
        Matrix matrix = (Matrix) objE2;
        interfaceC3901qJ.W();
        interfaceC3901qJ.D(185152312);
        boolean zX = interfaceC3901qJ.X(fVar);
        Object objE3 = interfaceC3901qJ.E();
        if (zX || objE3 == companion.a()) {
            objE3 = C3886n5.e(null, null, 2, null);
            interfaceC3901qJ.w(objE3);
        }
        InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE3;
        interfaceC3901qJ.W();
        interfaceC3901qJ.D(185152364);
        if (fVar == null || fVar.d() == 0.0f) {
            o oVar3 = oVar2;
            o4.e eVar2 = eVarE;
            m0 m0Var3 = m0Var2;
            o4.m mVar3 = mVar2;
            boolean z28 = z19;
            boolean z29 = z21;
            boolean z31 = z22;
            boolean z32 = z25;
            boolean z33 = z26;
            boolean z34 = z27;
            Map<String, ? extends Typeface> map3 = map2;
            InterfaceC2414l interfaceC2414l2 = interfaceC2414lE;
            boolean z35 = z24;
            hm.a aVar3 = aVar2;
            t2.s.b(mVar3, interfaceC3901qJ, (i11 >> 6) & 14);
            interfaceC3901qJ.W();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
            if (interfaceC3878m4M != null) {
                interfaceC3878m4M.a(new a(fVar, progress, mVar3, z28, z29, z31, z23, m0Var3, z35, oVar3, eVar2, interfaceC2414l2, z32, z33, map3, aVar3, z34, i11, i12, i13));
                return;
            }
            return;
        }
        interfaceC3901qJ.W();
        Rect rectB = fVar.b();
        Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
        o4.m mVarA = h.a(mVar2, rectB.width(), rectB.height());
        InterfaceC2414l interfaceC2414l3 = interfaceC2414lE;
        hm.a aVar4 = aVar2;
        Map<String, ? extends Typeface> map4 = map2;
        o oVar4 = oVar2;
        o4.m mVar4 = mVar2;
        boolean z36 = z23;
        o4.e eVar3 = eVarE;
        m0 m0Var4 = m0Var2;
        boolean z37 = z27;
        b bVar = new b(rectB, interfaceC2414l3, eVar3, matrix, a0Var, z36, z37, m0Var4, aVar4, fVar, map4, oVar4, z19, z21, z22, z24, z25, z26, context, progress, interfaceC3848i2);
        boolean z38 = z24;
        boolean z39 = z19;
        boolean z41 = z21;
        boolean z42 = z25;
        boolean z43 = z26;
        boolean z44 = z22;
        n2.a0.b(mVarA, bVar, interfaceC3901qJ, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        InterfaceC3878m4 interfaceC3878m4M2 = interfaceC3901qJ.m();
        if (interfaceC3878m4M2 != null) {
            interfaceC3878m4M2.a(new c(fVar, progress, mVar4, z39, z41, z44, z36, m0Var4, z38, oVar4, eVar3, interfaceC2414l3, z42, z43, map4, aVar4, z37, i11, i12, i13));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o b(InterfaceC3848i2<o> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(InterfaceC3848i2<o> interfaceC3848i2, o oVar) {
        interfaceC3848i2.setValue(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long g(long j11, long j12) {
        return t.a((int) (u4.k.i(j11) * C2389e2.b(j12)), (int) (u4.k.g(j11) * C2389e2.c(j12)));
    }
}
