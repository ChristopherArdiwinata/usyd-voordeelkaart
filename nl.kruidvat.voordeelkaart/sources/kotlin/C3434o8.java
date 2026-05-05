package kotlin;

import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f5.a;
import f5.c;
import f70.o0;
import h5.h0;
import h5.t0;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C2387e0;
import kotlin.C2416l1;
import kotlin.C2429o2;
import kotlin.C2517a3;
import kotlin.C2535e1;
import kotlin.C3434o8;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2626z1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.u;
import n2.r2;
import n2.w0;
import n5.g;
import o4.e;
import o4.m;
import r2.m;
import t2.x3;
import t2.y;
import u4.e;
import u5.g0;
import u5.i0;
import u5.w;
import w3.o;
import z30.l;
import z30.q;

/* JADX INFO: renamed from: v3.o8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0014\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u007f\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\b\b\u0003\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a«\u0001\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0003\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\tH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001ak\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aW\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001ag\u0010\"\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00072\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rH\u0002¢\u0006\u0004\b\"\u0010#\u001a/\u0010)\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u0000H\u0002¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010+\u001a\u00020%2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010,\u001a7\u00102\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u0000H\u0002¢\u0006\u0004\b2\u00103\u001a'\u00107\u001a\u00020\u00002\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u0000H\u0002¢\u0006\u0004\b7\u00108\u001a#\u00109\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b9\u0010:\u001a\u0013\u0010<\u001a\u00020;*\u00020\u0000H\u0002¢\u0006\u0004\b<\u0010=\u001a+\u0010>\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b>\u0010?\"\u001a\u0010D\u001a\u00020@8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010A\u001a\u0004\bB\u0010C\"\u001a\u0010F\u001a\u00020@8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u0010A\u001a\u0004\bE\u0010C\"\u0014\u0010H\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010A\"\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010K\"\u0014\u0010N\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010K\"\u0014\u0010P\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010A\"\u0014\u0010R\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010A\"\u001a\u0010W\u001a\u00020S8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010T\u001a\u0004\bU\u0010V¨\u0006X"}, d2 = {"", "value", "Lkotlin/Function1;", "Ll30/j0;", "onValueChange", "Lo4/m;", "modifier", "", "enabled", "Lf40/c;", "valueRange", "", "steps", "Lkotlin/Function0;", "onValueChangeFinished", "Lv3/x7;", "colors", "Lr2/m;", "interactionSource", "h", "(FLz30/l;Lo4/m;ZLf40/c;ILz30/a;Lv3/x7;Lr2/m;Lz3/q;II)V", "Lv3/s8;", "thumb", "track", "i", "(FLz30/l;Lo4/m;ZLz30/a;Lv3/x7;Lr2/m;ILz30/q;Lz30/q;Lf40/c;Lz3/q;III)V", "state", "j", "(Lv3/s8;Lo4/m;ZLv3/x7;Lr2/m;Lz30/q;Lz30/q;Lz3/q;II)V", "n", "(Lo4/m;Lv3/s8;ZLr2/m;Lz30/q;Lz30/q;Lz3/q;I)V", "reverseDirection", "onValueChangeState", "onValueChangeFinishedState", "C", "(Lo4/m;ZILf40/c;FZLz30/l;Lz30/a;)Lo4/m;", "current", "", "tickFractions", "minPx", "maxPx", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(F[FFF)F", "I", "(I)[F", "a1", "b1", "x1", "a2", "b2", "B", "(FFFFF)F", "a", "b", "pos", "x", "(FFF)F", m20.a.f49006c, "(Lo4/m;Lv3/s8;Z)Lo4/m;", "", "y", "(F)Ljava/lang/String;", "G", "(Lo4/m;Lv3/s8;Lr2/m;Z)Lo4/m;", "Ll6/i;", "F", "A", "()F", "TrackHeight", "getThumbWidth", "ThumbWidth", "c", "ThumbHeight", "Ll6/l;", "d", "J", "ThumbSize", "e", "VerticalThumbSize", "f", "ThumbTrackGapSize", "g", "TrackInsideCornerSize", "Ll5/o2;", "Ll5/o2;", "z", "()Ll5/o2;", "CornerSizeAlignmentLine", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3434o8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f78882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f78883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f78884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f78885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f78886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f78887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f78888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final C2429o2 f78889h;

    /* JADX INFO: renamed from: v3.o8$a */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends p implements z30.p<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f78890b = new a();

        a() {
            super(2, b40.a.class, "min", "min(II)I", 1);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            return m(num.intValue(), num2.intValue());
        }

        public final Integer m(int i11, int i12) {
            return Integer.valueOf(Math.min(i11, i12));
        }
    }

    /* JADX INFO: renamed from: v3.o8$b */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements q<C3494s8, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f78891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3564x7 f78892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f78893c;

        b(m mVar, C3564x7 c3564x7, boolean z11) {
            this.f78891a = mVar;
            this.f78892b = c3564x7;
            this.f78893c = z11;
        }

        public final void a(C3494s8 c3494s8, InterfaceC3901q interfaceC3901q, int i11) {
            if (C3804c0.m()) {
                C3804c0.q(-2100927368, i11, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:362)");
            }
            C3314g8.f78027a.h(this.f78891a, null, this.f78892b, this.f78893c, 0L, interfaceC3901q, 196608, 18);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(C3494s8 c3494s8, InterfaceC3901q interfaceC3901q, Integer num) {
            a(c3494s8, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.o8$c */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements q<C3494s8, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f78894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3564x7 f78895b;

        c(boolean z11, C3564x7 c3564x7) {
            this.f78894a = z11;
            this.f78895b = c3564x7;
        }

        public final void a(C3494s8 c3494s8, InterfaceC3901q interfaceC3901q, int i11) {
            if (C3804c0.m()) {
                C3804c0.q(-81224541, i11, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:369)");
            }
            C3314g8.f78027a.j(c3494s8, null, this.f78894a, this.f78895b, null, null, 0.0f, 0.0f, interfaceC3901q, (i11 & 14) | 100663296, 242);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(C3494s8 c3494s8, InterfaceC3901q interfaceC3901q, Integer num) {
            a(c3494s8, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.o8$d */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements q<C3494s8, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f78896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3564x7 f78897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f78898c;

        d(m mVar, C3564x7 c3564x7, boolean z11) {
            this.f78896a = mVar;
            this.f78897b = c3564x7;
            this.f78898c = z11;
        }

        public final void a(C3494s8 c3494s8, InterfaceC3901q interfaceC3901q, int i11) {
            if (C3804c0.m()) {
                C3804c0.q(308249025, i11, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:202)");
            }
            C3314g8.f78027a.h(this.f78896a, null, this.f78897b, this.f78898c, 0L, interfaceC3901q, 196608, 18);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(C3494s8 c3494s8, InterfaceC3901q interfaceC3901q, Integer num) {
            a(c3494s8, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.o8$e */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements q<C3494s8, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f78899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3564x7 f78900b;

        e(boolean z11, C3564x7 c3564x7) {
            this.f78899a = z11;
            this.f78900b = c3564x7;
        }

        public final void a(C3494s8 c3494s8, InterfaceC3901q interfaceC3901q, int i11) {
            if (C3804c0.m()) {
                C3804c0.q(-1843234110, i11, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:209)");
            }
            C3314g8.f78027a.j(c3494s8, null, this.f78899a, this.f78900b, null, null, 0.0f, 0.0f, interfaceC3901q, (i11 & 14) | 100663296, 242);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(C3494s8 c3494s8, InterfaceC3901q interfaceC3901q, Integer num) {
            a(c3494s8, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.o8$f */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements q<C3494s8, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f78901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3564x7 f78902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f78903c;

        f(m mVar, C3564x7 c3564x7, boolean z11) {
            this.f78901a = mVar;
            this.f78902b = c3564x7;
            this.f78903c = z11;
        }

        public final void a(C3494s8 c3494s8, InterfaceC3901q interfaceC3901q, int i11) {
            if (C3804c0.m()) {
                C3804c0.q(-1689130945, i11, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:282)");
            }
            C3314g8.f78027a.h(this.f78901a, null, this.f78902b, this.f78903c, 0L, interfaceC3901q, 196608, 18);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(C3494s8 c3494s8, InterfaceC3901q interfaceC3901q, Integer num) {
            a(c3494s8, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.o8$g */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements q<C3494s8, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f78904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3564x7 f78905b;

        g(boolean z11, C3564x7 c3564x7) {
            this.f78904a = z11;
            this.f78905b = c3564x7;
        }

        public final void a(C3494s8 c3494s8, InterfaceC3901q interfaceC3901q, int i11) {
            if (C3804c0.m()) {
                C3804c0.q(-294493388, i11, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:289)");
            }
            C3314g8.f78027a.j(c3494s8, null, this.f78904a, this.f78905b, null, null, 0.0f, 0.0f, interfaceC3901q, (i11 & 14) | 100663296, 242);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(C3494s8 c3494s8, InterfaceC3901q interfaceC3901q, Integer num) {
            a(c3494s8, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.o8$h */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3494s8 f78906a;

        h(C3494s8 c3494s8) {
            this.f78906a = c3494s8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(AbstractC2444s1 abstractC2444s1, int i11, int i12, AbstractC2444s1 abstractC2444s12, int i13, l0 l0Var, AbstractC2444s1.a aVar) {
            AbstractC2444s1.a.M(aVar, abstractC2444s1, i11, i12, 0.0f, 4, null);
            AbstractC2444s1.a.M(aVar, abstractC2444s12, i13, l0Var.f45121a, 0.0f, 4, null);
            return j0.f45804a;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            int iMax;
            int iMax2;
            int i11;
            int i12;
            int iE;
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                InterfaceC2451u0 interfaceC2451u0 = list.get(i13);
                if (C2387e0.a(interfaceC2451u0) == EnumC3578y7.THUMB) {
                    long j12 = j11;
                    final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j12);
                    int size2 = list.size();
                    int i14 = 0;
                    while (i14 < size2) {
                        InterfaceC2451u0 interfaceC2451u02 = list.get(i14);
                        if (C2387e0.a(interfaceC2451u02) == EnumC3578y7.TRACK) {
                            EnumC2622y1 enumC2622y1M = this.f78906a.m();
                            EnumC2622y1 enumC2622y1 = EnumC2622y1.Vertical;
                            final AbstractC2444s1 abstractC2444s1N02 = enumC2622y1M == enumC2622y1 ? interfaceC2451u02.n0(l6.c.d(l6.d.j(j12, 0, -abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 1, null), 0, 0, 0, 0, 14, null)) : interfaceC2451u02.n0(l6.c.d(l6.d.j(j11, -abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), 0, 2, null), 0, 0, 0, 0, 11, null));
                            final l0 l0Var = new l0();
                            float fI = this.f78906a.i();
                            boolean z11 = s.a(fI, n.k0(this.f78906a.t())) || s.a(fI, n.N0(this.f78906a.t()));
                            int iP = abstractC2444s1N02.P(C3434o8.z());
                            int i15 = iP != Integer.MIN_VALUE ? iP : 0;
                            if (this.f78906a.m() == enumC2622y1) {
                                iMax = Math.max(abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                                iMax2 = abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                                i11 = (iMax - abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2;
                                i12 = abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() / 2;
                                iE = (iMax - abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2;
                                l0Var.f45121a = (this.f78906a.q() <= 0 || z11) ? b40.a.e(abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() * fI) : b40.a.e((abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() - (i15 * 2)) * fI) + i15;
                                if (this.f78906a.p()) {
                                    l0Var.f45121a = abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() - l0Var.f45121a;
                                }
                            } else {
                                iMax = abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                                iMax2 = Math.max(abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                                i11 = abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() / 2;
                                i12 = (iMax2 - abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2;
                                iE = (this.f78906a.q() <= 0 || z11) ? b40.a.e(abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() * fI) : b40.a.e((abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() - (i15 * 2)) * fI) + i15;
                                l0Var.f45121a = (iMax2 - abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2;
                            }
                            int i16 = iMax;
                            final int i17 = iE;
                            final int i18 = i12;
                            final int i19 = i11;
                            this.f78906a.Q(i16, iMax2);
                            return InterfaceC2461x0.U1(interfaceC2461x0, i16, iMax2, null, new l() { // from class: v3.p8
                                @Override // z30.l
                                public final Object invoke(Object obj) {
                                    return C3434o8.h.c(abstractC2444s1N02, i19, i18, abstractC2444s1N0, i17, l0Var, (AbstractC2444s1.a) obj);
                                }
                            }, 4, null);
                        }
                        i14++;
                        j12 = j11;
                    }
                    n6.b.f("Collection contains no element matching the predicate.");
                    throw new KotlinNothingValueException();
                }
            }
            n6.b.f("Collection contains no element matching the predicate.");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: v3.o8$i */
    /* JADX INFO: compiled from: Slider.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.SliderKt$SliderImpl$drag$1$1", f = "Slider.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "", "it", "Ll30/j0;", "<anonymous>", "(Lf70/o0;F)V"}, k = 3, mv = {2, 0, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements q<o0, Float, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3494s8 f78908b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(C3494s8 c3494s8, Continuation<? super i> continuation) {
            super(3, continuation);
            this.f78908b = c3494s8;
        }

        public final Object c(o0 o0Var, float f11, Continuation<? super j0> continuation) {
            return new i(this.f78908b, continuation).invokeSuspend(j0.f45804a);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Float f11, Continuation<? super j0> continuation) {
            return c(o0Var, f11.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f78907a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f78908b.j().invoke();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.o8$j */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j implements l<f5.b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f78909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<Float, j0> f78910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f40.c<Float> f78911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f78912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f78913e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f78914f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f78915g;

        /* JADX WARN: Multi-variable type inference failed */
        j(boolean z11, l<? super Float, j0> lVar, f40.c<Float> cVar, int i11, boolean z12, float f11, z30.a<j0> aVar) {
            this.f78909a = z11;
            this.f78910b = lVar;
            this.f78911c = cVar;
            this.f78912d = i11;
            this.f78913e = z12;
            this.f78914f = f11;
            this.f78915g = aVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Boolean a(KeyEvent keyEvent) {
            if (!this.f78909a) {
                return Boolean.FALSE;
            }
            if (this.f78910b == null) {
                return Boolean.FALSE;
            }
            int iB = f5.d.b(keyEvent);
            c.Companion companion = f5.c.INSTANCE;
            boolean z11 = false;
            if (f5.c.e(iB, companion.a())) {
                float fAbs = Math.abs(this.f78911c.d().floatValue() - this.f78911c.getStart().floatValue());
                int i11 = this.f78912d;
                float f11 = fAbs / (i11 > 0 ? i11 + 1 : 100);
                int i12 = this.f78913e ? -1 : 1;
                long jA = f5.d.a(keyEvent);
                a.Companion companion2 = f5.a.INSTANCE;
                if (f5.a.G(jA, companion2.m())) {
                    this.f78910b.invoke((Float) f40.k.r(Float.valueOf(this.f78914f + (i12 * f11)), this.f78911c));
                } else if (f5.a.G(jA, companion2.j())) {
                    this.f78910b.invoke((Float) f40.k.r(Float.valueOf(this.f78914f - (i12 * f11)), this.f78911c));
                } else if (f5.a.G(jA, companion2.l())) {
                    this.f78910b.invoke((Float) f40.k.r(Float.valueOf(this.f78914f + (i12 * f11)), this.f78911c));
                } else if (f5.a.G(jA, companion2.k())) {
                    this.f78910b.invoke((Float) f40.k.r(Float.valueOf(this.f78914f - (i12 * f11)), this.f78911c));
                } else if (f5.a.G(jA, companion2.s())) {
                    this.f78910b.invoke(this.f78911c.getStart());
                } else if (f5.a.G(jA, companion2.r())) {
                    this.f78910b.invoke(this.f78911c.d());
                } else if (f5.a.G(jA, companion2.x())) {
                    this.f78910b.invoke((Float) f40.k.r(Float.valueOf(this.f78914f - (f40.k.n(r1 / 10, 1, 10) * f11)), this.f78911c));
                } else if (f5.a.G(jA, companion2.w())) {
                    this.f78910b.invoke((Float) f40.k.r(Float.valueOf(this.f78914f + (f40.k.n(r1 / 10, 1, 10) * f11)), this.f78911c));
                }
                z11 = true;
            } else if (f5.c.e(iB, companion.b())) {
                long jA2 = f5.d.a(keyEvent);
                a.Companion companion3 = f5.a.INSTANCE;
                if (f5.a.G(jA2, companion3.m()) || f5.a.G(jA2, companion3.j()) || f5.a.G(jA2, companion3.l()) || f5.a.G(jA2, companion3.k()) || f5.a.G(jA2, companion3.s()) || f5.a.G(jA2, companion3.r()) || f5.a.G(jA2, companion3.x()) || f5.a.G(jA2, companion3.w())) {
                    z30.a<j0> aVar = this.f78915g;
                    if (aVar != null) {
                        aVar.invoke();
                    }
                    z11 = true;
                }
            }
            return Boolean.valueOf(z11);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Boolean invoke(f5.b bVar) {
            return a(bVar.getNativeKeyEvent());
        }
    }

    /* JADX INFO: renamed from: v3.o8$k */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3494s8 f78916a;

        /* JADX INFO: renamed from: v3.o8$k$a */
        /* JADX INFO: compiled from: Slider.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.SliderKt$sliderTapModifier$1$1", f = "Slider.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lp2/z1;", "Lu4/e;", "it", "Ll30/j0;", "<anonymous>", "(Lp2/z1;Lu4/e;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements q<InterfaceC2626z1, u4.e, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f78917a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ long f78918b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ C3494s8 f78919c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C3494s8 c3494s8, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f78919c = c3494s8;
            }

            public final Object c(InterfaceC2626z1 interfaceC2626z1, long j11, Continuation<? super j0> continuation) {
                a aVar = new a(this.f78919c, continuation);
                aVar.f78918b = j11;
                return aVar.invokeSuspend(j0.f45804a);
            }

            @Override // z30.q
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC2626z1 interfaceC2626z1, u4.e eVar, Continuation<? super j0> continuation) {
                return c(interfaceC2626z1, eVar.getPackedValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f78917a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                this.f78919c.B(this.f78918b);
                return j0.f45804a;
            }
        }

        k(C3494s8 c3494s8) {
            this.f78916a = c3494s8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 b(C3494s8 c3494s8, u4.e eVar) {
            c3494s8.g(0.0f);
            c3494s8.j().invoke();
            return j0.f45804a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            a aVar = new a(this.f78916a, null);
            final C3494s8 c3494s8 = this.f78916a;
            Object objK = C2517a3.k(h0Var, null, null, aVar, new l() { // from class: v3.q8
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3434o8.k.b(c3494s8, (e) obj);
                }
            }, continuation, 3, null);
            return objK == q30.b.f() ? objK : j0.f45804a;
        }
    }

    static {
        y3.h0 h0Var = y3.h0.f89028a;
        f78882a = h0Var.n();
        float fL = h0Var.l();
        f78883b = fL;
        float fJ = h0Var.j();
        f78884c = fJ;
        f78885d = l6.j.a(fL, fJ);
        f78886e = l6.j.a(fJ, fL);
        f78887f = h0Var.a();
        f78888g = l6.i.j(2);
        f78889h = new C2429o2(a.f78890b);
    }

    public static final float A() {
        return f78882a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float B(float f11, float f12, float f13, float f14, float f15) {
        return n6.c.b(f14, f15, x(f11, f12, f13));
    }

    private static final o4.m C(o4.m mVar, boolean z11, int i11, f40.c<Float> cVar, float f11, boolean z12, l<? super Float, j0> lVar, z30.a<j0> aVar) {
        if (i11 >= 0) {
            return f5.f.a(mVar, new j(z11, lVar, cVar, i11, z12, f11, aVar));
        }
        throw new IllegalArgumentException("steps should be >= 0");
    }

    private static final o4.m D(o4.m mVar, final C3494s8 c3494s8, final boolean z11) {
        return r2.d(w.d(mVar, false, new l() { // from class: v3.j8
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3434o8.E(z11, c3494s8, (i0) obj);
            }
        }, 1, null).x(c3494s8.m() == EnumC2622y1.Vertical ? o.n() : o.m()), c3494s8.w(), f40.k.c(c3494s8.x().getStart().floatValue(), c3494s8.x().d().floatValue()), c3494s8.q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(boolean z11, final C3494s8 c3494s8, i0 i0Var) {
        if (!z11) {
            g0.i(i0Var);
        }
        g0.v0(i0Var, y(c3494s8.w()));
        g0.n0(i0Var, null, new l() { // from class: v3.k8
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C3434o8.F(c3494s8, ((Float) obj).floatValue()));
            }
        }, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F(C3494s8 c3494s8, float f11) {
        int iQ;
        float fM = f40.k.m(f11, c3494s8.x().getStart().floatValue(), c3494s8.x().d().floatValue());
        if (c3494s8.q() > 0 && (iQ = c3494s8.q() + 1) >= 0) {
            float fAbs = fM;
            float f12 = fAbs;
            int i11 = 0;
            while (true) {
                float fB = n6.c.b(c3494s8.x().getStart().floatValue(), c3494s8.x().d().floatValue(), i11 / (c3494s8.q() + 1));
                float f13 = fB - fM;
                if (Math.abs(f13) <= fAbs) {
                    fAbs = Math.abs(f13);
                    f12 = fB;
                }
                if (i11 == iQ) {
                    break;
                }
                i11++;
            }
            fM = f12;
        }
        if (fM == c3494s8.w()) {
            return false;
        }
        if (fM != c3494s8.w()) {
            if (c3494s8.k() != null) {
                l<Float, j0> lVarK = c3494s8.k();
                if (lVarK != null) {
                    lVarK.invoke(Float.valueOf(fM));
                }
            } else {
                c3494s8.O(fM);
            }
        }
        z30.a<j0> aVarL = c3494s8.l();
        if (aVarL != null) {
            aVarL.invoke();
        }
        return true;
    }

    private static final o4.m G(o4.m mVar, C3494s8 c3494s8, m mVar2, boolean z11) {
        return z11 ? t0.d(mVar, c3494s8, mVar2, new k(c3494s8)) : mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float H(float f11, float[] fArr, float f12, float f13) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f14 = fArr[0];
            int iO0 = n.o0(fArr);
            if (iO0 == 0) {
                fValueOf = Float.valueOf(f14);
            } else {
                float fAbs = Math.abs(n6.c.b(f12, f13, f14) - f11);
                int i11 = 1;
                if (1 <= iO0) {
                    while (true) {
                        float f15 = fArr[i11];
                        float fAbs2 = Math.abs(n6.c.b(f12, f13, f15) - f11);
                        if (Float.compare(fAbs, fAbs2) > 0) {
                            f14 = f15;
                            fAbs = fAbs2;
                        }
                        if (i11 == iO0) {
                            break;
                        }
                        i11++;
                    }
                }
                fValueOf = Float.valueOf(f14);
            }
        }
        return fValueOf != null ? n6.c.b(f12, f13, fValueOf.floatValue()) : f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float[] I(int i11) {
        if (i11 == 0) {
            return new float[0];
        }
        int i12 = i11 + 2;
        float[] fArr = new float[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            fArr[i13] = i13 / (i11 + 1);
        }
        return fArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(final float r27, final z30.l<? super java.lang.Float, l30.j0> r28, o4.m r29, boolean r30, f40.c<java.lang.Float> r31, int r32, z30.a<l30.j0> r33, kotlin.C3564x7 r34, r2.m r35, kotlin.InterfaceC3901q r36, final int r37, final int r38) {
        /*
            Method dump skipped, instruction units count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3434o8.h(float, z30.l, o4.m, boolean, f40.c, int, z30.a, v3.x7, r2.m, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(final float r26, final z30.l<? super java.lang.Float, l30.j0> r27, o4.m r28, boolean r29, z30.a<l30.j0> r30, kotlin.C3564x7 r31, r2.m r32, int r33, z30.q<? super kotlin.C3494s8, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r34, z30.q<? super kotlin.C3494s8, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r35, f40.c<java.lang.Float> r36, kotlin.InterfaceC3901q r37, final int r38, final int r39, final int r40) {
        /*
            Method dump skipped, instruction units count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3434o8.i(float, z30.l, o4.m, boolean, z30.a, v3.x7, r2.m, int, z30.q, z30.q, f40.c, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(final kotlin.C3494s8 r17, o4.m r18, boolean r19, kotlin.C3564x7 r20, r2.m r21, z30.q<? super kotlin.C3494s8, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r22, z30.q<? super kotlin.C3494s8, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r23, kotlin.InterfaceC3901q r24, final int r25, final int r26) {
        /*
            Method dump skipped, instruction units count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3434o8.j(v3.s8, o4.m, boolean, v3.x7, r2.m, z30.q, z30.q, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(float f11, l lVar, o4.m mVar, boolean z11, f40.c cVar, int i11, z30.a aVar, C3564x7 c3564x7, m mVar2, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        h(f11, lVar, mVar, z11, cVar, i11, aVar, c3564x7, mVar2, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(float f11, l lVar, o4.m mVar, boolean z11, z30.a aVar, C3564x7 c3564x7, m mVar2, int i11, q qVar, q qVar2, f40.c cVar, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        i(f11, lVar, mVar, z11, aVar, c3564x7, mVar2, i11, qVar, qVar2, cVar, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), i14);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(C3494s8 c3494s8, o4.m mVar, boolean z11, C3564x7 c3564x7, m mVar2, q qVar, q qVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        j(c3494s8, mVar, z11, c3564x7, mVar2, qVar, qVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void n(final o4.m mVar, C3494s8 c3494s8, final boolean z11, m mVar2, final q<? super C3494s8, ? super InterfaceC3901q, ? super Integer, j0> qVar, q<? super C3494s8, ? super InterfaceC3901q, ? super Integer, j0> qVar2, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        final C3494s8 c3494s82;
        m mVar3;
        q<? super C3494s8, ? super InterfaceC3901q, ? super Integer, j0> qVar3 = qVar2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(898172835);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(c3494s8) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.X(mVar2) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(qVar) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(qVar3) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((74899 & i12) != 74898, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(898172835, i12, -1, "androidx.compose.material3.SliderImpl (Slider.kt:750)");
            }
            c3494s8.J(interfaceC3901qJ.Q(c1.n()) == u.Rtl);
            boolean z12 = (c3494s8.m() == EnumC2622y1.Horizontal && c3494s8.A()) || (c3494s8.m() == EnumC2622y1.Vertical && c3494s8.p());
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarG = G(companion, c3494s8, mVar2, z11);
            int i13 = i12;
            EnumC2622y1 enumC2622y1M = c3494s8.m();
            boolean z13 = z12;
            boolean z14 = c3494s8.z();
            boolean zG = interfaceC3901qJ.G(c3494s8);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new i(c3494s8, null);
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarG2 = C2535e1.g(companion, c3494s8, enumC2622y1M, z11, mVar2, z14, null, (q) objE, z13, 32, null);
            mVar3 = mVar2;
            c3494s82 = c3494s8;
            EnumC2622y1 enumC2622y1M2 = c3494s82.m();
            EnumC2622y1 enumC2622y1 = EnumC2622y1.Vertical;
            o4.m mVarA = enumC2622y1M2 == enumC2622y1 ? x3.A(C2387e0.b(companion, EnumC3578y7.THUMB), null, false, 3, null) : x3.E(C2387e0.b(companion, EnumC3578y7.THUMB), null, false, 3, null);
            o4.m mVarX = C(w0.a(D(x3.p(C3279e3.h(mVar), c3494s82.m() == enumC2622y1 ? f78882a : f78883b, c3494s82.m() == enumC2622y1 ? f78883b : f78882a, 0.0f, 0.0f, 12, null), c3494s82, z11), z11, mVar3), z11, c3494s82.q(), c3494s82.x(), c3494s82.w(), z13, c3494s82.k(), c3494s82.l()).x(mVarG).x(mVarG2);
            boolean zG2 = interfaceC3901qJ.G(c3494s82);
            Object objE2 = interfaceC3901qJ.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new h(c3494s82);
                interfaceC3901qJ.w(objE2);
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE2;
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarX);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            z30.p<n5.g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            boolean zG3 = interfaceC3901qJ.G(c3494s82);
            Object objE3 = interfaceC3901qJ.E();
            if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new l() { // from class: v3.h8
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3434o8.o(c3494s82, (l6.s) obj);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            o4.m mVarA2 = C2416l1.a(mVarA, (l) objE3);
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion3.o(), false);
            int iA2 = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarA2);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            z30.p<n5.g, Integer, j0> pVarC2 = companion2.c();
            if (interfaceC3901qC2.getInserting() || !s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                interfaceC3901qC2.w(Integer.valueOf(iA2));
                interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
            }
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            y yVar = y.f70889a;
            int i14 = (i13 >> 3) & 14;
            qVar.invoke(c3494s82, interfaceC3901qJ, Integer.valueOf(((i13 >> 9) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | i14));
            interfaceC3901qJ.y();
            o4.m mVarB = C2387e0.b(companion, EnumC3578y7.TRACK);
            InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion3.o(), false);
            int iA3 = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarB);
            z30.a<n5.g> aVarB3 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB3);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0I2, companion2.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
            z30.p<n5.g, Integer, j0> pVarC3 = companion2.c();
            if (interfaceC3901qC3.getInserting() || !s.e(interfaceC3901qC3.E(), Integer.valueOf(iA3))) {
                interfaceC3901qC3.w(Integer.valueOf(iA3));
                interfaceC3901qC3.f(Integer.valueOf(iA3), pVarC3);
            }
            C3970z5.i(interfaceC3901qC3, mVarE3, companion2.e());
            qVar3 = qVar2;
            qVar3.invoke(c3494s82, interfaceC3901qJ, Integer.valueOf(i14 | ((i13 >> 12) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle)));
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            c3494s82 = c3494s8;
            mVar3 = mVar2;
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            final C3494s8 c3494s83 = c3494s82;
            final r2.m mVar4 = mVar3;
            final q<? super C3494s8, ? super InterfaceC3901q, ? super Integer, j0> qVar4 = qVar3;
            interfaceC3878m4M.a(new z30.p() { // from class: v3.i8
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3434o8.p(mVar, c3494s83, z11, mVar4, qVar, qVar4, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(C3494s8 c3494s8, l6.s sVar) {
        c3494s8.L((int) (sVar.getPackedValue() >> 32));
        c3494s8.K((int) (sVar.getPackedValue() & 4294967295L));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(o4.m mVar, C3494s8 c3494s8, boolean z11, r2.m mVar2, q qVar, q qVar2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        n(mVar, c3494s8, z11, mVar2, qVar, qVar2, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float x(float f11, float f12, float f13) {
        float f14 = f12 - f11;
        return f40.k.m(f14 == 0.0f ? 0.0f : (f13 - f11) / f14, 0.0f, 1.0f);
    }

    private static final String y(float f11) {
        return String.valueOf(b40.a.e(f11 * 100) / 100.0f);
    }

    public static final C2429o2 z() {
        return f78889h;
    }
}
