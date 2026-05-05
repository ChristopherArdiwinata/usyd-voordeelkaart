package kotlin;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.adjust.sdk.network.ErrorCodes;
import com.adyen.threeds2.R;
import f70.o0;
import i2.o3;
import i70.g;
import i70.h;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l30.v;
import l4.SnapshotStateList;
import r2.e;
import r2.i;
import r2.j;
import r2.k;
import r2.o;
import z30.p;

/* JADX INFO: renamed from: v3.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0011\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001c"}, d2 = {"Lv3/s0;", "", "Ll6/i;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "<init>", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Lr2/k;", "interactionSource", "Lz3/t5;", "d", "(ZLr2/k;Lz3/q;I)Lz3/t5;", "e", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "F", "b", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3486s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float defaultElevation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float pressedElevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float focusedElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float hoveredElevation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float disabledElevation;

    /* JADX INFO: renamed from: v3.s0$a */
    /* JADX INFO: compiled from: Button.kt */
    @f(c = "androidx.compose.material3.ButtonElevation$animateElevation$1$1", f = "Button.kt", l = {951}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f79280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f79281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<j> f79282c;

        /* JADX INFO: renamed from: v3.s0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Button.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1169a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<j> f79283a;

            C1169a(SnapshotStateList<j> snapshotStateList) {
                this.f79283a = snapshotStateList;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super j0> continuation) {
                if (jVar instanceof r2.h) {
                    this.f79283a.add(jVar);
                } else if (jVar instanceof i) {
                    this.f79283a.remove(((i) jVar).getEnter());
                } else if (jVar instanceof e) {
                    this.f79283a.add(jVar);
                } else if (jVar instanceof r2.f) {
                    this.f79283a.remove(((r2.f) jVar).getFocus());
                } else if (jVar instanceof o.b) {
                    this.f79283a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f79283a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f79283a.remove(((o.a) jVar).getPress());
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, SnapshotStateList<j> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f79281b = kVar;
            this.f79282c = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f79281b, this.f79282c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f79280a;
            if (i11 == 0) {
                v.b(obj);
                g<j> gVarC = this.f79281b.c();
                C1169a c1169a = new C1169a(this.f79282c);
                this.f79280a = 1;
                if (gVarC.collect(c1169a, this) == objF) {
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

    /* JADX INFO: renamed from: v3.s0$b */
    /* JADX INFO: compiled from: Button.kt */
    @f(c = "androidx.compose.material3.ButtonElevation$animateElevation$2$1", f = "Button.kt", l = {DescriptorProtos.Edition.EDITION_PROTO2_VALUE, ErrorCodes.IO_EXCEPTION}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f79284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2.b<l6.i, i2.o> f79285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f79286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f79287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C3486s0 f79288e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ j f79289f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i2.b<l6.i, i2.o> bVar, float f11, boolean z11, C3486s0 c3486s0, j jVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f79285b = bVar;
            this.f79286c = f11;
            this.f79287d = z11;
            this.f79288e = c3486s0;
            this.f79289f = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f79285b, this.f79286c, this.f79287d, this.f79288e, this.f79289f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (r7.x(r1, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009d, code lost:
        
            if (w3.k1.d(r7, r1, r3, r4, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x009f, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f79284a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                l30.v.b(r7)
                goto La0
            L1c:
                l30.v.b(r7)
                i2.b<l6.i, i2.o> r7 = r6.f79285b
                java.lang.Object r7 = r7.n()
                l6.i r7 = (l6.i) r7
                float r7 = r7.getValue()
                float r1 = r6.f79286c
                boolean r7 = l6.i.l(r7, r1)
                if (r7 != 0) goto La0
                boolean r7 = r6.f79287d
                if (r7 != 0) goto L48
                i2.b<l6.i, i2.o> r7 = r6.f79285b
                float r1 = r6.f79286c
                l6.i r1 = l6.i.d(r1)
                r6.f79284a = r3
                java.lang.Object r7 = r7.x(r1, r6)
                if (r7 != r0) goto La0
                goto L9f
            L48:
                i2.b<l6.i, i2.o> r7 = r6.f79285b
                java.lang.Object r7 = r7.n()
                l6.i r7 = (l6.i) r7
                float r7 = r7.getValue()
                v3.s0 r1 = r6.f79288e
                float r1 = kotlin.C3486s0.c(r1)
                boolean r1 = l6.i.l(r7, r1)
                r3 = 0
                if (r1 == 0) goto L6e
                r2.o$b r7 = new r2.o$b
                u4.e$a r1 = u4.e.INSTANCE
                long r4 = r1.c()
                r7.<init>(r4, r3)
                r3 = r7
                goto L91
            L6e:
                v3.s0 r1 = r6.f79288e
                float r1 = kotlin.C3486s0.b(r1)
                boolean r1 = l6.i.l(r7, r1)
                if (r1 == 0) goto L80
                r2.h r3 = new r2.h
                r3.<init>()
                goto L91
            L80:
                v3.s0 r1 = r6.f79288e
                float r1 = kotlin.C3486s0.a(r1)
                boolean r7 = l6.i.l(r7, r1)
                if (r7 == 0) goto L91
                r2.e r3 = new r2.e
                r3.<init>()
            L91:
                i2.b<l6.i, i2.o> r7 = r6.f79285b
                float r1 = r6.f79286c
                r2.j r4 = r6.f79289f
                r6.f79284a = r2
                java.lang.Object r7 = w3.k1.d(r7, r1, r3, r4, r6)
                if (r7 != r0) goto La0
            L9f:
                return r0
            La0:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3486s0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ C3486s0(float f11, float f12, float f13, float f14, float f15, DefaultConstructorMarker defaultConstructorMarker) {
        this(f11, f12, f13, f14, f15);
    }

    private final InterfaceC3928t5<l6.i> d(boolean z11, k kVar, InterfaceC3901q interfaceC3901q, int i11) {
        i2.b bVar;
        if (C3804c0.m()) {
            C3804c0.q(-1312510462, i11, -1, "androidx.compose.material3.ButtonElevation.animateElevation (Button.kt:947)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = C3837g5.f();
            interfaceC3901q.w(objE);
        }
        SnapshotStateList snapshotStateList = (SnapshotStateList) objE;
        boolean z12 = true;
        boolean z13 = (((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.X(kVar)) || (i11 & 48) == 32;
        Object objE2 = interfaceC3901q.E();
        if (z13 || objE2 == companion.a()) {
            objE2 = new a(kVar, snapshotStateList, null);
            interfaceC3901q.w(objE2);
        }
        C3833g1.f(kVar, (p) objE2, interfaceC3901q, (i11 >> 3) & 14);
        j jVar = (j) u.G0(snapshotStateList);
        float f11 = !z11 ? this.disabledElevation : jVar instanceof o.b ? this.pressedElevation : jVar instanceof r2.h ? this.hoveredElevation : jVar instanceof e ? this.focusedElevation : this.defaultElevation;
        Object objE3 = interfaceC3901q.E();
        if (objE3 == companion.a()) {
            Object bVar2 = new i2.b(l6.i.d(f11), o3.N(l6.i.INSTANCE), null, null, 12, null);
            interfaceC3901q.w(bVar2);
            objE3 = bVar2;
        }
        i2.b bVar3 = (i2.b) objE3;
        l6.i iVarD = l6.i.d(f11);
        boolean zG = interfaceC3901q.G(bVar3) | interfaceC3901q.c(f11) | ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.b(z11)) || (i11 & 6) == 4);
        if ((((i11 & 896) ^ 384) <= 256 || !interfaceC3901q.X(this)) && (i11 & 384) != 256) {
            z12 = false;
        }
        boolean zG2 = zG | z12 | interfaceC3901q.G(jVar);
        Object objE4 = interfaceC3901q.E();
        if (zG2 || objE4 == companion.a()) {
            bVar = bVar3;
            Object bVar4 = new b(bVar, f11, z11, this, jVar, null);
            interfaceC3901q.w(bVar4);
            objE4 = bVar4;
        } else {
            bVar = bVar3;
        }
        C3833g1.f(iVarD, (p) objE4, interfaceC3901q, 0);
        InterfaceC3928t5<l6.i> interfaceC3928t5I = bVar.i();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5I;
    }

    public final InterfaceC3928t5<l6.i> e(boolean z11, k kVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-2045116089, i11, -1, "androidx.compose.material3.ButtonElevation.shadowElevation (Button.kt:939)");
        }
        InterfaceC3928t5<l6.i> interfaceC3928t5D = d(z11, kVar, interfaceC3901q, i11 & 1022);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5D;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof C3486s0)) {
            return false;
        }
        C3486s0 c3486s0 = (C3486s0) other;
        return l6.i.l(this.defaultElevation, c3486s0.defaultElevation) && l6.i.l(this.pressedElevation, c3486s0.pressedElevation) && l6.i.l(this.focusedElevation, c3486s0.focusedElevation) && l6.i.l(this.hoveredElevation, c3486s0.hoveredElevation) && l6.i.l(this.disabledElevation, c3486s0.disabledElevation);
    }

    public int hashCode() {
        return (((((((l6.i.m(this.defaultElevation) * 31) + l6.i.m(this.pressedElevation)) * 31) + l6.i.m(this.focusedElevation)) * 31) + l6.i.m(this.hoveredElevation)) * 31) + l6.i.m(this.disabledElevation);
    }

    private C3486s0(float f11, float f12, float f13, float f14, float f15) {
        this.defaultElevation = f11;
        this.pressedElevation = f12;
        this.focusedElevation = f13;
        this.hoveredElevation = f14;
        this.disabledElevation = f15;
    }
}
