package a80;

import a80.l;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import f70.o0;
import h5.h0;
import h5.l0;
import h5.t0;
import h5.v0;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l6.z;
import n5.e0;
import n5.w1;
import v4.d3;

/* JADX INFO: compiled from: Zoomable.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0091\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f\u0012$\u0010\u0013\u001a \b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0010\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u008f\u0001\u0010!\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2$\u0010\u0013\u001a \b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00102\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b!\u0010\"J'\u0010)\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010\u001bJ#\u00102\u001a\u000201*\u00020,2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b2\u00103R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010;\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?R\"\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010;\u001a\u0004\bD\u0010=\"\u0004\bE\u0010?R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR0\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR@\u0010\u0013\u001a \b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR0\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010M\u001a\u0004\bY\u0010O\"\u0004\bZ\u0010QR\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010h\u001a\u00020a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0017\u0010n\u001a\u00020i8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0017\u0010q\u001a\u00020i8\u0006¢\u0006\f\n\u0004\bo\u0010k\u001a\u0004\bp\u0010mR\u0018\u0010t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010s¨\u0006u"}, d2 = {"La80/l;", "Ln5/m;", "Ln5/w1;", "Ln5/e0;", "La80/f;", "zoomState", "", "zoomEnabled", "enableOneFingerZoom", "snapBackEnabled", "La80/d;", "scrollGesturePropagation", "Lkotlin/Function1;", "Lu4/e;", "Ll30/j0;", "onTap", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onDoubleTap", "onLongPress", "La80/c;", "mouseWheelZoom", "enableNestedScroll", "<init>", "(La80/f;ZZZLa80/d;Lz30/l;Lz30/p;Lz30/l;La80/c;Z)V", "u3", "()V", "pan", "", "zoom", "j3", "(JF)Z", "v3", "(La80/f;ZZZLa80/d;Lz30/l;Lz30/p;Lz30/l;La80/c;)V", "Lh5/n;", "pointerEvent", "Lh5/p;", "pass", "Ll6/s;", "bounds", "h0", "(Lh5/n;Lh5/p;J)V", "E1", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "r", "La80/f;", "r3", "()La80/f;", "setZoomState", "(La80/f;)V", "x", "Z", "q3", "()Z", "setZoomEnabled", "(Z)V", "y", "k3", "setEnableOneFingerZoom", "A", "p3", "setSnapBackEnabled", "B", "La80/d;", "getScrollGesturePropagation", "()La80/d;", "setScrollGesturePropagation", "(La80/d;)V", "C", "Lz30/l;", "o3", "()Lz30/l;", "setOnTap", "(Lz30/l;)V", m20.a.f49006c, "Lz30/p;", "m3", "()Lz30/p;", "setOnDoubleTap", "(Lz30/p;)V", "E", "n3", "setOnLongPress", "F", "La80/c;", "l3", "()La80/c;", "setMouseWheelZoom", "(La80/c;)V", "Lu4/k;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "J", "getMeasuredSize-NH-jbRc", "()J", "setMeasuredSize-uvyYCjk", "(J)V", "measuredSize", "Lh5/v0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Lh5/v0;", "getPointerInputNode", "()Lh5/v0;", "pointerInputNode", "M", "getMouseWheelInputNode", "mouseWheelInputNode", "N", "Ljava/lang/Boolean;", "consumeGesture", "zoomable"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class l extends n5.m implements w1, e0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean snapBackEnabled;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private d scrollGesturePropagation;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private z30.l<? super u4.e, j0> onTap;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private z30.p<? super u4.e, ? super Continuation<? super j0>, ? extends Object> onDoubleTap;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private z30.l<? super u4.e, j0> onLongPress;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private a80.c mouseWheelZoom;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private long measuredSize;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final v0 pointerInputNode;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final v0 mouseWheelInputNode;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private Boolean consumeGesture;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private f zoomState;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean zoomEnabled;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean enableOneFingerZoom;

    /* JADX INFO: compiled from: Zoomable.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"a80/l$a", "Lg5/a;", "Lu4/e;", "consumed", "available", "Lg5/g;", "source", "W0", "(JJI)J", "zoomable"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements g5.a {
        a() {
        }

        @Override // g5.a
        public /* bridge */ long M1(long j11, int i11) {
            return super.M1(j11, i11);
        }

        @Override // g5.a
        public /* bridge */ Object T1(long j11, Continuation<? super z> continuation) {
            return super.T1(j11, continuation);
        }

        @Override // g5.a
        public /* bridge */ Object W(long j11, long j12, Continuation<? super z> continuation) {
            return super.W(j11, j12, continuation);
        }

        @Override // g5.a
        public long W0(long consumed, long available, int source) {
            return l.this.getZoomState().j(available, l.this.y2());
        }
    }

    /* JADX INFO: compiled from: Zoomable.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: compiled from: Zoomable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomableNode$mouseWheelInputNode$1$2$1", f = "Zoomable.kt", l = {344}, m = "invokeSuspend", v = 2)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1185a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f1186b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f1187c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ u4.e f1188d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(l lVar, float f11, u4.e eVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f1186b = lVar;
                this.f1187c = f11;
                this.f1188d = eVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f1186b, this.f1187c, this.f1188d, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f1185a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    f zoomState = this.f1186b.getZoomState();
                    long jC = u4.e.INSTANCE.c();
                    float f11 = this.f1187c;
                    long packedValue = this.f1188d.getPackedValue();
                    this.f1185a = 1;
                    if (zoomState.h(jC, f11, packedValue, 0L, false, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }
        }

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean c(l lVar, l0 l0Var) {
            return lVar.getZoomEnabled() && lVar.getMouseWheelZoom().b(l0Var.getPackedValue());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 d(l lVar, float f11, u4.e eVar) {
            f70.k.d(lVar.y2(), null, null, new a(lVar, f11, eVar, null), 3, null);
            return j0.f45804a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            final l lVar = l.this;
            z30.l lVar2 = new z30.l() { // from class: a80.m
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(l.b.c(lVar, (l0) obj));
                }
            };
            final l lVar3 = l.this;
            Object objA = a80.a.a(h0Var, lVar2, new z30.p() { // from class: a80.n
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.b.d(lVar3, ((Float) obj).floatValue(), (u4.e) obj2);
                }
            }, continuation);
            return objA == q30.b.f() ? objA : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Zoomable.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements PointerInputEventHandler {

        /* JADX INFO: compiled from: Zoomable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomableNode$pointerInputNode$1$2$1", f = "Zoomable.kt", l = {322}, m = "invokeSuspend", v = 2)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1190a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f1191b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u4.e f1192c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(l lVar, u4.e eVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f1191b = lVar;
                this.f1192c = eVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f1191b, this.f1192c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f1190a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    z30.p<u4.e, Continuation<? super j0>, Object> pVarM3 = this.f1191b.m3();
                    if (pVarM3 != null) {
                        u4.e eVar = this.f1192c;
                        this.f1190a = 1;
                        if (pVarM3.invoke(eVar, this) == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: Zoomable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomableNode$pointerInputNode$1$7$1", f = "Zoomable.kt", l = {298}, m = "invokeSuspend", v = 2)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1193a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f1194b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u4.e f1195c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ float f1196d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ u4.e f1197e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ long f1198f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(l lVar, u4.e eVar, float f11, u4.e eVar2, long j11, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f1194b = lVar;
                this.f1195c = eVar;
                this.f1196d = f11;
                this.f1197e = eVar2;
                this.f1198f = j11;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f1194b, this.f1195c, this.f1196d, this.f1197e, this.f1198f, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f1193a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    f zoomState = this.f1194b.getZoomState();
                    long packedValue = this.f1195c.getPackedValue();
                    float f11 = this.f1196d;
                    long packedValue2 = this.f1197e.getPackedValue();
                    long j11 = this.f1198f;
                    this.f1193a = 1;
                    if (zoomState.h(packedValue, f11, packedValue2, j11, (16 & 16) != 0, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: a80.l$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Zoomable.kt */
        @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomableNode$pointerInputNode$1$9$1", f = "Zoomable.kt", l = {310, 312}, m = "invokeSuspend", v = 2)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 3, 0})
        static final class C0008c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1199a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f1200b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0008c(l lVar, Continuation<? super C0008c> continuation) {
                super(2, continuation);
                this.f1200b = lVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0008c(this.f1200b, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0008c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
            
                if (r13.t(r12) == r0) goto L19;
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
            
                if (a80.f.n(r4, 1.0f, r6, null, r12, 4, null) == r0) goto L19;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
            
                return r0;
             */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                /*
                    r12 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r12.f1199a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1a
                    if (r1 == r3) goto Le
                    if (r1 != r2) goto L12
                Le:
                    l30.v.b(r13)
                    goto L60
                L12:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r0)
                    throw r13
                L1a:
                    l30.v.b(r13)
                    a80.l r13 = r12.f1200b
                    boolean r13 = r13.getSnapBackEnabled()
                    if (r13 != 0) goto L45
                    a80.l r13 = r12.f1200b
                    a80.f r13 = r13.getZoomState()
                    float r13 = r13.r()
                    r1 = 1065353216(0x3f800000, float:1.0)
                    int r13 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
                    if (r13 >= 0) goto L36
                    goto L45
                L36:
                    a80.l r13 = r12.f1200b
                    a80.f r13 = r13.getZoomState()
                    r12.f1199a = r2
                    java.lang.Object r13 = r13.t(r12)
                    if (r13 != r0) goto L60
                    goto L5f
                L45:
                    a80.l r13 = r12.f1200b
                    a80.f r4 = r13.getZoomState()
                    u4.e$a r13 = u4.e.INSTANCE
                    long r6 = r13.c()
                    r12.f1199a = r3
                    r5 = 1065353216(0x3f800000, float:1.0)
                    r8 = 0
                    r10 = 4
                    r11 = 0
                    r9 = r12
                    java.lang.Object r13 = a80.f.n(r4, r5, r6, r8, r9, r10, r11)
                    if (r13 != r0) goto L60
                L5f:
                    return r0
                L60:
                    l30.j0 r13 = l30.j0.f45804a
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: a80.l.c.C0008c.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 j(l lVar, u4.e eVar) {
            z30.l<u4.e, j0> lVarO3 = lVar.o3();
            if (lVarO3 != null) {
                lVarO3.invoke(eVar);
            }
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 k(l lVar, u4.e eVar) {
            f70.k.d(lVar.y2(), null, null, new a(lVar, eVar, null), 3, null);
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 l(l lVar, u4.e eVar) {
            z30.l<u4.e, j0> lVarN3 = lVar.n3();
            if (lVarN3 != null) {
                lVarN3.invoke(eVar);
            }
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean m(l lVar) {
            return lVar.getSnapBackEnabled();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean n(l lVar) {
            return lVar.getEnableOneFingerZoom();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean o(l lVar, u4.e eVar, float f11) {
            return lVar.getZoomEnabled() && lVar.j3(eVar.getPackedValue(), f11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 p(l lVar, u4.e eVar, u4.e eVar2, float f11, long j11) {
            if (lVar.getZoomEnabled()) {
                f70.k.d(lVar.y2(), null, null, new b(lVar, eVar2, f11, eVar, j11, null), 3, null);
            }
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 q(l lVar) {
            lVar.u3();
            lVar.getZoomState().u();
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 r(l lVar) {
            f70.k.d(lVar.y2(), null, null, new C0008c(lVar, null), 3, null);
            return j0.f45804a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            z30.l lVar;
            z30.l lVar2;
            z30.l lVar3 = null;
            if (l.this.o3() != null) {
                final l lVar4 = l.this;
                lVar = new z30.l() { // from class: a80.o
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return l.c.j(lVar4, (u4.e) obj);
                    }
                };
            } else {
                lVar = null;
            }
            if (l.this.m3() != null) {
                final l lVar5 = l.this;
                lVar2 = new z30.l() { // from class: a80.p
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return l.c.k(lVar5, (u4.e) obj);
                    }
                };
            } else {
                lVar2 = null;
            }
            if (l.this.n3() != null) {
                final l lVar6 = l.this;
                lVar3 = new z30.l() { // from class: a80.q
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return l.c.l(lVar6, (u4.e) obj);
                    }
                };
            }
            final l lVar7 = l.this;
            z30.a aVar = new z30.a() { // from class: a80.r
                @Override // z30.a
                public final Object invoke() {
                    return Boolean.valueOf(l.c.m(lVar7));
                }
            };
            final l lVar8 = l.this;
            z30.a aVar2 = new z30.a() { // from class: a80.s
                @Override // z30.a
                public final Object invoke() {
                    return Boolean.valueOf(l.c.n(lVar8));
                }
            };
            final l lVar9 = l.this;
            z30.p pVar = new z30.p() { // from class: a80.t
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(l.c.o(lVar9, (u4.e) obj, ((Float) obj2).floatValue()));
                }
            };
            final l lVar10 = l.this;
            z30.r rVar = new z30.r() { // from class: a80.u
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return l.c.p(lVar10, (u4.e) obj, (u4.e) obj2, ((Float) obj3).floatValue(), ((Long) obj4).longValue());
                }
            };
            final l lVar11 = l.this;
            z30.a aVar3 = new z30.a() { // from class: a80.v
                @Override // z30.a
                public final Object invoke() {
                    return l.c.q(lVar11);
                }
            };
            final l lVar12 = l.this;
            Object objK = a80.b.k(h0Var, aVar, aVar2, pVar, rVar, aVar3, new z30.a() { // from class: a80.w
                @Override // z30.a
                public final Object invoke() {
                    return l.c.r(lVar12);
                }
            }, lVar, lVar2, lVar3, continuation);
            return objK == q30.b.f() ? objK : j0.f45804a;
        }
    }

    public l(f zoomState, boolean z11, boolean z12, boolean z13, d scrollGesturePropagation, z30.l<? super u4.e, j0> lVar, z30.p<? super u4.e, ? super Continuation<? super j0>, ? extends Object> pVar, z30.l<? super u4.e, j0> lVar2, a80.c mouseWheelZoom, boolean z14) {
        kotlin.jvm.internal.s.i(zoomState, "zoomState");
        kotlin.jvm.internal.s.i(scrollGesturePropagation, "scrollGesturePropagation");
        kotlin.jvm.internal.s.i(mouseWheelZoom, "mouseWheelZoom");
        this.zoomState = zoomState;
        this.zoomEnabled = z11;
        this.enableOneFingerZoom = z12;
        this.snapBackEnabled = z13;
        this.scrollGesturePropagation = scrollGesturePropagation;
        this.onTap = lVar;
        this.onDoubleTap = pVar;
        this.onLongPress = lVar2;
        this.mouseWheelZoom = mouseWheelZoom;
        this.measuredSize = u4.k.INSTANCE.b();
        if (z14) {
            Z2(g5.f.c(new a(), null));
        }
        this.pointerInputNode = (v0) Z2(t0.a(new c()));
        this.mouseWheelInputNode = (v0) Z2(t0.a(new b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean j3(long pan, float zoom) {
        Boolean bool = this.consumeGesture;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zW = true;
        if (zoom == 1.0f) {
            if (this.zoomState.r() == 1.0f) {
                zW = false;
            } else if (this.scrollGesturePropagation != d.NotZoomed) {
                zW = this.zoomState.w(pan);
            }
        }
        this.consumeGesture = Boolean.valueOf(zW);
        return zW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s3(AbstractC2444s1 abstractC2444s1, final l lVar, AbstractC2444s1.a layout) {
        kotlin.jvm.internal.s.i(layout, "$this$layout");
        AbstractC2444s1.a.d0(layout, abstractC2444s1, 0, 0, 0.0f, new z30.l() { // from class: a80.k
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l.t3(this.f1179a, (d3) obj);
            }
        }, 4, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t3(l lVar, d3 placeWithLayer) {
        kotlin.jvm.internal.s.i(placeWithLayer, "$this$placeWithLayer");
        placeWithLayer.n(lVar.zoomState.r());
        placeWithLayer.E(lVar.zoomState.r());
        placeWithLayer.L(lVar.zoomState.p());
        placeWithLayer.i(lVar.zoomState.q());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u3() {
        this.consumeGesture = null;
    }

    @Override // n5.e0
    public /* bridge */ int C(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return super.C(interfaceC2457w, interfaceC2454v, i11);
    }

    @Override // n5.w1
    public void E1() {
        this.pointerInputNode.E1();
        this.mouseWheelInputNode.E1();
    }

    @Override // n5.e0
    public /* bridge */ int G(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return super.G(interfaceC2457w, interfaceC2454v, i11);
    }

    @Override // n5.j, n5.w1
    public /* bridge */ void H() {
        super.H();
    }

    @Override // n5.e0
    public /* bridge */ int M(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return super.M(interfaceC2457w, interfaceC2454v, i11);
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 measure, InterfaceC2451u0 measurable, long j11) {
        kotlin.jvm.internal.s.i(measure, "$this$measure");
        kotlin.jvm.internal.s.i(measurable, "measurable");
        final AbstractC2444s1 abstractC2444s1N0 = measurable.n0(j11);
        long jE = l6.t.e(l6.s.c((((long) abstractC2444s1N0.F0()) & 4294967295L) | (((long) abstractC2444s1N0.M0()) << 32)));
        this.measuredSize = jE;
        this.zoomState.s(jE);
        return InterfaceC2461x0.U1(measure, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new z30.l() { // from class: a80.j
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l.s3(abstractC2444s1N0, this, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    @Override // n5.w1
    public /* bridge */ boolean f2() {
        return super.f2();
    }

    @Override // n5.w1
    public /* bridge */ long g1() {
        return super.g1();
    }

    @Override // n5.w1
    public void h0(h5.n pointerEvent, h5.p pass, long bounds) {
        kotlin.jvm.internal.s.i(pointerEvent, "pointerEvent");
        kotlin.jvm.internal.s.i(pass, "pass");
        this.pointerInputNode.h0(pointerEvent, pass, bounds);
        this.mouseWheelInputNode.h0(pointerEvent, pass, bounds);
    }

    @Override // n5.w1
    public /* bridge */ void k2() {
        super.k2();
    }

    /* JADX INFO: renamed from: k3, reason: from getter */
    public final boolean getEnableOneFingerZoom() {
        return this.enableOneFingerZoom;
    }

    /* JADX INFO: renamed from: l3, reason: from getter */
    public final a80.c getMouseWheelZoom() {
        return this.mouseWheelZoom;
    }

    public final z30.p<u4.e, Continuation<? super j0>, Object> m3() {
        return this.onDoubleTap;
    }

    public final z30.l<u4.e, j0> n3() {
        return this.onLongPress;
    }

    public final z30.l<u4.e, j0> o3() {
        return this.onTap;
    }

    /* JADX INFO: renamed from: p3, reason: from getter */
    public final boolean getSnapBackEnabled() {
        return this.snapBackEnabled;
    }

    /* JADX INFO: renamed from: q3, reason: from getter */
    public final boolean getZoomEnabled() {
        return this.zoomEnabled;
    }

    /* JADX INFO: renamed from: r3, reason: from getter */
    public final f getZoomState() {
        return this.zoomState;
    }

    @Override // n5.w1
    public /* bridge */ boolean s0() {
        return super.s0();
    }

    @Override // n5.e0
    public /* bridge */ int v(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return super.v(interfaceC2457w, interfaceC2454v, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v3(a80.f r3, boolean r4, boolean r5, boolean r6, a80.d r7, z30.l<? super u4.e, l30.j0> r8, z30.p<? super u4.e, ? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r9, z30.l<? super u4.e, l30.j0> r10, a80.c r11) {
        /*
            r2 = this;
            java.lang.String r0 = "zoomState"
            kotlin.jvm.internal.s.i(r3, r0)
            java.lang.String r0 = "scrollGesturePropagation"
            kotlin.jvm.internal.s.i(r7, r0)
            java.lang.String r0 = "mouseWheelZoom"
            kotlin.jvm.internal.s.i(r11, r0)
            a80.f r0 = r2.zoomState
            boolean r0 = kotlin.jvm.internal.s.e(r0, r3)
            if (r0 != 0) goto L1e
            long r0 = r2.measuredSize
            r3.s(r0)
            r2.zoomState = r3
        L1e:
            r2.zoomEnabled = r4
            r2.enableOneFingerZoom = r5
            r2.scrollGesturePropagation = r7
            r2.snapBackEnabled = r6
            r3 = 0
            r4 = 1
            if (r8 != 0) goto L2c
            r5 = r4
            goto L2d
        L2c:
            r5 = r3
        L2d:
            z30.l<? super u4.e, l30.j0> r6 = r2.onTap
            if (r6 != 0) goto L33
            r6 = r4
            goto L34
        L33:
            r6 = r3
        L34:
            if (r5 != r6) goto L50
            if (r9 != 0) goto L3a
            r5 = r4
            goto L3b
        L3a:
            r5 = r3
        L3b:
            z30.p<? super u4.e, ? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r6 = r2.onDoubleTap
            if (r6 != 0) goto L41
            r6 = r4
            goto L42
        L41:
            r6 = r3
        L42:
            if (r5 != r6) goto L50
            if (r10 != 0) goto L48
            r5 = r4
            goto L49
        L48:
            r5 = r3
        L49:
            z30.l<? super u4.e, l30.j0> r6 = r2.onLongPress
            if (r6 != 0) goto L4e
            r3 = r4
        L4e:
            if (r5 == r3) goto L55
        L50:
            h5.v0 r3 = r2.pointerInputNode
            r3.a1()
        L55:
            r2.onTap = r8
            r2.onDoubleTap = r9
            r2.onLongPress = r10
            r2.mouseWheelZoom = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a80.l.v3(a80.f, boolean, boolean, boolean, a80.d, z30.l, z30.p, z30.l, a80.c):void");
    }
}
