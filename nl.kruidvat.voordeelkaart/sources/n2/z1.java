package n2;

import android.view.View;
import com.adyen.threeds2.R;
import kotlin.C2375b0;
import kotlin.C3837g5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o4.m;

/* JADX INFO: compiled from: Magnifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0091\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u0085\u0001\u0010\u001f\u001a\u00020\f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00102\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\u001cJ\u000f\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010\u001cJ\u000f\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010\u001cJ\u0013\u0010%\u001a\u00020\f*\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0013\u0010,\u001a\u00020\f*\u00020+H\u0016¢\u0006\u0004\b,\u0010-R.\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R0\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010/\u001a\u0004\b5\u00101\"\u0004\b6\u00103R0\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010/\u001a\u0004\b8\u00101\"\u0004\b9\u00103R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010;\u001a\u0004\bM\u0010=\"\u0004\bN\u0010?R\"\u0010\u0015\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010;\u001a\u0004\bP\u0010=\"\u0004\bQ\u0010?R\"\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010A\u001a\u0004\bS\u0010C\"\u0004\bT\u0010ER\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR/\u0010k\u001a\u0004\u0018\u00010'2\b\u0010e\u001a\u0004\u0018\u00010'8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010*R\u001e\u0010o\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010GR\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u001e\u0010y\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010{\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bz\u0010I¨\u0006|"}, d2 = {"Ln2/z1;", "Lo4/m$c;", "Ln5/v;", "Ln5/t;", "Ln5/a2;", "Ln5/k1;", "Lkotlin/Function1;", "Ll6/e;", "Lu4/e;", "sourceCenter", "magnifierCenter", "Ll6/l;", "Ll30/j0;", "onSizeChanged", "", "zoom", "", "useTextDefault", "size", "Ll6/i;", "cornerRadius", "elevation", "clippingEnabled", "Ln2/m2;", "platformMagnifierFactory", "<init>", "(Lz30/l;Lz30/l;Lz30/l;FZJFFZLn2/m2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "i3", "()V", "l3", "m3", "k3", "(Lz30/l;Lz30/l;FZJFFZLz30/l;Ln2/m2;)V", "I2", "J2", "M0", "Lx4/c;", "l", "(Lx4/c;)V", "Ll5/a0;", "coordinates", "s", "(Ll5/a0;)V", "Lu5/i0;", "s2", "(Lu5/i0;)V", "p", "Lz30/l;", "getSourceCenter", "()Lz30/l;", "setSourceCenter", "(Lz30/l;)V", "q", "getMagnifierCenter", "setMagnifierCenter", "r", "getOnSizeChanged", "setOnSizeChanged", "x", "F", "getZoom", "()F", "setZoom", "(F)V", "y", "Z", "getUseTextDefault", "()Z", "setUseTextDefault", "(Z)V", "A", "J", "getSize-MYxV2XQ", "()J", "setSize-EaSLcWc", "(J)V", "B", "getCornerRadius-D9Ej5fM", "setCornerRadius-0680j_4", "C", "getElevation-D9Ej5fM", "setElevation-0680j_4", m20.a.f49006c, "getClippingEnabled", "setClippingEnabled", "E", "Ln2/m2;", "getPlatformMagnifierFactory", "()Ln2/m2;", "setPlatformMagnifierFactory", "(Ln2/m2;)V", "Landroid/view/View;", "Landroid/view/View;", "view", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Ll6/e;", "density", "Ln2/l2;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Ln2/l2;", "magnifier", "<set-?>", "M", "Lz3/i2;", "K0", "()Ll5/a0;", "j3", "layoutCoordinates", "Lz3/t5;", "N", "Lz3/t5;", "anchorPositionInRootState", "Q", "sourceCenterInRoot", "Ll6/s;", "X", "Ll6/s;", "previousSize", "Lh70/g;", "Y", "Lh70/g;", "drawSignalChannel", "f3", "anchorPositionInRoot", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z1 extends m.c implements n5.v, n5.t, n5.a2, n5.k1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private float cornerRadius;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private float elevation;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private boolean clippingEnabled;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private m2 platformMagnifierFactory;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private View view;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private l6.e density;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private l2 magnifier;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final InterfaceC3848i2 layoutCoordinates;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private InterfaceC3928t5<u4.e> anchorPositionInRootState;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private long sourceCenterInRoot;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private l6.s previousSize;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private h70.g<l30.j0> drawSignalChannel;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super l6.e, u4.e> sourceCenter;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super l6.e, u4.e> magnifierCenter;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super l6.l, l30.j0> onSizeChanged;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private float zoom;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean useTextDefault;

    /* JADX INFO: compiled from: Magnifier.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.MagnifierNode$onAttach$1", f = "Magnifier.android.kt", l = {382, 386}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50862a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 l(long j11) {
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return z1.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
        
            if (kotlin.C3791a2.b(r5, r4) == r0) goto L20;
         */
        /* JADX WARN: Path cross not found for [B:13:0x0029, B:16:0x0032], limit reached: 23 */
        /* JADX WARN: Path cross not found for [B:16:0x0032, B:13:0x0029], limit reached: 23 */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0038 -> B:11:0x0021). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0045 -> B:21:0x0048). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r4.f50862a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r5)
                goto L48
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                l30.v.b(r5)
                goto L32
            L1e:
                l30.v.b(r5)
            L21:
                n2.z1 r5 = n2.z1.this
                h70.g r5 = n2.z1.c3(r5)
                if (r5 == 0) goto L32
                r4.f50862a = r3
                java.lang.Object r5 = r5.h(r4)
                if (r5 != r0) goto L32
                goto L47
            L32:
                n2.z1 r5 = n2.z1.this
                n2.l2 r5 = n2.z1.d3(r5)
                if (r5 == 0) goto L21
                n2.y1 r5 = new n2.y1
                r5.<init>()
                r4.f50862a = r2
                java.lang.Object r5 = kotlin.C3791a2.b(r5, r4)
                if (r5 != r0) goto L48
            L47:
                return r0
            L48:
                n2.z1 r5 = n2.z1.this
                n2.l2 r5 = n2.z1.d3(r5)
                if (r5 == 0) goto L21
                r5.c()
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: n2.z1.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ z1(z30.l lVar, z30.l lVar2, z30.l lVar3, float f11, boolean z11, long j11, float f12, float f13, boolean z12, m2 m2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, lVar2, lVar3, f11, z11, j11, f12, f13, z12, m2Var);
    }

    private final InterfaceC2371a0 K0() {
        return (InterfaceC2371a0) this.layoutCoordinates.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.e e3(z1 z1Var) {
        return u4.e.d(z1Var.sourceCenterInRoot);
    }

    private final long f3() {
        if (this.anchorPositionInRootState == null) {
            this.anchorPositionInRootState = C3837g5.e(new z30.a() { // from class: n2.x1
                @Override // z30.a
                public final Object invoke() {
                    return z1.g3(this.f50840a);
                }
            });
        }
        InterfaceC3928t5<u4.e> interfaceC3928t5 = this.anchorPositionInRootState;
        return interfaceC3928t5 != null ? interfaceC3928t5.getValue().getPackedValue() : u4.e.INSTANCE.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.e g3(z1 z1Var) {
        InterfaceC2371a0 interfaceC2371a0K0 = z1Var.K0();
        return u4.e.d(interfaceC2371a0K0 != null ? C2375b0.h(interfaceC2371a0K0) : u4.e.INSTANCE.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h3(z1 z1Var) {
        z1Var.l3();
        return l30.j0.f45804a;
    }

    private final void i3() {
        l2 l2Var = this.magnifier;
        if (l2Var != null) {
            l2Var.dismiss();
        }
        View viewA = this.view;
        if (viewA == null) {
            viewA = n5.l.a(this);
        }
        View view = viewA;
        this.view = view;
        l6.e eVarM = this.density;
        if (eVarM == null) {
            eVarM = n5.k.m(this);
        }
        l6.e eVar = eVarM;
        this.density = eVar;
        this.magnifier = this.platformMagnifierFactory.b(view, this.useTextDefault, this.size, this.cornerRadius, this.elevation, this.clippingEnabled, eVar, this.zoom);
        m3();
    }

    private final void j3(InterfaceC2371a0 interfaceC2371a0) {
        this.layoutCoordinates.setValue(interfaceC2371a0);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void l3() {
        /*
            r9 = this;
            l6.e r0 = r9.density
            if (r0 != 0) goto La
            l6.e r0 = n5.k.m(r9)
            r9.density = r0
        La:
            z30.l<? super l6.e, u4.e> r1 = r9.sourceCenter
            java.lang.Object r1 = r1.invoke(r0)
            u4.e r1 = (u4.e) r1
            long r1 = r1.getPackedValue()
            r3 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r5 = r1 & r3
            r7 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L83
            long r5 = r9.f3()
            long r5 = r5 & r3
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L83
            long r5 = r9.f3()
            long r1 = u4.e.q(r5, r1)
            r9.sourceCenterInRoot = r1
            z30.l<? super l6.e, u4.e> r1 = r9.magnifierCenter
            if (r1 == 0) goto L66
            java.lang.Object r0 = r1.invoke(r0)
            u4.e r0 = (u4.e) r0
            long r0 = r0.getPackedValue()
            u4.e r0 = u4.e.d(r0)
            long r1 = r0.getPackedValue()
            long r1 = r1 & r3
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 == 0) goto L55
            goto L56
        L55:
            r0 = 0
        L56:
            if (r0 == 0) goto L66
            long r0 = r0.getPackedValue()
            long r2 = r9.f3()
            long r0 = u4.e.q(r2, r0)
        L64:
            r5 = r0
            goto L6d
        L66:
            u4.e$a r0 = u4.e.INSTANCE
            long r0 = r0.b()
            goto L64
        L6d:
            n2.l2 r0 = r9.magnifier
            if (r0 != 0) goto L74
            r9.i3()
        L74:
            n2.l2 r2 = r9.magnifier
            if (r2 == 0) goto L7f
            long r3 = r9.sourceCenterInRoot
            float r7 = r9.zoom
            r2.a(r3, r5, r7)
        L7f:
            r9.m3()
            return
        L83:
            u4.e$a r0 = u4.e.INSTANCE
            long r0 = r0.b()
            r9.sourceCenterInRoot = r0
            n2.l2 r0 = r9.magnifier
            if (r0 == 0) goto L92
            r0.dismiss()
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.z1.l3():void");
    }

    private final void m3() {
        l6.e eVar;
        l2 l2Var = this.magnifier;
        if (l2Var == null || (eVar = this.density) == null || l6.s.d(l2Var.b(), this.previousSize)) {
            return;
        }
        z30.l<? super l6.l, l30.j0> lVar = this.onSizeChanged;
        if (lVar != null) {
            lVar.invoke(l6.l.c(eVar.b0(l6.t.e(l2Var.b()))));
        }
        this.previousSize = l6.s.b(l2Var.b());
    }

    @Override // o4.m.c
    public void I2() {
        M0();
        this.drawSignalChannel = h70.j.b(0, null, null, 7, null);
        f70.k.d(y2(), null, f70.q0.UNDISPATCHED, new a(null), 1, null);
    }

    @Override // o4.m.c
    public void J2() {
        l2 l2Var = this.magnifier;
        if (l2Var != null) {
            l2Var.dismiss();
        }
        this.magnifier = null;
    }

    @Override // n5.k1
    public void M0() {
        n5.l1.a(this, new z30.a() { // from class: n2.v1
            @Override // z30.a
            public final Object invoke() {
                return z1.h3(this.f50828a);
            }
        });
    }

    public final void k3(z30.l<? super l6.e, u4.e> sourceCenter, z30.l<? super l6.e, u4.e> magnifierCenter, float zoom, boolean useTextDefault, long size, float cornerRadius, float elevation, boolean clippingEnabled, z30.l<? super l6.l, l30.j0> onSizeChanged, m2 platformMagnifierFactory) {
        float f11 = this.zoom;
        long j11 = this.size;
        float f12 = this.cornerRadius;
        boolean z11 = this.useTextDefault;
        float f13 = this.elevation;
        boolean z12 = this.clippingEnabled;
        m2 m2Var = this.platformMagnifierFactory;
        View view = this.view;
        l6.e eVar = this.density;
        this.sourceCenter = sourceCenter;
        this.magnifierCenter = magnifierCenter;
        this.zoom = zoom;
        this.useTextDefault = useTextDefault;
        this.size = size;
        this.cornerRadius = cornerRadius;
        this.elevation = elevation;
        this.clippingEnabled = clippingEnabled;
        this.onSizeChanged = onSizeChanged;
        this.platformMagnifierFactory = platformMagnifierFactory;
        View viewA = n5.l.a(this);
        l6.e eVarM = n5.k.m(this);
        if (this.magnifier != null && ((!a2.a(zoom, f11) && !platformMagnifierFactory.a()) || !l6.l.h(size, j11) || !l6.i.l(cornerRadius, f12) || !l6.i.l(elevation, f13) || useTextDefault != z11 || clippingEnabled != z12 || !kotlin.jvm.internal.s.e(platformMagnifierFactory, m2Var) || !kotlin.jvm.internal.s.e(viewA, view) || !kotlin.jvm.internal.s.e(eVarM, eVar))) {
            i3();
        }
        l3();
    }

    @Override // n5.t
    public void l(x4.c cVar) {
        cVar.q2();
        h70.g<l30.j0> gVar = this.drawSignalChannel;
        if (gVar != null) {
            h70.k.b(gVar.a(l30.j0.f45804a));
        }
    }

    @Override // n5.v
    public void s(InterfaceC2371a0 coordinates) {
        j3(coordinates);
    }

    @Override // n5.a2
    public void s2(u5.i0 i0Var) {
        i0Var.b(a2.b(), new z30.a() { // from class: n2.w1
            @Override // z30.a
            public final Object invoke() {
                return z1.e3(this.f50832a);
            }
        });
    }

    private z1(z30.l<? super l6.e, u4.e> lVar, z30.l<? super l6.e, u4.e> lVar2, z30.l<? super l6.l, l30.j0> lVar3, float f11, boolean z11, long j11, float f12, float f13, boolean z12, m2 m2Var) {
        this.sourceCenter = lVar;
        this.magnifierCenter = lVar2;
        this.onSizeChanged = lVar3;
        this.zoom = f11;
        this.useTextDefault = z11;
        this.size = j11;
        this.cornerRadius = f12;
        this.elevation = f13;
        this.clippingEnabled = z12;
        this.platformMagnifierFactory = m2Var;
        this.layoutCoordinates = C3837g5.i(null, C3837g5.k());
        this.sourceCenterInRoot = u4.e.INSTANCE.b();
    }
}
