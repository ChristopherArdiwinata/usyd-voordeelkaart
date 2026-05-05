package kotlin;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import h5.h0;
import h5.t0;
import i2.o;
import kotlin.C2517a3;
import kotlin.C3430o4;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import l30.j0;
import l30.v;
import l30.z;
import n2.a0;
import n2.f0;
import n5.g;
import o4.m;
import t2.i0;
import t2.o4;
import t2.s;
import t2.s4;
import t2.x;
import t2.x3;
import t2.x4;
import t2.y;
import u4.e;
import u5.g0;
import u5.w;
import v4.c3;
import v4.d3;
import v4.e4;
import v4.n4;
import w3.b2;
import w3.c2;
import w3.t;
import w3.w0;
import w3.x0;
import x4.f;
import y3.u;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.o4, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ModalBottomSheet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a·\u0001\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\r2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a×\u0001\u0010%\u001a\u00020\u0001*\u00020\u001c2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0017H\u0001¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010)\u001a\u00020\u001e*\u00020'2\u0006\u0010(\u001a\u00020\u001eH\u0002¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010+\u001a\u00020\u001e*\u00020'2\u0006\u0010(\u001a\u00020\u001eH\u0002¢\u0006\u0004\b+\u0010*\u001a/\u0010/\u001a\u00020\u00052\b\b\u0002\u0010,\u001a\u00020\t2\u0014\b\u0002\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\t0\u0017H\u0007¢\u0006\u0004\b/\u00100\u001a5\u00104\u001a\u00020\u00012\u0006\u00101\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\tH\u0003¢\u0006\u0004\b4\u00105\"\u0014\u00108\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107\"\u0014\u0010:\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00107\"\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@²\u0006\f\u0010?\u001a\u00020\u001e8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "Ll30/j0;", "onDismissRequest", "Lo4/m;", "modifier", "Lv3/s7;", "sheetState", "Ll6/i;", "sheetMaxWidth", "", "sheetGesturesEnabled", "Lv4/e4;", "shape", "Lv4/r1;", "containerColor", "contentColor", "tonalElevation", "scrimColor", "dragHandle", "Lt2/o4;", "contentWindowInsets", "Lv3/x4;", "properties", "Lkotlin/Function1;", "Lt2/i0;", "content", "s", "(Lz30/a;Lo4/m;Lv3/s7;FZLv4/e4;JJFJLz30/p;Lz30/p;Lv3/x4;Lz30/q;Lz3/q;III)V", "Lt2/x;", "Li2/b;", "", "Li2/o;", "predictiveBackProgress", "Lf70/o0;", "scope", "animateToDismiss", "settleToDismiss", "t", "(Lt2/x;Li2/b;Lf70/o0;Lz30/a;Lz30/l;Lo4/m;Lv3/s7;FZLv4/e4;JJFLz30/p;Lz30/p;Lz30/q;Lz3/q;III)V", "Lv4/d3;", "progress", "R", "(Lv4/d3;F)F", m20.a.f49005b, "skipPartiallyExpanded", "Lv3/u7;", "confirmValueChange", "T", "(ZLz30/l;Lz3/q;II)Lv3/s7;", "color", "visible", "dismissEnabled", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(JLz30/a;ZZLz3/q;I)V", "a", "F", "PredictiveBackMaxScaleXDistance", "b", "PredictiveBackMaxScaleYDistance", "Lv4/m4;", "c", "J", "PredictiveBackChildTransformOrigin", "alpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3430o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f78808a = l6.i.j(48);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f78809b = l6.i.j(24);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f78810c = n4.a(0.5f, 0.0f);

    /* JADX INFO: renamed from: v3.o4$a */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements p<InterfaceC3901q, Integer, o4> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f78811a = new a();

        a() {
        }

        public final o4 a(InterfaceC3901q interfaceC3901q, int i11) {
            interfaceC3901q.Y(-511854661);
            if (C3804c0.m()) {
                C3804c0.q(-511854661, i11, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:134)");
            }
            o4 o4VarM = C3381l0.f78528a.m(interfaceC3901q, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return o4VarM;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ o4 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            return a(interfaceC3901q, num.intValue());
        }
    }

    /* JADX INFO: renamed from: v3.o4$b */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$1", f = "ModalBottomSheet.kt", l = {178}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2.b<Float, o> f78813b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i2.b<Float, o> bVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f78813b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f78813b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f78812a;
            if (i11 == 0) {
                v.b(obj);
                i2.b<Float, o> bVar = this.f78813b;
                Float fC = kotlin.coroutines.jvm.internal.b.c(0.0f);
                this.f78812a = 1;
                if (i2.b.h(bVar, fC, null, null, null, this, 14, null) == objF) {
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

    /* JADX INFO: renamed from: v3.o4$c */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$2", f = "ModalBottomSheet.kt", l = {179}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f78815b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C3493s7 c3493s7, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f78815b = c3493s7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f78815b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f78814a;
            if (i11 == 0) {
                v.b(obj);
                C3493s7 c3493s7 = this.f78815b;
                this.f78814a = 1;
                if (c3493s7.q(this) == objF) {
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

    /* JADX INFO: renamed from: v3.o4$d */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$3", f = "ModalBottomSheet.kt", l = {181}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f78817b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C3493s7 c3493s7, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f78817b = c3493s7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f78817b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f78816a;
            if (i11 == 0) {
                v.b(obj);
                C3493s7 c3493s7 = this.f78817b;
                this.f78816a = 1;
                if (c3493s7.o(this) == objF) {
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

    /* JADX INFO: renamed from: v3.o4$e */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f78818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f78819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C3493s7 f78820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C3561x4 f78821d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ i2.b<Float, o> f78822e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ o0 f78823f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l<Float, j0> f78824g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ o4.m f78825h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f78826i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f78827j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ e4 f78828k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f78829l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f78830m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ float f78831n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78832o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, o4> f78833p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ q<i0, InterfaceC3901q, Integer, j0> f78834q;

        /* JADX WARN: Multi-variable type inference failed */
        e(long j11, z30.a<j0> aVar, C3493s7 c3493s7, C3561x4 c3561x4, i2.b<Float, o> bVar, o0 o0Var, z30.l<? super Float, j0> lVar, o4.m mVar, float f11, boolean z11, e4 e4Var, long j12, long j13, float f12, p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, ? extends o4> pVar2, q<? super i0, ? super InterfaceC3901q, ? super Integer, j0> qVar) {
            this.f78818a = j11;
            this.f78819b = aVar;
            this.f78820c = c3493s7;
            this.f78821d = c3561x4;
            this.f78822e = bVar;
            this.f78823f = o0Var;
            this.f78824g = lVar;
            this.f78825h = mVar;
            this.f78826i = f11;
            this.f78827j = z11;
            this.f78828k = e4Var;
            this.f78829l = j12;
            this.f78830m = j13;
            this.f78831n = f12;
            this.f78832o = pVar;
            this.f78833p = pVar2;
            this.f78834q = qVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(u5.i0 i0Var) {
            g0.E0(i0Var, true);
            return j0.f45804a;
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1010026864, i11, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:185)");
            }
            o4.m mVarE = x4.e(x3.f(o4.m.INSTANCE, 0.0f, 1, null));
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: v3.p4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3430o4.e.c((u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarD = w.d(mVarE, false, (z30.l) objE, 1, null);
            long j11 = this.f78818a;
            z30.a<j0> aVar = this.f78819b;
            C3493s7 c3493s7 = this.f78820c;
            C3561x4 c3561x4 = this.f78821d;
            i2.b<Float, o> bVar = this.f78822e;
            o0 o0Var = this.f78823f;
            z30.l<Float, j0> lVar = this.f78824g;
            o4.m mVar = this.f78825h;
            float f11 = this.f78826i;
            boolean z11 = this.f78827j;
            e4 e4Var = this.f78828k;
            long j12 = this.f78829l;
            long j13 = this.f78830m;
            float f12 = this.f78831n;
            p<InterfaceC3901q, Integer, j0> pVar = this.f78832o;
            p<InterfaceC3901q, Integer, o4> pVar2 = this.f78833p;
            q<i0, InterfaceC3901q, Integer, j0> qVar = this.f78834q;
            InterfaceC2455v0 interfaceC2455v0I = s.i(o4.e.INSTANCE.o(), false);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarD);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            p<n5.g, Integer, j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE2, companion.e());
            y yVar = y.f70889a;
            C3430o4.H(j11, aVar, c3493s7.n() != EnumC3523u7.Hidden, c3561x4.getShouldDismissOnClickOutside(), interfaceC3901q, 0);
            C3430o4.t(yVar, bVar, o0Var, aVar, lVar, mVar, c3493s7, f11, z11, e4Var, j12, j13, f12, pVar, pVar2, qVar, interfaceC3901q, (i2.b.f36017o << 3) | 6, 0, 0);
            interfaceC3901q.y();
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

    /* JADX INFO: renamed from: v3.o4$f */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$5$1", f = "ModalBottomSheet.kt", l = {213}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f78836b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(C3493s7 c3493s7, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f78836b = c3493s7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new f(this.f78836b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f78835a;
            if (i11 == 0) {
                v.b(obj);
                C3493s7 c3493s7 = this.f78836b;
                this.f78835a = 1;
                if (c3493s7.w(this) == objF) {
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

    /* JADX INFO: renamed from: v3.o4$g */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$animateToDismiss$1$1$1", f = "ModalBottomSheet.kt", l = {154}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f78838b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(C3493s7 c3493s7, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f78838b = c3493s7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new g(this.f78838b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f78837a;
            if (i11 == 0) {
                v.b(obj);
                C3493s7 c3493s7 = this.f78838b;
                this.f78837a = 1;
                if (c3493s7.o(this) == objF) {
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

    /* JADX INFO: renamed from: v3.o4$h */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.kt", l = {164}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f78840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f78841c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(C3493s7 c3493s7, float f11, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f78840b = c3493s7;
            this.f78841c = f11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new h(this.f78840b, this.f78841c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f78839a;
            if (i11 == 0) {
                v.b(obj);
                C3493s7 c3493s7 = this.f78840b;
                float f11 = this.f78841c;
                this.f78839a = 1;
                if (c3493s7.v(f11, this) == objF) {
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

    /* JADX INFO: renamed from: v3.o4$i */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements p<InterfaceC3901q, Integer, o4> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f78842a = new i();

        i() {
        }

        public final o4 a(InterfaceC3901q interfaceC3901q, int i11) {
            interfaceC3901q.Y(1023699493);
            if (C3804c0.m()) {
                C3804c0.q(1023699493, i11, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous> (ModalBottomSheet.kt:270)");
            }
            o4 o4VarM = C3381l0.f78528a.m(interfaceC3901q, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return o4VarM;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ o4 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            return a(interfaceC3901q, num.intValue());
        }
    }

    /* JADX INFO: renamed from: v3.o4$j */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1", f = "ModalBottomSheet.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "", "it", "Ll30/j0;", "<anonymous>", "(Lf70/o0;F)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements q<o0, Float, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ float f78844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<Float, j0> f78845c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(z30.l<? super Float, j0> lVar, Continuation<? super j> continuation) {
            super(3, continuation);
            this.f78845c = lVar;
        }

        public final Object c(o0 o0Var, float f11, Continuation<? super j0> continuation) {
            j jVar = new j(this.f78845c, continuation);
            jVar.f78844b = f11;
            return jVar.invokeSuspend(j0.f45804a);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Float f11, Continuation<? super j0> continuation) {
            return c(o0Var, f11.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f78843a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f78845c.invoke(kotlin.coroutines.jvm.internal.b.c(this.f78844b));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.o4$k */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, o4> f78846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2.b<Float, o> f78847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C3493s7 f78848c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78849d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q<i0, InterfaceC3901q, Integer, j0> f78850e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f78851f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ o0 f78852g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f78853h;

        /* JADX INFO: renamed from: v3.o4$k$a */
        /* JADX INFO: compiled from: ModalBottomSheet.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C3493s7 f78854a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.a<j0> f78855b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ o0 f78856c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f78857d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f78858e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f78859f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ String f78860g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78861h;

            /* JADX INFO: renamed from: v3.o4$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ModalBottomSheet.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$1", f = "ModalBottomSheet.kt", l = {389}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C1163a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f78862a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C3493s7 f78863b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C1163a(C3493s7 c3493s7, Continuation<? super C1163a> continuation) {
                    super(2, continuation);
                    this.f78863b = c3493s7;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C1163a(this.f78863b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C1163a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f78862a;
                    if (i11 == 0) {
                        v.b(obj);
                        C3493s7 c3493s7 = this.f78863b;
                        this.f78862a = 1;
                        if (c3493s7.g(this) == objF) {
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

            /* JADX INFO: renamed from: v3.o4$k$a$b */
            /* JADX INFO: compiled from: ModalBottomSheet.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$2", f = "ModalBottomSheet.kt", l = {390}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f78864a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C3493s7 f78865b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(C3493s7 c3493s7, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f78865b = c3493s7;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f78865b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f78864a;
                    if (i11 == 0) {
                        v.b(obj);
                        C3493s7 c3493s7 = this.f78865b;
                        this.f78864a = 1;
                        if (c3493s7.w(this) == objF) {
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

            /* JADX INFO: renamed from: v3.o4$k$a$c */
            /* JADX INFO: compiled from: ModalBottomSheet.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$2$1$1$2$1", f = "ModalBottomSheet.kt", l = {409}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class c extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f78866a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C3493s7 f78867b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(C3493s7 c3493s7, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f78867b = c3493s7;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f78867b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f78866a;
                    if (i11 == 0) {
                        v.b(obj);
                        C3493s7 c3493s7 = this.f78867b;
                        this.f78866a = 1;
                        if (c3493s7.g(this) == objF) {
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

            /* JADX INFO: renamed from: v3.o4$k$a$d */
            /* JADX INFO: compiled from: ModalBottomSheet.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$2$1$1$3$1", f = "ModalBottomSheet.kt", l = {420}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class d extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f78868a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C3493s7 f78869b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(C3493s7 c3493s7, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f78869b = c3493s7;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f78869b, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f78868a;
                    if (i11 == 0) {
                        v.b(obj);
                        C3493s7 c3493s7 = this.f78869b;
                        this.f78868a = 1;
                        if (c3493s7.q(this) == objF) {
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

            /* JADX INFO: renamed from: v3.o4$k$a$e */
            /* JADX INFO: compiled from: ModalBottomSheet.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public /* synthetic */ class e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f78870a;

                static {
                    int[] iArr = new int[EnumC3523u7.values().length];
                    try {
                        iArr[EnumC3523u7.Expanded.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC3523u7.PartiallyExpanded.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f78870a = iArr;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(C3493s7 c3493s7, z30.a<j0> aVar, o0 o0Var, boolean z11, String str, String str2, String str3, p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
                this.f78854a = c3493s7;
                this.f78855b = aVar;
                this.f78856c = o0Var;
                this.f78857d = z11;
                this.f78858e = str;
                this.f78859f = str2;
                this.f78860g = str3;
                this.f78861h = pVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final j0 l(C3493s7 c3493s7, z30.a aVar, o0 o0Var) {
                int i11 = e.f78870a[c3493s7.i().ordinal()];
                if (i11 == 1) {
                    aVar.invoke();
                    j0 j0Var = j0.f45804a;
                } else if (i11 != 2) {
                    f70.k.d(o0Var, null, null, new b(c3493s7, null), 3, null);
                } else {
                    f70.k.d(o0Var, null, null, new C1163a(c3493s7, null), 3, null);
                }
                return j0.f45804a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final j0 m(boolean z11, final C3493s7 c3493s7, String str, String str2, String str3, final z30.a aVar, final o0 o0Var, u5.i0 i0Var) {
                if (z11) {
                    g0.j(i0Var, str, new z30.a() { // from class: v3.t4
                        @Override // z30.a
                        public final Object invoke() {
                            return Boolean.valueOf(C3430o4.k.a.n(aVar));
                        }
                    });
                    if (c3493s7.i() == EnumC3523u7.PartiallyExpanded) {
                        g0.m(i0Var, str2, new z30.a() { // from class: v3.u4
                            @Override // z30.a
                            public final Object invoke() {
                                return Boolean.valueOf(C3430o4.k.a.o(c3493s7, o0Var, c3493s7));
                            }
                        });
                    } else if (c3493s7.k()) {
                        g0.c(i0Var, str3, new z30.a() { // from class: v3.v4
                            @Override // z30.a
                            public final Object invoke() {
                                return Boolean.valueOf(C3430o4.k.a.p(c3493s7, o0Var));
                            }
                        });
                    }
                }
                return j0.f45804a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean n(z30.a aVar) {
                aVar.invoke();
                return true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean o(C3493s7 c3493s7, o0 o0Var, C3493s7 c3493s72) {
                if (!c3493s7.h().s().invoke(EnumC3523u7.Expanded).booleanValue()) {
                    return true;
                }
                f70.k.d(o0Var, null, null, new c(c3493s72, null), 3, null);
                return true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean p(C3493s7 c3493s7, o0 o0Var) {
                if (!c3493s7.h().s().invoke(EnumC3523u7.PartiallyExpanded).booleanValue()) {
                    return true;
                }
                f70.k.d(o0Var, null, null, new d(c3493s7, null), 3, null);
                return true;
            }

            public final void h(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(2000500644, i11, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous>.<anonymous>.<anonymous> (ModalBottomSheet.kt:383)");
                }
                m.Companion companion = o4.m.INSTANCE;
                boolean zX = interfaceC3901q.X(this.f78854a) | interfaceC3901q.X(this.f78855b) | interfaceC3901q.G(this.f78856c);
                final C3493s7 c3493s7 = this.f78854a;
                final z30.a<j0> aVar = this.f78855b;
                final o0 o0Var = this.f78856c;
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: v3.r4
                        @Override // z30.a
                        public final Object invoke() {
                            return C3430o4.k.a.l(c3493s7, aVar, o0Var);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                o4.m mVarN = f0.n(companion, false, null, null, (z30.a) objE, 7, null);
                boolean zB = interfaceC3901q.b(this.f78857d) | interfaceC3901q.X(this.f78854a) | interfaceC3901q.X(this.f78858e) | interfaceC3901q.X(this.f78855b) | interfaceC3901q.X(this.f78859f) | interfaceC3901q.G(this.f78856c) | interfaceC3901q.X(this.f78860g);
                final boolean z11 = this.f78857d;
                final C3493s7 c3493s72 = this.f78854a;
                final String str = this.f78858e;
                final String str2 = this.f78859f;
                final String str3 = this.f78860g;
                final z30.a<j0> aVar2 = this.f78855b;
                final o0 o0Var2 = this.f78856c;
                Object objE2 = interfaceC3901q.E();
                if (zB || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    z30.l lVar = new z30.l() { // from class: v3.s4
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C3430o4.k.a.m(z11, c3493s72, str, str2, str3, aVar2, o0Var2, (u5.i0) obj);
                        }
                    };
                    interfaceC3901q.w(lVar);
                    objE2 = lVar;
                }
                o4.m mVarC = w.c(mVarN, true, (z30.l) objE2);
                p<InterfaceC3901q, Integer, j0> pVar = this.f78861h;
                InterfaceC2455v0 interfaceC2455v0I = s.i(o4.e.INSTANCE.o(), false);
                int iA = C3873m.a(interfaceC3901q, 0);
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                o4.m mVarE = o4.k.e(interfaceC3901q, mVarC);
                g.Companion companion2 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = companion2.b();
                if (interfaceC3901q.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q.J();
                if (interfaceC3901q.getInserting()) {
                    interfaceC3901q.M(aVarB);
                } else {
                    interfaceC3901q.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                p<n5.g, Integer, j0> pVarC = companion2.c();
                if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                    interfaceC3901qC.w(Integer.valueOf(iA));
                    interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
                }
                C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                y yVar = y.f70889a;
                pVar.invoke(interfaceC3901q, 0);
                interfaceC3901q.y();
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
                h(interfaceC3901q, num.intValue());
                return j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        k(p<? super InterfaceC3901q, ? super Integer, ? extends o4> pVar, i2.b<Float, o> bVar, C3493s7 c3493s7, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, q<? super i0, ? super InterfaceC3901q, ? super Integer, j0> qVar, z30.a<j0> aVar, o0 o0Var, boolean z11) {
            this.f78846a = pVar;
            this.f78847b = bVar;
            this.f78848c = c3493s7;
            this.f78849d = pVar2;
            this.f78850e = qVar;
            this.f78851f = aVar;
            this.f78852g = o0Var;
            this.f78853h = z11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(i2.b bVar, d3 d3Var) {
            float fFloatValue = ((Number) bVar.q()).floatValue();
            float fR = C3430o4.R(d3Var, fFloatValue);
            float fS = C3430o4.S(d3Var, fFloatValue);
            d3Var.E(fS == 0.0f ? 1.0f : fR / fS);
            d3Var.Q0(C3430o4.f78810c);
            return j0.f45804a;
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(728743275, i11, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous> (ModalBottomSheet.kt:359)");
            }
            o4.m mVarC = s4.c(x3.h(o4.m.INSTANCE, 0.0f, 1, null), this.f78846a.invoke(interfaceC3901q, 0));
            boolean zG = interfaceC3901q.G(this.f78847b);
            final i2.b<Float, o> bVar = this.f78847b;
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: v3.q4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3430o4.k.c(bVar, (d3) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarF = C3441p0.f(c3.c(mVarC, (z30.l) objE), this.f78848c);
            p<InterfaceC3901q, Integer, j0> pVar = this.f78849d;
            q<i0, InterfaceC3901q, Integer, j0> qVar = this.f78850e;
            C3493s7 c3493s7 = this.f78848c;
            z30.a<j0> aVar = this.f78851f;
            o0 o0Var = this.f78852g;
            boolean z11 = this.f78853h;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarF);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            p<n5.g, Integer, j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            if (pVar != null) {
                interfaceC3901q.Y(1352934765);
                b2.Companion companion2 = b2.INSTANCE;
                C3418n7.g(j0Var, h4.m.e(2000500644, true, new a(c3493s7, aVar, o0Var, z11, c2.a(b2.a(C3357j6.f78344b), interfaceC3901q, 0), c2.a(b2.a(C3357j6.f78346d), interfaceC3901q, 0), c2.a(b2.a(C3357j6.f78343a), interfaceC3901q, 0), pVar), interfaceC3901q, 54), interfaceC3901q, 54);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1356009965);
                interfaceC3901q.R();
            }
            qVar.invoke(j0Var, interfaceC3901q, 6);
            interfaceC3901q.y();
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

    /* JADX INFO: renamed from: v3.o4$l */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class l implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f78871a;

        l(z30.a<j0> aVar) {
            this.f78871a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 b(z30.a aVar, u4.e eVar) {
            aVar.invoke();
            return j0.f45804a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            final z30.a<j0> aVar = this.f78871a;
            Object objK = C2517a3.k(h0Var, null, null, null, new z30.l() { // from class: v3.w4
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3430o4.l.b(aVar, (e) obj);
                }
            }, continuation, 7, null);
            return objK == q30.b.f() ? objK : j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.o4$m */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78872a;

        static {
            int[] iArr = new int[EnumC3523u7.values().length];
            try {
                iArr[EnumC3523u7.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3523u7.PartiallyExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3523u7.Expanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f78872a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(C3493s7 c3493s7, o0 o0Var, i2.b bVar, final z30.a aVar) {
        if (c3493s7.i() == EnumC3523u7.Expanded && c3493s7.k()) {
            f70.k.d(o0Var, null, null, new b(bVar, null), 3, null);
            f70.k.d(o0Var, null, null, new c(c3493s7, null), 3, null);
        } else {
            f70.k.d(o0Var, null, null, new d(c3493s7, null), 3, null).W0(new z30.l() { // from class: v3.l4
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3430o4.B(aVar, (Throwable) obj);
                }
            });
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(z30.a aVar, Throwable th2) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(z30.a aVar, o4.m mVar, C3493s7 c3493s7, float f11, boolean z11, e4 e4Var, long j11, long j12, float f12, long j13, p pVar, p pVar2, C3561x4 c3561x4, q qVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        s(aVar, mVar, c3493s7, f11, z11, e4Var, j11, j12, f12, j13, pVar, pVar2, c3561x4, qVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(final C3493s7 c3493s7, o0 o0Var, final z30.a aVar) {
        if (c3493s7.h().s().invoke(EnumC3523u7.Hidden).booleanValue()) {
            f70.k.d(o0Var, null, null, new g(c3493s7, null), 3, null).W0(new z30.l() { // from class: v3.k4
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3430o4.E(c3493s7, aVar, (Throwable) obj);
                }
            });
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(C3493s7 c3493s7, z30.a aVar, Throwable th2) {
        if (!c3493s7.p()) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(o0 o0Var, final C3493s7 c3493s7, final z30.a aVar, float f11) {
        f70.k.d(o0Var, null, null, new h(c3493s7, f11, null), 3, null).W0(new z30.l() { // from class: v3.m4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3430o4.G(c3493s7, aVar, (Throwable) obj);
            }
        });
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(C3493s7 c3493s7, z30.a aVar, Throwable th2) {
        if (!c3493s7.p()) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(final long j11, final z30.a<j0> aVar, final boolean z11, final boolean z12, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        int i13;
        o4.m mVarC;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-391613911);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.e(j11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(aVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.b(z12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i12 & 1171) != 1170, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-391613911, i12, -1, "androidx.compose.material3.Scrim (ModalBottomSheet.kt:514)");
            }
            if (j11 != 16) {
                interfaceC3901qJ.Y(-1438582326);
                int i14 = i12;
                final InterfaceC3928t5<Float> interfaceC3928t5E = i2.e.e(z11 ? 1.0f : 0.0f, C3296f5.b(u.DefaultEffects, interfaceC3901qJ, 6), 0.0f, null, null, interfaceC3901qJ, 0, 28);
                b2.Companion companion = b2.INSTANCE;
                final String strA = c2.a(b2.a(o4.p.f56116c), interfaceC3901qJ, 0);
                if (z12) {
                    interfaceC3901qJ.Y(-1438283579);
                    m.Companion companion2 = o4.m.INSTANCE;
                    int i15 = i14 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                    boolean z13 = i15 == 32;
                    Object objE = interfaceC3901qJ.E();
                    if (z13 || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new l(aVar);
                        interfaceC3901qJ.w(objE);
                    }
                    o4.m mVarC2 = t0.c(companion2, aVar, (PointerInputEventHandler) objE);
                    boolean zX = (i15 == 32) | interfaceC3901qJ.X(strA);
                    Object objE2 = interfaceC3901qJ.E();
                    if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                        objE2 = new z30.l() { // from class: v3.n4
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return C3430o4.J(strA, aVar, (u5.i0) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE2);
                    }
                    i13 = 1;
                    mVarC = w.c(mVarC2, true, (z30.l) objE2);
                    interfaceC3901qJ.R();
                } else {
                    i13 = 1;
                    interfaceC3901qJ.Y(-1437857391);
                    interfaceC3901qJ.R();
                    mVarC = o4.m.INSTANCE;
                }
                o4.m mVarX = x3.f(o4.m.INSTANCE, 0.0f, i13, null).x(mVarC);
                int i16 = (interfaceC3901qJ.X(interfaceC3928t5E) ? 1 : 0) | ((i14 & 14) == 4 ? i13 : 0);
                Object objE3 = interfaceC3901qJ.E();
                if (i16 != 0 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.l() { // from class: v3.x3
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C3430o4.L(j11, interfaceC3928t5E, (f) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                a0.b(mVarX, (z30.l) objE3, interfaceC3901qJ, 0);
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(-1437676103);
                interfaceC3901qJ.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.y3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3430o4.M(j11, aVar, z11, z12, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float I(InterfaceC3928t5<Float> interfaceC3928t5) {
        return interfaceC3928t5.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(String str, final z30.a aVar, u5.i0 i0Var) {
        g0.F0(i0Var, 1.0f);
        g0.b0(i0Var, str);
        g0.x(i0Var, null, new z30.a() { // from class: v3.e4
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(C3430o4.K(aVar));
            }
        }, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K(z30.a aVar) {
        aVar.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(long j11, InterfaceC3928t5 interfaceC3928t5, x4.f fVar) {
        x4.f.i0(fVar, j11, 0L, 0L, f40.k.m(I(interfaceC3928t5), 0.0f, 1.0f), null, null, 0, R.styleable.AppCompatTheme_windowActionBarOverlay, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(long j11, z30.a aVar, boolean z11, boolean z12, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        H(j11, aVar, z11, z12, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float R(d3 d3Var, float f11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (d3Var.getSize() >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (n6.c.b(0.0f, Math.min(d3Var.O1(f78808a), fIntBitsToFloat), f11) / fIntBitsToFloat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float S(d3 d3Var, float f11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (d3Var.getSize() & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (n6.c.b(0.0f, Math.min(d3Var.O1(f78809b), fIntBitsToFloat), f11) / fIntBitsToFloat);
    }

    public static final C3493s7 T(boolean z11, z30.l<? super EnumC3523u7, Boolean> lVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            z11 = false;
        }
        boolean z12 = z11;
        if ((i12 & 2) != 0) {
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: v3.w3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C3430o4.U((EnumC3523u7) obj));
                    }
                };
                interfaceC3901q.w(objE);
            }
            lVar = (z30.l) objE;
        }
        z30.l<? super EnumC3523u7, Boolean> lVar2 = lVar;
        if (C3804c0.m()) {
            C3804c0.q(-778250030, i11, -1, "androidx.compose.material3.rememberModalBottomSheetState (ModalBottomSheet.kt:502)");
        }
        C3493s7 c3493s7K = C3418n7.k(z12, lVar2, EnumC3523u7.Hidden, false, 0.0f, 0.0f, interfaceC3901q, (i11 & 14) | 384 | (i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), 56);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3493s7K;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean U(EnumC3523u7 enumC3523u7) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:322:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void s(final z30.a<l30.j0> r48, o4.m r49, kotlin.C3493s7 r50, float r51, boolean r52, v4.e4 r53, long r54, long r56, float r58, long r59, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r61, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, ? extends t2.o4> r62, kotlin.C3561x4 r63, final z30.q<? super t2.i0, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r64, kotlin.InterfaceC3901q r65, final int r66, final int r67, final int r68) {
        /*
            Method dump skipped, instruction units count: 1262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3430o4.s(z30.a, o4.m, v3.s7, float, boolean, v4.e4, long, long, float, long, z30.p, z30.p, v3.x4, z30.q, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:324:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void t(final t2.x r46, final i2.b<java.lang.Float, i2.o> r47, final f70.o0 r48, final z30.a<l30.j0> r49, final z30.l<? super java.lang.Float, l30.j0> r50, o4.m r51, kotlin.C3493s7 r52, float r53, boolean r54, v4.e4 r55, long r56, long r58, float r60, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r61, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, ? extends t2.o4> r62, final z30.q<? super t2.i0, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r63, kotlin.InterfaceC3901q r64, final int r65, final int r66, final int r67) {
        /*
            Method dump skipped, instruction units count: 1369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3430o4.t(t2.x, i2.b, f70.o0, z30.a, z30.l, o4.m, v3.s7, float, boolean, v4.e4, long, long, float, z30.p, z30.p, z30.q, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.s u(final C3493s7 c3493s7, final l6.s sVar, l6.c cVar) {
        EnumC3523u7 enumC3523u7;
        final float fK = l6.c.k(cVar.getValue());
        w0 w0VarA = t.a(new z30.l() { // from class: v3.d4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3430o4.v(fK, sVar, c3493s7, (x0) obj);
            }
        });
        int i11 = m.f78872a[c3493s7.h().y().ordinal()];
        if (i11 == 1) {
            enumC3523u7 = EnumC3523u7.Hidden;
        } else if (i11 == 2) {
            enumC3523u7 = EnumC3523u7.PartiallyExpanded;
            if (!w0VarA.d(enumC3523u7)) {
                enumC3523u7 = EnumC3523u7.Expanded;
                if (!w0VarA.d(enumC3523u7)) {
                    enumC3523u7 = EnumC3523u7.Hidden;
                }
            }
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            enumC3523u7 = EnumC3523u7.Expanded;
            if (!w0VarA.d(enumC3523u7)) {
                enumC3523u7 = EnumC3523u7.Hidden;
            }
        }
        return z.a(w0VarA, enumC3523u7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(float f11, l6.s sVar, C3493s7 c3493s7, x0 x0Var) {
        x0Var.a(EnumC3523u7.Hidden, f11);
        if (((int) (sVar.getPackedValue() & 4294967295L)) > f11 / 2 && !c3493s7.getSkipPartiallyExpanded()) {
            x0Var.a(EnumC3523u7.PartiallyExpanded, f11 / 2.0f);
        }
        if (((int) (sVar.getPackedValue() & 4294967295L)) != 0) {
            x0Var.a(EnumC3523u7.Expanded, Math.max(0.0f, f11 - ((int) (sVar.getPackedValue() & 4294967295L))));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(String str, u5.i0 i0Var) {
        g0.l0(i0Var, str);
        g0.F0(i0Var, 0.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(C3493s7 c3493s7, i2.b bVar, d3 d3Var) {
        float fX = c3493s7.h().x();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (d3Var.getSize() & 4294967295L));
        if (!Float.isNaN(fX) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
            float fFloatValue = ((Number) bVar.q()).floatValue();
            d3Var.n(R(d3Var, fFloatValue));
            d3Var.E(S(d3Var, fFloatValue));
            d3Var.Q0(n4.a(0.5f, (fX + fIntBitsToFloat) / fIntBitsToFloat));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(x xVar, i2.b bVar, o0 o0Var, z30.a aVar, z30.l lVar, o4.m mVar, C3493s7 c3493s7, float f11, boolean z11, e4 e4Var, long j11, long j12, float f12, p pVar, p pVar2, q qVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        t(xVar, bVar, o0Var, aVar, lVar, mVar, c3493s7, f11, z11, e4Var, j11, j12, f12, pVar, pVar2, qVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(C3493s7 c3493s7, i2.h0 h0Var, i2.h0 h0Var2, i2.h0 h0Var3) {
        c3493s7.u(h0Var);
        c3493s7.t(h0Var2);
        c3493s7.s(h0Var3);
        return j0.f45804a;
    }
}
