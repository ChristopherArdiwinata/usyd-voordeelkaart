package rl;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f70.k0;
import f70.o0;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import l30.v;
import sf.b;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: ImageSaver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001'B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JL\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0082@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J4\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0083@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016J<\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0083@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018J,\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0083@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJX\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\n\b\u0003\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\"\u0010#JL\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010$\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006*"}, d2 = {"Lrl/f;", "", "Lf70/k0;", "dispatcher", "<init>", "(Lf70/k0;)V", "Landroid/content/Context;", "context", "Lvf/d;", "permissionHandler", "Landroid/graphics/Bitmap;", "bitmap", "", "fileName", "fileRelativePath", "Ll30/u;", "Ll30/j0;", "i", "(Landroid/content/Context;Lvf/d;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/ContentValues;", "contentValues", "h", "(Landroid/content/Context;Landroid/graphics/Bitmap;Landroid/content/ContentValues;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Landroid/content/Context;Lvf/d;Landroid/graphics/Bitmap;Landroid/content/ContentValues;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Landroid/graphics/Bitmap;Landroid/content/ContentValues;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/net/URL;", "n", "(Ljava/lang/String;)Ljava/net/URL;", "Landroid/view/View;", "view", "", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "l", "(Landroid/content/Context;Lvf/d;Landroid/view/View;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "imageUrl", "j", "(Landroid/content/Context;Lvf/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lf70/k0;", "b", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final k0 dispatcher;

    /* JADX INFO: compiled from: ImageSaver.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.util.ImageSaver", f = "ImageSaver.kt", l = {161}, m = "saveImageApi28AndBelow-yxL6bBk")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f65956a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f65958c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f65956a = obj;
            this.f65958c |= Integer.MIN_VALUE;
            Object objF = f.this.f(null, null, null, null, this);
            return objF == q30.b.f() ? objF : u.a(objF);
        }
    }

    /* JADX INFO: compiled from: ImageSaver.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.util.ImageSaver$saveImageApi28AndBelow$2", f = "ImageSaver.kt", l = {162, 163}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "Ll30/u;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)Ll30/u;"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super u<? extends j0>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f65960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ vf.d f65961c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f65962d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f65963e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Bitmap f65964f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ContentValues f65965g;

        /* JADX INFO: compiled from: ImageSaver.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f65966a;

            static {
                int[] iArr = new int[rl.k.values().length];
                try {
                    iArr[rl.k.PERMISSION_GRANTED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[rl.k.PERMISSION_REQUEST_NOT_HANDLED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f65966a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(vf.d dVar, Context context, f fVar, Bitmap bitmap, ContentValues contentValues, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f65961c = dVar;
            this.f65962d = context;
            this.f65963e = fVar;
            this.f65964f = bitmap;
            this.f65965g = contentValues;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f65961c, this.f65962d, this.f65963e, this.f65964f, this.f65965g, continuation);
            cVar.f65960b = obj;
            return cVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(o0 o0Var, Continuation<? super u<j0>> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x00ce, code lost:
        
            if (r8 == r0) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 214
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: rl.f.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Continuation<? super u<? extends j0>> continuation) {
            return invoke2(o0Var, (Continuation<? super u<j0>>) continuation);
        }
    }

    /* JADX INFO: compiled from: ImageSaver.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.util.ImageSaver", f = "ImageSaver.kt", l = {177}, m = "saveImageApi28AndBelowWhenPermissionGranted-0E7RQCE")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f65967a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f65969c;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f65967a = obj;
            this.f65969c |= Integer.MIN_VALUE;
            Object objG = f.this.g(null, null, this);
            return objG == q30.b.f() ? objG : u.a(objG);
        }
    }

    /* JADX INFO: compiled from: ImageSaver.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.util.ImageSaver$saveImageApi28AndBelowWhenPermissionGranted$2", f = "ImageSaver.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "Ll30/u;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)Ll30/u;"}, k = 3, mv = {1, 9, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super u<? extends j0>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f65971b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ContentValues f65972c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Bitmap f65973d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ContentValues contentValues, Bitmap bitmap, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f65972c = contentValues;
            this.f65973d = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f65972c, this.f65973d, continuation);
            eVar.f65971b = obj;
            return eVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(o0 o0Var, Continuation<? super u<j0>> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Object objB;
            q30.b.f();
            if (this.f65970a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            o0 o0Var = (o0) this.f65971b;
            String asString = this.f65972c.getAsString("_display_name");
            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(this.f65972c.getAsString("relative_path"));
            if (!externalStoragePublicDirectory.exists()) {
                externalStoragePublicDirectory.mkdirs();
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(externalStoragePublicDirectory, asString));
                this.f65973d.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.close();
                sf.a aVar = sf.a.DEBUG;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar)) {
                    String name = o0Var.getClass().getName();
                    s.f(name);
                    String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = r.I0(strC1, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name, "Bitmap successfully saved as an image", null);
                }
                u.Companion companion2 = u.INSTANCE;
                objB = u.b(j0.f45804a);
            } catch (FileNotFoundException e11) {
                u.Companion companion3 = u.INSTANCE;
                objB = u.b(v.a(new CheckoutException("File not found: ", e11)));
            } catch (SecurityException e12) {
                u.Companion companion4 = u.INSTANCE;
                objB = u.b(v.a(new CheckoutException("Security violation: ", e12)));
            }
            return u.a(objB);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Continuation<? super u<? extends j0>> continuation) {
            return invoke2(o0Var, (Continuation<? super u<j0>>) continuation);
        }
    }

    /* JADX INFO: renamed from: rl.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ImageSaver.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.util.ImageSaver", f = "ImageSaver.kt", l = {132}, m = "saveImageApi29AndAbove-BWLJW6A")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C1031f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f65974a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f65976c;

        C1031f(Continuation<? super C1031f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f65974a = obj;
            this.f65976c |= Integer.MIN_VALUE;
            Object objH = f.this.h(null, null, null, this);
            return objH == q30.b.f() ? objH : u.a(objH);
        }
    }

    /* JADX INFO: compiled from: ImageSaver.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.util.ImageSaver$saveImageApi29AndAbove$2", f = "ImageSaver.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "Ll30/u;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)Ll30/u;"}, k = 3, mv = {1, 9, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super u<? extends j0>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f65978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ContentValues f65979c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f65980d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Bitmap f65981e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(ContentValues contentValues, Context context, Bitmap bitmap, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f65979c = contentValues;
            this.f65980d = context;
            this.f65981e = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f65979c, this.f65980d, this.f65981e, continuation);
            gVar.f65978b = obj;
            return gVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(o0 o0Var, Continuation<? super u<j0>> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Object objB;
            OutputStream outputStreamOpenOutputStream;
            q30.b.f();
            if (this.f65977a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            o0 o0Var = (o0) this.f65978b;
            this.f65979c.put("is_pending", kotlin.coroutines.jvm.internal.b.a(true));
            Uri uriInsert = this.f65980d.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, this.f65979c);
            if (uriInsert == null) {
                u.Companion companion = u.INSTANCE;
                return u.a(u.b(v.a(new CheckoutException("Error when saving Bitmap as an image: URI is null", null, 2, null))));
            }
            try {
                outputStreamOpenOutputStream = this.f65980d.getContentResolver().openOutputStream(uriInsert);
            } catch (FileNotFoundException e11) {
                u.Companion companion2 = u.INSTANCE;
                objB = u.b(v.a(new CheckoutException("File not found: ", e11)));
            }
            if (outputStreamOpenOutputStream == null) {
                u.Companion companion3 = u.INSTANCE;
                return u.a(u.b(v.a(new CheckoutException("Output stream is null", null, 2, null))));
            }
            this.f65979c.put("is_pending", kotlin.coroutines.jvm.internal.b.a(false));
            this.f65980d.getContentResolver().update(uriInsert, this.f65979c, null, null);
            this.f65981e.compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream);
            outputStreamOpenOutputStream.close();
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion4 = sf.b.INSTANCE;
            if (companion4.a().b(aVar)) {
                String name = o0Var.getClass().getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion4.a().a(aVar, "CO." + name, "Bitmap successfully saved as an image", null);
            }
            u.Companion companion5 = u.INSTANCE;
            objB = u.b(j0.f45804a);
            return u.a(objB);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Continuation<? super u<? extends j0>> continuation) {
            return invoke2(o0Var, (Continuation<? super u<j0>>) continuation);
        }
    }

    /* JADX INFO: compiled from: ImageSaver.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.util.ImageSaver", f = "ImageSaver.kt", l = {R.styleable.AppCompatTheme_windowActionModeOverlay, R.styleable.AppCompatTheme_windowFixedHeightMinor}, m = "saveImageFromBitmap-hUnOzRk")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f65983b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f65985d;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f65983b = obj;
            this.f65985d |= Integer.MIN_VALUE;
            Object objI = f.this.i(null, null, null, null, null, this);
            return objI == q30.b.f() ? objI : u.a(objI);
        }
    }

    /* JADX INFO: compiled from: ImageSaver.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.util.ImageSaver", f = "ImageSaver.kt", l = {R.styleable.AppCompatTheme_panelBackground}, m = "saveImageFromUrl-hUnOzRk")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f65986a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f65988c;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f65986a = obj;
            this.f65988c |= Integer.MIN_VALUE;
            Object objJ = f.this.j(null, null, null, null, null, this);
            return objJ == q30.b.f() ? objJ : u.a(objJ);
        }
    }

    /* JADX INFO: compiled from: ImageSaver.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.util.ImageSaver$saveImageFromUrl$2", f = "ImageSaver.kt", l = {R.styleable.AppCompatTheme_ratingBarStyleSmall}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "Ll30/u;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)Ll30/u;"}, k = 3, mv = {1, 9, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super u<? extends j0>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65989a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f65991c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f65992d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ vf.d f65993e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f65994f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f65995g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(String str, Context context, vf.d dVar, String str2, String str3, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f65991c = str;
            this.f65992d = context;
            this.f65993e = dVar;
            this.f65994f = str2;
            this.f65995g = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return f.this.new j(this.f65991c, this.f65992d, this.f65993e, this.f65994f, this.f65995g, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(o0 o0Var, Continuation<? super u<j0>> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            Object objF = q30.b.f();
            int i11 = this.f65989a;
            try {
                if (i11 == 0) {
                    v.b(obj);
                    URL urlN = f.this.n(this.f65991c);
                    if (urlN == null) {
                        u.Companion companion = u.INSTANCE;
                        return u.a(u.b(v.a(new CheckoutException("Malformed URL", null, 2, null))));
                    }
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new BufferedInputStream(FirebasePerfUrlConnection.openStream(urlN)));
                    f fVar = f.this;
                    Context context = this.f65992d;
                    vf.d dVar = this.f65993e;
                    s.f(bitmapDecodeStream);
                    String str = this.f65994f;
                    String str2 = this.f65995g;
                    this.f65989a = 1;
                    objB = fVar.i(context, dVar, bitmapDecodeStream, str, str2, this);
                    if (objB == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    objB = ((u) obj).getValue();
                }
            } catch (IOException e11) {
                u.Companion companion2 = u.INSTANCE;
                objB = u.b(v.a(new CheckoutException("Malformed URL: " + e11, null, 2, null)));
            }
            return u.a(objB);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Continuation<? super u<? extends j0>> continuation) {
            return invoke2(o0Var, (Continuation<? super u<j0>>) continuation);
        }
    }

    /* JADX INFO: compiled from: ImageSaver.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.util.ImageSaver", f = "ImageSaver.kt", l = {R.styleable.AppCompatTheme_listMenuViewStyle}, m = "saveImageFromView-bMdYcbs")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f65996a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f65998c;

        k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f65996a = obj;
            this.f65998c |= Integer.MIN_VALUE;
            Object objL = f.this.l(null, null, null, null, null, null, this);
            return objL == q30.b.f() ? objL : u.a(objL);
        }
    }

    public f(k0 dispatcher) {
        s.i(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(android.content.Context r12, vf.d r13, android.graphics.Bitmap r14, android.content.ContentValues r15, kotlin.coroutines.Continuation<? super l30.u<l30.j0>> r16) {
        /*
            r11 = this;
            r0 = r16
            boolean r1 = r0 instanceof rl.f.b
            if (r1 == 0) goto L16
            r1 = r0
            rl.f$b r1 = (rl.f.b) r1
            int r2 = r1.f65958c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r2 & r4
            if (r5 == 0) goto L16
            int r2 = r2 - r4
            r1.f65958c = r2
        L14:
            r7 = r1
            goto L1c
        L16:
            rl.f$b r1 = new rl.f$b
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.f65956a
            java.lang.Object r8 = q30.b.f()
            int r1 = r7.f65958c
            r9 = 1
            if (r1 == 0) goto L35
            if (r1 != r9) goto L2d
            l30.v.b(r0)
            goto L4e
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            l30.v.b(r0)
            f70.k0 r10 = r11.dispatcher
            rl.f$c r0 = new rl.f$c
            r6 = 0
            r3 = r11
            r2 = r12
            r1 = r13
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f65958c = r9
            java.lang.Object r0 = f70.i.g(r10, r0, r7)
            if (r0 != r8) goto L4e
            return r8
        L4e:
            l30.u r0 = (l30.u) r0
            java.lang.Object r0 = r0.getValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rl.f.f(android.content.Context, vf.d, android.graphics.Bitmap, android.content.ContentValues, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(android.graphics.Bitmap r6, android.content.ContentValues r7, kotlin.coroutines.Continuation<? super l30.u<l30.j0>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof rl.f.d
            if (r0 == 0) goto L13
            r0 = r8
            rl.f$d r0 = (rl.f.d) r0
            int r1 = r0.f65969c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65969c = r1
            goto L18
        L13:
            rl.f$d r0 = new rl.f$d
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f65967a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f65969c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r8)
            goto L45
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            l30.v.b(r8)
            f70.k0 r8 = r5.dispatcher
            rl.f$e r2 = new rl.f$e
            r4 = 0
            r2.<init>(r7, r6, r4)
            r0.f65969c = r3
            java.lang.Object r8 = f70.i.g(r8, r2, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            l30.u r8 = (l30.u) r8
            java.lang.Object r6 = r8.getValue()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: rl.f.g(android.graphics.Bitmap, android.content.ContentValues, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(android.content.Context r6, android.graphics.Bitmap r7, android.content.ContentValues r8, kotlin.coroutines.Continuation<? super l30.u<l30.j0>> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof rl.f.C1031f
            if (r0 == 0) goto L13
            r0 = r9
            rl.f$f r0 = (rl.f.C1031f) r0
            int r1 = r0.f65976c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65976c = r1
            goto L18
        L13:
            rl.f$f r0 = new rl.f$f
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f65974a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f65976c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r9)
            goto L45
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            l30.v.b(r9)
            f70.k0 r9 = r5.dispatcher
            rl.f$g r2 = new rl.f$g
            r4 = 0
            r2.<init>(r8, r6, r7, r4)
            r0.f65976c = r3
            java.lang.Object r9 = f70.i.g(r9, r2, r0)
            if (r9 != r1) goto L45
            return r1
        L45:
            l30.u r9 = (l30.u) r9
            java.lang.Object r6 = r9.getValue()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: rl.f.h(android.content.Context, android.graphics.Bitmap, android.content.ContentValues, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0088, code lost:
    
        if (r9 == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(android.content.Context r9, vf.d r10, android.graphics.Bitmap r11, java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation<? super l30.u<l30.j0>> r14) {
        /*
            r8 = this;
            boolean r0 = r14 instanceof rl.f.h
            if (r0 == 0) goto L14
            r0 = r14
            rl.f$h r0 = (rl.f.h) r0
            int r1 = r0.f65985d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f65985d = r1
        L12:
            r14 = r0
            goto L1a
        L14:
            rl.f$h r0 = new rl.f$h
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r0 = r14.f65983b
            java.lang.Object r1 = q30.b.f()
            int r2 = r14.f65985d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L2a
            if (r2 != r3) goto L39
        L2a:
            java.lang.Object r9 = r14.f65982a
            r11 = r9
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            l30.v.b(r0)
            l30.u r0 = (l30.u) r0
            java.lang.Object r9 = r0.getValue()
            goto L9d
        L39:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L41:
            l30.v.b(r0)
            long r5 = java.lang.System.currentTimeMillis()
            if (r12 != 0) goto L4e
            java.lang.String r12 = java.lang.String.valueOf(r5)
        L4e:
            if (r13 != 0) goto L52
            java.lang.String r13 = android.os.Environment.DIRECTORY_DOWNLOADS
        L52:
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            java.lang.String r2 = "mime_type"
            java.lang.String r7 = "image/png"
            r0.put(r2, r7)
            java.lang.String r2 = "date_added"
            java.lang.Long r7 = kotlin.coroutines.jvm.internal.b.e(r5)
            r0.put(r2, r7)
            java.lang.String r2 = "datetaken"
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.b.e(r5)
            r0.put(r2, r5)
            java.lang.String r2 = "_display_name"
            r0.put(r2, r12)
            java.lang.String r12 = "relative_path"
            r0.put(r12, r13)
            int r12 = android.os.Build.VERSION.SDK_INT
            r13 = 29
            if (r12 < r13) goto L8b
            r14.f65982a = r11
            r14.f65985d = r4
            java.lang.Object r9 = r8.h(r9, r11, r0, r14)
            if (r9 != r1) goto L9d
            goto L9a
        L8b:
            r14.f65982a = r11
            r14.f65985d = r3
            r12 = r11
            r13 = r0
            r11 = r10
            r10 = r9
            r9 = r8
            java.lang.Object r10 = r9.f(r10, r11, r12, r13, r14)
            if (r10 != r1) goto L9b
        L9a:
            return r1
        L9b:
            r9 = r10
            r11 = r12
        L9d:
            r11.recycle()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: rl.f.i(android.content.Context, vf.d, android.graphics.Bitmap, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object k(f fVar, Context context, vf.d dVar, String str, String str2, String str3, Continuation continuation, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        if ((i11 & 16) != 0) {
            str3 = null;
        }
        return fVar.j(context, dVar, str, str2, str3, continuation);
    }

    public static /* synthetic */ Object m(f fVar, Context context, vf.d dVar, View view, Integer num, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            num = null;
        }
        if ((i11 & 16) != 0) {
            str = null;
        }
        if ((i11 & 32) != 0) {
            str2 = null;
        }
        return fVar.l(context, dVar, view, num, str, str2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final URL n(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e11) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = str.getClass().getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "Failed to convert String to URL: " + e11, null);
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(android.content.Context r13, vf.d r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, kotlin.coroutines.Continuation<? super l30.u<l30.j0>> r18) {
        /*
            r12 = this;
            r0 = r18
            boolean r2 = r0 instanceof rl.f.i
            if (r2 == 0) goto L16
            r2 = r0
            rl.f$i r2 = (rl.f.i) r2
            int r3 = r2.f65988c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.f65988c = r3
        L14:
            r8 = r2
            goto L1c
        L16:
            rl.f$i r2 = new rl.f$i
            r2.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r8.f65986a
            java.lang.Object r9 = q30.b.f()
            int r2 = r8.f65988c
            r10 = 1
            if (r2 == 0) goto L35
            if (r2 != r10) goto L2d
            l30.v.b(r0)
            goto L51
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L35:
            l30.v.b(r0)
            f70.k0 r11 = r12.dispatcher
            rl.f$j r0 = new rl.f$j
            r7 = 0
            r1 = r12
            r3 = r13
            r4 = r14
            r2 = r15
            r5 = r16
            r6 = r17
            r0.<init>(r2, r3, r4, r5, r6, r7)
            r8.f65988c = r10
            java.lang.Object r0 = f70.i.g(r11, r0, r8)
            if (r0 != r9) goto L51
            return r9
        L51:
            l30.u r0 = (l30.u) r0
            java.lang.Object r0 = r0.getValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rl.f.j(android.content.Context, vf.d, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(android.content.Context r6, vf.d r7, android.view.View r8, java.lang.Integer r9, java.lang.String r10, java.lang.String r11, kotlin.coroutines.Continuation<? super l30.u<l30.j0>> r12) {
        /*
            r5 = this;
            boolean r0 = r12 instanceof rl.f.k
            if (r0 == 0) goto L14
            r0 = r12
            rl.f$k r0 = (rl.f.k) r0
            int r1 = r0.f65998c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f65998c = r1
        L12:
            r12 = r0
            goto L1a
        L14:
            rl.f$k r0 = new rl.f$k
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r0 = r12.f65996a
            java.lang.Object r1 = q30.b.f()
            int r2 = r12.f65998c
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            l30.v.b(r0)
            l30.u r0 = (l30.u) r0
            java.lang.Object r6 = r0.getValue()
            return r6
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            l30.v.b(r0)
            int r0 = r8.getWidth()
            int r2 = r8.getHeight()
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r2, r4)
            java.lang.String r2 = "createBitmap(...)"
            kotlin.jvm.internal.s.h(r0, r2)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r0)
            if (r9 == 0) goto L60
            int r9 = r9.intValue()
            r2.drawColor(r9)
            l30.j0 r9 = l30.j0.f45804a
            goto L6d
        L60:
            android.graphics.drawable.Drawable r9 = r8.getBackground()
            if (r9 == 0) goto L6c
            r9.draw(r2)
            l30.j0 r9 = l30.j0.f45804a
            goto L6d
        L6c:
            r9 = 0
        L6d:
            if (r9 != 0) goto L7e
            int r9 = kl.c.f44799a
            int r9 = b7.a.d(r6, r9)
            int r4 = xr.c.f87848k
            int r9 = gs.a.b(r6, r4, r9)
            r2.drawColor(r9)
        L7e:
            r8.draw(r2)
            r12.f65998c = r3
            r8 = r7
            r9 = r0
            r7 = r6
            r6 = r5
            java.lang.Object r7 = r6.i(r7, r8, r9, r10, r11, r12)
            if (r7 != r1) goto L8e
            return r1
        L8e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: rl.f.l(android.content.Context, vf.d, android.view.View, java.lang.Integer, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ f(k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? sf.e.f69090a.b() : k0Var);
    }
}
