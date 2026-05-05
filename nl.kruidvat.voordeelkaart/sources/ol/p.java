package ol;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.view.AbstractC1412s;
import androidx.view.C1418y;
import androidx.view.LifecycleOwner;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.ui.core.internal.ui.LogoSize;
import com.adyen.threeds2.R;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import sf.b;

/* JADX INFO: compiled from: ImageLoadingExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\u000e\u001a\u00020\b*\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aU\u0010\u0014\u001a\u00020\b*\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\u0001*\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a/\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\"\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001b\"\u0018\u0010\u0004\u001a\u00020\u0003*\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroid/widget/ImageView;", "", "url", "Lvf/b;", "imageLoader", "", "placeholder", "errorFallback", "Ll30/j0;", "e", "(Landroid/widget/ImageView;Ljava/lang/String;Lvf/b;II)V", "Lcom/adyen/checkout/core/Environment;", "environment", "path", "d", "(Landroid/widget/ImageView;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Lvf/b;II)V", "txVariant", "txSubVariant", "Lcom/adyen/checkout/ui/core/internal/ui/LogoSize;", "size", "h", "(Landroid/widget/ImageView;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/ui/core/internal/ui/LogoSize;Lvf/b;II)V", "b", "(I)Ljava/lang/String;", "densityExtension", "a", "(Lcom/adyen/checkout/ui/core/internal/ui/LogoSize;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lvf/b;", "localImageLoader", "Landroid/content/Context;", "c", "(Landroid/content/Context;)Lvf/b;", "ui-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static vf.b f58205a;

    /* JADX INFO: compiled from: ImageLoadingExtensions.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.ui.ImageLoadingExtensionsKt$load$1", f = "ImageLoadingExtensions.kt", l = {R.styleable.AppCompatTheme_controlBackground}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f58206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f58207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ vf.b f58208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f58209d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ImageView f58210e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f58211f;

        /* JADX INFO: renamed from: ol.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImageLoadingExtensions.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.ui.ImageLoadingExtensionsKt$load$1$1", f = "ImageLoadingExtensions.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/graphics/Bitmap;", "it", "Ll30/j0;", "<anonymous>", "(Landroid/graphics/Bitmap;)V"}, k = 3, mv = {1, 9, 0})
        static final class C0896a extends kotlin.coroutines.jvm.internal.m implements z30.p<Bitmap, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f58212a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f58213b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ImageView f58214c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0896a(ImageView imageView, Continuation<? super C0896a> continuation) {
                super(2, continuation);
                this.f58214c = imageView;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Bitmap bitmap, Continuation<? super j0> continuation) {
                return ((C0896a) create(bitmap, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0896a c0896a = new C0896a(this.f58214c, continuation);
                c0896a.f58213b = obj;
                return c0896a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f58212a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                this.f58214c.setImageBitmap((Bitmap) this.f58213b);
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: ImageLoadingExtensions.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.ui.ImageLoadingExtensionsKt$load$1$2", f = "ImageLoadingExtensions.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "e", "Ll30/j0;", "<anonymous>", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 9, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<Throwable, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f58215a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f58216b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ o0 f58217c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ ImageView f58218d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f58219e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f58220f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(o0 o0Var, ImageView imageView, int i11, String str, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f58217c = o0Var;
                this.f58218d = imageView;
                this.f58219e = i11;
                this.f58220f = str;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Throwable th2, Continuation<? super j0> continuation) {
                return ((b) create(th2, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f58217c, this.f58218d, this.f58219e, this.f58220f, continuation);
                bVar.f58216b = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f58215a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                Throwable th2 = (Throwable) this.f58216b;
                o0 o0Var = this.f58217c;
                sf.a aVar = sf.a.WARN;
                String str = this.f58220f;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar)) {
                    String name = o0Var.getClass().getName();
                    kotlin.jvm.internal.s.f(name);
                    String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = x60.r.I0(strC1, "Kt");
                    }
                    sf.b bVarA = companion.a();
                    bVarA.a(aVar, "CO." + name, "Failed loading image for " + str + " - " + kotlin.jvm.internal.o0.c(th2.getClass()).u() + ": " + th2.getMessage(), null);
                }
                this.f58218d.setImageResource(this.f58219e);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(vf.b bVar, String str, ImageView imageView, int i11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f58208c = bVar;
            this.f58209d = str;
            this.f58210e = imageView;
            this.f58211f = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f58208c, this.f58209d, this.f58210e, this.f58211f, continuation);
            aVar.f58207b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f58206a;
            if (i11 == 0) {
                l30.v.b(obj);
                o0 o0Var = (o0) this.f58207b;
                vf.b bVar = this.f58208c;
                String str = this.f58209d;
                C0896a c0896a = new C0896a(this.f58210e, null);
                b bVar2 = new b(o0Var, this.f58210e, this.f58211f, this.f58209d, null);
                this.f58206a = 1;
                if (bVar.a(str, c0896a, bVar2, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    private static final String a(LogoSize logoSize, String str, String str2, String str3) {
        if (str2.length() != 0) {
            str = str + "/" + str2;
        }
        return "images/logos/" + logoSize + "/" + str + str3 + ".png";
    }

    private static final String b(int i11) {
        return i11 <= 120 ? "-ldpi" : i11 <= 160 ? "" : i11 <= 240 ? "-hdpi" : i11 <= 320 ? "-xhdpi" : i11 <= 480 ? "-xxhdpi" : "-xxxhdpi";
    }

    private static final vf.b c(Context context) {
        vf.b bVar = f58205a;
        if (bVar != null) {
            return bVar;
        }
        vf.a aVar = new vf.a(context);
        f58205a = aVar;
        return aVar;
    }

    public static final void d(ImageView imageView, Environment environment, String path, vf.b imageLoader, int i11, int i12) {
        kotlin.jvm.internal.s.i(imageView, "<this>");
        kotlin.jvm.internal.s.i(environment, "environment");
        kotlin.jvm.internal.s.i(path, "path");
        kotlin.jvm.internal.s.i(imageLoader, "imageLoader");
        e(imageView, environment.getCheckoutShopperBaseUrl().toString() + path, imageLoader, i11, i12);
    }

    public static final void e(ImageView imageView, String url, vf.b imageLoader, int i11, int i12) {
        AbstractC1412s abstractC1412sA;
        kotlin.jvm.internal.s.i(imageView, "<this>");
        kotlin.jvm.internal.s.i(url, "url");
        kotlin.jvm.internal.s.i(imageLoader, "imageLoader");
        if (imageView.getDrawable() == null) {
            imageView.setImageResource(i11);
        }
        LifecycleOwner lifecycleOwnerG = g(imageView.getContext());
        if (lifecycleOwnerG == null || (abstractC1412sA = C1418y.a(lifecycleOwnerG)) == null) {
            return;
        }
        f70.k.d(abstractC1412sA, null, null, new a(imageLoader, url, imageView, i12, null), 3, null);
    }

    public static /* synthetic */ void f(ImageView imageView, String str, vf.b bVar, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            Context context = imageView.getContext();
            kotlin.jvm.internal.s.h(context, "getContext(...)");
            bVar = c(context);
        }
        if ((i13 & 4) != 0) {
            i11 = kl.e.f44802a;
        }
        if ((i13 & 8) != 0) {
            i12 = kl.e.f44802a;
        }
        e(imageView, str, bVar, i11, i12);
    }

    private static final LifecycleOwner g(Context context) {
        Object baseContext = context;
        while (!(baseContext instanceof LifecycleOwner)) {
            if (!(baseContext instanceof ContextWrapper)) {
                return null;
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        return (LifecycleOwner) baseContext;
    }

    public static final void h(ImageView imageView, Environment environment, String txVariant, String txSubVariant, LogoSize size, vf.b imageLoader, int i11, int i12) {
        kotlin.jvm.internal.s.i(imageView, "<this>");
        kotlin.jvm.internal.s.i(environment, "environment");
        kotlin.jvm.internal.s.i(txVariant, "txVariant");
        kotlin.jvm.internal.s.i(txSubVariant, "txSubVariant");
        kotlin.jvm.internal.s.i(size, "size");
        kotlin.jvm.internal.s.i(imageLoader, "imageLoader");
        d(imageView, environment, a(size, txVariant, txSubVariant, b(imageView.getResources().getDisplayMetrics().densityDpi)), imageLoader, i11, i12);
    }

    public static /* synthetic */ void i(ImageView imageView, Environment environment, String str, String str2, LogoSize logoSize, vf.b bVar, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i13 & 8) != 0) {
            logoSize = LogoSize.SMALL;
        }
        LogoSize logoSize2 = logoSize;
        if ((i13 & 16) != 0) {
            Context context = imageView.getContext();
            kotlin.jvm.internal.s.h(context, "getContext(...)");
            bVar = c(context);
        }
        vf.b bVar2 = bVar;
        if ((i13 & 32) != 0) {
            i11 = kl.e.f44802a;
        }
        h(imageView, environment, str, str3, logoSize2, bVar2, i11, (i13 & 64) != 0 ? kl.e.f44802a : i12);
    }
}
