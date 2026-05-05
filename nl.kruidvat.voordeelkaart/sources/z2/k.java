package z2;

import com.adyen.threeds2.R;
import f70.b2;
import f70.o0;
import f70.p0;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import n5.d0;
import o4.m;
import z30.p;

/* JADX INFO: compiled from: BringIntoViewResponder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a¨\u0006 "}, d2 = {"Lz2/k;", "Lo4/m$c;", "Lr5/a;", "Ln5/d0;", "Lz2/i;", "responder", "<init>", "(Lz2/i;)V", "Ll5/a0;", "coordinates", "Ll30/j0;", "o", "(Ll5/a0;)V", "childCoordinates", "Lkotlin/Function0;", "Lu4/g;", "boundsProvider", "A1", "(Ll5/a0;Lz30/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "Lz2/i;", "d3", "()Lz2/i;", "setResponder", "", "q", "Z", "D2", "()Z", "shouldAutoInvalidate", "r", "hasBeenPlaced", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k extends m.c implements r5.a, d0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private i responder;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean hasBeenPlaced;

    /* JADX INFO: compiled from: BringIntoViewResponder.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2", f = "BringIntoViewResponder.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lf70/b2;", "<anonymous>", "(Lf70/o0;)Lf70/b2;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super b2>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f91357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f91358b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC2371a0 f91360d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a<u4.g> f91361e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.a<u4.g> f91362f;

        /* JADX INFO: renamed from: z2.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BringIntoViewResponder.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$1", f = "BringIntoViewResponder.kt", l = {183}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C1335a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f91363a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k f91364b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ InterfaceC2371a0 f91365c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ z30.a<u4.g> f91366d;

            /* JADX INFO: renamed from: z2.k$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BringIntoViewResponder.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final /* synthetic */ class C1336a extends kotlin.jvm.internal.p implements z30.a<u4.g> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ k f91367b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ InterfaceC2371a0 f91368c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ z30.a<u4.g> f91369d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C1336a(k kVar, InterfaceC2371a0 interfaceC2371a0, z30.a<u4.g> aVar) {
                    super(0, s.a.class, "localRect", "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
                    this.f91367b = kVar;
                    this.f91368c = interfaceC2371a0;
                    this.f91369d = aVar;
                }

                @Override // z30.a
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final u4.g invoke() {
                    return k.c3(this.f91367b, this.f91368c, this.f91369d);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1335a(k kVar, InterfaceC2371a0 interfaceC2371a0, z30.a<u4.g> aVar, Continuation<? super C1335a> continuation) {
                super(2, continuation);
                this.f91364b = kVar;
                this.f91365c = interfaceC2371a0;
                this.f91366d = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C1335a(this.f91364b, this.f91365c, this.f91366d, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C1335a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f91363a;
                if (i11 == 0) {
                    v.b(obj);
                    i responder = this.f91364b.getResponder();
                    C1336a c1336a = new C1336a(this.f91364b, this.f91365c, this.f91366d);
                    this.f91363a = 1;
                    if (responder.u1(c1336a, this) == objF) {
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

        /* JADX INFO: compiled from: BringIntoViewResponder.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$2", f = "BringIntoViewResponder.kt", l = {191}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f91370a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k f91371b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z30.a<u4.g> f91372c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(k kVar, z30.a<u4.g> aVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f91371b = kVar;
                this.f91372c = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f91371b, this.f91372c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f91370a;
                if (i11 == 0) {
                    v.b(obj);
                    k kVar = this.f91371b;
                    z30.a<u4.g> aVar = this.f91372c;
                    this.f91370a = 1;
                    if (r5.b.a(kVar, aVar, this) == objF) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC2371a0 interfaceC2371a0, z30.a<u4.g> aVar, z30.a<u4.g> aVar2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f91360d = interfaceC2371a0;
            this.f91361e = aVar;
            this.f91362f = aVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = k.this.new a(this.f91360d, this.f91361e, this.f91362f, continuation);
            aVar.f91358b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super b2> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f91357a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            o0 o0Var = (o0) this.f91358b;
            f70.k.d(o0Var, null, null, new C1335a(k.this, this.f91360d, this.f91361e, null), 3, null);
            return f70.k.d(o0Var, null, null, new b(k.this, this.f91362f, null), 3, null);
        }
    }

    public k(i iVar) {
        this.responder = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.g b3(k kVar, InterfaceC2371a0 interfaceC2371a0, z30.a aVar) {
        u4.g gVarC3 = c3(kVar, interfaceC2371a0, aVar);
        if (gVarC3 != null) {
            return kVar.responder.d2(gVarC3);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.g c3(k kVar, InterfaceC2371a0 interfaceC2371a0, z30.a<u4.g> aVar) {
        u4.g gVarInvoke;
        if (!kVar.getIsAttached() || !kVar.hasBeenPlaced) {
            return null;
        }
        InterfaceC2371a0 interfaceC2371a0O = n5.k.o(kVar);
        if (!interfaceC2371a0.d()) {
            interfaceC2371a0 = null;
        }
        if (interfaceC2371a0 == null || (gVarInvoke = aVar.invoke()) == null) {
            return null;
        }
        return g.b(interfaceC2371a0O, interfaceC2371a0, gVarInvoke);
    }

    @Override // r5.a
    public Object A1(final InterfaceC2371a0 interfaceC2371a0, final z30.a<u4.g> aVar, Continuation<? super j0> continuation) {
        Object objF = p0.f(new a(interfaceC2371a0, aVar, new z30.a() { // from class: z2.j
            @Override // z30.a
            public final Object invoke() {
                return k.b3(this.f91351a, interfaceC2371a0, aVar);
            }
        }, null), continuation);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    /* JADX INFO: renamed from: d3, reason: from getter */
    public final i getResponder() {
        return this.responder;
    }

    @Override // n5.d0
    public void o(InterfaceC2371a0 coordinates) {
        this.hasBeenPlaced = true;
    }
}
