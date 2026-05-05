package kotlin;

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

/* JADX INFO: renamed from: p3.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Lp3/m0;", "Lp3/m;", "Ll6/i;", "defaultElevation", "pressedElevation", "disabledElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Lr2/k;", "interactionSource", "Lz3/t5;", "a", "(ZLr2/k;Lz3/q;I)Lz3/t5;", "F", "b", "c", "d", "e", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2713m0 implements InterfaceC2712m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float defaultElevation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float pressedElevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float disabledElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float hoveredElevation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float focusedElevation;

    /* JADX INFO: renamed from: p3.m0$a */
    /* JADX INFO: compiled from: Button.kt */
    @f(c = "androidx.compose.material.DefaultButtonElevation$elevation$1$1", f = "Button.kt", l = {504}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f60563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<j> f60564c;

        /* JADX INFO: renamed from: p3.m0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Button.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0931a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<j> f60565a;

            C0931a(SnapshotStateList<j> snapshotStateList) {
                this.f60565a = snapshotStateList;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super j0> continuation) {
                if (jVar instanceof r2.h) {
                    this.f60565a.add(jVar);
                } else if (jVar instanceof i) {
                    this.f60565a.remove(((i) jVar).getEnter());
                } else if (jVar instanceof e) {
                    this.f60565a.add(jVar);
                } else if (jVar instanceof r2.f) {
                    this.f60565a.remove(((r2.f) jVar).getFocus());
                } else if (jVar instanceof o.b) {
                    this.f60565a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f60565a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f60565a.remove(((o.a) jVar).getPress());
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, SnapshotStateList<j> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60563b = kVar;
            this.f60564c = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f60563b, this.f60564c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60562a;
            if (i11 == 0) {
                v.b(obj);
                g<j> gVarC = this.f60563b.c();
                C0931a c0931a = new C0931a(this.f60564c);
                this.f60562a = 1;
                if (gVarC.collect(c0931a, this) == objF) {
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

    /* JADX INFO: renamed from: p3.m0$b */
    /* JADX INFO: compiled from: Button.kt */
    @f(c = "androidx.compose.material.DefaultButtonElevation$elevation$2$1", f = "Button.kt", l = {551, 560}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2.b<l6.i, i2.o> f60567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f60568c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f60569d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C2713m0 f60570e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ j f60571f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i2.b<l6.i, i2.o> bVar, float f11, boolean z11, C2713m0 c2713m0, j jVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f60567b = bVar;
            this.f60568c = f11;
            this.f60569d = z11;
            this.f60570e = c2713m0;
            this.f60571f = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f60567b, this.f60568c, this.f60569d, this.f60570e, this.f60571f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (r7.x(r1, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009d, code lost:
        
            if (kotlin.C2773v1.d(r7, r1, r3, r4, r6) == r0) goto L28;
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
                int r1 = r6.f60566a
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
                i2.b<l6.i, i2.o> r7 = r6.f60567b
                java.lang.Object r7 = r7.n()
                l6.i r7 = (l6.i) r7
                float r7 = r7.getValue()
                float r1 = r6.f60568c
                boolean r7 = l6.i.l(r7, r1)
                if (r7 != 0) goto La0
                boolean r7 = r6.f60569d
                if (r7 != 0) goto L48
                i2.b<l6.i, i2.o> r7 = r6.f60567b
                float r1 = r6.f60568c
                l6.i r1 = l6.i.d(r1)
                r6.f60566a = r3
                java.lang.Object r7 = r7.x(r1, r6)
                if (r7 != r0) goto La0
                goto L9f
            L48:
                i2.b<l6.i, i2.o> r7 = r6.f60567b
                java.lang.Object r7 = r7.n()
                l6.i r7 = (l6.i) r7
                float r7 = r7.getValue()
                p3.m0 r1 = r6.f60570e
                float r1 = kotlin.C2713m0.d(r1)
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
                p3.m0 r1 = r6.f60570e
                float r1 = kotlin.C2713m0.c(r1)
                boolean r1 = l6.i.l(r7, r1)
                if (r1 == 0) goto L80
                r2.h r3 = new r2.h
                r3.<init>()
                goto L91
            L80:
                p3.m0 r1 = r6.f60570e
                float r1 = kotlin.C2713m0.b(r1)
                boolean r7 = l6.i.l(r7, r1)
                if (r7 == 0) goto L91
                r2.e r3 = new r2.e
                r3.<init>()
            L91:
                i2.b<l6.i, i2.o> r7 = r6.f60567b
                float r1 = r6.f60568c
                r2.j r4 = r6.f60571f
                r6.f60566a = r2
                java.lang.Object r7 = kotlin.C2773v1.d(r7, r1, r3, r4, r6)
                if (r7 != r0) goto La0
            L9f:
                return r0
            La0:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2713m0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ C2713m0(float f11, float f12, float f13, float f14, float f15, DefaultConstructorMarker defaultConstructorMarker) {
        this(f11, f12, f13, f14, f15);
    }

    @Override // kotlin.InterfaceC2712m
    public InterfaceC3928t5<l6.i> a(boolean z11, k kVar, InterfaceC3901q interfaceC3901q, int i11) {
        i2.b bVar;
        interfaceC3901q.Y(-1588756907);
        if (C3804c0.m()) {
            C3804c0.q(-1588756907, i11, -1, "androidx.compose.material.DefaultButtonElevation.elevation (Button.kt:500)");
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
        interfaceC3901q.R();
        return interfaceC3928t5I;
    }

    private C2713m0(float f11, float f12, float f13, float f14, float f15) {
        this.defaultElevation = f11;
        this.pressedElevation = f12;
        this.disabledElevation = f13;
        this.hoveredElevation = f14;
        this.focusedElevation = f15;
    }
}
