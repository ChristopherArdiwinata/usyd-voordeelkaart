package ac;

import ac.k;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import cc.SourceFetchResult;
import com.adyen.threeds2.R;
import jf0.n0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import lc.Options;

/* JADX INFO: compiled from: BitmapFactoryDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0003\u0013\u0019\u0016B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001c¨\u0006\u001d"}, d2 = {"Lac/e;", "Lac/k;", "Lac/u;", "source", "Llc/m;", "options", "Lo70/h;", "parallelismLock", "Lac/q;", "exifOrientationStrategy", "<init>", "(Lac/u;Llc/m;Lo70/h;Lac/q;)V", "Landroid/graphics/BitmapFactory$Options;", "Lac/i;", "e", "(Landroid/graphics/BitmapFactory$Options;)Lac/i;", "Lac/l;", "exifData", "Ll30/j0;", "c", "(Landroid/graphics/BitmapFactory$Options;Lac/l;)V", "d", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lac/u;", "b", "Llc/m;", "Lo70/h;", "Lac/q;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final u source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o70.h parallelismLock;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final q exifOrientationStrategy;

    /* JADX INFO: compiled from: BitmapFactoryDecoder.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR4\u0010\u0013\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r2\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lac/e$b;", "Ljf0/n;", "Ljf0/n0;", "delegate", "<init>", "(Ljf0/n0;)V", "Ljf0/e;", "sink", "", "byteCount", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "(Ljf0/e;J)J", "Ljava/lang/Exception;", "Lkotlin/Exception;", "value", "b", "Ljava/lang/Exception;", "f", "()Ljava/lang/Exception;", "exception", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b extends jf0.n {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private Exception exception;

        public b(n0 n0Var) {
            super(n0Var);
        }

        @Override // jf0.n, jf0.n0
        public long H1(jf0.e sink, long byteCount) throws Exception {
            try {
                return super.H1(sink, byteCount);
            } catch (Exception e11) {
                this.exception = e11;
                throw e11;
            }
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }
    }

    /* JADX INFO: compiled from: BitmapFactoryDecoder.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lac/e$c;", "Lac/k$a;", "Lo70/h;", "parallelismLock", "Lac/q;", "exifOrientationStrategy", "<init>", "(Lo70/h;Lac/q;)V", "Lcc/o;", "result", "Llc/m;", "options", "Lwb/s;", "imageLoader", "Lac/k;", "a", "(Lcc/o;Llc/m;Lwb/s;)Lac/k;", "Lo70/h;", "b", "Lac/q;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final o70.h parallelismLock;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final q exifOrientationStrategy;

        public c(o70.h hVar, q qVar) {
            this.parallelismLock = hVar;
            this.exifOrientationStrategy = qVar;
        }

        @Override // ac.k.a
        public k a(SourceFetchResult result, Options options, wb.s imageLoader) {
            return new e(result.getSource(), options, this.parallelismLock, this.exifOrientationStrategy);
        }
    }

    /* JADX INFO: compiled from: BitmapFactoryDecoder.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.decode.BitmapFactoryDecoder", f = "BitmapFactoryDecoder.kt", l = {212, 40}, m = "decode")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f1499d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1501f;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f1499d = obj;
            this.f1501f |= Integer.MIN_VALUE;
            return e.this.a(this);
        }
    }

    public e(u uVar, Options options, o70.h hVar, q qVar) {
        this.source = uVar;
        this.options = options;
        this.parallelismLock = hVar;
        this.exifOrientationStrategy = qVar;
    }

    private final void c(BitmapFactory.Options options, l lVar) {
        Bitmap.Config configG = lc.h.g(this.options);
        if (lVar.getIsFlipped() || s.a(lVar)) {
            configG = sc.b.e(configG);
        }
        if (lc.h.e(this.options) && configG == Bitmap.Config.ARGB_8888 && kotlin.jvm.internal.s.e(options.outMimeType, "image/jpeg")) {
            configG = Bitmap.Config.RGB_565;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Bitmap.Config config = options.outConfig;
            Bitmap.Config config2 = Bitmap.Config.RGBA_F16;
            if (config == config2 && configG != Bitmap.Config.HARDWARE) {
                configG = config2;
            }
        }
        options.inPreferredConfig = configG;
    }

    private final void d(BitmapFactory.Options options, l lVar) {
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            options.inSampleSize = 1;
            options.inScaled = false;
            return;
        }
        int i11 = s.b(lVar) ? options.outHeight : options.outWidth;
        int i12 = s.b(lVar) ? options.outWidth : options.outHeight;
        long jB = j.b(i11, i12, this.options.getSize(), this.options.getScale(), lc.g.e(this.options));
        int iC = sc.q.c(jB);
        int iD = sc.q.d(jB);
        int iA = j.a(i11, i12, iC, iD, this.options.getScale());
        options.inSampleSize = iA;
        double dC = j.c(((double) i11) / ((double) iA), ((double) i12) / ((double) iA), iC, iD, this.options.getScale());
        if (this.options.getPrecision() == mc.c.INEXACT) {
            dC = f40.k.h(dC, 1.0d);
        }
        boolean z11 = dC == 1.0d;
        options.inScaled = !z11;
        if (z11) {
            return;
        }
        if (dC > 1.0d) {
            options.inDensity = b40.a.d(((double) Integer.MAX_VALUE) / dC);
            options.inTargetDensity = Integer.MAX_VALUE;
        } else {
            options.inDensity = Integer.MAX_VALUE;
            options.inTargetDensity = b40.a.d(((double) Integer.MAX_VALUE) * dC);
        }
    }

    private final DecodeResult e(BitmapFactory.Options options) throws Exception {
        b bVar = new b(this.source.G1());
        jf0.g gVarC = jf0.z.c(bVar);
        boolean z11 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(gVarC.peek().Q1(), null, options);
        Exception exception = bVar.getException();
        if (exception != null) {
            throw exception;
        }
        options.inJustDecodeBounds = false;
        r rVar = r.f1520a;
        l lVarA = rVar.a(options.outMimeType, gVarC, this.exifOrientationStrategy);
        Exception exception2 = bVar.getException();
        if (exception2 != null) {
            throw exception2;
        }
        options.inMutable = false;
        if (Build.VERSION.SDK_INT >= 26 && lc.h.i(this.options) != null) {
            options.inPreferredColorSpace = lc.h.i(this.options);
        }
        options.inPremultiplied = lc.h.k(this.options);
        c(options, lVarA);
        d(options, lVarA);
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(gVarC.Q1(), null, options);
            v30.b.a(gVarC, null);
            Exception exception3 = bVar.getException();
            if (exception3 != null) {
                throw exception3;
            }
            if (bitmapDecodeStream == null) {
                throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
            }
            bitmapDecodeStream.setDensity(this.options.getContext().getResources().getDisplayMetrics().densityDpi);
            wb.n nVarC = wb.v.c(new BitmapDrawable(this.options.getContext().getResources(), rVar.b(bitmapDecodeStream, lVarA)));
            if (options.inSampleSize <= 1 && !options.inScaled) {
                z11 = false;
            }
            return new DecodeResult(nVarC, z11);
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DecodeResult f(e eVar) {
        return eVar.e(new BitmapFactory.Options());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ac.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.Continuation<? super ac.DecodeResult> r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof ac.e.d
            if (r0 == 0) goto L13
            r0 = r9
            ac.e$d r0 = (ac.e.d) r0
            int r1 = r0.f1501f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1501f = r1
            goto L18
        L13:
            ac.e$d r0 = new ac.e$d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f1499d
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f1501f
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L46
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r0 = r0.f1496a
            o70.h r0 = (o70.h) r0
            l30.v.b(r9)     // Catch: java.lang.Throwable -> L31
            goto L71
        L31:
            r9 = move-exception
            goto L7b
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L3b:
            int r2 = r0.f1497b
            java.lang.Object r6 = r0.f1496a
            o70.h r6 = (o70.h) r6
            l30.v.b(r9)
            r9 = r6
            goto L59
        L46:
            l30.v.b(r9)
            o70.h r9 = r8.parallelismLock
            r0.f1496a = r9
            r0.f1497b = r3
            r0.f1501f = r5
            java.lang.Object r2 = r9.c(r0)
            if (r2 != r1) goto L58
            goto L6d
        L58:
            r2 = r3
        L59:
            ac.d r6 = new ac.d     // Catch: java.lang.Throwable -> L77
            r6.<init>()     // Catch: java.lang.Throwable -> L77
            r0.f1496a = r9     // Catch: java.lang.Throwable -> L77
            r0.f1497b = r2     // Catch: java.lang.Throwable -> L77
            r0.f1498c = r3     // Catch: java.lang.Throwable -> L77
            r0.f1501f = r4     // Catch: java.lang.Throwable -> L77
            r2 = 0
            java.lang.Object r0 = f70.y1.c(r2, r6, r0, r5, r2)     // Catch: java.lang.Throwable -> L77
            if (r0 != r1) goto L6e
        L6d:
            return r1
        L6e:
            r7 = r0
            r0 = r9
            r9 = r7
        L71:
            ac.i r9 = (ac.DecodeResult) r9     // Catch: java.lang.Throwable -> L31
            r0.a()
            return r9
        L77:
            r0 = move-exception
            r7 = r0
            r0 = r9
            r9 = r7
        L7b:
            r0.a()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ac.e.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
