package kotlin;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SizeF;
import com.adyen.threeds2.R;
import d8.s;
import f70.i;
import f70.n;
import f70.o0;
import h70.u;
import i70.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.InterfaceC1941o;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import l30.z;
import l6.j;
import p30.h;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: f8.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppWidgetUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a)\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f*\u00020\t2\u000e\b\u0001\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\f*\u00020\t2\u000e\b\u0001\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0003¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006*\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0006*\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\f*\u00020\tH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0017\u001a\u00020\u0016*\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0082\u0004ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0016\u0010\u001a\u001a\u00020\u0019*\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\"\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a*\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060!H\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\f*\b\u0012\u0004\u0012\u00020\u00060!H\u0001¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010-\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b-\u0010.\u001a\u0013\u00100\u001a\u00020,*\u00020/H\u0000¢\u0006\u0004\b0\u00101\u001a1\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020)\u0018\u00010\n07*\u0002022\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0000¢\u0006\u0004\b8\u00109\"\u0018\u0010\u0003\u001a\u00020\u0002*\u0002038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;\"\u0018\u0010>\u001a\u00020\u0016*\u00020/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=\"\u0018\u0010@\u001a\u00020\u0016*\u00020/8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010=\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A"}, d2 = {"Landroid/util/DisplayMetrics;", "displayMetrics", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", "", "appWidgetId", "Ll6/l;", "a", "(Landroid/util/DisplayMetrics;Landroid/appwidget/AppWidgetManager;I)J", "Landroid/os/Bundle;", "Lkotlin/Function0;", "minSize", "", "d", "(Landroid/os/Bundle;Lz30/a;)Ljava/util/List;", "c", "e", "(Landroid/os/Bundle;)Ll6/l;", "g", "f", "(Landroid/os/Bundle;)Ljava/util/List;", "other", "", "i", "(JJ)Z", "Landroid/util/SizeF;", "r", "(J)Landroid/util/SizeF;", "widgetSize", "layoutSize", "", "p", "(JJ)F", "", "layoutSizes", "h", "(JLjava/util/Collection;)Ll6/l;", "o", "(Ljava/util/Collection;)Ljava/util/List;", "", "throwable", "Ll30/j0;", "m", "(Ljava/lang/Throwable;)V", "", "b", "(I)Ljava/lang/String;", "Lf8/c;", "q", "(Lf8/c;)Ljava/lang/String;", "Lf8/e0;", "Landroid/content/Context;", "context", "Ld8/s;", "id", "Li70/g;", "n", "(Lf8/e0;Landroid/content/Context;Ld8/s;)Li70/g;", "j", "(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;", "k", "(Lf8/c;)Z", "isFakeId", "l", "isRealId", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1914f {

    /* JADX INFO: renamed from: f8.f$a */
    /* JADX INFO: compiled from: AppWidgetUtils.kt */
    @f(c = "androidx.glance.appwidget.AppWidgetUtilsKt$runGlance$1", f = "AppWidgetUtils.kt", l = {263}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh70/u;", "Lkotlin/Function0;", "Ll30/j0;", "<anonymous>", "(Lh70/u;)V"}, k = 3, mv = {1, 8, 0})
    static final class a extends m implements p<u<? super p<? super InterfaceC3901q, ? super Integer, ? extends j0>>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f27681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC1912e0 f27682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f27683d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ s f27684e;

        /* JADX INFO: renamed from: f8.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppWidgetUtils.kt */
        @f(c = "androidx.glance.appwidget.AppWidgetUtilsKt$runGlance$1$1", f = "AppWidgetUtils.kt", l = {263}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
        static final class C0395a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f27685a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AbstractC1912e0 f27686b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Context f27687c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ s f27688d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0395a(AbstractC1912e0 abstractC1912e0, Context context, s sVar, Continuation<? super C0395a> continuation) {
                super(2, continuation);
                this.f27686b = abstractC1912e0;
                this.f27687c = context;
                this.f27688d = sVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0395a(this.f27686b, this.f27687c, this.f27688d, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0395a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f27685a;
                if (i11 == 0) {
                    v.b(obj);
                    AbstractC1912e0 abstractC1912e0 = this.f27686b;
                    Context context = this.f27687c;
                    s sVar = this.f27688d;
                    this.f27685a = 1;
                    if (abstractC1912e0.i(context, sVar, this) == objF) {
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

        /* JADX INFO: renamed from: f8.f$a$b, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: AppWidgetUtils.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function0;", "Ll30/j0;", "content", "", "o0", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class Function0 implements InterfaceC1941o {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AtomicReference<n<?>> f27689a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ u<p<? super InterfaceC3901q, ? super Integer, j0>> f27690b;

            /* JADX INFO: renamed from: f8.f$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppWidgetUtils.kt */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
            static final class C0396a extends kotlin.jvm.internal.u implements l<Throwable, j0> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ u<p<? super InterfaceC3901q, ? super Integer, j0>> f27691b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0396a(u<? super p<? super InterfaceC3901q, ? super Integer, j0>> uVar) {
                    super(1);
                    this.f27691b = uVar;
                }

                public final void a(Throwable th2) {
                    this.f27691b.a(null);
                }

                @Override // z30.l
                public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
                    a(th2);
                    return j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: f8.f$a$b$b */
            /* JADX INFO: compiled from: AppWidgetUtils.kt */
            @f(c = "androidx.glance.appwidget.AppWidgetUtilsKt$runGlance$1$receiver$1", f = "AppWidgetUtils.kt", l = {309}, m = "provideContent")
            @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class b extends d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f27692a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f27693b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f27694c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                /* synthetic */ Object f27695d;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                int f27697f;

                b(Continuation<? super b> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f27695d = obj;
                    this.f27697f |= Integer.MIN_VALUE;
                    return Function0.this.o0(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            Function0(AtomicReference<n<?>> atomicReference, u<? super p<? super InterfaceC3901q, ? super Integer, j0>> uVar) {
                this.f27689a = atomicReference;
                this.f27690b = uVar;
            }

            @Override // p30.h
            public <R> R fold(R r11, p<? super R, ? super h.b, ? extends R> pVar) {
                return (R) InterfaceC1941o.a.a(this, r11, pVar);
            }

            @Override // p30.h.b, p30.h
            public <E extends h.b> E get(h.c<E> cVar) {
                return (E) InterfaceC1941o.a.b(this, cVar);
            }

            @Override // p30.h
            public h minusKey(h.c<?> cVar) {
                return InterfaceC1941o.a.c(this, cVar);
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlin.InterfaceC1941o
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object o0(z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r7, kotlin.coroutines.Continuation<?> r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof kotlin.C1914f.a.Function0.b
                    if (r0 == 0) goto L13
                    r0 = r8
                    f8.f$a$b$b r0 = (kotlin.C1914f.a.Function0.b) r0
                    int r1 = r0.f27697f
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f27697f = r1
                    goto L18
                L13:
                    f8.f$a$b$b r0 = new f8.f$a$b$b
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.f27695d
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f27697f
                    r3 = 1
                    if (r2 == 0) goto L3d
                    if (r2 == r3) goto L2d
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L2d:
                    java.lang.Object r7 = r0.f27694c
                    h70.u r7 = (h70.u) r7
                    java.lang.Object r7 = r0.f27693b
                    java.util.concurrent.atomic.AtomicReference r7 = (java.util.concurrent.atomic.AtomicReference) r7
                    java.lang.Object r7 = r0.f27692a
                    z30.p r7 = (z30.p) r7
                    l30.v.b(r8)
                    goto L83
                L3d:
                    l30.v.b(r8)
                    java.util.concurrent.atomic.AtomicReference<f70.n<?>> r8 = r6.f27689a
                    h70.u<z30.p<? super z3.q, ? super java.lang.Integer, l30.j0>> r2 = r6.f27690b
                    r0.f27692a = r7
                    r0.f27693b = r8
                    r0.f27694c = r2
                    r0.f27697f = r3
                    f70.p r4 = new f70.p
                    kotlin.coroutines.Continuation r5 = q30.b.c(r0)
                    r4.<init>(r5, r3)
                    r4.B()
                    f8.f$a$b$a r5 = new f8.f$a$b$a
                    r5.<init>(r2)
                    r4.v(r5)
                    java.lang.Object r8 = r8.getAndSet(r4)
                    f70.n r8 = (f70.n) r8
                    if (r8 == 0) goto L70
                    r5 = 0
                    boolean r8 = f70.n.a.a(r8, r5, r3, r5)
                    kotlin.coroutines.jvm.internal.b.a(r8)
                L70:
                    r2.a(r7)
                    java.lang.Object r7 = r4.u()
                    java.lang.Object r8 = q30.b.f()
                    if (r7 != r8) goto L80
                    kotlin.coroutines.jvm.internal.h.c(r0)
                L80:
                    if (r7 != r1) goto L83
                    return r1
                L83:
                    kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
                    r7.<init>()
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C1914f.a.Function0.o0(z30.p, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // p30.h
            public h plus(h hVar) {
                return InterfaceC1941o.a.d(this, hVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC1912e0 abstractC1912e0, Context context, s sVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f27682c = abstractC1912e0;
            this.f27683d = context;
            this.f27684e = sVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f27682c, this.f27683d, this.f27684e, continuation);
            aVar.f27681b = obj;
            return aVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(u<? super p<? super InterfaceC3901q, ? super Integer, j0>> uVar, Continuation<? super j0> continuation) {
            return ((a) create(uVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f27680a;
            if (i11 == 0) {
                v.b(obj);
                Function0 function0 = new Function0(new AtomicReference(null), (u) this.f27681b);
                C0395a c0395a = new C0395a(this.f27682c, this.f27683d, this.f27684e, null);
                this.f27680a = 1;
                if (i.g(function0, c0395a, this) == objF) {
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

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(u<? super p<? super InterfaceC3901q, ? super Integer, ? extends j0>> uVar, Continuation<? super j0> continuation) {
            return invoke2((u<? super p<? super InterfaceC3901q, ? super Integer, j0>>) uVar, continuation);
        }
    }

    /* JADX INFO: renamed from: f8.f$b */
    /* JADX INFO: compiled from: AppWidgetUtils.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll6/l;", "it", "", "a", "(J)Ljava/lang/Comparable;"}, k = 3, mv = {1, 8, 0})
    static final class b extends kotlin.jvm.internal.u implements l<l6.l, Comparable<?>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f27698b = new b();

        b() {
            super(1);
        }

        public final Comparable<?> a(long j11) {
            return Float.valueOf(l6.l.j(j11) * l6.l.i(j11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Comparable<?> invoke(l6.l lVar) {
            return a(lVar.getPackedValue());
        }
    }

    /* JADX INFO: renamed from: f8.f$c */
    /* JADX INFO: compiled from: AppWidgetUtils.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll6/l;", "it", "", "a", "(J)Ljava/lang/Comparable;"}, k = 3, mv = {1, 8, 0})
    static final class c extends kotlin.jvm.internal.u implements l<l6.l, Comparable<?>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f27699b = new c();

        c() {
            super(1);
        }

        public final Comparable<?> a(long j11) {
            return Float.valueOf(l6.l.j(j11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Comparable<?> invoke(l6.l lVar) {
            return a(lVar.getPackedValue());
        }
    }

    public static final long a(DisplayMetrics displayMetrics, AppWidgetManager appWidgetManager, int i11) {
        AppWidgetProviderInfo appWidgetInfo = appWidgetManager.getAppWidgetInfo(i11);
        if (appWidgetInfo == null) {
            return l6.l.INSTANCE.b();
        }
        return j.a(C1943o1.c(Math.min(appWidgetInfo.minWidth, (appWidgetInfo.resizeMode & 1) != 0 ? appWidgetInfo.minResizeWidth : Integer.MAX_VALUE), displayMetrics), C1943o1.c(Math.min(appWidgetInfo.minHeight, (appWidgetInfo.resizeMode & 2) != 0 ? appWidgetInfo.minResizeHeight : Integer.MAX_VALUE), displayMetrics));
    }

    public static final String b(int i11) {
        return "appWidget-" + i11;
    }

    private static final List<l6.l> c(Bundle bundle, z30.a<l6.l> aVar) {
        int i11 = bundle.getInt("appWidgetMinHeight", 0);
        int i12 = bundle.getInt("appWidgetMaxHeight", 0);
        int i13 = bundle.getInt("appWidgetMinWidth", 0);
        int i14 = bundle.getInt("appWidgetMaxWidth", 0);
        return (i11 == 0 || i12 == 0 || i13 == 0 || i14 == 0) ? kotlin.collections.u.e(aVar.invoke()) : kotlin.collections.u.q(l6.l.c(j.a(l6.i.j(i13), l6.i.j(i12))), l6.l.c(j.a(l6.i.j(i14), l6.i.j(i11))));
    }

    public static final List<l6.l> d(Bundle bundle, z30.a<l6.l> aVar) {
        ArrayList<SizeF> parcelableArrayList = bundle.getParcelableArrayList("appWidgetSizes");
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            return c(bundle, aVar);
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(parcelableArrayList, 10));
        for (SizeF sizeF : parcelableArrayList) {
            arrayList.add(l6.l.c(j.a(l6.i.j(sizeF.getWidth()), l6.i.j(sizeF.getHeight()))));
        }
        return arrayList;
    }

    private static final l6.l e(Bundle bundle) {
        int i11 = bundle.getInt("appWidgetMinHeight", 0);
        int i12 = bundle.getInt("appWidgetMaxWidth", 0);
        if (i11 == 0 || i12 == 0) {
            return null;
        }
        return l6.l.c(j.a(l6.i.j(i12), l6.i.j(i11)));
    }

    public static final List<l6.l> f(Bundle bundle) {
        return kotlin.collections.u.s(e(bundle), g(bundle));
    }

    private static final l6.l g(Bundle bundle) {
        int i11 = bundle.getInt("appWidgetMaxHeight", 0);
        int i12 = bundle.getInt("appWidgetMinWidth", 0);
        if (i11 == 0 || i12 == 0) {
            return null;
        }
        return l6.l.c(j.a(l6.i.j(i12), l6.i.j(i11)));
    }

    public static final l6.l h(long j11, Collection<l6.l> collection) {
        Object next;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            long packedValue = ((l6.l) it.next()).getPackedValue();
            l30.s sVarA = i(packedValue, j11) ? z.a(l6.l.c(packedValue), Float.valueOf(p(j11, packedValue))) : null;
            if (sVarA != null) {
                arrayList.add(sVarA);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                float fFloatValue = ((Number) ((l30.s) next).d()).floatValue();
                do {
                    Object next2 = it2.next();
                    float fFloatValue2 = ((Number) ((l30.s) next2).d()).floatValue();
                    if (Float.compare(fFloatValue, fFloatValue2) > 0) {
                        next = next2;
                        fFloatValue = fFloatValue2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        l30.s sVar = (l30.s) next;
        if (sVar != null) {
            return (l6.l) sVar.c();
        }
        return null;
    }

    private static final boolean i(long j11, long j12) {
        float f11 = 1;
        return ((float) Math.ceil((double) l6.l.j(j12))) + f11 > l6.l.j(j11) && ((float) Math.ceil((double) l6.l.i(j12))) + f11 > l6.l.i(j11);
    }

    public static final AppWidgetManager j(Context context) {
        Object systemService = context.getSystemService("appwidget");
        kotlin.jvm.internal.s.g(systemService, "null cannot be cast to non-null type android.appwidget.AppWidgetManager");
        return (AppWidgetManager) systemService;
    }

    public static final boolean k(AppWidgetId appWidgetId) {
        int appWidgetId2 = appWidgetId.getAppWidgetId();
        return Integer.MIN_VALUE <= appWidgetId2 && appWidgetId2 < -1;
    }

    public static final boolean l(AppWidgetId appWidgetId) {
        return !k(appWidgetId);
    }

    public static final void m(Throwable th2) {
        Log.e("GlanceAppWidget", "Error in Glance App Widget", th2);
    }

    public static final g<p<InterfaceC3901q, Integer, j0>> n(AbstractC1912e0 abstractC1912e0, Context context, s sVar) {
        return i70.i.h(new a(abstractC1912e0, context, sVar, null));
    }

    public static final List<l6.l> o(Collection<l6.l> collection) {
        return kotlin.collections.u.Y0(collection, o30.a.c(b.f27698b, c.f27699b));
    }

    private static final float p(long j11, long j12) {
        float fJ = l6.l.j(j11) - l6.l.j(j12);
        float fI = l6.l.i(j11) - l6.l.i(j12);
        return (fJ * fJ) + (fI * fI);
    }

    public static final String q(AppWidgetId appWidgetId) {
        return b(appWidgetId.getAppWidgetId());
    }

    public static final SizeF r(long j11) {
        return new SizeF(l6.l.j(j11), l6.l.i(j11));
    }
}
