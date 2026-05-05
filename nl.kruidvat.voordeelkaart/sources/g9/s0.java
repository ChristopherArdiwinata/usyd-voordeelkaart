package g9;

import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import g9.d;
import g9.e;
import i2.g2;
import i2.i1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2194c0;
import kotlin.AbstractC2200e0;
import kotlin.C1815d0;
import kotlin.C1840j1;
import kotlin.C1856n1;
import kotlin.C1876s1;
import kotlin.C2188a0;
import kotlin.C2199e;
import kotlin.C2248v;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3905q3;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2211i;
import kotlin.InterfaceC2216j1;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: NavHost.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aã\u0001\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u001a\b\u0002\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\t2\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u000e0\t2\u001a\b\u0002\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\t2\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u000e0\t2\u001e\b\u0002\u0010\u0013\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\t2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\tH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0081\u0002\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00192\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a2\u0018\b\u0002\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0\u001b2\u001a\b\u0002\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\t2\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u000e0\t2\u001a\b\u0002\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\t2\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u000e0\t2\u001e\b\u0002\u0010\u0013\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\t2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\tH\u0007¢\u0006\u0004\b\u001f\u0010 \u001aÃ\u0001\u0010#\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001a\b\u0002\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\t2\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u000e0\t2\u001a\b\u0002\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\t2\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u000e0\t2\u001e\b\u0002\u0010\u0013\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\tH\u0007¢\u0006\u0004\b#\u0010$\u001a#\u0010'\u001a\u0004\u0018\u00010\f*\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b'\u0010(\u001a#\u0010)\u001a\u0004\u0018\u00010\u000e*\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b)\u0010*\u001a#\u0010+\u001a\u0004\u0018\u00010\f*\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b+\u0010(\u001a#\u0010,\u001a\u0004\u0018\u00010\u000e*\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b,\u0010*\u001a#\u0010-\u001a\u0004\u0018\u00010\u0012*\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b-\u0010.¨\u00067²\u0006\u0012\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b0/8\nX\u008a\u0084\u0002²\u0006\u000e\u00102\u001a\u0002018\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00104\u001a\u0002038\n@\nX\u008a\u008e\u0002²\u0006\u0012\u00105\u001a\b\u0012\u0004\u0012\u00020\u000b0/8\nX\u008a\u0084\u0002²\u0006\u0012\u00106\u001a\b\u0012\u0004\u0012\u00020\u000b0/8\nX\u008a\u0084\u0002"}, d2 = {"Le9/s1;", "navController", "", "startDestination", "Lo4/m;", "modifier", "Lo4/e;", "contentAlignment", "route", "Lkotlin/Function1;", "Lh2/i;", "Le9/d0;", "Lh2/c0;", "enterTransition", "Lh2/e0;", "exitTransition", "popEnterTransition", "popExitTransition", "Lh2/j1;", "sizeTransform", "Le9/p1;", "Ll30/j0;", "builder", "v", "(Le9/s1;Ljava/lang/String;Lo4/m;Lo4/e;Ljava/lang/String;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz3/q;III)V", "", "Lg40/d;", "", "Lg40/p;", "Le9/y1;", "typeMap", "u", "(Le9/s1;Ljava/lang/Object;Lo4/m;Lo4/e;Lg40/d;Ljava/util/Map;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz3/q;III)V", "Le9/n1;", "graph", "t", "(Le9/s1;Le9/n1;Lo4/m;Lo4/e;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz3/q;II)V", "Le9/j1;", "scope", "c0", "(Le9/j1;Lh2/i;)Lh2/c0;", "d0", "(Le9/j1;Lh2/i;)Lh2/e0;", "e0", "f0", "g0", "(Le9/j1;Lh2/i;)Lh2/j1;", "", "currentBackStack", "", "progress", "", "inPredictiveBack", "allVisibleEntries", "visibleEntries", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s0 {

    /* JADX INFO: compiled from: NavHost.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.navigation.compose.NavHostKt$NavHost$25$1", f = "NavHost.kt", l = {534}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Li70/g;", "Landroidx/activity/b;", "Landroidx/navigation/compose/internal/BackEventCompat;", "backEvent", "Ll30/j0;", "<anonymous>", "(Li70/g;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.g<? extends androidx.view.b>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f31665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f31666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g9.e f31667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<List<C1815d0>> f31668d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3827f2 f31669e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f31670f;

        /* JADX INFO: renamed from: g9.s0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NavHost.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0440a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<List<C1815d0>> f31671a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC3848i2<Boolean> f31672b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ InterfaceC3827f2 f31673c;

            /* JADX WARN: Multi-variable type inference failed */
            C0440a(InterfaceC3928t5<? extends List<C1815d0>> interfaceC3928t5, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3827f2 interfaceC3827f2) {
                this.f31671a = interfaceC3928t5;
                this.f31672b = interfaceC3848i2;
                this.f31673c = interfaceC3827f2;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.view.b bVar, Continuation<? super l30.j0> continuation) {
                if (s0.E(this.f31671a).size() > 1) {
                    s0.I(this.f31672b, true);
                    s0.G(this.f31673c, bVar.getProgress());
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(g9.e eVar, InterfaceC3928t5<? extends List<C1815d0>> interfaceC3928t5, InterfaceC3827f2 interfaceC3827f2, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f31667c = eVar;
            this.f31668d = interfaceC3928t5;
            this.f31669e = interfaceC3827f2;
            this.f31670f = interfaceC3848i2;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.g<androidx.view.b> gVar, Continuation<? super l30.j0> continuation) {
            return ((a) create(gVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f31667c, this.f31668d, this.f31669e, this.f31670f, continuation);
            aVar.f31666b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            C1815d0 c1815d0;
            C1815d0 c1815d02;
            Object objF = q30.b.f();
            int i11 = this.f31665a;
            try {
                if (i11 == 0) {
                    l30.v.b(obj);
                    i70.g gVar = (i70.g) this.f31666b;
                    if (s0.E(this.f31668d).size() > 1) {
                        s0.G(this.f31669e, 0.0f);
                        c1815d0 = (C1815d0) kotlin.collections.u.G0(s0.E(this.f31668d));
                        g9.e eVar = this.f31667c;
                        kotlin.jvm.internal.s.f(c1815d0);
                        eVar.t(c1815d0);
                        this.f31667c.t((C1815d0) s0.E(this.f31668d).get(s0.E(this.f31668d).size() - 2));
                    } else {
                        c1815d0 = null;
                    }
                    C0440a c0440a = new C0440a(this.f31668d, this.f31670f, this.f31669e);
                    this.f31666b = c1815d0;
                    this.f31665a = 1;
                    if (gVar.collect(c0440a, this) == objF) {
                        return objF;
                    }
                    c1815d02 = c1815d0;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1815d02 = (C1815d0) this.f31666b;
                    l30.v.b(obj);
                }
                if (s0.E(this.f31668d).size() > 1) {
                    s0.I(this.f31670f, false);
                    g9.e eVar2 = this.f31667c;
                    kotlin.jvm.internal.s.f(c1815d02);
                    eVar2.n(c1815d02, false);
                }
            } catch (CancellationException unused) {
                if (s0.E(this.f31668d).size() > 1) {
                    s0.I(this.f31670f, false);
                }
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: NavHost.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.navigation.compose.NavHostKt$NavHost$28$1", f = "NavHost.kt", l = {636}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f31674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i1<C1815d0> f31675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<List<C1815d0>> f31676c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3827f2 f31677d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(i1<C1815d0> i1Var, InterfaceC3928t5<? extends List<C1815d0>> interfaceC3928t5, InterfaceC3827f2 interfaceC3827f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f31675b = i1Var;
            this.f31676c = interfaceC3928t5;
            this.f31677d = interfaceC3827f2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f31675b, this.f31676c, this.f31677d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f31674a;
            if (i11 == 0) {
                l30.v.b(obj);
                if (s0.E(this.f31676c).size() > 1) {
                    C1815d0 c1815d0 = (C1815d0) s0.E(this.f31676c).get(s0.E(this.f31676c).size() - 2);
                    i1<C1815d0> i1Var = this.f31675b;
                    float F = s0.F(this.f31677d);
                    this.f31674a = 1;
                    if (i1Var.R(F, c1815d0, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: NavHost.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.navigation.compose.NavHostKt$NavHost$29$1", f = "NavHost.kt", l = {644, 651}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f31678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f31679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i1<C1815d0> f31680c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C1815d0 f31681d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g2<C1815d0> f31682e;

        /* JADX INFO: compiled from: NavHost.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.navigation.compose.NavHostKt$NavHost$29$1$1$1", f = "NavHost.kt", l = {659, 663}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f31683a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ float f31684b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i1<C1815d0> f31685c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C1815d0 f31686d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(float f11, i1<C1815d0> i1Var, C1815d0 c1815d0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f31684b = f11;
                this.f31685c = i1Var;
                this.f31686d = c1815d0;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f31684b, this.f31685c, this.f31686d, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
            
                if (r11.Y(r1, r10) == r0) goto L20;
             */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r10.f31683a
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L20
                    if (r1 == r4) goto L1c
                    if (r1 != r3) goto L14
                    l30.v.b(r11)
                    r7 = r10
                    goto L4d
                L14:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L1c:
                    l30.v.b(r11)
                    goto L39
                L20:
                    l30.v.b(r11)
                    float r5 = r10.f31684b
                    int r11 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
                    if (r11 <= 0) goto L39
                    r11 = r4
                    i2.i1<e9.d0> r4 = r10.f31685c
                    r10.f31683a = r11
                    r6 = 0
                    r8 = 2
                    r9 = 0
                    r7 = r10
                    java.lang.Object r11 = i2.i1.S(r4, r5, r6, r7, r8, r9)
                    if (r11 != r0) goto L3a
                    goto L4c
                L39:
                    r7 = r10
                L3a:
                    float r11 = r7.f31684b
                    int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
                    if (r11 != 0) goto L4d
                    i2.i1<e9.d0> r11 = r7.f31685c
                    e9.d0 r1 = r7.f31686d
                    r7.f31683a = r3
                    java.lang.Object r11 = r11.Y(r1, r10)
                    if (r11 != r0) goto L4d
                L4c:
                    return r0
                L4d:
                    l30.j0 r11 = l30.j0.f45804a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: g9.s0.c.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i1<C1815d0> i1Var, C1815d0 c1815d0, g2<C1815d0> g2Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f31680c = i1Var;
            this.f31681d = c1815d0;
            this.f31682e = g2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 l(f70.o0 o0Var, i1 i1Var, C1815d0 c1815d0, float f11, float f12) {
            f70.k.d(o0Var, null, null, new a(f11, i1Var, c1815d0, null), 3, null);
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f31680c, this.f31681d, this.f31682e, continuation);
            cVar.f31679b = obj;
            return cVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
        
            if (i2.i1.C(r4, r5, null, r10, 2, null) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x007d, code lost:
        
            if (i2.a2.m(r1, 0.0f, 0.0f, r4, r5, r10, 4, null) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x007f, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r10.f31678a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                l30.v.b(r11)
                goto L80
            L13:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1b:
                l30.v.b(r11)
                r6 = r10
                goto L80
            L20:
                l30.v.b(r11)
                java.lang.Object r11 = r10.f31679b
                f70.o0 r11 = (f70.o0) r11
                i2.i1<e9.d0> r1 = r10.f31680c
                java.lang.Object r1 = r1.a()
                e9.d0 r4 = r10.f31681d
                boolean r1 = kotlin.jvm.internal.s.e(r1, r4)
                if (r1 != 0) goto L47
                i2.i1<e9.d0> r4 = r10.f31680c
                e9.d0 r5 = r10.f31681d
                r10.f31678a = r3
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r10
                java.lang.Object r11 = i2.i1.C(r4, r5, r6, r7, r8, r9)
                r6 = r7
                if (r11 != r0) goto L80
                goto L7f
            L47:
                r6 = r10
                i2.g2<e9.d0> r1 = r6.f31682e
                long r3 = r1.y()
                r1 = 1000000(0xf4240, float:1.401298E-39)
                long r7 = (long) r1
                long r3 = r3 / r7
                i2.i1<e9.d0> r1 = r6.f31680c
                float r1 = r1.J()
                i2.i1<e9.d0> r5 = r6.f31680c
                float r5 = r5.J()
                float r3 = (float) r3
                float r5 = r5 * r3
                int r3 = (int) r5
                r4 = 0
                r5 = 6
                r7 = 0
                i2.t2 r4 = i2.l.l(r3, r4, r7, r5, r7)
                i2.i1<e9.d0> r3 = r6.f31680c
                e9.d0 r5 = r6.f31681d
                r7 = r5
                g9.t0 r5 = new g9.t0
                r5.<init>()
                r6.f31678a = r2
                r2 = 0
                r3 = 0
                r7 = 4
                r8 = 0
                java.lang.Object r11 = i2.a2.m(r1, r2, r3, r4, r5, r6, r7, r8)
                if (r11 != r0) goto L80
            L7f:
                return r0
            L80:
                l30.j0 r11 = l30.j0.f45804a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: g9.s0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: NavHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements z30.r<InterfaceC2205g, C1815d0, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i1<C1815d0> f31687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1815d0 f31688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k4.g f31689c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f31690d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<List<C1815d0>> f31691e;

        /* JADX INFO: compiled from: NavHost.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.p<InterfaceC3901q, Integer, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C1815d0 f31692a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC2205g f31693b;

            a(C1815d0 c1815d0, InterfaceC2205g interfaceC2205g) {
                this.f31692a = c1815d0;
                this.f31693b = interfaceC2205g;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(-1263531443, i11, -1, "androidx.navigation.compose.NavHost.<anonymous>.<anonymous> (NavHost.kt:719)");
                }
                C1840j1 destination = this.f31692a.getDestination();
                kotlin.jvm.internal.s.g(destination, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                ((e.b) destination).I().f(this.f31693b, this.f31692a, interfaceC3901q, 0);
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
                a(interfaceC3901q, num.intValue());
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        d(i1<C1815d0> i1Var, C1815d0 c1815d0, k4.g gVar, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3928t5<? extends List<C1815d0>> interfaceC3928t5) {
            this.f31687a = i1Var;
            this.f31688b = c1815d0;
            this.f31689c = gVar;
            this.f31690d = interfaceC3848i2;
            this.f31691e = interfaceC3928t5;
        }

        public final void a(InterfaceC2205g interfaceC2205g, C1815d0 c1815d0, InterfaceC3901q interfaceC3901q, int i11) {
            Object objPrevious;
            if (C3804c0.m()) {
                C3804c0.q(820763100, i11, -1, "androidx.navigation.compose.NavHost.<anonymous> (NavHost.kt:705)");
            }
            boolean zE = kotlin.jvm.internal.s.e(this.f31687a.a(), this.f31688b);
            if (!s0.H(this.f31690d) && !zE) {
                List listM = s0.M(this.f31691e);
                ListIterator listIterator = listM.listIterator(listM.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    } else {
                        objPrevious = listIterator.previous();
                        if (kotlin.jvm.internal.s.e(c1815d0, (C1815d0) objPrevious)) {
                            break;
                        }
                    }
                }
                c1815d0 = (C1815d0) objPrevious;
            }
            if (c1815d0 == null) {
                interfaceC3901q.Y(105930796);
            } else {
                interfaceC3901q.Y(-1520603531);
                r.d(c1815d0, this.f31689c, h4.m.e(-1263531443, true, new a(c1815d0, interfaceC2205g), interfaceC3901q, 54), interfaceC3901q, 384);
            }
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(InterfaceC2205g interfaceC2205g, C1815d0 c1815d0, InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC2205g, c1815d0, interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: NavHost.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.navigation.compose.NavHostKt$NavHost$33$1", f = "NavHost.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f31694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2<C1815d0> f31695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1876s1 f31696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C1815d0 f31697d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f2.o0<String> f31698e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<List<C1815d0>> f31699f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ g9.e f31700g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(g2<C1815d0> g2Var, C1876s1 c1876s1, C1815d0 c1815d0, f2.o0<String> o0Var, InterfaceC3928t5<? extends List<C1815d0>> interfaceC3928t5, g9.e eVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f31695b = g2Var;
            this.f31696c = c1876s1;
            this.f31697d = c1815d0;
            this.f31698e = o0Var;
            this.f31699f = interfaceC3928t5;
            this.f31700g = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f31695b, this.f31696c, this.f31697d, this.f31698e, this.f31699f, this.f31700g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x00a6  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                q30.b.f()
                int r0 = r14.f31694a
                if (r0 != 0) goto Lae
                l30.v.b(r15)
                i2.g2<e9.d0> r15 = r14.f31695b
                java.lang.Object r15 = r15.p()
                i2.g2<e9.d0> r0 = r14.f31695b
                java.lang.Object r0 = r0.x()
                boolean r15 = kotlin.jvm.internal.s.e(r15, r0)
                if (r15 == 0) goto Lab
                e9.s1 r15 = r14.f31696c
                e9.d0 r15 = r15.s()
                if (r15 == 0) goto L32
                i2.g2<e9.d0> r15 = r14.f31695b
                java.lang.Object r15 = r15.x()
                e9.d0 r0 = r14.f31697d
                boolean r15 = kotlin.jvm.internal.s.e(r15, r0)
                if (r15 == 0) goto Lab
            L32:
                z3.t5<java.util.List<e9.d0>> r15 = r14.f31699f
                java.util.List r15 = g9.s0.b0(r15)
                g9.e r0 = r14.f31700g
                java.util.Iterator r15 = r15.iterator()
            L3e:
                boolean r1 = r15.hasNext()
                if (r1 == 0) goto L4e
                java.lang.Object r1 = r15.next()
                e9.d0 r1 = (kotlin.C1815d0) r1
                r0.s(r1)
                goto L3e
            L4e:
                f2.o0<java.lang.String> r15 = r14.f31698e
                i2.g2<e9.d0> r0 = r14.f31695b
                long[] r1 = r15.metadata
                int r2 = r1.length
                int r2 = r2 + (-2)
                if (r2 < 0) goto Lab
                r3 = 0
                r4 = r3
            L5b:
                r5 = r1[r4]
                long r7 = ~r5
                r9 = 7
                long r7 = r7 << r9
                long r7 = r7 & r5
                r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r7 = r7 & r9
                int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r7 == 0) goto La6
                int r7 = r4 - r2
                int r7 = ~r7
                int r7 = r7 >>> 31
                r8 = 8
                int r7 = 8 - r7
                r9 = r3
            L75:
                if (r9 >= r7) goto La4
                r10 = 255(0xff, double:1.26E-321)
                long r10 = r10 & r5
                r12 = 128(0x80, double:6.3E-322)
                int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r10 >= 0) goto La0
                int r10 = r4 << 3
                int r10 = r10 + r9
                java.lang.Object[] r11 = r15.keys
                r11 = r11[r10]
                float[] r12 = r15.values
                r12 = r12[r10]
                java.lang.String r11 = (java.lang.String) r11
                java.lang.Object r12 = r0.x()
                e9.d0 r12 = (kotlin.C1815d0) r12
                java.lang.String r12 = r12.getId()
                boolean r11 = kotlin.jvm.internal.s.e(r11, r12)
                if (r11 != 0) goto La0
                r15.l(r10)
            La0:
                long r5 = r5 >> r8
                int r9 = r9 + 1
                goto L75
            La4:
                if (r7 != r8) goto Lab
            La6:
                if (r4 == r2) goto Lab
                int r4 = r4 + 1
                goto L5b
            Lab:
                l30.j0 r15 = l30.j0.f45804a
                return r15
            Lae:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            */
            throw new UnsupportedOperationException("Method not decompiled: g9.s0.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"g9/s0$g", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5 f31701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g9.e f31702b;

        public g(InterfaceC3928t5 interfaceC3928t5, g9.e eVar) {
            this.f31701a = interfaceC3928t5;
            this.f31702b = eVar;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            Iterator it = s0.M(this.f31701a).iterator();
            while (it.hasNext()) {
                this.f31702b.s((C1815d0) it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(C1876s1 c1876s1, Object obj, o4.m mVar, o4.e eVar, g40.d dVar, Map map, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.l lVar5, z30.l lVar6, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        u(c1876s1, obj, mVar, eVar, dVar, map, lVar, lVar2, lVar3, lVar4, lVar5, lVar6, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2194c0 B(InterfaceC2211i interfaceC2211i) {
        return C2188a0.o(i2.l.l(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2200e0 C(InterfaceC2211i interfaceC2211i) {
        return C2188a0.q(i2.l.l(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(C1876s1 c1876s1, C1856n1 c1856n1, o4.m mVar, o4.e eVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.l lVar5, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        t(c1876s1, c1856n1, mVar, eVar, lVar, lVar2, lVar3, lVar4, lVar5, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<C1815d0> E(InterfaceC3928t5<? extends List<C1815d0>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float F(InterfaceC3827f2 interfaceC3827f2) {
        return interfaceC3827f2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(InterfaceC3827f2 interfaceC3827f2, float f11) {
        interfaceC3827f2.J(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 J(C1876s1 c1876s1, LifecycleOwner lifecycleOwner, C3812d1 c3812d1) {
        c1876s1.g0(lifecycleOwner);
        return new f();
    }

    private static final List<C1815d0> K(InterfaceC3928t5<? extends List<C1815d0>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List L(InterfaceC3928t5 interfaceC3928t5) {
        List<C1815d0> listK = K(interfaceC3928t5);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK) {
            if (kotlin.jvm.internal.s.e(((C1815d0) obj).getDestination().getNavigatorName(), "composable")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<C1815d0> M(InterfaceC3928t5<? extends List<C1815d0>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final AbstractC2194c0 N(g9.e eVar, z30.l lVar, z30.l lVar2, InterfaceC3848i2 interfaceC3848i2, InterfaceC2211i interfaceC2211i) {
        C1840j1 destination = ((C1815d0) interfaceC2211i.c()).getDestination();
        kotlin.jvm.internal.s.g(destination, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
        e.b bVar = (e.b) destination;
        AbstractC2194c0 abstractC2194c0 = null;
        if (eVar.r().getValue().booleanValue() || H(interfaceC3848i2)) {
            Iterator<C1840j1> it = C1840j1.INSTANCE.e(bVar).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC2194c0 abstractC2194c0E0 = e0(it.next(), interfaceC2211i);
                if (abstractC2194c0E0 != null) {
                    abstractC2194c0 = abstractC2194c0E0;
                    break;
                }
            }
            return abstractC2194c0 == null ? (AbstractC2194c0) lVar.invoke(interfaceC2211i) : abstractC2194c0;
        }
        Iterator<C1840j1> it2 = C1840j1.INSTANCE.e(bVar).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            AbstractC2194c0 abstractC2194c0C0 = c0(it2.next(), interfaceC2211i);
            if (abstractC2194c0C0 != null) {
                abstractC2194c0 = abstractC2194c0C0;
                break;
            }
        }
        return abstractC2194c0 == null ? (AbstractC2194c0) lVar2.invoke(interfaceC2211i) : abstractC2194c0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final AbstractC2200e0 O(g9.e eVar, z30.l lVar, z30.l lVar2, InterfaceC3848i2 interfaceC3848i2, InterfaceC2211i interfaceC2211i) {
        C1840j1 destination = ((C1815d0) interfaceC2211i.e()).getDestination();
        kotlin.jvm.internal.s.g(destination, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
        e.b bVar = (e.b) destination;
        AbstractC2200e0 abstractC2200e0 = null;
        if (eVar.r().getValue().booleanValue() || H(interfaceC3848i2)) {
            Iterator<C1840j1> it = C1840j1.INSTANCE.e(bVar).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC2200e0 abstractC2200e0F0 = f0(it.next(), interfaceC2211i);
                if (abstractC2200e0F0 != null) {
                    abstractC2200e0 = abstractC2200e0F0;
                    break;
                }
            }
            return abstractC2200e0 == null ? (AbstractC2200e0) lVar.invoke(interfaceC2211i) : abstractC2200e0;
        }
        Iterator<C1840j1> it2 = C1840j1.INSTANCE.e(bVar).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            AbstractC2200e0 abstractC2200e0D0 = d0(it2.next(), interfaceC2211i);
            if (abstractC2200e0D0 != null) {
                abstractC2200e0 = abstractC2200e0D0;
                break;
            }
        }
        return abstractC2200e0 == null ? (AbstractC2200e0) lVar2.invoke(interfaceC2211i) : abstractC2200e0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC2216j1 P(z30.l lVar, InterfaceC2211i interfaceC2211i) {
        InterfaceC2216j1 interfaceC2216j1G0;
        C1840j1 destination = ((C1815d0) interfaceC2211i.c()).getDestination();
        kotlin.jvm.internal.s.g(destination, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
        Iterator<C1840j1> it = C1840j1.INSTANCE.e((e.b) destination).iterator();
        while (true) {
            if (!it.hasNext()) {
                interfaceC2216j1G0 = null;
                break;
            }
            interfaceC2216j1G0 = g0(it.next(), interfaceC2211i);
            if (interfaceC2216j1G0 != null) {
                break;
            }
        }
        if (interfaceC2216j1G0 != null) {
            return interfaceC2216j1G0;
        }
        if (lVar != null) {
            return (InterfaceC2216j1) lVar.invoke(interfaceC2211i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 Q(InterfaceC3928t5 interfaceC3928t5, g9.e eVar, C3812d1 c3812d1) {
        return new g(interfaceC3928t5, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final C2248v R(f2.o0 o0Var, g9.e eVar, z30.l lVar, z30.l lVar2, z30.l lVar3, InterfaceC3928t5 interfaceC3928t5, InterfaceC3848i2 interfaceC3848i2, InterfaceC2211i interfaceC2211i) {
        float f11;
        if (!M(interfaceC3928t5).contains(interfaceC2211i.e())) {
            return C2199e.f(AbstractC2194c0.INSTANCE.a(), AbstractC2200e0.INSTANCE.a());
        }
        String id2 = ((C1815d0) interfaceC2211i.e()).getId();
        int iA = o0Var.a(id2);
        if (iA >= 0) {
            f11 = o0Var.values[iA];
        } else {
            o0Var.n(id2, 0.0f);
            f11 = 0.0f;
        }
        if (!kotlin.jvm.internal.s.e(((C1815d0) interfaceC2211i.c()).getId(), ((C1815d0) interfaceC2211i.e()).getId())) {
            f11 = (eVar.r().getValue().booleanValue() || H(interfaceC3848i2)) ? f11 - 1.0f : f11 + 1.0f;
        }
        o0Var.n(((C1815d0) interfaceC2211i.c()).getId(), f11);
        return new C2248v((AbstractC2194c0) lVar.invoke(interfaceC2211i), (AbstractC2200e0) lVar2.invoke(interfaceC2211i), f11, (InterfaceC2216j1) lVar3.invoke(interfaceC2211i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object S(C1815d0 c1815d0) {
        return c1815d0.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T(C1876s1 c1876s1, C1856n1 c1856n1, o4.m mVar, o4.e eVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.l lVar5, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        t(c1876s1, c1856n1, mVar, eVar, lVar, lVar2, lVar3, lVar4, lVar5, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U(C1876s1 c1876s1, C1856n1 c1856n1, o4.m mVar, o4.e eVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.l lVar5, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        t(c1876s1, c1856n1, mVar, eVar, lVar, lVar2, lVar3, lVar4, lVar5, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2194c0 V(InterfaceC2211i interfaceC2211i) {
        return C2188a0.o(i2.l.l(700, 0, null, 6, null), 0.0f, 2, null);
    }

    private static final AbstractC2194c0 c0(C1840j1 c1840j1, InterfaceC2211i<C1815d0> interfaceC2211i) {
        z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> lVarA0;
        if (c1840j1 instanceof e.b) {
            z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> lVarJ = ((e.b) c1840j1).J();
            if (lVarJ != null) {
                return lVarJ.invoke(interfaceC2211i);
            }
            return null;
        }
        if (!(c1840j1 instanceof d.a) || (lVarA0 = ((d.a) c1840j1).a0()) == null) {
            return null;
        }
        return lVarA0.invoke(interfaceC2211i);
    }

    private static final AbstractC2200e0 d0(C1840j1 c1840j1, InterfaceC2211i<C1815d0> interfaceC2211i) {
        z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> lVarB0;
        if (c1840j1 instanceof e.b) {
            z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> lVarK = ((e.b) c1840j1).K();
            if (lVarK != null) {
                return lVarK.invoke(interfaceC2211i);
            }
            return null;
        }
        if (!(c1840j1 instanceof d.a) || (lVarB0 = ((d.a) c1840j1).b0()) == null) {
            return null;
        }
        return lVarB0.invoke(interfaceC2211i);
    }

    private static final AbstractC2194c0 e0(C1840j1 c1840j1, InterfaceC2211i<C1815d0> interfaceC2211i) {
        z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> lVarC0;
        if (c1840j1 instanceof e.b) {
            z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> lVarL = ((e.b) c1840j1).L();
            if (lVarL != null) {
                return lVarL.invoke(interfaceC2211i);
            }
            return null;
        }
        if (!(c1840j1 instanceof d.a) || (lVarC0 = ((d.a) c1840j1).c0()) == null) {
            return null;
        }
        return lVarC0.invoke(interfaceC2211i);
    }

    private static final AbstractC2200e0 f0(C1840j1 c1840j1, InterfaceC2211i<C1815d0> interfaceC2211i) {
        z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> lVarD0;
        if (c1840j1 instanceof e.b) {
            z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> lVarM = ((e.b) c1840j1).M();
            if (lVarM != null) {
                return lVarM.invoke(interfaceC2211i);
            }
            return null;
        }
        if (!(c1840j1 instanceof d.a) || (lVarD0 = ((d.a) c1840j1).d0()) == null) {
            return null;
        }
        return lVarD0.invoke(interfaceC2211i);
    }

    private static final InterfaceC2216j1 g0(C1840j1 c1840j1, InterfaceC2211i<C1815d0> interfaceC2211i) {
        z30.l<InterfaceC2211i<C1815d0>, InterfaceC2216j1> lVarE0;
        if (c1840j1 instanceof e.b) {
            z30.l<InterfaceC2211i<C1815d0>, InterfaceC2216j1> lVarN = ((e.b) c1840j1).N();
            if (lVarN != null) {
                return lVarN.invoke(interfaceC2211i);
            }
            return null;
        }
        if (!(c1840j1 instanceof d.a) || (lVarE0 = ((d.a) c1840j1).e0()) == null) {
            return null;
        }
        return lVarE0.invoke(interfaceC2211i);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:298:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f7  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void t(final kotlin.C1876s1 r32, final kotlin.C1856n1 r33, o4.m r34, o4.e r35, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.AbstractC2194c0> r36, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.AbstractC2200e0> r37, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.AbstractC2194c0> r38, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.AbstractC2200e0> r39, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.InterfaceC2216j1> r40, kotlin.InterfaceC3901q r41, final int r42, final int r43) {
        /*
            Method dump skipped, instruction units count: 1532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g9.s0.t(e9.s1, e9.n1, o4.m, o4.e, z30.l, z30.l, z30.l, z30.l, z30.l, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void u(final kotlin.C1876s1 r29, final java.lang.Object r30, o4.m r31, o4.e r32, g40.d<?> r33, java.util.Map<g40.p, kotlin.AbstractC1895y1<?>> r34, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.AbstractC2194c0> r35, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.AbstractC2200e0> r36, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.AbstractC2194c0> r37, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.AbstractC2200e0> r38, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.InterfaceC2216j1> r39, final z30.l<? super kotlin.C1864p1, l30.j0> r40, kotlin.InterfaceC3901q r41, final int r42, final int r43, final int r44) {
        /*
            Method dump skipped, instruction units count: 763
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g9.s0.u(e9.s1, java.lang.Object, o4.m, o4.e, g40.d, java.util.Map, z30.l, z30.l, z30.l, z30.l, z30.l, z30.l, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void v(final kotlin.C1876s1 r27, final java.lang.String r28, o4.m r29, o4.e r30, java.lang.String r31, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.AbstractC2194c0> r32, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.AbstractC2200e0> r33, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.AbstractC2194c0> r34, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.AbstractC2200e0> r35, z30.l<kotlin.InterfaceC2211i<kotlin.C1815d0>, kotlin.InterfaceC2216j1> r36, final z30.l<? super kotlin.C1864p1, l30.j0> r37, kotlin.InterfaceC3901q r38, final int r39, final int r40, final int r41) {
        /*
            Method dump skipped, instruction units count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g9.s0.v(e9.s1, java.lang.String, o4.m, o4.e, java.lang.String, z30.l, z30.l, z30.l, z30.l, z30.l, z30.l, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2200e0 w(InterfaceC2211i interfaceC2211i) {
        return C2188a0.q(i2.l.l(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(C1876s1 c1876s1, String str, o4.m mVar, o4.e eVar, String str2, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.l lVar5, z30.l lVar6, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        v(c1876s1, str, mVar, eVar, str2, lVar, lVar2, lVar3, lVar4, lVar5, lVar6, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2194c0 y(InterfaceC2211i interfaceC2211i) {
        return C2188a0.o(i2.l.l(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2200e0 z(InterfaceC2211i interfaceC2211i) {
        return C2188a0.q(i2.l.l(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"g9/s0$f", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements InterfaceC3805c1 {
        @Override // kotlin.InterfaceC3805c1
        public void d() {
        }
    }
}
