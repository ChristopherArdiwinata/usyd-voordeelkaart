package ac;

import ac.k;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.util.Size;
import cc.SourceFetchResult;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.j0;
import lc.Options;

/* JADX INFO: compiled from: StaticImageDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lac/z;", "Lac/k;", "Landroid/graphics/ImageDecoder$Source;", "source", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "Llc/m;", "options", "Lo70/h;", "parallelismLock", "<init>", "(Landroid/graphics/ImageDecoder$Source;Ljava/lang/AutoCloseable;Llc/m;Lo70/h;)V", "Landroid/graphics/ImageDecoder;", "Ll30/j0;", "e", "(Landroid/graphics/ImageDecoder;)V", "Lac/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/ImageDecoder$Source;", "b", "Ljava/lang/AutoCloseable;", "c", "Llc/m;", "d", "Lo70/h;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ImageDecoder.Source source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AutoCloseable closeable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final o70.h parallelismLock;

    /* JADX INFO: compiled from: StaticImageDecoder.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lac/z$a;", "Lac/k$a;", "Lo70/h;", "parallelismLock", "<init>", "(Lo70/h;)V", "Llc/m;", "options", "", "b", "(Llc/m;)Z", "Lcc/o;", "result", "Lwb/s;", "imageLoader", "Lac/k;", "a", "(Lcc/o;Llc/m;Lwb/s;)Lac/k;", "Lo70/h;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final o70.h parallelismLock;

        public a(o70.h hVar) {
            this.parallelismLock = hVar;
        }

        private final boolean b(Options options) {
            Bitmap.Config configG = lc.h.g(options);
            return configG == Bitmap.Config.ARGB_8888 || configG == Bitmap.Config.HARDWARE;
        }

        @Override // ac.k.a
        public k a(SourceFetchResult result, Options options, wb.s imageLoader) {
            ImageDecoder.Source sourceB;
            if (b(options) && (sourceB = b0.b(result.getSource(), options, false)) != null) {
                return new z(sourceB, result.getSource(), options, this.parallelismLock);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: StaticImageDecoder.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.decode.StaticImageDecoder", f = "StaticImageDecoder.kt", l = {168}, m = "decode")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f1546c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1548e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f1546c = obj;
            this.f1548e |= Integer.MIN_VALUE;
            return z.this.a(this);
        }
    }

    /* JADX INFO: compiled from: ImageDecoder.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroid/graphics/ImageDecoder;", "decoder", "Landroid/graphics/ImageDecoder$ImageInfo;", "info", "Landroid/graphics/ImageDecoder$Source;", "source", "Ll30/j0;", "onHeaderDecoded", "(Landroid/graphics/ImageDecoder;Landroid/graphics/ImageDecoder$ImageInfo;Landroid/graphics/ImageDecoder$Source;)V", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    public static final class c implements ImageDecoder$OnHeaderDecodedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0 f1550b;

        public c(j0 j0Var) {
            this.f1550b = j0Var;
        }

        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            Size size = imageInfo.getSize();
            int width = size.getWidth();
            int height = size.getHeight();
            long jB = j.b(width, height, z.this.options.getSize(), z.this.options.getScale(), lc.g.e(z.this.options));
            int iC = sc.q.c(jB);
            int iD = sc.q.d(jB);
            if (width > 0 && height > 0 && (width != iC || height != iD)) {
                double d11 = j.d(width, height, iC, iD, z.this.options.getScale());
                j0 j0Var = this.f1550b;
                boolean z11 = d11 < 1.0d;
                j0Var.f45117a = z11;
                if (z11 || z.this.options.getPrecision() == mc.c.EXACT) {
                    imageDecoder.setTargetSize(b40.a.d(((double) width) * d11), b40.a.d(d11 * ((double) height)));
                }
            }
            z.this.e(imageDecoder);
        }
    }

    public z(ImageDecoder.Source source, AutoCloseable autoCloseable, Options options, o70.h hVar) {
        this.source = source;
        this.closeable = autoCloseable;
        this.options = options;
        this.parallelismLock = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(ImageDecoder imageDecoder) {
        imageDecoder.setOnPartialImageListener(new ImageDecoder$OnPartialImageListener() { // from class: ac.y
            public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return z.f(decodeException);
            }
        });
        imageDecoder.setAllocator(sc.b.d(lc.h.g(this.options)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!lc.h.e(this.options) ? 1 : 0);
        if (lc.h.i(this.options) != null) {
            imageDecoder.setTargetColorSpace(lc.h.i(this.options));
        }
        imageDecoder.setUnpremultipliedRequired(!lc.h.k(this.options));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(ImageDecoder.DecodeException decodeException) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ac.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.Continuation<? super ac.DecodeResult> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ac.z.b
            if (r0 == 0) goto L13
            r0 = r8
            ac.z$b r0 = (ac.z.b) r0
            int r1 = r0.f1548e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1548e = r1
            goto L18
        L13:
            ac.z$b r0 = new ac.z$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f1546c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f1548e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r0 = r0.f1544a
            o70.h r0 = (o70.h) r0
            l30.v.b(r8)
            goto L49
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L36:
            l30.v.b(r8)
            o70.h r8 = r7.parallelismLock
            r0.f1544a = r8
            r0.f1545b = r3
            r0.f1548e = r4
            java.lang.Object r0 = r8.c(r0)
            if (r0 != r1) goto L48
            return r1
        L48:
            r0 = r8
        L49:
            java.lang.AutoCloseable r8 = r7.closeable     // Catch: java.lang.Throwable -> L6e
            kotlin.jvm.internal.j0 r1 = new kotlin.jvm.internal.j0     // Catch: java.lang.Throwable -> L70
            r1.<init>()     // Catch: java.lang.Throwable -> L70
            android.graphics.ImageDecoder$Source r2 = r7.source     // Catch: java.lang.Throwable -> L70
            ac.z$c r5 = new ac.z$c     // Catch: java.lang.Throwable -> L70
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L70
            android.graphics.Bitmap r2 = android.graphics.ImageDecoder.decodeBitmap(r2, r5)     // Catch: java.lang.Throwable -> L70
            ac.i r5 = new ac.i     // Catch: java.lang.Throwable -> L70
            r6 = 0
            wb.a r2 = wb.v.d(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L70
            boolean r1 = r1.f45117a     // Catch: java.lang.Throwable -> L70
            r5.<init>(r2, r1)     // Catch: java.lang.Throwable -> L70
            x30.a.a(r8, r6)     // Catch: java.lang.Throwable -> L6e
            r0.a()
            return r5
        L6e:
            r8 = move-exception
            goto L77
        L70:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L72
        L72:
            r2 = move-exception
            x30.a.a(r8, r1)     // Catch: java.lang.Throwable -> L6e
            throw r2     // Catch: java.lang.Throwable -> L6e
        L77:
            r0.a()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ac.z.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
