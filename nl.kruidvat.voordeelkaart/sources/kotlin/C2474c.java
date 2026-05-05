package kotlin;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f70.b2;
import f70.e1;
import f70.k;
import f70.o0;
import f70.p0;
import f70.w2;
import i70.b0;
import i70.r0;
import java.util.ArrayList;
import java.util.List;
import kotlin.InterfaceC2477f;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import o70.g;
import z30.p;

/* JADX INFO: renamed from: n10.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BouquetPdfRender.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0011B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0014\u001a\u0004\b\u001a\u0010,R\u0011\u0010.\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0017¨\u0006/"}, d2 = {"Ln10/c;", "", "Landroid/os/ParcelFileDescriptor;", "fileDescriptor", "", "", "textForEachPage", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "portrait", "<init>", "(Landroid/os/ParcelFileDescriptor;Ljava/util/List;IIZ)V", "Ll30/j0;", "c", "()V", "a", "Landroid/os/ParcelFileDescriptor;", "b", "Ljava/util/List;", "I", "getWidth", "()I", "d", "getHeight", "e", "Z", "getPortrait", "()Z", "Landroid/graphics/pdf/PdfRenderer;", "f", "Landroid/graphics/pdf/PdfRenderer;", "pdfRenderer", "Lo70/a;", "g", "Lo70/a;", "mutex", "Lf70/o0;", "h", "Lf70/o0;", "coroutineScope", "Ln10/c$a;", "i", "()Ljava/util/List;", "pageLists", "pageCount", "bouquet_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2474c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ParcelFileDescriptor fileDescriptor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<String> textForEachPage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int width;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int height;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean portrait;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final PdfRenderer pdfRenderer;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final o70.a mutex;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<a> pageLists;

    /* JADX INFO: renamed from: n10.c$a */
    /* JADX INFO: compiled from: BouquetPdfRender.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010.\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b\u001b\u0010,\u001a\u0004\b \u0010-R$\u00104\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u00100\u001a\u0004\b'\u00101\"\u0004\b2\u00103R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u000206058\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b7\u00109R\"\u0010<\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006@"}, d2 = {"Ln10/c$a;", "", "Lo70/a;", "mutex", "", "index", "", "textForPage", "Landroid/graphics/pdf/PdfRenderer;", "pdfRenderer", "Lf70/o0;", "coroutineScope", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "portrait", "<init>", "(Lo70/a;ILjava/lang/String;Landroid/graphics/pdf/PdfRenderer;Lf70/o0;IIZ)V", "Landroid/graphics/Bitmap;", "b", "(II)Landroid/graphics/Bitmap;", "Ll30/j0;", "j", "()V", "k", "a", "Lo70/a;", "f", "()Lo70/a;", "I", "d", "()I", "c", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "Landroid/graphics/pdf/PdfRenderer;", "g", "()Landroid/graphics/pdf/PdfRenderer;", "e", "Lf70/o0;", "getCoroutineScope", "()Lf70/o0;", "Ln10/c$a$a;", "Ln10/c$a$a;", "()Ln10/c$a$a;", "dimension", "Lf70/b2;", "Lf70/b2;", "()Lf70/b2;", "setJob", "(Lf70/b2;)V", "job", "Li70/b0;", "Ln10/f;", "h", "Li70/b0;", "()Li70/b0;", "stateFlow", "Z", "isLoaded", "()Z", "l", "(Z)V", "bouquet_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final o70.a mutex;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int index;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final String textForPage;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final PdfRenderer pdfRenderer;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final o0 coroutineScope;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final Dimension dimension;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private b2 job;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final b0<InterfaceC2477f> stateFlow;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private boolean isLoaded;

        /* JADX INFO: renamed from: n10.c$a$a, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: BouquetPdfRender.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Ln10/c$a$a;", "", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "bouquet_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class Dimension {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final int height;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            private final int width;

            public Dimension(int i11, int i12) {
                this.height = i11;
                this.width = i12;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getHeight() {
                return this.height;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getWidth() {
                return this.width;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Dimension)) {
                    return false;
                }
                Dimension dimension = (Dimension) other;
                return this.height == dimension.height && this.width == dimension.width;
            }

            public int hashCode() {
                return (Integer.hashCode(this.height) * 31) + Integer.hashCode(this.width);
            }

            public String toString() {
                return "Dimension(height=" + this.height + ", width=" + this.width + ')';
            }
        }

        /* JADX INFO: renamed from: n10.c$a$b */
        /* JADX INFO: compiled from: BouquetPdfRender.kt */
        @f(c = "com.rizzi.bouquet.BouquetPdfRender$Page$load$1", f = "BouquetPdfRender.kt", l = {163, 106}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
        static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f50392a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f50393b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f50394c;

            b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return a.this.new b(continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v3, types: [T, android.graphics.Bitmap] */
            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                o70.a mutex;
                a aVar;
                o70.a aVar2;
                Throwable th2;
                n0 n0Var;
                PdfRenderer.Page pageOpenPage;
                Object objF = q30.b.f();
                int i11 = this.f50394c;
                try {
                    try {
                        if (i11 == 0) {
                            v.b(obj);
                            mutex = a.this.getMutex();
                            aVar = a.this;
                            this.f50392a = mutex;
                            this.f50393b = aVar;
                            this.f50394c = 1;
                            if (mutex.g(null, this) != objF) {
                            }
                            return objF;
                        }
                        if (i11 != 1) {
                            if (i11 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            aVar2 = (o70.a) this.f50392a;
                            try {
                                v.b(obj);
                                j0 j0Var = j0.f45804a;
                                aVar2.k(null);
                                return j0.f45804a;
                            } catch (Throwable th3) {
                                th2 = th3;
                                aVar2.k(null);
                                throw th2;
                            }
                        }
                        aVar = (a) this.f50393b;
                        o70.a aVar3 = (o70.a) this.f50392a;
                        v.b(obj);
                        mutex = aVar3;
                        ?? B = aVar.b(aVar.getDimension().getWidth(), aVar.getDimension().getHeight());
                        n0Var.f45123a = B;
                        pageOpenPage.render(B, null, null, 1);
                        j0 j0Var2 = j0.f45804a;
                        x30.a.a(pageOpenPage, null);
                        aVar.l(true);
                        b0<InterfaceC2477f> b0VarH = aVar.h();
                        InterfaceC2477f.PageContent pageContent = new InterfaceC2477f.PageContent((Bitmap) n0Var.f45123a, aVar.getTextForPage());
                        this.f50392a = mutex;
                        this.f50393b = null;
                        this.f50394c = 2;
                        if (b0VarH.emit(pageContent, this) != objF) {
                            aVar2 = mutex;
                            j0 j0Var3 = j0.f45804a;
                            aVar2.k(null);
                            return j0.f45804a;
                        }
                        return objF;
                    } finally {
                    }
                    n0Var = new n0();
                    pageOpenPage = aVar.getPdfRenderer().openPage(aVar.getIndex());
                } catch (Throwable th4) {
                    aVar2 = mutex;
                    th2 = th4;
                    aVar2.k(null);
                    throw th2;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [android.graphics.pdf.PdfRenderer$Page, java.lang.AutoCloseable] */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.AutoCloseable] */
        /* JADX WARN: Type inference failed for: r2v4, types: [i70.b0, i70.b0<n10.f>] */
        public a(o70.a mutex, int i11, String textForPage, PdfRenderer pdfRenderer, o0 coroutineScope, int i12, int i13, boolean z11) throws Exception {
            s.i(mutex, "mutex");
            s.i(textForPage, "textForPage");
            s.i(pdfRenderer, "pdfRenderer");
            s.i(coroutineScope, "coroutineScope");
            this.mutex = mutex;
            this.index = i11;
            this.textForPage = textForPage;
            this.pdfRenderer = pdfRenderer;
            this.coroutineScope = coroutineScope;
            ?? OpenPage = pdfRenderer.openPage(i11);
            try {
                Dimension dimension = z11 ? new Dimension((int) (OpenPage.getHeight() * (i12 / OpenPage.getWidth())), i12) : new Dimension(i13, (int) (OpenPage.getWidth() * (i13 / OpenPage.getHeight())));
                x30.a.a(OpenPage, null);
                this.dimension = dimension;
                OpenPage = r0.a(new InterfaceC2477f.BlankPage(dimension.getWidth(), dimension.getHeight()));
                this.stateFlow = OpenPage;
            } finally {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bitmap b(int width, int height) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            s.h(bitmapCreateBitmap, "createBitmap(width, height, config)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(-1);
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
            return bitmapCreateBitmap;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Dimension getDimension() {
            return this.dimension;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final b2 getJob() {
            return this.job;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final o70.a getMutex() {
            return this.mutex;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final PdfRenderer getPdfRenderer() {
            return this.pdfRenderer;
        }

        public final b0<InterfaceC2477f> h() {
            return this.stateFlow;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getTextForPage() {
            return this.textForPage;
        }

        public final void j() {
            if (this.isLoaded) {
                return;
            }
            this.job = k.d(this.coroutineScope, null, null, new b(null), 3, null);
        }

        public final void k() {
            Bitmap bitmap;
            this.isLoaded = false;
            InterfaceC2477f value = this.stateFlow.getValue();
            InterfaceC2477f.PageContent pageContent = value instanceof InterfaceC2477f.PageContent ? (InterfaceC2477f.PageContent) value : null;
            this.stateFlow.a(new InterfaceC2477f.BlankPage(this.dimension.getWidth(), this.dimension.getHeight()));
            if (pageContent == null || (bitmap = pageContent.getBitmap()) == null) {
                return;
            }
            bitmap.recycle();
        }

        public final void l(boolean z11) {
            this.isLoaded = z11;
        }
    }

    /* JADX INFO: renamed from: n10.c$b */
    /* JADX INFO: compiled from: BouquetPdfRender.kt */
    @f(c = "com.rizzi.bouquet.BouquetPdfRender$close$1", f = "BouquetPdfRender.kt", l = {41}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f50396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f50397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f50398c;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C2474c.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003e -> B:16:0x004d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004a -> B:16:0x004d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.io.IOException {
            /*
                r4 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r4.f50398c
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r4.f50397b
                n10.c$a r1 = (kotlin.C2474c.a) r1
                java.lang.Object r3 = r4.f50396a
                java.util.Iterator r3 = (java.util.Iterator) r3
                l30.v.b(r5)
                goto L4d
            L17:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1f:
                l30.v.b(r5)
                n10.c r5 = kotlin.C2474c.this
                java.util.List r5 = r5.e()
                java.util.Iterator r5 = r5.iterator()
                r3 = r5
            L2d:
                boolean r5 = r3.hasNext()
                if (r5 == 0) goto L51
                java.lang.Object r5 = r3.next()
                r1 = r5
                n10.c$a r1 = (kotlin.C2474c.a) r1
                f70.b2 r5 = r1.getJob()
                if (r5 == 0) goto L4d
                r4.f50396a = r3
                r4.f50397b = r1
                r4.f50398c = r2
                java.lang.Object r5 = f70.d2.g(r5, r4)
                if (r5 != r0) goto L4d
                return r0
            L4d:
                r1.k()
                goto L2d
            L51:
                n10.c r5 = kotlin.C2474c.this
                android.graphics.pdf.PdfRenderer r5 = kotlin.C2474c.b(r5)
                r5.close()
                n10.c r5 = kotlin.C2474c.this
                android.os.ParcelFileDescriptor r5 = kotlin.C2474c.a(r5)
                r5.close()
                l30.j0 r5 = l30.j0.f45804a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2474c.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C2474c(ParcelFileDescriptor fileDescriptor, List<String> textForEachPage, int i11, int i12, boolean z11) {
        s.i(fileDescriptor, "fileDescriptor");
        s.i(textForEachPage, "textForEachPage");
        this.fileDescriptor = fileDescriptor;
        this.textForEachPage = textForEachPage;
        this.width = i11;
        this.height = i12;
        this.portrait = z11;
        PdfRenderer pdfRenderer = new PdfRenderer(fileDescriptor);
        this.pdfRenderer = pdfRenderer;
        this.mutex = g.b(false, 1, null);
        this.coroutineScope = p0.a(e1.a().plus(w2.b(null, 1, null)));
        int pageCount = pdfRenderer.getPageCount();
        ArrayList arrayList = new ArrayList(pageCount);
        int i13 = 0;
        while (i13 < pageCount) {
            o70.a aVar = this.mutex;
            List<String> list = this.textForEachPage;
            arrayList.add(new a(aVar, i13, (i13 < 0 || i13 > u.p(list)) ? "" : list.get(i13), this.pdfRenderer, this.coroutineScope, this.width, this.height, this.portrait));
            i13++;
        }
        this.pageLists = arrayList;
    }

    public final void c() {
        k.d(this.coroutineScope, null, null, new b(null), 3, null);
    }

    public final int d() {
        return this.pdfRenderer.getPageCount();
    }

    public final List<a> e() {
        return this.pageLists;
    }
}
