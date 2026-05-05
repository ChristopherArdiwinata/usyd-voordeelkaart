package jx;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import f70.o0;
import f70.y0;
import java.util.Collection;
import java.util.List;
import jx.a;
import kotlin.C2262b;
import kotlin.C2266c;
import kotlin.C2285g2;
import kotlin.C2294j0;
import kotlin.C2297k0;
import kotlin.C2311p;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC2286h;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import z30.q;

/* JADX INFO: compiled from: Clustering.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a5\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001ac\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\"\b\b\u0000\u0010\u0001*\u00020\u00002\u001a\u0010\u000b\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0012\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lex/b;", "T", "", "items", "Lex/c;", "clusterManager", "Ll30/j0;", "a", "(Ljava/util/Collection;Lex/c;Lz3/q;I)V", "Lkotlin/Function1;", "Lex/a;", "clusterContent", "clusterItemContent", "Lgx/a;", "e", "(Lz30/q;Lz30/q;Lex/c;Lz3/q;I)Lgx/a;", "d", "(Lz3/q;I)Lex/c;", "b", "(Lex/c;Lz3/q;I)V", "maps-compose-utils_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: jx.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Clustering.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class C0603a extends p implements z30.l<kr.h, Boolean> {
        C0603a(Object obj) {
            super(1, obj, hx.b.class, "onMarkerClick", "onMarkerClick(Lcom/google/android/gms/maps/model/Marker;)Z", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(kr.h p02) {
            s.i(p02, "p0");
            return Boolean.valueOf(((hx.b) this.receiver).h(p02));
        }
    }

    /* JADX INFO: compiled from: Clustering.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class b extends p implements z30.l<kr.h, j0> {
        b(Object obj) {
            super(1, obj, hx.b.class, "onInfoWindowClick", "onInfoWindowClick(Lcom/google/android/gms/maps/model/Marker;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(kr.h hVar) {
            m(hVar);
            return j0.f45804a;
        }

        public final void m(kr.h p02) {
            s.i(p02, "p0");
            ((hx.b) this.receiver).e(p02);
        }
    }

    /* JADX INFO: compiled from: Clustering.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class c extends p implements z30.l<kr.h, j0> {
        c(Object obj) {
            super(1, obj, hx.b.class, "onInfoWindowLongClick", "onInfoWindowLongClick(Lcom/google/android/gms/maps/model/Marker;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(kr.h hVar) {
            m(hVar);
            return j0.f45804a;
        }

        public final void m(kr.h p02) {
            s.i(p02, "p0");
            ((hx.b) this.receiver).d(p02);
        }
    }

    /* JADX INFO: compiled from: Clustering.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class d extends p implements z30.l<kr.h, j0> {
        d(Object obj) {
            super(1, obj, hx.b.class, "onMarkerDrag", "onMarkerDrag(Lcom/google/android/gms/maps/model/Marker;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(kr.h hVar) {
            m(hVar);
            return j0.f45804a;
        }

        public final void m(kr.h p02) {
            s.i(p02, "p0");
            ((hx.b) this.receiver).a(p02);
        }
    }

    /* JADX INFO: compiled from: Clustering.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class e extends p implements z30.l<kr.h, j0> {
        e(Object obj) {
            super(1, obj, hx.b.class, "onMarkerDragEnd", "onMarkerDragEnd(Lcom/google/android/gms/maps/model/Marker;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(kr.h hVar) {
            m(hVar);
            return j0.f45804a;
        }

        public final void m(kr.h p02) {
            s.i(p02, "p0");
            ((hx.b) this.receiver).g(p02);
        }
    }

    /* JADX INFO: compiled from: Clustering.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class f extends p implements z30.l<kr.h, j0> {
        f(Object obj) {
            super(1, obj, hx.b.class, "onMarkerDragStart", "onMarkerDragStart(Lcom/google/android/gms/maps/model/Marker;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(kr.h hVar) {
            m(hVar);
            return j0.f45804a;
        }

        public final void m(kr.h p02) {
            s.i(p02, "p0");
            ((hx.b) this.receiver).b(p02);
        }
    }

    /* JADX INFO: compiled from: Clustering.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.maps.android.compose.clustering.ClusteringKt$Clustering$20", f = "Clustering.kt", l = {178}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lex/b;", "T", "Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f42782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2262b f42783b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ex.c<T> f42784c;

        /* JADX INFO: renamed from: jx.a$g$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Clustering.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lex/b;", "T", "", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
        static final class C0604a extends u implements z30.a<Boolean> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2262b f42785b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0604a(C2262b c2262b) {
                super(0);
                this.f42785b = c2262b;
            }

            @Override // z30.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(this.f42785b.p());
            }
        }

        /* JADX INFO: compiled from: Clustering.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lex/b;", "T", "", "isMoving", "Ll30/j0;", "c", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
        static final class b<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ex.c<T> f42786a;

            b(ex.c<T> cVar) {
                this.f42786a = cVar;
            }

            public final Object c(boolean z11, Continuation<? super j0> continuation) {
                if (!z11) {
                    this.f42786a.a();
                }
                return j0.f45804a;
            }

            @Override // i70.h
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(C2262b c2262b, ex.c<T> cVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f42783b = c2262b;
            this.f42784c = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new g(this.f42783b, this.f42784c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f42782a;
            if (i11 == 0) {
                v.b(obj);
                i70.g gVarQ = C3837g5.q(new C0604a(this.f42783b));
                b bVar = new b(this.f42784c);
                this.f42782a = 1;
                if (gVarQ.collect(bVar, this) == objF) {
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

    /* JADX INFO: compiled from: Clustering.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.maps.android.compose.clustering.ClusteringKt$Clustering$21", f = "Clustering.kt", l = {187}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lex/b;", "T", "Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f42787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Collection<T>> f42788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ex.c<T> f42789c;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: jx.a$h$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Clustering.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lex/b;", "T", "", "a", "()Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
        static final class C0605a<T> extends u implements z30.a<List<? extends T>> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<Collection<T>> f42790b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0605a(InterfaceC3928t5<? extends Collection<? extends T>> interfaceC3928t5) {
                super(0);
                this.f42790b = interfaceC3928t5;
            }

            @Override // z30.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<T> invoke() {
                return kotlin.collections.u.k1(this.f42790b.getValue());
            }
        }

        /* JADX INFO: compiled from: Clustering.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lex/b;", "T", "", "items", "Ll30/j0;", "c", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
        static final class b<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ex.c<T> f42791a;

            b(ex.c<T> cVar) {
                this.f42791a = cVar;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<? extends T> list, Continuation<? super j0> continuation) {
                this.f42791a.d();
                this.f42791a.c(list);
                this.f42791a.f();
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(InterfaceC3928t5<? extends Collection<? extends T>> interfaceC3928t5, ex.c<T> cVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f42788b = interfaceC3928t5;
            this.f42789c = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new h(this.f42788b, this.f42789c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f42787a;
            if (i11 == 0) {
                v.b(obj);
                i70.g gVarQ = C3837g5.q(new C0605a(this.f42788b));
                b bVar = new b(this.f42789c);
                this.f42787a = 1;
                if (gVarQ.collect(bVar, this) == objF) {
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

    /* JADX INFO: compiled from: Clustering.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lex/b;", "T", "Lz3/d1;", "Lz3/c1;", "a", "(Lz3/d1;)Lz3/c1;"}, k = 3, mv = {1, 9, 0})
    static final class i extends u implements z30.l<C3812d1, InterfaceC3805c1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ex.c<T> f42792b;

        /* JADX INFO: renamed from: jx.a$i$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jx/a$i$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0606a implements InterfaceC3805c1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ex.c f42793a;

            public C0606a(ex.c cVar) {
                this.f42793a = cVar;
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                this.f42793a.d();
                this.f42793a.f();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(ex.c<T> cVar) {
            super(1);
            this.f42792b = cVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3805c1 invoke(C3812d1 DisposableEffect) {
            s.i(DisposableEffect, "$this$DisposableEffect");
            return new C0606a(this.f42792b);
        }
    }

    /* JADX INFO: compiled from: Clustering.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j extends u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Collection<T> f42794b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ex.c<T> f42795c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f42796d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(Collection<? extends T> collection, ex.c<T> cVar, int i11) {
            super(2);
            this.f42794b = collection;
            this.f42795c = cVar;
            this.f42796d = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            a.a(this.f42794b, this.f42795c, interfaceC3901q, C3905q3.a(this.f42796d | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clustering.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.maps.android.compose.clustering.ClusteringKt$ResetMapListeners$1$1", f = "Clustering.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f42797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f42798b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(z30.a<j0> aVar, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f42798b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void l(z30.a aVar) {
            aVar.invoke();
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new k(this.f42798b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f42797a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Handler handler = new Handler(Looper.getMainLooper());
            final z30.a<j0> aVar = this.f42798b;
            handler.post(new Runnable() { // from class: jx.b
                @Override // java.lang.Runnable
                public final void run() {
                    a.k.l(aVar);
                }
            });
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clustering.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class l extends u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ex.c<?> f42799b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f42800c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(ex.c<?> cVar, int i11) {
            super(2);
            this.f42799b = cVar;
            this.f42800c = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            a.b(this.f42799b, interfaceC3901q, C3905q3.a(this.f42800c | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clustering.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.maps.android.compose.clustering.ClusteringKt$rememberClusterManager$1", f = "Clustering.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lex/b;", "T", "Lf70/o0;", "Lir/c;", "map", "Ll30/j0;", "<anonymous>", "(Lf70/o0;Lir/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class m extends kotlin.coroutines.jvm.internal.m implements q<o0, ir.c, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f42801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f42802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<ex.c<T>> f42803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f42804d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(InterfaceC3848i2<ex.c<T>> interfaceC3848i2, Context context, Continuation<? super m> continuation) {
            super(3, continuation);
            this.f42803c = interfaceC3848i2;
            this.f42804d = context;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(o0 o0Var, ir.c cVar, Continuation<? super j0> continuation) {
            m mVar = new m(this.f42803c, this.f42804d, continuation);
            mVar.f42802b = cVar;
            return mVar.invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f42801a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f42803c.setValue((ex.c<T>) new ex.c(this.f42804d, (ir.c) this.f42802b));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clustering.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.maps.android.compose.clustering.ClusteringKt$rememberClusterRenderer$2", f = "Clustering.kt", l = {252}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lex/b;", "T", "Lf70/o0;", "Lir/c;", "map", "Ll30/j0;", "<anonymous>", "(Lf70/o0;Lir/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class n extends kotlin.coroutines.jvm.internal.m implements q<o0, ir.c, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f42805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f42806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f42807c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f42808d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ex.c<T> f42809e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<InterfaceC2286h> f42810f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<q<ex.a<T>, InterfaceC3901q, Integer, j0>> f42811g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<q<T, InterfaceC3901q, Integer, j0>> f42812h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<gx.a<T>> f42813i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        n(Context context, ex.c<T> cVar, InterfaceC3928t5<? extends InterfaceC2286h> interfaceC3928t5, InterfaceC3928t5<? extends q<? super ex.a<T>, ? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t52, InterfaceC3928t5<? extends q<? super T, ? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t53, InterfaceC3848i2<gx.a<T>> interfaceC3848i2, Continuation<? super n> continuation) {
            super(3, continuation);
            this.f42808d = context;
            this.f42809e = cVar;
            this.f42810f = interfaceC3928t5;
            this.f42811g = interfaceC3928t52;
            this.f42812h = interfaceC3928t53;
            this.f42813i = interfaceC3848i2;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(o0 o0Var, ir.c cVar, Continuation<? super j0> continuation) {
            n nVar = new n(this.f42808d, this.f42809e, this.f42810f, this.f42811g, this.f42812h, this.f42813i, continuation);
            nVar.f42806b = o0Var;
            nVar.f42807c = cVar;
            return nVar.invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f42805a;
            if (i11 == 0) {
                v.b(obj);
                this.f42813i.setValue(new jx.c(this.f42808d, (o0) this.f42806b, (ir.c) this.f42807c, this.f42809e, this.f42810f, this.f42811g, this.f42812h));
                this.f42806b = null;
                this.f42805a = 1;
                if (y0.a(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public static final <T extends ex.b> void a(Collection<? extends T> items, ex.c<T> clusterManager, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(items, "items");
        s.i(clusterManager, "clusterManager");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1455015223);
        if (C3804c0.m()) {
            C3804c0.q(-1455015223, i11, -1, "com.google.maps.android.compose.clustering.Clustering (Clustering.kt:164)");
        }
        b(clusterManager, interfaceC3901qJ, 8);
        hx.b bVarK = clusterManager.k();
        s.h(bVarK, "getMarkerManager(...)");
        C0603a c0603a = new C0603a(bVarK);
        hx.b bVarK2 = clusterManager.k();
        s.h(bVarK2, "getMarkerManager(...)");
        b bVar = new b(bVarK2);
        hx.b bVarK3 = clusterManager.k();
        s.h(bVarK3, "getMarkerManager(...)");
        c cVar = new c(bVarK3);
        hx.b bVarK4 = clusterManager.k();
        s.h(bVarK4, "getMarkerManager(...)");
        d dVar = new d(bVarK4);
        hx.b bVarK5 = clusterManager.k();
        s.h(bVarK5, "getMarkerManager(...)");
        e eVar = new e(bVarK5);
        hx.b bVarK6 = clusterManager.k();
        s.h(bVarK6, "getMarkerManager(...)");
        C2311p.a(null, null, null, null, c0603a, bVar, null, cVar, dVar, eVar, new f(bVarK6), interfaceC3901qJ, 0, 0, 79);
        C2262b c2262bA = C2266c.a(interfaceC3901qJ, 0);
        C3833g1.f(c2262bA, new g(c2262bA, clusterManager, null), interfaceC3901qJ, C2262b.f40102i | 64);
        InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(items, interfaceC3901qJ, 8);
        C3833g1.f(interfaceC3928t5P, new h(interfaceC3928t5P, clusterManager, null), interfaceC3901qJ, 64);
        C3833g1.c(interfaceC3928t5P, new i(clusterManager), interfaceC3901qJ, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new j(items, clusterManager, i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(ex.c<?> cVar, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-895341247);
        if (C3804c0.m()) {
            C3804c0.q(-895341247, i11, -1, "com.google.maps.android.compose.clustering.ResetMapListeners (Clustering.kt:323)");
        }
        z30.a<j0> aVarA = C2285g2.a(interfaceC3901qJ, 0);
        interfaceC3901qJ.D(-1026185256);
        boolean zX = interfaceC3901qJ.X(aVarA);
        Object objE = interfaceC3901qJ.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new k(aVarA, null);
            interfaceC3901qJ.w(objE);
        }
        interfaceC3901qJ.W();
        C3833g1.e(cVar, aVarA, (z30.p) objE, interfaceC3901qJ, 520);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new l(cVar, i11));
        }
    }

    public static final <T extends ex.b> ex.c<T> d(InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.D(-2110674323);
        if (C3804c0.m()) {
            C3804c0.q(-2110674323, i11, -1, "com.google.maps.android.compose.clustering.rememberClusterManager (Clustering.kt:259)");
        }
        Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        interfaceC3901q.D(1993938357);
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = C3886n5.e(null, null, 2, null);
            interfaceC3901q.w(objE);
        }
        InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
        interfaceC3901q.W();
        C2297k0.a(context, new m(interfaceC3848i2, context, null), interfaceC3901q, 72);
        ex.c<T> cVar = (ex.c) interfaceC3848i2.getValue();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.W();
        return cVar;
    }

    public static final <T extends ex.b> gx.a<T> e(q<? super ex.a<T>, ? super InterfaceC3901q, ? super Integer, j0> qVar, q<? super T, ? super InterfaceC3901q, ? super Integer, j0> qVar2, ex.c<T> cVar, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.D(1225403038);
        if (C3804c0.m()) {
            C3804c0.q(1225403038, i11, -1, "com.google.maps.android.compose.clustering.rememberClusterRenderer (Clustering.kt:232)");
        }
        InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(qVar, interfaceC3901q, i11 & 14);
        InterfaceC3928t5 interfaceC3928t5P2 = C3837g5.p(qVar2, interfaceC3901q, (i11 >> 3) & 14);
        Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        InterfaceC3928t5 interfaceC3928t5P3 = C3837g5.p(C2294j0.b(interfaceC3901q, 0), interfaceC3901q, 8);
        interfaceC3901q.D(-299384301);
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = C3886n5.e(null, null, 2, null);
            interfaceC3901q.w(objE);
        }
        InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
        interfaceC3901q.W();
        if (cVar == null) {
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.W();
            return null;
        }
        C2297k0.a(context, new n(context, cVar, interfaceC3928t5P3, interfaceC3928t5P, interfaceC3928t5P2, interfaceC3848i2, null), interfaceC3901q, 72);
        gx.a<T> aVar = (gx.a) interfaceC3848i2.getValue();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.W();
        return aVar;
    }
}
