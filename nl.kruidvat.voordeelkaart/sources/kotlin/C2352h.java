package kotlin;

import com.adyen.threeds2.R;
import f70.b2;
import f70.o0;
import f70.p0;
import i70.g;
import i70.h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import l30.j0;
import l30.v;
import p30.i;
import q30.b;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: j70.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003Bc\u0012.\u0010\t\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0018\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0094@¢\u0006\u0004\b\u0018\u0010\u0019R<\u0010\t\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lj70/h;", "T", "R", "Lj70/f;", "Lkotlin/Function3;", "Li70/h;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "transform", "Li70/g;", "flow", "Lp30/h;", "context", "", "capacity", "Lh70/a;", "onBufferOverflow", "<init>", "(Lz30/q;Li70/g;Lp30/h;ILh70/a;)V", "Lj70/d;", "j", "(Lp30/h;ILh70/a;)Lj70/d;", "collector", "r", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Lz30/q;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2352h<T, R> extends AbstractC2350f<T, R> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final q<h<? super R>, T, Continuation<? super j0>, Object> transform;

    /* JADX INFO: renamed from: j70.h$a */
    /* JADX INFO: compiled from: Merge.kt */
    @f(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", l = {23}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f41496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2352h<T, R> f41497c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h<R> f41498d;

        /* JADX INFO: renamed from: j70.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Merge.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0581a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n0<b2> f41499a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o0 f41500b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ C2352h<T, R> f41501c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ h<R> f41502d;

            /* JADX INFO: renamed from: j70.h$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Merge.kt */
            @f(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", l = {30}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
            static final class C0582a extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f41503a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2352h<T, R> f41504b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ h<R> f41505c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ T f41506d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0582a(C2352h<T, R> c2352h, h<? super R> hVar, T t11, Continuation<? super C0582a> continuation) {
                    super(2, continuation);
                    this.f41504b = c2352h;
                    this.f41505c = hVar;
                    this.f41506d = t11;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C0582a(this.f41504b, this.f41505c, this.f41506d, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0582a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f41503a;
                    if (i11 == 0) {
                        v.b(obj);
                        q qVar = ((C2352h) this.f41504b).transform;
                        h<R> hVar = this.f41505c;
                        T t11 = this.f41506d;
                        this.f41503a = 1;
                        if (qVar.invoke(hVar, t11, this) == objF) {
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

            /* JADX INFO: renamed from: j70.h$a$a$b */
            /* JADX INFO: compiled from: Merge.kt */
            @f(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", f = "Merge.kt", l = {26}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class b extends d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f41507a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f41508b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f41509c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                /* synthetic */ Object f41510d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ C0581a<T> f41511e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                int f41512f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(C0581a<? super T> c0581a, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f41511e = c0581a;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f41510d = obj;
                    this.f41512f |= Integer.MIN_VALUE;
                    return this.f41511e.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C0581a(n0<b2> n0Var, o0 o0Var, C2352h<T, R> c2352h, h<? super R> hVar) {
                this.f41499a = n0Var;
                this.f41500b = o0Var;
                this.f41501c = c2352h;
                this.f41502d = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r8, kotlin.coroutines.Continuation<? super l30.j0> r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof kotlin.C2352h.a.C0581a.b
                    if (r0 == 0) goto L13
                    r0 = r9
                    j70.h$a$a$b r0 = (kotlin.C2352h.a.C0581a.b) r0
                    int r1 = r0.f41512f
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f41512f = r1
                    goto L18
                L13:
                    j70.h$a$a$b r0 = new j70.h$a$a$b
                    r0.<init>(r7, r9)
                L18:
                    java.lang.Object r9 = r0.f41510d
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f41512f
                    r3 = 1
                    if (r2 == 0) goto L3b
                    if (r2 != r3) goto L33
                    java.lang.Object r8 = r0.f41509c
                    f70.b2 r8 = (f70.b2) r8
                    java.lang.Object r8 = r0.f41508b
                    java.lang.Object r0 = r0.f41507a
                    j70.h$a$a r0 = (kotlin.C2352h.a.C0581a) r0
                    l30.v.b(r9)
                    goto L5e
                L33:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L3b:
                    l30.v.b(r9)
                    kotlin.jvm.internal.n0<f70.b2> r9 = r7.f41499a
                    T r9 = r9.f45123a
                    f70.b2 r9 = (f70.b2) r9
                    if (r9 == 0) goto L5d
                    kotlinx.coroutines.flow.internal.ChildCancelledException r2 = new kotlinx.coroutines.flow.internal.ChildCancelledException
                    r2.<init>()
                    r9.k(r2)
                    r0.f41507a = r7
                    r0.f41508b = r8
                    r0.f41509c = r9
                    r0.f41512f = r3
                    java.lang.Object r9 = r9.X0(r0)
                    if (r9 != r1) goto L5d
                    return r1
                L5d:
                    r0 = r7
                L5e:
                    kotlin.jvm.internal.n0<f70.b2> r9 = r0.f41499a
                    f70.o0 r1 = r0.f41500b
                    f70.q0 r3 = f70.q0.UNDISPATCHED
                    j70.h$a$a$a r4 = new j70.h$a$a$a
                    j70.h<T, R> r2 = r0.f41501c
                    i70.h<R> r0 = r0.f41502d
                    r5 = 0
                    r4.<init>(r2, r0, r8, r5)
                    r5 = 1
                    r6 = 0
                    r2 = 0
                    f70.b2 r8 = f70.i.d(r1, r2, r3, r4, r5, r6)
                    r9.f45123a = r8
                    l30.j0 r8 = l30.j0.f45804a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2352h.a.C0581a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(C2352h<T, R> c2352h, h<? super R> hVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f41497c = c2352h;
            this.f41498d = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f41497c, this.f41498d, continuation);
            aVar.f41496b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to j70.h$a for r7v1 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r7.f41495a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                l30.v.b(r8)
                goto L37
            Lf:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L17:
                l30.v.b(r8)
                java.lang.Object r8 = r7.f41496b
                f70.o0 r8 = (f70.o0) r8
                kotlin.jvm.internal.n0 r1 = new kotlin.jvm.internal.n0
                r1.<init>()
                j70.h<T, R> r3 = r7.f41497c
                i70.g<S> r4 = r3.flow
                j70.h$a$a r5 = new j70.h$a$a
                i70.h<R> r6 = r7.f41498d
                r5.<init>(r1, r8, r3, r6)
                r7.f41495a = r2
                java.lang.Object r8 = r4.collect(r5, r7)
                if (r8 != r0) goto L37
                return r0
            L37:
                l30.j0 r8 = l30.j0.f45804a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2352h.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ C2352h(q qVar, g gVar, p30.h hVar, int i11, h70.a aVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(qVar, gVar, (i12 & 4) != 0 ? i.f60821a : hVar, (i12 & 8) != 0 ? -2 : i11, (i12 & 16) != 0 ? h70.a.SUSPEND : aVar);
    }

    @Override // kotlin.AbstractC2348d
    protected AbstractC2348d<R> j(p30.h context, int capacity, h70.a onBufferOverflow) {
        return new C2352h(this.transform, this.flow, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC2350f
    protected Object r(h<? super R> hVar, Continuation<? super j0> continuation) {
        Object objF = p0.f(new a(this, hVar, null), continuation);
        return objF == b.f() ? objF : j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2352h(q<? super h<? super R>, ? super T, ? super Continuation<? super j0>, ? extends Object> qVar, g<? extends T> gVar, p30.h hVar, int i11, h70.a aVar) {
        super(gVar, hVar, i11, aVar);
        this.transform = qVar;
    }
}
