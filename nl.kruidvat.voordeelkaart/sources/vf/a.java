package vf;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import com.adyen.checkout.core.exception.HttpException;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.i;
import f70.o0;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import sf.e;
import ve0.d0;
import ve0.z;
import z30.p;

/* JADX INFO: compiled from: ImageLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J`\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\bH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lvf/a;", "Lvf/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "url", "Lkotlin/Function2;", "Landroid/graphics/Bitmap;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "onSuccess", "", "onError", "a", "(Ljava/lang/String;Lz30/p;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lve0/z;", "Lve0/z;", "okHttpClient", "Lvf/c;", "b", "Lvf/c;", "cache", "c", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements vf.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z okHttpClient;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c cache;

    /* JADX INFO: renamed from: vf.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lvf/a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)I", "BYTE_CONVERSION", "I", "DEFAULT_MEMORY_MEGABYTES", "", "DEFAULT_MEMORY_PERCENT", m20.a.f49006c, "LOW_MEMORY_PERCENT", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(Context context) {
            try {
                Object systemService = context.getSystemService("activity");
                s.g(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                ActivityManager activityManager = (ActivityManager) systemService;
                double largeMemoryClass = (activityManager.isLowRamDevice() ? 0.15d : 0.2d) * ((double) ((context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass()));
                double d11 = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
                return (int) (largeMemoryClass * d11 * d11);
            } catch (Exception unused) {
                return 53687091;
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ImageLoader.kt */
    @f(c = "com.adyen.checkout.core.internal.ui.DefaultImageLoader$load$2", f = "ImageLoader.kt", l = {49, R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated, R.styleable.AppCompatTheme_listPreferredItemHeight, R.styleable.AppCompatTheme_panelMenuListWidth}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f80971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f80972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f80973c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f80975e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p<Bitmap, Continuation<? super j0>, Object> f80976f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ p<Throwable, Continuation<? super j0>, Object> f80977g;

        /* JADX INFO: renamed from: vf.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImageLoader.kt */
        @f(c = "com.adyen.checkout.core.internal.ui.DefaultImageLoader$load$2$1", f = "ImageLoader.kt", l = {50}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
        static final class C1197a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f80978a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p<Bitmap, Continuation<? super j0>, Object> f80979b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Bitmap f80980c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C1197a(p<? super Bitmap, ? super Continuation<? super j0>, ? extends Object> pVar, Bitmap bitmap, Continuation<? super C1197a> continuation) {
                super(2, continuation);
                this.f80979b = pVar;
                this.f80980c = bitmap;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C1197a(this.f80979b, this.f80980c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C1197a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f80978a;
                if (i11 == 0) {
                    v.b(obj);
                    p<Bitmap, Continuation<? super j0>, Object> pVar = this.f80979b;
                    Bitmap bitmap = this.f80980c;
                    this.f80978a = 1;
                    if (pVar.invoke(bitmap, this) == objF) {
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

        /* JADX INFO: renamed from: vf.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImageLoader.kt */
        @f(c = "com.adyen.checkout.core.internal.ui.DefaultImageLoader$load$2$2", f = "ImageLoader.kt", l = {76}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
        static final class C1198b extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f80981a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p<Bitmap, Continuation<? super j0>, Object> f80982b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Bitmap f80983c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C1198b(p<? super Bitmap, ? super Continuation<? super j0>, ? extends Object> pVar, Bitmap bitmap, Continuation<? super C1198b> continuation) {
                super(2, continuation);
                this.f80982b = pVar;
                this.f80983c = bitmap;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C1198b(this.f80982b, this.f80983c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C1198b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f80981a;
                if (i11 == 0) {
                    v.b(obj);
                    p<Bitmap, Continuation<? super j0>, Object> pVar = this.f80982b;
                    Bitmap bitmap = this.f80983c;
                    s.h(bitmap, "$bitmap");
                    this.f80981a = 1;
                    if (pVar.invoke(bitmap, this) == objF) {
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

        /* JADX INFO: compiled from: ImageLoader.kt */
        @f(c = "com.adyen.checkout.core.internal.ui.DefaultImageLoader$load$2$3", f = "ImageLoader.kt", l = {R.styleable.AppCompatTheme_listPreferredItemHeightLarge}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
        static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f80984a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p<Throwable, Continuation<? super j0>, Object> f80985b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d0 f80986c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            c(p<? super Throwable, ? super Continuation<? super j0>, ? extends Object> pVar, d0 d0Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f80985b = pVar;
                this.f80986c = d0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new c(this.f80985b, this.f80986c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f80984a;
                if (i11 == 0) {
                    v.b(obj);
                    p<Throwable, Continuation<? super j0>, Object> pVar = this.f80985b;
                    HttpException httpException = new HttpException(this.f80986c.getCode(), this.f80986c.getMessage(), null);
                    this.f80984a = 1;
                    if (pVar.invoke(httpException, this) == objF) {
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

        /* JADX INFO: compiled from: ImageLoader.kt */
        @f(c = "com.adyen.checkout.core.internal.ui.DefaultImageLoader$load$2$4", f = "ImageLoader.kt", l = {R.styleable.AppCompatTheme_popupMenuStyle}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
        static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f80987a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p<Throwable, Continuation<? super j0>, Object> f80988b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ IOException f80989c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            d(p<? super Throwable, ? super Continuation<? super j0>, ? extends Object> pVar, IOException iOException, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f80988b = pVar;
                this.f80989c = iOException;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new d(this.f80988b, this.f80989c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f80987a;
                if (i11 == 0) {
                    v.b(obj);
                    p<Throwable, Continuation<? super j0>, Object> pVar = this.f80988b;
                    IOException iOException = this.f80989c;
                    this.f80987a = 1;
                    if (pVar.invoke(iOException, this) == objF) {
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
        /* JADX WARN: Multi-variable type inference failed */
        b(String str, p<? super Bitmap, ? super Continuation<? super j0>, ? extends Object> pVar, p<? super Throwable, ? super Continuation<? super j0>, ? extends Object> pVar2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f80975e = str;
            this.f80976f = pVar;
            this.f80977g = pVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(this.f80975e, this.f80976f, this.f80977g, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
        
            if (f70.i.g(r1, r2, r9) == r0) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00e1, code lost:
        
            if (f70.i.g(r4, r5, r9) == r0) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0105, code lost:
        
            if (f70.i.g(r1, r3, r9) != r0) goto L49;
         */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00ea A[Catch: IOException -> 0x002f, CancellationException -> 0x0108, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0108, blocks: (B:12:0x002a, B:41:0x00e4, B:43:0x00ea), top: B:52:0x002a }] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 270
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: vf.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public a(Context context) {
        s.i(context, "context");
        this.okHttpClient = new z();
        this.cache = new c(INSTANCE.b(context));
    }

    @Override // vf.b
    public Object a(String str, p<? super Bitmap, ? super Continuation<? super j0>, ? extends Object> pVar, p<? super Throwable, ? super Continuation<? super j0>, ? extends Object> pVar2, Continuation<? super j0> continuation) {
        Object objG = i.g(e.f69090a.b(), new b(str, pVar, pVar2, null), continuation);
        return objG == q30.b.f() ? objG : j0.f45804a;
    }
}
