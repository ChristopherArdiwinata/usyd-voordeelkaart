package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import i70.g;
import i70.h;
import kotlin.AbstractC2444s1;
import kotlin.C2415l0;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import l30.z;
import l4.SnapshotStateList;
import l6.i;
import n2.a0;
import o4.m;
import r2.c;
import r2.j;
import r2.o;
import s4.u;
import t2.x3;
import u4.e;
import u4.k;
import v4.q3;
import v4.r1;
import v4.t1;
import v4.x0;
import y3.h0;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.g8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0093\u0001\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e2\u001e\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001a\u0010\u001bJå\u0001\u0010,\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e2\u001e\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u0010)\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010-JC\u00104\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010+\u001a\u00020*2\u0006\u0010.\u001a\u00020\u00102\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u00142\u0006\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u001eH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\fH\u0007¢\u0006\u0004\b6\u00107Js\u0010>\u001a\u00020\f2\b\b\u0002\u00108\u001a\u00020\u00142\b\b\u0002\u0010\"\u001a\u00020\u00142\b\b\u0002\u0010$\u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\u00142\b\b\u0002\u0010#\u001a\u00020\u00142\b\b\u0002\u00109\u001a\u00020\u00142\b\b\u0002\u0010:\u001a\u00020\u00142\b\b\u0002\u0010;\u001a\u00020\u00142\b\b\u0002\u0010<\u001a\u00020\u00142\b\b\u0002\u0010=\u001a\u00020\u0014H\u0007¢\u0006\u0004\b>\u0010?J?\u0010D\u001a\u00020\u00112\u0006\u0010A\u001a\u00020@2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010C\u001a\u00020BH\u0007¢\u0006\u0004\bD\u0010EJ\u0089\u0001\u0010F\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e2 \b\u0002\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u0006H\u0007¢\u0006\u0004\bF\u0010GJ)\u0010H\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010.\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0014¢\u0006\u0004\bH\u0010IR\u0017\u0010N\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010Q\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bO\u0010K\u001a\u0004\bP\u0010MR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010Y\u001a\u00020\f*\u00020V8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X¨\u0006Z"}, d2 = {"Lv3/g8;", "", "<init>", "()V", "Lv3/s8;", "sliderState", "Ll6/i;", "trackCornerSize", "Lo4/m;", "modifier", "", "enabled", "Lv3/x7;", "colors", "Lkotlin/Function2;", "Lx4/f;", "Lu4/e;", "Ll30/j0;", "drawStopIndicator", "Lkotlin/Function3;", "Lv4/r1;", "drawTick", "thumbTrackGapSize", "trackInsideCornerSize", "enableCornerShrinking", "isCentered", "k", "(Lv3/s8;FLo4/m;ZLv3/x7;Lz30/p;Lz30/q;FFZZLz3/q;II)V", "", "tickFractions", "", "activeRangeStart", "activeRangeEnd", "inactiveTrackColor", "activeTrackColor", "inactiveTickColor", "activeTickColor", "startThumbWidth", "startThumbHeight", "endThumbWidth", "endThumbHeight", "isRangeSlider", "Lp2/y1;", "orientation", "u", "(Lx4/f;[FFFJJJJFFFFFFFLz30/p;Lz30/q;ZZLp2/y1;Z)V", "offset", "Lu4/k;", "size", "color", "startCornerRadius", "endCornerRadius", "v", "(Lx4/f;Lp2/y1;JJJFF)V", "r", "(Lz3/q;I)Lv3/x7;", "thumbColor", "disabledThumbColor", "disabledActiveTrackColor", "disabledActiveTickColor", "disabledInactiveTrackColor", "disabledInactiveTickColor", "s", "(JJJJJJJJJJLz3/q;III)Lv3/x7;", "Lr2/m;", "interactionSource", "Ll6/l;", "thumbSize", "h", "(Lr2/m;Lo4/m;Lv3/x7;ZJLz3/q;II)V", "j", "(Lv3/s8;Lo4/m;ZLv3/x7;Lz30/p;Lz30/q;FFLz3/q;II)V", "t", "(Lx4/f;JFJ)V", "b", "F", "getTrackStopIndicatorSize-D9Ej5fM", "()F", "TrackStopIndicatorSize", "c", "x", "TickSize", "Lv4/q3;", "d", "Lv4/q3;", "trackPath", "Lv3/c1;", "w", "(Lv3/c1;)Lv3/x7;", "defaultSliderColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3314g8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3314g8 f78027a = new C3314g8();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float TrackStopIndicatorSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float TickSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final q3 trackPath;

    /* JADX INFO: renamed from: v3.g8$a */
    /* JADX INFO: compiled from: Slider.kt */
    @f(c = "androidx.compose.material3.SliderDefaults$Thumb$1$1", f = "Slider.kt", l = {1216}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r2.m f78032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<j> f78033c;

        /* JADX INFO: renamed from: v3.g8$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Slider.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1159a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<j> f78034a;

            C1159a(SnapshotStateList<j> snapshotStateList) {
                this.f78034a = snapshotStateList;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super j0> continuation) {
                if (jVar instanceof o.b) {
                    this.f78034a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f78034a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f78034a.remove(((o.a) jVar).getPress());
                } else if (jVar instanceof r2.b) {
                    this.f78034a.add(jVar);
                } else if (jVar instanceof c) {
                    this.f78034a.remove(((c) jVar).getStart());
                } else if (jVar instanceof r2.a) {
                    this.f78034a.remove(((r2.a) jVar).getStart());
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(r2.m mVar, SnapshotStateList<j> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f78032b = mVar;
            this.f78033c = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f78032b, this.f78033c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f78031a;
            if (i11 == 0) {
                v.b(obj);
                g<j> gVarC = this.f78032b.c();
                C1159a c1159a = new C1159a(this.f78033c);
                this.f78031a = 1;
                if (gVarC.collect(c1159a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.g8$b */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements q<x4.f, e, r1, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f78035a = new b();

        b() {
        }

        public final void a(x4.f fVar, long j11, long j12) {
            C3314g8 c3314g8 = C3314g8.f78027a;
            c3314g8.t(fVar, j11, c3314g8.x(), j12);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(x4.f fVar, e eVar, r1 r1Var) {
            a(fVar, eVar.getPackedValue(), r1Var.getValue());
            return j0.f45804a;
        }
    }

    static {
        h0 h0Var = h0.f89028a;
        TrackStopIndicatorSize = h0Var.o();
        TickSize = h0Var.o();
        trackPath = x0.a();
    }

    private C3314g8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(C3314g8 c3314g8, r2.m mVar, o4.m mVar2, C3564x7 c3564x7, boolean z11, long j11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c3314g8.h(mVar, mVar2, c3564x7, z11, j11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private final void k(final C3494s8 c3494s8, final float f11, final o4.m mVar, final boolean z11, final C3564x7 c3564x7, final p<? super x4.f, ? super e, j0> pVar, final q<? super x4.f, ? super e, ? super r1, j0> qVar, final float f12, final float f13, final boolean z12, final boolean z13, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        int i14;
        InterfaceC3901q interfaceC3901q2;
        o4.m mVarI;
        o4.m mVar2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(133396521);
        if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.G(c3494s8) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.c(f11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(mVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.X(c3564x7) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(pVar) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(qVar) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= interfaceC3901qJ.c(f12) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= interfaceC3901qJ.c(f13) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= interfaceC3901qJ.b(z12) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (interfaceC3901qJ.b(z13) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if (interfaceC3901qJ.q(((i13 & 306783379) == 306783378 && (i14 & 3) == 2) ? false : true, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(133396521, i13, i14, "androidx.compose.material3.SliderDefaults.TrackImpl (Slider.kt:1587)");
            }
            int i15 = i13;
            final long jD = c3564x7.d(z11, false);
            final long jD2 = c3564x7.d(z11, true);
            final long jC = c3564x7.c(z11, false);
            int i16 = i14;
            final long jC2 = c3564x7.c(z11, true);
            if (c3494s8.getOrientation() == EnumC2622y1.Vertical) {
                mVarI = x3.d(x3.w(mVar, C3434o8.A()), 0.0f, 1, null);
                if (c3494s8.getReverseVerticalDirection()) {
                    mVarI = u.a(mVarI, 1.0f, -1.0f);
                }
            } else {
                mVarI = x3.i(x3.h(mVar, 0.0f, 1, null), C3434o8.A());
            }
            m.Companion companion = o4.m.INSTANCE;
            int i17 = i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            boolean zG = (i17 == 32) | interfaceC3901qJ.G(c3494s8);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new q() { // from class: v3.d8
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C3314g8.l(f11, c3494s8, (InterfaceC2461x0) obj, (InterfaceC2451u0) obj2, (l6.c) obj3);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarX = mVarI.x(C2415l0.a(companion, (q) objE));
            boolean zG2 = (i17 == 32) | interfaceC3901qJ.G(c3494s8) | interfaceC3901qJ.e(jD) | interfaceC3901qJ.e(jD2) | interfaceC3901qJ.e(jC) | interfaceC3901qJ.e(jC2) | ((i15 & 29360128) == 8388608) | ((i15 & 234881024) == 67108864) | ((i15 & 458752) == 131072) | ((i15 & 3670016) == 1048576) | ((i15 & 1879048192) == 536870912) | ((i16 & 14) == 4);
            Object objE2 = interfaceC3901qJ.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                mVar2 = mVarX;
                l lVar = new l() { // from class: v3.e8
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3314g8.n(f11, c3494s8, jD, jD2, jC, jC2, f12, f13, pVar, qVar, z12, z13, (x4.f) obj);
                    }
                };
                interfaceC3901q2 = interfaceC3901qJ;
                interfaceC3901q2.w(lVar);
                objE2 = lVar;
            } else {
                mVar2 = mVarX;
                interfaceC3901q2 = interfaceC3901qJ;
            }
            a0.b(mVar2, (l) objE2, interfaceC3901q2, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.f8
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3314g8.o(this.f77869a, c3494s8, f11, mVar, z11, c3564x7, pVar, qVar, f12, f13, z12, z13, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2458w0 l(float f11, C3494s8 c3494s8, InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, l6.c cVar) {
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(cVar.getValue());
        return interfaceC2461x0.R0(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), r0.f(z.a(C3434o8.z(), Integer.valueOf(i.l(f11, i.INSTANCE.c()) ? c3494s8.getOrientation() == EnumC2622y1.Vertical ? abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() / 2 : abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() / 2 : interfaceC2461x0.O0(f11)))), new l() { // from class: v3.z7
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3314g8.m(abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(float f11, C3494s8 c3494s8, long j11, long j12, long j13, long j14, float f12, float f13, p pVar, q qVar, boolean z11, boolean z12, x4.f fVar) {
        float fO1;
        if (i.l(f11, i.INSTANCE.c())) {
            fO1 = (c3494s8.getOrientation() == EnumC2622y1.Vertical ? Float.intBitsToFloat((int) (fVar.a() >> 32)) : Float.intBitsToFloat((int) (fVar.a() & 4294967295L))) / 2;
        } else {
            fO1 = fVar.O1(f11);
        }
        f78027a.u(fVar, c3494s8.getTickFractions(), 0.0f, c3494s8.i(), j11, j12, j13, j14, fVar.I1(0), fVar.I1(0), fVar.I1(c3494s8.s()), fVar.I1(c3494s8.r()), f12, f13, fVar.J1(fO1), pVar, qVar, false, z11, c3494s8.getOrientation(), z12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(C3314g8 c3314g8, C3494s8 c3494s8, float f11, o4.m mVar, boolean z11, C3564x7 c3564x7, p pVar, q qVar, float f12, float f13, boolean z12, boolean z13, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c3314g8.k(c3494s8, f11, mVar, z11, c3564x7, pVar, qVar, f12, f13, z12, z13, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(C3564x7 c3564x7, boolean z11, x4.f fVar, e eVar) {
        C3314g8 c3314g8 = f78027a;
        long jD = c3564x7.d(z11, true);
        c3314g8.t(fVar, eVar.getPackedValue(), TrackStopIndicatorSize, jD);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(C3314g8 c3314g8, C3494s8 c3494s8, o4.m mVar, boolean z11, C3564x7 c3564x7, p pVar, q qVar, float f11, float f12, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c3314g8.j(c3494s8, mVar, z11, c3564x7, pVar, qVar, f11, f12, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void u(x4.f r34, float[] r35, float r36, float r37, long r38, long r40, long r42, long r44, float r46, float r47, float r48, float r49, float r50, float r51, float r52, z30.p<? super x4.f, ? super u4.e, l30.j0> r53, z30.q<? super x4.f, ? super u4.e, ? super v4.r1, l30.j0> r54, boolean r55, boolean r56, kotlin.EnumC2622y1 r57, boolean r58) {
        /*
            Method dump skipped, instruction units count: 1509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3314g8.u(x4.f, float[], float, float, long, long, long, long, float, float, float, float, float, float, float, z30.p, z30.q, boolean, boolean, p2.y1, boolean):void");
    }

    private final void v(x4.f fVar, EnumC2622y1 enumC2622y1, long j11, long j12, long j13, float f11, float f12) {
        u4.i iVarB;
        long jB = u4.a.b((((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
        long jB2 = u4.a.b((((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L));
        if (enumC2622y1 == EnumC2622y1.Vertical) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j12 >> 32));
            iVarB = u4.j.b(u4.h.c(j11, k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j12 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32))), jB, jB, jB2, jB2);
        } else {
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j12 >> 32));
            iVarB = u4.j.b(u4.h.c(j11, k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j12 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32))), jB, jB2, jB2, jB);
        }
        q3 q3Var = trackPath;
        q3.q(q3Var, iVarB, null, 2, null);
        x4.f.t2(fVar, q3Var, j13, 0.0f, null, null, 0, 60, null);
        q3Var.n();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(final r2.m r26, o4.m r27, kotlin.C3564x7 r28, boolean r29, long r30, kotlin.InterfaceC3901q r32, final int r33, final int r34) {
        /*
            Method dump skipped, instruction units count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3314g8.h(r2.m, o4.m, v3.x7, boolean, long, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(final kotlin.C3494s8 r22, o4.m r23, boolean r24, kotlin.C3564x7 r25, z30.p<? super x4.f, ? super u4.e, l30.j0> r26, z30.q<? super x4.f, ? super u4.e, ? super v4.r1, l30.j0> r27, float r28, float r29, kotlin.InterfaceC3901q r30, final int r31, final int r32) {
        /*
            Method dump skipped, instruction units count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3314g8.j(v3.s8, o4.m, boolean, v3.x7, z30.p, z30.q, float, float, z3.q, int, int):void");
    }

    public final C3564x7 r(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1376295968, i11, -1, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:1107)");
        }
        C3564x7 c3564x7W = w(C3294f3.f77854a.a(interfaceC3901q, 6));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3564x7W;
    }

    public final C3564x7 s(long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j21, InterfaceC3901q interfaceC3901q, int i11, int i12, int i13) {
        long j22;
        long j23;
        long jH = (i13 & 1) != 0 ? r1.INSTANCE.h() : j11;
        long jH2 = (i13 & 2) != 0 ? r1.INSTANCE.h() : j12;
        long jH3 = (i13 & 4) != 0 ? r1.INSTANCE.h() : j13;
        long jH4 = (i13 & 8) != 0 ? r1.INSTANCE.h() : j14;
        long jH5 = (i13 & 16) != 0 ? r1.INSTANCE.h() : j15;
        long jH6 = (i13 & 32) != 0 ? r1.INSTANCE.h() : j16;
        long jH7 = (i13 & 64) != 0 ? r1.INSTANCE.h() : j17;
        long jH8 = (i13 & 128) != 0 ? r1.INSTANCE.h() : j18;
        long j24 = jH;
        long jH9 = (i13 & 256) != 0 ? r1.INSTANCE.h() : j19;
        long jH10 = (i13 & 512) != 0 ? r1.INSTANCE.h() : j21;
        if (C3804c0.m()) {
            j22 = jH9;
            j23 = jH2;
            C3804c0.q(885588574, i11, i12, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:1149)");
        } else {
            j22 = jH9;
            j23 = jH2;
        }
        C3564x7 c3564x7A = w(C3294f3.f77854a.a(interfaceC3901q, 6)).a(j24, j23, jH3, jH4, jH5, jH6, jH7, jH8, j22, jH10);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3564x7A;
    }

    public final void t(x4.f fVar, long j11, float f11, long j12) {
        x4.f.Z0(fVar, j12, fVar.O1(f11) / 2.0f, j11, 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
    }

    public final C3564x7 w(ColorScheme colorScheme) {
        C3564x7 defaultSliderColorsCached = colorScheme.getDefaultSliderColorsCached();
        if (defaultSliderColorsCached != null) {
            return defaultSliderColorsCached;
        }
        h0 h0Var = h0.f89028a;
        C3564x7 c3564x7 = new C3564x7(C3292f1.h(colorScheme, h0Var.i()), C3292f1.h(colorScheme, h0Var.b()), C3292f1.h(colorScheme, h0Var.m()), C3292f1.h(colorScheme, h0Var.m()), C3292f1.h(colorScheme, h0Var.b()), t1.g(r1.n(C3292f1.h(colorScheme, h0Var.e()), h0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), r1.n(C3292f1.h(colorScheme, h0Var.c()), h0Var.d(), 0.0f, 0.0f, 0.0f, 14, null), r1.n(C3292f1.h(colorScheme, h0Var.g()), h0Var.h(), 0.0f, 0.0f, 0.0f, 14, null), r1.n(C3292f1.h(colorScheme, h0Var.g()), h0Var.h(), 0.0f, 0.0f, 0.0f, 14, null), r1.n(C3292f1.h(colorScheme, h0Var.c()), h0Var.d(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.n0(c3564x7);
        return c3564x7;
    }

    public final float x() {
        return TickSize;
    }
}
