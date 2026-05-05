package lm;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import f70.e1;
import f70.o0;
import hm.d0;
import hm.e0;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import l30.v;
import lm.n;

/* JADX INFO: compiled from: rememberLottieComposition.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ao\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022*\b\u0002\u0010\r\u001a$\b\u0001\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aN\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015\u001a9\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a \u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0082@¢\u0006\u0004\b\u001b\u0010\u001c\u001a*\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0082@¢\u0006\u0004\b\u001f\u0010 \u001a)\u0010#\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010&\u001a2\u0010'\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b'\u0010(\u001a1\u0010+\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010,\u001a!\u00100\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u0002H\u0002¢\u0006\u0004\b0\u00101\u001a\u0017\u00102\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b2\u00103\u001a\u0013\u00104\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b4\u00103¨\u00067²\u0006\f\u00106\u001a\u0002058\nX\u008a\u0084\u0002"}, d2 = {"Llm/n;", "spec", "", "imageAssetsFolder", "fontAssetsFolder", "fontFileExtension", "cacheKey", "Lkotlin/Function3;", "", "", "Lkotlin/coroutines/Continuation;", "", "", "onRetry", "Llm/l;", "q", "(Llm/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz30/q;Lz3/q;II)Llm/l;", "Landroid/content/Context;", "context", "Lhm/f;", "l", "(Landroid/content/Context;Llm/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isWarmingCache", "Lhm/j0;", "m", "(Landroid/content/Context;Llm/n;Ljava/lang/String;Z)Lhm/j0;", "T", "g", "(Lhm/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composition", "Ll30/j0;", "k", "(Landroid/content/Context;Lhm/f;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhm/d0;", "asset", "o", "(Landroid/content/Context;Lhm/d0;Ljava/lang/String;)V", "n", "(Lhm/d0;)V", "j", "(Landroid/content/Context;Lhm/f;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lom/c;", "font", "p", "(Landroid/content/Context;Lom/c;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/graphics/Typeface;", "typeface", "style", "s", "(Landroid/graphics/Typeface;Ljava/lang/String;)Landroid/graphics/Typeface;", "i", "(Ljava/lang/String;)Ljava/lang/String;", "h", "Llm/m;", "result", "lottie-compose_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "kotlin.jvm.PlatformType", "c", "Ll30/j0;", "onResult", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    static final class a<T> implements e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.n<T> f48677a;

        /* JADX WARN: Multi-variable type inference failed */
        a(f70.n<? super T> nVar) {
            this.f48677a = nVar;
        }

        @Override // hm.e0
        public final void onResult(T t11) {
            if (this.f48677a.s()) {
                return;
            }
            this.f48677a.resumeWith(u.b(t11));
        }
    }

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "kotlin.jvm.PlatformType", "e", "Ll30/j0;", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 9, 0})
    static final class b<T> implements e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.n<T> f48678a;

        /* JADX WARN: Multi-variable type inference failed */
        b(f70.n<? super T> nVar) {
            this.f48678a = nVar;
        }

        @Override // hm.e0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onResult(Throwable th2) {
            if (this.f48678a.s()) {
                return;
            }
            f70.n<T> nVar = this.f48678a;
            u.Companion companion = u.INSTANCE;
            s.f(th2);
            nVar.resumeWith(u.b(v.a(th2)));
        }
    }

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadFontsFromAssets$2", f = "rememberLottieComposition.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ hm.f f48680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f48681c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f48682d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f48683e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(hm.f fVar, Context context, String str, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f48680b = fVar;
            this.f48681c = context;
            this.f48682d = str;
            this.f48683e = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f48680b, this.f48681c, this.f48682d, this.f48683e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f48679a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            for (om.c cVar : this.f48680b.g().values()) {
                Context context = this.f48681c;
                s.f(cVar);
                r.p(context, cVar, this.f48682d, this.f48683e);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadImagesFromAssets$2", f = "rememberLottieComposition.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ hm.f f48685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f48686c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f48687d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(hm.f fVar, Context context, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f48685b = fVar;
            this.f48686c = context;
            this.f48687d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f48685b, this.f48686c, this.f48687d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f48684a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            for (d0 d0Var : this.f48685b.j().values()) {
                s.f(d0Var);
                r.n(d0Var);
                r.o(this.f48686c, d0Var, this.f48687d);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt", f = "rememberLottieComposition.kt", l = {150, 151, 152}, m = "lottieComposition")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f48688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f48689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f48690c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f48691d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f48692e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f48693f;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f48692e = obj;
            this.f48693f |= Integer.MIN_VALUE;
            return r.l(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$1", f = "rememberLottieComposition.kt", l = {}, m = "invokeSuspend")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.q<Integer, Throwable, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48694a;

        f(Continuation<? super f> continuation) {
            super(3, continuation);
        }

        public final Object c(int i11, Throwable th2, Continuation<? super Boolean> continuation) {
            return new f(continuation).invokeSuspend(j0.f45804a);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Throwable th2, Continuation<? super Boolean> continuation) {
            return c(num.intValue(), th2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f48694a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return kotlin.coroutines.jvm.internal.b.a(false);
        }
    }

    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$3", f = "rememberLottieComposition.kt", l = {R.styleable.AppCompatTheme_ratingBarStyleIndicator, R.styleable.AppCompatTheme_searchViewStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f48695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f48696b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f48697c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.q<Integer, Throwable, Continuation<? super Boolean>, Object> f48698d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f48699e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ n f48700f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f48701g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f48702h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f48703i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f48704j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<m> f48705k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(z30.q<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> qVar, Context context, n nVar, String str, String str2, String str3, String str4, InterfaceC3848i2<m> interfaceC3848i2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f48698d = qVar;
            this.f48699e = context;
            this.f48700f = nVar;
            this.f48701g = str;
            this.f48702h = str2;
            this.f48703i = str3;
            this.f48704j = str4;
            this.f48705k = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new g(this.f48698d, this.f48699e, this.f48700f, this.f48701g, this.f48702h, this.f48703i, this.f48704j, this.f48705k, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(5:6|(3:47|7|8)|43|30|31) */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
        
            if (((java.lang.Boolean) r14).booleanValue() == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0090, code lost:
        
            if (r14 == r1) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a2, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ba A[ADDED_TO_REGION] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0090 -> B:43:0x0093). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r1 = q30.b.f()
                int r0 = r13.f48697c
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L34
                if (r0 == r3) goto L2a
                if (r0 != r2) goto L22
                int r4 = r13.f48696b
                java.lang.Object r0 = r13.f48695a
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                l30.v.b(r14)     // Catch: java.lang.Throwable -> L1a
                r11 = r13
                goto L93
            L1a:
                r0 = move-exception
                r14 = r0
                r11 = r4
                r4 = r14
                r14 = r11
                r11 = r13
                goto Lab
            L22:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L2a:
                int r0 = r13.f48696b
                java.lang.Object r4 = r13.f48695a
                java.lang.Throwable r4 = (java.lang.Throwable) r4
                l30.v.b(r14)
                goto L5f
            L34:
                l30.v.b(r14)
                r14 = 0
                r0 = 0
                r4 = r14
            L3a:
                z3.i2<lm.m> r14 = r13.f48705k
                lm.m r14 = lm.r.f(r14)
                boolean r14 = r14.l()
                if (r14 != 0) goto L6b
                if (r0 == 0) goto L67
                z30.q<java.lang.Integer, java.lang.Throwable, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> r14 = r13.f48698d
                java.lang.Integer r5 = kotlin.coroutines.jvm.internal.b.d(r0)
                kotlin.jvm.internal.s.f(r4)
                r13.f48695a = r4
                r13.f48696b = r0
                r13.f48697c = r3
                java.lang.Object r14 = r14.invoke(r5, r4, r13)
                if (r14 != r1) goto L5f
                r11 = r13
                goto L92
            L5f:
                java.lang.Boolean r14 = (java.lang.Boolean) r14
                boolean r14 = r14.booleanValue()
                if (r14 == 0) goto L6b
            L67:
                r12 = r4
                r4 = r0
                r0 = r12
                goto L6d
            L6b:
                r11 = r13
                goto Lae
            L6d:
                android.content.Context r5 = r13.f48699e     // Catch: java.lang.Throwable -> La8
                lm.n r6 = r13.f48700f     // Catch: java.lang.Throwable -> La8
                java.lang.String r14 = r13.f48701g     // Catch: java.lang.Throwable -> La8
                java.lang.String r7 = lm.r.b(r14)     // Catch: java.lang.Throwable -> La8
                java.lang.String r14 = r13.f48702h     // Catch: java.lang.Throwable -> La8
                java.lang.String r8 = lm.r.b(r14)     // Catch: java.lang.Throwable -> La8
                java.lang.String r14 = r13.f48703i     // Catch: java.lang.Throwable -> La8
                java.lang.String r9 = lm.r.a(r14)     // Catch: java.lang.Throwable -> La8
                java.lang.String r10 = r13.f48704j     // Catch: java.lang.Throwable -> La8
                r13.f48695a = r0     // Catch: java.lang.Throwable -> La8
                r13.f48696b = r4     // Catch: java.lang.Throwable -> La8
                r13.f48697c = r2     // Catch: java.lang.Throwable -> La8
                r11 = r13
                java.lang.Object r14 = lm.r.l(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> La2
                if (r14 != r1) goto L93
            L92:
                return r1
            L93:
                hm.f r14 = (hm.f) r14     // Catch: java.lang.Throwable -> La2
                z3.i2<lm.m> r5 = r11.f48705k     // Catch: java.lang.Throwable -> La2
                lm.m r5 = lm.r.f(r5)     // Catch: java.lang.Throwable -> La2
                r5.b(r14)     // Catch: java.lang.Throwable -> La2
                r12 = r4
                r4 = r0
                r0 = r12
                goto L3a
            La2:
                r0 = move-exception
            La3:
                r14 = r0
                r12 = r4
                r4 = r14
                r14 = r12
                goto Lab
            La8:
                r0 = move-exception
                r11 = r13
                goto La3
            Lab:
                int r0 = r14 + 1
                goto L3a
            Lae:
                z3.i2<lm.m> r14 = r11.f48705k
                lm.m r14 = lm.r.f(r14)
                boolean r14 = r14.j()
                if (r14 != 0) goto Lc5
                if (r4 == 0) goto Lc5
                z3.i2<lm.m> r14 = r11.f48705k
                lm.m r14 = lm.r.f(r14)
                r14.c(r4)
            Lc5:
                l30.j0 r14 = l30.j0.f45804a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: lm.r.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private static final <T> Object g(hm.j0<T> j0Var, Continuation<? super T> continuation) {
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        j0Var.d(new a(pVar)).c(new b(pVar));
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h(String str) {
        if (x60.r.q0(str) || x60.r.V(str, ".", false, 2, null)) {
            return str;
        }
        return "." + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(String str) {
        if (str == null || x60.r.q0(str)) {
            return null;
        }
        if (x60.r.e0(str, '/', false, 2, null)) {
            return str;
        }
        return str + "/";
    }

    private static final Object j(Context context, hm.f fVar, String str, String str2, Continuation<? super j0> continuation) {
        if (fVar.g().isEmpty()) {
            return j0.f45804a;
        }
        Object objG = f70.i.g(e1.b(), new c(fVar, context, str, str2, null), continuation);
        return objG == q30.b.f() ? objG : j0.f45804a;
    }

    private static final Object k(Context context, hm.f fVar, String str, Continuation<? super j0> continuation) {
        if (!fVar.r()) {
            return j0.f45804a;
        }
        Object objG = f70.i.g(e1.b(), new d(fVar, context, str, null), continuation);
        return objG == q30.b.f() ? objG : j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(android.content.Context r6, lm.n r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, kotlin.coroutines.Continuation<? super hm.f> r12) throws java.io.FileNotFoundException {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lm.r.l(android.content.Context, lm.n, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final hm.j0<hm.f> m(Context context, n nVar, String str, boolean z11) throws FileNotFoundException {
        if (nVar instanceof n.e) {
            return s.e(str, "__LottieInternalDefaultCacheKey__") ? hm.r.C(context, ((n.e) nVar).getResId()) : hm.r.D(context, ((n.e) nVar).getResId(), str);
        }
        if (nVar instanceof n.f) {
            return s.e(str, "__LottieInternalDefaultCacheKey__") ? hm.r.F(context, ((n.f) nVar).a()) : hm.r.G(context, ((n.f) nVar).a(), str);
        }
        if (nVar instanceof n.c) {
            if (z11) {
                return null;
            }
            n.c cVar = (n.c) nVar;
            FileInputStream fileInputStream = new FileInputStream(cVar.a());
            if (s.e(str, "__LottieInternalDefaultCacheKey__")) {
                str = cVar.a();
            }
            return x60.r.G(cVar.a(), "zip", false, 2, null) ? hm.r.I(new ZipInputStream(fileInputStream), str) : x60.r.G(cVar.a(), "tgs", false, 2, null) ? hm.r.s(new GZIPInputStream(fileInputStream), str) : hm.r.s(fileInputStream, str);
        }
        if (nVar instanceof n.a) {
            return s.e(str, "__LottieInternalDefaultCacheKey__") ? hm.r.n(context, ((n.a) nVar).a()) : hm.r.o(context, ((n.a) nVar).a(), str);
        }
        if (nVar instanceof n.d) {
            if (s.e(str, "__LottieInternalDefaultCacheKey__")) {
                str = String.valueOf(((n.d) nVar).a().hashCode());
            }
            return hm.r.A(((n.d) nVar).a(), str);
        }
        if (!(nVar instanceof n.b)) {
            throw new NoWhenBranchMatchedException();
        }
        n.b bVar = (n.b) nVar;
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(bVar.a());
        if (s.e(str, "__LottieInternalDefaultCacheKey__")) {
            str = bVar.a().toString();
        }
        return hm.r.q(context, inputStreamOpenInputStream, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(d0 d0Var) {
        if (d0Var.b() != null) {
            return;
        }
        String strC = d0Var.c();
        s.f(strC);
        if (!x60.r.V(strC, "data:", false, 2, null) || x60.r.o0(strC, "base64,", 0, false, 6, null) <= 0) {
            return;
        }
        try {
            String strSubstring = strC.substring(x60.r.n0(strC, ',', 0, false, 6, null) + 1);
            s.h(strSubstring, "substring(...)");
            byte[] bArrDecode = Base64.decode(strSubstring, 0);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = true;
            options.inDensity = 160;
            d0Var.g(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
        } catch (IllegalArgumentException e11) {
            vm.e.d("data URL did not have correct base64 format.", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(Context context, d0 d0Var, String str) {
        if (d0Var.b() != null || str == null) {
            return;
        }
        String strC = d0Var.c();
        try {
            InputStream inputStreamOpen = context.getAssets().open(str + strC);
            s.f(inputStreamOpen);
            Bitmap bitmapDecodeStream = null;
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen, null, options);
            } catch (IllegalArgumentException e11) {
                vm.e.d("Unable to decode image.", e11);
            }
            if (bitmapDecodeStream != null) {
                d0Var.g(vm.m.l(bitmapDecodeStream, d0Var.f(), d0Var.d()));
            }
        } catch (IOException e12) {
            vm.e.d("Unable to open asset.", e12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(Context context, om.c cVar, String str, String str2) {
        String str3 = str + cVar.a() + str2;
        try {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), str3);
            try {
                s.f(typefaceCreateFromAsset);
                String strC = cVar.c();
                s.h(strC, "getStyle(...)");
                cVar.e(s(typefaceCreateFromAsset, strC));
            } catch (Exception e11) {
                vm.e.b("Failed to create " + cVar.a() + " typeface with style=" + cVar.c() + "!", e11);
            }
        } catch (Exception e12) {
            vm.e.b("Failed to find typeface in assets with path " + str3 + ".", e12);
        }
    }

    public static final l q(n spec, String str, String str2, String str3, String str4, z30.q<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> qVar, InterfaceC3901q interfaceC3901q, int i11, int i12) throws FileNotFoundException {
        s.i(spec, "spec");
        interfaceC3901q.D(-1248473602);
        String str5 = (i12 & 2) != 0 ? null : str;
        String str6 = (i12 & 4) != 0 ? "fonts/" : str2;
        String str7 = (i12 & 8) != 0 ? ".ttf" : str3;
        String str8 = (i12 & 16) != 0 ? "__LottieInternalDefaultCacheKey__" : str4;
        z30.q<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> fVar = (i12 & 32) != 0 ? new f(null) : qVar;
        if (C3804c0.m()) {
            C3804c0.q(-1248473602, i11, -1, "com.airbnb.lottie.compose.rememberLottieComposition (rememberLottieComposition.kt:83)");
        }
        Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        interfaceC3901q.D(1388713953);
        int i13 = i11 & 14;
        int i14 = i13 ^ 6;
        boolean z11 = (i14 > 4 && interfaceC3901q.X(spec)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = C3886n5.e(new m(), null, 2, null);
            interfaceC3901q.w(objE);
        }
        InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
        interfaceC3901q.W();
        interfaceC3901q.D(1388714244);
        boolean z12 = ((i14 > 4 && interfaceC3901q.X(spec)) || (i11 & 6) == 4) | ((((57344 & i11) ^ 24576) > 16384 && interfaceC3901q.X(str8)) || (i11 & 24576) == 16384);
        Object objE2 = interfaceC3901q.E();
        if (z12 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = m(context, spec, str8, true);
            interfaceC3901q.w(objE2);
        }
        interfaceC3901q.W();
        C3833g1.e(spec, str8, new g(fVar, context, spec, str5, str6, str7, str8, interfaceC3848i2, null), interfaceC3901q, i13 | 512 | ((i11 >> 9) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
        m mVarR = r(interfaceC3848i2);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.W();
        return mVarR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m r(InterfaceC3848i2<m> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final Typeface s(Typeface typeface, String str) {
        int i11 = 0;
        boolean zB0 = x60.r.b0(str, "Italic", false, 2, null);
        boolean zB02 = x60.r.b0(str, "Bold", false, 2, null);
        if (zB0 && zB02) {
            i11 = 3;
        } else if (zB0) {
            i11 = 2;
        } else if (zB02) {
            i11 = 1;
        }
        return typeface.getStyle() == i11 ? typeface : Typeface.create(typeface, i11);
    }
}
