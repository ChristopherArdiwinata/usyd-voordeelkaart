package kotlin;

import com.adyen.threeds2.R;
import f70.o0;
import i70.g;
import i70.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3833g1;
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
import r2.e;
import r2.i;
import r2.j;
import r2.k;
import r2.o;
import z30.p;

/* JADX INFO: renamed from: p3.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FloatingActionButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, d2 = {"Lp3/o0;", "Lp3/f2;", "Ll6/i;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lr2/k;", "interactionSource", "Lz3/t5;", "a", "(Lr2/k;Lz3/q;I)Lz3/t5;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "F", "b", "c", "d", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2727o0 implements InterfaceC2666f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float defaultElevation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float pressedElevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float hoveredElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float focusedElevation;

    /* JADX INFO: renamed from: p3.o0$a */
    /* JADX INFO: compiled from: FloatingActionButton.kt */
    @f(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$1$1", f = "FloatingActionButton.kt", l = {272}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2673g2 f60611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2727o0 f60612c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C2673g2 c2673g2, C2727o0 c2727o0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60611b = c2673g2;
            this.f60612c = c2727o0;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f60611b, this.f60612c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60610a;
            if (i11 == 0) {
                v.b(obj);
                C2673g2 c2673g2 = this.f60611b;
                float f11 = this.f60612c.defaultElevation;
                float f12 = this.f60612c.pressedElevation;
                float f13 = this.f60612c.hoveredElevation;
                float f14 = this.f60612c.focusedElevation;
                this.f60610a = 1;
                if (c2673g2.f(f11, f12, f13, f14, this) == objF) {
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

    /* JADX INFO: renamed from: p3.o0$b */
    /* JADX INFO: compiled from: FloatingActionButton.kt */
    @f(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1", f = "FloatingActionButton.kt", l = {282}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f60615c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2673g2 f60616d;

        /* JADX INFO: renamed from: p3.o0$b$a */
        /* JADX INFO: compiled from: FloatingActionButton.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<j> f60617a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o0 f60618b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ C2673g2 f60619c;

            /* JADX INFO: renamed from: p3.o0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FloatingActionButton.kt */
            @f(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1$1$1", f = "FloatingActionButton.kt", l = {307}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0932a extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f60620a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C2673g2 f60621b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ j f60622c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0932a(C2673g2 c2673g2, j jVar, Continuation<? super C0932a> continuation) {
                    super(2, continuation);
                    this.f60621b = c2673g2;
                    this.f60622c = jVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C0932a(this.f60621b, this.f60622c, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0932a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f60620a;
                    if (i11 == 0) {
                        v.b(obj);
                        C2673g2 c2673g2 = this.f60621b;
                        j jVar = this.f60622c;
                        this.f60620a = 1;
                        if (c2673g2.b(jVar, this) == objF) {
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

            a(List<j> list, o0 o0Var, C2673g2 c2673g2) {
                this.f60617a = list;
                this.f60618b = o0Var;
                this.f60619c = c2673g2;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super j0> continuation) {
                if (jVar instanceof r2.h) {
                    this.f60617a.add(jVar);
                } else if (jVar instanceof i) {
                    this.f60617a.remove(((i) jVar).getEnter());
                } else if (jVar instanceof e) {
                    this.f60617a.add(jVar);
                } else if (jVar instanceof r2.f) {
                    this.f60617a.remove(((r2.f) jVar).getFocus());
                } else if (jVar instanceof o.b) {
                    this.f60617a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f60617a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f60617a.remove(((o.a) jVar).getPress());
                }
                f70.k.d(this.f60618b, null, null, new C0932a(this.f60619c, (j) u.G0(this.f60617a), null), 3, null);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k kVar, C2673g2 c2673g2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f60615c = kVar;
            this.f60616d = c2673g2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f60615c, this.f60616d, continuation);
            bVar.f60614b = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f60613a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f60614b;
                ArrayList arrayList = new ArrayList();
                g<j> gVarC = this.f60615c.c();
                a aVar = new a(arrayList, o0Var, this.f60616d);
                this.f60613a = 1;
                if (gVarC.collect(aVar, this) == objF) {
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

    public /* synthetic */ C2727o0(float f11, float f12, float f13, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f11, f12, f13, f14);
    }

    @Override // kotlin.InterfaceC2666f2
    public InterfaceC3928t5<l6.i> a(k kVar, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(-478475335);
        if (C3804c0.m()) {
            C3804c0.q(-478475335, i11, -1, "androidx.compose.material.DefaultFloatingActionButtonElevation.elevation (FloatingActionButton.kt:259)");
        }
        int i12 = i11 & 14;
        int i13 = i12 ^ 6;
        boolean z11 = (i13 > 4 && interfaceC3901q.X(kVar)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            Object c2673g2 = new C2673g2(this.defaultElevation, this.pressedElevation, this.hoveredElevation, this.focusedElevation, null);
            interfaceC3901q.w(c2673g2);
            objE = c2673g2;
        }
        C2673g2 c2673g22 = (C2673g2) objE;
        boolean zG = interfaceC3901q.G(c2673g22) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.X(this)) || (i11 & 48) == 32);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new a(c2673g22, this, null);
            interfaceC3901q.w(objE2);
        }
        C3833g1.f(this, (p) objE2, interfaceC3901q, (i11 >> 3) & 14);
        boolean zG2 = interfaceC3901q.G(c2673g22) | ((i13 > 4 && interfaceC3901q.X(kVar)) || (i11 & 6) == 4);
        Object objE3 = interfaceC3901q.E();
        if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new b(kVar, c2673g22, null);
            interfaceC3901q.w(objE3);
        }
        C3833g1.f(kVar, (p) objE3, interfaceC3901q, i12);
        InterfaceC3928t5<l6.i> interfaceC3928t5C = c2673g22.c();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return interfaceC3928t5C;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C2727o0)) {
            return false;
        }
        C2727o0 c2727o0 = (C2727o0) other;
        if (l6.i.l(this.defaultElevation, c2727o0.defaultElevation) && l6.i.l(this.pressedElevation, c2727o0.pressedElevation) && l6.i.l(this.hoveredElevation, c2727o0.hoveredElevation)) {
            return l6.i.l(this.focusedElevation, c2727o0.focusedElevation);
        }
        return false;
    }

    public int hashCode() {
        return (((((l6.i.m(this.defaultElevation) * 31) + l6.i.m(this.pressedElevation)) * 31) + l6.i.m(this.hoveredElevation)) * 31) + l6.i.m(this.focusedElevation);
    }

    private C2727o0(float f11, float f12, float f13, float f14) {
        this.defaultElevation = f11;
        this.pressedElevation = f12;
        this.hoveredElevation = f13;
        this.focusedElevation = f14;
    }
}
