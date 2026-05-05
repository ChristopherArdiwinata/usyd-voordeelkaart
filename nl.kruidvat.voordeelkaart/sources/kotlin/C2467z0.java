package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import kotlin.Metadata;
import l30.j0;
import l6.s;
import v4.d3;
import z30.l;

/* JADX INFO: renamed from: l5.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001:\u0004\u0011\u0010\u000f\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\rJ-\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\rJ-\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Ll5/z0;", "", "<init>", "()V", "Ll5/j0;", "modifier", "Ll5/w;", "intrinsicMeasureScope", "Ll5/v;", "intrinsicMeasurable", "", "h", "d", "(Ll5/j0;Ll5/w;Ll5/v;I)I", "w", "c", "b", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2467z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2467z0 f46173a = new C2467z0();

    /* JADX INFO: renamed from: l5.z0$a */
    /* JADX INFO: compiled from: LayoutModifier.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010&\u001a\u0004\u0018\u00010#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Ll5/z0$a;", "Ll5/u0;", "Ll5/v;", "measurable", "Ll5/z0$c;", "minMax", "Ll5/z0$d;", "widthHeight", "<init>", "(Ll5/v;Ll5/z0$c;Ll5/z0$d;)V", "Ll6/c;", "constraints", "Ll5/s1;", "n0", "(J)Ll5/s1;", "", OTUXParamsKeys.OT_UX_HEIGHT, "j0", "(I)I", "m0", OTUXParamsKeys.OT_UX_WIDTH, "W", "s", "a", "Ll5/v;", "getMeasurable", "()Ll5/v;", "b", "Ll5/z0$c;", "getMinMax", "()Ll5/z0$c;", "c", "Ll5/z0$d;", "getWidthHeight", "()Ll5/z0$d;", "", "e", "()Ljava/lang/Object;", "parentData", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a implements InterfaceC2451u0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC2454v measurable;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final c minMax;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final d widthHeight;

        public a(InterfaceC2454v interfaceC2454v, c cVar, d dVar) {
            this.measurable = interfaceC2454v;
            this.minMax = cVar;
            this.widthHeight = dVar;
        }

        @Override // kotlin.InterfaceC2454v
        public int W(int width) {
            return this.measurable.W(width);
        }

        @Override // kotlin.InterfaceC2454v
        public Object e() {
            return this.measurable.e();
        }

        @Override // kotlin.InterfaceC2454v
        public int j0(int height) {
            return this.measurable.j0(height);
        }

        @Override // kotlin.InterfaceC2454v
        public int m0(int height) {
            return this.measurable.m0(height);
        }

        @Override // kotlin.InterfaceC2451u0
        public AbstractC2444s1 n0(long constraints) {
            if (this.widthHeight == d.Width) {
                return new b(this.minMax == c.Max ? this.measurable.m0(l6.c.k(constraints)) : this.measurable.j0(l6.c.k(constraints)), l6.c.g(constraints) ? l6.c.k(constraints) : 32767);
            }
            return new b(l6.c.h(constraints) ? l6.c.l(constraints) : 32767, this.minMax == c.Max ? this.measurable.s(l6.c.l(constraints)) : this.measurable.W(l6.c.l(constraints)));
        }

        @Override // kotlin.InterfaceC2454v
        public int s(int width) {
            return this.measurable.s(width);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: l5.z0$c */
    /* JADX INFO: compiled from: LayoutModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Ll5/z0$c;", "", "<init>", "(Ljava/lang/String;I)V", "Min", "Max", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c Min = new c("Min", 0);
        public static final c Max = new c("Max", 1);

        static {
            c[] cVarArrA = a();
            $VALUES = cVarArrA;
            $ENTRIES = r30.b.a(cVarArrA);
        }

        private c(String str, int i11) {
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{Min, Max};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: l5.z0$d */
    /* JADX INFO: compiled from: LayoutModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Ll5/z0$d;", "", "<init>", "(Ljava/lang/String;I)V", "Width", "Height", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class d {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d Width = new d("Width", 0);
        public static final d Height = new d("Height", 1);

        static {
            d[] dVarArrA = a();
            $VALUES = dVarArrA;
            $ENTRIES = r30.b.a(dVarArrA);
        }

        private d(String str, int i11) {
        }

        private static final /* synthetic */ d[] a() {
            return new d[]{Width, Height};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    private C2467z0() {
    }

    public final int a(InterfaceC2407j0 modifier, InterfaceC2457w intrinsicMeasureScope, InterfaceC2454v intrinsicMeasurable, int w11) {
        return modifier.d(new C2466z(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new a(intrinsicMeasurable, c.Max, d.Height), l6.d.b(0, w11, 0, 0, 13, null)).getF51352b();
    }

    public final int b(InterfaceC2407j0 modifier, InterfaceC2457w intrinsicMeasureScope, InterfaceC2454v intrinsicMeasurable, int h11) {
        return modifier.d(new C2466z(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new a(intrinsicMeasurable, c.Max, d.Width), l6.d.b(0, 0, 0, h11, 7, null)).getF51351a();
    }

    public final int c(InterfaceC2407j0 modifier, InterfaceC2457w intrinsicMeasureScope, InterfaceC2454v intrinsicMeasurable, int w11) {
        return modifier.d(new C2466z(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new a(intrinsicMeasurable, c.Min, d.Height), l6.d.b(0, w11, 0, 0, 13, null)).getF51352b();
    }

    public final int d(InterfaceC2407j0 modifier, InterfaceC2457w intrinsicMeasureScope, InterfaceC2454v intrinsicMeasurable, int h11) {
        return modifier.d(new C2466z(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new a(intrinsicMeasurable, c.Min, d.Width), l6.d.b(0, 0, 0, h11, 7, null)).getF51351a();
    }

    /* JADX INFO: renamed from: l5.z0$b */
    /* JADX INFO: compiled from: LayoutModifier.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ5\u0010\u0013\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ll5/z0$b;", "Ll5/s1;", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(II)V", "Ll5/a;", "alignmentLine", i.f21752m, "(Ll5/a;)I", "Ll6/o;", "position", "", "zIndex", "Lkotlin/Function1;", "Lv4/d3;", "Ll30/j0;", "layerBlock", "c1", "(JFLz30/l;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b extends AbstractC2444s1 {
        public b(int i11, int i12) {
            d1(s.c((((long) i12) & 4294967295L) | (((long) i11) << 32)));
        }

        @Override // kotlin.InterfaceC2464y0
        public int P(AbstractC2370a alignmentLine) {
            return Integer.MIN_VALUE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // kotlin.AbstractC2444s1
        public void c1(long position, float zIndex, l<? super d3, j0> layerBlock) {
        }
    }
}
