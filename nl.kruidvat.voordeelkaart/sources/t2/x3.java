package t2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import o4.e;
import t2.f5;
import t2.q0;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\u0004\u001a#\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0010\u0010\n\u001a'\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0011\u0010\n\u001a;\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0018\u0010\u0004\u001a\u001b\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0019\u0010\u0004\u001a\u001b\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001a\u0010\u0004\u001a#\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001b\u0010\n\u001a;\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001c\u0010\u0017\u001a\u001d\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010\u0004\u001a\u001d\u0010 \u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010\u0004\u001a\u001d\u0010!\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b!\u0010\u0004\u001a'\u0010&\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'\u001a'\u0010)\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010#\u001a\u00020(2\b\b\u0002\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b)\u0010*\u001a'\u0010,\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010#\u001a\u00020+2\b\b\u0002\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b,\u0010-\u001a'\u0010.\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b.\u0010\n\"\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00100\"\u0014\u00103\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100\"\u0014\u00104\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00100\"\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107\"\u0014\u00109\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00107\"\u0014\u0010;\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00107\"\u0014\u0010<\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00107\"\u0014\u0010>\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00107\"\u0014\u0010?\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00107¨\u0006@"}, d2 = {"Lo4/m;", "Ll6/i;", OTUXParamsKeys.OT_UX_WIDTH, "w", "(Lo4/m;F)Lo4/m;", OTUXParamsKeys.OT_UX_HEIGHT, "i", "size", "r", "t", "(Lo4/m;FF)Lo4/m;", "Ll6/l;", "s", "(Lo4/m;J)Lo4/m;", "min", "max", "x", "j", "minWidth", "minHeight", "maxWidth", "maxHeight", "u", "(Lo4/m;FFFF)Lo4/m;", "q", "l", "m", "n", "o", "", "fraction", "g", "c", "e", "Lo4/e$b;", "align", "", "unbounded", m20.a.f49006c, "(Lo4/m;Lo4/e$b;Z)Lo4/m;", "Lo4/e$c;", "z", "(Lo4/m;Lo4/e$c;Z)Lo4/m;", "Lo4/e;", "B", "(Lo4/m;Lo4/e;Z)Lo4/m;", "a", "Lt2/q0;", "Lt2/q0;", "FillWholeMaxWidth", "b", "FillWholeMaxHeight", "FillWholeMaxSize", "Lt2/f5;", "d", "Lt2/f5;", "WrapContentWidthCenter", "WrapContentWidthStart", "f", "WrapContentHeightCenter", "WrapContentHeightTop", "h", "WrapContentSizeCenter", "WrapContentSizeTopStart", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q0 f70858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final q0 f70859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final q0 f70860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final f5 f70861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final f5 f70862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f5 f70863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f5 f70864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final f5 f70865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final f5 f70866i;

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class a extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f70867b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f11) {
            super(1);
            this.f70867b = f11;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b(OTUXParamsKeys.OT_UX_HEIGHT);
            a2Var.c(l6.i.d(this.f70867b));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class b extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f70868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f70869c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f11, float f12) {
            super(1);
            this.f70868b = f11;
            this.f70869c = f12;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("heightIn");
            a2Var.getProperties().b("min", l6.i.d(this.f70868b));
            a2Var.getProperties().b("max", l6.i.d(this.f70869c));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class c extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f70870b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f11) {
            super(1);
            this.f70870b = f11;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("requiredHeight");
            a2Var.c(l6.i.d(this.f70870b));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class d extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f70871b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f11) {
            super(1);
            this.f70871b = f11;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("requiredSize");
            a2Var.c(l6.i.d(this.f70871b));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class e extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f70872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f70873c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f11, float f12) {
            super(1);
            this.f70872b = f11;
            this.f70873c = f12;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("requiredSize");
            a2Var.getProperties().b(OTUXParamsKeys.OT_UX_WIDTH, l6.i.d(this.f70872b));
            a2Var.getProperties().b(OTUXParamsKeys.OT_UX_HEIGHT, l6.i.d(this.f70873c));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class f extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f70874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f70875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f70876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f70877e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f11, float f12, float f13, float f14) {
            super(1);
            this.f70874b = f11;
            this.f70875c = f12;
            this.f70876d = f13;
            this.f70877e = f14;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("requiredSizeIn");
            a2Var.getProperties().b("minWidth", l6.i.d(this.f70874b));
            a2Var.getProperties().b("minHeight", l6.i.d(this.f70875c));
            a2Var.getProperties().b("maxWidth", l6.i.d(this.f70876d));
            a2Var.getProperties().b("maxHeight", l6.i.d(this.f70877e));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class g extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f70878b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(float f11) {
            super(1);
            this.f70878b = f11;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("requiredWidth");
            a2Var.c(l6.i.d(this.f70878b));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class h extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f70879b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(float f11) {
            super(1);
            this.f70879b = f11;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("size");
            a2Var.c(l6.i.d(this.f70879b));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class i extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f70880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f70881c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(float f11, float f12) {
            super(1);
            this.f70880b = f11;
            this.f70881c = f12;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("size");
            a2Var.getProperties().b(OTUXParamsKeys.OT_UX_WIDTH, l6.i.d(this.f70880b));
            a2Var.getProperties().b(OTUXParamsKeys.OT_UX_HEIGHT, l6.i.d(this.f70881c));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class j extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f70882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f70883c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f70884d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f70885e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(float f11, float f12, float f13, float f14) {
            super(1);
            this.f70882b = f11;
            this.f70883c = f12;
            this.f70884d = f13;
            this.f70885e = f14;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("sizeIn");
            a2Var.getProperties().b("minWidth", l6.i.d(this.f70882b));
            a2Var.getProperties().b("minHeight", l6.i.d(this.f70883c));
            a2Var.getProperties().b("maxWidth", l6.i.d(this.f70884d));
            a2Var.getProperties().b("maxHeight", l6.i.d(this.f70885e));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class k extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f70886b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(float f11) {
            super(1);
            this.f70886b = f11;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b(OTUXParamsKeys.OT_UX_WIDTH);
            a2Var.c(l6.i.d(this.f70886b));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class l extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f70887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f70888c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(float f11, float f12) {
            super(1);
            this.f70887b = f11;
            this.f70888c = f12;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("widthIn");
            a2Var.getProperties().b("min", l6.i.d(this.f70887b));
            a2Var.getProperties().b("max", l6.i.d(this.f70888c));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    static {
        q0.Companion aVar = q0.INSTANCE;
        f70858a = aVar.c(1.0f);
        f70859b = aVar.a(1.0f);
        f70860c = aVar.b(1.0f);
        f5.Companion aVar2 = f5.INSTANCE;
        e.Companion companion = o4.e.INSTANCE;
        f70861d = aVar2.h(companion.g(), false);
        f70862e = aVar2.h(companion.k(), false);
        f70863f = aVar2.d(companion.i(), false);
        f70864g = aVar2.d(companion.l(), false);
        f70865h = aVar2.f(companion.e(), false);
        f70866i = aVar2.f(companion.o(), false);
    }

    public static /* synthetic */ o4.m A(o4.m mVar, e.c cVar, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cVar = o4.e.INSTANCE.i();
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return z(mVar, cVar, z11);
    }

    public static final o4.m B(o4.m mVar, o4.e eVar, boolean z11) {
        e.Companion companion = o4.e.INSTANCE;
        return mVar.x((!kotlin.jvm.internal.s.e(eVar, companion.e()) || z11) ? (!kotlin.jvm.internal.s.e(eVar, companion.o()) || z11) ? f5.INSTANCE.f(eVar, z11) : f70866i : f70865h);
    }

    public static /* synthetic */ o4.m C(o4.m mVar, o4.e eVar, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            eVar = o4.e.INSTANCE.e();
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return B(mVar, eVar, z11);
    }

    public static final o4.m D(o4.m mVar, e.b bVar, boolean z11) {
        e.Companion companion = o4.e.INSTANCE;
        return mVar.x((!kotlin.jvm.internal.s.e(bVar, companion.g()) || z11) ? (!kotlin.jvm.internal.s.e(bVar, companion.k()) || z11) ? f5.INSTANCE.h(bVar, z11) : f70862e : f70861d);
    }

    public static /* synthetic */ o4.m E(o4.m mVar, e.b bVar, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar = o4.e.INSTANCE.g();
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return D(mVar, bVar, z11);
    }

    public static final o4.m a(o4.m mVar, float f11, float f12) {
        return mVar.x(new i4(f11, f12, null));
    }

    public static /* synthetic */ o4.m b(o4.m mVar, float f11, float f12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = l6.i.INSTANCE.c();
        }
        if ((i11 & 2) != 0) {
            f12 = l6.i.INSTANCE.c();
        }
        return a(mVar, f11, f12);
    }

    public static final o4.m c(o4.m mVar, float f11) {
        return mVar.x(f11 == 1.0f ? f70859b : q0.INSTANCE.a(f11));
    }

    public static /* synthetic */ o4.m d(o4.m mVar, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 1.0f;
        }
        return c(mVar, f11);
    }

    public static final o4.m e(o4.m mVar, float f11) {
        return mVar.x(f11 == 1.0f ? f70860c : q0.INSTANCE.b(f11));
    }

    public static /* synthetic */ o4.m f(o4.m mVar, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 1.0f;
        }
        return e(mVar, f11);
    }

    public static final o4.m g(o4.m mVar, float f11) {
        return mVar.x(f11 == 1.0f ? f70858a : q0.INSTANCE.c(f11));
    }

    public static /* synthetic */ o4.m h(o4.m mVar, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 1.0f;
        }
        return g(mVar, f11);
    }

    public static final o4.m i(o4.m mVar, float f11) {
        return mVar.x(new w3(0.0f, f11, 0.0f, f11, true, androidx.compose.ui.platform.y1.b() ? new a(f11) : androidx.compose.ui.platform.y1.a(), 5, null));
    }

    public static final o4.m j(o4.m mVar, float f11, float f12) {
        return mVar.x(new w3(0.0f, f11, 0.0f, f12, true, androidx.compose.ui.platform.y1.b() ? new b(f11, f12) : androidx.compose.ui.platform.y1.a(), 5, null));
    }

    public static /* synthetic */ o4.m k(o4.m mVar, float f11, float f12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = l6.i.INSTANCE.c();
        }
        if ((i11 & 2) != 0) {
            f12 = l6.i.INSTANCE.c();
        }
        return j(mVar, f11, f12);
    }

    public static final o4.m l(o4.m mVar, float f11) {
        return mVar.x(new w3(0.0f, f11, 0.0f, f11, false, androidx.compose.ui.platform.y1.b() ? new c(f11) : androidx.compose.ui.platform.y1.a(), 5, null));
    }

    public static final o4.m m(o4.m mVar, float f11) {
        return mVar.x(new w3(f11, f11, f11, f11, false, androidx.compose.ui.platform.y1.b() ? new d(f11) : androidx.compose.ui.platform.y1.a(), null));
    }

    public static final o4.m n(o4.m mVar, float f11, float f12) {
        return mVar.x(new w3(f11, f12, f11, f12, false, androidx.compose.ui.platform.y1.b() ? new e(f11, f12) : androidx.compose.ui.platform.y1.a(), null));
    }

    public static final o4.m o(o4.m mVar, float f11, float f12, float f13, float f14) {
        return mVar.x(new w3(f11, f12, f13, f14, false, androidx.compose.ui.platform.y1.b() ? new f(f11, f12, f13, f14) : androidx.compose.ui.platform.y1.a(), null));
    }

    public static /* synthetic */ o4.m p(o4.m mVar, float f11, float f12, float f13, float f14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = l6.i.INSTANCE.c();
        }
        if ((i11 & 2) != 0) {
            f12 = l6.i.INSTANCE.c();
        }
        if ((i11 & 4) != 0) {
            f13 = l6.i.INSTANCE.c();
        }
        if ((i11 & 8) != 0) {
            f14 = l6.i.INSTANCE.c();
        }
        return o(mVar, f11, f12, f13, f14);
    }

    public static final o4.m q(o4.m mVar, float f11) {
        return mVar.x(new w3(f11, 0.0f, f11, 0.0f, false, androidx.compose.ui.platform.y1.b() ? new g(f11) : androidx.compose.ui.platform.y1.a(), 10, null));
    }

    public static final o4.m r(o4.m mVar, float f11) {
        return mVar.x(new w3(f11, f11, f11, f11, true, androidx.compose.ui.platform.y1.b() ? new h(f11) : androidx.compose.ui.platform.y1.a(), null));
    }

    public static final o4.m s(o4.m mVar, long j11) {
        return t(mVar, l6.l.j(j11), l6.l.i(j11));
    }

    public static final o4.m t(o4.m mVar, float f11, float f12) {
        return mVar.x(new w3(f11, f12, f11, f12, true, androidx.compose.ui.platform.y1.b() ? new i(f11, f12) : androidx.compose.ui.platform.y1.a(), null));
    }

    public static final o4.m u(o4.m mVar, float f11, float f12, float f13, float f14) {
        return mVar.x(new w3(f11, f12, f13, f14, true, androidx.compose.ui.platform.y1.b() ? new j(f11, f12, f13, f14) : androidx.compose.ui.platform.y1.a(), null));
    }

    public static /* synthetic */ o4.m v(o4.m mVar, float f11, float f12, float f13, float f14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = l6.i.INSTANCE.c();
        }
        if ((i11 & 2) != 0) {
            f12 = l6.i.INSTANCE.c();
        }
        if ((i11 & 4) != 0) {
            f13 = l6.i.INSTANCE.c();
        }
        if ((i11 & 8) != 0) {
            f14 = l6.i.INSTANCE.c();
        }
        return u(mVar, f11, f12, f13, f14);
    }

    public static final o4.m w(o4.m mVar, float f11) {
        return mVar.x(new w3(f11, 0.0f, f11, 0.0f, true, androidx.compose.ui.platform.y1.b() ? new k(f11) : androidx.compose.ui.platform.y1.a(), 10, null));
    }

    public static final o4.m x(o4.m mVar, float f11, float f12) {
        return mVar.x(new w3(f11, 0.0f, f12, 0.0f, true, androidx.compose.ui.platform.y1.b() ? new l(f11, f12) : androidx.compose.ui.platform.y1.a(), 10, null));
    }

    public static /* synthetic */ o4.m y(o4.m mVar, float f11, float f12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = l6.i.INSTANCE.c();
        }
        if ((i11 & 2) != 0) {
            f12 = l6.i.INSTANCE.c();
        }
        return x(mVar, f11, f12);
    }

    public static final o4.m z(o4.m mVar, e.c cVar, boolean z11) {
        e.Companion companion = o4.e.INSTANCE;
        return mVar.x((!kotlin.jvm.internal.s.e(cVar, companion.i()) || z11) ? (!kotlin.jvm.internal.s.e(cVar, companion.l()) || z11) ? f5.INSTANCE.d(cVar, z11) : f70864g : f70863f);
    }
}
