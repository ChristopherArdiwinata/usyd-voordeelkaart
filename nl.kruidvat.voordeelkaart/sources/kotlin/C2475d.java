package kotlin;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import com.adyen.threeds2.R;
import f70.o0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: renamed from: n10.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a+\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\t\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0080@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Landroid/content/Context;", "", "yourBase64String", "cacheFileName", "Ljava/io/File;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "uri", "d", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "()Ljava/lang/String;", "bouquet_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2475d {

    /* JADX INFO: renamed from: n10.d$a */
    /* JADX INFO: compiled from: Extensions.kt */
    @f(c = "com.rizzi.bouquet.ExtensionsKt", f = "Extensions.kt", l = {22}, m = "base64ToPdf")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f50400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f50401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f50402c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f50401b = obj;
            this.f50402c |= Integer.MIN_VALUE;
            return C2475d.a(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: n10.d$b */
    /* JADX INFO: compiled from: Extensions.kt */
    @f(c = "com.rizzi.bouquet.ExtensionsKt$base64ToPdf$2$1$1", f = "Extensions.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FileOutputStream f50404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f50405c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(FileOutputStream fileOutputStream, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f50404b = fileOutputStream;
            this.f50405c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f50404b, this.f50405c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            q30.b.f();
            if (this.f50403a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f50404b.write(Base64.decode(this.f50405c, 0));
            this.f50404b.flush();
            this.f50404b.close();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: n10.d$c */
    /* JADX INFO: compiled from: Extensions.kt */
    @f(c = "com.rizzi.bouquet.ExtensionsKt", f = "Extensions.kt", l = {37}, m = "uriToFile")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f50406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f50407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f50408c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f50407b = obj;
            this.f50408c |= Integer.MIN_VALUE;
            return C2475d.d(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: n10.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Extensions.kt */
    @f(c = "com.rizzi.bouquet.ExtensionsKt$uriToFile$2", f = "Extensions.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class C0764d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ File f50410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f50411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Uri f50412d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0764d(File file, Context context, Uri uri, Continuation<? super C0764d> continuation) {
            super(2, continuation);
            this.f50410b = file;
            this.f50411c = context;
            this.f50412d = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C0764d(this.f50410b, this.f50411c, this.f50412d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0764d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            byte[] bArrC;
            q30.b.f();
            if (this.f50409a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            FileOutputStream fileOutputStream = new FileOutputStream(this.f50410b, false);
            InputStream inputStreamOpenInputStream = this.f50411c.getContentResolver().openInputStream(this.f50412d);
            if (inputStreamOpenInputStream != null && (bArrC = v30.a.c(inputStreamOpenInputStream)) != null) {
                fileOutputStream.write(bArrC);
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            inputStreamOpenInputStream.close();
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(android.content.Context r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super java.io.File> r8) {
        /*
            boolean r0 = r8 instanceof kotlin.C2475d.a
            if (r0 == 0) goto L13
            r0 = r8
            n10.d$a r0 = (kotlin.C2475d.a) r0
            int r1 = r0.f50402c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50402c = r1
            goto L18
        L13:
            n10.d$a r0 = new n10.d$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f50401b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f50402c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.f50400a
            java.io.File r5 = (java.io.File) r5
            l30.v.b(r8)
            return r5
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            l30.v.b(r8)
            java.io.File r8 = new java.io.File
            java.io.File r5 = r5.getCacheDir()
            r8.<init>(r5, r7)
            if (r6 == 0) goto L5e
            java.io.FileOutputStream r5 = new java.io.FileOutputStream
            r7 = 0
            r5.<init>(r8, r7)
            f70.k0 r7 = f70.e1.b()
            n10.d$b r2 = new n10.d$b
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.f50400a = r8
            r0.f50402c = r3
            java.lang.Object r5 = f70.i.g(r7, r2, r0)
            if (r5 != r1) goto L5e
            return r1
        L5e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2475d.a(android.content.Context, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object b(Context context, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = c();
        }
        return a(context, str, str2, continuation);
    }

    public static final String c() {
        return new Date().getTime() + ".pdf";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(android.content.Context r5, android.net.Uri r6, java.lang.String r7, kotlin.coroutines.Continuation<? super java.io.File> r8) {
        /*
            boolean r0 = r8 instanceof kotlin.C2475d.c
            if (r0 == 0) goto L13
            r0 = r8
            n10.d$c r0 = (kotlin.C2475d.c) r0
            int r1 = r0.f50408c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50408c = r1
            goto L18
        L13:
            n10.d$c r0 = new n10.d$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f50407b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f50408c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.f50406a
            java.io.File r5 = (java.io.File) r5
            l30.v.b(r8)
            return r5
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            l30.v.b(r8)
            java.io.File r8 = new java.io.File
            java.io.File r2 = r5.getCacheDir()
            r8.<init>(r2, r7)
            f70.k0 r7 = f70.e1.b()
            n10.d$d r2 = new n10.d$d
            r4 = 0
            r2.<init>(r8, r5, r6, r4)
            r0.f50406a = r8
            r0.f50408c = r3
            java.lang.Object r5 = f70.i.g(r7, r2, r0)
            if (r5 != r1) goto L56
            return r1
        L56:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2475d.d(android.content.Context, android.net.Uri, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object e(Context context, Uri uri, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = c();
        }
        return d(context, uri, str, continuation);
    }
}
