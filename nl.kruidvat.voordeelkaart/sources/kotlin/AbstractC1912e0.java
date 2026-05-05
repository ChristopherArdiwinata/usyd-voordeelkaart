package kotlin;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import d8.s;
import kotlin.InterfaceC1919g1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l30.v;
import o8.h;
import o8.j;
import o8.k;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: f8.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GlanceAppWidget.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JZ\u0010\u0013\u001a\u00020\u0011*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2(\u0010\u0012\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0017\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u0019\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0019\u0010\u0018J \u0010\u001a\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u001a\u0010\u0018J \u0010\u001c\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0002H\u0080@¢\u0006\u0004\b\u001c\u0010\u001dJ,\u0010\u001e\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0080@¢\u0006\u0004\b\u001e\u0010\u001fJ4\u0010\"\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0080@¢\u0006\u0004\b\"\u0010#J(\u0010$\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0080@¢\u0006\u0004\b$\u0010\u001fJ/\u0010'\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001c\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010,R\u001a\u00102\u001a\u00020.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010/\u001a\u0004\b0\u00101R \u00107\u001a\b\u0012\u0002\b\u0003\u0018\u0001038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00104\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lf8/e0;", "", "", "errorUiLayout", "<init>", "(I)V", "Lo8/h;", "Landroid/content/Context;", "context", "Lf8/c;", "glanceId", "Landroid/os/Bundle;", "options", "Lkotlin/Function3;", "Lo8/k;", "Lf8/e;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "block", "c", "(Lo8/h;Landroid/content/Context;Lf8/c;Landroid/os/Bundle;Lz30/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld8/s;", "id", "i", "(Landroid/content/Context;Ld8/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "m", "appWidgetId", "a", "(Landroid/content/Context;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "(Landroid/content/Context;ILandroid/os/Bundle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "actionKey", "k", "(Landroid/content/Context;ILjava/lang/String;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "", "throwable", "f", "(Landroid/content/Context;Ld8/s;ILjava/lang/Throwable;)V", "I", "b", "()I", "Lo8/h;", "sessionManager", "Lf8/g1;", "Lf8/g1;", "d", "()Lf8/g1;", "sizeMode", "Lp8/c;", "Lp8/c;", "e", "()Lp8/c;", "stateDefinition", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC1912e0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f27643e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int errorUiLayout;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h sessionManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1919g1 sizeMode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p8.c<?> stateDefinition;

    /* JADX INFO: renamed from: f8.e0$a */
    /* JADX INFO: compiled from: GlanceAppWidget.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.GlanceAppWidget", f = "GlanceAppWidget.kt", l = {R.styleable.AppCompatTheme_windowMinWidthMajor, 128, 135, 135, 135, 135}, m = "deleted$glance_appwidget_release")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f27648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f27649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f27650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f27651d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f27652e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f27654g;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f27652e = obj;
            this.f27654g |= Integer.MIN_VALUE;
            return AbstractC1912e0.this.a(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: f8.e0$b */
    /* JADX INFO: compiled from: GlanceAppWidget.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.GlanceAppWidget$deleted$2", f = "GlanceAppWidget.kt", l = {R.styleable.AppCompatTheme_windowMinWidthMinor}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo8/k;", "Ll30/j0;", "<anonymous>", "(Lo8/k;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends m implements p<k, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f27656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AppWidgetId f27657c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AppWidgetId appWidgetId, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f27657c = appWidgetId;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(k kVar, Continuation<? super j0> continuation) {
            return ((b) create(kVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f27657c, continuation);
            bVar.f27656b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f27655a;
            if (i11 == 0) {
                v.b(obj);
                k kVar = (k) this.f27656b;
                String strQ = C1914f.q(this.f27657c);
                this.f27655a = 1;
                if (kVar.b(strQ, this) == objF) {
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

    /* JADX INFO: renamed from: f8.e0$c */
    /* JADX INFO: compiled from: GlanceAppWidget.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.GlanceAppWidget$getOrCreateAppWidgetSession$2", f = "GlanceAppWidget.kt", l = {237, 238, 241}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo8/k;", "Ll30/j0;", "<anonymous>", "(Lo8/k;)V"}, k = 3, mv = {1, 8, 0})
    static final class c extends m implements p<k, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f27659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f27660c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AppWidgetId f27661d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AbstractC1912e0 f27662e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Bundle f27663f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ q<k, C1911e, Continuation<? super j0>, Object> f27664g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Context context, AppWidgetId appWidgetId, AbstractC1912e0 abstractC1912e0, Bundle bundle, q<? super k, ? super C1911e, ? super Continuation<? super j0>, ? extends Object> qVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f27660c = context;
            this.f27661d = appWidgetId;
            this.f27662e = abstractC1912e0;
            this.f27663f = bundle;
            this.f27664g = qVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(k kVar, Continuation<? super j0> continuation) {
            return ((c) create(kVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f27660c, this.f27661d, this.f27662e, this.f27663f, this.f27664g, continuation);
            cVar.f27659b = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0091, code lost:
        
            if (r5.invoke(r2, (kotlin.C1911e) r4, r17) != r1) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                r17 = this;
                r0 = r17
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f27658a
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L32
                if (r2 == r5) goto L28
                if (r2 == r4) goto L20
                if (r2 != r3) goto L18
                l30.v.b(r18)
                goto L94
            L18:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L20:
                java.lang.Object r2 = r0.f27659b
                o8.k r2 = (o8.k) r2
                l30.v.b(r18)
                goto L75
            L28:
                java.lang.Object r2 = r0.f27659b
                o8.k r2 = (o8.k) r2
                l30.v.b(r18)
                r5 = r18
                goto L4c
            L32:
                l30.v.b(r18)
                java.lang.Object r2 = r0.f27659b
                o8.k r2 = (o8.k) r2
                android.content.Context r6 = r0.f27660c
                f8.c r7 = r0.f27661d
                java.lang.String r7 = kotlin.C1914f.q(r7)
                r0.f27659b = r2
                r0.f27658a = r5
                java.lang.Object r5 = r2.d(r6, r7, r0)
                if (r5 != r1) goto L4c
                goto L93
            L4c:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 != 0) goto L75
                android.content.Context r5 = r0.f27660c
                f8.e r6 = new f8.e
                f8.e0 r7 = r0.f27662e
                f8.c r8 = r0.f27661d
                android.os.Bundle r9 = r0.f27663f
                r15 = 248(0xf8, float:3.48E-43)
                r16 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                r0.f27659b = r2
                r0.f27658a = r4
                java.lang.Object r4 = r2.a(r5, r6, r0)
                if (r4 != r1) goto L75
                goto L93
            L75:
                f8.c r4 = r0.f27661d
                java.lang.String r4 = kotlin.C1914f.q(r4)
                o8.g r4 = r2.c(r4)
                java.lang.String r5 = "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession"
                kotlin.jvm.internal.s.g(r4, r5)
                f8.e r4 = (kotlin.C1911e) r4
                z30.q<o8.k, f8.e, kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r5 = r0.f27664g
                r6 = 0
                r0.f27659b = r6
                r0.f27658a = r3
                java.lang.Object r2 = r5.invoke(r2, r4, r0)
                if (r2 != r1) goto L94
            L93:
                return r1
            L94:
                l30.j0 r1 = l30.j0.f45804a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC1912e0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: f8.e0$d */
    /* JADX INFO: compiled from: GlanceAppWidget.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.GlanceAppWidget$resize$2", f = "GlanceAppWidget.kt", l = {193}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lo8/k;", "Lf8/e;", "session", "Ll30/j0;", "<anonymous>", "(Lo8/k;Lf8/e;)V"}, k = 3, mv = {1, 8, 0})
    static final class d extends m implements q<k, C1911e, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f27666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Bundle f27667c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Bundle bundle, Continuation<? super d> continuation) {
            super(3, continuation);
            this.f27667c = bundle;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(k kVar, C1911e c1911e, Continuation<? super j0> continuation) {
            d dVar = new d(this.f27667c, continuation);
            dVar.f27666b = c1911e;
            return dVar.invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f27665a;
            if (i11 == 0) {
                v.b(obj);
                C1911e c1911e = (C1911e) this.f27666b;
                Bundle bundle = this.f27667c;
                this.f27665a = 1;
                if (c1911e.B(bundle, this) == objF) {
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

    /* JADX INFO: renamed from: f8.e0$e */
    /* JADX INFO: compiled from: GlanceAppWidget.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.GlanceAppWidget$triggerAction$2", f = "GlanceAppWidget.kt", l = {172}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lo8/k;", "Lf8/e;", "session", "Ll30/j0;", "<anonymous>", "(Lo8/k;Lf8/e;)V"}, k = 3, mv = {1, 8, 0})
    static final class e extends m implements q<k, C1911e, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f27669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f27670c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, Continuation<? super e> continuation) {
            super(3, continuation);
            this.f27670c = str;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(k kVar, C1911e c1911e, Continuation<? super j0> continuation) {
            e eVar = new e(this.f27670c, continuation);
            eVar.f27669b = c1911e;
            return eVar.invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f27668a;
            if (i11 == 0) {
                v.b(obj);
                C1911e c1911e = (C1911e) this.f27669b;
                String str = this.f27670c;
                this.f27668a = 1;
                if (c1911e.y(str, this) == objF) {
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

    /* JADX INFO: renamed from: f8.e0$f */
    /* JADX INFO: compiled from: GlanceAppWidget.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.appwidget.GlanceAppWidget$update$4", f = "GlanceAppWidget.kt", l = {151, 152, 156}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo8/k;", "Ll30/j0;", "<anonymous>", "(Lo8/k;)V"}, k = 3, mv = {1, 8, 0})
    static final class f extends m implements p<k, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f27672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f27673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AppWidgetId f27674d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AbstractC1912e0 f27675e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Bundle f27676f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context, AppWidgetId appWidgetId, AbstractC1912e0 abstractC1912e0, Bundle bundle, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f27673c = context;
            this.f27674d = appWidgetId;
            this.f27675e = abstractC1912e0;
            this.f27676f = bundle;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(k kVar, Continuation<? super j0> continuation) {
            return ((f) create(kVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f27673c, this.f27674d, this.f27675e, this.f27676f, continuation);
            fVar.f27672b = obj;
            return fVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x006f, code lost:
        
            if (r2.a(r3, r7, r18) == r1) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x008e, code lost:
        
            if (((kotlin.C1911e) r2).C(r18) == r1) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                r18 = this;
                r0 = r18
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f27671a
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L2e
                if (r2 == r5) goto L24
                if (r2 == r4) goto L20
                if (r2 != r3) goto L18
                l30.v.b(r19)
                goto L91
            L18:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L20:
                l30.v.b(r19)
                goto L72
            L24:
                java.lang.Object r2 = r0.f27672b
                o8.k r2 = (o8.k) r2
                l30.v.b(r19)
                r5 = r19
                goto L48
            L2e:
                l30.v.b(r19)
                java.lang.Object r2 = r0.f27672b
                o8.k r2 = (o8.k) r2
                android.content.Context r6 = r0.f27673c
                f8.c r7 = r0.f27674d
                java.lang.String r7 = kotlin.C1914f.q(r7)
                r0.f27672b = r2
                r0.f27671a = r5
                java.lang.Object r5 = r2.d(r6, r7, r0)
                if (r5 != r1) goto L48
                goto L90
            L48:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                r6 = 0
                if (r5 != 0) goto L75
                android.content.Context r3 = r0.f27673c
                f8.e r7 = new f8.e
                f8.e0 r8 = r0.f27675e
                f8.c r9 = r0.f27674d
                android.os.Bundle r10 = r0.f27676f
                r16 = 248(0xf8, float:3.48E-43)
                r17 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                r0.f27672b = r6
                r0.f27671a = r4
                java.lang.Object r2 = r2.a(r3, r7, r0)
                if (r2 != r1) goto L72
                goto L90
            L72:
                l30.j0 r1 = l30.j0.f45804a
                return r1
            L75:
                f8.c r4 = r0.f27674d
                java.lang.String r4 = kotlin.C1914f.q(r4)
                o8.g r2 = r2.c(r4)
                java.lang.String r4 = "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession"
                kotlin.jvm.internal.s.g(r2, r4)
                f8.e r2 = (kotlin.C1911e) r2
                r0.f27672b = r6
                r0.f27671a = r3
                java.lang.Object r2 = r2.C(r0)
                if (r2 != r1) goto L91
            L90:
                return r1
            L91:
                l30.j0 r1 = l30.j0.f45804a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC1912e0.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public AbstractC1912e0() {
        this(0, 1, null);
    }

    private final Object c(h hVar, Context context, AppWidgetId appWidgetId, Bundle bundle, q<? super k, ? super C1911e, ? super Continuation<? super j0>, ? extends Object> qVar, Continuation<? super j0> continuation) {
        Object objA = hVar.a(new c(context, appWidgetId, this, bundle, qVar, null), continuation);
        return objA == q30.b.f() ? objA : j0.f45804a;
    }

    static /* synthetic */ Object h(AbstractC1912e0 abstractC1912e0, Context context, s sVar, Continuation<? super j0> continuation) {
        return j0.f45804a;
    }

    public static /* synthetic */ Object l(AbstractC1912e0 abstractC1912e0, Context context, int i11, String str, Bundle bundle, Continuation continuation, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: triggerAction");
        }
        if ((i12 & 8) != 0) {
            bundle = null;
        }
        return abstractC1912e0.k(context, i11, str, bundle, continuation);
    }

    public static /* synthetic */ Object o(AbstractC1912e0 abstractC1912e0, Context context, int i11, Bundle bundle, Continuation continuation, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i12 & 4) != 0) {
            bundle = null;
        }
        return abstractC1912e0.n(context, i11, bundle, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b0, code lost:
    
        if (r2.c(r9, r10, r8, r0) == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00dd, code lost:
    
        if (r2.c(r9, r10, r8, r0) == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0119, code lost:
    
        if (r2.c(r9, r10, r8, r0) == r1) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.content.Context r8, int r9, kotlin.coroutines.Continuation<? super l30.j0> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC1912e0.a(android.content.Context, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public int getErrorUiLayout() {
        return this.errorUiLayout;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public InterfaceC1919g1 getSizeMode() {
        return this.sizeMode;
    }

    public p8.c<?> e() {
        return this.stateDefinition;
    }

    public void f(Context context, s glanceId, int appWidgetId, Throwable throwable) throws Throwable {
        if (getErrorUiLayout() == 0) {
            throw throwable;
        }
        AppWidgetManager.getInstance(context).updateAppWidget(appWidgetId, new RemoteViews(context.getPackageName(), getErrorUiLayout()));
    }

    public Object g(Context context, s sVar, Continuation<? super j0> continuation) {
        return h(this, context, sVar, continuation);
    }

    public abstract Object i(Context context, s sVar, Continuation<? super j0> continuation);

    public final Object j(Context context, int i11, Bundle bundle, Continuation<? super j0> continuation) {
        if ((getSizeMode() instanceof InterfaceC1919g1.c) || (Build.VERSION.SDK_INT > 31 && (getSizeMode() instanceof InterfaceC1919g1.b))) {
            return j0.f45804a;
        }
        Object objC = c(this.sessionManager, context, new AppWidgetId(i11), bundle, new d(bundle, null), continuation);
        return objC == q30.b.f() ? objC : j0.f45804a;
    }

    public final Object k(Context context, int i11, String str, Bundle bundle, Continuation<? super j0> continuation) {
        Object objC = c(this.sessionManager, context, new AppWidgetId(i11), bundle, new e(str, null), continuation);
        return objC == q30.b.f() ? objC : j0.f45804a;
    }

    public final Object m(Context context, s sVar, Continuation<? super j0> continuation) {
        if (!(sVar instanceof AppWidgetId) || !C1914f.l((AppWidgetId) sVar)) {
            throw new IllegalArgumentException("Invalid Glance ID");
        }
        Object objO = o(this, context, ((AppWidgetId) sVar).getAppWidgetId(), null, continuation, 4, null);
        return objO == q30.b.f() ? objO : j0.f45804a;
    }

    public final Object n(Context context, int i11, Bundle bundle, Continuation<? super j0> continuation) {
        C1931k1.f27815a.a();
        Object objA = this.sessionManager.a(new f(context, new AppWidgetId(i11), this, bundle, null), continuation);
        return objA == q30.b.f() ? objA : j0.f45804a;
    }

    public AbstractC1912e0(int i11) {
        this.errorUiLayout = i11;
        this.sessionManager = j.a();
        this.sizeMode = InterfaceC1919g1.c.f27751a;
        this.stateDefinition = p8.d.f61123a;
    }

    public /* synthetic */ AbstractC1912e0(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? C1959v0.f28100l3 : i11);
    }
}
