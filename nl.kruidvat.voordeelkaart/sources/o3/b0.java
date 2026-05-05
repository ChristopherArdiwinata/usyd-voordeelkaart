package o3;

import android.app.RemoteAction;
import android.content.Context;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import com.adyen.threeds2.R;
import e6.LocaleList;
import java.util.List;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import o70.a;
import x5.a4;
import x5.z3;

/* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0015\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J<\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00172\"\u0010\u001b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u001e\u0010\u0012J*\u0010!\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096@¢\u0006\u0004\b!\u0010\"J \u0010#\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b#\u0010\u0012J7\u0010'\u001a\u00020\u0010*\u00020$2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00100%H\u0000¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010.R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R/\u0010@\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u0001088B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0014\u0010C\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lo3/b0;", "Lo3/w;", "Lp30/h;", "coroutineContext", "Landroid/content/Context;", "context", "Lo3/k0;", "selectedTextType", "Le6/e;", "localeList", "<init>", "(Lp30/h;Landroid/content/Context;Lo3/k0;Le6/e;)V", "", "text", "Lx5/z3;", "selection", "Ll30/j0;", "p", "(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/textclassifier/TextClassifier;", "textClassifier", "m", "(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "block", "q", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lu4/e;", "secondaryClickLocation", "b", "(Ljava/lang/CharSequence;JLu4/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Le3/a;", "Lkotlin/Function1;", "child", "l", "(Le3/a;Ljava/lang/CharSequence;JLz30/l;)V", "Landroid/view/textclassifier/TextClassification;", "s", "(Ljava/lang/CharSequence;J)Landroid/view/textclassifier/TextClassification;", "Lp30/h;", "Landroid/content/Context;", "Lo3/k0;", "d", "Le6/e;", "Lo70/a;", "e", "Lo70/a;", "mutex", "f", "Landroid/view/textclassifier/TextClassifier;", "textClassificationSession", "Lo3/x1;", "<set-?>", "g", "Lz3/i2;", "o", "()Lo3/x1;", "r", "(Lo3/x1;)V", "textClassificationResult", "h", "Ljava/lang/Object;", "AssistantItemKey", "Landroid/os/LocaleList;", "n", "()Landroid/os/LocaleList;", "androidLocalList", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b0 implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p30.h coroutineContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k0 selectedTextType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LocaleList localeList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private TextClassifier textClassificationSession;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final o70.a mutex = o70.g.b(false, 1, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 textClassificationResult = C3886n5.e(null, null, 2, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Object AssistantItemKey = new Object();

    /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl", f = "PlatformSelectionBehaviors.android.kt", l = {369, 380}, m = "classifyText-M8tDOmk", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f55675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f55676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f55677c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f55678d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f55679e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f55681g;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f55679e = obj;
            this.f55681g |= Integer.MIN_VALUE;
            return b0.this.m(null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$onShowContextMenuOrSelectionToolbar$2", f = "PlatformSelectionBehaviors.android.kt", l = {172}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/textclassifier/TextClassifier;", "Ll30/j0;", "<anonymous>", "(Landroid/view/textclassifier/TextClassifier;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<TextClassifier, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f55683b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CharSequence f55685d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f55686e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CharSequence charSequence, long j11, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f55685d = charSequence;
            this.f55686e = j11;
        }

        public final Object c(TextClassifier textClassifier, Continuation<? super l30.j0> continuation) {
            return ((b) create(textClassifier, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            b bVar = b0.this.new b(this.f55685d, this.f55686e, continuation);
            bVar.f55683b = obj;
            return bVar;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(TextClassifier textClassifier, Continuation<? super l30.j0> continuation) {
            return c(a0.a(textClassifier), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f55682a;
            if (i11 == 0) {
                l30.v.b(obj);
                TextClassifier textClassifierA = a0.a(this.f55683b);
                b0 b0Var = b0.this;
                CharSequence charSequence = this.f55685d;
                long j11 = this.f55686e;
                this.f55682a = 1;
                if (b0Var.m(charSequence, j11, textClassifierA, this) == objF) {
                    return objF;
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2", f = "PlatformSelectionBehaviors.android.kt", l = {369, 273, 282}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class c<T> extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f55687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f55688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f55689c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.p<TextClassifier, Continuation<? super T>, Object> f55691e;

        /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$1", f = "PlatformSelectionBehaviors.android.kt", l = {283}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super T>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f55692a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ TextClassifier f55693b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z30.p<TextClassifier, Continuation<? super T>, Object> f55694c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(TextClassifier textClassifier, z30.p<? super TextClassifier, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f55693b = textClassifier;
                this.f55694c = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f55693b, this.f55694c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super T> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f55692a;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                    return obj;
                }
                l30.v.b(obj);
                TextClassifier textClassifier = this.f55693b;
                if (textClassifier == null) {
                    return null;
                }
                z30.p<TextClassifier, Continuation<? super T>, Object> pVar = this.f55694c;
                this.f55692a = 1;
                Object objInvoke = pVar.invoke(textClassifier, this);
                return objInvoke == objF ? objF : objInvoke;
            }
        }

        /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$textClassificationSession$1$1", f = "PlatformSelectionBehaviors.android.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Landroid/view/textclassifier/TextClassifier;", "<anonymous>", "(Lf70/o0;)Landroid/view/textclassifier/TextClassifier;"}, k = 3, mv = {2, 0, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super TextClassifier>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f55695a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b0 f55696b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(b0 b0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f55696b = b0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f55696b, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super TextClassifier> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f55695a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                TextClassifier textClassifierA = c2.f55710a.a(this.f55696b.context, this.f55696b.selectedTextType);
                this.f55696b.textClassificationSession = textClassifierA;
                return textClassifierA;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(z30.p<? super TextClassifier, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f55691e = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return b0.this.new c(this.f55691e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super T> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x0094 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r9.f55689c
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L36
                if (r1 == r4) goto L29
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                l30.v.b(r10)
                return r10
            L16:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1e:
                java.lang.Object r1 = r9.f55687a
                o70.a r1 = (o70.a) r1
                l30.v.b(r10)     // Catch: java.lang.Throwable -> L26
                goto L76
            L26:
                r10 = move-exception
                goto L95
            L29:
                java.lang.Object r1 = r9.f55688b
                o3.b0 r1 = (o3.b0) r1
                java.lang.Object r4 = r9.f55687a
                o70.a r4 = (o70.a) r4
                l30.v.b(r10)
                r10 = r4
                goto L4e
            L36:
                l30.v.b(r10)
                o3.b0 r10 = o3.b0.this
                o70.a r10 = o3.b0.g(r10)
                o3.b0 r1 = o3.b0.this
                r9.f55687a = r10
                r9.f55688b = r1
                r9.f55689c = r4
                java.lang.Object r4 = r10.g(r5, r9)
                if (r4 != r0) goto L4e
                goto L93
            L4e:
                android.view.textclassifier.TextClassifier r4 = o3.b0.i(r1)     // Catch: java.lang.Throwable -> L5b
                if (r4 == 0) goto L5f
                boolean r6 = r4.isDestroyed()     // Catch: java.lang.Throwable -> L5b
                if (r6 == 0) goto L7b
                goto L5f
            L5b:
                r0 = move-exception
                r1 = r10
                r10 = r0
                goto L95
            L5f:
                o3.b0$c$b r4 = new o3.b0$c$b     // Catch: java.lang.Throwable -> L5b
                r4.<init>(r1, r5)     // Catch: java.lang.Throwable -> L5b
                r9.f55687a = r10     // Catch: java.lang.Throwable -> L5b
                r9.f55688b = r5     // Catch: java.lang.Throwable -> L5b
                r9.f55689c = r3     // Catch: java.lang.Throwable -> L5b
                r6 = 300(0x12c, double:1.48E-321)
                java.lang.Object r1 = f70.c3.e(r6, r4, r9)     // Catch: java.lang.Throwable -> L5b
                if (r1 != r0) goto L73
                goto L93
            L73:
                r8 = r1
                r1 = r10
                r10 = r8
            L76:
                android.view.textclassifier.TextClassifier r4 = o3.a0.a(r10)     // Catch: java.lang.Throwable -> L26
                r10 = r1
            L7b:
                r10.k(r5)
                o3.b0$c$a r10 = new o3.b0$c$a
                z30.p<android.view.textclassifier.TextClassifier, kotlin.coroutines.Continuation<? super T>, java.lang.Object> r1 = r9.f55691e
                r10.<init>(r4, r1, r5)
                r9.f55687a = r5
                r9.f55688b = r5
                r9.f55689c = r2
                r1 = 200(0xc8, double:9.9E-322)
                java.lang.Object r10 = f70.c3.e(r1, r10, r9)
                if (r10 != r0) goto L94
            L93:
                return r0
            L94:
                return r10
            L95:
                r1.k(r5)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: o3.b0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2", f = "PlatformSelectionBehaviors.android.kt", l = {369, 159}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/textclassifier/TextClassifier;", "Lx5/z3;", "<anonymous>", "(Landroid/view/textclassifier/TextClassifier;)Lx5/z3;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<TextClassifier, Continuation<? super z3>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f55697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f55698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f55699c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f55700d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f55701e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f55702f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ CharSequence f55703g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f55704h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ b0 f55705i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(CharSequence charSequence, long j11, b0 b0Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f55703g = charSequence;
            this.f55704h = j11;
            this.f55705i = b0Var;
        }

        public final Object c(TextClassifier textClassifier, Continuation<? super z3> continuation) {
            return ((d) create(textClassifier, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f55703g, this.f55704h, this.f55705i, continuation);
            dVar.f55702f = obj;
            return dVar;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(TextClassifier textClassifier, Continuation<? super z3> continuation) {
            return c(a0.a(textClassifier), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            long j11;
            b0 b0Var;
            o70.a aVar;
            CharSequence charSequence;
            long j12;
            TextSelection textSelectionA;
            Object objF = q30.b.f();
            int i11 = this.f55701e;
            if (i11 == 0) {
                l30.v.b(obj);
                TextClassifier textClassifierA = a0.a(this.f55702f);
                d0.a();
                TextSelection.Request.Builder defaultLocales = c0.a(this.f55703g, z3.l(this.f55704h), z3.k(this.f55704h)).setDefaultLocales(this.f55705i.n());
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 31) {
                    defaultLocales.setIncludeTextClassification(true);
                }
                TextSelection textSelectionSuggestSelection = textClassifierA.suggestSelection(defaultLocales.build());
                long jB = a4.b(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
                if (i12 < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                    b0 b0Var2 = this.f55705i;
                    CharSequence charSequence2 = this.f55703g;
                    this.f55700d = jB;
                    this.f55701e = 2;
                    if (b0Var2.m(charSequence2, jB, textClassifierA, this) != objF) {
                        j11 = jB;
                        j12 = j11;
                    }
                } else {
                    o70.a aVar2 = this.f55705i.mutex;
                    b0Var = this.f55705i;
                    CharSequence charSequence3 = this.f55703g;
                    this.f55702f = textSelectionSuggestSelection;
                    this.f55697a = aVar2;
                    this.f55698b = b0Var;
                    this.f55699c = charSequence3;
                    this.f55700d = jB;
                    this.f55701e = 1;
                    if (aVar2.g(null, this) != objF) {
                        aVar = aVar2;
                        charSequence = charSequence3;
                        j12 = jB;
                        textSelectionA = textSelectionSuggestSelection;
                        TextClassification textClassification = textSelectionA.getTextClassification();
                        kotlin.jvm.internal.s.f(textClassification);
                        b0Var.r(new TextClassificationResult(charSequence, j12, textClassification, null));
                        l30.j0 j0Var = l30.j0.f45804a;
                    }
                }
                return objF;
            }
            if (i11 == 1) {
                long j13 = this.f55700d;
                CharSequence charSequence4 = (CharSequence) this.f55699c;
                b0Var = (b0) this.f55698b;
                aVar = (o70.a) this.f55697a;
                textSelectionA = e0.a(this.f55702f);
                l30.v.b(obj);
                j12 = j13;
                charSequence = charSequence4;
                try {
                    TextClassification textClassification2 = textSelectionA.getTextClassification();
                    kotlin.jvm.internal.s.f(textClassification2);
                    b0Var.r(new TextClassificationResult(charSequence, j12, textClassification2, null));
                    l30.j0 j0Var2 = l30.j0.f45804a;
                } finally {
                    aVar.k(null);
                }
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = this.f55700d;
                l30.v.b(obj);
                j12 = j11;
            }
            return z3.b(j12);
        }
    }

    public b0(p30.h hVar, Context context, k0 k0Var, LocaleList localeList) {
        this.coroutineContext = hVar;
        this.context = context;
        this.selectedTextType = k0Var;
        this.localeList = localeList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.lang.CharSequence r21, long r22, android.view.textclassifier.TextClassifier r24, kotlin.coroutines.Continuation<? super l30.j0> r25) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.b0.m(java.lang.CharSequence, long, android.view.textclassifier.TextClassifier, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final android.os.LocaleList n() {
        android.os.LocaleList localeListC;
        LocaleList localeList = this.localeList;
        return (localeList == null || (localeListC = c2.f55710a.c(localeList)) == null) ? new android.os.LocaleList(e6.d.INSTANCE.a().getPlatformLocale()) : localeListC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TextClassificationResult o() {
        return (TextClassificationResult) this.textClassificationResult.getValue();
    }

    private final Object p(CharSequence charSequence, long j11, Continuation<? super l30.j0> continuation) {
        return (charSequence.length() == 0 || z3.h(j11)) ? l30.j0.f45804a : q(new b(charSequence, j11, null), continuation);
    }

    private final <T> Object q(z30.p<? super TextClassifier, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super T> continuation) {
        return f70.i.g(this.coroutineContext, new c(pVar, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(TextClassificationResult textClassificationResult) {
        this.textClassificationResult.setValue(textClassificationResult);
    }

    @Override // o3.w
    public Object a(CharSequence charSequence, long j11, Continuation<? super l30.j0> continuation) {
        Object objP = p(charSequence, j11, continuation);
        return objP == q30.b.f() ? objP : l30.j0.f45804a;
    }

    @Override // o3.w
    public Object b(CharSequence charSequence, long j11, u4.e eVar, Continuation<? super l30.j0> continuation) {
        Object objP = p(charSequence, j11, continuation);
        return objP == q30.b.f() ? objP : l30.j0.f45804a;
    }

    @Override // o3.w
    public Object c(CharSequence charSequence, long j11, Continuation<? super z3> continuation) {
        if (charSequence.length() == 0 || z3.h(j11)) {
            return null;
        }
        return q(new d(charSequence, j11, this, null), continuation);
    }

    public final void l(e3.a aVar, CharSequence charSequence, long j11, z30.l<? super e3.a, l30.j0> lVar) {
        TextClassification textClassificationS = s(charSequence, j11);
        if (textClassificationS == null) {
            lVar.invoke(aVar);
            return;
        }
        if (!textClassificationS.getActions().isEmpty()) {
            e3.c.c(aVar, this.AssistantItemKey, textClassificationS, 0);
        } else if (c2.f55710a.b(textClassificationS)) {
            e3.c.c(aVar, this.AssistantItemKey, textClassificationS, -1);
        }
        lVar.invoke(aVar);
        List<RemoteAction> actions = textClassificationS.getActions();
        int size = actions.size();
        for (int i11 = 0; i11 < size; i11++) {
            h3.v0.a(actions.get(i11));
            if (i11 > 0) {
                e3.c.c(aVar, this.AssistantItemKey, textClassificationS, i11);
            }
        }
    }

    public final TextClassification s(CharSequence text, long selection) {
        if (!a.C0881a.b(this.mutex, null, 1, null)) {
            return null;
        }
        TextClassificationResult textClassificationResultO = o();
        TextClassification textClassification = (textClassificationResultO == null || !h0.g(textClassificationResultO, text, selection)) ? null : textClassificationResultO.getTextClassification();
        a.C0881a.c(this.mutex, null, 1, null);
        return textClassification;
    }
}
