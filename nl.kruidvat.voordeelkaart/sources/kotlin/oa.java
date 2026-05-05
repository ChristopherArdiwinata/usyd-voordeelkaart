package kotlin;

import android.content.Context;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import i6.v;
import java.util.Currency;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C1428i;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.i;
import l6.w;
import l6.x;
import n2.j;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import u4.k;
import u5.g0;
import u5.i0;
import x5.SpanStyle;
import x5.TextStyle;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: KVPrice.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u00ad\u0001\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001b\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aA\u0010\"\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\r2\b\b\u0002\u0010!\u001a\u00020\rH\u0007¢\u0006\u0004\b\"\u0010#\u001a9\u0010'\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00022\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\b'\u0010(\u001aI\u0010+\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u00022\b\b\u0002\u0010*\u001a\u00020\rH\u0007¢\u0006\u0004\b+\u0010,\u001aQ\u00101\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"Lo4/m;", "modifier", "", "price", "secondaryPrice", "secondaryPriceLabel", "secondaryPriceLabelDescription", "Ll6/w;", OTUXParamsKeys.OT_UX_FONT_SIZE, "Lb6/e0;", "fontWeight", "Lv4/r1;", "color", "", "isSelected", "isDiscount", "showMinusSymbol", "hideIfBlank", "Ljava/util/Currency;", "currency", "priceWithSpace", "Lt2/j$e;", "horizontalArrangement", "Ll30/j0;", "A", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLb6/e0;JZZZZLjava/util/Currency;ZLt2/j$e;Lz3/q;III)V", "lineHeight", "p", "(Lo4/m;JJLjava/lang/String;Lz3/q;II)V", "points", "Lx5/g3;", "style", "isEarned", "showSpace", "n", "(Lo4/m;Ljava/lang/String;Lx5/g3;ZZLz3/q;II)V", "Lx5/b4;", "numericPointStyle", "textPointStyle", "r", "(Lo4/m;Ljava/lang/String;Lx5/b4;Lx5/b4;Lz3/q;II)V", "basePrice", "showBasePrice", "t", "(Lo4/m;Ljava/lang/String;Ljava/util/Currency;ZLjava/lang/String;ZLz3/q;II)V", "currentPrice", "oldPrice", "label", "labelDescription", "w", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class oa {

    /* JADX INFO: compiled from: KVPrice.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f72560a = new a();

        a() {
        }

        public final void a(C2489e constrainAs) {
            s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
            constrainAs.o(companion.d());
            constrainAs.r(companion.d());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVPrice.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f72561a;

        b(C2491f c2491f) {
            this.f72561a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getEnd(), this.f72561a.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getTop(), this.f72561a.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), this.f72561a.getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.o(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVPrice.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f72562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f72563b;

        c(C2491f c2491f, long j11) {
            this.f72562a = c2491f;
            this.f72563b = j11;
        }

        public final void a(C2489e constrainAs) {
            s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getEnd(), this.f72562a.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getTop(), this.f72562a.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), this.f72562a.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
            constrainAs.o(companion.a());
            long j11 = this.f72563b;
            x.b(j11);
            constrainAs.r(companion.g(i.j(w.h(x.i(w.f(j11), (float) (((double) w.h(j11)) / 1.5707963267948966d))))));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVPrice.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements l<x4.f, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f72564a = new d();

        d() {
        }

        public final void a(x4.f drawBehind) {
            s.i(drawBehind, "$this$drawBehind");
            long jQ = ce0.a.Q();
            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawBehind.a() >> 32)) * 2;
            x4.f.H0(drawBehind, jQ, 90.0f, 180.0f, true, u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), 0.0f, null, null, 0, 960, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(x4.f fVar) {
            a(fVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class e implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f72565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f72566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f72567c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f72568d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f72569e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends u implements l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f72570b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f72571c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f72572d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f72570b = c2512z;
                this.f72571c = list;
                this.f72572d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f72570b.h(aVar, this.f72571c, this.f72572d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }
        }

        public e(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f72565a = interfaceC3848i2;
            this.f72566b = c2512z;
            this.f72567c = c2502p;
            this.f72568d = i11;
            this.f72569e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f72565a.getValue();
            long jI = this.f72566b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f72567c, list, linkedHashMap, this.f72568d);
            this.f72569e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f72566b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class f extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f72573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f72574c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f72573b = interfaceC3848i2;
            this.f72574c = c2502p;
        }

        public final void a() {
            this.f72573b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f72574c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends u implements l<i0, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f72575b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C2512z c2512z) {
            super(1);
            this.f72575b = c2512z;
        }

        public final void a(i0 i0Var) {
            C2488d0.a(i0Var, this.f72575b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(i0 i0Var) {
            a(i0Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class h extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f72576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f72577c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f72578d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f72579e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f72580f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f72581g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f72582h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, String str, long j11, String str2, String str3) {
            super(2);
            this.f72576b = interfaceC3848i2;
            this.f72577c = c2498l;
            this.f72578d = aVar;
            this.f72579e = str;
            this.f72580f = j11;
            this.f72581g = str2;
            this.f72582h = str3;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2491f c2491f;
            C2498l c2498l;
            C2491f c2491f2;
            m.Companion companion;
            j0 j0Var;
            Float fValueOf = Float.valueOf(1.35f);
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            InterfaceC3848i2 interfaceC3848i2 = this.f72576b;
            j0 j0Var2 = j0.f45804a;
            interfaceC3848i2.setValue(j0Var2);
            int helpersHashCode = this.f72577c.getHelpersHashCode();
            this.f72577c.d();
            C2498l c2498l2 = this.f72577c;
            interfaceC3901q.Y(908396419);
            C2498l.b bVarG = c2498l2.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            String str = this.f72579e;
            long jQ = ce0.a.Q();
            m.Companion companion2 = m.INSTANCE;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
            if (objE == companion3.a()) {
                objE = a.f72560a;
                interfaceC3901q.w(objE);
            }
            oa.A(j.d(c2498l2.e(companion2, c2491fB, (l) objE), ce0.a.m(), null, 2, null), str, null, null, null, this.f72580f, null, jQ, false, false, false, false, null, false, null, interfaceC3901q, 12582912, 384, 28508);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            if (this.f72581g == null) {
                interfaceC3901q2.Y(909040752);
                interfaceC3901q2.R();
                j0Var = null;
                c2498l = c2498l2;
                c2491f = c2491fA;
                c2491f2 = c2491fB;
                companion = companion2;
            } else {
                interfaceC3901q2.Y(909040753);
                String str2 = this.f72581g;
                j.f fVarE = t2.j.f70622a.e();
                e.b bVarG2 = o4.e.INSTANCE.g();
                boolean zX = interfaceC3901q2.X(c2491fB);
                Object objE2 = interfaceC3901q2.E();
                if (zX || objE2 == companion3.a()) {
                    objE2 = new b(c2491fB);
                    interfaceC3901q2.w(objE2);
                }
                m mVarE = c2498l2.e(companion2, c2491fA, (l) objE2);
                long j11 = this.f72580f;
                x.b(j11);
                float fJ = i.j(w.h(x.i(w.f(j11), (float) (((double) w.h(j11)) / 1.5707963267948966d))));
                long j12 = this.f72580f;
                x.b(j12);
                float fJ2 = i.j(w.h(x.i(w.f(j12), (float) (((double) w.h(j12)) / 1.5707963267948966d))));
                float f11 = 0;
                m mVarC = n2.j.c(mVarE, ce0.a.Q(), b3.g.d(fJ, i.j(f11), i.j(f11), fJ2));
                long j13 = this.f72580f;
                x.b(j13);
                float fJ3 = i.j(w.h(x.i(w.f(j13), w.h(j13) / 3)));
                long j14 = this.f72580f;
                x.b(j14);
                m mVarR = e3.r(mVarC, fJ3, 0.0f, i.j(w.h(x.i(w.f(j14), w.h(j14) / 8))), 0.0f, 10, null);
                InterfaceC2455v0 interfaceC2455v0A = f0.a(fVarE, bVarG2, interfaceC3901q2, 54);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
                m mVarE2 = o4.k.e(interfaceC3901q2, mVarR);
                g.Companion companion4 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion4.b();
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
                C3970z5.g(interfaceC3901qC, companion4.a());
                C3970z5.i(interfaceC3901qC, mVarE2, companion4.e());
                t2.j0 j0Var3 = t2.j0.f70646a;
                String str3 = this.f72582h;
                if (str3 == null) {
                    str3 = "";
                }
                long jE = k00.a.e(w.h(this.f72580f) / 2.6f, fValueOf, interfaceC3901q2, 48, 0);
                float f12 = 2;
                long jE2 = k00.a.e((w.h(this.f72580f) / 2.6f) + f12, fValueOf, interfaceC3901q2, 48, 0);
                String str4 = str3;
                c2491f = c2491fA;
                c2498l = c2498l2;
                c2491f2 = c2491fB;
                companion = companion2;
                C3423nc.o(str4, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, v.INSTANCE.b(), false, 1, 0, null, new TextStyle(ce0.a.t0(), jE, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jE2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 0, 24960, 110590);
                long j15 = this.f72580f;
                x.b(j15);
                oa.A(null, str2, null, null, null, k00.a.e(w.h(x.i(w.f(j15), w.h(j15) / f12)), fValueOf, interfaceC3901q, 48, 0), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), ce0.a.t0(), false, false, false, false, null, false, null, interfaceC3901q, 14155776, 432, 26397);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.y();
                interfaceC3901q2.R();
                j0Var = j0Var2;
            }
            if (j0Var == null) {
                interfaceC3901q2.Y(1969058109);
                C2491f c2491f3 = c2491f2;
                boolean zX2 = interfaceC3901q2.X(c2491f3) | interfaceC3901q2.e(this.f72580f);
                Object objE3 = interfaceC3901q2.E();
                if (zX2 || objE3 == companion3.a()) {
                    objE3 = new c(c2491f3, this.f72580f);
                    interfaceC3901q2.w(objE3);
                }
                m mVarE3 = c2498l.e(companion, c2491f, (l) objE3);
                Object objE4 = interfaceC3901q2.E();
                if (objE4 == companion3.a()) {
                    objE4 = d.f72564a;
                    interfaceC3901q2.w(objE4);
                }
                t2.s.b(s4.k.b(mVarE3, (l) objE4), interfaceC3901q2, 0);
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(1968987119);
                interfaceC3901q2.R();
            }
            interfaceC3901q2.R();
            if (this.f72577c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f72578d, interfaceC3901q2, 6);
            }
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

    /* JADX WARN: Removed duplicated region for block: B:107:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0824 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x08e6  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0903  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0926  */
    /* JADX WARN: Removed duplicated region for block: B:335:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void A(o4.m r109, final java.lang.String r110, java.lang.String r111, java.lang.String r112, java.lang.String r113, long r114, b6.FontWeight r116, long r117, boolean r119, boolean r120, boolean r121, boolean r122, java.util.Currency r123, boolean r124, t2.j.e r125, kotlin.InterfaceC3901q r126, final int r127, final int r128, final int r129) {
        /*
            Method dump skipped, instruction units count: 2364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.oa.A(o4.m, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, b6.e0, long, boolean, boolean, boolean, boolean, java.util.Currency, boolean, t2.j$e, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(m mVar, String str, String str2, String str3, String str4, long j11, FontWeight fontWeight, long j12, boolean z11, boolean z12, boolean z13, boolean z14, Currency currency, boolean z15, j.e eVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        A(mVar, str, str2, str3, str4, j11, fontWeight, j12, z11, z12, z13, z14, currency, z15, eVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(m mVar, String str, String str2, String str3, String str4, long j11, FontWeight fontWeight, long j12, boolean z11, boolean z12, boolean z13, boolean z14, Currency currency, boolean z15, j.e eVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        A(mVar, str, str2, str3, str4, j11, fontWeight, j12, z11, z12, z13, z14, currency, z15, eVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(boolean z11, String str, Currency currency, i0 clearAndSetSemantics) {
        String symbol;
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            sb2.append("- ");
        }
        sb2.append(str);
        if (currency == null || (symbol = currency.getSymbol()) == null) {
            symbol = C1428i.a().getSymbol();
        }
        sb2.append(symbol);
        g0.b0(clearAndSetSemantics, sb2.toString());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(Context context, String str, Currency currency, i0 clearAndSetSemantics) {
        String symbol;
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getString(nl.kruidvat.voordeelkaart.R.string.product_pricetag_from));
        sb2.append(str);
        if (currency == null || (symbol = currency.getSymbol()) == null) {
            symbol = C1428i.a().getSymbol();
        }
        sb2.append(symbol);
        g0.b0(clearAndSetSemantics, sb2.toString());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(m mVar, String str, String str2, String str3, String str4, long j11, FontWeight fontWeight, long j12, boolean z11, boolean z12, boolean z13, boolean z14, Currency currency, boolean z15, j.e eVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        A(mVar, str, str2, str3, str4, j11, fontWeight, j12, z11, z12, z13, z14, currency, z15, eVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(o4.m r36, final java.lang.String r37, x5.SpanStyle r38, boolean r39, boolean r40, kotlin.InterfaceC3901q r41, final int r42, final int r43) {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.oa.n(o4.m, java.lang.String, x5.g3, boolean, boolean, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(m mVar, String str, SpanStyle spanStyle, boolean z11, boolean z12, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        n(mVar, str, spanStyle, z11, z12, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(o4.m r44, long r45, long r47, final java.lang.String r49, kotlin.InterfaceC3901q r50, final int r51, final int r52) {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.oa.p(o4.m, long, long, java.lang.String, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(m mVar, long j11, long j12, String str, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        p(mVar, j11, j12, str, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void r(o4.m r65, final java.lang.String r66, x5.TextStyle r67, x5.TextStyle r68, kotlin.InterfaceC3901q r69, final int r70, final int r71) {
        /*
            Method dump skipped, instruction units count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.oa.r(o4.m, java.lang.String, x5.b4, x5.b4, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(m mVar, String str, TextStyle textStyle, TextStyle textStyle2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        r(mVar, str, textStyle, textStyle2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void t(o4.m r31, final java.lang.String r32, java.util.Currency r33, boolean r34, final java.lang.String r35, boolean r36, kotlin.InterfaceC3901q r37, final int r38, final int r39) {
        /*
            Method dump skipped, instruction units count: 581
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.oa.t(o4.m, java.lang.String, java.util.Currency, boolean, java.lang.String, boolean, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(String str, i0 clearAndSetSemantics) {
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        g0.b0(clearAndSetSemantics, str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(m mVar, String str, Currency currency, boolean z11, String str2, boolean z12, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        t(mVar, str, currency, z11, str2, z12, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void w(o4.m r63, final java.lang.String r64, java.lang.String r65, java.lang.String r66, java.lang.String r67, long r68, kotlin.InterfaceC3901q r70, final int r71, final int r72) {
        /*
            Method dump skipped, instruction units count: 1039
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.oa.w(o4.m, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(m mVar, String str, String str2, String str3, String str4, long j11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        w(mVar, str, str2, str3, str4, j11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(String str, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.b0(semantics, str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(m mVar, String str, String str2, String str3, String str4, long j11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        w(mVar, str, str2, str3, str4, j11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
